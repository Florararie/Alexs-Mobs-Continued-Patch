package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityShoebill;

import java.util.Map;

/** Draws the shoebill with its mod model and texture; see {@link MobVisuals}. */
final class ShoebillVisuals extends MobVisuals<EntityShoebill, ShoebillModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/shoebill");

    ShoebillVisuals(EntityShoebill entity) {
        super(entity, new ShoebillModel(), ShoebillModel.GEOMETRY, TEXTURES, "shoebill",
                1.0f, 1.0f, 0.0f, 0.125f, 0.3f);
    }

    @Override
    protected void setupAnim(ShoebillModel model, EntityShoebill entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
