package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCockroach;
import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;

import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Server-side stand-in for {@code SoundLaCucaracha}.
 *
 * <p>The mod's client starts a looping {@code la_cucaracha} sound when a cockroach with maracas
 * broadcasts event 67, and stops it when the cockroach stops dancing. A vanilla client has no
 * mod sound instance, so the mod's own recording is sent as an entity-bound sound packet to every
 * player near the cockroach. The recording is about 67 seconds long and the packet is not looped,
 * so it is started again before it ends. As in the mod, only one cockroach within four blocks
 * plays the tune.
 */
public final class CockroachMusic {
    /** The recording lasts 66.865 seconds, which is 1337 ticks. */
    private static final int TRACK_TICKS = 1337;
    /** The mod's merge range: a second cockroach this close (4 blocks) stays silent. */
    private static final double MERGE_DISTANCE_SQR = 16.0;
    /** Where players could still hear the sound, with margin. */
    private static final double HEAR_RANGE = 64.0;
    private static final Identifier SOUND_ID = Identifier.fromNamespaceAndPath("alexsmobs", "la_cucaracha");

    private static final Map<EntityCockroach, Playing> PLAYING = new IdentityHashMap<>();

    private static final class Playing {
        int ticks;
    }

    private CockroachMusic() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (PLAYING.isEmpty()) {
                return;
            }
            for (var iterator = PLAYING.entrySet().iterator(); iterator.hasNext();) {
                var entry = iterator.next();
                var roach = entry.getKey();
                var playing = entry.getValue();
                if (!isActive(roach)) {
                    stop(roach);
                    iterator.remove();
                    continue;
                }
                playing.ticks++;
                if (playing.ticks >= TRACK_TICKS) {
                    playing.ticks = 0;
                    play(roach);
                }
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PLAYING.clear());
    }

    /** Event 67: the cockroach is dancing with maracas and not silent. */
    public static void trigger(EntityCockroach roach) {
        if (!isActive(roach) || PLAYING.containsKey(roach)) {
            return;
        }
        if (hasNearbyPlaying(roach)) {
            return;
        }
        play(roach);
        PLAYING.put(roach, new Playing());
    }

    private static boolean isActive(EntityCockroach roach) {
        return roach.isAlive() && !roach.isRemoved() && roach.hasMaracas()
                && roach.isDancing() && !roach.isSilent();
    }

    private static boolean hasNearbyPlaying(EntityCockroach roach) {
        for (var other : PLAYING.keySet()) {
            if (other == roach || other.level() != roach.level() || !isActive(other)
                    || other.distanceToSqr(roach) >= MERGE_DISTANCE_SQR) {
                continue;
            }
            return true;
        }
        return false;
    }

    private static void play(EntityCockroach roach) {
        if (!(roach.level() instanceof ServerLevel level)) {
            return;
        }
        var sound = Holder.direct(AMSoundRegistry.LA_CUCARACHA.get());
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(roach) <= HEAR_RANGE * HEAR_RANGE) {
                player.connection.send(new ClientboundSoundEntityPacket(sound, SoundSource.RECORDS,
                        roach, 1.0f, 1.0f, player.getRandom().nextLong()));
            }
        }
    }

    private static void stop(EntityCockroach roach) {
        if (!(roach.level() instanceof ServerLevel level)) {
            return;
        }
        var packet = new ClientboundStopSoundPacket(SOUND_ID, SoundSource.RECORDS);
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(roach) <= HEAR_RANGE * HEAR_RANGE) {
                player.connection.send(packet);
            }
        }
    }
}
