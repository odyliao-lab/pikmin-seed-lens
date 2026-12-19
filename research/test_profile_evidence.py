import pathlib
import struct
import tempfile
import unittest
import profile_evidence as p
import check_profile_sources as c

class EvidenceTests(unittest.TestCase):
    def setUp(self):
        self.tmp=tempfile.TemporaryDirectory(); self.addCleanup(self.tmp.cleanup)
        self.root=pathlib.Path(self.tmp.name)
    def elf(self, **changes):
        b=bytearray(512);b[:7]=b'\x7fELF\x02\x01\x01'
        struct.pack_into('<HH', b, 16, 3, changes.get('machine',183))
        struct.pack_into('<Q',b,32,64);struct.pack_into('<HH',b,54,56,changes.get('count',1))
        seg=(1,changes.get('flags',5),256,0x1000,0,changes.get('filesz',128),256,4096)
        struct.pack_into('<IIQQQQQQ',b,64,*seg)
        if changes.get('count')==2:struct.pack_into('<IIQQQQQQ',b,120,*seg)
        b[256:280]=bytes(range(24));dest=self.root/'input.so';dest.write_bytes(b);return dest
    def test_translation_not_file_offset(self):
        self.assertEqual(p.prefix(self.elf(),0x1000),(256,bytes(range(24))))
    def test_nonexec(self):
        with self.assertRaises(ValueError):p.prefix(self.elf(flags=4),0x1000)
    def test_bss(self):
        with self.assertRaises(ValueError):p.prefix(self.elf(),0x1080)
    def test_wrong_arch(self):
        with self.assertRaises(ValueError):p.prefix(self.elf(machine=62),0x1000)
    def test_overflow_segment(self):
        with self.assertRaises(ValueError):p.prefix(self.elf(filesz=1000),0x1000)
    def test_ambiguous_mapping(self):
        with self.assertRaises(ValueError):p.prefix(self.elf(count=2),0x1000)
    def dump(self, duplicate=False, wrong_signature=False):
        lines=[]
        for ns,cls in sorted(p.CLASSES):
            lines += ['// Namespace: '+ns, 'public class '+cls+' // TypeDefIndex: 1', '{', '\tprivate int value; // 0x18']
            for _,(hns,hcls,sig) in p.HOOKS.items():
                if (ns,cls)==(hns,hcls):
                    if wrong_signature and cls=='ExpeditionDetailPageV2':sig=sig.replace('IExpeditionData','IExpeditionItemData')
                    lines += ['\t// RVA: 0x1000 Offset: 0x100 VA: 0x1000', '\t'+sig]
                    if duplicate:lines += ['\t// RVA: 0x1004 Offset: 0x104 VA: 0x1004','\t'+sig]
            lines += ['}']
        out=self.root/'dump.cs';out.write_text('\n'.join(lines),encoding='utf-8');return out
    def test_full_signature(self):
        hooks,fields=p.parse_dump(self.dump());self.assertEqual(len(hooks),5);self.assertEqual(len(fields),14)
    def test_ambiguous_method(self):
        with self.assertRaises(ValueError):p.parse_dump(self.dump(duplicate=True))
    def test_wrong_overload(self):
        with self.assertRaises(ValueError):p.parse_dump(self.dump(wrong_signature=True))

class ProfileHeaderTests(unittest.TestCase):
    def header(self, versions=None, words=6):
        versions=list(c.REVIEWED_CODES.items()) if versions is None else versions
        hook='{0x1000,{'+','.join(['0x1']*words)+'}}'
        records=['{"'+v+'",'+str(code)+',512,"'+'0'*64+'",'+str(c.REVIEWED_LAYOUTS.get(v,1))+','+','.join([hook]*5)+'}' for v,code in versions]
        return 'inline constexpr GameProfile game_profiles[]{\n'+',\n'.join(records)+',\n};'
    def test_complete_reviewed_set(self):
        self.assertEqual(set(c.native_profiles(self.header())),{'156.0','156.1','157.0','158.0','159.0','159.1','159.5'})
    def test_missing_reviewed_version(self):
        with self.assertRaises(ValueError):c.native_profiles(self.header(list(c.REVIEWED_CODES.items())[:2]))
    def test_wrong_exact_code(self):
        values=list(c.REVIEWED_CODES.items());values[-1]=('159.0',1795997730)
        with self.assertRaises(ValueError):c.native_profiles(self.header(values))
    def test_wrong_model_layout(self):
        with self.assertRaises(ValueError):c.native_profiles(self.header().replace('",2,','",1,'))
    def test_exact_layout_fields_and_refusal(self):
        header=pathlib.Path(__file__).resolve().parents[1]/'native/renderer/game_profiles.h'
        text=header.read_text()
        self.assertEqual(c.native_detail_fields(text),{1:(0x1c0,0x1c8),2:(0x1e0,0x1e8)})
        with self.assertRaises(ValueError):c.native_detail_fields(text.replace('default:return {};','default:return {0x1c0,0x1c8};'))
    def test_duplicate_version(self):
        with self.assertRaises(ValueError):c.native_profiles(self.header(list(c.REVIEWED_CODES.items())+[('157.0',1793360009)]))
    def test_unreviewed_version(self):
        with self.assertRaises(ValueError):c.native_profiles(self.header(list(c.REVIEWED_CODES.items())+[('157.1',1793360009)]))
    def test_malformed_extra_record_not_silently_ignored(self):
        header=self.header().replace('\n};','\n{"158.0",broken},\n};')
        with self.assertRaises(ValueError):c.native_profiles(header)
    def test_short_prefix(self):
        with self.assertRaises(ValueError):c.native_profiles(self.header(words=5))
    def test_exact_reviewed_alias(self):
        alias='inline constexpr GameAlias game_aliases[]{\n    {{"158.1",1795053102},"158.0"},\n};'
        self.assertEqual(c.native_aliases(alias),{'158.1':(1795053102,'158.0')})
        for wrong in (alias.replace('1795053102','1794902053'), alias.replace('"158.0"','"157.0"'),
                      alias.replace('\n};','\n    {{"158.2",1795053102},"158.0"},\n};')):
            with self.assertRaises(ValueError):c.native_aliases(wrong)

if __name__=='__main__':unittest.main()
