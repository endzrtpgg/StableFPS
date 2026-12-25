package dev.stablefps;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Loads the small, user-editable StableFPS configuration. */
public final class StableFPSConfig {
    private static final int DEFAULT_PARTICLE_BUDGET = 500;
    private static final int MAX_PARTICLE_BUDGET = 10_000;
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("stablefps.json");
    private static int particleBudget = DEFAULT_PARTICLE_BUDGET;

    private StableFPSConfig() {}

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }
        try {
            JsonObject json = JsonParser.parseString(Files.readString(CONFIG_PATH, StandardCharsets.UTF_8)).getAsJsonObject();
            int configured = json.has("maxParticlesPerTick")
                    ? json.get("maxParticlesPerTick").getAsInt() : DEFAULT_PARTICLE_BUDGET;
            particleBudget = Math.max(0, Math.min(MAX_PARTICLE_BUDGET, configured));
        } catch (Exception exception) {
            particleBudget = DEFAULT_PARTICLE_BUDGET;
            StableFPSClient.LOGGER.warn("Could not read stablefps.json; using the default particle budget.", exception);
            save();
        }
    }

    private static void save() {
        JsonObject json = new JsonObject();
        json.addProperty("maxParticlesPerTick", particleBudget);
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, json.toString() + System.lineSeparator(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            StableFPSClient.LOGGER.warn("Could not write stablefps.json.", exception);
        }
    }

    public static int getMaxParticlesPerTick() {
        return particleBudget;
    }
}
