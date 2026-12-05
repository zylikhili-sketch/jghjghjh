package dev.lynui;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.LinkedHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
/** Supersampled rounded rectangles; bounded texture cache. */
final class MonoShape {
 private record Key(int w,int h,int radius,int color){} private static final LinkedHashMap<Key,Identifier> cache=new LinkedHashMap<>(128,.75f,true);private static int next;private static boolean failed;
 static void draw(DrawContext d,int x,int y,int w,int h,int r,int color){if(w<=0||h<=0)return;if(r<=0||failed){Ui.rounded(d,x,y,w,h,r,color);return;}try{Key k=new Key(w,h,r,color);Identifier id=cache.get(k);if(id==null){int ss=2;BufferedImage b=new BufferedImage(w*ss,h*ss,BufferedImage.TYPE_INT_ARGB);Graphics2D g=b.createGraphics();try{g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g.setColor(new Color(color,true));g.fillRoundRect(0,0,w*ss,h*ss,r*ss*2,r*ss*2);}finally{g.dispose();}NativeImage img=new NativeImage(w*ss,h*ss,false);for(int py=0;py<h*ss;py++)for(int px=0;px<w*ss;px++){int c=b.getRGB(px,py);img.setColor(px,py,(c&0xff00ff00)|((c&0xff0000)>>>16)|((c&255)<<16));}var tex=new NativeImageBackedTexture(img);var manager=MinecraftClient.getInstance().getTextureManager();id=Identifier.of("lynui","runtime/shape_"+(next++));manager.registerTexture(id,tex);tex.setFilter(true,false);cache.put(k,id);if(cache.size()>128){var it=cache.entrySet().iterator();var old=it.next();it.remove();manager.destroyTexture(old.getValue());}}com.mojang.blaze3d.systems.RenderSystem.enableBlend();com.mojang.blaze3d.systems.RenderSystem.defaultBlendFunc();try{d.drawTexture(id,x,y,w,h,0f,0f,w*2,h*2,w*2,h*2);}finally{com.mojang.blaze3d.systems.RenderSystem.disableBlend();}}catch(RuntimeException|LinkageError e){failed=true;System.err.println("Lynui: MonoShape fallback: "+e);Ui.rounded(d,x,y,w,h,r,color);}}
}
