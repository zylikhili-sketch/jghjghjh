package dev.lynui.mixin;
import dev.lynui.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(ClientWorld.class)
public class WorldMixin {
 @org.spongepowered.asm.mixin.Unique private static Vec3d lynuiTint(Vec3d original,String name){var m=Lynui.module(name);int a=Settings.rgb(m.color),b=Settings.rgb(m.color2);double t=m.gradient?(Math.sin(System.currentTimeMillis()*m.speed/3000.0)+1)/2:0;Vec3d tint=new Vec3d((((a>>16)&255)*(1-t)+((b>>16)&255)*t)/255,(((a>>8)&255)*(1-t)+((b>>8)&255)*t)/255,((a&255)*(1-t)+(b&255)*t)/255);return original.lerp(tint,m.opacity/255.0*.7);}
 @Inject(method="getSkyColor",at=@At("RETURN"),cancellable=true) private void lynuiSky(Vec3d p,float t,CallbackInfoReturnable<Vec3d> ci){if(Lynui.enabled("WorldColor"))ci.setReturnValue(lynuiTint(ci.getReturnValue(),"WorldColor"));}
 @Inject(method="getCloudsColor",at=@At("RETURN"),cancellable=true) private void lynuiCloud(float t,CallbackInfoReturnable<Vec3d> ci){if(Lynui.enabled("Ambience"))ci.setReturnValue(lynuiTint(ci.getReturnValue(),"Ambience"));}
}
