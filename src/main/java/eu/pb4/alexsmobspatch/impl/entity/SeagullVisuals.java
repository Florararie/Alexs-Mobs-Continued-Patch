package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeagull;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the seagull with its mod model, coats and held item; see {@link MobVisuals}. */
final class SeagullVisuals extends MobVisuals<EntitySeagull, SeagullModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/seagull",
            "wingull", "alexsmobs:entity/seagull_wingull");

    SeagullVisuals(EntitySeagull entity) {
        super(entity, new SeagullModel(), SeagullModel.GEOMETRY, TEXTURES, "seagull",
                1.0f, 0.5f, 1.5f, 0.0f, 0.2f);
    }

    @Override
    protected String variantOf(EntitySeagull entity) {
        return entity.isWingull() ? "wingull" : "";
    }

    @Override
    protected void setupAnim(SeagullModel model, EntitySeagull entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void onPartRendered(EntitySeagull entity, String part, Matrix4f matrix) {
        if ("head".equals(part)) {
            var stack = entity.getMainHandItem();
            if (!stack.isEmpty()) {
                var m = new Matrix4f(matrix);
                m.translate(0.0f, -0.24f, -0.25f);
                m.rotateY((float) Math.toRadians(-2.5f));
                m.rotateX((float) Math.toRadians(-90.0f));
                showExtraItem("held", groundMatrix(m), stack);
            }
        }
    }

    @Override
    protected void applyBabyPose(SeagullModel model) {
        model.head.setScale(1.45f, 1.45f, 1.45f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(SeagullModel model) {
        model.head.setScale(0.9f, 0.9f, 0.9f);
        model.head.setShouldScaleChildren(false);
    }
}
