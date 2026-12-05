package dev.lynui;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import java.util.*;
final class Binds {
 private static final Set<Integer> previous=new HashSet<>();
 private static final Set<String> held=new HashSet<>();
 static boolean active(String n,Settings.Module m){return m.hold&&m.bind>=0?held.contains(n):m.enabled;}
 private static final ArrayDeque<Long> left=new ArrayDeque<>(),right=new ArrayDeque<>();
 private static boolean l,r;
 static boolean down(MinecraftClient c,int key){if(key<0)return false;long window=c.getWindow().getHandle();return key>=1002?GLFW.glfwGetMouseButton(window,key-1000)==GLFW.GLFW_PRESS:GLFW.glfwGetKey(window,key)==GLFW.GLFW_PRESS;}
 static String label(int key){if(key<0)return "None";if(key>=1002)return "Mouse "+(key-999);String name=(key<256||key>=320&&key<=336)?GLFW.glfwGetKeyName(key,0):null;if(name!=null)return name.toUpperCase(Locale.ROOT);return switch(key){case 344->"Right Shift";case 340->"Left Shift";case 32->"Space";case 342->"Left Alt";default->"Key "+key;};}
 static List<String> lines(){var out=new ArrayList<String>();for(var e:Lynui.config.modules.entrySet())if(e.getValue().bind>=0&&active(e.getKey(),e.getValue()))out.add(Ui.tr(e.getKey())+"  ["+Ui.tr(label(e.getValue().bind))+"]");return out.stream().limit(12).toList();}
 static int cps(boolean rightButton){var queue=rightButton?right:left;long now=System.nanoTime();while(!queue.isEmpty()&&now-queue.peekFirst()>1_000_000_000L)queue.removeFirst();return queue.size();}
 static void tick(MinecraftClient c){var cfg=Lynui.config;var keys=new LinkedHashSet<Integer>();keys.add(cfg.menuBind);for(var m:cfg.modules.values())if(m.bind>=0)keys.add(m.bind);for(int k:cfg.slotBinds)if(k>=0)keys.add(k);var current=new HashSet<Integer>();for(int k:keys)if(down(c,k))current.add(k);
 boolean gameplay=c.currentScreen==null&&c.player!=null;
 boolean menuPress=current.contains(cfg.menuBind)&&!previous.contains(cfg.menuBind);
 if(menuPress&&gameplay){c.setScreen(new Menu());gameplay=false;} // Menu handles closing using keyPressed.
 for(var e:cfg.modules.entrySet()){var m=e.getValue();boolean pressed=gameplay&&m.bind>=0&&m.bind!=cfg.menuBind&&current.contains(m.bind);if(m.hold){if(pressed)held.add(e.getKey());else held.remove(e.getKey());}else {held.remove(e.getKey());if(pressed&&!previous.contains(m.bind))Lynui.toggle(e.getKey());}}
 if(gameplay)for(int i=0;i<9;i++){int key=cfg.slotBinds[i];if(key>=0&&key!=cfg.menuBind&&current.contains(key)&&!previous.contains(key)){c.player.getInventory().selectedSlot=i;break;}}
 boolean nl=GLFW.glfwGetMouseButton(c.getWindow().getHandle(),0)==GLFW.GLFW_PRESS,nr=GLFW.glfwGetMouseButton(c.getWindow().getHandle(),1)==GLFW.GLFW_PRESS;if(gameplay&&nl&&!l)left.add(System.nanoTime());if(gameplay&&nr&&!r)right.add(System.nanoTime());l=nl;r=nr;cps(false);cps(true);previous.clear();previous.addAll(current);
 }
}
