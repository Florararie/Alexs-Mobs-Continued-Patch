package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySnowLeopard;

import java.util.Map;

/** Draws the snow leopard with its mod model, its sleeping coat and its poses; see {@link MobVisuals}. */
final class SnowLeopardVisuals extends MobVisuals<EntitySnowLeopard, SnowLeopardModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/snow_leopard",
            "sleeping", "alexsmobs:entity/snow_leopard_sleeping");

    SnowLeopardVisuals(EntitySnowLeopard entity) {
        super(entity, new SnowLeopardModel(), SnowLeopardModel.GEOMETRY, TEXTURES,
                "snow_leopard", 0.9f, 0.5f, 1.5f, 0.0f, 0.4f);
    }

    @Override
    protected String variantOf(EntitySnowLeopard entity) {
        return entity.isSleeping() ? "sleeping" : "";
    }

    @Override
    protected void setupAnim(SnowLeopardModel model, EntitySnowLeopard entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(SnowLeopardModel model) {
        model.head.setScale(1.45f, 1.45f, 1.45f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(SnowLeopardModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
