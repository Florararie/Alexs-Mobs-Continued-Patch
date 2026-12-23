package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityOrca;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sends the orca's swim wake to players nearby.
 *
 * <p>The mod's {@code EntityOrca.tick} only spawns the wake particles on the client, where the mod
 * renderer would show them. The vanilla client has no orca entity, so the server sends the same
 * dolphin particles from the same positions.
 */
@Mixin(EntityOrca.class)
public abstract class EntityOrcaMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void alexsmobsPatch$wakeParticles(CallbackInfo ci) {
        var self = (EntityOrca) (Object) this;
        if (!(self.level() instanceof ServerLevel level)) {
            return;
        }
        if (!self.isInWater() || self.getDeltaMovement().lengthSqr() <= 0.03) {
            return;
        }
        Vec3 view = self.getViewVector(0.0f);
        float yRotRad = self.getYRot() * Mth.DEG_TO_RAD;
        float sideX = Mth.cos(yRotRad) * 0.9f;
        float sideZ = Mth.sin(yRotRad) * 0.9f;
        float behind = 1.2f - self.getRandom().nextFloat() * 0.7f;
        for (int i = 0; i < 2; i++) {
            level.sendParticles(ParticleTypes.DOLPHIN,
                    self.getX() - view.x * behind + sideX, self.getY() - view.y,
                    self.getZ() - view.z * behind + sideZ, 0, 0.0, 0.0, 0.0, 1.0);
            level.sendParticles(ParticleTypes.DOLPHIN,
                    self.getX() - view.x * behind - sideX, self.getY() - view.y,
                    self.getZ() - view.z * behind - sideZ, 0, 0.0, 0.0, 0.0, 1.0);
        }
    }
}
