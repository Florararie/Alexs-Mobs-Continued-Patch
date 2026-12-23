package eu.pb4.alexsmobspatch.mixin;

import net.minecraft.world.entity.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * {@code Display} keeps its own setters private; the server only ever configures a display through
 * its tracked data. The straddleboard visual is a real display entity, not a virtual one, so it
 * needs the setters themselves.
 */
@Mixin(Display.class)
public interface DisplayInvoker {
    @Invoker("setWidth")
    void amsp$setWidth(float width);

    @Invoker("setHeight")
    void amsp$setHeight(float height);

    @Invoker("setPosRotInterpolationDuration")
    void amsp$setPosRotInterpolationDuration(int duration);
}
