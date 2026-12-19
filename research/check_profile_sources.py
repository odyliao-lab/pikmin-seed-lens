"""Compare reviewed native profile records against actual ELF and full-signature dump.
No device operations, no automatic source changes, no compatibility certification.
"""
import argparse
import copy
import hashlib
import json
import re
import struct
import zipfile
from pathlib import Path
import profile_evidence as evidence

REVIEWED_CODES={'156.0':1792142832,'156.1':1793076318,'157.0':1793360009,'158.0':1794902053,'159.0':1795997729,'159.1':1796101194,'159.5':1796726485}
REVIEWED_LAYOUTS={'156.0':1,'156.1':1,'157.0':1,'158.0':1,'159.0':2,'159.1':2,'159.5':2}
REVIEWED_ALIASES={'158.1':(1795053102,'158.0')}
GAME1581_APKS={
    'base.apk':('3c71ef49c664cd331f7a4057816a883f4074080b046e6e433fb11d547f59e3d3','global-metadata.dat','metadata'),
    'split_config.arm64_v8a.apk':('86ad59ca8627bc9c3c64193a7ef52aa6251f86b2655e692640a658edb1baeb14','libil2cpp.so','elf'),
}
DISPLAY_HOOKS={
    'honey': ('Niantic.Ichigo.Game.Garden.Extracts.Scroll','HoneyBallEntry',
              'public void UpdateData(HoneyBallData data) { }'),
    'extract': ('Niantic.Ichigo.Game.Garden.Extracts','ExtractBallEntry',
                'private Task UpdateDataAsync(HoneyBallInventoryItem item) { }'),
    'adult': ('Niantic.Ichigo.Game.PikminManagementV2.Entries','PikminListEntry',
              'private void SetupInfo(PikminInventoryItem pikmin) { }'),
    'planted_detail': ('Niantic.Ichigo.Game.PikminOrSeedDetailsView','PikminOrSeedDetailsViewTitle',
                       'protected override void Refresh(PikminOrSeed init) { }'),
    'login': ('Niantic.Ichigo.Rpc','RpcManager',
              'public void OnLoggedIn(string serverUrl, string playerId, ByteString {token}) {{ }}'),
    'logout': ('Niantic.Ichigo.Rpc','RpcManager','public void OnLoggedOut() { }'),
}
DISPLAY_LOGIN_PARAMETER={'157.0':'backgroundApiToken','158.0':'token','159.0':'token','159.1':'token','159.5':'token'}
INVENTORY_MANAGER=('Niantic.Ichigo.Inventory','InventoryManager')
INVENTORY_FIELDS=(
    'private long latestServerSideTimestamp',
    'private readonly Dictionary<string, Predicted<InventoryItem>> itemsById',
)
EXPEDITION_DETAIL=evidence.HOOKS['detail'][:2]
DETAIL_FIELDS=('private IExpeditionData <Expedition>k__BackingField','private bool isFocused')
METADATA_SHA={
    '159.5':'899f7c214192cb912c581e6397b15d33473b9e4c2305865546f592a1f0c1097c',
    '158.0':'2de78f3584018ab341dd6b85281453d5b765a66558448ef43f4e0494afd00949',
    '159.1':'aab3cb570481a5b347d9098c29917b2009812d5ca890ca792ba49b6c02993c67',
    '159.0':'aab3cb570481a5b347d9098c29917b2009812d5ca890ca792ba49b6c02993c67',
}
HOOK_ROW=r'\{0x[0-9a-f]+,\{(?:0x[0-9a-f]+,?)+\}\},?\s*'

def parse_hooks(hooks_text, keys):
    hooks=re.findall(r'\{(0x[0-9a-f]+),\{([^}]+)\}\}',hooks_text)
    if len(hooks)!=len(keys) or any(len(words.split(','))!=6 for _,words in hooks):
        raise ValueError('incomplete hook prefix')
    return {key:(int(rva,16),[int(x,16) for x in words.split(',')]) for key,(rva,words) in zip(keys,hooks)}

def native_profiles(text):
    array=re.search(r'inline constexpr GameProfile game_profiles\[\]\s*\{(.*?)\n\};',text,re.S)
    if not array:raise ValueError('reviewed profile array missing')
    body=array[1]
    pattern=rf'\{{"(\d+\.\d+)",(\d+),(\d+),"([a-f0-9]{{64}})",(\d+),\s*((?:{HOOK_ROW}){{5}})\}}'
    records={};at=0
    for match in re.finditer(pattern,body):
        if body[at:match.start()].strip()!=(',' if records else ''):
            raise ValueError('unparsed profile declaration')
        at=match.end()
        version,code,size,sha,layout,hooks_text=match.groups()
        if version in records:raise ValueError('duplicate profile')
        records[version]={'version_code':int(code),'size':int(size),'sha':sha,'layout':int(layout),
                          'hooks':parse_hooks(hooks_text,evidence.HOOKS)}
    if body[at:].strip() not in ('',','):raise ValueError('unparsed profile declaration')
    if set(records)!=set(REVIEWED_CODES):raise ValueError('incomplete/unreviewed profile set')
    if any(records[version]['version_code']!=code for version,code in REVIEWED_CODES.items()):
        raise ValueError('reviewed version/code mismatch')
    if any(records[version]['layout']!=layout for version,layout in REVIEWED_LAYOUTS.items()):
        raise ValueError('reviewed version/layout mismatch')
    return records

def native_detail_fields(text):
    match=re.search(r'ExpeditionDetailFields expedition_detail_fields\(unsigned layout\)\s*\{\s*switch\(layout\)\s*\{(.*?)\n    \}',text,re.S)
    if not match:raise ValueError('reviewed expedition detail layouts missing')
    lines=match[1].strip().splitlines()
    if not lines or lines[-1].strip()!='default:return {};':
        raise ValueError('expedition detail layout must fail closed')
    rows={}
    for line in lines[:-1]:
        row=re.fullmatch(r'case (\d+):return \{(0x[0-9a-f]+),(0x[0-9a-f]+)\};',line.strip())
        if not row or int(row[1]) in rows:raise ValueError('unparsed expedition detail layout')
        rows[int(row[1])]=(int(row[2],16),int(row[3],16))
    if set(rows)!=set(REVIEWED_LAYOUTS.values()):
        raise ValueError('incomplete expedition detail layouts')
    return rows

def native_aliases(text):
    array=re.search(r'inline constexpr GameAlias game_aliases\[\]\s*\{(.*?)\n\};',text,re.S)
    if not array:raise ValueError('reviewed alias array missing')
    aliases={}
    for line in array[1].strip().splitlines():
        row=re.fullmatch(r'\{\{"(\d+\.\d+)",(\d+)\},"(\d+\.\d+)"\},',line.strip())
        if not row or row[1] in aliases:raise ValueError('unparsed or duplicate alias declaration')
        aliases[row[1]]=(int(row[2]),row[3])
    if aliases!=REVIEWED_ALIASES:raise ValueError('unreviewed package alias')
    return aliases

def verify_alias_apks(folder,renderer_inputs):
    verified={}
    for filename,(expected_sha,leaf,source_kind) in GAME1581_APKS.items():
        apk=folder/filename
        apk_sha=evidence.sha(apk)
        if apk_sha!=expected_sha:raise ValueError('158.1 APK identity mismatch: '+filename)
        with zipfile.ZipFile(apk) as archive:
            entries=[entry for entry in archive.infolist() if Path(entry.filename).name==leaf]
            if len(entries)!=1:raise ValueError('158.1 APK member is missing or ambiguous: '+leaf)
            with archive.open(entries[0]) as member:
                digest=hashlib.file_digest(member,'sha256').hexdigest()
            expected=renderer_inputs[source_kind]
            if entries[0].file_size!=expected['size'] or digest!=expected['sha256']:
                raise ValueError('158.1 does not share the reviewed renderer: '+leaf)
        verified[filename]={'sha256':apk_sha,'member':leaf,'member_sha256':digest}
    return verified

def display_profiles(text):
    array=re.search(r'inline constexpr DisplayGameProfile display_profiles\[\]\s*\{(.*?)\n\};',text,re.S)
    if not array:raise ValueError('reviewed display profile array missing')
    body=array[1]
    pattern=rf'\{{"(\d+\.\d+)",(0x[0-9a-f]+),(0x[0-9a-f]+),\s*((?:{HOOK_ROW}){{6}})\}}'
    records={};at=0
    for match in re.finditer(pattern,body):
        if body[at:match.start()].strip()!=(',' if records else ''):
            raise ValueError('unparsed display profile declaration')
        at=match.end()
        version,revision,items,hooks_text=match.groups()
        if version in records:raise ValueError('duplicate display profile')
        records[version]={'inventory_fields':(int(revision,16),int(items,16)),
                          'hooks':parse_hooks(hooks_text,DISPLAY_HOOKS)}
    if body[at:].strip() not in ('',',') or set(records)!=set(DISPLAY_LOGIN_PARAMETER):
        raise ValueError('incomplete/unreviewed display profile set')
    return records

def verify(profile,result,elf,expected_layout):
    if profile['layout']!=expected_layout or profile['size']!=result['inputs']['elf']['size'] or profile['sha']!=result['inputs']['elf']['sha256']:
        raise ValueError('binary identity mismatch')
    verify_hooks(profile['hooks'],result,elf)

def verify_hooks(hooks,result,elf):
    for key,(rva,words) in hooks.items():
        expected=result['hooks'][key]['rva']
        if key=='text':
            _,branch=evidence.prefix(elf,expected,4)
            if branch!=struct.pack('<I',0x14000001):raise ValueError('text veneer changed')
            expected+=4
        if rva!=expected:raise ValueError('wrong full-signature entry: '+key)
        _,actual=evidence.prefix(elf,rva)
        if list(struct.unpack('<6I',actual))!=words:raise ValueError('prologue mismatch: '+key)

def verify_display_fields(profile,result):
    fields=result['layouts']['.'.join(INVENTORY_MANAGER)]['fields']
    for name,offset in zip(INVENTORY_FIELDS,profile['inventory_fields']):
        if [field['offset'] for field in fields if field['declaration']==name]!=[offset]:
            raise ValueError('inventory field layout mismatch: '+name)

def verify_detail_fields(offsets,result):
    fields=result['layouts']['.'.join(EXPEDITION_DETAIL)]['fields']
    for name,offset in zip((*DETAIL_FIELDS,'private IchigoText titleText'),(*offsets,0x28)):
        if [f['offset'] for f in fields if f['declaration']==name]!=[offset]:
            raise ValueError('expedition detail layout mismatch: '+name)

def main():
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('--game1560',type=Path,required=True);p.add_argument('--game1561',type=Path,required=True)
    p.add_argument('--game1570',type=Path,required=True);p.add_argument('--game1580',type=Path,required=True)
    p.add_argument('--game1581-apks',type=Path,required=True)
    p.add_argument('--game1590',type=Path,required=True)
    p.add_argument('--game1591',type=Path,required=True)
    p.add_argument('--game1595',type=Path,required=True)
    p.add_argument('--output',type=Path,required=True);a=p.parse_args()
    root=Path(__file__).resolve().parents[1]
    header=root/'native/renderer/game_profiles.h';text=header.read_text()
    profiles=native_profiles(text);aliases=native_aliases(text);detail_fields=native_detail_fields(text)
    display_header=root/'native/renderer/extended_display_profile.h';displays=display_profiles(display_header.read_text())
    results={};rejected=0
    for version,folder in [('156.0',a.game1560),('156.1',a.game1561),('157.0',a.game1570),('158.0',a.game1580),('159.0',a.game1590),('159.1',a.game1591),('159.5',a.game1595)]:
        signatures=dict(evidence.HOOKS)
        classes=set(evidence.CLASSES)
        if version in displays:
            signatures.update(DISPLAY_HOOKS)
            ns,cls,signature=signatures['login']
            signatures['login']=(ns,cls,signature.format(token=DISPLAY_LOGIN_PARAMETER[version]))
            classes.update((ns,cls) for ns,cls,_ in signatures.values())
            classes.add(INVENTORY_MANAGER)
        profile=profiles[version];elf=folder/'libil2cpp.so'
        result=evidence.evidence(folder/'dump/dump.cs',elf,folder/'global-metadata.dat',signatures,classes)
        if version in METADATA_SHA and result['inputs']['metadata']['sha256']!=METADATA_SHA[version]:
            raise ValueError(version+' metadata identity mismatch')
        layout=REVIEWED_LAYOUTS[version]
        offsets=detail_fields[layout]
        verify_detail_fields(offsets,result)
        for index in range(len(offsets)):
            wrong=list(offsets);wrong[index]+=8
            try:verify_detail_fields(wrong,result)
            except ValueError:rejected+=1
            else:raise AssertionError('missed expedition detail field mutation')
        if version in displays:
            display=displays[version]
            profile={**profile,'hooks':{**profile['hooks'],**display['hooks']}}
            verify_display_fields(display,result)
            for index in range(len(INVENTORY_FIELDS)):
                fields=list(display['inventory_fields']);fields[index]+=8
                try:verify_display_fields({'inventory_fields':fields},result)
                except ValueError:rejected+=1
                else:raise AssertionError('missed inventory field mutation')
        verify(profile,result,elf,layout);results[version]=result
        mutations=[]
        for key in profile['hooks']:
            bad=copy.deepcopy(profile);rva,words=bad['hooks'][key];bad['hooks'][key]=(rva+4,words);mutations.append(bad)
            bad=copy.deepcopy(profile);bad['hooks'][key][1][0]^=1;mutations.append(bad)
        for key,value in [('size',profile['size']+1),('sha','0'*64),('layout',0)]:
            bad=copy.deepcopy(profile);bad[key]=value;mutations.append(bad)
        for bad in mutations:
            try:verify(bad,result,elf,layout)
            except ValueError:rejected+=1
            else:raise AssertionError('missed source mutation')
    shared_classes=evidence.CLASSES-{EXPEDITION_DETAIL}
    fields=lambda result:{k:result['layouts'][k]['fields'] for k in map('.'.join,shared_classes)}
    if any(fields(result)!=fields(results['156.0']) for result in results.values()):
        raise ValueError('shared-layout assumption failed')
    detail='.'.join(EXPEDITION_DETAIL)
    if any(result['layouts'][detail]['fields']!=results['156.0']['layouts'][detail]['fields']
           for version,result in results.items() if REVIEWED_LAYOUTS[version]==1):
        raise ValueError('legacy expedition detail layout changed')
    for kind in ('elf','metadata'):
        if results['159.0']['inputs'][kind]['sha256']==results['158.0']['inputs'][kind]['sha256']:
            raise ValueError('159.0 must use its own verified '+kind)
    version_code,renderer_version=aliases['158.1']
    alias_apks=verify_alias_apks(a.game1581_apks,results[renderer_version]['inputs'])
    report={'status':'OFFLINE_SOURCE_MATCH_NOT_DEVICE_ACCEPTANCE','header_sha256':evidence.sha(header),
            'display_header_sha256':evidence.sha(display_header),
            'package_aliases':{'158.1':{'version_code':version_code,'renderer':renderer_version,'apks':alias_apks}},
            'shared_layout_classes':len(shared_classes),'expedition_detail_fields':detail_fields,
            'rejected_mutations':rejected,'games':results}
    with a.output.open('x',encoding='utf-8') as f:json.dump(report,f,indent=2)
    count=len(results)
    hook_count=sum(len(result['hooks']) for result in results.values())
    print(f'PASS: {count} exact ELF identities, {hook_count} full-signature hook bodies/prologues, {count} text veneers, {len(shared_classes)} shared classes, {len(detail_fields)} expedition layouts, {len(displays)} extended inventory layouts, {rejected} rejected mutations; NOT device acceptance')
    print(f'PASS: 158.1/{version_code} APKs share the reviewed {renderer_version} ELF and metadata')

if __name__=='__main__':main()
