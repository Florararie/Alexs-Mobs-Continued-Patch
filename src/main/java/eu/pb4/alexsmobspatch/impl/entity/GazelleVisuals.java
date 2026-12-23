package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGazelle;

import java.util.Map;

/** Draws the gazelle with its mod model and texture; see {@link MobVisuals}. */
final class GazelleVisuals extends MobVisuals<EntityGazelle, GazelleModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/gazelle");

    GazelleVisuals(EntityGazelle entity) {
        super(entity, new GazelleModel(), GazelleModel.GEOMETRY, TEXTURES, "gazelle",
                0.8f, 0.5f, 1.5f, 0.125f, 0.4f);
    }

    @Override
    protected void setupAnim(GazelleModel model, EntityGazelle entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(GazelleModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.hornL.setScale(0.4f, 0.4f, 0.4f);
        model.hornR.setScale(0.4f, 0.4f, 0.4f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(GazelleModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.hornL.setScale(1.0f, 1.0f, 1.0f);
        model.hornR.setScale(1.0f, 1.0f, 1.0f);
    }
}
