package eu.pb4.alexsmobspatch.impl.entity;

import eu.pb4.alexsmobspatch.mixin.DisplayInvoker;
import eu.pb4.polymer.virtualentity.api.data.DisplayEntityData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

/**
 * The mod's ropes, drawn as one stretched strip instead of the dotted line of dust particles the
 * patch used to emit.
 *
 * <p>Vanilla has no rope an entity can own, so each rope is a single item display carrying a
 * generated band texture. A display's model is aimed with its own yaw and pitch and its length is
 * the Y scale, which is why the rope model points along Y: the half turn an item display adds is
 * about Y, so the model keeps pointing where the yaw and pitch put it.
 *
 * <p>One display per rope, not a chain of short ones: each display interpolates its own position
 * and rotation between updates, so a chain's pieces never quite meet mid-swing and a rope reads as
 * a row of separate sticks. A single strip is continuous from end to end, and its texture's 24
 * bands land one per band of the mod's own 24-segment ribbon.
 *
 * <p>The ropes follow things the mod draws them for: the projectile on its way out, and the mob a
 * lasso has caught. The latter is what makes a lassoed mob readable at all - the mod threads a vine
 * from the mob back to the thrower, and without it the mob simply follows its owner.
 */
public final class RopeVisuals {
    /** The strip is two pixels wide on a sixteen-wide texture scaled by this. */
    private static final float DEFAULT_WIDTH = 1.6f;

    /**
     * RenderSquidGrapple draws a 0.4-block tentacle, RenderVineLasso a 0.2-block vine and the
     * tendon whip a 0.2-block neck. The generated strip is about 0.1 blocks at scale one, so
     * each rope scales its own width to match.
     */
    private static float widthFor(String model) {
        return switch (model) {
            case "tentacle_rope" -> 4.0f;
            case "vine_rope", "tendon_rope" -> 2.0f;
            default -> DEFAULT_WIDTH;
        };
    }

    private record Link(Entity anchor, String model, BooleanSupplier valid, Display.ItemDisplay part) {
        void discard() {
            this.part.discard();
        }
    }

    private static final Map<String, Link> LINKS = new HashMap<>();

    private RopeVisuals() {
    }

    /**
     * Draws, or redraws, the rope anchored to an entity.
     *
     * @param valid whether the rope still belongs there; checked every server tick, because a
     *              lasso lets go without removing the mob it was on
     */
    public static void update(Entity anchor, String model, Vec3 from, Vec3 to, BooleanSupplier valid) {
        updateNamed(anchor, "", model, from, to, valid);
    }

    /** Draws or redraws a rope in one named slot of an entity, for entities with several ropes. */
    public static void updateNamed(Entity anchor, String slot, String model, Vec3 from, Vec3 to,
                                   BooleanSupplier valid) {
        if (!(anchor.level() instanceof ServerLevel level)) {
            return;
        }
        String key = anchor.getUUID() + (slot.isEmpty() ? "" : ":" + slot);

        var delta = to.subtract(from);
        double length = delta.length();
        if (length < 1.0e-3) {
            return;
        }
        var direction = delta.scale(1.0 / length);
        // DisplayRenderer aims a fixed display with rotationYXZ(-yaw, +pitch), and the rope model
        // points along the model's Y. Solving that rotation for the direction gives these two.
        float yaw = (float) Math.toDegrees(Math.atan2(-direction.x, direction.z));
        float pitch = (float) Math.toDegrees(Math.acos(Mth.clamp(direction.y, -1.0, 1.0)));
        var middle = from.add(to).scale(0.5);

        var link = LINKS.get(key);
        if (link == null || link.anchor() != anchor) {
            // A new display has to be spawned already at its final pose: anything left at the
            // default pose is sent in the spawn packet, and the client then glides it over from
            // there once interpolation starts.
            if (link != null) {
                link.discard();
            }
            link = new Link(anchor, model, valid,
                    create(level, model, middle, yaw, pitch, (float) length, widthFor(model)));
            LINKS.put(key, link);
            return;
        }
        if (!link.model().equals(model)) {
            setItem(link.part(), model);
            link = new Link(anchor, model, valid, link.part());
            LINKS.put(key, link);
        }

        var part = link.part();
        part.setPos(middle.x, middle.y, middle.z);
        part.setYRot(yaw);
        part.setXRot(pitch);
        float width = widthFor(model);
        part.getEntityData().set(DisplayEntityData.SCALE,
                new Vector3f(width, (float) length, width));
    }

    /** Drops the main rope anchored to an entity, if it has one. */
    public static void remove(Entity anchor) {
        removeNamed(anchor, "");
    }

    /** Drops one named rope slot of an entity, if it has one. */
    public static void removeNamed(Entity anchor, String slot) {
        String key = anchor.getUUID() + (slot.isEmpty() ? "" : ":" + slot);
        var link = LINKS.remove(key);
        if (link != null) {
            link.discard();
        }
    }

    /** Drops ropes whose anchor is gone or whose reason for existing has ended. */
    public static void purge(MinecraftServer server) {
        var iterator = LINKS.entrySet().iterator();
        while (iterator.hasNext()) {
            var link = iterator.next().getValue();
            if (link.anchor().isRemoved() || !link.anchor().isAlive()
                    || !link.valid().getAsBoolean()) {
                link.discard();
                iterator.remove();
            }
        }
    }

    /** Dropped at shutdown, since a display is a saved entity and would outlive its anchor. */
    public static void discardAll() {
        LINKS.values().forEach(Link::discard);
        LINKS.clear();
    }

    private static Display.ItemDisplay create(ServerLevel level, String model, Vec3 pos,
                                              float yaw, float pitch, float length,
                                              float width) {
        var display = new Display.ItemDisplay(EntityType.ITEM_DISPLAY, level);
        display.setNoGravity(true);
        display.setSilent(true);
        display.setPos(pos.x, pos.y, pos.z);
        display.setYRot(yaw);
        display.setXRot(pitch);
        display.getEntityData().set(DisplayEntityData.BILLBOARD, EntityVisuals.FIXED);
        display.getEntityData().set(DisplayEntityData.SHADOW_RADIUS, 0.0f);
        display.getEntityData().set(DisplayEntityData.SHADOW_STRENGTH, 0.0f);
        display.getEntityData().set(DisplayEntityData.SCALE, new Vector3f(width, length, width));
        // One tick of interpolation keeps the strip smooth between server ticks without lagging
        // behind the ends it joins; three ticks left every rope trailing its anchor.
        ((DisplayInvoker) display).amsp$setPosRotInterpolationDuration(1);
        setItem(display, model);
        level.addFreshEntity(display);
        return display;
    }

    private static void setItem(Display.ItemDisplay display, String model) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL, EntityVisuals.modelId(model));
        display.getSlot(0).set(stack);
    }
}
