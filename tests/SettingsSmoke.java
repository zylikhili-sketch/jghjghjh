package dev.lynui;
public class SettingsSmoke {
 public static void main(String[] args) {
  Settings s=new Settings();s.normalize();assert s.modules.size()==22;assert s.modules.get("Watermark").enabled;
  var m=s.modules.get("Watermark");m.opacity=999;m.scale=Float.NaN;m.color="invalid";m.normalize();assert m.opacity==255;assert m.scale==1;assert m.color.equals("#A780FF");
  m.speed=Float.POSITIVE_INFINITY;m.x=-500;m.y=99999;m.amount=0;m.radius=999;m.blur=-5;m.normalize();assert m.speed==1&&m.x==-1&&m.y==10000&&m.amount==1&&m.radius==16&&m.blur==0;
  s.modules.put("unknown",m);s.modules.put("Trails",null);s.normalize();assert s.modules.size()==22&&s.modules.get("Trails")!=null;
  s.theme("Mint","#55E6B0","#69C5FF");assert s.modules.values().stream().allMatch(v->v.color.equals("#55E6B0"));assert Settings.rgb("#FFFFFF")==0xffffff;
  s.modules=null;s.theme(null,null,"bad");assert s.modules.size()==22&&s.theme.equals("Aurora")&&s.modules.get("Watermark").color2.equals("#59CAFF");
  assert s.addFriend("Test_123");assert s.friend("TEST_123");assert !s.addFriend("test_123");assert !s.addFriend("invalid name");s.friends.add("BAD SPACE");s.friends.add("TEST_123");s.menuRadius=99;s.handX=Float.NaN;s.handScale=10;s.cosmetic="invalid";s.normalize();assert s.friends.size()==1&&s.menuRadius==20&&s.handX==0&&s.handScale==1.4f&&s.cosmetic.equals("None");
  System.out.println("Settings smoke test passed");
 }
}
