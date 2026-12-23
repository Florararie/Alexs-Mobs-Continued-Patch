package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySugarGlider;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.Map;

/**
 * Draws the sugar glider with its mod model, wall and ceiling attachment, head-sitting pose and
 * gliding, sitting and foraging poses; see {@link MobVisuals}.
 */
final class SugarGliderVisuals extends MobVisuals<EntitySugarGlider, SugarGliderModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/sugar_glider");

    SugarGliderVisuals(EntitySugarGlider entity) {
        super(entity, new SugarGliderModel(), SugarGliderModel.GEOMETRY, TEXTURES, "sugar_glider",
                1.0f, 0.5f, 1.5f, 0.0f, 0.35f);
    }

    @Override
    protected void setupAnim(SugarGliderModel model, EntitySugarGlider entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /**
     * {@code RenderSugarGlider.setupRotations}: when riding, the vanilla transform plus the
     * owner's head pose; otherwise the mod's own attachment-facing rotation.
     */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        if (this.entity.isPassenger()) {
            EntityModelTransforms.livingEntityTransform(this.entity, stack, matrix -> {
                if (this.entity.getVehicle() instanceof Player mount) {
                    matrix.translate(0.0f, 0.5f, 0.0f);
                    float netHeadYaw = Mth.wrapDegrees(Mth.rotLerp(1.0f, mount.yHeadRotO,
                            mount.yHeadRot) - EntityValueExtraction.getBodyYaw(mount));
                    matrix.rotate(new Quaternionf().rotationZYX(0.0f,
                            netHeadYaw * Mth.DEG_TO_RAD,
                            mount.getXRot(1.0f) * Mth.DEG_TO_RAD));
                    matrix.translate(0.0f, -0.5f, 0.0f);
                }
            });
            return;
        }
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity));
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntitySugarGlider entity, Matrix4fStack stack, float rotationYaw) {
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        float trans = entity.isBaby() ? 0.2f : 0.4f;
        Pose pose = entity.getPose();
        if (pose != Pose.SLEEPING) {
            float prevProg = entity.prevAttachChangeProgress
                    + (entity.attachChangeProgress - entity.prevAttachChangeProgress);
            float yawMul = 0.0f;
            if (entity.prevAttachDir == entity.getAttachmentFacing()
                    && entity.getAttachmentFacing().getAxis() == Direction.Axis.Y) {
                yawMul = 1.0f;
            }
            stack.rotateY((float) Math.toRadians(180.0f - yawMul * rotationYaw));
            if (entity.getAttachmentFacing() == Direction.DOWN) {
                stack.translate(0.0f, trans, 0.0f);
                if (entity.yo <= entity.getY()) {
                    stack.rotateX((float) Math.toRadians(90.0f * prevProg));
                } else {
                    stack.rotateX((float) Math.toRadians(-90.0f * prevProg));
                }
                stack.translate(0.0f, -trans, 0.0f);
            }
            stack.translate(0.0f, trans, 0.0f);
            Quaternionf current = rotate(entity.getAttachmentFacing()).getRotation();
            float scale = 1.0f - prevProg;
            current.set(current.x * scale, current.y * scale, current.z * scale,
                    current.w * scale);
            stack.rotate(current);
            stack.translate(0.0f, -trans, 0.0f);
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + 1.0f - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        } else if (entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - entity.getXRot()));
            stack.rotateY((float) Math.toRadians((entity.tickCount + 1.0f) * -75.0f));
        } else if (entity.hasCustomName()) {
            String name = entity.getName().getString();
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.PI);
            }
        }
    }

    private static Direction rotate(Direction attachmentFacing) {
        return attachmentFacing.getAxis() == Direction.Axis.Y ? Direction.UP : attachmentFacing;
    }

    @Override
    protected void applyBabyPose(SugarGliderModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(SugarGliderModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
