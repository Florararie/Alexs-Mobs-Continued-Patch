package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCaiman;

import java.util.Map;

/** Draws the caiman with its mod model and swimming, grabbing and sitting poses; see {@link MobVisuals}. */
final class CaimanVisuals extends MobVisuals<EntityCaiman, CaimanModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/caiman");

    CaimanVisuals(EntityCaiman entity) {
        super(entity, new CaimanModel(), CaimanModel.GEOMETRY, TEXTURES, "caiman",
                1.0f, 0.25f, 4.5f, 0.125f, 0.4f);
    }

    @Override
    protected void setupAnim(CaimanModel model, EntityCaiman entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(CaimanModel model) {
        model.head.setScale(1.25f, 1.25f, 1.25f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CaimanModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
