package dev.aura;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "aura-client.json");

    public static Data data = new Data();

    public static class Data {
        // 1. Хитбоксы (Hitboxes)
        public boolean hitboxesEnabled = true;
        public int hitboxColor = 0xFF00FFAA;
        public boolean hitboxOnlyPlayers = false;
        public boolean hitboxHideSelf = true;
        public boolean hitboxEyeLine = true;

        // 2. Яркость (Fullbright / Gamma до 1000%)
        public boolean fullbrightEnabled = false;
        public float fullbrightGamma = 10.0f;
        public boolean fullbrightHoldMode = false;

        // 3. Физика предметов (Item Physics)
        public boolean itemPhysicsEnabled = true;
        public boolean itemPhysicsRotate = false;
        public boolean itemPhysicsRarityBeam = true;

        // 4. Атмосфера (Atmosphere - небо, туман и частицы)
        public boolean atmosphereEnabled = false;
        public int skyColor = 0xB78CFF;
        public float skyTintStrength = 0.50f;
        public int fogColor = 0xB78CFF;
        public boolean fogTintEnabled = true;

        // 5. Насыщенность цвета и Образы
        public boolean colorGradingEnabled = false;
        public float saturation = 1.30f;
        public float contrast = 1.00f;
        public String filterPreset = "NONE"; // NONE, WARM, COLD, NOIR, DREAMCORE, FILM
        public float presetStrength = 0.90f;

        // 6. Дополнительные визуалы со всех фоток
        public boolean customSkyEnabled = false;
        public boolean worldParticlesEnabled = true;
        public boolean radarSonarEnabled = false;
        public boolean endCrystalsVisual = true;
        public boolean lightLevelOverlay = false;
        public boolean firefliesEnabled = true;
        public boolean chunkBordersEnabled = false;
        public boolean waterSplashesEnabled = true;
        public boolean fallingLeavesEnabled = true;
        public boolean caveDustEnabled = true;
        public boolean customTotemAnim = true;
        public boolean hitstopEnabled = false;

        // 7. Косметика и кастомные мечи (из базового Aura Client Mod)
        public boolean cosmeticsEnabled = true;
        public String activeWing = "NONE"; // NONE, DRAGON, ANGEL, DARK
        public String activeHat = "NONE";  // NONE, CROWN, HORNS, HALO
        public boolean blackKatanaEnabled = false;
        public boolean customSwordTextures = true;
    }

    public static void load() {
        if (FILE.exists()) {
            try (FileReader reader = new FileReader(FILE)) {
                Data loaded = GSON.fromJson(reader, Data.class);
                if (loaded != null) data = loaded;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            save();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
