package dev.ody.seedpreview;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
public final class DiagnosticPolicyTest {
 static int checks;static void check(boolean b){checks++;if(!b)throw new AssertionError("case "+checks);}
 static void rejected(Runnable run){boolean rejected=false;try{run.run();}catch(IllegalArgumentException e){rejected=true;}check(rejected);}
 static Map<String,String> sample(){Map<String,String> f=DiagnosticReport.emptyFacts();f.put("app_version","0.11.0");f.put("app_code","41");f.put("app_signer",DiagnosticReport.SIGNER);f.put("android_api","35");f.put("android_release","15");f.put("abi","x86_64");f.put("root","granted");f.put("bridge","libnb.so");f.put("selinux","permissive");f.put("game_version","157.0");f.put("game_code","1793360009");f.put("native_files","match");f.put("last_exit","none");return f;}
 static String advice(Map<String,String> f){return String.join("\n",DiagnosisPolicy.advice(f));}
 public static void main(String[] args)throws Exception{
  Map<String,String> f=sample();DiagnosticReport report=new DiagnosticReport("11111111-1111-4111-8111-111111111111",f,Arrays.asList("ENABLE_BEGIN","ENABLE_ON"),"cannot_enable");
  check(!report.json.contains("account"));check(report.json.contains("\"root\":\"granted\""));
  List<String> stages=new ArrayList<>();
  for(ActivationCheck stage:ActivationCheck.values()){
   if(stage.name().equals(ActivationCheck.uploadEvent(stage.name())))stages.add(stage.name());
  }
  stages.add("GROUP_SAVED");
  DiagnosticReport activationReport=new DiagnosticReport(report.id,f,stages,"cannot_enable");
  check(activationReport.activationSummary.equals(ActivationCheck.CHECK_UPDATE_BUSY.message));
  check(ActivationCheck.latest(Arrays.asList("CHECK_WAIT_GAME","GROUP_SAVED")).equals("CHECK_WAIT_GAME"));
  check(ActivationCheck.summary(Arrays.asList("CHECK_WAIT_STARTUP","ENABLE_UNKNOWN","LOADER_EXIT_42")).equals(ActivationCheck.CHECK_RESTART.message));
  check(ActivationCheck.summary(Collections.singletonList("GROUP_SAVED")).contains("尚未記錄"));
  check(!activationReport.json.contains("activationSummary")&&activationReport.json.contains("\"CHECK_ROOT_OR_SESSION\""));
  String gameLine="topResumedActivity=ActivityRecord{fixture u0 com.nianticlabs.pikmin/.Fixture}";
  String otherLine="topResumedActivity=ActivityRecord{fixture u0 owned.fixture/.Private}";
  check(GameReadiness.classify(0,gameLine)==GameReadiness.READY);
  check(GameReadiness.classify(0,gameLine+"\n\n"+gameLine)==GameReadiness.READY);
  check(GameReadiness.classify(0,gameLine+"\n"+gameLine+"\n"+gameLine)==GameReadiness.FOREGROUND_UNAVAILABLE);
  check(GameReadiness.classify(0,"\n")==GameReadiness.FOREGROUND_UNAVAILABLE);
  check(GameReadiness.classify(0,gameLine+"\n"+otherLine)==GameReadiness.NOT_FOREGROUND);
  check(GameReadiness.classify(0,gameLine+"\ntopResumedActivity=ActivityRecord{fixture u0 com.android.settings/com.nemu.superuser.RequestActivity t9}")==GameReadiness.ROOT_PROMPT);
  check(GameReadiness.classify(0,"ResumedActivity: ActivityRecord{fixture u0 dev.ody.seedpreview/.MainActivity t9}")==GameReadiness.LENS_FOREGROUND);
  check(GameReadiness.classify(0,"ResumedActivity: ActivityRecord{fixture u0 com.android.systemui/.Panel t9}")==GameReadiness.SYSTEM_FOREGROUND);
  check(GameReadiness.classify(3,gameLine)==GameReadiness.NO_PROCESS);
  check(GameReadiness.classify(6,gameLine)==GameReadiness.SESSION_CHANGED);
  check(GameReadiness.classify(8,gameLine)==GameReadiness.STARTING);
  check(GameReadiness.classify(9,gameLine)==GameReadiness.INITIALIZING);
  check(GameReadiness.classify(10,gameLine)==GameReadiness.QUERY_FAILED);
  check(GameReadiness.classify(11,gameLine)==GameReadiness.FOREGROUND_UNAVAILABLE);
  check(GameReadiness.classify(255,gameLine)==GameReadiness.QUERY_FAILED);
  GameReadiness.Observation timer=GameReadiness.Observation.fromReply(8,"LENS_STARTUP\t35\n");
  check(timer.phase==GameReadiness.STARTING&&timer.hint(0).contains("35 秒"));
  check(timer.hint(7_000_000_000L).contains("28 秒")&&timer.hint(35_000_000_000L).contains("等待已屆滿"));
  for(String invalid:new String[]{"LENS_STARTUP\t0\n","LENS_STARTUP\t91\n","LENS_STARTUP\t90\nextra",""}) {
   check(GameReadiness.Observation.fromReply(8,invalid).startupSeconds==-1);
  }
  check(GameReadiness.Observation.fromReply(9,"LENS_STARTUP\t35\n").phase==GameReadiness.INITIALIZING);
  WaitDiagnostic wait=WaitDiagnostic.parse("94\tCHANGED\n");
  check(wait.seconds==94&&wait.session==WaitDiagnostic.Session.CHANGED&&wait.summary().contains("程序更換"));
  check(WaitDiagnostic.parse("3601\tUNKNOWN\n")==null&&WaitDiagnostic.parse("123\tPRIVATE_PID\n")==null);
  List<String> readiness=Arrays.asList(GameReadiness.NO_PROCESS.check.name(),GameReadiness.SESSION_CHANGED.check.name(),
    GameReadiness.INITIALIZING.check.name(),GameReadiness.FOREGROUND_UNAVAILABLE.check.name(),
    GameReadiness.NOT_FOREGROUND.check.name(),GameReadiness.QUERY_FAILED.check.name());
  DiagnosticReport detailed=new DiagnosticReport(f,readiness,"cannot_enable",wait);
  check(detailed.activationSummary.equals(ActivationCheck.CHECK_GAME_QUERY_FAILED.message));
  check(detailed.readinessDetails.contains(detailed.id)&&detailed.readinessDetails.contains(String.join(" → ",readiness)));
  check(detailed.readinessDetails.contains("約 94 秒")&&!detailed.json.contains("94 秒")&&!detailed.json.contains("CHANGED"));
  for(GameReadiness stage:GameReadiness.values())if(stage.check!=null){
   String local=stage.check.name(), projected=ActivationCheck.uploadEvent(local);
   check(DiagnosticReport.oneOf(projected,DiagnosticReport.EVENTS));
   if(!local.equals(projected))check(!detailed.json.contains(local));
  }
  check(!detailed.readinessDetails.contains(otherLine)&&!detailed.readinessDetails.contains("owned.fixture"));
  check(detailed.json.contains("\"CHECK_WAIT_FOREGROUND\"")&&detailed.json.contains("\"CHECK_ROOT_OR_SESSION\""));
  rejected(()->new DiagnosticReport(f,Collections.singletonList("CHECK_42,12"),"cannot_enable"));
  check(!advice(f).contains("未精確配對"));check(!advice(f).contains("Android／API 尚未支援"));
  String success="LENS_DIAG_ROOT\t0\nLENS_DIAG_BRIDGE\tlibnb.so\nLENS_DIAG_SELINUX\tEnforcing\n";
  RootDiagnostic parsed=RootDiagnostic.parse(0,true,success,true);
  check(parsed.root.equals("granted")&&parsed.bridge.equals("libnb.so")&&parsed.selinux.equals("enforcing")&&!parsed.namespaceMismatch);
  RootDiagnostic mismatch=RootDiagnostic.parse(6,true,"ROOT_NAMESPACE_MISMATCH\n",true);
  check(mismatch.namespaceMismatch&&mismatch.root.equals("denied_or_incompatible"));
  check(!RootDiagnostic.parse(6,true,"",true).namespaceMismatch);
  check(!RootDiagnostic.parse(6,true,"ROOT_NAMESPACE_MISMATCH\n",false).namespaceMismatch);
  check(!RootDiagnostic.parse(6,false,"ROOT_NAMESPACE_MISMATCH\n",true).namespaceMismatch);
  check(!RootDiagnostic.parse(1,true,"ROOT_NAMESPACE_MISMATCH\n",true).namespaceMismatch);
  check(!RootDiagnostic.parse(6,true,"extra\nROOT_NAMESPACE_MISMATCH\n",true).namespaceMismatch);
  check(RootDiagnostic.parse(0,false,success,true).root.equals("error"));
  check(RootDiagnostic.parse(0,true,success+success,true).root.equals("error"));
  check(RootDiagnostic.parse(1,true,success,true).root.equals("denied_or_incompatible"));
  check(RootDiagnostic.parse(0,true,success.replace("ROOT\t0","ROOT\t2000"),true).root.equals("error"));
  Map<String,String> mismatchFacts=sample();mismatchFacts.put("root",mismatch.root);
  String specific=String.join("\n",DiagnosisPolicy.advice(mismatchFacts,true));
  check(specific.contains("Global Namespace")&&!specific.contains("未取得 Root："));
  check(!advice(mismatchFacts).contains("Global Namespace"));
  DiagnosticReport compatibleReport=new DiagnosticReport(mismatchFacts,Collections.emptyList(),"root_problem");
  check(!compatibleReport.json.contains("namespace")&&!compatibleReport.json.contains("ROOT_NAMESPACE"));
  String checklist=FirstUseCheck.summary(f,true,null);check(checklist.contains("命名空間不符"));
  f.put("last_phase","ON");check(FirstUseCheck.summary(f,false,null).contains("依即時狀態確認"));
  Map<String,String> fresh=DiagnosticReport.emptyFacts();check(FirstUseCheck.summary(fresh,false,null).contains("檢查 Root"));
  for(String api:new String[]{"31","34","30"}){Map<String,String> next=sample();next.put("android_api",api);check(advice(next).contains("Android／API 尚未支援"));}
  Map<String,String> phone=sample();phone.put("abi","arm64-v8a");check(advice(phone).contains("不能保證此手機可用"));
  for(String root:new String[]{"unavailable","denied_or_incompatible","timeout","not_checked","error"}){Map<String,String> next=sample();next.put("root",root);check(!advice(next).equals(advice(f)));check(!advice(next).contains("系統未 Root"));}
  Map<String,String> game=sample();game.put("game_code","1793360008");check(advice(game).contains("未精確配對"));
  game.put("game_version","158.0");game.put("game_code","1794902053");
  check(!advice(game).contains("未精確配對"));check(FirstUseCheck.summary(game,false,null).contains("158.0／版本代碼符合"));
  game.put("game_code","01794902053");check(advice(game).contains("未精確配對"));
  game.put("game_version","158.1");game.put("game_code","1795053102");
  check(!advice(game).contains("未精確配對"));check(FirstUseCheck.summary(game,false,null).contains("158.1／版本代碼符合"));
  game.put("android_api","32");
  String conflict=FirstUseCheck.summary(game,false,FirstUseCheck.CONTROL_CENTER_CONFLICT);
  check(conflict.contains("本次 Root 檢查通過")&&conflict.contains("158.1／版本代碼符合"));
  check(conflict.contains("偵測到已安裝控制中心")&&conflict.contains("獨立模擬器")&&!conflict.contains("回工具頁選擇功能"));
  check(!new DiagnosticReport(game,Collections.emptyList(),"cannot_enable").json.contains("控制中心"));
  game.put("game_code","1794902053");check(advice(game).contains("未精確配對"));
  Map<String,String> missing=sample();missing.put("game_version","missing");check(advice(missing).contains("未找到 Pikmin Bloom"));
  Map<String,String> unknown=sample();unknown.put("last_phase","UNKNOWN");check(advice(unknown).contains("不要刪除紀錄"));
  Map<String,String> leak=sample();leak.put("account","private@example.invalid");rejected(()->new DiagnosticReport(leak,Collections.emptyList(),"other"));
  for(String value:new String[]{"private@example.invalid","Bearer token","/data/user/0/player","127.0.0.1","grant\nsecret"}){Map<String,String> next=sample();next.put("root",value);rejected(()->new DiagnosticReport(next,Collections.emptyList(),"other"));}
  rejected(()->new DiagnosticReport(f,Arrays.asList("RAW_COMMAND_OUTPUT"),"other"));
  rejected(()->new DiagnosticReport(f,Collections.emptyList(),"free text"));
  rejected(()->new DiagnosticReport("../outside",f,Collections.emptyList(),"other"));
  for(String endpoint:new String[]{"","http://reports.example.org/v1/reports","https://u:p@reports.example.org/v1/reports","https://localhost/v1/reports","https://127.0.0.1/v1/reports","https://reports.example.org/v1/reports?token=x","https://reports.example.org/other","https://reports.example.org:8443/v1/reports"})check(!DiagnosticEndpoint.allowed(endpoint));
  check(!DiagnosticEndpoint.allowed("https://reports.example.org/v1/reports"));check(DiagnosticEndpoint.allowed(DiagnosticEndpoint.URL));check(DiagnosticEndpoint.configured());
  check(DiagnosticReport.receipt("{\"status\":\"accepted\",\"report_id\":\""+report.id+"\"}",report.id));
  check(DiagnosticReport.receipt("{ \"report_id\": \""+report.id+"\", \"status\": \"accepted\" }",report.id));
  for(String body:new String[]{"{}","{\"status\":\"accepted\",\"report_id\":\"wrong\"}","{\"status\":\"accepted\",\"report_id\":\""+report.id+"\",\"extra\":1}","{\"status\":\"rejected\",\"status\":\"accepted\",\"report_id\":\""+report.id+"\"}"})check(!DiagnosticReport.receipt(body,report.id));
  try{DiagnosticUploader.send(report,false);throw new AssertionError("upload without consent");}catch(java.io.IOException expected){check(true);}
  check(!DiagnosticEndpoint.allowed(DiagnosticEndpoint.URL+"?next=evil"));
  if(args.length>0)Files.write(Paths.get(args[0]),new DiagnosticReport(report.id,f,readiness,"cannot_enable").json.getBytes(StandardCharsets.UTF_8));
  System.out.println("DiagnosticPolicyTest: "+checks+" privacy/advice checks; fixture contains synthetic data only");
 }
}
