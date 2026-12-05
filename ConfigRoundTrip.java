package dev.lynui;
import java.nio.file.*;
public class ConfigRoundTrip {
 public static void main(String[] args)throws Exception{
  Path dir=Files.createTempDirectory("lynui-config-test-");Path path=dir.resolve("active.json");
  try{
   Files.writeString(path,"{\"handX\":0.25,\"handEnabled\":true,\"language\":\"uk\"}");
   Settings cfg=ConfigStore.read(path);if(cfg.leftHand.x!=.25f||cfg.rightHand.x!=.25f)throw new AssertionError("migration");
   cfg.rightHand.x=-.45f;cfg.leftHand.rotation=33;cfg.cosmetic="Crown";cfg.cosmeticOffset=-.2f;cfg.cosmeticColor="#FF0000";cfg.cosmeticScale=1.3f;cfg.chatHud=false;cfg.addFriend("Test123");cfg.slotBinds[4]=71;cfg.menuBind=344;
   int i=0;for(var m:cfg.modules.values()){m.enabled=(i%2==0);m.x=i*8;m.y=i*3;m.bind=65+(i%26);m.hold=(i%3==0);m.opacity=100+i;m.amount=1+i%16;m.scale=1.1f;m.speed=1.5f;m.color="#AABBCC";m.gradient=false;i++;}
   ConfigStore.write(path,cfg);String expected=ConfigStore.GSON.toJson(cfg);Settings read=ConfigStore.read(path);String actual=ConfigStore.GSON.toJson(read);if(!expected.equals(actual))throw new AssertionError("Settings changed after round-trip");
   ConfigStore.write(path,read);if(!Files.readString(path).equals(expected))throw new AssertionError("Atomic replace failed");
   Files.writeString(path,"{bad");boolean rejected=false;try{ConfigStore.read(path);}catch(Exception e){rejected=true;}if(!rejected)throw new AssertionError("Invalid JSON accepted");
   System.out.println("Config JSON migration, 30-module round-trip, both hands, atomic replacement and invalid JSON passed");
  }finally{Files.deleteIfExists(path);Files.deleteIfExists(dir);}
 }
}
