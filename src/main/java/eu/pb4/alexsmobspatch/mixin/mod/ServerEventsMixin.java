package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.fabric.forge.event.entity.player.PlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Does not give the Animal Dictionary on first login. The book opens a client-side GUI from
 * Alex's Mobs, so a vanilla client with Polymer cannot open it.
 */
@Mixin(targets = "com.github.alexthe666.alexsmobs.event.ServerEvents")
public class ServerEventsMixin {
    @Inject(method = "onPlayerLoggedIn", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$skipAnimalDictionary(PlayerEvent.PlayerLoggedInEvent event,
                                                     CallbackInfo ci) {
        ci.cancel();
    }
}
