package dev.lynui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.*;
final class Boost {
 static void apply(MinecraftClient c,String preset){var o=c.options;boolean fast=preset.equals("FPS"),quality=preset.equals("Quality");o.getGraphicsMode().setValue(fast?GraphicsMode.FAST:GraphicsMode.FANCY);o.getViewDistance().setValue(fast?6:quality?16:10);o.getSimulationDistance().setValue(fast?5:quality?10:6);o.getEntityDistanceScaling().setValue(fast?.75:1.0);o.getCloudRenderMode().setValue(fast?CloudRenderMode.OFF:quality?CloudRenderMode.FANCY:CloudRenderMode.FAST);o.getParticles().setValue(fast?ParticlesMode.MINIMAL:quality?ParticlesMode.ALL:ParticlesMode.DECREASED);o.getEntityShadows().setValue(!fast);o.getAo().setValue(!fast);o.write();Lynui.config.performance=preset;Profiles.save();Hud.notify("Graphics: "+preset);}
}
