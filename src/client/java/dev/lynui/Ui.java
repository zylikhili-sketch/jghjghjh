package dev.lynui;
import net.minecraft.client.gui.DrawContext;
public final class Ui {
 static int alpha(int c,int a){return (Settings.clamp(a,0,255)<<24)|(c&0xffffff);}
 static int mix(int a,int b,float t){t=Math.max(0,Math.min(1,t));int out=0;for(int s=0;s<=24;s+=8)out|=(Math.round(((a>>>s)&255)*(1-t)+((b>>>s)&255)*t)<<s);return out;}
 static int accent(Settings.Module m,float t){return 0xff000000|(m.gradient?mix(Settings.rgb(m.color),Settings.rgb(m.color2),t):Settings.rgb(m.color));}
 static void rounded(DrawContext d,int x,int y,int w,int h,int r,int color){if(w<=0||h<=0||(color>>>24)==0)return;r=Math.min(Math.min(w,h)/2,Math.max(0,r));if(r==0){d.fill(x,y,x+w,y+h,color);return;}d.fill(x,y+r,x+w,y+h-r,color);for(int i=0;i<r;i++){int pad=r-(int)Math.sqrt(Math.max(0,r*r-(r-i-.5)*(r-i-.5)));d.fill(x+pad,y+i,x+w-pad,y+i+1,color);d.fill(x+pad,y+h-i-1,x+w-pad,y+h-i,color);}}
 static void gradient(DrawContext d,int x,int y,int w,int h,Settings.Module m){if(w<=0||h<=0)return;int n=m.gradient?Math.min(w,24):1;for(int i=0;i<n;i++)d.fill(x+i*w/n,y,x+(i+1)*w/n,y+h,accent(m,i/(float)Math.max(1,n-1)));}
 static void panel(DrawContext d,int x,int y,int w,int h,Settings.Module m){if(m.shadow)rounded(d,x-2,y+2,w+4,h+3,m.radius+2,0x35000000);if(m.glow)for(int i=3;i>0;i--)rounded(d,x-i,y-i,w+i*2,h+i*2,m.radius+i,alpha(accent(m,.5f),9));if(m.blur>0)for(int i=m.blur;i>0;i--)rounded(d,x-i,y-i,w+i*2,h+i*2,m.radius+i,alpha(0x191b2a,4));rounded(d,x,y,w,h,m.radius,alpha(0x151827,m.opacity));gradient(d,x+Math.min(m.radius,w/4),y+1,w-2*Math.min(m.radius,w/4),2,m);}
 static void logo(DrawContext d,int x,int y){rounded(d,x,y,23,23,6,0xff29243d);d.fill(x+5,y+4,x+10,y+18,0xffac83ff);d.fill(x+10,y+14,x+18,y+18,0xff77a6ff);d.fill(x+13,y+4,x+18,y+9,0xff59caff);}
 static float ease(float t){t=Math.max(0,Math.min(1,t));return 1-(1-t)*(1-t)*(1-t);}
}
