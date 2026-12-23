package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrow;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the crow with its mod model, texture and held item; see {@link MobVisuals}. */
final class CrowVisuals extends MobVisuals<EntityCrow, CrowModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/crow");

    CrowVisuals(EntityCrow entity) {
        super(entity, new CrowModel(), CrowModel.GEOMETRY, TEXTURES, "crow",
                1.0f, 0.5f, 1.5f, 0.0f, 0.2f);
    }

    @Override
    protected void setupAnim(CrowModel model, EntityCrow entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void onPartRendered(EntityCrow entity, String part, Matrix4f matrix) {
        if ("head".equals(part)) {
            var stack = entity.getMainHandItem();
            if (!stack.isEmpty()) {
                var m = new Matrix4f(matrix);
                m.translate(0.0f, -0.09f, -0.125f);
                m.rotateY((float) Math.toRadians(-2.5f));
                m.rotateX((float) Math.toRadians(-90.0f));
                m.scale(0.75f);
                showExtraItem("held", groundMatrix(m), stack);
            }
        }
    }

    @Override
    protected void applyBabyPose(CrowModel model) {
        model.head.setScale(1.45f, 1.45f, 1.45f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CrowModel model) {
        model.head.setScale(0.9f, 0.9f, 0.9f);
        model.head.setShouldScaleChildren(false);
    }
}
