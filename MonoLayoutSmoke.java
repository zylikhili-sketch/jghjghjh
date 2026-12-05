package dev.lynui;
import java.util.*;
import java.util.function.DoubleConsumer;
public class MonoLayoutSmoke {
 public static void main(String[] args){var toggle=new int[1];var c=new MonoLayout.Card("Particles","Description",true,true,List.of(MonoLayout.Control.slider("Scale","1.0",.5,f->{})),()->toggle[0]++,()->{});var list=Collections.nCopies(10,c);assert MonoLayout.maxScroll(list)>0;assert MonoLayout.maxScroll(List.of(c))==0;
 MonoLayout.draw(new MonoLayout.Paint(){public void box(int x,int y,int w,int h,int r,int color){}public void text(String s,int x,int y,int size,int color,boolean bold,int limit){}public int width(String s,int z,boolean b){return s.length()*z/2;}public void hit(int x,int y,int w,int h,Runnable r){assert x>=0&&y>=0&&x+w<=MonoLayout.W&&y+h<=MonoLayout.H;if(x==MonoLayout.LEFT+3&&y==MonoLayout.TOP+3)r.run();}public void slide(int x,int y,int w,DoubleConsumer change){assert y>=MonoLayout.TOP&&y<MonoLayout.BOTTOM;}},new MonoLayout.Frame(list,List.of(c),0,0,"Render","Visuals","",false,"Visuals","en",s->s,s->{},()->{},()->{},false));assert toggle[0]==1;System.out.println("Monochrome layout geometry and click test passed");}
}
