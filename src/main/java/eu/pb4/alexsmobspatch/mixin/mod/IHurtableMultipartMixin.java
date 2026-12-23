package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.entity.IHurtableMultipart;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * The mod's angle limiter wraps its result into [0, 360). Its callers pass the result as a
 * multipart segment pitch to {@code setXRot} or {@code Entity.moveTo}, which clamp pitch to
 * [-90, 90]. A negative pitch therefore became 350 and was clamped to +90, so a segment that
 * crossed level snapped upright instead of settling. Keep the result wrapped to [-180, 180].
 */
@Mixin(IHurtableMultipart.class)
public interface IHurtableMultipartMixin {
    @Overwrite
    default float limitAngle(float sourceAngle, float targetAngle, float maximumChange) {
        float change = Mth.wrapDegrees(targetAngle - sourceAngle);
        if (change > maximumChange) {
            change = maximumChange;
        }
        if (change < -maximumChange) {
            change = -maximumChange;
        }
        return Mth.wrapDegrees(sourceAngle + change);
    }
}
