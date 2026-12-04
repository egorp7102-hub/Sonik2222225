package dev.aura;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AuraScreen extends Screen {
    private int selectedTab = 0; // 0 = Мир, 1 = Бой и Хитбоксы, 2 = Персонаж и Косметика, 3 = Цвет и Камера

    public AuraScreen() {
        super(Text.literal("Aura Client Settings"));
    }

    @Override
    protected void init() {
        this.clearChildren();
        int centerX = this.width / 2;
        int startY = 46;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Мир (10)"), b -> { selectedTab = 0; init(); })
                .dimensions(centerX - 190, 16, 92, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Бой"), b -> { selectedTab = 1; init(); })
                .dimensions(centerX - 94, 16, 86, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Персонаж"), b -> { selectedTab = 2; init(); })
                .dimensions(centerX - 4, 16, 94, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Цвет / Камера"), b -> { selectedTab = 3; init(); })
                .dimensions(centerX + 94, 16, 98, 20).build());

        if (selectedTab == 0) {
            // Левый столбец (5 визуалов мира)
            addToggle(centerX - 188, startY, "Яркость (1000%)", Config.data.fullbrightEnabled, () -> Config.data.fullbrightEnabled = !Config.data.fullbrightEnabled, 184);
            addToggle(centerX - 188, startY + 24, "Небо (Атмосфера)", Config.data.atmosphereEnabled, () -> Config.data.atmosphereEnabled = !Config.data.atmosphereEnabled, 184);
            addToggle(centerX - 188, startY + 48, "Частицы мира", Config.data.worldParticlesEnabled, () -> Config.data.worldParticlesEnabled = !Config.data.worldParticlesEnabled, 184);
            addToggle(centerX - 188, startY + 72, "Светлячки", Config.data.firefliesEnabled, () -> Config.data.firefliesEnabled = !Config.data.firefliesEnabled, 184);
            addToggle(centerX - 188, startY + 96, "Пыль в пещерах", Config.data.caveDustEnabled, () -> Config.data.caveDustEnabled = !Config.data.caveDustEnabled, 184);

            // Правый столбец (5 визуалов мира)
            addToggle(centerX + 4, startY, "Физика предметов", Config.data.itemPhysicsEnabled, () -> Config.data.itemPhysicsEnabled = !Config.data.itemPhysicsEnabled, 184);
            addToggle(centerX + 4, startY + 24, "Сонар (Радар)", Config.data.radarSonarEnabled, () -> Config.data.radarSonarEnabled = !Config.data.radarSonarEnabled, 184);
            addToggle(centerX + 4, startY + 48, "Кристаллы Энда", Config.data.endCrystalsVisual, () -> Config.data.endCrystalsVisual = !Config.data.endCrystalsVisual, 184);
            addToggle(centerX + 4, startY + 72, "Уровень света", Config.data.lightLevelOverlay, () -> Config.data.lightLevelOverlay = !Config.data.lightLevelOverlay, 184);
            addToggle(centerX + 4, startY + 96, "Границы чанков", Config.data.chunkBordersEnabled, () -> Config.data.chunkBordersEnabled = !Config.data.chunkBordersEnabled, 184);

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Яркость: " + (int)(Config.data.fullbrightGamma * 100) + "% | Цвет неба: #" + String.format("%06X", Config.data.skyColor)), b -> {
                Config.data.fullbrightGamma = (Config.data.fullbrightGamma >= 10.0f) ? 2.0f : Config.data.fullbrightGamma + 2.0f;
                int[] colors = {0xB78CFF, 0xFF8CA8, 0x7CE8FF, 0xFFD27C, 0x8CFF9E};
                int idx = 0;
                for (int i = 0; i < colors.length; i++) if (colors[i] == Config.data.skyColor) idx = (i + 1) % colors.length;
                Config.data.skyColor = colors[idx];
                Config.data.fogColor = colors[idx];
                Config.save();
                init();
            }).dimensions(centerX - 188, startY + 124, 376, 20).build());
        } else if (selectedTab == 1) {
            addToggle(centerX - 160, startY, "Хитбоксы", Config.data.hitboxesEnabled, () -> Config.data.hitboxesEnabled = !Config.data.hitboxesEnabled, 320);
            addToggle(centerX - 160, startY + 26, "Только игроки", Config.data.hitboxOnlyPlayers, () -> Config.data.hitboxOnlyPlayers = !Config.data.hitboxOnlyPlayers, 320);
            addToggle(centerX - 160, startY + 52, "Скрыть свой хитбокс", Config.data.hitboxHideSelf, () -> Config.data.hitboxHideSelf = !Config.data.hitboxHideSelf, 320);
            addToggle(centerX - 160, startY + 78, "Замирание кадра (Hitstop)", Config.data.hitstopEnabled, () -> Config.data.hitstopEnabled = !Config.data.hitstopEnabled, 320);
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Цвет хитбокса: #" + String.format("%06X", (0xFFFFFF & Config.data.hitboxColor))), b -> {
                int[] palette = {0xFF00FFAA, 0xFFFF3B5C, 0xFF38BDF8, 0xFFFACC15, 0xFFC084FC, 0xFFFFFFFF};
                int idx = 0;
                for (int i = 0; i < palette.length; i++) if (palette[i] == Config.data.hitboxColor) idx = (i + 1) % palette.length;
                Config.data.hitboxColor = palette[idx];
                Config.save();
                init();
            }).dimensions(centerX - 160, startY + 104, 320, 20).build());
        } else if (selectedTab == 2) {
            addToggle(centerX - 160, startY, "Анимация тотема", Config.data.customTotemAnim, () -> Config.data.customTotemAnim = !Config.data.customTotemAnim, 320);
            addToggle(centerX - 160, startY + 26, "Косметика включена", Config.data.cosmeticsEnabled, () -> Config.data.cosmeticsEnabled = !Config.data.cosmeticsEnabled, 320);
            addToggle(centerX - 160, startY + 52, "Чёрная катана", Config.data.blackKatanaEnabled, () -> Config.data.blackKatanaEnabled = !Config.data.blackKatanaEnabled, 320);
            addToggle(centerX - 160, startY + 78, "Кастомные текстуры мечей", Config.data.customSwordTextures, () -> Config.data.customSwordTextures = !Config.data.customSwordTextures, 320);
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Крылья: " + Config.data.activeWing + " | Шапка: " + Config.data.activeHat), b -> {
                String[] wings = {"NONE", "DRAGON", "ANGEL", "DARK"};
                String[] hats = {"NONE", "CROWN", "HORNS", "HALO"};
                int wIdx = 0;
                for (int i = 0; i < wings.length; i++) if (wings[i].equals(Config.data.activeWing)) wIdx = (i + 1) % wings.length;
                Config.data.activeWing = wings[wIdx];
                if (wIdx == 0) {
                    int hIdx = 0;
                    for (int i = 0; i < hats.length; i++) if (hats[i].equals(Config.data.activeHat)) hIdx = (i + 1) % hats.length;
                    Config.data.activeHat = hats[hIdx];
                }
                Config.save();
                init();
            }).dimensions(centerX - 160, startY + 104, 320, 20).build());
        } else if (selectedTab == 3) {
            addToggle(centerX - 160, startY, "Насыщенность цвета", Config.data.colorGradingEnabled, () -> Config.data.colorGradingEnabled = !Config.data.colorGradingEnabled, 320);
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Насыщенность: " + (int)(Config.data.saturation * 100) + "% | Сила образа: " + (int)(Config.data.presetStrength * 100) + "%"), b -> {
                Config.data.saturation = (Config.data.saturation >= 2.0f) ? 1.0f : Config.data.saturation + 0.15f;
                Config.save();
                init();
            }).dimensions(centerX - 160, startY + 26, 320, 20).build());
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Образ: " + Config.data.filterPreset), b -> {
                String[] presets = {"NONE", "WARM", "COLD", "NOIR", "DREAMCORE", "FILM"};
                int idx = 0;
                for (int i = 0; i < presets.length; i++) if (presets[i].equals(Config.data.filterPreset)) idx = (i + 1) % presets.length;
                Config.data.filterPreset = presets[idx];
                Config.save();
                init();
            }).dimensions(centerX - 160, startY + 52, 320, 20).build());
            addToggle(centerX - 160, startY + 78, "Брызги воды", Config.data.waterSplashesEnabled, () -> Config.data.waterSplashesEnabled = !Config.data.waterSplashesEnabled, 320);
            addToggle(centerX - 160, startY + 104, "Падающие листья", Config.data.fallingLeavesEnabled, () -> Config.data.fallingLeavesEnabled = !Config.data.fallingLeavesEnabled, 320);
        }
    }

    private void addToggle(int x, int y, String label, boolean state, Runnable action, int width) {
        String text = label + ": " + (state ? "§aВКЛ" : "§cВЫКЛ");
        this.addDrawableChild(ButtonWidget.builder(Text.literal(text), b -> {
            action.run();
            Config.save();
            init();
        }).dimensions(x, y, width, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xAA12151C);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, "§b§lAURA CLIENT v2.1 §7| 1.21.11 (Right Shift)", this.width / 2, 5, 0xFFFFFF);
    }
}
