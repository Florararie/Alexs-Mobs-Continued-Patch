package eu.pb4.alexsmobspatch.impl.tick;

import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.github.alexthe666.alexsmobs.item.ItemSquidGrapple;
import com.github.alexthe666.alexsmobs.item.ItemStinkRay;
import com.github.alexthe666.alexsmobs.item.ItemVineLasso;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * The real hold time of the charge items.
 *
 * <p>The mod works out how long the button was held from the server's use counter, and that counter
 * is only honest while the server and the client agree on when the use began. On a vanilla client
 * that agreement is not guaranteed for an item the client does not have, so a release could arrive
 * with a counter left over from an earlier click: the stink ray fired on a tap and the lasso and
 * the squok always reached their full charge. The click that starts the use is observed here
 * instead, from the use packet itself, and the release is replayed with the time the button was
 * really down.
 */
public final class ChargeTiming {
    private static final Map<UUID, Integer> STARTED = new HashMap<>();

    private ChargeTiming() {
    }

    /** Items whose shot is fired on release and whose power is the length of the hold. */
    public static boolean isChargeItem(Item item) {
        return item == AMItemRegistry.VINE_LASSO.get()
                || item == AMItemRegistry.SQUID_GRAPPLE.get()
                || item == AMItemRegistry.STINK_RAY.get();
    }

    /**
     * A use packet arrived, which is always the start of a new click.
     *
     * <p>A use the server still believes is open belongs to a click the client already let go of,
     * and its counter is what the mod would otherwise fire with, so it is dropped without firing.
     */
    public static void begin(ServerPlayer player, Item item) {
        if (!isChargeItem(item)) {
            return;
        }
        if (player.isUsingItem() && isChargeItem(player.getUseItem().getItem())) {
            player.stopUsingItem();
        }
        STARTED.put(player.getUUID(), player.tickCount);
    }

    /**
     * The duration the mod itself measures the hold against.
     *
     * <p>All three items fire with {@code getUseDuration(stack) - time}, and that is the item's own
     * single-argument method, not the stack's. On this server the two disagree - the stack reports a
     * value in the low seventy thousands that also drifts between clicks, while the item's own
     * method returns the mod's 72000 - and measuring against the wrong one leaves every shot at
     * full power: the leftover difference is added to the hold, so a two-tick tap came out as a
     * two-thousand-tick charge.
     */
    public static int modUseDuration(ItemStack stack) {
        Item item = stack.getItem();
        if (item instanceof ItemVineLasso lasso) {
            return lasso.getUseDuration(stack);
        }
        if (item instanceof ItemSquidGrapple squok) {
            return squok.getUseDuration(stack);
        }
        if (item instanceof ItemStinkRay ray) {
            return ray.getUseDuration(stack);
        }
        return 0;
    }

    /** Ticks the button was down for the current click, clamped to the item's own duration. */
    public static int elapsed(ServerPlayer player, int duration) {
        Integer start = STARTED.remove(player.getUUID());
        int ticks = start == null ? duration - player.getUseItemRemainingTicks() : player.tickCount - start;
        return Math.max(0, Math.min(ticks, duration));
    }

    /** Forgets players who left while still holding the button. */
    public static void removeIf(Predicate<UUID> predicate) {
        STARTED.keySet().removeIf(predicate);
    }
}
