package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAnacondaPart;
import com.github.alexthe666.alexsmobs.entity.util.AnacondaPartIndex;
import net.minecraft.ChatFormatting;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;

/** Draws an anaconda body segment with the part renderer's own rotation rules. */
final class AnacondaPartVisuals extends MobVisuals<EntityAnacondaPart, AnacondaModel<EntityAnacondaPart>> {
    private AnacondaPartIndex activeType;

    AnacondaPartVisuals(EntityAnacondaPart entity) {
        super(entity, modelFor(entity.getPartType()), geometryFor(entity.getPartType()),
                AnacondaVisuals.TEXTURES, keyFor(entity.getPartType()),
                1.0f, 1.0f, 0.0f, 0.0f, 0.3f);
        this.activeType = normalized(entity.getPartType());
    }

    private static AnacondaPartIndex normalized(AnacondaPartIndex type) {
        if (type == AnacondaPartIndex.NECK) {
            return AnacondaPartIndex.NECK;
        }
        if (type == AnacondaPartIndex.TAIL) {
            return AnacondaPartIndex.TAIL;
        }
        return AnacondaPartIndex.BODY;
    }

    private static AnacondaModel<EntityAnacondaPart> modelFor(AnacondaPartIndex type) {
        return switch (normalized(type)) {
            case NECK -> new AnacondaModel<>(AnacondaModel.Kind.NECK);
            case BODY -> new AnacondaModel<>(AnacondaModel.Kind.BODY);
            case TAIL -> new AnacondaModel<>(AnacondaModel.Kind.TAIL);
            default -> new AnacondaModel<>(AnacondaModel.Kind.BODY);
        };
    }

    private static String keyFor(AnacondaPartIndex type) {
        return switch (normalized(type)) {
            case NECK -> "anaconda_part";
            case BODY -> "anaconda_part_body";
            case TAIL -> "anaconda_part_tail";
            default -> "anaconda_part_body";
        };
    }

    private static MobGeometry geometryFor(AnacondaPartIndex type) {
        return switch (normalized(type)) {
            case NECK -> AnacondaModel.NECK_GEOMETRY;
            case BODY -> AnacondaModel.BODY_GEOMETRY;
            case TAIL -> AnacondaModel.TAIL_GEOMETRY;
            default -> AnacondaModel.BODY_GEOMETRY;
        };
    }

    @Override
    protected void setupAnim(AnacondaModel<EntityAnacondaPart> model, EntityAnacondaPart entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityAnacondaPart entity) {
        AnacondaPartIndex type = normalized(entity.getPartType());
        if (type == this.activeType) {
            return;
        }
        this.activeType = type;
        switchModel(modelFor(type), keyFor(type), geometryFor(type),
                AnacondaVisuals.TEXTURES, List.of());
    }

    /** Same timing as the head, so segments interpolate smoothly with it. */
    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }


    @Override
    protected String variantOf(EntityAnacondaPart entity) {
        return AnacondaVisuals.anacondaVariant(entity.isYellow(), entity.isShedding());
    }

    /** {@code RenderAnacondaPart.setupRotations}: parts align with the head's rotation. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, 1.0f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityAnacondaPart entity, Matrix4fStack stack,
                                float partialTicks) {
        float newYaw = entity.yHeadRot;
        if (entity.isFullyFrozen()) {
            newYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        if (entity.getPose() != Pose.SLEEPING) {
            stack.rotateY((float) Math.toRadians(180.0f - newYaw));
            stack.rotateX((float) Math.toRadians(entity.getXRot()));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + partialTicks - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        } else if (entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
    }
}
