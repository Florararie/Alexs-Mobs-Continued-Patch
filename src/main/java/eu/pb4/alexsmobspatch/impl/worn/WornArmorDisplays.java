package eu.pb4.alexsmobspatch.impl.worn;

import eu.pb4.polymer.virtualentity.api.attachment.EntityAttachment;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Hands every player a {@link WornArmorHolder} for as long as they are online.
 *
 * <p>The holder has to exist before a piece is worn, because a display can only be spawned while
 * somebody is watching: adding it on the first tick after joining keeps the first equip visible.
 */
public final class WornArmorDisplays {
    private static final Map<ServerPlayer, WornArmorHolder> HOLDERS = new WeakHashMap<>();

    private WornArmorDisplays() {
    }

    public static void setup() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            var players = server.getPlayerList().getPlayers();

            for (var player : players) {
                if (HOLDERS.containsKey(player)) {
                    continue;
                }

                var holder = new WornArmorHolder(player);
                EntityAttachment.ofTicking(holder, player);
                // Minecraft never sends a player their own entity, so a player is not a tracker of
                // themselves and the attachment would never start watching the one client that most
                // needs to see the wearables. Other players still get added by the entity tracker.
                holder.startWatching(player);
                HOLDERS.put(player, holder);
            }

            // A respawn creates a new player instance, and its displays would otherwise stay where
            // the old one died.
            for (var iterator = HOLDERS.entrySet().iterator(); iterator.hasNext();) {
                var entry = iterator.next();
                if (!players.contains(entry.getKey())) {
                    entry.getValue().destroy();
                    iterator.remove();
                }
            }
        });
    }
}
