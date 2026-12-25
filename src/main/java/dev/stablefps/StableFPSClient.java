package dev.stablefps;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * StableFPS client entrypoint.
 *
 * The initial release intentionally avoids invasive renderer or entity mixins.
 * Performance patches will be introduced incrementally and tested against
 * Sodium, Lithium, and FerriteCore before being enabled by default.
 */
public final class StableFPSClient implements ClientModInitializer {
    public static final String MOD_ID = "stablefps";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("StableFPS loaded. No FPS overlay or automatic render-distance changes are enabled.");
    }
}
