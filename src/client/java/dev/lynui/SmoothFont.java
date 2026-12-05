package dev.lynui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Color;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.util.LinkedHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

/** Rasterizes the OS logical sans-serif at 3x resolution. No font files shipped. */
final class SmoothFont {
 private static final int SS=3, LIMIT=384;
 private static final FontRenderContext FRC=new FontRenderContext(null,true,true);
 private record Key(String text,int size,int color,boolean bold){}
 private record Glyph(Identifier id,int w,int h){}
 private static final LinkedHashMap<Key,Glyph> CACHE=new LinkedHashMap<>(128,.75f,true);
 private static int next;
 private static boolean failed;
 static boolean available(){return !failed;}
 private static Font font(int size,boolean bold){return new Font(Font.SANS_SERIF,bold?Font.BOLD:Font.PLAIN,size*SS);}
 static int width(String text,int size,boolean bold){return (int)Math.ceil(font(size,bold).getStringBounds(text,FRC).getWidth()/SS);}
 static String trim(String s,int size,boolean bold,int limit){if(limit<=0)return "";if(width(s,size,bold)<=limit)return s;String end="…";int len=s.length();while(len>0&&width(s.substring(0,len)+end,size,bold)>limit)len=s.offsetByCodePoints(len,-1);return len==0?"":s.substring(0,len)+end;}
 static boolean draw(DrawContext d,String text,int x,int y,int size,int color,boolean bold){
  if(failed)return false;if(text.isEmpty())return true;
  try{
   if(text.length()>512)text=text.substring(0,512);
   Key key=new Key(text,size,color,bold);Glyph g=CACHE.get(key);
   if(g==null){
    Font f=font(size,bold);int w=Math.max(1,width(text,size,bold)+2),h=size+5;
    BufferedImage b=new BufferedImage(w*SS,h*SS,BufferedImage.TYPE_INT_ARGB);Graphics2D a=b.createGraphics();
    try{a.setFont(f);a.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);a.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS,RenderingHints.VALUE_FRACTIONALMETRICS_ON);a.setColor(new Color(color,true));a.drawString(text,SS,a.getFontMetrics().getAscent());}finally{a.dispose();}
    NativeImage image=new NativeImage(w*SS,h*SS,false);
    for(int py=0;py<b.getHeight();py++)for(int px=0;px<b.getWidth();px++){int c=b.getRGB(px,py);image.setColor(px,py,(c&0xff00ff00)|((c&0xff0000)>>>16)|((c&255)<<16));}
    var manager=MinecraftClient.getInstance().getTextureManager();Identifier id=Identifier.of("lynui","runtime/font_"+(next++));var texture=new NativeImageBackedTexture(image);manager.registerTexture(id,texture);texture.setFilter(true,false);
    g=new Glyph(id,w,h);CACHE.put(key,g);
    if(CACHE.size()>LIMIT){var it=CACHE.entrySet().iterator();var old=it.next();it.remove();manager.destroyTexture(old.getValue().id());}
   }
   RenderSystem.enableBlend();RenderSystem.defaultBlendFunc();try{d.drawTexture(g.id(),x-1,y-2,g.w(),g.h(),0f,0f,g.w()*SS,g.h()*SS,g.w()*SS,g.h()*SS);}finally{RenderSystem.disableBlend();}return true;
  }catch(RuntimeException|LinkageError e){failed=true;System.err.println("Lynui: smooth font unavailable: "+e);return false;}
 }
}
