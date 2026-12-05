package dev.lynui;
import java.util.*;
import java.util.function.*;
/** Shared layout and painter: used by Minecraft and the desktop preview. */
public final class MonoLayout {
 public static final String REV="MONO-064";
 public static final int W=760,H=500,TOP=76,BOTTOM=473,COL=363,LEFT=12,RIGHT=385;
 public static final int BG=0xff0d0f10,PANEL=0xff111314,ACTIVE=0xff181a1b,LINE=0xff242627,WHITE=0xffeeeeee,MUTED=0xffa0a2a3,OFF=0xff77797a;
 public static final String[] TABS={"Visuals","HUD","Binds","Cosmetics","Hands","Friends","Boost","Mods","Themes","Settings","Configs","Shaders"};
 public interface Paint {void box(int x,int y,int w,int h,int radius,int color);void text(String s,int x,int y,int size,int color,boolean bold,int limit);int width(String s,int size,boolean bold);void hit(int x,int y,int w,int h,Runnable r);void slide(int x,int y,int w,DoubleConsumer r);}
 public record Control(String title,String value,double fraction,Boolean state,Runnable action,DoubleConsumer change) { public static Control slider(String t,String v,double f,DoubleConsumer change){return new Control(t,v,f,null,null,change);} public static Control toggle(String t,boolean s,Runnable a){return new Control(t,"",0,s,a,null);} public static Control button(String t,String v,Runnable a){return new Control(t,v,0,null,a,null);} }
 public record Card(String name,String desc,boolean enabled,boolean expanded,List<Control> controls,Runnable toggle,Runnable expand) {int height(){return 55+(expanded?8+controls.size()*27:0);}}
 public record Frame(List<Card> left,List<Card> right,int leftScroll,int rightScroll,String category,String description,String search,boolean focused,String tab,String lang,Function<String,String> tr,Consumer<String> open,Runnable edit,Runnable filter,boolean enabledOnly){}
 static int content(List<Card> cards){return cards.stream().mapToInt(c->c.height()+7).sum();}
 public static int maxScroll(List<Card> cards){return Math.max(0,content(cards)-(BOTTOM-TOP));}
 public static void draw(Paint p,Frame f){p.box(0,0,W,H,15,BG);p.box(1,1,W-2,H-2,14,BG);
  p.box(12,9,67,24,5,PANEL);p.text("LYNUI",19,15,12,WHITE,true,58);
  for(int i=0;i<TABS.length;i++){String t=TABS[i];int x=83+i*55;boolean active=t.equals(f.tab);p.box(x,9,53,24,4,active?0xff303233:PANEL);String label=f.tr.apply(t);if(p.width(label,8,active)>47){label=switch(t){case "Cosmetics"->f.lang.equals("uk")?"Аксес.":f.lang.equals("ru")?"Аксес.":"Cosmetic";case "Boost"->f.lang.equals("en")?"Boost":"FPS";case "Settings"->f.lang.equals("en")?"Settings": "⚙";case "Configs"->f.lang.equals("en")?"Configs":"Конфіг";default->label;};}p.text(label,x+3,17,8,active?WHITE:MUTED,active,47);p.hit(x,9,53,24,()->f.open.accept(t));}
  p.box(12,40,492,28,5,PANEL);p.text(f.category,23,48,11,WHITE,true,155);p.text(f.description,180,49,9,MUTED,false,314);
  p.box(511,40,237,28,5,PANEL);p.text(f.search.isEmpty()?f.tr.apply("Search modules..."):f.search,522,48,10,f.search.isEmpty()?MUTED:WHITE,false,205);p.box(734,49,7,7,4,MUTED);p.box(736,51,3,3,2,PANEL);if(f.focused)p.box(522+Math.min(203,p.width(f.search,10,false)),48,1,13,0,WHITE);
  column(p,f.left,LEFT,f.leftScroll);column(p,f.right,RIGHT,f.rightScroll);
  p.box(12,480,736,13,3,PANEL);p.text("0.6.5  /  Fabric 1.21.1",18,482,8,MUTED,false,170);p.text(f.tr.apply("Enabled only")+": "+(f.enabledOnly?"ON":"OFF"),245,482,8,MUTED,false,150);p.hit(238,478,170,20,f.filter);p.text(f.tr.apply("Edit HUD"),654,482,8,WHITE,true,88);p.hit(645,478,103,20,f.edit);
 }
 private static void column(Paint p,List<Card> cards,int x,int offset){int y=TOP-Math.max(0,offset);for(Card c:cards){int hh=c.height();if(y+hh>TOP&&y<BOTTOM){int a=Math.max(y,TOP),b=Math.min(y+hh,BOTTOM);p.box(x,a,COL,b-a,6,LINE);p.box(x+1,a+1,COL-2,b-a-2,5,c.enabled?ACTIVE:PANEL);
  if(y>=TOP&&y+55<=BOTTOM){p.text(c.name,x+13,y+11,12,c.enabled?WHITE:OFF,true,COL-49);p.text(c.desc,x+13,y+29,9,c.enabled?MUTED:OFF,false,COL-29);p.text("⚙",x+COL-24,y+10,13,c.enabled?WHITE:OFF,true,20);p.box(x+COL-7,y+5,2,2,1,c.enabled?WHITE:OFF);p.hit(x+3,y+3,COL-34,49,c.toggle);p.hit(x+COL-30,y+3,27,49,c.expand);}
  if(c.expanded){int line=y+54;if(line>=TOP&&line<BOTTOM)p.box(x+1,line,COL-2,1,0,LINE);int cy=y+62;for(Control control:c.controls){if(cy>=TOP&&cy+25<=BOTTOM){p.text(control.title,x+13,cy+1,10,WHITE,false,COL-88);if(control.change!=null){int vx=x+COL-13-p.width(control.value,10,false);p.text(control.value,vx,cy+1,10,WHITE,false,65);int sx=x+13,sw=COL-26,sy=cy+18;int fill=(int)Math.round(Math.max(0,Math.min(1,control.fraction))*sw);p.box(sx,sy,sw,3,2,0xff303233);p.box(sx,sy,fill,3,2,WHITE);p.box(sx+fill-3,sy-2,7,7,4,WHITE);p.box(sx+fill-2,sy-1,5,5,3,BG);p.slide(sx,sy-4,sw,control.change);}else if(control.state!=null){int sx=x+COL-31;p.box(sx,cy+3,18,10,5,control.state?WHITE:0xff343637);p.box(sx+(control.state?9:2),cy+4,8,8,4,control.state?BG:OFF);p.hit(x+5,cy,COL-10,23,control.action);}else{int ww=Math.min(COL-145,Math.max(52,p.width(control.value,9,false)+12));int bx=x+COL-13-ww;p.box(bx,cy,ww,18,3,WHITE);p.text(control.value,bx+5,cy+4,9,BG,true,ww-10);p.hit(x+5,cy,COL-10,23,control.action);}}cy+=27;}}
 }y+=hh+7;}int max=maxScroll(cards);if(max>0){int xx=x+COL-2,track=BOTTOM-TOP;int size=Math.max(16,track*track/Math.max(track,content(cards)));p.box(xx,TOP,2,track,1,0xff1c1e1f);p.box(xx,TOP+(track-size)*Math.min(max,offset)/max,2,size,1,0xff555758);}}
}
