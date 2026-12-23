package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.entity.ai.GrizzlyBearAIAprilFools;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

/**
 * Keeps Freddy from starting his routine on a player who is already dead.
 *
 * <p>The goal searches for its victim with {@code Level.getNearestPlayer}, which does not skip
 * dead players: a player still on the death screen stays in the player list. The predicate only
 * checks line of sight and the power-down effect, so after Freddy kills someone he picks the
 * corpse as his target again and plays the whole power-down, music box and scream cycle once
 * more, for as long as the player stays on the death screen. Both checks here require the target
 * to be alive and not a spectator, and the goal also gives up as soon as its target dies.
 */
@Mixin(GrizzlyBearAIAprilFools.class)
public abstract class GrizzlyBearAIAprilFoolsMixin {
    @Shadow
    private Player target;

    @Redirect(method = "canUse", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getNearestPlayer(DDDDLjava/util/function/Predicate;)Lnet/minecraft/world/entity/player/Player;"))
    private Player alexsmobsPatch$nearestLivingPlayer(Level level, double x, double y, double z,
                                                     double range, Predicate<Entity> predicate) {
        return level.getNearestPlayer(x, y, z, range,
                entity -> entity.isAlive() && !entity.isSpectator() && predicate.test(entity));
    }

    @Inject(method = "canContinueToUse", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$stopOnDeadTarget(CallbackInfoReturnable<Boolean> cir) {
        if (this.target != null && (!this.target.isAlive() || this.target.isSpectator())) {
            cir.setReturnValue(false);
        }
    }
}
