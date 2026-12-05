package dev.lynui;

import java.nio.file.Files;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/** Optional Iris integration: no Iris dependency when it is not installed. */
final class ShaderBridge {
 static boolean installed(){return FabricLoader.getInstance().isModLoaded("iris");}
 static String status(){if(!installed())return "Iris not installed";try{Class<?> api=Class.forName("net.irisshaders.iris.api.v0.IrisApi");Object obj=api.getMethod("getInstance").invoke(null);return Boolean.TRUE.equals(api.getMethod("isShaderPackInUse").invoke(obj))?"Shader pack active":"Shader pack inactive";}catch(ReflectiveOperationException|LinkageError e){return "Iris installed";}}
 static String open(Screen parent){if(!installed())return "Install Iris and Sodium for 1.21.1";try{Class<?> api=Class.forName("net.irisshaders.iris.api.v0.IrisApi");Object obj=api.getMethod("getInstance").invoke(null);Object result=api.getMethod("openMainIrisScreenObj",Object.class).invoke(obj,parent);if(result instanceof Screen s){MinecraftClient.getInstance().setScreen(s);return "";}return "Open Video Settings > Shader Packs";}catch(ReflectiveOperationException|LinkageError e){return "Open Video Settings > Shader Packs";}}
 static String folder(){try{var path=FabricLoader.getInstance().getGameDir().resolve("shaderpacks");Files.createDirectories(path);net.minecraft.util.Util.getOperatingSystem().open(path.toFile());return "Shader packs folder opened";}catch(Exception e){return "Open shaderpacks in game folder";}}
}
