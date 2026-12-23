package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityVoidWormPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/** Draws a void worm body or tail segment with its hurt sheet and glow layer. */
final class VoidWormPartVisuals extends MobVisuals<EntityVoidWormPart, VoidWormPartModel> {
    static final Map<String, String> BODY_TEXTURES = Map.of(
            "", "alexsmobs:entity/void_worm/void_worm_body",
            "hurt", "alexsmobs:entity/void_worm/void_worm_body_hurt");
    static final Map<String, String> TAIL_TEXTURES = Map.of(
            "", "alexsmobs:entity/void_worm/void_worm_tail",
            "hurt", "alexsmobs:entity/void_worm/void_worm_tail_hurt");
    static final MobGeometry SHOT_GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "shot", List.of(
                    MobGeometry.box(-5.0f, -5.0f, -5.0f, 10.0f, 10.0f, 10.0f, 0, 0))));
    static final MobGeometry SHOT_INNER_GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "shot", List.of(
                    MobGeometry.box(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f, 0, 21))));

    private boolean tail;

    VoidWormPartVisuals(EntityVoidWormPart entity) {
        super(entity, modelFor(entity.isTail()), geometryFor(entity.isTail()),
                texturesFor(entity.isTail()), keyFor(entity.isTail()),
                1.0f, 1.0f, 0.0f, 0.0f, 1.0f, overlaysFor(entity.isTail()));
        this.tail = entity.isTail();
    }

    private static VoidWormPartModel modelFor(boolean tail) {
        return new VoidWormPartModel(tail ? VoidWormPartModel.Kind.TAIL
                : VoidWormPartModel.Kind.BODY);
    }

    private static MobGeometry geometryFor(boolean tail) {
        return tail ? VoidWormPartModel.TAIL_GEOMETRY : VoidWormPartModel.BODY_GEOMETRY;
    }

    private static Map<String, String> texturesFor(boolean tail) {
        return tail ? TAIL_TEXTURES : BODY_TEXTURES;
    }

    private static String keyFor(boolean tail) {
        return tail ? "void_worm_part_tail" : "void_worm_part";
    }

    private static List<Overlay> overlaysFor(boolean tail) {
        return List.of(new Overlay("glow", geometryFor(tail), true));
    }

    @Override
    protected void setupAnim(VoidWormPartModel model, EntityVoidWormPart entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityVoidWormPart entity) {
        return entity.isHurt() ? "hurt" : "";
    }

    @Override
    protected void updateModel(EntityVoidWormPart entity) {
        boolean isTail = entity.isTail();
        if (isTail == this.tail) {
            return;
        }
        this.tail = isTail;
        switchModel(modelFor(isTail), keyFor(isTail), geometryFor(isTail),
                texturesFor(isTail), overlaysFor(isTail));
    }

    @Override
    protected boolean visible(EntityVoidWormPart entity) {
        return super.visible(entity) && entity.getPortalTicks() <= 0;
    }

    @Override
    protected boolean overlayVisible(String key, EntityVoidWormPart entity) {
        return "glow".equals(key) && !entity.isHurt();
    }

    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        var entity = this.entity;
        stack.scale(entity.getScale());
        if (!entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - entity.getWormYaw(1.0f)));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        }
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(entity.getWormScale());
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }
}
