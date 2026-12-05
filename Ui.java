package dev.lynui;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.client.font.TextRenderer;
public final class Ui {
 static String tr(String s){return Lang.tr(Lynui.config.language,s);}
 static Text font(String s){return Lynui.config.uniformFont?Text.literal(s).styled(v->v.withFont(Identifier.of("minecraft","uniform"))):Text.literal(s);}
 static int width(TextRenderer r,String s){return Lynui.config.uniformFont&&SmoothFont.available()?SmoothFont.width(s,10,false):r.getWidth(font(s));}
 static void text(DrawContext d,TextRenderer r,String s,int x,int y,int c){if(!Lynui.config.uniformFont||!SmoothFont.draw(d,s,x,y,10,c,false))d.drawText(r,font(s),x,y,c,false);}
 static void heading(DrawContext d,TextRenderer r,String s,int x,int y,int size,int color){if(!Lynui.config.uniformFont||!SmoothFont.draw(d,s,x,y,size,color,true))d.drawText(r,font(s),x,y,color,false);}
 static int alpha(int c,int a){return (Settings.clamp(a,0,255)<<24)|(c&0xffffff);}
 static int mix(int a,int b,float t){t=Math.max(0,Math.min(1,t));int out=0;for(int s=0;s<=24;s+=8)out|=(Math.round(((a>>>s)&255)*(1-t)+((b>>>s)&255)*t)<<s);return out;}
 static int accent(Settings.Module m,float t){return 0xff000000|(m.gradient?mix(Settings.rgb(m.color),Settings.rgb(m.color2),t):Settings.rgb(m.color));}
 static void rounded(DrawContext d,int x,int y,int w,int h,int r,int color){if(w<=0||h<=0||(color>>>24)==0)return;r=Math.min(Math.min(w,h)/2,Math.max(0,r));if(r==0){d.fill(x,y,x+w,y+h,color);return;}d.fill(x,y+r,x+w,y+h-r,color);for(int i=0;i<r;i++){int pad=r-(int)Math.sqrt(Math.max(0,r*r-(r-i-.5)*(r-i-.5)));d.fill(x+pad,y+i,x+w-pad,y+i+1,color);d.fill(x+pad,y+h-i-1,x+w-pad,y+h-i,color);}}
 static void gradient(DrawContext d,int x,int y,int w,int h,Settings.Module m){if(w<=0||h<=0)return;int n=m.gradient?Math.min(w,24):1;for(int i=0;i<n;i++)d.fill(x+i*w/n,y,x+(i+1)*w/n,y+h,accent(m,i/(float)Math.max(1,n-1)));}
 static void panel(DrawContext d,int x,int y,int w,int h,Settings.Module m){if(m.shadow)rounded(d,x-2,y+2,w+4,h+3,m.radius+2,0x35000000);if(m.glow)for(int i=3;i>0;i--)rounded(d,x-i,y-i,w+i*2,h+i*2,m.radius+i,alpha(accent(m,.5f),9));if(m.blur>0)for(int i=m.blur;i>0;i--)rounded(d,x-i,y-i,w+i*2,h+i*2,m.radius+i,alpha(0x191b2a,4));rounded(d,x,y,w,h,m.radius,alpha(0x242627,m.opacity));rounded(d,x+1,y+1,w-2,h-2,Math.max(0,m.radius-1),alpha(0x0d0f10,m.opacity));}
 static int menuAccent(){return 0xff000000|Settings.rgb(Lynui.config.menuAccent);}
 static int menuAccent2(){return 0xff000000|Settings.rgb(Lynui.config.menuAccent2);}
 static void oldLogo(DrawContext d,int x,int y){rounded(d,x,y,23,23,6,0xff222538);for(int i=0;i<17;i++){int half=(i<8?i:16-i)/2;int c=mix(menuAccent(),menuAccent2(),i/16f);d.fill(x+11-half,y+3+i,x+12+half,y+4+i,c);}for(int i=0;i<17;i++){int half=(i<8?i:16-i)/2;d.fill(x+3+i,y+11-half,x+4+i,y+12+half,mix(menuAccent(),menuAccent2(),i/16f));}}
 static void logo(DrawContext d,int x,int y){for(int i=0;i<23;i++){double t=Math.abs(i-11)/11.0;int half=Math.max(0,(int)Math.round(6*(1-t)*(1-t)));d.fill(x+11-half,y+i,x+12+half,y+i+1,mix(menuAccent(),0xfff6eaff,1-(float)t));d.fill(x+i,y+11-half,x+i+1,y+12+half,mix(menuAccent(),0xfff6eaff,1-(float)t));}}
 static void icon(DrawContext d,String name,int x,int y,int c){switch(name){case "Visuals"->{rounded(d,x,y+3,12,7,3,c);rounded(d,x+3,y+4,6,5,2,0xff181b28);d.fill(x+5,y+5,x+7,y+8,c);}case "HUD"->{d.drawBorder(x,y,12,12,c);d.fill(x+2,y+2,x+7,y+5,c);d.fill(x+8,y+7,x+10,y+10,c);}case "Themes"->{rounded(d,x,y,12,12,5,c);rounded(d,x+2,y+2,3,3,1,0xff202438);rounded(d,x+7,y+3,3,3,1,0xff202438);}case "Friends"->{rounded(d,x+4,y,5,5,2,c);rounded(d,x+1,y+7,11,5,2,c);}case "Cosmetics"->{d.fill(x+3,y+1,x+9,y+8,c);d.fill(x,y+8,x+12,y+10,c);}case "Hands"->{rounded(d,x+3,y+2,7,10,2,c);d.fill(x,y+5,x+3,y+8,c);}case "Boost"->{d.fill(x+5,y,x+8,y+5,c);d.fill(x+2,y+5,x+10,y+7,c);d.fill(x+4,y+7,x+7,y+12,c);}case "Mods"->{d.drawBorder(x,y,12,12,c);d.fill(x+5,y,x+7,y+12,c);d.fill(x,y+5,x+12,y+7,c);}default->{d.drawBorder(x+1,y+1,10,10,c);d.fill(x+4,y+4,x+8,y+8,c);}}}
 static float ease(float t){t=Math.max(0,Math.min(1,t));return 1-(1-t)*(1-t)*(1-t);}
}
