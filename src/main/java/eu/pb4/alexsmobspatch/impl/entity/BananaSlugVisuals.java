package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBananaSlug;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the banana slug with its four colours and slime trail, turning its body to the wall or
 * ceiling it is stuck to as {@code RenderBananaSlug} does; see {@link MobVisuals}.
 */
final class BananaSlugVisuals extends MobVisuals<EntityBananaSlug, BananaSlugModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/banana_slug/banana_slug_0",
            "1", "alexsmobs:entity/banana_slug/banana_slug_1",
            "2", "alexsmobs:entity/banana_slug/banana_slug_2",
            "3", "alexsmobs:entity/banana_slug/banana_slug_3");

    BananaSlugVisuals(EntityBananaSlug entity) {
        super(entity, new BananaSlugModel(), BananaSlugModel.GEOMETRY, TEXTURES, "banana_slug",
                0.9f, 0.65f, 0.8f, 0.125f, 0.2f,
                List.of(new Overlay("slime", BananaSlugModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(BananaSlugModel model, EntityBananaSlug entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityBananaSlug entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            case 3 -> "3";
            default -> "";
        };
    }

    @Override
    protected boolean overlayVisible(String key, EntityBananaSlug entity) {
        return "slime".equals(key) && entity.trailVisability > 0.0f;
    }

    /**
     * {@code RenderBananaSlug.setupRotations}: besides riding, the slug turns to its attachment
     * face (floor, wall or ceiling) instead of the vanilla living rotation.
     */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        if (this.entity.isPassenger()) {
            super.applyEntityTransform(stack);
            return;
        }
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity), 1.0f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityBananaSlug entity, Matrix4fStack stack, float rotationYaw,
                                float partialTicks) {
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        float trans = entity.isBaby() ? 0.2f : 0.4f;
        if (entity.getPose() != Pose.SLEEPING) {
            float progress = (entity.prevAttachChangeProgress
                    + (entity.attachChangeProgress - entity.prevAttachChangeProgress) * partialTicks)
                    * 0.2f;
            float yawMul = 0.0f;
            if (entity.prevAttachDir == entity.getAttachmentFacing()
                    && entity.getAttachmentFacing().getAxis() == Direction.Axis.Y) {
                yawMul = 1.0f;
            }
            stack.rotateY((float) Math.toRadians(180.0f - yawMul * rotationYaw));
            stack.translate(0.0f, trans, 0.0f);
            float previousProgress = 1.0f - progress;
            rotateForAngle(stack, rotate(entity.prevAttachDir), previousProgress);
            rotateForAngle(stack, rotate(entity.getAttachmentFacing()), progress);
            if (entity.getAttachmentFacing() != Direction.DOWN) {
                stack.translate(0.0f, trans, 0.0f);
                if (entity.getDeltaMovement().y <= -0.001f) {
                    stack.rotateY((float) Math.toRadians(180.0f * progress));
                }
                stack.translate(0.0f, -trans, 0.0f);
            }
            stack.translate(0.0f, -trans, 0.0f);
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + partialTicks - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        } else if (entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - entity.getXRot()));
            stack.rotateY((float) Math.toRadians((entity.tickCount + partialTicks) * -75.0f));
        } else if (entity.getPose() != Pose.SLEEPING && entity.hasCustomName()) {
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

    private static void rotateForAngle(Matrix4fStack stack, Direction direction, float f) {
        if (direction.getAxis() != Direction.Axis.Y) {
            stack.rotateX((float) Math.toRadians(90.0f * f));
        }
        switch (direction) {
            case DOWN, NORTH -> stack.rotateZ((float) Math.toRadians(180.0f * f));
            case WEST -> stack.rotateZ((float) Math.toRadians(90.0f * f));
            case EAST -> stack.rotateZ((float) Math.toRadians(-90.0f * f));
            default -> {
            }
        }
    }
}
