package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCockroach;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/**
 * Draws the cockroach with its mod model, its dance poses, its headless look, its maracas and the
 * sombrero it wears while playing them; see {@link MobVisuals}.
 */
final class CockroachVisuals extends MobVisuals<EntityCockroach, CockroachModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/cockroach");
    /** ModelSombrero's two boxes, in the head's own space. */
    static final MobGeometry SOMBRERO_GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "sombrero", List.of(
                    MobGeometry.box(-4.0f, -11.0f, -4.0f, 8.0f, 6.0f, 8.0f, 0, 64),
                    MobGeometry.box(-11.0f, -8.0f, -11.0f, 22.0f, 3.0f, 22.0f, 22, 73))));

    CockroachVisuals(EntityCockroach entity) {
        super(entity, new CockroachModel(), CockroachModel.GEOMETRY, TEXTURES, "cockroach",
                0.85f, 0.65f, 0.815f, 0.125f, 0.3f);
    }

    @Override
    protected void setupAnim(CockroachModel model, EntityCockroach entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /** LayerCockroachMaracas: four maracas in the front and middle legs and the sombrero. */
    @Override
    protected void onPartRendered(EntityCockroach entity, String part, Matrix4f matrix) {
        if (!entity.hasMaracas()) {
            return;
        }
        ItemStack maraca = new ItemStack(AMItemRegistry.MARACA.get());
        switch (part) {
            case "right_leg_front" -> showMaraca("maraca0", matrix, maraca, -0.25f, -90.0f, 60.0f);
            case "left_leg_front" -> showMaraca("maraca1", matrix, maraca, 0.25f, 90.0f, -120.0f);
            case "right_leg_mid" -> showMaraca("maraca2", matrix, maraca, -0.35f, -90.0f, 60.0f);
            case "left_leg_mid" -> showMaraca("maraca3", matrix, maraca, 0.35f, 90.0f, -120.0f);
            case "head" -> {
                if (!entity.isHeadless()) {
                    float danceProgress = entity.prevDanceProgress
                            + (entity.danceProgress - entity.prevDanceProgress);
                    var m = new Matrix4f(matrix);
                    m.rotateX((float) Math.toRadians(60.0f * danceProgress * 0.2f));
                    m.translate(0.0f, 0.15f - danceProgress * 0.008f, 0.02f);
                    m.scale(0.8f, 0.8f, 0.8f);
                    showExtraModel("sombrero", m,
                            EntityVisuals.mobOverlayModel("cockroach", "sombrero", "sombrero"),
                            false, false);
                }
            }
            default -> {
            }
        }
    }

    private void showMaraca(String key, Matrix4f matrix, ItemStack stack, float xOffset,
                            float xRot, float zRot) {
        var m = new Matrix4f(matrix);
        m.translate(xOffset, 0.0f, 0.0f);
        m.scale(1.4f, 1.4f, 1.4f);
        m.rotateX((float) Math.toRadians(xRot));
        m.rotateZ((float) Math.toRadians(zRot));
        showExtraItem(key, groundMatrix(m), stack);
    }

    @Override
    protected void applyBabyPose(CockroachModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void clearBabyPose(CockroachModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
