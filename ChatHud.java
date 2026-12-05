package dev.lynui;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import org.lwjgl.glfw.GLFW;
import java.util.*;
final class ChatHud {
 private static String selected;private static double dx,dy;private static int rw,rh;
 static void register(){ScreenEvents.AFTER_INIT.register((c,s,w,h)->{if(s instanceof ChatScreen){ScreenMouseEvents.allowMouseClick(s).register((screen,x,y,b)->{if(!Lynui.config.chatHud||b!=0||y>=screen.height-22)return true;var entries=new ArrayList<>(Hud.bounds.entrySet());Collections.reverse(entries);for(var e:entries)if(e.getValue().contains(x,y)){selected=e.getKey();dx=x-e.getValue().x();dy=y-e.getValue().y();rw=e.getValue().w();rh=e.getValue().h();return false;}return true;});ScreenEvents.afterRender(s).register((screen,d,x,y,t)->{if(!Lynui.config.chatHud)return;for(var e:Hud.bounds.entrySet()){var r=e.getValue();if(e.getKey().equals(selected)||r.contains(x,y))d.drawBorder(r.x(),r.y(),r.w(),r.h(),Ui.menuAccent());}});}});}
 static void tick(MinecraftClient c){if(selected==null)return;if(!(c.currentScreen instanceof ChatScreen)||!Lynui.config.chatHud||GLFW.glfwGetMouseButton(c.getWindow().getHandle(),0)!=GLFW.GLFW_PRESS){selected=null;Profiles.save();return;}var m=Lynui.module(selected);var r=Hud.bounds.get(selected);if(m==null){selected=null;return;}if(r!=null){rw=r.w();rh=r.h();}var win=c.getWindow();int w=win.getScaledWidth(),h=win.getScaledHeight();double x=c.mouse.getX()*w/Math.max(1,win.getWidth()),y=c.mouse.getY()*h/Math.max(1,win.getHeight());m.x=HudPlacement.coordinate(x,dx,w,rw,Lynui.config.gridSnap);m.y=HudPlacement.coordinate(y,dy,h,rh,Lynui.config.gridSnap);}
}
