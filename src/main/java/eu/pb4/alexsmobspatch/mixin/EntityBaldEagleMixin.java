package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityBaldEagle;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Flies a launched, capped eagle under its owner's look direction on the server.
 *
 * <p>The base mod sends the owner's look through {@code MessageUpdateEagleControls} from its own
 * client, which only happens while the mod's camera is attached to the eagle. A vanilla client
 * never switches the camera, so the eagle stayed uncontrolled and its landing goal brought it
 * straight back. The owner's rotation is the same information and is already on the server.
 */
@Mixin(EntityBaldEagle.class)
public abstract class EntityBaldEagleMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void alexsmobsPatch$controlLaunchedEagle(CallbackInfo ci) {
        var eagle = (EntityBaldEagle) (Object) this;
        if (!(eagle.level() instanceof ServerLevel) || !eagle.isTame() || !eagle.hasCap()
                || !eagle.isLaunched() || eagle.isPassenger() || eagle.shouldHoodedReturn()) {
            return;
        }
        if (!(eagle.getOwner() instanceof ServerPlayer owner)) {
            return;
        }
        eagle.directFromPlayer(Mth.wrapDegrees(owner.getYRot()), owner.getXRot(), false, null);
    }

    /**
     * Stops fish oil from taming an already tamed eagle again forever.
     *
     * <p>{@code mobInteract} puts the tameables check before the tamed check and never asks
     * whether the eagle is already tamed, so every fish oil after taming consumed the item and
     * rolled the heart or the gray failed-tame particle even though the eagle was tame. The second
     * {@code ItemStack.is(TagKey)} call in the method is the tameables check; making it false for
     * a tamed eagle sends the interaction down the normal tamed branch instead.
     */
    @ModifyExpressionValue(method = "mobInteract", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z", ordinal = 1))
    private boolean alexsmobsPatch$stopTamingTamedEagle(boolean original) {
        return original && !((EntityBaldEagle) (Object) this).isTame();
    }
}
