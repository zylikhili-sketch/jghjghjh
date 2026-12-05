package dev.lynui;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import java.util.*;
final class Binds {
 private static final Set<Integer> previous=new HashSet<>();
 private static final Set<String> held=new HashSet<>();
 static boolean active(String n,Settings.Module m){return m.enabled||(m.hold&&m.bind>=0&&held.contains(n));}
 private static final ClickCounter left=new ClickCounter(),right=new ClickCounter();
 static void mousePress(int button){if(button==0)left.press(System.nanoTime());else if(button==1)right.press(System.nanoTime());}
 static void reset(){left.clear();right.clear();held.clear();previous.clear();}
 static boolean down(MinecraftClient c,int key){if(key<0)return false;long window=c.getWindow().getHandle();return key>=1002?GLFW.glfwGetMouseButton(window,key-1000)==GLFW.GLFW_PRESS:GLFW.glfwGetKey(window,key)==GLFW.GLFW_PRESS;}
 static String label(int key){if(key<0)return "None";if(key>=1002)return "Mouse "+(key-999);String name=(key<256||key>=320&&key<=336)?GLFW.glfwGetKeyName(key,0):null;if(name!=null)return name.toUpperCase(Locale.ROOT);return switch(key){case 344->"Right Shift";case 340->"Left Shift";case 32->"Space";case 342->"Left Alt";default->"Key "+key;};}
 static List<String> lines(){var out=new ArrayList<String>();for(var e:Lynui.config.modules.entrySet())if(e.getValue().bind>=0&&active(e.getKey(),e.getValue()))out.add(Ui.tr(e.getKey())+"  ["+Ui.tr(label(e.getValue().bind))+"]");return out.stream().limit(12).toList();}
 static int cps(boolean rightButton){return (rightButton?right:left).count(System.nanoTime());}
 static void tick(MinecraftClient c){var cfg=Lynui.config;var keys=new LinkedHashSet<Integer>();keys.add(cfg.menuBind);for(var m:cfg.modules.values())if(m.bind>=0)keys.add(m.bind);for(int k:cfg.slotBinds)if(k>=0)keys.add(k);var current=new HashSet<Integer>();for(int k:keys)if(down(c,k))current.add(k);
 boolean gameplay=c.currentScreen==null&&c.player!=null&&c.isWindowFocused();
 boolean menuPress=current.contains(cfg.menuBind)&&!previous.contains(cfg.menuBind);
 if(menuPress&&gameplay){c.setScreen(new Menu());gameplay=false;} // Menu handles closing using keyPressed.
 for(var e:cfg.modules.entrySet()){var m=e.getValue();boolean pressed=gameplay&&m.bind>=0&&m.bind!=cfg.menuBind&&current.contains(m.bind);if(m.hold){if(pressed){if(held.add(e.getKey())&&!m.enabled)Hud.notify(e.getKey()+" held");}else if(held.remove(e.getKey())&&!m.enabled)Hud.notify(e.getKey()+" released");}else {held.remove(e.getKey());if(pressed&&!previous.contains(m.bind))Lynui.toggle(e.getKey());}}
 if(gameplay)for(int i=0;i<9;i++){int key=cfg.slotBinds[i];if(key>=0&&key!=cfg.menuBind&&current.contains(key)&&!previous.contains(key)){c.player.getInventory().selectedSlot=i;break;}}
 if(!gameplay){left.clear();right.clear();}cps(false);cps(true);previous.clear();previous.addAll(current);
 }
}
