package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.text.Text;
import java.util.*;

public final class Hud {
 public record Rect(int x,int y,int w,int h){public boolean contains(double a,double b){return a>=x&&a<x+w&&b>=y&&b<y+h;}}
 private record Notice(String text,long time){} private static final ArrayDeque<Notice> notices=new ArrayDeque<>();
 static final Map<String,Rect> bounds=new LinkedHashMap<>();
 static List<Text> score=List.of(); static long scoreTime; private static LivingEntity lastTarget;private static long lastSeen,lastHpFrame;private static float displayedHp; static void reset(){score=List.of();scoreTime=0;notices.clear();bounds.clear();lastTarget=null;lastSeen=lastHpFrame=0;displayedHp=0;}
 public static void scoreboard(List<Text> rows){score=List.copyOf(rows);scoreTime=System.currentTimeMillis();}
 static void notify(String text){if(notices.size()>=5)notices.removeFirst();notices.add(new Notice(text,System.currentTimeMillis()));}
 static String[] keys={"W","A","S","D","SPACE","LMB","RMB"};
 static List<String> active(MinecraftClient c){return Lynui.config.modules.entrySet().stream().filter(e->Binds.active(e.getKey(),e.getValue())).map(Map.Entry::getKey).sorted(Comparator.comparingInt((String s)->Ui.width(c.textRenderer,Ui.tr(s))).reversed()).toList();}
 static int ping(MinecraftClient c){if(c.getNetworkHandler()==null||c.player==null)return 0;var e=c.getNetworkHandler().getPlayerListEntry(c.player.getUuid());return e==null?0:e.getLatency();}
 static void txt(DrawContext d,MinecraftClient c,String s,int x,int y,int color){Ui.text(d,c.textRenderer,Ui.tr(s),x,y,color);}
 static void bar(DrawContext d,int x,int y,int w,int h,float value,Settings.Module m){Ui.rounded(d,x,y,w,h,2,0xff303233);Ui.gradient(d,x,y,Math.round(w*Math.max(0,Math.min(1,value))),h,m);}
 static LivingEntity target(MinecraftClient c){return c.player!=null&&c.crosshairTarget instanceof EntityHitResult e&&e.getEntity() instanceof LivingEntity l&&l.isAlive()&&c.player.canSee(l)?l:null;}
 static int textWidth(MinecraftClient c,List<String> lines){return lines.stream().mapToInt(s->Ui.width(c.textRenderer,Ui.tr(s))).max().orElse(0);}
 public static void render(DrawContext d,MinecraftClient c,boolean preview){render(d,c,preview,preview);}
 static void render(DrawContext d,MinecraftClient c,boolean preview,boolean all){bounds.clear();int sw=d.getScaledWindowWidth(),sh=d.getScaledWindowHeight();for(String name:Settings.NAMES){var m=Lynui.module(name);if(!Settings.HUD.contains(name)||(!Binds.active(name,m)&&!all))continue;Diagnostics.run(name,()->draw(d,c,preview,name,m,sw,sh));}}
 private static void draw(DrawContext d,MinecraftClient c,boolean preview,String n,Settings.Module m,int sw,int sh){int w=110,h=22,ax=8,ay=8;List<String> lines=List.of();LivingEntity t=null;long now=System.currentTimeMillis();
  switch(n){
   case "Watermark"->{lines=List.of("LYNUI  |  "+c.getCurrentFps()+" FPS  |  "+ping(c)+" ms");w=textWidth(c,lines)+16;h=17;}
   case "ArrayList"->{lines=active(c);if(lines.isEmpty()&&preview)lines=List.of("Watermark","Trails");if(lines.isEmpty())return;w=textWidth(c,lines)+20;h=10+lines.size()*12;ax=sw-Math.round(w*m.scale)-8;ay=8;}
   case "Keybinds"->{lines=Binds.lines();if(lines.isEmpty()){if(!preview)return;lines=List.of("No bindings");}w=Math.max(110,textWidth(c,lines)+24);h=23+lines.size()*12;ax=sw-w-8;ay=42;}
   case "Item Helper"->{lines=ItemCounts.lines(c);w=Math.max(130,textWidth(c,lines)+18);h=10+lines.size()*12;ax=sw-w-8;ay=sh-100;}
   case "Inventory HUD"->{w=168;h=66;ax=sw/2-84;ay=sh-110;}
   case "CPS"->{lines=List.of("LMB "+Binds.cps(false)+"  RMB "+Binds.cps(true));w=textWidth(c,lines)+18;h=23;ax=8;ay=122;}
   case "Clock"->{lines=List.of(java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")));w=65;h=23;ax=8;ay=147;}
   case "Speed"->{lines=List.of(String.format(Locale.ROOT,Ui.tr("Speed %.1f b/s"),c.player==null?0:c.player.getVelocity().horizontalLength()*20));w=textWidth(c,lines)+18;h=23;ax=8;ay=172;}
   case "TargetHUD"->{t=target(c);if(!preview){if(t!=null){if(t!=lastTarget){displayedHp=t.getHealth()/Math.max(1,t.getMaxHealth());lastHpFrame=now;}lastTarget=t;lastSeen=now;}else if(lastTarget!=null&&lastTarget.isAlive()&&now-lastSeen<650)t=lastTarget;if(t==null){lastTarget=null;return;}}w=Math.max(m.style==3?112:142,t==null?0:Ui.width(c.textRenderer,t.getName().getString())+30);h=m.style==1?28:m.style==3?36:47;ax=sw/2+20;ay=sh/2+22;}
   case "Custom Crosshair"->{if(!preview&&(c.player==null||c.player.isSpectator()||!c.options.getPerspective().isFirstPerson()))return;w=25;h=25;ax=sw/2-Math.round(w*m.scale)/2;ay=sh/2-Math.round(h*m.scale)/2;}
   case "Custom Hotbar"->{w=231;h=25;ax=sw/2-Math.round(w*m.scale)/2;ay=sh-Math.round(h*m.scale)-3;if(!preview&&(c.player==null||c.player.isSpectator()))return;}
   case "ArmorHUD"->{w=110;h=37;ax=8;ay=sh-82;}
   case "KeyStrokes"->{w=114;h=78;ax=8;ay=45;}
   case "Custom Scoreboard"->{if(now-scoreTime>350||score.isEmpty()){if(!preview)return;lines=List.of("FunTime / Preview","Example line","Example value");}else lines=score.stream().map(Text::getString).toList();w=Math.max(105,textWidth(c,lines)+18);h=10+lines.size()*12;ax=sw-Math.round(w*m.scale)-8;ay=sh/2-Math.round(h*m.scale)/2;}
   case "Logo"->{w=29;h=29;ax=8;ay=sh/2-40;}
   case "Combat Status"->{if(c.player==null&&!preview)return;w=Math.max(112,Ui.width(c.textRenderer,Ui.tr("Attack cooldown"))+16);h=36;ax=sw/2+18;ay=sh/2-48;}
   case "Player Status"->{if(c.player==null&&!preview)return;lines=c.player==null?List.of("Health 20 / 20","Food 20 / 20","Armor 12"):List.of(String.format(Locale.ROOT,"Health %.1f / %.1f",c.player.getHealth(),c.player.getMaxHealth()),"Food "+c.player.getHungerManager().getFoodLevel()+" / 20","Armor "+c.player.getArmor());ax=8;ay=sh/2;w=Math.max(112,textWidth(c,lines)+18);h=10+lines.size()*12;}
   case "Coordinates"->{if(c.player==null&&!preview)return;lines=c.player==null?List.of("XYZ 0 / 64 / 0"):List.of(String.format(Locale.ROOT,"XYZ %d / %d / %d",c.player.getBlockX(),c.player.getBlockY(),c.player.getBlockZ()));ax=8;ay=sh-35;w=textWidth(c,lines)+18;h=23;}
   case "Effect Timers"->{if(c.player!=null)lines=c.player.getStatusEffects().stream().limit(8).map(e->e.getEffectType().value().getName().getString()+" "+(e.getAmplifier()+1)+"  "+(e.getDuration()<0?"∞":String.format(Locale.ROOT,"%d:%02d",e.getDuration()/1200,(e.getDuration()/20)%60))).toList();if(lines.isEmpty()){if(!preview)return;lines=List.of("Effect  1:00");}ax=sw-145;ay=sh/2+60;w=Math.max(120,textWidth(c,lines)+24);h=23+lines.size()*12;}
   case "Item Durability"->{if(c.player==null&&!preview)return;var stack=c.player==null?ItemStack.EMPTY:c.player.getMainHandStack();lines=stack.isDamageable()?List.of(stack.getName().getString(),(stack.getMaxDamage()-stack.getDamage())+" / "+stack.getMaxDamage()):List.of("Held item",preview?"100 / 100":"No durability");ax=sw/2+118;ay=sh-65;w=Math.max(115,textWidth(c,lines)+18);h=36;}
   case "Performance"->{lines=List.of("FPS  "+c.getCurrentFps(),"Frame  "+String.format(Locale.ROOT,"%.1f ms",1000.0/Math.max(1,c.getCurrentFps())),"RAM  "+((Runtime.getRuntime().totalMemory()-Runtime.getRuntime().freeMemory())/1048576)+" MB");ax=8;ay=sh/2+45;w=Math.max(112,textWidth(c,lines)+18);h=46;}
   case "Friends HUD"->{lines=Lynui.config.friends.stream().limit(8).map(friend->"+ "+friend).toList();if(lines.isEmpty()){if(!preview)return;lines=List.of("Friends / preview");}ax=sw-130;ay=75;w=Math.max(110,textWidth(c,lines)+18);h=10+lines.size()*12;}
   case "Notifications"->{while(!notices.isEmpty()&&now-notices.peekFirst().time>3500)notices.removeFirst();if(notices.isEmpty()&&!preview)return;lines=notices.isEmpty()?List.of("Lynui ready"):notices.stream().map(Notice::text).toList();w=Math.max(120,textWidth(c,lines)+18);h=lines.size()*26;ax=sw-Math.round(w*m.scale)-8;ay=sh-Math.round(h*m.scale)-55;}
  }
  if(sw<=0||sh<=0)return;float scale=Math.min(m.scale,Math.min(sw/(float)w,sh/(float)h));int rw=Math.round(w*scale),rh=Math.round(h*scale);int x=Settings.clamp(m.x<0?ax:m.x,0,Math.max(0,sw-rw)),y=Settings.clamp(m.y<0?ay:m.y,0,Math.max(0,sh-rh));bounds.put(n,new Rect(x,y,rw,rh));var matrices=d.getMatrices();matrices.push();matrices.translate(x,y,0);matrices.scale(scale,scale,1);try {
  int accent=Ui.accent(m,0),white=0xffeeeeee;
  switch(n){
   case "Logo"->{Ui.panel(d,0,0,w,h,m);Ui.logo(d,3,3);}
   case "Combat Status"->{Ui.panel(d,0,0,w,h,m);float charge=c.player==null?.75f:c.player.getAttackCooldownProgress(0);txt(d,c,"Attack cooldown",8,7,white);txt(d,c,Math.round(charge*100)+"%",8,19,accent);bar(d,37,21,w-45,4,charge,m);}
   case "Custom Crosshair"->{int z=12,g=1+(m.amount-1)/2,len=Math.min(5,11-g);int a=Ui.alpha(accent,m.opacity);d.fill(z-g-len,z,z-g,z+1,a);d.fill(z+g+1,z,z+g+len+1,z+1,a);d.fill(z,z-g-len,z+1,z-g,a);d.fill(z,z+g+1,z+1,z+g+len+1,a);d.fill(z,z,z+1,z+1,a);}
   case "Notifications"->{int i=0;for(String s:lines){float age=notices.isEmpty()?1:Math.max(0,(now-notices.stream().skip(i).findFirst().orElseThrow().time)*m.speed/180f);float out=notices.isEmpty()?1:Math.max(0,(3500-(now-notices.stream().skip(i).findFirst().orElseThrow().time))*m.speed/180f);int off=preview?0:Math.round((1-Ui.ease(Math.min(age,out)))*w);Ui.panel(d,off,i*26,w,23,m);txt(d,c,s,off+8,i*26+9,white);i++;}}
   case "Watermark"->{Ui.panel(d,0,0,w,h,m);txt(d,c,lines.getFirst(),7,4,white);}
   case "Keybinds","Effect Timers"->{Ui.panel(d,0,0,w,h,m);String label=Ui.tr(n);txt(d,c,label,(w-Ui.width(c.textRenderer,label))/2,4,white);d.fill(5,16,w-5,17,0xff292b2c);for(int i=0;i<lines.size();i++){String line=lines.get(i);int split=line.lastIndexOf("  ");if(split<0){txt(d,c,line,8,21+i*12,white);continue;}String left=line.substring(0,split),right=line.substring(split+2);txt(d,c,left,8,21+i*12,white);txt(d,c,right,w-7-Ui.width(c.textRenderer,right),21+i*12,0xffaaaaaa);}}
   case "Inventory HUD"->{Ui.panel(d,0,0,w,h,m);if(c.player!=null)for(int i=9;i<36;i++){int xx=3+(i%9)*18,yy=6+((i-9)/9)*18;var stack=c.player.getInventory().getStack(i);d.drawItem(stack,xx,yy);d.drawItemInSlot(c.textRenderer,stack,xx,yy);}}
   case "TargetHUD"->{Ui.panel(d,0,0,w,h,m);boolean friend=t instanceof net.minecraft.entity.player.PlayerEntity && Lynui.config.friend(t.getName().getString());txt(d,c,t==null?"Visible target":(friend?"+ ":"")+t.getName().getString(),8,8,friend?0xff000000|Settings.rgb(Lynui.config.friendColor):white);float hp=t==null?.75f:t.getHealth()/Math.max(1,t.getMaxHealth());if(!preview&&t!=null){float dt=Math.max(0,Math.min(.1f,(now-lastHpFrame)/1000f));displayedHp+=(hp-displayedHp)*(1-(float)Math.exp(-dt*12*m.speed));lastHpFrame=now;hp=displayedHp;}if(m.style!=1)txt(d,c,t==null?"Preview":String.format(Locale.ROOT,"HP %.1f / %.1f",t.getHealth(),t.getMaxHealth()),8,20,accent);if(m.style==2)Ui.gradient(d,8,h-12,w-16,2,m);bar(d,8,h-8,w-16,m.style==1?3:4,hp,m);}
   case "KeyStrokes"->{Ui.panel(d,0,0,w,h,m);boolean[] down={c.options.forwardKey.isPressed(),c.options.leftKey.isPressed(),c.options.backKey.isPressed(),c.options.rightKey.isPressed(),c.options.jumpKey.isPressed(),c.options.attackKey.isPressed(),c.options.useKey.isPressed()};String[] keys=java.util.stream.Stream.of(c.options.forwardKey,c.options.leftKey,c.options.backKey,c.options.rightKey,c.options.jumpKey,c.options.attackKey,c.options.useKey).map(k->k.getBoundKeyLocalizedText().getString()).toArray(String[]::new);int[][] r={{40,5,34,18},{5,25,34,18},{40,25,34,18},{75,25,34,18},{5,45,104,12},{5,59,51,14},{58,59,51,14}};for(int i=0;i<keys.length;i++){int[] a=r[i];Ui.rounded(d,a[0],a[1],a[2],a[3],3,down[i]?accent:0xff282930);String label=keys[i];while(label.length()>1&&Ui.width(c.textRenderer,label)>a[2]-4)label=label.substring(0,label.length()-1);txt(d,c,label,a[0]+(a[2]-Ui.width(c.textRenderer,label))/2,a[1]+(a[3]-8)/2,down[i]?0xff101322:white);}}
   case "ArmorHUD"->{Ui.panel(d,0,0,w,h,m);int i=0;if(c.player!=null)for(ItemStack stack:c.player.getArmorItems()){int xx=5+i++*26;d.drawItem(stack,xx+4,5);float hp=stack.isEmpty()?0:stack.isDamageable()?1-stack.getDamage()/(float)stack.getMaxDamage():1;bar(d,xx,27,23,3,hp,m);}}
   case "Custom Hotbar"->{Ui.panel(d,0,0,w,h,m);if(c.player!=null){var inv=c.player.getInventory();for(int i=0;i<9;i++){int xx=4+i*22;if(inv.selectedSlot==i)Ui.rounded(d,xx,3,21,20,4,Ui.alpha(accent,180));ItemStack s=inv.getStack(i);d.drawItem(s,xx+2,5);d.drawItemInSlot(c.textRenderer,s,xx+2,5);}d.drawItem(c.player.getOffHandStack(),207,5);d.drawItemInSlot(c.textRenderer,c.player.getOffHandStack(),207,5);}}
   case "Custom Scoreboard"->{Ui.panel(d,0,0,w,h,m);for(int i=0;i<lines.size();i++){if(now-scoreTime<=350&&!score.isEmpty())d.drawText(c.textRenderer,score.get(i),8,6+i*12,i==0?accent:white,false);else txt(d,c,lines.get(i),8,6+i*12,i==0?accent:white);}}
   default->{Ui.panel(d,0,0,w,h,m);for(int i=0;i<lines.size();i++)txt(d,c,lines.get(i),8,6+i*12,Ui.accent(m,i/(float)Math.max(1,lines.size()-1)));}
  }}finally{matrices.pop();}
 }
}
