package dev.lynui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public final class Lynui implements ClientModInitializer {
 public static Settings config=new Settings(); private static net.minecraft.client.world.ClientWorld lastWorld;
 public static Settings.Module module(String name){return config.modules.get(name);}
 public static boolean enabled(String name){Settings.Module m=module(name);return m!=null&&Binds.active(name,m);}
 public static void mousePress(int button){Binds.mousePress(button);}
 public static void toggle(String name){Settings.Module m=module(name);m.enabled=!m.enabled;Hud.notify(name+ (m.enabled?" enabled":" disabled"));Profiles.save();}
 public void onInitializeClient(){config=Profiles.initial();Cosmetics.register();ChatHud.register();ClientTickEvents.END_CLIENT_TICK.register(c->{if(c.world!=lastWorld){lastWorld=c.world;Hud.reset();Binds.reset();}Diagnostics.run("Binds",()->Binds.tick(c));Diagnostics.run("Chat HUD",()->ChatHud.tick(c));Diagnostics.run("Effects",()->Effects.tick(c));Diagnostics.run("Item Helper",()->ItemCounts.tick(c));});HudRenderCallback.EVENT.register((d,t)->{MinecraftClient c=MinecraftClient.getInstance();if(c.player!=null&&!c.options.hudHidden&&!(c.currentScreen instanceof Editor))Diagnostics.run("HUD",()->Hud.render(d,c,false));});}
}
