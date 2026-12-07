package dev.ody.seedpreview;
import android.content.Context;
import android.util.AtomicFile;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
/** A small enum-only local ring; never stores raw commands, names, IDs or diagnostics. */
final class DiagnosticStore {
 static AtomicFile file(Context c){return new AtomicFile(new File(c.getFilesDir(),"diagnostic-events.txt"));}
 private static AtomicFile waitFile(Context c){return new AtomicFile(new File(c.getFilesDir(),"readiness-wait.txt"));}
 static WaitDiagnostic waitDiagnostic(Context c){
  try(InputStream in=waitFile(c).openRead()){
   byte[] bytes=new byte[64];int n=in.read(bytes);
   if(n<0||n==bytes.length||in.read()!=-1)return null;
   return WaitDiagnostic.parse(new String(bytes,0,n,StandardCharsets.US_ASCII));
  }catch(IOException ignored){return null;}
 }
 static void clearWait(Context c){waitFile(c).delete();}
 static void saveWait(Context c,WaitDiagnostic wait){
  AtomicFile f=waitFile(c);FileOutputStream out=null;
  try{
   out=f.startWrite();out.write(wait.encode().getBytes(StandardCharsets.US_ASCII));f.finishWrite(out);
  }catch(IOException ignored){if(out!=null)f.failWrite(out);}
 }
 static List<String> events(Context c){
  try(InputStream in=file(c).openRead()){ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] b=new byte[512];int n;while((n=in.read(b))!=-1){if(out.size()+n>2048)return new ArrayList<>();out.write(b,0,n);}List<String> list=new ArrayList<>();for(String s:new String(out.toByteArray(),StandardCharsets.US_ASCII).split("\n")){if(s.isEmpty())continue;if(!DiagnosticReport.oneOf(ActivationCheck.uploadEvent(s),DiagnosticReport.EVENTS)||list.size()==16)return new ArrayList<>();list.add(s);}return list;}catch(Exception e){return new ArrayList<>();}
 }
 static synchronized void record(Context c,String event){
  if(!DiagnosticReport.oneOf(event,DiagnosticReport.EVENTS))return;
  append(c,events(c),event);
 }
 static synchronized void recordActivation(Context c,ActivationCheck check){
  List<String> list=events(c);
  if(!check.name().equals(ActivationCheck.latest(list)))append(c,list,check.name());
 }
 private static void append(Context c,List<String> list,String event){
  AtomicFile f=file(c);FileOutputStream out=null;
  try{list.add(event);while(list.size()>16)list.remove(0);out=f.startWrite();for(String s:list)out.write((s+"\n").getBytes(StandardCharsets.US_ASCII));f.finishWrite(out);}catch(Exception ignored){if(out!=null)f.failWrite(out);}
 }
 static String lastPhase(Context c){List<String> events=events(c);for(int i=events.size()-1;i>=0;i--){String s=events.get(i);if(s.startsWith("ENABLE_")&&!s.equals("ENABLE_BEGIN"))return s.substring(7);}return "unknown";}
}
