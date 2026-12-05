package dev.lynui;
import java.util.*;
public final class Diagnostics {
 private static final Map<String,String> failures=new LinkedHashMap<>();
 public static void record(String name,RuntimeException error){String msg=error.getClass().getSimpleName()+": "+error.getMessage();if(!Objects.equals(failures.put(name,msg),msg)){System.err.println("[Lynui 0.6.5] "+name+": "+msg);error.printStackTrace();}}
 public static void run(String name,Runnable task){try{task.run();}catch(RuntimeException e){record(name,e);}}
 static String summary(){return failures.isEmpty()?"No recorded errors":failures.size()+" errors";}
 static String report(){return failures.isEmpty()?"No recorded errors (not a runtime certification)":String.join("; ",failures.keySet())+" / latest.log";}
}
