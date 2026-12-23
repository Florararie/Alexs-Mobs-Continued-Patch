package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityWarpedToad;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelWarpedToad} on the server: the same part tree, tongue attack, blinking,
 * sitting, swimming, jumping and rebounding poses.
 */
final class WarpedToadModel extends MobModel<EntityWarpedToad> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-7, -2, -12, 14, 7, 11, 0, 24),
                    MobGeometry.box(-7, 0, -12, 14, 0, 11, 0, 43),
                    MobGeometry.box(-7, -6, -1, 14, 11, 12, 0, 0)),
            "tongue", List.of(MobGeometry.box(-4, 0, -10, 8, 0, 10, 0, 55)),
            "left_arm", List.of(
                    MobGeometry.box(-1, -1.01f, -2, 3, 7, 4, 50, 69),
                    MobGeometry.box(-4, 6, -3, 6, 0, 5, 27, 55)),
            "right_arm", List.of(
                    MobGeometry.box(-2, -1.01f, -2, 3, 7, 4, 50, 69, true),
                    MobGeometry.box(-2, 6, -3, 6, 0, 5, 27, 55, true)),
            "sac", List.of(MobGeometry.box(-7, -5, -11, 14, 5, 11, 42, 13)),
            "left_gland", List.of(MobGeometry.box(-2, -2, -4, 5, 4, 8, 0, 66)),
            "right_gland", List.of(MobGeometry.box(-3, -2, -4, 5, 4, 8, 0, 66, true)),
            "left_leg", List.of(MobGeometry.box(-4, -1, -6, 6, 7, 11, 40, 50)),
            "left_foot", List.of(MobGeometry.box(-2, 0, -2, 10, 1, 4, 64, 50)),
            "right_leg", List.of(MobGeometry.box(-2, -1, -6, 6, 7, 11, 40, 50, true)),
            "right_foot", List.of(MobGeometry.box(-8, 0, -2, 10, 1, 4, 64, 50, true)),
            "head", List.of(
                    MobGeometry.box(-7, -4, -9, 14, 6, 11, 40, 32),
                    MobGeometry.box(-7, -1, -9, 14, 0, 11, 41, 0)),
            "left_eye", List.of(
                    MobGeometry.box(-5, -2, 0, 5, 2, 6, 27, 69),
                    MobGeometry.box(-2, -4, 0, 2, 2, 4, 19, 66)),
            "right_eye", List.of(
                    MobGeometry.box(0, -2, 0, 5, 2, 6, 27, 69, true),
                    MobGeometry.box(0, -4, 0, 2, 2, 4, 19, 66, true))
    ));

    final Part body;
    final Part tongue;
    final Part left_arm;
    final Part right_arm;
    final Part sac;
    final Part left_gland;
    final Part right_gland;
    final Part left_leg;
    final Part left_foot_pivot;
    final Part left_foot;
    final Part right_leg;
    final Part right_foot;
    final Part right_foot_pivot;
    final Part head;
    final Part left_eye;
    final Part right_eye;

    WarpedToadModel() {
        this.body = new Part("body", 0.0f, 16.0f, 1.0f);
        this.tongue = this.body.add(new Part("tongue", 0.0f, -1.0f, -1.0f));
        this.left_arm = this.body.add(new Part("left_arm", 6.4f, 2.0f, -4.0f));
        this.right_arm = this.body.add(new Part("right_arm", -6.4f, 2.0f, -4.0f));
        this.sac = this.body.add(new Part("sac", 0.0f, 5.0f, -1.0f));
        this.left_gland = this.body.add(new Part("left_gland", 5.0f, -5.0f, 3.1f));
        this.right_gland = this.body.add(new Part("right_gland", -5.0f, -5.0f, 3.1f));
        this.left_leg = this.body.add(new Part("left_leg", 6.0f, 1.5f, 8.0f));
        this.left_foot_pivot = this.left_leg.add(new Part("left_foot_pivot", 0.0f, 5.5f, -3.0f));
        this.left_foot = this.left_foot_pivot.add(new Part("left_foot", 0.0f, 0.0f, 0.0f));
        this.right_leg = this.body.add(new Part("right_leg", -6.0f, 1.5f, 8.0f));
        this.right_foot_pivot = this.right_leg.add(new Part("right_foot_pivot", 0.0f, 5.5f, -3.0f));
        this.right_foot = this.right_foot_pivot.add(new Part("right_foot", 0.0f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -2.0f, -3.0f));
        this.left_eye = this.head.add(new Part("left_eye", 7.0f, -4.0f, -6.0f));
        this.right_eye = this.head.add(new Part("right_eye", -7.0f, -4.0f, -6.0f));
        this.init(this.body);
    }

    void setupAnim(EntityWarpedToad entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float attackProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        float walkSpeed = 1.2f;
        float walkDegree = 0.5f;
        float swimSpeed = 0.4f;
        float swimDegree = 0.9f;
        float blinkProgress = Math.max(attackProgress, entity.prevBlinkProgress
                + (entity.blinkProgress - entity.prevBlinkProgress) * partialTick);
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float swimProgress = entity.prevSwimProgress
                + (entity.swimProgress - entity.prevSwimProgress) * partialTick;
        float fallProgress = entity.prevReboundProgress
                + (entity.reboundProgress - entity.prevReboundProgress) * partialTick;
        float jumpProgress = Math.max(0, entity.prevJumpProgress
                + (entity.jumpProgress - entity.prevJumpProgress) * partialTick - fallProgress);
        float glowyBob = 0.75f + (Mth.cos(ageInTicks * 0.2f) + 1) * 0.125f + attackProgress * 0.1f;
        float toungeScale = 1f + attackProgress * 0.285f * entity.getTongueLength();
        float toungeScaleCorners = 1f - (attackProgress * 0.1f);
        this.right_gland.setScale(glowyBob, glowyBob, glowyBob);
        this.left_gland.setScale(glowyBob, glowyBob, glowyBob);
        this.tongue.setScale(toungeScaleCorners, toungeScaleCorners, toungeScale);
        this.progressPositionPrev(this.right_eye, blinkProgress, 0.1f, 1.5f, 0, 5f);
        this.progressPositionPrev(this.left_eye, blinkProgress, -0.1f, 1.5f, 0, 5f);
        this.progressRotationPrev(this.head, attackProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.tongue, attackProgress, rad(-5), 0, 0, 5f);
        this.progressPositionPrev(this.head, attackProgress, 0, 0, -1.3f, 5f);

        this.progressPositionPrev(this.left_arm, sitProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.right_arm, sitProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.left_leg, sitProgress, 0, -2, 0, 5f);
        this.progressPositionPrev(this.right_leg, sitProgress, 0, -2, 0, 5f);
        this.progressRotationPrev(this.body, sitProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm, sitProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, sitProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, sitProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, sitProgress, rad(15), 0, 0, 5f);

        this.progressRotationPrev(this.left_leg, swimProgress, rad(90), rad(-20), 0, 5f);
        this.progressRotationPrev(this.right_leg, swimProgress, rad(90), rad(20), 0, 5f);
        this.progressPositionPrev(this.left_leg, swimProgress, 3, -1, 1, 5f);
        this.progressPositionPrev(this.right_leg, swimProgress, -3, -1, 1, 5f);
        this.progressRotationPrev(this.left_arm, swimProgress, rad(-90), rad(-60), rad(30), 5f);
        this.progressRotationPrev(this.right_arm, swimProgress, rad(-90), rad(60), rad(-30), 5f);
        this.progressPositionPrev(this.left_arm, swimProgress, 0, 0, 1, 5f);
        this.progressPositionPrev(this.right_arm, swimProgress, 0, 0, 1, 5f);
        this.progressPositionPrev(this.body, swimProgress, 0, 1, 0, 5f);

        float walkAmount = (5f - swimProgress) * 0.2f
                - (Math.max(jumpProgress, fallProgress) * 0.2f);
        float walkSwingAmount = limbSwingAmount * walkAmount;
        float swimSwingAmount = limbSwingAmount * 0.2f * swimProgress;
        this.swing(this.right_leg, swimSpeed, swimDegree, false, -2.5f, -0.3f, limbSwing,
                swimSwingAmount);
        this.swing(this.left_leg, swimSpeed, swimDegree, true, -2.5f, -0.3f, limbSwing,
                swimSwingAmount);
        this.flap(this.right_foot, swimSpeed, swimDegree, false, -1, -0.3f, limbSwing,
                swimSwingAmount);
        this.flap(this.left_foot, swimSpeed, swimDegree, true, -1, -0.3f, limbSwing,
                swimSwingAmount);
        this.flap(this.right_arm, swimSpeed, swimDegree, false, -2.5f, -0.1f, limbSwing,
                swimSwingAmount);
        this.flap(this.left_arm, swimSpeed, swimDegree, true, -2.5f, -0.1f, limbSwing,
                swimSwingAmount);
        this.swing(this.right_arm, swimSpeed, swimDegree, false, -2.5f, 0.3f, limbSwing,
                swimSwingAmount);
        this.swing(this.left_arm, swimSpeed, swimDegree, true, -2.5f, 0.3f, limbSwing,
                swimSwingAmount);
        this.swing(this.body, swimSpeed, swimDegree * 0.1f, false, 0, 0f, limbSwing,
                swimSwingAmount);

        this.progressRotationPrev(this.left_foot, Math.min(walkSwingAmount, 0.5f), 0, rad(80), 0,
                0.5f);
        this.progressRotationPrev(this.right_foot, Math.min(walkSwingAmount, 0.5f), 0, rad(-80), 0,
                0.5f);
        this.flap(this.body, walkSpeed, walkDegree * 0.35f, false, 0f, 0f, limbSwing,
                walkSwingAmount);
        this.swing(this.body, walkSpeed, walkDegree * 0.35f, false, 1f, 0f, limbSwing,
                walkSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree, false, -2.5f, -0.3f, limbSwing,
                walkSwingAmount);
        this.walk(this.right_arm, walkSpeed, walkDegree, true, -2.5f, 0.3f, limbSwing,
                walkSwingAmount);
        this.walk(this.right_leg, walkSpeed, walkDegree, false, -2.5f, 0.1f, limbSwing,
                walkSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree, true, -2.5f, -0.1f, limbSwing,
                walkSwingAmount);

        this.left_foot_pivot.xRot -= walkAmount * (this.left_leg.xRot + this.body.xRot);
        this.left_foot_pivot.zRot -= walkAmount * this.body.zRot;
        this.right_foot_pivot.xRot -= walkAmount * (this.right_leg.xRot + this.body.xRot);
        this.right_foot_pivot.zRot -= walkAmount * this.body.zRot;
        this.left_arm.z += 1.5f * (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.left_arm.y += 0.5f * (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.right_arm.z += 1.5f * (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.right_arm.y += 0.5f * (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        float leftLegS = (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        float rightLegs = (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.left_leg.y += 1.5f * leftLegS;
        this.right_leg.y += 1.5f * rightLegs;
        this.left_leg.z -= 3 * leftLegS;
        this.right_leg.z -= 3 * rightLegs;
        this.left_foot_pivot.z -= 1.5f * leftLegS;
        this.right_foot_pivot.z -= 1.5f * rightLegs;

        if (attackProgress > 0) {
            this.tongue.xRot += headPitch * Mth.DEG_TO_RAD;
        }
        this.progressRotationPrev(this.body, fallProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm, fallProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, fallProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, fallProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, fallProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot_pivot, fallProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.right_foot_pivot, fallProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot, fallProgress, 0, rad(70), 0, 5f);
        this.progressRotationPrev(this.right_foot, fallProgress, 0, rad(-70), 0, 5f);
        this.progressPositionPrev(this.left_foot_pivot, fallProgress, 0, 1, -1, 5f);
        this.progressPositionPrev(this.right_foot_pivot, fallProgress, 0, 1, -1, 5f);
        this.progressRotationPrev(this.body, jumpProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm, jumpProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, jumpProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, jumpProgress, rad(150), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, jumpProgress, rad(150), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot_pivot, fallProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.right_foot_pivot, fallProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot, jumpProgress, rad(20), rad(70), 0, 5f);
        this.progressRotationPrev(this.right_foot, jumpProgress, rad(20), rad(-70), 0, 5f);
        this.progressPositionPrev(this.left_leg, jumpProgress, 0, 1, 2, 5f);
        this.progressPositionPrev(this.right_leg, jumpProgress, 0, 1, 2, 5f);
        this.progressPositionPrev(this.left_arm, jumpProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.right_arm, jumpProgress, 0, 1, 0, 5f);
    }
}
