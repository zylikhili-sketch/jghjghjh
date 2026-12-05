package dev.lynui;
import com.google.gson.*;
import java.nio.file.*;
final class ConfigStore {
 static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
 static Settings read(Path path) throws Exception {if(Files.size(path)>1_048_576)throw new IllegalArgumentException("Config too large");Settings c=GSON.fromJson(Files.readString(path),Settings.class);if(c==null)throw new IllegalArgumentException("Empty config");c.normalize();return c;}
 static void write(Path path,Settings c)throws Exception{Files.createDirectories(path.getParent());Path temp=Files.createTempFile(path.getParent(),"lynui-",".tmp");try{c.normalize();Files.writeString(temp,GSON.toJson(c));try{Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING);}}finally{Files.deleteIfExists(temp);}}
}
