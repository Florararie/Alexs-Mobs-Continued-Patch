package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCentipedeBody;
import com.github.alexthe666.alexsmobs.entity.EntityCentipedeTail;
import net.minecraft.ChatFormatting;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.Map;

/** Draws a cave centipede body segment, or its tail with the tail model. */
final class CentipedeBodyVisuals extends MobVisuals<EntityCentipedeBody, CaveCentipedeModel<EntityCentipedeBody>> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/cave_centipede");

    CentipedeBodyVisuals(EntityCentipedeBody entity) {
        super(entity, modelFor(entity), geometryFor(entity), TEXTURES, keyFor(entity),
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f);
    }

    private static boolean isTail(EntityCentipedeBody entity) {
        return entity instanceof EntityCentipedeTail;
    }

    private static CaveCentipedeModel<EntityCentipedeBody> modelFor(EntityCentipedeBody entity) {
        return new CaveCentipedeModel<>(isTail(entity)
                ? CaveCentipedeModel.Kind.TAIL : CaveCentipedeModel.Kind.BODY);
    }

    private static MobGeometry geometryFor(EntityCentipedeBody entity) {
        return isTail(entity) ? CaveCentipedeModel.TAIL_GEOMETRY : CaveCentipedeModel.BODY_GEOMETRY;
    }

    private static String keyFor(EntityCentipedeBody entity) {
        return isTail(entity) ? "cave_centipede_tail" : "cave_centipede_body";
    }

    @Override
    protected void setupAnim(CaveCentipedeModel<EntityCentipedeBody> model, EntityCentipedeBody entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        var entity = this.entity;
        stack.scale(entity.getScale());
        float yaw = entity.yHeadRot;
        if (entity.isFullyFrozen()) {
            yaw += (float) (Math.cos((double) entity.tickCount * 3.25) * Math.PI * 0.4);
        }
        if (!entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - yaw));
            stack.rotateX((float) Math.toRadians(entity.getXRot()));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.translate(0.0f, f * 1.15f, 0.0f);
            stack.rotateZ((float) Math.toRadians(f * 180.0f));
        } else if (entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(entity));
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
