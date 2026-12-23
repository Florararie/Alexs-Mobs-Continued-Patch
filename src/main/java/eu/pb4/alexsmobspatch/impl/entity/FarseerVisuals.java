package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFarseer;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the farseer with its poses, angry sheet, emergence claws, portal, laser eye and scar
 * overlays; see {@link MobVisuals}. The red and blue afterimages are not ported.
 */
final class FarseerVisuals extends MobVisuals<EntityFarseer, FarseerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/farseer/farseer",
            "angry", "alexsmobs:entity/farseer/farseer_angry");
    /** The afterimage model: the spare copy grown a hair, without the separately drawn eye. */
    static final MobGeometry AFTERIMAGE_GEOMETRY = FarseerModel.GEOMETRY.grown(0.05f)
            .without("eye");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("claws", FarseerModel.GEOMETRY, false),
            new Overlay("eye", FarseerModel.GEOMETRY.grown(0.1f), true),
            new Overlay("scars", FarseerModel.GEOMETRY.grown(0.05f), true),
            new Overlay("afterimage_red", AFTERIMAGE_GEOMETRY, true),
            new Overlay("afterimage_blue", AFTERIMAGE_GEOMETRY, true));

    private final Matrix4f afterimageRoot = new Matrix4f();

    FarseerVisuals(EntityFarseer entity) {
        super(entity, new FarseerModel(), FarseerModel.GEOMETRY, TEXTURES, "farseer",
                1.0f, 0.5f, 1.5f, 0.0f, 0.9f, OVERLAYS);
    }

    @Override
    protected void setupAnim(FarseerModel model, EntityFarseer entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityFarseer entity) {
        return entity.isAngry() ? "angry" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityFarseer entity) {
        return switch (key) {
            case "claws" -> entity.getAnimation() == EntityFarseer.ANIMATION_EMERGE;
            case "eye" -> entity.hasLaser();
            case "scars" -> entity.hurtTime > 0 || entity.deathTime > 0;
            case "afterimage_red" -> afterimageAlpha(entity, false) >= 0.025f;
            case "afterimage_blue" -> afterimageAlpha(entity, true) >= 0.025f;
            default -> false;
        };
    }

    @Override
    protected String overlayLayer(String key, EntityFarseer entity) {
        if (!key.startsWith("afterimage_")) {
            return key;
        }
        boolean blue = "afterimage_blue".equals(key);
        float alpha = afterimageAlpha(entity, blue);
        int step = Math.max(1, Math.min(4, Math.round(alpha / 0.05f)));
        String sheet = entity.isAngry() ? "angry" : "base";
        return "after_" + sheet + "_" + step;
    }

    @Override
    protected int overlayColor(String key, EntityFarseer entity) {
        return switch (key) {
            case "afterimage_red" -> 0xFF0000;
            case "afterimage_blue" -> 0x0000FF;
            default -> -1;
        };
    }

    @Override
    protected void applyRenderJitter(Matrix4fStack stack) {
        this.afterimageRoot.set(stack);
    }

    private static float afterimageSpeed(EntityFarseer entity) {
        float hurt = Math.max(entity.hurtTime, entity.deathTime);
        return hurt > 0 ? Math.min(hurt / 20.0f, 1.0f) + 0.3f : 0.3f;
    }

    private static float afterimageAlpha(EntityFarseer entity, boolean second) {
        float alphaIn = Mth.clamp(entity.getFarseerOpacity(1.0f), 0.0f, 1.0f);
        float defAlpha = alphaIn * 0.2f;
        float angry = entity.prevAngryProgress
                + (entity.angryProgress - entity.prevAngryProgress) * 1.0f;
        float age = entity.tickCount + 1.0f;
        float wave = second ? (float) Math.cos(age * 0.2f) : (float) Math.sin(age * 0.2f);
        return defAlpha * Math.max((wave + 1.0f) * 0.3f, angry * 0.2f);
    }

    private static net.minecraft.world.phys.Vec3 afterimageOffset(EntityFarseer entity,
                                                                   boolean blue) {
        float partial = 1.0f;
        var colorOffset = entity.getLatencyOffsetVec(10, partial).scale(-0.2f)
                .add(entity.angryShakeVec.scale(0.3f));
        var afterimage = entity.calculateAfterimagePos(partial, blue,
                afterimageSpeed(entity));
        return colorOffset.add(afterimage);
    }

    @Override
    protected void adjustOverlayMatrix(String key, String part, Matrix4f matrix,
                                       EntityFarseer entity) {
        if (!key.startsWith("afterimage_")) {
            return;
        }
        boolean blue = "afterimage_blue".equals(key);
        var colorOffset = entity.getLatencyOffsetVec(10, 1.0f).scale(-0.2f)
                .add(entity.angryShakeVec.scale(0.3f));
        float scale = (float) Mth.clamp(colorOffset.length() * 0.1f, 0.0f, 1.0f);
        var offset = afterimageOffset(entity, blue);
        var m = new Matrix4f(this.afterimageRoot).scale(scale + 1.0f)
                .translate((float) offset.x, (float) offset.y, (float) offset.z)
                .mul(new Matrix4f(this.afterimageRoot).invert())
                .mul(matrix);
        matrix.set(m);
    }

    /** RenderFarseer's camera-facing emergence portal, scaled three times. */
    @Override
    protected void renderExtras(EntityFarseer entity) {
        renderLaser(entity);
        if (entity.getAnimation() != EntityFarseer.ANIMATION_EMERGE
                || entity.getAnimationTick() < 1) {
            return;
        }
        int frame = Mth.clamp(entity.getPortalFrame(), 0, 3);
        int variant = (entity.getAnimationTick() / 2) % 4;
        var m = new Matrix4f().scale(3.0f, 3.0f, 3.0f);
        showExtraModel("portal", m, EntityVisuals.modelId("farseer_portal_" + frame + "_" + variant),
                true, true, net.minecraft.world.phys.Vec3.ZERO);
    }

    /** RenderFarseer's laser beam from the eye to its locked target. */
    private void renderLaser(EntityFarseer entity) {
        if (!entity.hasLaser()) {
            return;
        }
        LivingEntity target = entity.getLaserTarget();
        if (target == null || target.isRemoved()) {
            return;
        }
        float progress = Mth.clamp((entity.prevLaserLvl + (entity.getLaserAttackLvl() - entity.prevLaserLvl))
                / (float) EntityFarseer.LASER_ATTACK_DURATION, 0.0f, 1.0f);
        float length = entity.getLaserDistance() * progress;
        if (length <= 0.0f) {
            return;
        }
        Vec3 start = entity.position().add(0.0, entity.getEyeHeight(), 0.0);
        Vec3 end = target.position().add(0.0, target.getEyeHeight(), 0.0);
        Vec3 dir = end.subtract(start);
        if (dir.lengthSqr() < 1.0e-6) {
            return;
        }
        dir = dir.normalize();
        float pitch = (float) Math.acos(Mth.clamp(dir.y, -1.0, 1.0));
        float yaw = (float) (Math.PI / 2.0 - Math.atan2(dir.z, dir.x));
        // The mod's beam is a triangle with far total width 2 * sqrt(3) * (1.5 - progress) * 2.
        float width = (1.5f - progress) * 2.0f * 1.7320508f;
        var m = new Matrix4f()
                .translate(0.0f, entity.getEyeHeight() - displayHeight() / 2.0f, 0.0f)
                .rotateY(yaw)
                .rotateX(pitch)
                .scale(width, length, width);
        showExtraModel("farseer_laser", m, EntityVisuals.modelId("farseer_beam"), true, false);
    }

    /** {@code RenderFarseer.setupRotations}: the mod replaces the whole living rotation. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity),
                1.0f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityFarseer entity, Matrix4fStack stack, float rotationYaw,
                                float partialTicks) {
        float invCameraAmount = 1.0f - entity.getFacingCameraAmount(partialTicks);
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        if (!entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - rotationYaw * invCameraAmount));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + partialTicks - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateY((float) Math.toRadians(f * 90.0f * invCameraAmount));
        } else if (entity.hasCustomName()) {
            String name = entity.getName().getString();
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
    }
}
