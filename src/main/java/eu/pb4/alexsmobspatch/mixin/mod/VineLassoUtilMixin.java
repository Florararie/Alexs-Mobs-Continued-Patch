package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.entity.util.VineLassoUtil;
import eu.pb4.alexsmobspatch.impl.entity.LassoVisuals;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The mod already ticks every lassoed mob here, on the server, to make it follow its owner. The
 * vine the mod's own client draws from that mob is rebuilt from the same call, so it exists exactly
 * as long as the lasso does without the patch scanning for lassoed mobs itself.
 */
@Mixin(VineLassoUtil.class)
public class VineLassoUtilMixin {
    @Inject(method = "tickLasso", at = @At("HEAD"))
    private static void alexsmobsPatch$vineVisual(LivingEntity lassoed, CallbackInfo ci) {
        LassoVisuals.tick(lassoed);
    }
}
