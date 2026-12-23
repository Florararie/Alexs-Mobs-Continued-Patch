package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMimicOctopus;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/**
 * Draws the mimic octopus with its disguise sheets and eye layer; see {@link MobVisuals}. The
 * disguise change cross-fades the previous and current sheets the way the mod's overlay layer
 * does: the previous sheet fades from 1 to 0 and the current one from 0 to 1 as transProgress
 * runs 0..5, and the overlay disguise is tinted with the average texture colour of the mimicked
 * block. An item display cannot set alpha per draw, so the pack bakes one alpha-scaled copy of
 * every state sheet per fade step and the holder swaps to the one that matches this tick.
 */
final class MimicOctopusVisuals extends MobVisuals<EntityMimicOctopus, MimicOctopusModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/mimic_octopus");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("prev", MimicOctopusModel.GEOMETRY, false),
            new Overlay("current", MimicOctopusModel.GEOMETRY, false),
            new Overlay("eyes", MimicOctopusModel.GEOMETRY, false));

    private record Fade(float transProgress, float r, float g, float b, float a) {
    }

    MimicOctopusVisuals(EntityMimicOctopus entity) {
        super(entity, new MimicOctopusModel(), MimicOctopusModel.GEOMETRY, TEXTURES,
                "mimic_octopus", 0.9f, 1.0f, 0.0f, 0.0f, 0.4f, OVERLAYS);
    }

    @Override
    protected void setupAnim(MimicOctopusModel model, EntityMimicOctopus entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /** {@code RenderMimicOctopus.scale}: a slight drop and an extra 0.9 scale. */
    @Override
    protected void applyEntityTransform(org.joml.Matrix4fStack stack) {
        EntityModelTransforms.livingEntityTransform(this.entity, stack, matrix -> {
            matrix.translate(0.0f, -0.02f, 0.0f);
            matrix.scale(this.scaleOf(this.entity));
        });
    }

    private static String keyOf(EntityMimicOctopus.MimicState state) {
        if (state == null) {
            return "overlay";
        }
        return switch (state) {
            case CREEPER -> "creeper";
            case GUARDIAN -> "guardian";
            case PUFFERFISH -> "pufferfish";
            case MIMICUBE -> "mimicube";
            case OVERLAY -> "overlay";
        };
    }

    /** The layer's colour and fade state at partialTick 1, copied from RenderMimicOctopus. */
    private static Fade fade(EntityMimicOctopus entity) {
        float transProgress = entity.prevTransProgress
                + (entity.transProgress - entity.prevTransProgress) * 1.0f;
        float colorProgress = (entity.prevColorShiftProgress
                + (entity.colorShiftProgress - entity.prevColorShiftProgress) * 1.0f) * 0.2f;
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        float a = 1.0f;
        float startR = 1.0f;
        float startG = 1.0f;
        float startB = 1.0f;
        float startA = 1.0f;
        float finR = 1.0f;
        float finG = 1.0f;
        float finB = 1.0f;
        float finA = 1.0f;
        if (entity.getPrevMimicState() == EntityMimicOctopus.MimicState.OVERLAY) {
            var prev = entity.getPrevMimickedBlock();
            if (prev != null) {
                int j = OctopusColors.color(prev, entity);
                startR = (j >> 16 & 255) / 255.0f;
                startG = (j >> 8 & 255) / 255.0f;
                startB = (j & 255) / 255.0f;
            } else {
                startA = 0.0f;
            }
        }
        if (entity.getMimicState() == EntityMimicOctopus.MimicState.OVERLAY) {
            var current = entity.getMimickedBlock();
            if (current != null) {
                int i = OctopusColors.color(current, entity);
                finR = (i >> 16 & 255) / 255.0f;
                finG = (i >> 8 & 255) / 255.0f;
                finB = (i & 255) / 255.0f;
            } else {
                finA = 0.0f;
            }
            r = startR + (finR - startR) * colorProgress;
            g = startG + (finG - startG) * colorProgress;
            b = startB + (finB - startB) * colorProgress;
            a = startA + (finA - startA) * colorProgress;
        }
        if (a == 1.0f) {
            a *= 0.9f + 0.1f * (float) Math.sin(entity.tickCount * 0.1f);
        }
        return new Fade(transProgress, r, g, b, a);
    }

    private static float prevAlpha(EntityMimicOctopus entity, Fade fade) {
        float alpha = 1.0f - fade.transProgress() * 0.2f;
        if (entity.getPrevMimicState() == entity.getMimicState()) {
            alpha *= fade.a();
        }
        return Mth.clamp(alpha, 0.0f, 1.0f);
    }

    private static float currentAlpha(Fade fade) {
        return Mth.clamp(fade.a() * fade.transProgress() * 0.2f, 0.0f, 1.0f);
    }

    @Override
    protected boolean overlayVisible(String key, EntityMimicOctopus entity) {
        Fade fade = fade(entity);
        return switch (key) {
            case "eyes" -> true;
            case "prev" -> entity.getPrevMimicState() != null
                    && prevAlpha(entity, fade) > 0.001f;
            case "current" -> currentAlpha(fade) > 0.001f;
            default -> false;
        };
    }

    @Override
    protected String overlayLayer(String key, EntityMimicOctopus entity) {
        if ("eyes".equals(key)) {
            return "eyes";
        }
        Fade fade = fade(entity);
        float alpha;
        EntityMimicOctopus.MimicState state;
        if ("prev".equals(key)) {
            alpha = prevAlpha(entity, fade);
            state = entity.getPrevMimicState();
        } else {
            alpha = currentAlpha(fade);
            state = entity.getMimicState();
        }
        int step = Mth.clamp(Math.round(alpha * 20.0f), 0, 20);
        return keyOf(state) + "_" + step;
    }

    @Override
    protected int overlayColor(String key, EntityMimicOctopus entity) {
        if ("eyes".equals(key)) {
            return -1;
        }
        Fade fade = fade(entity);
        if (fade.r() >= 0.999f && fade.g() >= 0.999f && fade.b() >= 0.999f) {
            return -1;
        }
        int r = Math.round(Mth.clamp(fade.r(), 0.0f, 1.0f) * 255.0f);
        int g = Math.round(Mth.clamp(fade.g(), 0.0f, 1.0f) * 255.0f);
        int b = Math.round(Mth.clamp(fade.b(), 0.0f, 1.0f) * 255.0f);
        return r << 16 | g << 8 | b;
    }

    /** RenderMimicOctopus.render's guardian beam from the eye to the laser target. */
    @Override
    protected void renderExtras(EntityMimicOctopus entity) {
        LivingEntity target = entity.getGuardianLaser();
        if (target == null) {
            return;
        }
        float eyeHeight = entity.getEyeHeight();
        Vec3 start = entity.position().add(0.0, eyeHeight, 0.0);
        Vec3 end = target.position().add(0.0, target.getBbHeight() * 0.5, 0.0);
        Vec3 dir = end.subtract(start);
        float length = (float) dir.length() + 1.0f;
        if (dir.lengthSqr() < 1.0e-6) {
            return;
        }
        dir = dir.normalize();
        float pitch = (float) Math.acos(Mth.clamp(dir.y, -1.0, 1.0));
        float yaw = (float) (Math.PI / 2.0 - Math.atan2(dir.z, dir.x));
        var m = new Matrix4f()
                .translate(0.0f, eyeHeight - displayHeight() / 2.0f, 0.0f)
                .rotateY(yaw)
                .rotateX(pitch)
                .scale(1.0f, length, 1.0f);
        showExtraModel("guardian_beam", m, EntityVisuals.modelId("guardian_beam"), true, false);
    }
}
