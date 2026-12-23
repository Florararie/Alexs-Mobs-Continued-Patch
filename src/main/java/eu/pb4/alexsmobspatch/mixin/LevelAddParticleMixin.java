package eu.pb4.alexsmobspatch.mixin;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sends the particles the mod asks the server's level to spawn.
 *
 * <p>Much of the mod's particle code runs in shared entity and interaction methods without a
 * client check: the mod's client entity spawns the particle locally, while the server call is a
 * no-op. With the client entity swapped for a carrier there is no client copy to spawn them, so
 * the server broadcasts each call to players nearby. Only vanilla particle types are forwarded;
 * a mod particle type would not exist on a vanilla client.
 */
@Mixin(Level.class)
public abstract class LevelAddParticleMixin {
    @Inject(method = "addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V",
            at = @At("HEAD"))
    private void alexsmobsPatch$addParticle(ParticleOptions options, double x, double y, double z,
                                            double xSpeed, double ySpeed, double zSpeed,
                                            CallbackInfo ci) {
        if ((Object) this instanceof ServerLevel level && isVanilla(options)) {
            level.sendParticles(options, x, y, z, 0, xSpeed, ySpeed, zSpeed, 1.0);
        }
    }

    @Inject(method = "addParticle(Lnet/minecraft/core/particles/ParticleOptions;ZZDDDDDD)V",
            at = @At("HEAD"))
    private void alexsmobsPatch$addParticle(ParticleOptions options, boolean overrideLimiter,
                                            boolean alwaysShow, double x, double y, double z,
                                            double xSpeed, double ySpeed, double zSpeed,
                                            CallbackInfo ci) {
        if ((Object) this instanceof ServerLevel level && isVanilla(options)) {
            level.sendParticles(options, overrideLimiter, alwaysShow, x, y, z, 0,
                    xSpeed, ySpeed, zSpeed, 1.0);
        }
    }

    private static boolean isVanilla(ParticleOptions options) {
        var id = BuiltInRegistries.PARTICLE_TYPE.getKey(options.getType());
        return id != null && "minecraft".equals(id.getNamespace());
    }
}
