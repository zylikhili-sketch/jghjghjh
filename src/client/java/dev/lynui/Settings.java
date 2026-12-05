package dev.lynui;
import java.util.*;

public final class Settings {
 public static final String[] NAMES={"Watermark","ArrayList","TargetHUD","Particles","JumpCircles","Trails","Custom Crosshair","WorldColor","Ambience","Custom Hotbar","ArmorHUD","KeyStrokes","Custom Scoreboard","Notifications"};
 public static final Set<String> HUD=Set.of("Watermark","ArrayList","TargetHUD","Custom Crosshair","Custom Hotbar","ArmorHUD","KeyStrokes","Custom Scoreboard","Notifications");
 public static final class Module {
  public boolean enabled=false,gradient=true,shadow=true,glow=false;
  public String color="#A780FF",color2="#59CAFF";
  public int opacity=210,x=-1,y=-1,radius=7,blur=2,amount=5;
  public float scale=1,speed=1;
  public void normalize(){opacity=clamp(opacity,0,255);radius=clamp(radius,0,16);blur=clamp(blur,0,8);amount=clamp(amount,1,16);scale=finite(scale,.6f,2,1);speed=finite(speed,.25f,3,1);color=hex(color,"#A780FF");color2=hex(color2,"#59CAFF");x=clamp(x,-1,10000);y=clamp(y,-1,10000);}
 }
 public Map<String,Module> modules=new LinkedHashMap<>();
 public String theme="Aurora"; public boolean menuBlur=true; public float menuSpeed=1; public int menuBlurStrength=5;
 public void normalize(){if(modules==null)modules=new LinkedHashMap<>();Map<String,Module> sorted=new LinkedHashMap<>();for(String n:NAMES){Module m=modules.get(n);if(m==null){m=new Module();m.enabled=Set.of("Watermark","KeyStrokes","Notifications").contains(n);}m.normalize();sorted.put(n,m);}modules=sorted;menuSpeed=finite(menuSpeed,.25f,3,1);menuBlurStrength=clamp(menuBlurStrength,0,10);if(theme==null)theme="Aurora";}
 public void theme(String name,String a,String b){normalize();theme=name==null?"Aurora":name;for(Module m:modules.values()){m.color=hex(a,"#A780FF");m.color2=hex(b,"#59CAFF");}}
 public static int clamp(int x,int a,int b){return Math.max(a,Math.min(b,x));}
 public static float finite(float x,float a,float b,float fallback){return Float.isFinite(x)?Math.max(a,Math.min(b,x)):fallback;}
 public static String hex(String s,String fallback){if(s!=null&&s.matches("#?[0-9a-fA-F]{6}"))return "#"+s.replace("#","").toUpperCase(Locale.ROOT);return fallback;}
 public static int rgb(String s){return Integer.parseInt(hex(s,"#A780FF").substring(1),16);}
}
