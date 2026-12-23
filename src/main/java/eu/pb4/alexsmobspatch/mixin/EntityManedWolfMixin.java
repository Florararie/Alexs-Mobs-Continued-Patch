package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityManedWolf;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sends the maned wolf's stink puffs while it shakes. The mod spawns its own smelly particle on
 * the client only; a vanilla client cannot see mod particles, so the same light green puff the
 * skunk spray uses stands in for it.
 */
@Mixin(EntityManedWolf.class)
public abstract class EntityManedWolfMixin {
    private static final ColorParticleOption STINK =
            ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, 0xFFACDF94);

    @Inject(method = "tick", at = @At("TAIL"))
    private void alexsmobsPatch$stinkParticles(CallbackInfo ci) {
        var self = (EntityManedWolf) (Object) this;
        if (!(self.level() instanceof ServerLevel level) || !self.isShaking()) {
            return;
        }
        var random = self.getRandom();
        double xSpeed = random.nextGaussian() * 0.02;
        double ySpeed = 0.05 + random.nextGaussian() * 0.02;
        double zSpeed = random.nextGaussian() * 0.02;
        level.sendParticles(STINK, self.getRandomX(0.7), self.getY() + 0.6,
                self.getRandomZ(0.7), 0, xSpeed, ySpeed, zSpeed, 1.0);
    }
}
