package dev.aura.mixin;

import dev.aura.Config;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
    //@Inject(method = "getFogColor", at = @At("RETURN"), cancellable = true)
    //private static void aura$customAtmosphereFog(Camera camera, float tickDelta, ClientWorld world, int clampedViewDistance, float skyDarkness, CallbackInfoReturnable<Vector4f> cir) {
        //if (Config.data.atmosphereEnabled && Config.data.fogTintEnabled) {
            //Vector4f orig = cir.getReturnValue();
            //int hex = Config.data.fogColor;
            //float r = ((hex >> 16) & 0xFF) / 255.0f;
            //float g = ((hex >> 8) & 0xFF) / 255.0f;
            //float b = (hex & 0xFF) / 255.0f;
            //float s = Config.data.skyTintStrength;
            //cir.setReturnValue(new Vector4f(
                    //orig.x * (1.0f - s) + r * s,
                    //orig.y * (1.0f - s) + g * s,
                    //orig.z * (1.0f - s) + b * s,
                    //orig.w
            //));
        //}
    //}
}
