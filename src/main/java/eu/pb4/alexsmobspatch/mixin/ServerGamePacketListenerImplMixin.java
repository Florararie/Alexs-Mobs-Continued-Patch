package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityFlutter;
import com.github.alexthe666.alexsmobs.item.ILeftClick;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Restores the left-click behaviour of the tendon whip and the falconry glove.
 *
 * <p>Alex's Mobs triggers {@code ILeftClick} from its own client, on a click that hits neither a
 * block nor an entity, and tells the server through a mod packet. A vanilla client sends only the
 * arm swing, so the whip could never reach for a mob further away than melee: its twelve-block
 * search only ran on a successful hit. The swing is the only signal available, so it is used only
 * when the player's crosshair is on empty space, which is exactly the client's left-click-empty.
 *
 * <p>The whip only reaches while its attack indicator is charged: {@code onLeftClick} asks for
 * {@code getAttackStrengthScale > 0.9}. That works in the base mod because the check also runs on
 * the client, where {@code Minecraft.startAttack} has just reset the meter for the empty click it
 * fires the event for. The server never learnt about that reset - only a real attack resets it
 * there - so its own meter stayed full and the whip reached on every click, however early. The same
 * reset is repeated here, after the click has been handled, which is the order the client uses.
 *
 * <p>The injection point matters: {@code handleAnimate} first calls {@code ensureRunningOnSameThread},
 * which schedules the packet onto the server thread and throws on the network thread. Running at the
 * head of the method would therefore reach the mod's item from that thread, and the whip spawning a
 * tendon segment there makes c2me abort the connection with {@code Async entity load}.
 */
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerImplMixin {
    /** How far the client looks when it decides what a click hit; wider than one block of reach. */
    private static final double AMSP_LOOK_DISTANCE = 5.0;

    @Shadow
    public ServerPlayer player;

    /**
     * Completes an interaction the vanilla client cannot finish for the mod's carrier entities.
     *
     * <p>Every mod mob is sent to the client as a vanilla interaction entity, whose own
     * {@code interact} always reports success. The client therefore stops after trying the main
     * hand and never tries the off hand, as the mod's own client does when the main hand has no
     * use for the mob. It also never swings, because the interaction's own response is not a
     * client-swing success. The server tries the off hand here, and plays the swing the mod's
     * client would have played so the action is visible to everyone including the clicking player.
     */
    @ModifyExpressionValue(method = "handleInteract", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerPlayer;interactOn(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/InteractionResult;"))
    private InteractionResult alexsmobsPatch$interactCarrier(InteractionResult result,
                                                             @Local Entity target,
                                                             @Local InteractionHand hand,
                                                             @Local Vec3 location) {
        if (!EntityVisuals.isInteractionCarrier(target.getType())) {
            return result;
        }
        if (result instanceof InteractionResult.Success success) {
            if (success.swingSource() != InteractionResult.SwingSource.SERVER) {
                // A tamed owned flutter answers any non-flower main-hand item with its command
                // cycle and a success, which hides a flower pot held in the off hand from the
                // vanilla client's hand loop. Try that pot before reporting the main-hand use.
                if (hand == InteractionHand.MAIN_HAND && alexsmobsPatch$flutterOffhandPot(target)) {
                    InteractionResult off = this.player.interactOn(target, InteractionHand.OFF_HAND, location);
                    if (off instanceof InteractionResult.Success offSuccess) {
                        this.player.swing(InteractionHand.OFF_HAND, true);
                        return offSuccess.swingSource() == InteractionResult.SwingSource.SERVER
                                ? new InteractionResult.Success(InteractionResult.SwingSource.CLIENT,
                                        offSuccess.itemContext())
                                : offSuccess;
                    }
                }
                // The carrier client never swings for a vanilla interaction success, and the mod
                // reports its own pickups as client-swung; play that swing on the server instead.
                this.player.swing(hand, true);
            }
            return success;
        }
        if (hand == InteractionHand.MAIN_HAND) {
            InteractionResult off = this.player.interactOn(target, InteractionHand.OFF_HAND, location);
            if (off instanceof InteractionResult.Success offSuccess) {
                this.player.swing(InteractionHand.OFF_HAND, true);
                // Vanilla would swing with the packet's hand for a server-swung result, which is
                // the wrong arm here; the off-hand swing above is already sent to everyone.
                return offSuccess.swingSource() == InteractionResult.SwingSource.SERVER
                        ? new InteractionResult.Success(InteractionResult.SwingSource.CLIENT,
                                offSuccess.itemContext())
                        : offSuccess;
            }
        }
        return result;
    }

    /** Whether the off-hand flower pot can pot this tamed owned flutter. */
    private boolean alexsmobsPatch$flutterOffhandPot(Entity target) {
        if (!(target instanceof EntityFlutter flutter)
                || !flutter.isTame()
                || !flutter.isOwnedBy(this.player)
                || flutter.isPotted()) {
            return false;
        }
        if (!this.player.getOffhandItem().is(Items.FLOWER_POT)) {
            return false;
        }
        var main = this.player.getMainHandItem();
        return !main.is(Items.FLOWER_POT) && !main.is(ItemTags.SMALL_FLOWERS);
    }

    /**
     * Lets a water bucket pick up a bucketable mob even when the client's click missed its box.
     *
     * <p>Mobs are shown to the client as an interaction entity and the vanilla client only sends
     * the interact packet when its crosshair ray hits that box. Fish are small and move, so a
     * click on the visible fish can miss the box: the client then falls through to a plain item
     * use, which is what this method receives. When the held item is a water bucket, the server
     * looks down the same ray for a bucketable carrier within reach and starts the mod's own
     * pickup on it. A water bucket is what the base mod requires; an empty bucket does nothing.
     */
    @Inject(method = "handleUseItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerPlayerGameMode;useItem(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"))
    private void alexsmobsPatch$bucketCarrierOnUse(ServerboundUseItemPacket packet, CallbackInfo ci) {
        if (this.player.isSpectator()) {
            return;
        }
        var hand = packet.getHand();
        if (!this.player.getItemInHand(hand).is(Items.WATER_BUCKET)) {
            return;
        }
        var level = this.player.level();
        var eye = this.player.getEyePosition();
        var look = Vec3.directionFromRotation(packet.getXRot(), packet.getYRot());
        var end = eye.add(look.scale(this.player.blockInteractionRange()));
        var search = this.player.getBoundingBox().expandTowards(end.subtract(eye)).inflate(1.0);
        Entity best = null;
        Vec3 bestHit = null;
        double bestDistance = Double.MAX_VALUE;
        for (var target : level.getEntities(this.player, search, candidate ->
                candidate instanceof Bucketable && candidate.isAlive()
                        && EntityVisuals.isInteractionCarrier(candidate.getType()))) {
            var hit = target.getBoundingBox().inflate(0.3).clip(eye, end);
            if (hit.isPresent()) {
                double distance = hit.get().distanceToSqr(eye);
                if (distance < bestDistance) {
                    best = target;
                    bestHit = hit.get();
                    bestDistance = distance;
                }
            }
        }
        if (best == null) {
            return;
        }
        if (this.player.interactOn(best, hand, bestHit.subtract(best.position())) instanceof InteractionResult.Success) {
            this.player.swing(hand, true);
            ci.cancel();
        }
    }

    @Inject(method = "handleAnimate", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/server/level/ServerLevel;)V",
            shift = At.Shift.AFTER))
    private void alexsmobsPatch$leftClickItems(ServerboundSwingPacket packet, CallbackInfo ci) {
        var level = this.player.level();
        Vec3 eye = this.player.getEyePosition(1.0f);
        Vec3 reach = this.player.getLookAngle().scale(AMSP_LOOK_DISTANCE);
        Vec3 end = eye.add(reach);

        if (level.clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, this.player))
                .getType() != HitResult.Type.MISS) {
            return;
        }

        var box = this.player.getBoundingBox().expandTowards(reach).inflate(1.0);
        for (var target : level.getEntities(this.player, box,
                entity -> (entity instanceof LivingEntity || EntityVisuals.isInteractionCarrier(entity.getType()))
                        && entity != this.player && entity.isPickable())) {
            if (target.getBoundingBox().inflate(target.getPickRadius()).clip(eye, end).isPresent()) {
                return;
            }
        }

        // The mod runs both hands, since either one may hold the item.
        for (var hand : InteractionHand.values()) {
            var stack = this.player.getItemInHand(hand);
            if (stack.getItem() instanceof ILeftClick leftClick) {
                leftClick.onLeftClick(stack, this.player);
            }
        }

        // `Minecraft.startAttack` resets the attack meter for the empty click it is firing this
        // swing for, after the event has been handled. Without it the server's meter stays full and
        // every click passes a charge-gated item's check.
        this.player.resetAttackStrengthTicker();
    }
}
