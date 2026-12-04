package dev.aura.mixin;

import dev.aura.Config;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @ModifyVariable(method = "update", at = @At("STORE"), ordinal = 0)
    private float aura$modifyGamma(float gamma) {
        if (Config.data.fullbrightEnabled) {
            return Config.data.fullbrightGamma;
        }
        return gamma;
    }
}
