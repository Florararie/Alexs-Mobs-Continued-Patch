package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFart;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

/**
 * The stink ray's cloud, as a puff of particles.
 *
 * <p>The mod draws it as {@code ModelFart}: a box that grows to three blocks wide and fades away
 * over the cloud's thirty ticks. An item display can neither grow nor fade, and the mod's sheet
 * leaves a face and a fin side empty, so a display of it read as a half-textured cube. Nothing here
 * can follow the growth either, but particles can: a puff laid down behind the ray every tick
 * thickens into a cloud that thins out by itself once the ray has gone.
 */
final class StinkCloudVisuals {
    /**
     * The mod's own smelly particle is a light green puff, and {@code entity_effect} is the one
     * vanilla particle that takes a colour, so it carries that green.
     */
    private static final ColorParticleOption SMELL =
            ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, 0xFFACDF94);

    private StinkCloudVisuals() {
    }

    /**
     * RenderFart grows the cloud from half a block to about two blocks across over its thirty
     * ticks, so the puff spread grows with the cloud's age; the puffs outlive the entity, which is
     * what lets the cloud thin out after the ray is gone.
     */
    static void tick(ServerLevel level, EntityFart fart) {
        // RenderFart draws the model a little above the entity, which is where the cloud sits.
        double x = fart.getX();
        double y = fart.getY() + 0.15;
        double z = fart.getZ();
        float progress = Math.min((fart.tickCount + 1) / 30.0f, 1.0f);
        float radius = 0.15f + 0.95f * progress;
        int body = 2 + Math.round(progress * 3.0f);
        // The coloured swirls give the cloud its volume and its stink.
        level.sendParticles(SMELL, x, y, z, 4 + Math.round(progress * 4.0f + body), radius,
                radius * 0.7f, radius, 0.0);
    }
}
