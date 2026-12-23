package eu.pb4.alexsmobspatch.mixin;

import eu.pb4.alexsmobspatch.impl.tick.PlayerMotion;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Sends the mod's own movement of a server player back to their client.
 *
 * <p>Alex's Mobs moves players by setting {@code deltaMovement} from its entities, effects and
 * blocks. That works in the base mod because the mod's client runs the same code and moves the
 * local player. A server player has no physics on the server, so on a vanilla client the change
 * is never seen: the guster drags other mobs around but cannot lift a player, and the same goes
 * for the bison's launch, the orca's and mantis shrimp's knock-up, the oiled and sunbird effects
 * and the other places the mod pushes or holds an entity.
 *
 * <p>Only a change made with a mod frame on the stack is sent, so vanilla's own player movement
 * keeps its normal handling.
 */
@Mixin(Entity.class)
public abstract class EntitySetDeltaMovementMixin {
    private static final StackWalker WALKER = StackWalker.getInstance();

    /**
     * Stops vanilla's client-authoritative vehicle movement from bypassing the server for mod
     * mobs. Vanilla normally lets a client-controlled vehicle move with the player's own input
     * packets; on the server that leaves a ridden mod mob unable to move. Its tick then calls
     * {@code travelRidden}, where {@code LivingEntityMixin} feeds the last client input to it.
     */
    @Inject(method = "isClientAuthoritative", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$serverAuthoritativeModVehicles(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof LivingEntity living
                && living.getClass().getName().startsWith("com.github.alexthe666.alexsmobs.entity.")
                && living.level() instanceof ServerLevel
                && living.getControllingPassenger() instanceof ServerPlayer) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V", at = @At("TAIL"))
    private void alexsmobsPatch$pushModPlayerMotion(Vec3 movement, CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player)
                || !(player.level() instanceof ServerLevel level)
                || !level.getServer().isSameThread()) {
            return;
        }

        boolean fromMod = WALKER.walk(frames -> frames.anyMatch(frame ->
                frame.getClassName().startsWith("com.github.alexthe666.alexsmobs.")));
        if (fromMod) {
            PlayerMotion.push(player);
        }
    }
}
