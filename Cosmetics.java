package dev.lynui;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.*;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import java.util.*;
final class Cosmetics extends FeatureRenderer<AbstractClientPlayerEntity,PlayerEntityModel<AbstractClientPlayerEntity>> {
 private static final Identifier TEXTURE=Identifier.of("lynui","textures/cosmetic.png");
 private final Map<String,ModelPart> models=new HashMap<>();
 private Cosmetics(PlayerEntityRenderer renderer){super(renderer);models.put("Top Hat",make(new float[][]{{-6,-10,-6,12,2,12},{-4,-16,-4,8,6,8}}));models.put("Crown",make(new float[][]{{-5,-10,-5,10,2,10},{-5,-13,-5,2,3,2},{3,-13,-5,2,3,2},{-5,-13,3,2,3,2},{3,-13,3,2,3,2},{-1,-14,-5,2,4,2}}));models.put("Halo",make(new float[][]{{-6,-14,-6,12,1,1},{-6,-14,5,12,1,1},{-6,-14,-5,1,1,10},{5,-14,-5,1,1,10}}));models.put("Glasses",make(new float[][]{{-4,-6,-5,3,3,1},{1,-6,-5,3,3,1},{-1,-5,-5,2,1,1},{-5,-5,-4,1,1,5},{4,-5,-4,1,1,5}}));}
 private static ModelPart make(float[][] boxes){ModelData data=new ModelData();ModelPartBuilder b=ModelPartBuilder.create();for(float[] a:boxes)b.uv(0,0).cuboid(a[0],a[1],a[2],a[3],a[4],a[5]);data.getRoot().addChild("accessory",b,ModelTransform.NONE);return TexturedModelData.of(data,64,64).createModel().getChild("accessory");}
 static void register(){LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{if(renderer instanceof PlayerEntityRenderer p)helper.register(new Cosmetics(p));});}
 @Override public void render(MatrixStack matrices,VertexConsumerProvider vertices,int light,AbstractClientPlayerEntity player,float limbAngle,float limbDistance,float tickDelta,float animationProgress,float headYaw,float headPitch){if(player!=MinecraftClient.getInstance().player||player.isInvisible()||player.isSpectator())return;ModelPart model=models.get(Lynui.config.cosmetic);if(model==null)return;matrices.push();try{getContextModel().head.rotate(matrices);matrices.translate(0,Lynui.config.cosmeticOffset,0);matrices.scale(Lynui.config.cosmeticScale,Lynui.config.cosmeticScale,Lynui.config.cosmeticScale);int color=0xff000000|Settings.rgb(Lynui.config.cosmeticColor);model.render(matrices,vertices.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE)),light,OverlayTexture.DEFAULT_UV,color);}catch(RuntimeException e){Diagnostics.record("Cosmetics",e);}finally{matrices.pop();}}
}
