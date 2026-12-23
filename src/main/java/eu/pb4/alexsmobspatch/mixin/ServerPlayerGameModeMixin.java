package eu.pb4.alexsmobspatch.mixin;

import eu.pb4.alexsmobspatch.impl.tick.ChargeTiming;
import eu.pb4.alexsmobspatch.impl.tick.UtilityTicks;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Remembers when a chargeable item was clicked and starts a carver's hold.
 *
 * <p>A use packet is sent once per click, so the head of {@code useItem} is the exact moment the
 * button went down, no matter what the server's own use counter says. The click is recorded there,
 * before the mod starts the use, because the mod's own release cancels any use it finds open.
 *
 * <p>The carve starts at the return instead, and only if the mod's use is really running. A click
 * during the portal cooldown, or with a carver that has no durability left, makes the mod's {@code
 * use} fail without starting anything, and a swing for it would then never stop: the client keeps
 * sending a use packet every few ticks while the button is held, and each one used to restart the
 * carve. Gating on the use also means the swing and the cracks end with the mod's own carve, which
 * the mod stops itself when the player walks more than three blocks from the point.
 */
@Mixin(ServerPlayerGameMode.class)
public abstract class ServerPlayerGameModeMixin {
    @Inject(method = "useItem", at = @At("HEAD"))
    private void alexsmobsPatch$chargeStart(ServerPlayer player, Level level, ItemStack stack,
                                             InteractionHand hand,
                                             CallbackInfoReturnable<InteractionResult> cir) {
        if (!level.isClientSide()) {
            ChargeTiming.begin(player, stack.getItem());
        }
    }

    @Inject(method = "useItem", at = @At("RETURN"))
    private void alexsmobsPatch$carveStart(ServerPlayer player, Level level, ItemStack stack,
                                           InteractionHand hand,
                                           CallbackInfoReturnable<InteractionResult> cir) {
        if (level.isClientSide() || !player.isUsingItem()) {
            return;
        }
        UtilityTicks.beginCarve(player, player.getUseItem());
    }
}
