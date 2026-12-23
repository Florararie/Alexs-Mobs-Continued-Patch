package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkunk;

import java.util.Map;

/** Draws the skunk with its mod model and its enlarged baby head; see {@link MobVisuals}. */
final class SkunkVisuals extends MobVisuals<EntitySkunk, SkunkModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/skunk");

    SkunkVisuals(EntitySkunk entity) {
        super(entity, new SkunkModel(), SkunkModel.GEOMETRY, TEXTURES, "skunk",
                1.0f, 0.65f, 0.815f, 0.125f, 0.45f);
    }

    @Override
    protected void setupAnim(SkunkModel model, EntitySkunk entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(SkunkModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void clearBabyPose(SkunkModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
