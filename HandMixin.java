package dev.lynui.mixin;
import dev.lynui.Lynui;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(HeldItemRenderer.class)
public class HandMixin {
 @Inject(method="renderFirstPersonItem",at=@At("HEAD"),require=1)
 private void lynuiHandStart(AbstractClientPlayerEntity player,float tickDelta,float pitch,Hand hand,float swing,ItemStack item,float equip,MatrixStack matrices,VertexConsumerProvider consumers,int light,CallbackInfo ci){matrices.push();var c=Lynui.config;if(c.handEnabled){boolean right=dev.lynui.Settings.physicalRight(player.getMainArm()==net.minecraft.util.Arm.RIGHT,hand==Hand.MAIN_HAND);var p=c.pose(right);matrices.translate(p.x,p.y,p.z);matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(p.rotation));matrices.scale(p.scale,p.scale,p.scale);}}
 @Inject(method="renderFirstPersonItem",at=@At("RETURN"),require=1)
 private void lynuiHandEnd(AbstractClientPlayerEntity player,float tickDelta,float pitch,Hand hand,float swing,ItemStack item,float equip,MatrixStack matrices,VertexConsumerProvider consumers,int light,CallbackInfo ci){matrices.pop();}
}
