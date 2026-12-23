package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBunfungus;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the bunfungus with its mod model, sleeping sheet, transform scale and held item; see {@link MobVisuals}. */
final class BunfungusVisuals extends MobVisuals<EntityBunfungus, BunfungusModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/bunfungus",
            "sleeping", "alexsmobs:entity/bunfungus_sleeping");

    BunfungusVisuals(EntityBunfungus entity) {
        super(entity, new BunfungusModel(), BunfungusModel.GEOMETRY, TEXTURES, "bunfungus",
                1.0f, 0.5f, 1.5f, 0.0f, 0.6f);
    }

    @Override
    protected void setupAnim(BunfungusModel model, EntityBunfungus entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityBunfungus entity) {
        return entity.isSleeping() ? "sleeping" : "";
    }

    @Override
    protected float scaleOf(EntityBunfungus entity) {
        float partialTick = 1.0f;
        float f = entity.prevTransformTime
                + (entity.transformsIn() - entity.prevTransformTime) * partialTick;
        float f1 = (EntityBunfungus.MAX_TRANSFORM_TIME - f)
                / (float) EntityBunfungus.MAX_TRANSFORM_TIME;
        return f1 * 0.7f + 0.3f;
    }

    @Override
    protected void onPartRendered(EntityBunfungus entity, String part, Matrix4f matrix) {
        if (!"right_arm".equals(part)) {
            return;
        }
        var stack = entity.getMainHandItem();
        if (stack.isEmpty()) {
            return;
        }
        var m = new Matrix4f(matrix);
        m.translate(0.3f, 0.45f, -0.15f);
        m.rotateY((float) Math.toRadians(90.0f));
        m.rotateX((float) Math.toRadians(-90.0f));
        m.scale(1.15f);
        showExtraItem("held", groundMatrix(m), stack);
    }
}
