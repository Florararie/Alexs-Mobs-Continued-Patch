package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityCaiman;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sends the caiman's bellow splash to players nearby.
 *
 * <p>The mod's {@code EntityCaiman.tick} spawns the splash only in its client branch. A vanilla
 * client has no caiman entity to run that branch, so the server sends the same ring of splashes.
 */
@Mixin(EntityCaiman.class)
public abstract class EntityCaimanMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void alexsmobsPatch$bellowSplash(CallbackInfo ci) {
        var self = (EntityCaiman) (Object) this;
        if (!(self.level() instanceof ServerLevel level)) {
            return;
        }
        if (!self.isInWater() || !self.isBellowing()) {
            return;
        }
        int particles = 4 + self.getRandom().nextInt(3);
        for (int i = 0; i <= particles; i++) {
            Vec3 particleVec = new Vec3(0, 0, 1.0F)
                    .yRot((i / (float) particles) * Mth.PI * 2.0F)
                    .add(self.position());
            double particleY = self.getBoundingBox().minY + self.getFluidHeight(FluidTags.WATER);
            level.sendParticles(ParticleTypes.SPLASH, particleVec.x, particleY, particleVec.z,
                    0, 0.0, 0.3, 0.0, 1.0);
        }
    }
}
