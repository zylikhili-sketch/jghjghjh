package dev.lynui;
import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;
public final class Profiles {
 static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
 static final Path DIR=FabricLoader.getInstance().getConfigDir().resolve("lynui");
 static final Path ACTIVE=DIR.resolve("active.json");
 static Settings read(Path path) throws Exception {if(Files.size(path)>1_048_576)throw new IllegalArgumentException("Config too large");Settings c=GSON.fromJson(Files.readString(path),Settings.class);if(c==null)throw new IllegalArgumentException("Empty config");c.normalize();return c;}
 static Settings initial(){try{if(Files.exists(ACTIVE))return read(ACTIVE);Path old=DIR.getParent().resolve("lynui.json");if(Files.exists(old))return read(old);}catch(Exception e){System.err.println("Lynui: config read failed: "+e);try{if(Files.exists(ACTIVE))Files.copy(ACTIVE,DIR.resolve("invalid-"+System.currentTimeMillis()+".json"));}catch(Exception backup){System.err.println("Lynui: backup failed: "+backup);}}Settings c=new Settings();c.normalize();return c;}
 static void write(Path path,Settings c)throws Exception{Files.createDirectories(path.getParent());Path temp=Files.createTempFile(path.getParent(),"lynui-",".tmp");try{c.normalize();Files.writeString(temp,GSON.toJson(c));try{Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING);}}finally{Files.deleteIfExists(temp);}}
 static void save(){try{write(ACTIVE,Lynui.config);}catch(Exception e){System.err.println("Lynui: save failed: "+e);}}
 static Path profile(String name){if(name==null||!name.matches("[A-Za-z0-9_-]{1,32}"))throw new IllegalArgumentException("Use 1–32 letters, digits, _ or -");return DIR.resolve("profiles").resolve(name+".json");}
 static String saveNamed(String name){try{write(profile(name),Lynui.config);return "Saved "+name;}catch(Exception e){return "Save failed: "+e.getMessage();}}
 static String loadNamed(String name){try{Lynui.config=read(profile(name));save();return "Loaded "+name;}catch(Exception e){return "Load failed: "+e.getMessage();}}
 static String deleteNamed(String name){try{return Files.deleteIfExists(profile(name))?"Deleted "+name:"Not found";}catch(Exception e){return "Delete failed: "+e.getMessage();}}
 static String openFolder(){try{Files.createDirectories(DIR.resolve("profiles"));if(!java.awt.Desktop.isDesktopSupported())return "Open config/lynui/profiles manually";java.awt.Desktop.getDesktop().open(DIR.resolve("profiles").toFile());return "Opened profiles folder";}catch(Exception e){return "Open failed: "+e.getMessage();}}
 static List<String> list(){Path p=DIR.resolve("profiles");if(!Files.isDirectory(p))return List.of();try(var stream=Files.list(p)){return stream.filter(Files::isRegularFile).map(x->x.getFileName().toString()).filter(x->x.matches("[A-Za-z0-9_-]{1,32}\\.json")).map(x->x.substring(0,x.length()-5)).sorted().toList();}catch(Exception e){return List.of();}}
}
