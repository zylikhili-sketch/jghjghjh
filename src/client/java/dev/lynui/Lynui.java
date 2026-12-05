package dev.lynui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public final class Lynui implements ClientModInitializer {
 public static Settings config=new Settings(); private static net.minecraft.client.world.ClientWorld lastWorld;
 public static Settings.Module module(String name){return config.modules.get(name);}
 public static boolean enabled(String name){Settings.Module m=module(name);return m!=null&&m.enabled;}
 public static void toggle(String name){Settings.Module m=module(name);m.enabled=!m.enabled;Hud.notify(name+ (m.enabled?" enabled":" disabled"));Profiles.save();}
 public void onInitializeClient(){config=Profiles.initial();Cosmetics.register();KeyBinding key=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.lynui.menu",GLFW.GLFW_KEY_RIGHT_SHIFT,"category.lynui"));ClientTickEvents.END_CLIENT_TICK.register(c->{while(key.wasPressed()){if(c.currentScreen instanceof Menu m)m.close();else if(c.currentScreen==null)c.setScreen(new Menu());}if(c.world!=lastWorld){lastWorld=c.world;Hud.reset();}Effects.tick(c);});HudRenderCallback.EVENT.register((d,t)->{MinecraftClient c=MinecraftClient.getInstance();if(c.player!=null&&!c.options.hudHidden&&!(c.currentScreen instanceof Editor))Hud.render(d,c,false);});}
}
