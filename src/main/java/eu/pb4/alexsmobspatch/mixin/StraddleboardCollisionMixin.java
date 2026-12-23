package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityStraddleboard;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Keeps the straddleboard from pushing or colliding with players on the server side. */
@Mixin(EntityStraddleboard.class)
public abstract class StraddleboardCollisionMixin {
    @Inject(method = "canCollideWith(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"),
            cancellable = true)
    private void alexsmobsPatch$noPlayerCollision(Entity other, CallbackInfoReturnable<Boolean> cir) {
        if (other instanceof Player) {
            cir.setReturnValue(false);
        }
    }
}
