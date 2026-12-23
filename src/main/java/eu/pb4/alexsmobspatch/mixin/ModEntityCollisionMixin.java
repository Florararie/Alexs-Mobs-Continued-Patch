package eu.pb4.alexsmobspatch.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Stops players standing on or being blocked by the mod's rideable and large mobs.
 *
 * <p>The client is sent a vanilla interaction entity, whose collision box is not solid. The mod's
 * own entities return true from {@code canBeCollidedWith}, so on the server a player standing on
 * the box is held in place while the client sees nothing to stand on. Returning false for players
 * keeps that collision to mobs and projectiles only.
 */
@Mixin(targets = {
        "com.github.alexthe666.alexsmobs.entity.EntityGiantSquid",
        "com.github.alexthe666.alexsmobs.entity.EntityGiantSquidPart",
        "com.github.alexthe666.alexsmobs.entity.EntityLaviathan",
        "com.github.alexthe666.alexsmobs.entity.EntityLaviathanPart",
        "com.github.alexthe666.alexsmobs.entity.EntityRockyRoller",
        "com.github.alexthe666.alexsmobs.entity.EntityStraddleboard",
        "com.github.alexthe666.alexsmobs.entity.EntityTerrapin"
})
public abstract class ModEntityCollisionMixin {
    @Inject(method = "canBeCollidedWith(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"),
            cancellable = true)
    private void alexsmobsPatch$noPlayerCollision(Entity collider,
                                                  CallbackInfoReturnable<Boolean> cir) {
        if (collider instanceof Player) {
            cir.setReturnValue(false);
        }
    }
}
