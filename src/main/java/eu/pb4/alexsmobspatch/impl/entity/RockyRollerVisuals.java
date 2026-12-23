package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRockyRoller;

import java.util.Map;

/** Draws the rocky roller with its mod model, its calm, angry and rolling coats; see {@link MobVisuals}. */
final class RockyRollerVisuals extends MobVisuals<EntityRockyRoller, RockyRollerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/rocky_roller",
            "angry", "alexsmobs:entity/rocky_roller_angry",
            "rolling", "alexsmobs:entity/rocky_roller_rolling");

    RockyRollerVisuals(EntityRockyRoller entity) {
        super(entity, new RockyRollerModel(), RockyRollerModel.GEOMETRY, TEXTURES,
                "rocky_roller", 1.0f, 1.0f, 0.0f, 0.0f, 0.7f);
    }

    @Override
    protected String variantOf(EntityRockyRoller entity) {
        return entity.isRolling() ? "rolling" : entity.isAngry() ? "angry" : "";
    }

    @Override
    protected void setupAnim(RockyRollerModel model, EntityRockyRoller entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
