package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRainFrog;

import java.util.Map;

/** Draws the rain frog with its mod model and three colour variants; see {@link MobVisuals}. */
final class RainFrogVisuals extends MobVisuals<EntityRainFrog, RainFrogModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/rain_frog_0",
            "1", "alexsmobs:entity/rain_frog_1",
            "2", "alexsmobs:entity/rain_frog_2");

    RainFrogVisuals(EntityRainFrog entity) {
        super(entity, new RainFrogModel(), RainFrogModel.GEOMETRY, TEXTURES,
                "rain_frog", 0.9f, 0.5f, 1.5f, 0.125f, 0.2f);
    }

    @Override
    protected String variantOf(EntityRainFrog entity) {
        int variant = entity.getVariant();
        return variant == 1 ? "1" : variant == 2 ? "2" : "";
    }

    @Override
    protected void setupAnim(RainFrogModel model, EntityRainFrog entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks);
    }

    @Override
    protected void applyBabyPose(RainFrogModel model) {
        model.left_eye.setScale(1.25f, 1.25f, 1.25f);
        model.right_eye.setScale(1.25f, 1.25f, 1.25f);
        model.left_eye.setShouldScaleChildren(true);
        model.right_eye.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(RainFrogModel model) {
        model.left_eye.setScale(1.0f, 1.0f, 1.0f);
        model.right_eye.setScale(1.0f, 1.0f, 1.0f);
    }
}
