package dev.stablefps;

import java.util.concurrent.atomic.AtomicInteger;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** StableFPS client entrypoint and per-tick particle budget. */
public final class StableFPSClient implements ClientModInitializer {
    public static final String MOD_ID = "stablefps";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static final AtomicInteger PARTICLES_ACCEPTED_THIS_TICK = new AtomicInteger();

    @Override
    public void onInitializeClient() {
        StableFPSConfig.load();
        ClientTickEvents.START_CLIENT_TICK.register(client -> PARTICLES_ACCEPTED_THIS_TICK.set(0));
        LOGGER.info("StableFPS loaded. Particle budget: {} per tick (0 disables the limit); no FPS overlay or render-distance changes.",
                StableFPSConfig.getMaxParticlesPerTick());
    }

    /** Reserves a particle slot without allowing the counter to grow past the budget. */
    public static boolean tryAcquireParticleSlot(int budget) {
        if (budget <= 0) {
            return true;
        }

        while (true) {
            int accepted = PARTICLES_ACCEPTED_THIS_TICK.get();
            if (accepted >= budget) {
                return false;
            }
            if (PARTICLES_ACCEPTED_THIS_TICK.compareAndSet(accepted, accepted + 1)) {
                return true;
            }
        }
    }
}
