package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrocodile;

import java.util.List;
import java.util.Map;

/** Draws the crocodile with its mod model, coats and crown; see {@link MobVisuals}. */
final class CrocodileVisuals extends MobVisuals<EntityCrocodile, CrocodileModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/crocodile_0",
            "desert", "alexsmobs:entity/crocodile_1");

    CrocodileVisuals(EntityCrocodile entity) {
        super(entity, new CrocodileModel(), CrocodileModel.GEOMETRY, TEXTURES, "crocodile",
                0.9f, 0.15f, 8.5f, 0.125f, 0.8f,
                List.of(new Overlay("crown", CrocodileModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(CrocodileModel model, EntityCrocodile entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityCrocodile entity) {
        return "crown".equals(key) && entity.isCrowned();
    }

    @Override
    protected String variantOf(EntityCrocodile entity) {
        return entity.isDesert() ? "desert" : "";
    }

    @Override
    protected void applyBabyPose(CrocodileModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CrocodileModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
