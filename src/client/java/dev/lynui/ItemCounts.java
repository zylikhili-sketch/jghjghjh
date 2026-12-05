package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import java.util.*;
final class ItemCounts {
 private static int totems,pearls,potions,ticks;
 static void tick(MinecraftClient c){if(c.player==null){totems=pearls=potions=0;ticks=0;return;}if(!Lynui.enabled("Item Helper")||++ticks%4!=0)return;int a=0,b=0,e=0;var inv=c.player.getInventory();for(int i=0;i<inv.size();i++){var stack=inv.getStack(i);if(stack.isOf(Items.TOTEM_OF_UNDYING))a+=stack.getCount();else if(stack.isOf(Items.ENDER_PEARL))b+=stack.getCount();else if(stack.isOf(Items.POTION)||stack.isOf(Items.SPLASH_POTION)||stack.isOf(Items.LINGERING_POTION))e+=stack.getCount();}totems=a;pearls=b;potions=e;}
 static List<String> lines(MinecraftClient c){return List.of("ITEM HELPER", "Totems  "+totems,"Pearls  "+pearls,"Potions  "+potions,"Slot  "+(c.player==null?1:c.player.getInventory().selectedSlot+1));}
}
