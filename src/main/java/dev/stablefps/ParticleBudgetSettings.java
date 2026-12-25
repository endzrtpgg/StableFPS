package dev.stablefps;

/** Shared validation for the user-configurable particle admission limit. */
public final class ParticleBudgetSettings {
    public static final int DEFAULT_MAX_PARTICLES_PER_TICK = 500;
    public static final int MAX_ALLOWED_PARTICLES_PER_TICK = 10_000;

    private ParticleBudgetSettings() {}

    /**
     * Keeps configuration values in the supported range. Zero intentionally means unlimited.
     */
    public static int normalize(int configuredValue) {
        return Math.max(0, Math.min(MAX_ALLOWED_PARTICLES_PER_TICK, configuredValue));
    }
}
