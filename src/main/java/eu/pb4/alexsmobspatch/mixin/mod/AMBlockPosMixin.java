package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.misc.AMBlockPos;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

/**
 * The mod converts coordinates with an int cast, which truncates toward zero. Negative
 * coordinates therefore read the block above or to the right of the point. Restore floor
 * conversion, used by the anaconda terrain probes, so parts do not sink or bounce below y 0.
 */
@Mixin(AMBlockPos.class)
public class AMBlockPosMixin {
    @Overwrite
    public static BlockPos fromCoords(double x, double y, double z) {
        return BlockPos.containing(x, y, z);
    }
}
