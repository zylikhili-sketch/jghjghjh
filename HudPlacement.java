package dev.lynui;
final class HudPlacement {
 static int coordinate(double pointer,double offset,int screenSize,int elementSize,boolean snap){int pos=(int)Math.round(pointer-offset);if(snap)pos=Math.round(pos/8f)*8;return Settings.clamp(pos,0,Math.max(0,screenSize-elementSize));}
}
