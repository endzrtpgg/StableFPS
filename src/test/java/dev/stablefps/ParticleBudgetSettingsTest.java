package dev.stablefps;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParticleBudgetSettingsTest {
    @Test
    void usesFiveHundredAsTheDefault() {
        assertEquals(500, ParticleBudgetSettings.DEFAULT_MAX_PARTICLES_PER_TICK);
    }

    @Test
    void preservesValuesInsideTheSupportedRange() {
        assertEquals(0, ParticleBudgetSettings.normalize(0));
        assertEquals(1, ParticleBudgetSettings.normalize(1));
        assertEquals(500, ParticleBudgetSettings.normalize(500));
        assertEquals(10_000, ParticleBudgetSettings.normalize(10_000));
    }

    @Test
    void clampsValuesOutsideTheSupportedRange() {
        assertEquals(0, ParticleBudgetSettings.normalize(-1));
        assertEquals(0, ParticleBudgetSettings.normalize(Integer.MIN_VALUE));
        assertEquals(10_000, ParticleBudgetSettings.normalize(10_001));
        assertEquals(10_000, ParticleBudgetSettings.normalize(Integer.MAX_VALUE));
    }
}
