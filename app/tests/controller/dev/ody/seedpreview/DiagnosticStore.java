package dev.ody.seedpreview;
import android.content.Context;
final class DiagnosticStore {
 static final java.util.Map<Context,ActivationCheck> checks=new java.util.HashMap<>();
 static final java.util.Map<Context,WaitDiagnostic> waits=new java.util.HashMap<>();
 static void clearWait(Context c){waits.remove(c);}
 static void saveWait(Context c,WaitDiagnostic wait){waits.put(c,wait);}
 static void record(Context c,String event){}
 static void recordActivation(Context c,ActivationCheck check){checks.put(c,check);}
}
