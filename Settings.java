package dev.lynui;
import java.util.*;

public final class Settings {
 public static final String[] NAMES={"Watermark","ArrayList","TargetHUD","Particles","JumpCircles","Trails","Custom Crosshair","WorldColor","Ambience","Custom Hotbar","ArmorHUD","KeyStrokes","Custom Scoreboard","Notifications","Player Status","Item Durability","Coordinates","Effect Timers","Performance","Friends HUD","Logo","Combat Status","Keybinds","Item Helper","Inventory HUD","CPS","Clock","Speed","Sprint Particles","Landing Circles"};
 public static final Set<String> HUD=Set.of("Watermark","ArrayList","TargetHUD","Custom Crosshair","Custom Hotbar","ArmorHUD","KeyStrokes","Custom Scoreboard","Notifications","Player Status","Item Durability","Coordinates","Effect Timers","Performance","Friends HUD","Logo","Combat Status","Keybinds","Item Helper","Inventory HUD","CPS","Clock","Speed");
 public static final class Module {
  public boolean enabled=false,gradient=true,shadow=true,glow=false;
  public String color="#A780FF",color2="#59CAFF";
  public int bind=-1,style=0; public boolean hold=false;
  public int opacity=210,x=-1,y=-1,radius=7,blur=2,amount=5;
  public float scale=1,speed=1;
  public void normalize(){bind=validBind(bind)?bind:-1;style=clamp(style,0,3);opacity=clamp(opacity,0,255);radius=clamp(radius,0,16);blur=clamp(blur,0,8);amount=clamp(amount,1,16);scale=finite(scale,.6f,2,1);speed=finite(speed,.25f,3,1);color=hex(color,"#A780FF");color2=hex(color2,"#59CAFF");x=clamp(x,-1,10000);y=clamp(y,-1,10000);}
 }
 public static final class HandPose {
  public float x,y,z,rotation; public float scale=1;
  public void normalize(){x=finite(x,-.5f,.5f,0);y=finite(y,-.5f,.5f,0);z=finite(z,-.5f,.5f,0);rotation=finite(rotation,-45,45,0);scale=finite(scale,.6f,1.4f,1);}
  public static HandPose from(float x,float y,float z,float scale,float rotation){var p=new HandPose();p.x=x;p.y=y;p.z=z;p.scale=scale;p.rotation=rotation;p.normalize();return p;}
 }
 public HandPose leftHand,rightHand; public HandPose pose(boolean right){return right?rightHand:leftHand;}
 public static boolean physicalRight(boolean mainArmRight,boolean mainHand){return mainArmRight==mainHand;}
 public Map<String,Module> modules=new LinkedHashMap<>();
 public int menuBind=344; public int[] slotBinds={-1,-1,-1,-1,-1,-1,-1,-1,-1}; public boolean chatHud=true,uniformFont=true; public float handRotation=0,cosmeticScale=1,cosmeticOffset=0; public String cosmeticColor="#A780FF";
 public int designRevision=0; public String language="ru"; public String theme="Graphite"; public boolean menuBlur=false; public boolean crispMenu=true,gridSnap=true,handEnabled=false; public String menuAccent="#8FAEFF",menuAccent2="#B6C7FF",menuBase="#111216",friendColor="#55E6B0",cosmetic="None",performance="Balanced"; public int menuOpacity=248,menuRadius=12; public float handX=0,handY=0,handZ=0,handScale=1; public List<String> friends=new ArrayList<>(); public float menuSpeed=1; public int menuBlurStrength=5;
 public void normalize(){if(leftHand==null)leftHand=HandPose.from(handX,handY,handZ,handScale,handRotation);if(rightHand==null)rightHand=HandPose.from(handX,handY,handZ,handScale,handRotation);leftHand.normalize();rightHand.normalize();if(designRevision<2){designRevision=2;menuAccent="#EEEEEE";menuAccent2="#FFFFFF";menuBase="#0D0F10";menuRadius=7;menuOpacity=255;uniformFont=true;theme="Mono";if(modules!=null)for(var e:modules.entrySet()){Module m=e.getValue();if(m!=null&&HUD.contains(e.getKey())){m.color="#EEEEEE";m.color2="#EEEEEE";m.gradient=false;m.glow=false;m.shadow=false;m.radius=4;m.blur=0;m.opacity=240;}}}if(language==null||!Set.of("en","ru","uk").contains(language))language="ru";if(!validBind(menuBind)||menuBind==-1||menuBind>=1002)menuBind=344;if(slotBinds==null||slotBinds.length!=9)slotBinds=new int[]{-1,-1,-1,-1,-1,-1,-1,-1,-1};for(int i=0;i<9;i++)if(!validBind(slotBinds[i]))slotBinds[i]=-1;handRotation=finite(handRotation,-45,45,0);cosmeticScale=finite(cosmeticScale,.6f,1.5f,1);cosmeticOffset=finite(cosmeticOffset,-.3f,.3f,0);cosmeticColor=hex(cosmeticColor,"#A780FF");if(modules==null)modules=new LinkedHashMap<>();Map<String,Module> sorted=new LinkedHashMap<>();for(String n:NAMES){Module m=modules.get(n);if(m==null){m=new Module();m.enabled=Set.of("Watermark","KeyStrokes","Notifications").contains(n);if(HUD.contains(n)){m.color=m.color2="#EEEEEE";m.gradient=m.shadow=false;m.radius=4;m.blur=0;m.opacity=240;}}m.normalize();sorted.put(n,m);}modules=sorted;menuSpeed=finite(menuSpeed,.25f,3,1);menuBlurStrength=clamp(menuBlurStrength,0,10);if(theme==null)theme="Aurora"; if(!crispMenu){menuBlur=false;crispMenu=true;} menuAccent=hex(menuAccent,"#A780FF");menuAccent2=hex(menuAccent2,"#59CAFF");menuBase=hex(menuBase,"#111421");friendColor=hex(friendColor,"#55E6B0");menuOpacity=clamp(menuOpacity,180,255);menuRadius=clamp(menuRadius,0,20);handX=finite(handX,-.5f,.5f,0);handY=finite(handY,-.5f,.5f,0);handZ=finite(handZ,-.5f,.5f,0);handScale=finite(handScale,.6f,1.4f,1);if(cosmetic==null||!Set.of("None","Crown","Top Hat","Halo","Glasses").contains(cosmetic))cosmetic="None";if(performance==null||!Set.of("FPS","Balanced","Quality").contains(performance))performance="Balanced";if(friends==null)friends=new ArrayList<>();friends=new ArrayList<>(friends.stream().filter(Objects::nonNull).filter(n->n.matches("[A-Za-z0-9_]{1,16}")).map(n->n.toLowerCase(Locale.ROOT)).distinct().limit(128).toList());}
 public void theme(String name,String a,String b){normalize();theme=name==null?"Aurora":name;menuAccent=hex(a,"#A780FF");menuAccent2=hex(b,"#59CAFF");for(Module m:modules.values()){m.color=hex(a,"#A780FF");m.color2=hex(b,"#59CAFF");}}
 public boolean friend(String n){return n!=null&&friends.contains(n.toLowerCase(Locale.ROOT));}
 public boolean addFriend(String n){if(n==null||!n.matches("[A-Za-z0-9_]{1,16}")||friend(n)||friends.size()>=128)return false;return friends.add(n.toLowerCase(Locale.ROOT));}
 public static boolean validBind(int n){return n==-1||n==32||n==39||(n>=44&&n<=57)||n==59||n==61||(n>=65&&n<=93)||n==96||(n>=256&&n<=269)||(n>=280&&n<=284)||(n>=290&&n<=314)||(n>=320&&n<=336)||(n>=340&&n<=348)||(n>=1002&&n<=1007);}
 public static int clamp(int x,int a,int b){return Math.max(a,Math.min(b,x));}
 public static float finite(float x,float a,float b,float fallback){return Float.isFinite(x)?Math.max(a,Math.min(b,x)):fallback;}
 public static String hex(String s,String fallback){if(s!=null&&s.matches("#?[0-9a-fA-F]{6}"))return "#"+s.replace("#","").toUpperCase(Locale.ROOT);return fallback;}
 public static int rgb(String s){return Integer.parseInt(hex(s,"#A780FF").substring(1),16);}
}
