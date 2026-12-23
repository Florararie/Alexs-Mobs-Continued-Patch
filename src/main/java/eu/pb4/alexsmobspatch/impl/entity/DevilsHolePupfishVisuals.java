package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityDevilsHolePupfish;

import java.util.Map;

/** Draws the Devils Hole pupfish with its mod model and per-entity scale; see {@link MobVisuals}. */
final class DevilsHolePupfishVisuals extends MobVisuals<EntityDevilsHolePupfish, DevilsHolePupfishModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/devils_hole_pupfish");

    DevilsHolePupfishVisuals(EntityDevilsHolePupfish entity) {
        super(entity, new DevilsHolePupfishModel(), DevilsHolePupfishModel.GEOMETRY, TEXTURES,
                "devils_hole_pupfish", 1.0f, 1.0f, 0.0f, 0.0f, 0.2f);
    }

    @Override
    protected float scaleOf(EntityDevilsHolePupfish entity) {
        float scale = entity.getPupfishScale();
        return entity.isBaby() ? scale * 0.65f : scale;
    }

    @Override
    protected void setupAnim(DevilsHolePupfishModel model, EntityDevilsHolePupfish entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, headPitch);
    }
}
