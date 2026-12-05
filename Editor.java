package dev.lynui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import java.util.*;
final class Editor extends Screen {
 private String selected;private boolean dragging,all;private int dx,dy;private final Screen parent;
 Editor(Screen parent){super(Text.literal("Lynui HUD Studio"));this.parent=parent;}
 public void render(DrawContext d,int mx,int my,float delta){d.fill(0,0,width,height,0x50000000);if(Lynui.config.gridSnap){for(int i=0;i<width;i+=8)d.fill(i,0,i+1,height,0x183d536e);for(int i=0;i<height;i+=8)d.fill(0,i,width,i+1,0x183d536e);}d.fill(width/2,0,width/2+1,height,0x8059caff);d.fill(0,height/2,width,height/2+1,0x8059caff);Hud.render(d,client,true,all);Hud.bounds.forEach((name,r)->{int col=name.equals(selected)?Ui.menuAccent2():0x809a83ff;d.drawBorder(r.x(),r.y(),r.w(),r.h(),col);if(name.equals(selected))d.drawText(textRenderer,Ui.tr(name),r.x(),Math.max(0,r.y()-10),0xffffffff,true);});int ww=Math.min(width-8,292),x=(width-ww)/2;Ui.rounded(d,x,4,ww,25,6,0xf0181c2b);d.drawCenteredTextWithShadow(textRenderer,Ui.tr("HUD STUDIO   /   Drag  -  Scroll to scale"),width/2,8,0xffffffff);d.drawCenteredTextWithShadow(textRenderer,Ui.tr("Right click: reset  /  Esc: save"),width/2,18,0xffb7c7e4);Ui.rounded(d,width/2-70,31,140,16,4,0xff242627);d.drawCenteredTextWithShadow(textRenderer,Ui.tr(all?"Show enabled HUD":"Show all HUD"),width/2,35,0xffffffff);}
 private List<Map.Entry<String,Hud.Rect>> entries(){var entries=new ArrayList<>(Hud.bounds.entrySet());Collections.reverse(entries);return entries;}
 public boolean mouseClicked(double x,double y,int b){if(b==0&&x>=width/2-70&&x<=width/2+70&&y>=31&&y<47){all=!all;return true;}for(var e:entries())if(e.getValue().contains(x,y)){var m=Lynui.module(e.getKey());selected=e.getKey();if(b==1){m.x=m.y=-1;m.scale=1;Profiles.save();return true;}if(b==0){dragging=true;dx=(int)x-e.getValue().x();dy=(int)y-e.getValue().y();return true;}}return super.mouseClicked(x,y,b);}
 public boolean mouseDragged(double x,double y,int b,double a,double z){if(selected!=null&&dragging&&b==0){var m=Lynui.module(selected);var r=Hud.bounds.get(selected);m.x=HudPlacement.coordinate(x,dx,width,r==null?20:r.w(),Lynui.config.gridSnap);m.y=HudPlacement.coordinate(y,dy,height,r==null?20:r.h(),Lynui.config.gridSnap);return true;}return false;}
 public boolean mouseReleased(double x,double y,int b){if(dragging&&b==0){dragging=false;Profiles.save();return true;}return super.mouseReleased(x,y,b);}
 public boolean mouseScrolled(double x,double y,double hx,double vy){for(var e:entries())if(e.getValue().contains(x,y)){var m=Lynui.module(e.getKey());selected=e.getKey();m.scale=Settings.finite(m.scale+(float)Math.signum(vy)*.1f,.6f,2,1);Profiles.save();return true;}return false;}
 public void close(){Profiles.save();client.setScreen(parent);}@Override public void renderBackground(DrawContext context,int mouseX,int mouseY,float delta){} public boolean shouldPause(){return false;}
}
