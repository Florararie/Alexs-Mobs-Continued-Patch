package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTasmanianDevil;

import java.util.Map;

/** Draws the Tasmanian devil with its mod model, howl texture and sitting and basking poses; see {@link MobVisuals}. */
final class TasmanianDevilVisuals extends MobVisuals<EntityTasmanianDevil, TasmanianDevilModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/tasmanian_devil",
            "angry", "alexsmobs:entity/tasmanian_devil_angry");

    TasmanianDevilVisuals(EntityTasmanianDevil entity) {
        super(entity, new TasmanianDevilModel(), TasmanianDevilModel.GEOMETRY, TEXTURES,
                "tasmanian_devil", 1.0f, 0.5f, 1.5f, 0.0f, 0.3f);
    }

    @Override
    protected String variantOf(EntityTasmanianDevil entity) {
        return entity.getAnimation() == EntityTasmanianDevil.ANIMATION_HOWL
                && entity.getAnimationTick() < 34 ? "angry" : "";
    }

    @Override
    protected void setupAnim(TasmanianDevilModel model, EntityTasmanianDevil entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(TasmanianDevilModel model) {
        model.head.setScale(1.65f, 1.65f, 1.65f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(TasmanianDevilModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
