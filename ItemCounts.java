package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import java.util.*;
final class ItemCounts {
 private static int totems,pearls,potions,food,arrows,rockets,empty,ticks;
 static void tick(MinecraftClient c){if(c.player==null){totems=pearls=potions=food=arrows=rockets=empty=0;ticks=0;return;}if(!Lynui.enabled("Item Helper"))return;int a=0,b=0,e=0,f=0,ar=0,r=0,slots=0;var inv=c.player.getInventory();for(int i=0;i<inv.size();i++){var stack=inv.getStack(i);if(i<36&&stack.isEmpty())slots++;if(stack.contains(net.minecraft.component.DataComponentTypes.FOOD))f+=stack.getCount();if(stack.isOf(Items.ARROW)||stack.isOf(Items.SPECTRAL_ARROW)||stack.isOf(Items.TIPPED_ARROW))ar+=stack.getCount();if(stack.isOf(Items.FIREWORK_ROCKET))r+=stack.getCount();if(stack.isOf(Items.TOTEM_OF_UNDYING))a+=stack.getCount();else if(stack.isOf(Items.ENDER_PEARL))b+=stack.getCount();else if(stack.isOf(Items.POTION)||stack.isOf(Items.SPLASH_POTION)||stack.isOf(Items.LINGERING_POTION))e+=stack.getCount();}totems=a;pearls=b;potions=e;food=f;arrows=ar;rockets=r;empty=slots;}
 static List<String> lines(MinecraftClient c){return List.of("ITEM HELPER", "Totems  "+totems,"Pearls  "+pearls,"Potions  "+potions,"Food  "+food,"Arrows  "+arrows,"Rockets  "+rockets,"Free slots  "+empty,"Slot  "+(c.player==null?1:c.player.getInventory().selectedSlot+1));}
}
