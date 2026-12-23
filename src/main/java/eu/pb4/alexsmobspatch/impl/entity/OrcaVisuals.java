package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityOrca;

import java.util.Map;

/** Draws the orca with its mod model, four ocean textures and bite and tail animations; see {@link MobVisuals}. */
final class OrcaVisuals extends MobVisuals<EntityOrca, OrcaModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/orca_ne",
            "1", "alexsmobs:entity/orca_nw",
            "2", "alexsmobs:entity/orca_se",
            "3", "alexsmobs:entity/orca_sw");

    OrcaVisuals(EntityOrca entity) {
        super(entity, new OrcaModel(), OrcaModel.GEOMETRY, TEXTURES, "orca",
                1.3f, 0.35f, 2.75f, 0.125f, 1.0f);
    }

    @Override
    protected String variantOf(EntityOrca entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            case 3 -> "3";
            default -> "";
        };
    }

    @Override
    protected void setupAnim(OrcaModel model, EntityOrca entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
