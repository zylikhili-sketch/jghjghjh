package dev.lynui;
public class FunctionalSmoke {
 public static void main(String[] args){
  Settings s=new Settings();s.handX=.25f;s.handScale=1.2f;s.handRotation=20;s.normalize();
  assert s.leftHand!=s.rightHand;assert s.leftHand.x==.25f&&s.rightHand.scale==1.2f;
  s.rightHand.x=-.3f;s.leftHand.rotation=45;s.rightHand.rotation=-25;s.normalize();
  assert s.leftHand.x==.25f&&s.rightHand.x==-.3f&&s.leftHand.rotation==45&&s.rightHand.rotation==-25;
  s.leftHand.z=Float.NaN;s.rightHand.scale=99;s.normalize();assert s.leftHand.z==0&&s.rightHand.scale==1.4f;
  assert Settings.physicalRight(true,true)&&!Settings.physicalRight(true,false)&&!Settings.physicalRight(false,true)&&Settings.physicalRight(false,false);
  ClickCounter clicks=new ClickCounter();for(int i=0;i<25;i++)clicks.press(i*20_000_000L);assert clicks.count(480_000_000L)==25;assert clicks.count(1_000_000_000L)==24;assert clicks.count(1_480_000_000L)==0;clicks.press(2_000_000_000L);clicks.clear();assert clicks.count(2_000_000_001L)==0;
  assert HudPlacement.coordinate(117,5,320,40,true)==112;assert HudPlacement.coordinate(999,5,320,40,true)==280;assert HudPlacement.coordinate(-3,10,320,40,false)==0;assert HudPlacement.coordinate(15,0,10,20,false)==0;
  assert !ModuleOptions.density("Clock")&&!ModuleOptions.animation("Coordinates")&&!ModuleOptions.scale("WorldColor")&&!ModuleOptions.panel("Custom Crosshair")&&ModuleOptions.animation("TargetHUD")&&ModuleOptions.density("Landing Circles");
  System.out.println("Functional smoke passed: migration, independent hand settings, physical side selection, 25-click CPS, HUD clamping, module control filtering");
 }
}
