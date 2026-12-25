package dev.stablefps;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** StableFPS client entrypoint and per-tick particle budget. */
public final class StableFPSClient implements ClientModInitializer {
    public static final String MOD_ID = "stablefps";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final ParticleBudget PARTICLE_BUDGET = new ParticleBudget();

    @Override
    public void onInitializeClient() {
        StableFPSConfig.load();
        ClientTickEvents.START_CLIENT_TICK.register(client -> PARTICLE_BUDGET.reset());
        LOGGER.info("StableFPS loaded. Particle budget: {} per tick (0 disables the limit); no FPS overlay or render-distance changes.",
                StableFPSConfig.getMaxParticlesPerTick());
    }
}
