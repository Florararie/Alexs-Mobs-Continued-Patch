package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMungus;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Draws the mungus with its model and its glowing sack, beam and "Drip" shoes; see {@link MobVisuals}. */
final class MungusVisuals extends MobVisuals<EntityMungus, MungusModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/mungus");

    MungusVisuals(EntityMungus entity) {
        super(entity, new MungusModel(), MungusModel.GEOMETRY, TEXTURES, "mungus",
                1.0f, 0.5f, 1.5f, 0.125f, 0.5f,
                List.of(new Overlay("sack", MungusModel.GEOMETRY, true),
                        new Overlay("beam", MungusModel.GEOMETRY, true),
                        new Overlay("shoes", MungusModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(MungusModel model, EntityMungus entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityMungus entity) {
        return switch (key) {
            case "sack" -> true;
            case "beam" -> entity.getBeamTarget() != null;
            case "shoes" -> isDrip(entity);
            default -> false;
        };
    }

    /** RenderMungus.MungusMushroomLayer: up to five mushroom blocks fixed on the body. */
    @Override
    protected void onPartRendered(EntityMungus entity, String part, Matrix4f matrix) {
        if (!"body".equals(part)) {
            return;
        }
        BlockState state = entity.getMushroomState();
        if (state == null || entity.getMushroomCount() <= 0) {
            return;
        }
        int count = entity.getMushroomCount();
        boolean alt = entity.isAltOrderMushroom();
        if (count == 1 && !alt || count >= 2) {
            mushroom(matrix, state, 0, 0.2f, -1.4f, 0.15f, 0.0f);
        }
        if (count == 1 && alt || count >= 2) {
            mushroom(matrix, state, 1, -0.2f, -1.5f, -0.2f, 0.0f);
        }
        if (count >= 3) {
            mushroom(matrix, state, 2, 0.76f, -0.4f, 0.1f, 90.0f);
        }
        if (count >= 4) {
            mushroom(matrix, state, 3, -0.76f, -1.0f, 0.1f, -60.0f);
        }
        if (count >= 5) {
            mushroom(matrix, state, 4, -0.76f, -0.1f, 0.1f, -100.0f);
        }
    }

    private void mushroom(Matrix4f matrix, BlockState state, int index, float x, float y, float z,
                          float rotZ) {
        var m = new Matrix4f(matrix);
        m.translate(x, y, z);
        if (rotZ != 0.0f) {
            m.rotateZ((float) Math.toRadians(rotZ));
        }
        // Match the mod's block renderer: mirror the block and center its 0..1 box.
        m.scale(-1.0f, -1.0f, 1.0f);
        m.translate(-0.5f, -0.5f, -0.5f);
        showExtraBlock("mushroom" + index, m, state);
    }

    /** RenderMungus.render's crossed beam quad and cap, aimed at the selected mushroom block. */
    @Override
    protected void renderExtras(EntityMungus entity) {
        var target = entity.getBeamTarget();
        if (target == null) {
            return;
        }
        float originY = entity.isBaby() ? 0.555f : 1.13f;
        Vec3 end = Vec3.upFromBottomCenterOf(target, 0.15f);
        Vec3 dir = end.subtract(entity.getX(), entity.getY() + originY, entity.getZ());
        double length = dir.length();
        if (length < 1.0e-4) {
            return;
        }
        dir = dir.scale(1.0 / length);
        float yaw = (float) (Math.PI / 2.0 - Math.atan2(dir.z, dir.x));
        float pitch = (float) Math.acos(Mth.clamp(dir.y, -1.0, 1.0));
        var m = new Matrix4f()
                .translate(0.0f, originY - displayHeight() / 2.0f, 0.0f)
                .rotateY(yaw)
                .rotateX(pitch)
                .scale(1.0f, (float) length, 1.0f);
        showExtraModel("beam", m, EntityVisuals.modelId("mungus_beam"), true, false);
    }

    @Override
    protected void adjustOverlayMatrix(String key, String part, Matrix4f matrix,
                                       EntityMungus entity) {
        if ("shoes".equals(key) && ("leg_left".equals(part) || "leg_right".equals(part))) {
            matrix.scale(1.3f);
        }
    }

    @Override
    protected void applyRenderJitter(Matrix4fStack stack) {
        if (isDrip(this.entity)) {
            stack.translate(0.0f, -0.15f, 0.0f);
        }
    }

    private static boolean isDrip(EntityMungus entity) {
        return entity.getName().getString().toLowerCase(Locale.ROOT).contains("drip");
    }

    @Override
    protected void applyBabyPose(MungusModel model) {
        model.eye.setScale(1.5f, 1.5f, 1.5f);
        model.nose.setScale(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void clearBabyPose(MungusModel model) {
        model.eye.setScale(1.0f, 1.0f, 1.0f);
        model.nose.setScale(1.0f, 1.0f, 1.0f);
    }
}
