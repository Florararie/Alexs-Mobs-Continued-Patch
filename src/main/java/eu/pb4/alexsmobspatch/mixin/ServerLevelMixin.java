package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.entity.EntityCockroach;
import com.github.alexthe666.alexsmobs.entity.EntityEnderiophageRocket;
import com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear;
import com.github.alexthe666.alexsmobs.entity.EntityHummingbird;
import com.github.alexthe666.alexsmobs.entity.EntityJerboa;
import com.github.alexthe666.alexsmobs.entity.EntitySkunk;
import com.github.alexthe666.alexsmobs.entity.EntityTriops;
import eu.pb4.alexsmobspatch.impl.entity.CockroachMusic;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import eu.pb4.alexsmobspatch.impl.entity.FreddyStandIns;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Gives entity events their effect back when the entity is shown to the client as a carrier.
 *
 * <p>Mod entities are drawn by holders (see {@code MobVisuals}) and the client only knows them as
 * an interaction entity, so the mod's own client-side {@code handleEntityEvent} never runs on a
 * vanilla client. Events whose only client work is a particle or a sound are reproduced here on
 * the server. The enderiophage rocket's burst is event 17: the mod relies on vanilla fireworks
 * handling it, and the rocket is an item display with nothing to handle it.
 */
@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    /** The mod's smelly particle is a light green puff; this carries that green. */
    private static final ColorParticleOption STINK =
            ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, 0xFFACDF94);

    @Inject(method = "broadcastEntityEvent", at = @At("HEAD"))
    private void alexsmobsPatch$entityEvents(Entity entity, byte event, CallbackInfo ci) {
        var level = (ServerLevel) (Object) this;
        if (event == 17 && entity instanceof EntityEnderiophageRocket) {
            level.sendParticles(ParticleTypes.EXPLOSION, entity.getX(), entity.getY(), entity.getZ(),
                    1, 0.0, 0.0, 0.0, 0.0);
            level.sendParticles(ParticleTypes.END_ROD, entity.getX(), entity.getY(), entity.getZ(),
                    20, 0.25, 0.25, 0.25, 0.05);
            level.playSound(null, entity.getX(), entity.getY(), entity.getZ(),
                    SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.AMBIENT, 20.0f,
                    0.95f + entity.getRandom().nextFloat() * 0.1f);
            return;
        }
        if (event == 48 && entity instanceof EntitySkunk skunk) {
            spawnSkunkSpray(level, skunk);
        } else if (event == 67 && entity instanceof EntityGrizzlyBear bear) {
            FreddyStandIns.startMusicBox(bear);
        } else if (event == 68 && entity instanceof EntityGrizzlyBear bear) {
            FreddyStandIns.jumpscare(bear);
        } else if (event == 67 && entity instanceof EntityCockroach roach) {
            CockroachMusic.trigger(roach);
        } else if (event == 68 && entity instanceof EntityHummingbird bird) {
            spawnHummingbirdNectar(level, bird);
        } else if (entity instanceof EntityTriops triops) {
            if (event == 67) {
                for (int i = 0; i < 5; i++) {
                    level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                            triops.getRandomX(0.5), triops.getY(0.8), triops.getRandomZ(0.5),
                            0, 0.0, 0.0, 0.0, 1.0);
                }
            } else if (event == 68) {
                level.sendParticles(ParticleTypes.HEART, triops.getX(), triops.getY(0.8),
                        triops.getZ(), 0, 0.0, 0.0, 0.0, 1.0);
            }
        } else if (event == 1 && entity instanceof EntityJerboa jerboa) {
            spawnJumpDust(level, jerboa);
        } else if (isCarrierMob(entity) && entity instanceof TamableAnimal
                && (event == 6 || event == 7)) {
            spawnMoodParticles(level, entity,
                    event == 7 ? ParticleTypes.HEART : ParticleTypes.SMOKE);
        } else if (isCarrierMob(entity) && entity instanceof Animal && event == 18) {
            spawnMoodParticles(level, entity, ParticleTypes.HEART);
        }
    }

    /** The mod's {@code EntitySkunk.handleEntityEvent(48)}: three puffs behind the skunk. */
    private static void spawnSkunkSpray(ServerLevel level, EntitySkunk skunk) {
        Vec3 modelBack = new Vec3(0.0, 0.4, -0.4)
                .xRot(-skunk.getXRot() * Mth.DEG_TO_RAD)
                .yRot(-skunk.getYRot() * Mth.DEG_TO_RAD);
        Vec3 from = skunk.position().add(modelBack);
        var random = skunk.getRandom();
        float scale = random.nextFloat() * 0.5f + 1f;
        for (int i = 0; i < 3; i++) {
            double d0 = random.nextGaussian() * 0.1;
            double d1 = random.nextGaussian() * 0.1;
            double d2 = random.nextGaussian() * 0.1;
            Vec3 to = modelBack.multiply(scale, 1f, scale);
            level.sendParticles(STINK, from.x, from.y, from.z, 0,
                    to.x + d0, to.y - 0.4f + d1, to.z + d2, 1.0);
        }
    }

    /**
     * The mod's {@code EntityHummingbird.handleEntityEvent(68)}: the sip pose at a feeder and a
     * nectar drip. The sip position is driven by the server-side {@code sippy} flag, so it is set
     * here as the client's handler would.
     */
    private static void spawnHummingbirdNectar(ServerLevel level, EntityHummingbird bird) {
        BlockPos feeder = bird.getFeederPos();
        if (feeder == null) {
            return;
        }
        ((EntityHummingbirdAccessor) bird).alexsmobsPatch$setSippy(true);
        var random = bird.getRandom();
        if (random.nextFloat() < 0.2f) {
            double d2 = random.nextGaussian() * 0.02;
            double d0 = random.nextGaussian() * 0.02;
            double d1 = random.nextGaussian() * 0.02;
            level.sendParticles(ParticleTypes.FALLING_NECTAR,
                    feeder.getX() + 0.2 + random.nextFloat() * 0.6,
                    feeder.getY() + 0.1,
                    feeder.getZ() + 0.2 + random.nextFloat() * 0.6,
                    0, d0, d1, d2, 1.0);
        }
    }

    /** Vanilla's sprint dust at the feet, which {@code handleEntityEvent(1)} spawns for the jerboa. */
    private static void spawnJumpDust(ServerLevel level, Entity entity) {
        BlockPos below = entity.getOnPosLegacy();
        BlockState state = level.getBlockState(below);
        if (state.getRenderShape() == RenderShape.INVISIBLE) {
            return;
        }
        double x = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * entity.getBbWidth();
        double z = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * entity.getBbWidth();
        level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(
                        ParticleTypes.BLOCK, state), x, entity.getY() + 0.1, z, 0,
                0.0, 0.0, 0.0, 1.0);
    }

    /** Hearts for a tamable mob or a breeding animal, or smoke for a failed taming. */
    private static void spawnMoodParticles(ServerLevel level, Entity entity,
                                           SimpleParticleType type) {
        level.sendParticles(type, entity.getX(),
                entity.getY() + entity.getBbHeight() * 0.5 + 0.5, entity.getZ(),
                7, entity.getBbWidth() * 0.5, entity.getBbHeight() * 0.5,
                entity.getBbWidth() * 0.5, 0.02);
    }

    /** True when the entity is one of the mod mobs shown through the interaction carrier. */
    private static boolean isCarrierMob(Entity entity) {
        if (!(entity instanceof Mob)) {
            return false;
        }
        var visual = EntityVisuals.visual(entity.getType());
        return visual != null && visual.clientType() == EntityType.INTERACTION;
    }
}
