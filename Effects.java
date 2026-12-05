package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import java.util.*;

final class Effects {
 private record Ring(Vec3d pos,int age){} private static final List<Ring> rings=new ArrayList<>();
 private static ClientWorld world; private static Vec3d previous; private static boolean grounded;private static int ticks; private static int budget;
 private static final Random random=new Random();
 static void dust(ClientWorld w,Settings.Module m,Vec3d p,float t){if(budget<=0)return;int col=Ui.accent(m,t);float a=m.opacity/255f;if(a<.05f)return;budget--;w.addParticle(new DustParticleEffect(new Vector3f(((col>>16)&255)/255f,((col>>8)&255)/255f,(col&255)/255f),Math.max(.15f,m.scale*a*.65f)),p.x,p.y,p.z,0,0,0);}
 static void tick(MinecraftClient c){if(c.world!=world){world=c.world;previous=null;grounded=false;ticks=0;rings.clear();}if(c.player==null||world==null){previous=null;grounded=false;rings.clear();return;}if(c.isPaused())return;Vec3d p=c.player.getPos();boolean on=c.player.isOnGround();ticks++;budget=switch(Lynui.config.performance){case "FPS"->16;case "Quality"->64;default->32;};
  if(previous!=null&&!grounded&&on&&Lynui.enabled("Landing Circles")){var m=Lynui.module("Landing Circles");int count=8+m.amount;for(int i=0;i<count;i++){double a=i*Math.PI*2/count;dust(world,m,p.add(Math.cos(a)*.7,.08,Math.sin(a)*.7),i/(float)count);}}
  if(c.player.isSprinting()&&Lynui.enabled("Sprint Particles")){var m=Lynui.module("Sprint Particles");if(ticks%Math.max(1,Math.round(3/m.speed))==0)for(int i=0;i<m.amount;i++)dust(world,m,p.add((random.nextDouble()-.5)*.8,.12,(random.nextDouble()-.5)*.8),random.nextFloat());}
  if(previous!=null&&grounded&&!on&&c.player.getVelocity().y>.12&&Lynui.enabled("JumpCircles")){if(rings.size()>=4)rings.removeFirst();rings.add(new Ring(previous,0));}
  if(Lynui.enabled("JumpCircles")){var m=Lynui.module("JumpCircles");for(int k=rings.size()-1;k>=0;k--){Ring r=rings.get(k);float t=r.age*m.speed/12f;if(t>=1){rings.remove(k);continue;}int count=Math.min(32,8+m.amount);if(ticks%2==0)for(int j=0;j<count;j++){double a=j*Math.PI*2/count;double rad=(.2+t*1.1)*m.scale;dust(world,m,r.pos.add(Math.cos(a)*rad,.06,Math.sin(a)*rad),j/(float)count);}rings.set(k,new Ring(r.pos,r.age+1));}}else rings.clear();
  if(Lynui.enabled("Trails")&&previous!=null&&p.squaredDistanceTo(previous)>.005&&p.squaredDistanceTo(previous)<9){var m=Lynui.module("Trails");if(ticks%Math.max(1,Math.round(2/m.speed))==0){int count=m.amount;for(int i=0;i<count;i++)dust(world,m,previous.lerp(p,i/(float)count).add(0,.12,0),(ticks%40)/40f);}}
  if(Lynui.enabled("Particles")){var m=Lynui.module("Particles");if(ticks%Math.max(1,Math.round(5/m.speed))==0)for(int i=0;i<m.amount;i++){double a=random.nextDouble()*Math.PI*2,r=1+random.nextDouble()*2;dust(world,m,p.add(Math.cos(a)*r,random.nextDouble()*2.5,Math.sin(a)*r),random.nextFloat());}}
  previous=p;grounded=on;
 }
}
