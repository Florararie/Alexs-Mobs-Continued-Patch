package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityPlatypus;

import java.util.List;
import java.util.Map;

/** Draws the platypus with its mod model, coats and fedora; see {@link MobVisuals}. */
final class PlatypusVisuals extends MobVisuals<EntityPlatypus, PlatypusModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/platypus",
            "perry", "alexsmobs:entity/platypus_perry");

    PlatypusVisuals(EntityPlatypus entity) {
        super(entity, new PlatypusModel(), PlatypusModel.GEOMETRY, TEXTURES, "platypus",
                0.9f, 0.5f, 1.5f, 0.0f, 0.45f,
                List.of(new Overlay("fedora", PlatypusModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(PlatypusModel model, EntityPlatypus entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityPlatypus entity) {
        return "fedora".equals(key) && entity.hasFedora();
    }

    @Override
    protected String variantOf(EntityPlatypus entity) {
        return entity.isPerry() ? "perry" : "";
    }

    @Override
    protected void applyBabyPose(PlatypusModel model) {
        model.head.setScale(1.65f, 1.65f, 1.65f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(PlatypusModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
