package dev.aura.mixin;

import dev.aura.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V"))
    private void aura$renderColorPresetOverlay(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci) {
        if (!Config.data.colorGradingEnabled) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        int tint = 0x00000000;
        int alpha = (int) (35 * Config.data.presetStrength);
        switch (Config.data.filterPreset) {
            case "WARM" -> tint = (alpha << 24) | 0xFF9E44;
            case "COLD" -> tint = (alpha << 24) | 0x44A8FF;
            case "NOIR" -> tint = (alpha << 24) | 0x222228;
            case "DREAMCORE" -> tint = (alpha << 24) | 0xE299FF;
            case "FILM" -> tint = (alpha << 24) | 0xD8C28A;
        }
        if (tint != 0) {
            //DrawContext ctx = new DrawContext(client, client.getBufferBuilders().getEntityVertexConsumers());
            //ctx.fill(0, 0, client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), tint);
        }
    }
}
