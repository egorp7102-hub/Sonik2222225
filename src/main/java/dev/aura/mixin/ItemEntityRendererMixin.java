package dev.aura.mixin;

import dev.aura.Config;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public class ItemEntityRendererMixin {
    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"))
    private void aura$itemPhysics(ItemEntityRenderState state, MatrixStack matrices, net.minecraft.client.render.VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (Config.data.itemPhysicsEnabled) {
            matrices.translate(0.0, 0.04, 0.0);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
            if (!Config.data.itemPhysicsRotate) {
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((state.uniqueOffset * 360.0f) % 360.0f));
            }
        }
    }
}
