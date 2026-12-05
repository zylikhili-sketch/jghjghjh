package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.util.math.RotationAxis;
final class Preview {
 static void hand(DrawContext d,int x,int y,int w,int h){if(w<30)return;Ui.rounded(d,x,y,w,h,7,0xff25252d);d.enableScissor(x,y,x+w,y+h);var c=Lynui.config;var mc=MinecraftClient.getInstance();var m=d.getMatrices();try{for(boolean right:new boolean[]{false,true}){var p=c.handEnabled?c.pose(right):new Settings.HandPose();m.push();try{m.translate(x+w*(right?.73f:.27f)+p.x*w*.35f,y+h*.68f-p.y*h*.4f,0);m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-p.rotation));float scale=p.scale/(1+p.z*.55f);m.scale(scale,scale,1);d.fill(-12,-7,12,16,0xffc89c7e);d.fill(-12,16,12,62,Ui.menuAccent());if(mc.player!=null){boolean main=Settings.physicalRight(mc.player.getMainArm()==net.minecraft.util.Arm.RIGHT,right);var stack=main?mc.player.getMainHandStack():mc.player.getOffHandStack();if(!stack.isEmpty())d.drawItem(stack,-8,-24);} }finally{m.pop();}}}finally{d.disableScissor();}Ui.text(d,mc.textRenderer,c.handEnabled?"ON":"OFF",x+8,y+8,0xffeeeeee);}
 static void cosmetic(DrawContext d,int x,int y,int w,int h){if(w<30)return;Ui.rounded(d,x,y,w,h,7,0xff25252d);var c=MinecraftClient.getInstance();if(c.player==null){Ui.text(d,c.textRenderer,"Join a world",x+5,y+5,0xffeeeeee);return;}Diagnostics.run("Cosmetic preview",()->InventoryScreen.drawEntity(d,x+3,y+3,x+w-3,y+h-3,Math.min(w/3,h/3),0.0625f,x+w*.55f,y+h*.35f,c.player));}
}
