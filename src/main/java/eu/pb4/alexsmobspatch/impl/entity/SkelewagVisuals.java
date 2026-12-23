package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkelewag;

import java.util.Map;

/** Draws the skelewag with its mod model and its two coats; see {@link MobVisuals}. */
final class SkelewagVisuals extends MobVisuals<EntitySkelewag, SkelewagModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/skelewag_0",
            "one", "alexsmobs:entity/skelewag_1");

    SkelewagVisuals(EntitySkelewag entity) {
        super(entity, new SkelewagModel(), SkelewagModel.GEOMETRY, TEXTURES, "skelewag",
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f);
    }

    @Override
    protected String variantOf(EntitySkelewag entity) {
        return entity.getVariant() == 1 ? "one" : "";
    }

    @Override
    protected void setupAnim(SkelewagModel model, EntitySkelewag entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
