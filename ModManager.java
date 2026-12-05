package dev.lynui;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;
import java.util.zip.ZipFile;
import java.awt.Desktop;
final class ModManager {
 private static Path folder(){return FabricLoader.getInstance().getGameDir().resolve("mods");}
 static List<String> installed(){return FabricLoader.getInstance().getAllMods().stream().map(m->m.getMetadata().getName()+"  "+m.getMetadata().getVersion().getFriendlyString()).sorted(String.CASE_INSENSITIVE_ORDER).toList();}
 static String open(){try{Files.createDirectories(folder());if(!Desktop.isDesktopSupported())return "Open game directory / mods manually";Desktop.getDesktop().open(folder().toFile());return "Mods folder opened";}catch(Exception e){return "Open mods folder manually";}}
 static String copy(String input){try{Path src=Path.of(input.strip().replaceAll("^\"|\"$",""));if(!Files.isRegularFile(src)||!src.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")||Files.size(src)>128L*1024*1024)return "Select a local Fabric JAR (max 128 MB)";try(var zip=new ZipFile(src.toFile())){if(zip.getEntry("fabric.mod.json")==null)return "No Fabric metadata";}Files.createDirectories(folder());Path target=folder().resolve(src.getFileName());if(Files.exists(target))return "File already exists";Files.copy(src,target);return "Imported. Restart Minecraft.";}catch(Exception e){return "Import failed. Check path.";}}
}
