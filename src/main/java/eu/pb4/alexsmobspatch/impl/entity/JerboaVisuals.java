package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityJerboa;

import java.util.Map;

/** Draws the jerboa with its mod model and its sleeping texture; see {@link MobVisuals}. */
final class JerboaVisuals extends MobVisuals<EntityJerboa, JerboaModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/jerboa",
            "sleeping", "alexsmobs:entity/jerboa_sleeping");

    JerboaVisuals(EntityJerboa entity) {
        super(entity, new JerboaModel(), JerboaModel.GEOMETRY, TEXTURES, "jerboa",
                0.8f, 0.65f, 0.815f, 0.125f, 0.1f);
    }

    @Override
    protected String variantOf(EntityJerboa entity) {
        return entity.isSleeping() ? "sleeping" : "";
    }

    @Override
    protected void setupAnim(JerboaModel model, EntityJerboa entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
