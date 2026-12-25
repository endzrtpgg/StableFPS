package dev.stablefps.mixin;

import dev.stablefps.StableFPSClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Stops accepting additional particles after the per-tick budget is reached.
 * This reduces the amount of particle simulation and rendering work in effects-heavy scenes.
 */
@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
    @Inject(
            method = "addParticle(Lnet/minecraft/client/particle/Particle;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stablefps$limitParticles(Particle particle, CallbackInfo ci) {
        int added = StableFPSClient.PARTICLES_ADDED_THIS_TICK.incrementAndGet();
        if (added > StableFPSClient.MAX_PARTICLES_PER_TICK) {
            ci.cancel();
        }
    }
}
