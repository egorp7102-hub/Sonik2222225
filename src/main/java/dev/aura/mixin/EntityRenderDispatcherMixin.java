package dev.aura.mixin;

import dev.aura.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
    @Inject(method = "renderHitbox", at = @At("HEAD"), cancellable = true)
    private static void aura$customHitbox(MatrixStack matrices, VertexConsumer vertices, Entity entity, float tickDelta, float red, float green, float blue, CallbackInfo ci) {
        if (!Config.data.hitboxesEnabled) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (Config.data.hitboxHideSelf && entity == client.player) {
            ci.cancel();
            return;
        }
        if (Config.data.hitboxOnlyPlayers && !(entity instanceof PlayerEntity)) {
            ci.cancel();
            return;
        }

        int hex = Config.data.hitboxColor;
        float r = ((hex >> 16) & 0xFF) / 255.0f;
        float g = ((hex >> 8) & 0xFF) / 255.0f;
        float b = (hex & 0xFF) / 255.0f;

        Box box = entity.getBoundingBox().offset(-entity.getX(), -entity.getY(), -entity.getZ());
       //VertexRendering.drawBox(matrices, vertices, box, r, g, b, 1.0f);
        ci.cancel();
    }
}
