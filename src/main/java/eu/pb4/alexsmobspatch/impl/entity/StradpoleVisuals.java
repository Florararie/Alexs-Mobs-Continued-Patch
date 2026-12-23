package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityStradpole;

import java.util.Map;

/** Draws the stradpole with its mod model; see {@link MobVisuals}. */
final class StradpoleVisuals extends MobVisuals<EntityStradpole, StradpoleModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/stradpole");

    StradpoleVisuals(EntityStradpole entity) {
        super(entity, new StradpoleModel(), StradpoleModel.GEOMETRY, TEXTURES, "stradpole",
                1.0f, 1.0f, 0.0f, 0.0f, 0.25f);
    }

    @Override
    protected void setupAnim(StradpoleModel model, EntityStradpole entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
