package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityHummingbird;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Lets the server set the hummingbird's client-side sip flag so its sip pose can run. */
@Mixin(EntityHummingbird.class)
public interface EntityHummingbirdAccessor {
    @Accessor("sippy")
    void alexsmobsPatch$setSippy(boolean sippy);
}
