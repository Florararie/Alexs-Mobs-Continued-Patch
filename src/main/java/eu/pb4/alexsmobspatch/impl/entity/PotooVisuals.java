package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityPotoo;

import java.util.Map;

/** Draws the potoo with its mod model and texture; see {@link MobVisuals}. */
final class PotooVisuals extends MobVisuals<EntityPotoo, PotooModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/potoo");

    PotooVisuals(EntityPotoo entity) {
        super(entity, new PotooModel(), PotooModel.GEOMETRY, TEXTURES, "potoo",
                0.35f, 0.5f, 1.5f, 0.125f, 0.35f);
    }

    @Override
    protected void setupAnim(PotooModel model, EntityPotoo entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(PotooModel model) {
        model.left_eye.setScale(1.25f, 1.25f, 1.25f);
        model.right_eye.setScale(1.25f, 1.25f, 1.25f);
        model.left_eye.setShouldScaleChildren(true);
        model.right_eye.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(PotooModel model) {
        model.left_eye.setScale(1.0f, 1.0f, 1.0f);
        model.right_eye.setScale(1.0f, 1.0f, 1.0f);
    }
}
