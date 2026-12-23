package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.item.ItemDimensionalCarver;
import eu.pb4.alexsmobspatch.impl.tick.ChargeTiming;
import eu.pb4.alexsmobspatch.impl.tick.UtilityTicks;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Ends a held carver and fires the lasso, the squok and the stink ray with the time the button was
 * really held.
 *
 * <p>Vanilla passes the server's use counter to {@code releaseUsing}, and the mod reads the hold
 * length out of it. The release is therefore repeated here with the click's own length, so a tap
 * stays a tap for the lasso and the squok, and never reaches the stink ray's ten-tick minimum. A
 * release for any other item is left to vanilla.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Unique
    private float alexsmobsPatch$savedPlayerXxa;
    @Unique
    private float alexsmobsPatch$savedPlayerZza;
    @Unique
    private boolean alexsmobsPatch$savedPlayerJumping;
    @Unique
    private boolean alexsmobsPatch$riderInputSaved;

    /**
     * Feeds a server controlled player's last input keys into the ridden mob and its rider. The
     * mod's vehicles read the rider's own {@code xxa}, {@code zza} and jumping flag from
     * {@code getRiddenInput}, which a server player never fills in; the vehicle's copy is kept
     * too for the vehicles that read that one instead.
     */
    @Inject(method = "travelRidden", at = @At("HEAD"))
    private void alexsmobsPatch$applyRiderInput(Player player, Vec3 travelVector, CallbackInfo ci) {
        if (!((Object) this instanceof LivingEntity self)
                || !(player instanceof ServerPlayer serverPlayer)
                || self.level().isClientSide()) {
            return;
        }
        Input input = serverPlayer.getLastClientInput();
        float xxa = (input.left() ? 1.0f : 0.0f) - (input.right() ? 1.0f : 0.0f);
        float zza = (input.forward() ? 1.0f : 0.0f) - (input.backward() ? 1.0f : 0.0f);
        self.xxa = xxa;
        self.zza = zza;
        self.setJumping(input.jump());
        this.alexsmobsPatch$savedPlayerXxa = serverPlayer.xxa;
        this.alexsmobsPatch$savedPlayerZza = serverPlayer.zza;
        this.alexsmobsPatch$savedPlayerJumping = serverPlayer.isJumping();
        this.alexsmobsPatch$riderInputSaved = true;
        serverPlayer.xxa = xxa;
        serverPlayer.zza = zza;
        serverPlayer.setJumping(input.jump());
    }

    @Inject(method = "travelRidden", at = @At("RETURN"))
    private void alexsmobsPatch$restoreRiderInput(Player player, Vec3 travelVector, CallbackInfo ci) {
        if (this.alexsmobsPatch$riderInputSaved && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.xxa = this.alexsmobsPatch$savedPlayerXxa;
            serverPlayer.zza = this.alexsmobsPatch$savedPlayerZza;
            serverPlayer.setJumping(this.alexsmobsPatch$savedPlayerJumping);
            this.alexsmobsPatch$riderInputSaved = false;
        }
    }

    @Inject(method = "releaseUsingItem", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$releaseCharge(CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer player)) {
            return;
        }

        // The carve overlay follows the use, so it goes away with the release even in the tick
        // before the carver's own pass notices the use has ended.
        if (player.getMainHandItem().getItem() instanceof ItemDimensionalCarver
                || player.getOffhandItem().getItem() instanceof ItemDimensionalCarver) {
            UtilityTicks.endCarve(player);
        }
        if (!player.isUsingItem()) {
            return;
        }

        ItemStack item = player.getUseItem();
        if (!ChargeTiming.isChargeItem(item.getItem())) {
            return;
        }
        if (!ItemStack.isSameItem(player.getItemInHand(player.getUsedItemHand()), item)) {
            return;
        }

        // The mod's own duration, which is what its release subtracts the time left from.
        int duration = ChargeTiming.modUseDuration(item);
        int hold = ChargeTiming.elapsed(player, duration);

        item.releaseUsing(player.level(), player, duration - hold);
        player.stopUsingItem();
        ci.cancel();
    }
}
