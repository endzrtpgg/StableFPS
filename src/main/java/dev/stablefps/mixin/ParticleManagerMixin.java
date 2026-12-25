package dev.stablefps.mixin;

import dev.stablefps.StableFPSClient;
import dev.stablefps.StableFPSConfig;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Stops accepting additional particles after the configured per-tick budget is reached. */
@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V", at = @At("HEAD"), cancellable = true)
    private void stablefps$limitParticles(Particle particle, CallbackInfo ci) {
        if (!StableFPSClient.PARTICLE_BUDGET.tryAcquire(StableFPSConfig.getMaxParticlesPerTick())) {
            ci.cancel();
        }
    }
}
