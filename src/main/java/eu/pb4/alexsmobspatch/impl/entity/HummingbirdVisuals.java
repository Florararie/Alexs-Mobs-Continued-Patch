package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityHummingbird;

import java.util.Map;

/** Draws the hummingbird with its mod model and three colour variants; see {@link MobVisuals}. */
final class HummingbirdVisuals extends MobVisuals<EntityHummingbird, HummingbirdModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/hummingbird_0",
            "1", "alexsmobs:entity/hummingbird_1",
            "2", "alexsmobs:entity/hummingbird_2");

    HummingbirdVisuals(EntityHummingbird entity) {
        super(entity, new HummingbirdModel(), HummingbirdModel.GEOMETRY, TEXTURES,
                "hummingbird", 0.75f, 0.35f, 2.75f, 0.125f, 0.15f);
    }

    @Override
    protected String variantOf(EntityHummingbird entity) {
        int variant = entity.getVariant();
        return variant == 1 ? "1" : variant == 2 ? "2" : "";
    }

    @Override
    protected void setupAnim(HummingbirdModel model, EntityHummingbird entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks);
    }

    @Override
    protected void applyBabyPose(HummingbirdModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(HummingbirdModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
