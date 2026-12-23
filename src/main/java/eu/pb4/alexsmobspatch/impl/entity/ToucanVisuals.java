package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityToucan;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the toucan with its mod model, coats, enchantment glint and held item; see {@link MobVisuals}. */
final class ToucanVisuals extends MobVisuals<EntityToucan, ToucanModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/toucan/toucan_0",
            "1", "alexsmobs:entity/toucan/toucan_1",
            "2", "alexsmobs:entity/toucan/toucan_2",
            "3", "alexsmobs:entity/toucan/toucan_3",
            "gold", "alexsmobs:entity/toucan/toucan_gold",
            "sam", "alexsmobs:entity/toucan/toucan_sam");

    ToucanVisuals(EntityToucan entity) {
        super(entity, new ToucanModel(), ToucanModel.GEOMETRY, TEXTURES, "toucan",
                0.9f, 0.5f, 1.5f, 0.0f, 0.2f);
    }

    @Override
    protected void setupAnim(ToucanModel model, EntityToucan entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityToucan entity) {
        if (entity.isSam()) {
            return "sam";
        }
        if (entity.isGolden()) {
            return "gold";
        }
        return switch (entity.getVariant()) {
            case 3 -> "3";
            case 2 -> "2";
            case 1 -> "1";
            default -> "";
        };
    }

    @Override
    protected boolean glint(EntityToucan entity) {
        return entity.isEnchanted();
    }

    @Override
    protected void onPartRendered(EntityToucan entity, String part, Matrix4f matrix) {
        if ("head".equals(part)) {
            var stack = entity.getMainHandItem();
            if (!stack.isEmpty()) {
                var m = new Matrix4f(matrix);
                m.translate(-0.07f, -0.1f, -0.25f);
                m.rotateY((float) Math.toRadians(-45.0f));
                m.rotateX((float) Math.toRadians(-90.0f));
                showExtraItem("held", groundMatrix(m), stack);
            }
        }
    }

    @Override
    protected void applyBabyPose(ToucanModel model) {
        model.head.setScale(1.24f, 1.24f, 1.24f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(ToucanModel model) {
        model.head.setScale(0.9f, 0.9f, 0.9f);
        model.head.setShouldScaleChildren(false);
    }
}
