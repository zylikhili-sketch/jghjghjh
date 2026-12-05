package dev.lynui.mixin;
import dev.lynui.Lynui;
import net.minecraft.client.Mouse;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Mouse.class)
public class MouseMixin {
 @Inject(method="onMouseButton",at=@At("HEAD"))
 private void lynuiClick(long window,int button,int action,int mods,CallbackInfo ci){var c=MinecraftClient.getInstance();if(action==GLFW.GLFW_PRESS&&window==c.getWindow().getHandle()&&c.currentScreen==null&&c.player!=null&&c.isWindowFocused())Lynui.mousePress(button);}
}
