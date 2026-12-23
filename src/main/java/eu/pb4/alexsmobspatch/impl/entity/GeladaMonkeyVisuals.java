package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGeladaMonkey;

import java.util.Map;

/** Draws the gelada monkey with its mod model, its angry and leader coats; see {@link MobVisuals}. */
final class GeladaMonkeyVisuals extends MobVisuals<EntityGeladaMonkey, GeladaMonkeyModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/gelada_monkey",
            "angry", "alexsmobs:entity/gelada_monkey_angry",
            "leader", "alexsmobs:entity/gelada_monkey_leader",
            "leader_angry", "alexsmobs:entity/gelada_monkey_leader_angry");

    GeladaMonkeyVisuals(EntityGeladaMonkey entity) {
        super(entity, new GeladaMonkeyModel(), GeladaMonkeyModel.GEOMETRY, TEXTURES,
                "gelada_monkey", 1.0f, 1.0f, 0.0f, 0.0f, 0.45f);
    }

    @Override
    protected String variantOf(EntityGeladaMonkey entity) {
        if (entity.isLeader()) {
            return entity.isAggro() ? "leader_angry" : "leader";
        }
        return entity.isAggro() ? "angry" : "";
    }

    @Override
    protected float scaleOf(EntityGeladaMonkey entity) {
        return entity.getGeladaScale();
    }

    @Override
    protected void setupAnim(GeladaMonkeyModel model, EntityGeladaMonkey entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
