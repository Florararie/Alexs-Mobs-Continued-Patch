package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMantisShrimp;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the mantis shrimp with its coats, punch, eyes and held item; see {@link MobVisuals}. */
final class MantisShrimpVisuals extends MobVisuals<EntityMantisShrimp, MantisShrimpModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/mantis_shrimp_0",
            "1", "alexsmobs:entity/mantis_shrimp_1",
            "2", "alexsmobs:entity/mantis_shrimp_2",
            "3", "alexsmobs:entity/mantis_shrimp_3");

    MantisShrimpVisuals(EntityMantisShrimp entity) {
        super(entity, new MantisShrimpModel(), MantisShrimpModel.GEOMETRY, TEXTURES,
                "mantis_shrimp", 0.8f, 0.5f, 1.5f, 0.125f, 0.6f);
    }

    @Override
    protected void setupAnim(MantisShrimpModel model, EntityMantisShrimp entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityMantisShrimp entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            case 3 -> "3";
            default -> "";
        };
    }

    @Override
    protected void onPartRendered(EntityMantisShrimp entity, String part, Matrix4f matrix) {
        boolean left = entity.isLeftHanded();
        if (!(left ? "fist_left" : "fist_right").equals(part)) {
            return;
        }
        var stack = entity.getMainHandItem();
        if (stack.isEmpty()) {
            return;
        }
        var m = new Matrix4f(matrix);
        m.translate(left ? 0.075f : -0.075f, 0.45f, -0.125f);
        m.rotateY((float) Math.toRadians(-2.5f));
        m.rotateX((float) Math.toRadians(-180.0f));
        m.rotateY((float) Math.toRadians(180.0f));
        m.scale(1.2f);
        showExtraItem("held", groundMatrix(m), stack);
    }

    @Override
    protected void applyBabyPose(MantisShrimpModel model) {
        model.eye_left.setScale(1.15f, 1.15f, 1.15f);
        model.eye_right.setScale(1.15f, 1.15f, 1.15f);
    }

    @Override
    protected void clearBabyPose(MantisShrimpModel model) {
        model.eye_left.setScale(1.0f, 1.0f, 1.0f);
        model.eye_right.setScale(1.0f, 1.0f, 1.0f);
    }
}
