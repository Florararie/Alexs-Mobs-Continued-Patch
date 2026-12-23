package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRoadrunner;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.Map;

/** Draws the roadrunner with its mod model and its meep texture, and its meep smoke; see {@link MobVisuals}. */
final class RoadrunnerVisuals extends MobVisuals<EntityRoadrunner, RoadrunnerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/roadrunner",
            "meep", "alexsmobs:entity/roadrunner_meep");

    RoadrunnerVisuals(EntityRoadrunner entity) {
        super(entity, new RoadrunnerModel(), RoadrunnerModel.GEOMETRY, TEXTURES, "roadrunner",
                1.0f, 0.5f, 1.5f, 0.125f, 0.3f);
    }

    @Override
    protected String variantOf(EntityRoadrunner entity) {
        return entity.isMeep() ? "meep" : "";
    }

    @Override
    protected void setupAnim(RoadrunnerModel model, EntityRoadrunner entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(RoadrunnerModel model) {
        model.neck.setScale(1.75f, 1.75f, 1.75f);
        model.neck.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(RoadrunnerModel model) {
        model.neck.setScale(1.0f, 1.0f, 1.0f);
    }

    /**
     * The mod's roadrunner kicks up campfire smoke behind itself while it sprints as a meep. That
     * code runs only on the client, where the mod's own entity is no longer drawn, so the server
     * sends the same puffs.
     */
    @Override
    protected void onTick() {
        super.onTick();
        if (!(this.entity.level() instanceof ServerLevel level) || !this.entity.isMeep()
                || !this.entity.onGround() || this.entity.isInWater()
                || this.entity.getDeltaMovement().lengthSqr() <= 0.03) {
            return;
        }
        Vec3 view = this.entity.getViewVector(0.0f);
        float yRotRad = this.entity.getYRot() * Mth.DEG_TO_RAD;
        float f = Mth.cos(yRotRad) * 0.2f;
        float f1 = Mth.sin(yRotRad) * 0.2f;
        float f2 = 1.2f - this.entity.getRandom().nextFloat() * 0.7f;
        for (int i = 0; i < 2; i++) {
            double y = this.entity.getY() + this.entity.getRandom().nextFloat() * 0.2f;
            level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    this.entity.getX() - view.x * (double) f2 + (double) f, y,
                    this.entity.getZ() - view.z * (double) f2 + (double) f1,
                    0, 0.0, 0.0, 0.0, 1.0);
            level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    this.entity.getX() - view.x * (double) f2 - (double) f, y,
                    this.entity.getZ() - view.z * (double) f2 - (double) f1,
                    0, 0.0, 0.0, 0.0, 1.0);
        }
    }
}
