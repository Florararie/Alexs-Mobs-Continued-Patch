package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityStraddleboard;
import eu.pb4.alexsmobspatch.mixin.DisplayInvoker;
import eu.pb4.polymer.virtualentity.api.data.DisplayEntityData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Quaternionf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Draws a placed straddleboard.
 *
 * <p>The board cannot be an item display itself: a display is not pickable, so a client would never
 * send it the attack or interact packet the mod needs to break or ride the board. Its carrier is a
 * vanilla interaction entity instead, and the board's own model is a real item display spawned at
 * the same spot and moved with it. That keeps the vanilla interaction path intact: the packets name
 * the mod's entity id, so vanilla hands them straight to {@code EntityStraddleboard}.
 */
public final class BoardVisuals {
    private record Link(EntityStraddleboard board, Display.ItemDisplay display) {
    }

    private static final Map<UUID, Link> LINKS = new HashMap<>();

    private BoardVisuals() {
    }

    static void tick(EntityStraddleboard board) {
        if (!(board.level() instanceof ServerLevel level)) {
            return;
        }

        var link = LINKS.get(board.getUUID());
        var display = link == null ? null : link.display();
        if (display == null || display.isRemoved() || display.level() != level) {
            display = new Display.ItemDisplay(EntityType.ITEM_DISPLAY, level);
            var stack = new ItemStack(Items.PAPER);
            stack.set(DataComponents.ITEM_MODEL, EntityVisuals.modelId("straddleboard"));
            display.getSlot(0).set(stack);
            display.setNoGravity(true);

            var invoker = (DisplayInvoker) display;
            // Without a culling box the client stops drawing the display as soon as it is not right
            // under the crosshair, which for a platform under the player is most of the time.
            invoker.amsp$setWidth(1.8f);
            invoker.amsp$setHeight(1.2f);
            // The board moves every tick, so the client has to interpolate between updates.
            invoker.amsp$setPosRotInterpolationDuration(2);

            level.addFreshEntity(display);
            LINKS.put(board.getUUID(), new Link(board, display));
        }

        // The model is built from the mod's own cuboids with its origin at the board's own base.
        // The mod's renderer draws a placed board a quarter block higher than a ridden one and
        // lifts it a little further while the board rocks, and then turns the board about a pivot
        // just below it. A display turns about its own origin instead, so that pivot has to be
        // reproduced by moving the display along the circle the lift traces out.
        float lift = board.isVehicle() ? 0.0f : 0.25f;
        float lean = (board.getRockingAngle(1.0f) + board.getBoardRot()) * Mth.DEG_TO_RAD;
        float reach = lift + Math.abs(board.getBoardRot() * 0.007f);
        display.setPos(board.getX() - reach * Mth.sin(lean), board.getY() + reach * Mth.cos(lean), board.getZ());
        display.setYRot(board.getYRot());
        display.setXRot(board.getXRot());
        // The board leans into turns and rolls around its long axis while rocking, both of which
        // the mod applies as a turn about the model's own Z. A display's yaw and pitch are its
        // entity rotation, so that lean has to go through the transformation instead.
        display.getEntityData().set(DisplayEntityData.LEFT_ROTATION, new Quaternionf().rotateZ(lean));
    }

    /** Drops the displays of boards that are gone, since their tracker no longer ticks. */
    public static void purge() {
        LINKS.values().removeIf(link -> {
            if (link.board().isRemoved() || link.display().isRemoved()
                    || link.board().level() != link.display().level()) {
                link.display().discard();
                return true;
            }
            return false;
        });
    }
}
