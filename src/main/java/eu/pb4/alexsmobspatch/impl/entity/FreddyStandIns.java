package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear;
import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;

import java.util.HashMap;
import java.util.Map;

/**
 * Server-side stand-ins for the April Fools bear's client-only effects.
 *
 * <p>The mod's client starts a looping music-box sound when the bear broadcasts event 67 and
 * draws a full-screen Freddy particle on the victim when it broadcasts event 68. A vanilla client
 * has neither the mod's sound instances nor its particle. The server pack carries the mod's own
 * {@code sounds.json} and recording, so event 67 plays the real music-box tune once at the bear
 * and the tune is stopped when the bear leaves its music-box state; event 68 gets a brief screen
 * flash on each nearby player in place of the bear model. The scream itself is played by the mod
 * on the server.
 *
 * <p>Like the base mod, one music box plays between bears that stand close to each other: the
 * first bear to start keeps the tune, and another bear within four blocks stays silent while it
 * hears one.
 */
public final class FreddyStandIns {
    /** Music-box loudness and pitch, as the base mod's client sound sets them. */
    private static final float MUSIC_BOX_VOLUME = 3.0f;
    private static final float MUSIC_BOX_PITCH = 1.0f;
    /**
     * The music-box recording lasts about 62 seconds. A tune that runs longer than that is started
     * again at this interval so it keeps playing without overlapping itself.
     */
    private static final int MUSIC_BOX_TRACK_TICKS = 1242;
    /**
     * Base-mod rule: a second music box within this squared distance (4 blocks) stays silent, so
     * the same tune is not heard twice at different positions.
     */
    private static final double MUSIC_BOX_MERGE_DISTANCE_SQR = 16.0;
    /** Where players could still hear a stopped music box, with margin. */
    private static final double MUSIC_BOX_STOP_RANGE = 64.0;
    /** How far the original jumpscare particle reaches around the bear. */
    private static final double JUMPSCARE_RANGE = 64.0;
    private static final Identifier MUSIC_BOX_SOUND_ID =
            Identifier.fromNamespaceAndPath("alexsmobs", "april_fools_music_box");

    private static final Map<EntityGrizzlyBear, MusicBox> MUSIC_BOXES = new HashMap<>();

    private static final class MusicBox {
        boolean playing;
        int ticks;
    }

    private FreddyStandIns() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (MUSIC_BOXES.isEmpty()) {
                return;
            }
            var iterator = MUSIC_BOXES.entrySet().iterator();
            while (iterator.hasNext()) {
                var entry = iterator.next();
                var bear = entry.getKey();
                var box = entry.getValue();
                if (bear.isRemoved() || !bear.isAlive() || bear.getAprilFoolsFlag() != 4) {
                    if (box.playing) {
                        stopMusicBox(bear);
                    }
                    iterator.remove();
                    continue;
                }
                if (!box.playing) {
                    if (!hasNearbyMusicBox(bear)) {
                        playMusicBox(bear);
                        box.playing = true;
                        box.ticks = 0;
                    }
                    continue;
                }
                box.ticks++;
                if (box.ticks >= MUSIC_BOX_TRACK_TICKS) {
                    box.ticks = 0;
                    playMusicBox(bear);
                }
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> MUSIC_BOXES.clear());
    }

    /** Whether another bear close by is already playing its music box. */
    private static boolean hasNearbyMusicBox(EntityGrizzlyBear bear) {
        for (var entry : MUSIC_BOXES.entrySet()) {
            var other = entry.getKey();
            if (other == bear || !entry.getValue().playing || other.level() != bear.level()
                    || !other.isAlive() || other.isRemoved()
                    || other.getAprilFoolsFlag() != 4) {
                continue;
            }
            if (other.distanceToSqr(bear) < MUSIC_BOX_MERGE_DISTANCE_SQR) {
                return true;
            }
        }
        return false;
    }

    private static void playMusicBox(EntityGrizzlyBear bear) {
        if (!(bear.level() instanceof ServerLevel level)) {
            return;
        }
        level.playSound(null, bear.getX(), bear.getY(), bear.getZ(),
                AMSoundRegistry.APRIL_FOOLS_MUSIC_BOX.get(), SoundSource.RECORDS,
                MUSIC_BOX_VOLUME, MUSIC_BOX_PITCH);
    }

    private static void stopMusicBox(EntityGrizzlyBear bear) {
        if (!(bear.level() instanceof ServerLevel level)) {
            return;
        }
        var packet = new ClientboundStopSoundPacket(MUSIC_BOX_SOUND_ID, SoundSource.RECORDS);
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(bear) <= MUSIC_BOX_STOP_RANGE * MUSIC_BOX_STOP_RANGE) {
                player.connection.send(packet);
            }
        }
    }

    /** Event 67: the bear entered its music-box state; start the looping tune. */
    public static void startMusicBox(EntityGrizzlyBear bear) {
        MUSIC_BOXES.computeIfAbsent(bear, ignored -> new MusicBox());
    }

    /** Event 68: the bear reaches for the victim; the client would draw Freddy and scream. */
    public static void jumpscare(EntityGrizzlyBear bear) {
        if (!(bear.level() instanceof ServerLevel level)) {
            return;
        }
        var flash = ColorParticleOption.create(ParticleTypes.FLASH, 0xFFFFFF);
        for (ServerPlayer player : level.players()) {
            if (player.distanceToSqr(bear) <= JUMPSCARE_RANGE * JUMPSCARE_RANGE) {
                level.sendParticles(player, flash, true, true, player.getX(), player.getEyeY(),
                        player.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
            }
        }
    }
}
