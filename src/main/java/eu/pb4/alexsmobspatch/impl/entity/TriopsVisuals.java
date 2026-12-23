package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTriops;

import java.util.Map;

/** Draws the triops with its mod model and per-entity scale; see {@link MobVisuals}. */
final class TriopsVisuals extends MobVisuals<EntityTriops, TriopsModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/triops");

    TriopsVisuals(EntityTriops entity) {
        super(entity, new TriopsModel(), TriopsModel.GEOMETRY, TEXTURES, "triops",
                1.0f, 1.0f, 0.0f, 0.0f, 0.2f);
    }

    @Override
    protected float scaleOf(EntityTriops entity) {
        float scale = entity.getTriopsScale();
        return entity.isBaby() ? scale * 0.65f : scale;
    }

    @Override
    protected void setupAnim(TriopsModel model, EntityTriops entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
