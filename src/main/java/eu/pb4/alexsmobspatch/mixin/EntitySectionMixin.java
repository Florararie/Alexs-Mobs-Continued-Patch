package eu.pb4.alexsmobspatch.mixin;

import net.minecraft.util.ClassInstanceMultiMap;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySection;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.stream.Stream;

/**
 * Iterates a chunk section's entities over a copy, so moving one cannot cut the pass short.
 *
 * <p>{@code PersistentEntitySectionManager.updateChunkStatus} walks a section's entities and, for
 * each, starts or stops its tracking. Those callbacks are not inert: Fabric fires
 * {@code ServerEntityEvents.ENTITY_LOAD} from {@code onTrackingStart} and {@code ENTITY_UNLOAD} from
 * {@code onTrackingEnd}, both inside that walk, so a mod that spawns, discards or teleports an entity
 * from one of them changes the very list being walked. The walk then dies with a
 * {@code ConcurrentModificationException} from the section's own list, the chunks not reached yet
 * keep their old visibility and never start or stop ticking, and the stack only ever names vanilla
 * because the change happened in a callback rather than in the loop.
 *
 * <p>A copy keeps the walk complete. An entity that arrives in the middle is tracked by
 * {@code addEntity} as it is added, and one that leaves is untracked by whoever removed it, so
 * nothing here depends on seeing the change.
 */
@Mixin(EntitySection.class)
public abstract class EntitySectionMixin<T extends EntityAccess> {
    @Shadow
    @Final
    private ClassInstanceMultiMap<T> storage;

    @Inject(method = "getEntities()Ljava/util/stream/Stream;", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$iterateOverACopy(CallbackInfoReturnable<Stream<T>> cir) {
        cir.setReturnValue(new ArrayList<>(this.storage).stream());
    }
}
