package dev.lynui;
import java.util.Set;
final class ModuleOptions {
 static boolean panel(String n){return Settings.HUD.contains(n)&&!n.equals("Custom Crosshair");}
 static boolean scale(String n){return !Set.of("WorldColor","Ambience").contains(n);}
 static boolean density(String n){return Set.of("Particles","JumpCircles","Trails","Sprint Particles","Landing Circles","Custom Crosshair").contains(n);}
 static boolean animation(String n){return Set.of("Particles","JumpCircles","Trails","Sprint Particles","WorldColor","Ambience","Notifications","TargetHUD").contains(n);}
 static boolean color(String n){return !Set.of("Watermark","Keybinds","Effect Timers","Notifications","Inventory HUD","Logo","CPS","Clock","Speed","Coordinates").contains(n);}
 static boolean gradient(String n){return color(n)&&!Set.of("Custom Crosshair","KeyStrokes","Custom Hotbar","Custom Scoreboard","Item Durability","Friends HUD").contains(n);}
}
