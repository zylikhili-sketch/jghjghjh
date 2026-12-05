package dev.lynui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import java.util.*;
final class Editor extends Screen {
 private String selected;private int dx,dy;private final Screen parent;
 Editor(Screen parent){super(Text.literal("Lynui HUD Editor"));this.parent=parent;}
 public void render(DrawContext d,int mx,int my,float delta){d.fill(0,0,width,height,0x50000000);Hud.render(d,client,true);Hud.bounds.forEach((name,r)->{int col=name.equals(selected)?0xff59caff:0x709a83ff;d.drawBorder(r.x(),r.y(),r.w(),r.h(),col);});d.drawCenteredTextWithShadow(textRenderer,"Drag | Right click: reset position | Esc: save",width/2,height-10,0xffffffff);}
 public boolean mouseClicked(double x,double y,int b){var entries=new ArrayList<>(Hud.bounds.entrySet());Collections.reverse(entries);for(var e:entries)if(e.getValue().contains(x,y)){var m=Lynui.module(e.getKey());if(b==1){m.x=m.y=-1;Profiles.save();return true;}if(b==0){selected=e.getKey();dx=(int)x-e.getValue().x();dy=(int)y-e.getValue().y();return true;}}return super.mouseClicked(x,y,b);}
 public boolean mouseDragged(double x,double y,int b,double a,double z){if(selected!=null&&b==0){var m=Lynui.module(selected);var r=Hud.bounds.get(selected);m.x=Settings.clamp((int)x-dx,0,Math.max(0,width-(r==null?20:r.w())));m.y=Settings.clamp((int)y-dy,0,Math.max(0,height-(r==null?20:r.h())));return true;}return false;}
 public boolean mouseReleased(double x,double y,int b){if(selected!=null&&b==0){selected=null;Profiles.save();return true;}return super.mouseReleased(x,y,b);}
 public void close(){Profiles.save();client.setScreen(parent);}public boolean shouldPause(){return false;}
}
