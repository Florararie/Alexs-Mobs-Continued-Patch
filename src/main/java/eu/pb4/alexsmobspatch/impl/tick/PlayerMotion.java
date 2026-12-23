package eu.pb4.alexsmobspatch.impl.tick;

import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerPlayer;

/**
 * Sends a server player's own movement back to their client.
 *
 * <p>Alex's Mobs moves the player by setting {@code deltaMovement}, which only has an effect where
 * the game runs that player's physics. A server player has none: its position comes from the
 * client's movement packets, so the mod's climbing, rolling and grappling never move anyone. The
 * vanilla velocity packet is what a server has to send instead, and it carries the movement the
 * mod just computed.
 */
public final class PlayerMotion {
    private PlayerMotion() {
    }

    public static void push(ServerPlayer player) {
        if (player.connection == null) {
            return;
        }
        player.connection.send(new ClientboundSetEntityMotionPacket(player.getId(), player.getDeltaMovement()));
    }
}
