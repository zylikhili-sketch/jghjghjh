package dev.lynui;
public class SettingsSmoke {
 public static void main(String[] args) {
  Settings s=new Settings();s.normalize();assert s.modules.size()==30;assert s.designRevision==1&&s.menuAccent.equals("#AD8AF6");assert s.modules.get("Watermark").enabled;
  var m=s.modules.get("Watermark");m.opacity=999;m.scale=Float.NaN;m.color="invalid";m.normalize();assert m.opacity==255;assert m.scale==1;assert m.color.equals("#A780FF");
  m.speed=Float.POSITIVE_INFINITY;m.x=-500;m.y=99999;m.amount=0;m.radius=999;m.blur=-5;m.normalize();assert m.speed==1&&m.x==-1&&m.y==10000&&m.amount==1&&m.radius==16&&m.blur==0;
  s.modules.put("unknown",m);s.modules.put("Trails",null);s.normalize();assert s.modules.size()==30&&s.modules.get("Trails")!=null;
  s.theme("Mint","#55E6B0","#69C5FF");assert s.modules.values().stream().allMatch(v->v.color.equals("#55E6B0"));assert Settings.rgb("#FFFFFF")==0xffffff;
  s.modules=null;s.theme(null,null,"bad");assert s.modules.size()==30&&s.theme.equals("Aurora")&&s.modules.get("Watermark").color2.equals("#59CAFF");
  assert s.addFriend("Test_123");assert s.friend("TEST_123");assert !s.addFriend("test_123");assert !s.addFriend("invalid name");s.friends.add("BAD SPACE");s.friends.add("TEST_123");s.menuRadius=99;s.handX=Float.NaN;s.handScale=10;s.cosmetic="invalid";s.normalize();assert s.friends.size()==1&&s.menuRadius==20&&s.handX==0&&s.handScale==1.4f&&s.cosmetic.equals("None");
  assert s.slotBinds.length==9&&s.slotBinds[0]==-1; s.slotBinds=new int[]{2};s.menuBind=1004;s.handRotation=100;s.cosmeticScale=Float.NaN;s.normalize();assert s.slotBinds.length==9&&s.slotBinds[0]==-1&&s.menuBind==344&&s.handRotation==45&&s.cosmeticScale==1; var newModule=s.modules.get("TargetHUD");newModule.bind=999;newModule.style=9;newModule.normalize();assert newModule.bind==-1&&newModule.style==3;
  assert s.language.equals("ru");s.language="uk";s.normalize();assert s.language.equals("uk");s.language="invalid";s.normalize();assert s.language.equals("ru");
  for(String id:Settings.NAMES){assert !Lang.tr("ru",id).equals(id);assert !Lang.tr("uk",id).equals(id);assert Lang.tr("en",id).equals(id);}
  assert Lang.tr("ru","Grid snap: ON").equals("Привязка к сетке: ВКЛ");assert Lang.tr("uk","Custom Hotbar enabled").equals("Панель предметів: Увімкнено");assert Lang.tr("ru","Totems  5").equals("Тотемы  5");assert Lang.tr("uk","Player_123").equals("Player_123");
  assert Lang.tr("ru","Shaders").equals("Шейдеры");assert Lang.tr("uk","Shaders").equals("Шейдери");
  System.out.println("Settings smoke test passed");
 }
}
