package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLaviathan;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Map;

/**
 * Draws the lava laviathan with its obsidian sheet, glowing eyes, gear layers and the two reins
 * held by its rider; see {@link MobVisuals}.
 */
final class LaviathanVisuals extends MobVisuals<EntityLaviathan, LaviathanModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/laviathan",
            "obsidian", "alexsmobs:entity/laviathan_obsidian");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("glow", LaviathanModel.GEOMETRY, true),
            new Overlay("gear", LaviathanModel.GEOMETRY, false),
            new Overlay("helmet", LaviathanModel.GEOMETRY, false));

    LaviathanVisuals(EntityLaviathan entity) {
        super(entity, new LaviathanModel(), LaviathanModel.GEOMETRY, TEXTURES, "laviathan",
                1.0f, 0.5f, 1.5f, 0.125f, 4.0f, OVERLAYS);
    }

    @Override
    protected void setupAnim(LaviathanModel model, EntityLaviathan entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityLaviathan entity) {
        return entity.isObsidian() ? "obsidian" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityLaviathan entity) {
        return switch (key) {
            case "glow" -> !entity.isObsidian();
            case "gear" -> entity.hasBodyGear();
            case "helmet" -> entity.hasHeadGear();
            default -> false;
        };
    }

    /** RenderLaviathan.renderRein: two leash strips from the head to the rider's hands. */
    @Override
    protected void renderExtras(EntityLaviathan entity) {
        Entity rider = entity.getControllingPassenger();
        if (rider == null || entity.headPart == null) {
            RopeVisuals.removeNamed(entity, "rein_left");
            RopeVisuals.removeNamed(entity, "rein_right");
            return;
        }
        showRein(entity, rider, true);
        showRein(entity, rider, false);
    }

    private void showRein(EntityLaviathan mob, Entity rider, boolean left) {
        float partialTick = 1.0f;
        float limbSwingAmount = mob.walkAnimation.speed(partialTick);
        float shake = getHeadShake(mob, partialTick);
        float headYaw = Math.abs(mob.getHeadYaw(partialTick)) / 50.0f;
        float headPitch = 1.0f - Math.abs(mob.getHeadHeight() / 3.0f);
        float yawAdd = (1.0f - headYaw) * 0.4f * (1.0f - limbSwingAmount * 0.7f)
                - headPitch * 0.2f;
        Vec3 to = rider instanceof LivingEntity living
                ? reinPosition(living, partialTick, left)
                : rider.getRopeHoldPosition(partialTick);
        double base = mob.yBodyRot * Mth.DEG_TO_RAD + Math.PI / 2.0;
        Vec3 offset = new Vec3((left ? -0.05f - yawAdd : 0.05f + yawAdd) + shake,
                0.45f - headYaw * 0.2f + getHeadBob(mob, partialTick), 0.1f);
        double dx = Math.cos(base) * offset.z + Math.sin(base) * offset.x;
        double dz = Math.sin(base) * offset.z - Math.cos(base) * offset.x;
        Entity head = mob.headPart;
        Vec3 from = new Vec3(head.getX() + dx, head.getY() + offset.y, head.getZ() + dz);
        String slot = left ? "rein_left" : "rein_right";
        RopeVisuals.updateNamed(mob, slot, "lead_rope", from, to,
                () -> mob.getControllingPassenger() == rider && mob.headPart != null);
    }

    private static float getHeadShake(EntityLaviathan mob, float partialTick) {
        float swing = mob.tickCount + partialTick;
        float boxOffset = (float) (9.0 * Math.PI / 6.0);
        return 0.8f * Mth.cos(swing * 0.04f + boxOffset * 2.0f) * 0.3f;
    }

    private static float getHeadBob(EntityLaviathan mob, float partialTick) {
        float swing = mob.tickCount + partialTick;
        float boxOffset = (float) (-21.0 * Math.PI / 6.0);
        float headStill = 1.0f - Math.abs(Mth.clamp(-mob.getHeadHeight() / 3.0f, -1.0f, 1.0f));
        float swim = mob.swimProgress;
        float swingAmount = mob.walkAnimation.speed(partialTick) * swim * 0.2f * headStill;
        float swimSpeed = mob.swimProgress >= 5.0f ? 0.3f : 0.9f;
        float swimDegree = 0.5f + swim * 0.05f;
        return 1.3f * Mth.cos(swing * swimSpeed + boxOffset * 2.0f) * swingAmount * swimDegree;
    }

    private static Vec3 reinPosition(LivingEntity entity, float partialTick, boolean left) {
        double x = 0.4 * (left ? -1.0 : 1.0);
        float pitch = entity.getXRot() * Mth.DEG_TO_RAD;
        float bodyYaw = entity.yBodyRot * Mth.DEG_TO_RAD;
        Vec3 pos = entity.position();
        if (!entity.isFallFlying() && !entity.isAutoSpinAttack()) {
            if (entity.isVisuallySwimming()) {
                return pos.add(new Vec3(x, 0.3, -0.34).xRot(-pitch).yRot(-bodyYaw));
            }
            double height = entity.getBbHeight() - 1.0;
            double forward = entity.isCrouching() ? -0.2 : 0.07;
            return pos.add(new Vec3(x, height, forward).yRot(-bodyYaw));
        }
        Vec3 view = entity.getViewVector(partialTick);
        Vec3 move = entity.getDeltaMovement();
        double moveH = move.horizontalDistanceSqr();
        double viewH = view.horizontalDistanceSqr();
        float roll = 0.0f;
        if (moveH > 0.0 && viewH > 0.0) {
            double dot = (move.x * view.x + move.z * view.z) / Math.sqrt(moveH * viewH);
            double cross = move.x * view.z - move.z * view.x;
            roll = (float) (Math.signum(cross) * Math.acos(dot));
        }
        return pos.add(new Vec3(x, -0.11, 0.85).zRot(-roll).xRot(-pitch).yRot(-bodyYaw));
    }

    @Override
    protected void applyBabyPose(LaviathanModel model) {
        model.head.setScale(1.45f, 1.45f, 1.45f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(LaviathanModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
