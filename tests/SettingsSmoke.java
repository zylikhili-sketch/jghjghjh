package dev.lynui;
public class SettingsSmoke {
 public static void main(String[] args) {
  Settings s=new Settings();s.normalize();assert s.modules.size()==14;assert s.modules.get("Watermark").enabled;
  var m=s.modules.get("Watermark");m.opacity=999;m.scale=Float.NaN;m.color="invalid";m.normalize();assert m.opacity==255;assert m.scale==1;assert m.color.equals("#A780FF");
  m.speed=Float.POSITIVE_INFINITY;m.x=-500;m.y=99999;m.amount=0;m.radius=999;m.blur=-5;m.normalize();assert m.speed==1&&m.x==-1&&m.y==10000&&m.amount==1&&m.radius==16&&m.blur==0;
  s.modules.put("unknown",m);s.modules.put("Trails",null);s.normalize();assert s.modules.size()==14&&s.modules.get("Trails")!=null;
  s.theme("Mint","#55E6B0","#69C5FF");assert s.modules.values().stream().allMatch(v->v.color.equals("#55E6B0"));assert Settings.rgb("#FFFFFF")==0xffffff;
  s.modules=null;s.theme(null,null,"bad");assert s.modules.size()==14&&s.theme.equals("Aurora")&&s.modules.get("Watermark").color2.equals("#59CAFF");
  System.out.println("Settings smoke test passed");
 }
}
