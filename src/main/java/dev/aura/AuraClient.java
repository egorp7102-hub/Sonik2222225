package dev.aura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class AuraClient implements ClientModInitializer {
    public static KeyBinding openMenuKey;
    public static KeyBinding fullbrightKey;
    public static KeyBinding hitboxesKey;

    @Override
    public void onInitializeClient() {
        Config.load();

        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("aura", "main"));

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aura.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));

        fullbrightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aura.fullbright",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                category
        ));

        hitboxesKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aura.hitboxes",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;

            while (openMenuKey.wasPressed()) {
                client.setScreen(new AuraScreen());
            }

            if (Config.data.fullbrightHoldMode) {
                Config.data.fullbrightEnabled = fullbrightKey.isPressed();
            } else {
                while (fullbrightKey.wasPressed()) {
                    Config.data.fullbrightEnabled = !Config.data.fullbrightEnabled;
                    Config.save();
                }
            }

            while (hitboxesKey.wasPressed()) {
                Config.data.hitboxesEnabled = !Config.data.hitboxesEnabled;
                Config.save();
            }

            // Светлячки / частицы мира / пыль в пещерах
            if (client.world.random.nextInt(4) == 0) {
                double px = client.player.getX() + (client.world.random.nextDouble() - 0.5) * 18.0;
                double py = client.player.getY() + (client.world.random.nextDouble() - 0.3) * 8.0;
                double pz = client.player.getZ() + (client.world.random.nextDouble() - 0.5) * 18.0;
                BlockPos pos = BlockPos.ofFloored(px, py, pz);

                if (Config.data.firefliesEnabled && client.world.isSkyVisible(pos) && !client.world.isDay()) {
                    //client.world.addParticle(ParticleTypes.GLOW, px, py, pz, 0.0, 0.01, 0.0);
                }
                if (Config.data.caveDustEnabled && py < 45 && !client.world.isSkyVisible(pos)) {
                    //client.world.addParticle(ParticleTypes.WHITE_ASH, px, py, pz, 0.0, -0.005, 0.0);
                }
                if (Config.data.worldParticlesEnabled && client.world.random.nextInt(3) == 0) {
                    //client.world.addParticle(ParticleTypes.END_ROD, px, py, pz, 0.0, 0.004, 0.0);
                }
            }
        });
    }
}
