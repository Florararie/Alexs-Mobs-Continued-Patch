package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMimicOctopus;
import net.minecraft.util.Mth;

import java.util.List;

/** The mimic octopus model, ported from the mod's {@code ModelMimicOctopus}. */
final class MimicOctopusModel extends MobModel<EntityMimicOctopus> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.0f, -2.0f, -4.0f, 6.0f, 4.0f, 7.0f, 30, 24)),
            "left_eye", List.of(MobGeometry.box(-1.0f, -1.0f, -1.5f, 2.0f, 1.0f, 3.0f, 35, 18)),
            "left_eye_spike", List.of(MobGeometry.box(0.0f, -4.0f, 0.0f, 0.0f, 4.0f, 2.0f, 0, 0)),
            "right_eye", List.of(MobGeometry.box(-1.0f, -1.0f, -1.5f, 2.0f, 1.0f, 3.0f,
                    35, 18, true)),
            "right_eye_spike", List.of(MobGeometry.box(0.0f, -4.0f, 0.0f, 0.0f, 4.0f, 2.0f,
                    0, 0, true)),
            "left_front_arm_1", List.of(
                    MobGeometry.box(-1.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 26, 0),
                    MobGeometry.box(11.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 35, 11)),
            "right_front_arm_1", List.of(
                    MobGeometry.box(-15.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 26, 0, true),
                    MobGeometry.box(-15.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 35, 11, true)),
            "left_front_arm_2", List.of(
                    MobGeometry.box(-1.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 26),
                    MobGeometry.box(11.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 35, 5)),
            "right_front_arm_2", List.of(
                    MobGeometry.box(-15.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 26, true),
                    MobGeometry.box(-15.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 35, 5, true)),
            "left_back_arm_1", List.of(
                    MobGeometry.box(-1.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 21),
                    MobGeometry.box(11.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 13, 31)),
            "right_back_arm_1", List.of(
                    MobGeometry.box(-15.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 21, true),
                    MobGeometry.box(-15.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 13, 31, true)),
            "left_back_arm_2", List.of(
                    MobGeometry.box(-1.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 16),
                    MobGeometry.box(11.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 0, 31)),
            "right_back_arm_2", List.of(
                    MobGeometry.box(-15.0f, -1.0f, -1.0f, 16.0f, 2.0f, 2.0f, 0, 16, true),
                    MobGeometry.box(-15.0f, -4.0f, -1.0f, 4.0f, 3.0f, 2.0f, 0, 31, true)),
            "mantle", List.of(MobGeometry.box(-4.0f, -4.0f, -2.0f, 8.0f, 6.0f, 9.0f, 0, 0))));

    final Part body;
    final Part leftEye;
    final Part leftEyeSpike;
    final Part rightEye;
    final Part rightEyeSpike;
    final Part leftFrontArm1;
    final Part rightFrontArm1;
    final Part leftFrontArm2;
    final Part rightFrontArm2;
    final Part leftBackArm1;
    final Part rightBackArm1;
    final Part leftBackArm2;
    final Part rightBackArm2;
    final Part mantle;
    final Part creeperPivots1;
    final Part creeperPivots2;
    final Part creeperPivots3;
    final Part creeperPivots4;

    MimicOctopusModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -3.0f, 0.0f));
        leftEye = body.add(new Part("left_eye", 2.0f, -2.0f, -2.5f));
        leftEyeSpike = leftEye.add(new Part("left_eye_spike", -1.0f, -1.0f, -1.5f));
        rightEye = body.add(new Part("right_eye", -2.0f, -2.0f, -2.5f));
        rightEyeSpike = rightEye.add(new Part("right_eye_spike", 1.0f, -1.0f, -1.5f));
        creeperPivots1 = body.add(new Part(null, 0.0f, 0.0f, 0.0f));
        creeperPivots2 = body.add(new Part(null, 0.0f, 0.0f, 0.0f));
        creeperPivots3 = body.add(new Part(null, 0.0f, 0.0f, 0.0f));
        creeperPivots4 = body.add(new Part(null, 0.0f, 0.0f, 0.0f));
        leftFrontArm1 = creeperPivots1.add(new Part("left_front_arm_1", 2.0f, 2.0f, -4.0f));
        leftFrontArm1.rotation(0.0f, 0.6109f, 0.0f);
        leftFrontArm2 = creeperPivots1.add(new Part("left_front_arm_2", 2.0f, 2.0f, -2.3f));
        leftFrontArm2.rotation(0.0f, 0.3054f, 0.0f);
        leftBackArm1 = creeperPivots2.add(new Part("left_back_arm_1", 2.0f, 2.0f, -1.0f));
        leftBackArm1.rotation(0.0f, -0.2182f, 0.0f);
        leftBackArm2 = creeperPivots2.add(new Part("left_back_arm_2", 2.0f, 2.0f, 1.0f));
        leftBackArm2.rotation(0.0f, -0.6981f, 0.0f);
        rightFrontArm1 = creeperPivots3.add(new Part("right_front_arm_1", -2.0f, 2.0f, -4.0f));
        rightFrontArm1.rotation(0.0f, -0.6109f, 0.0f);
        rightFrontArm2 = creeperPivots3.add(new Part("right_front_arm_2", -2.0f, 2.0f, -2.3f));
        rightFrontArm2.rotation(0.0f, -0.3054f, 0.0f);
        rightBackArm1 = creeperPivots4.add(new Part("right_back_arm_1", -2.0f, 2.0f, -1.0f));
        rightBackArm1.rotation(0.0f, 0.2182f, 0.0f);
        rightBackArm2 = creeperPivots4.add(new Part("right_back_arm_2", -2.0f, 2.0f, 1.0f));
        rightBackArm2.rotation(0.0f, 0.6981f, 0.0f);
        mantle = body.add(new Part("mantle", 0.0f, -1.0f, 2.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityMimicOctopus entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float transProgress = entity.transProgress;
        float groundProgress = entity.groundProgress;
        float sitProgress = entity.sitProgress;
        float notSitProgress = 1.0f - sitProgress * 0.2f;
        float swimProgress = (5.0f - groundProgress) * notSitProgress;
        float groundProgressNorm = groundProgress * 0.2f * notSitProgress;
        if (entity.getPrevMimicState() != null) {
            float progress = notSitProgress * (5.0f - transProgress);
            animateForMimicGround(entity.getPrevMimicState(), entity, limbSwing, limbSwingAmount,
                    ageInTicks, progress * groundProgressNorm);
            if (sitProgress == 0.0f) {
                animateForMimicWater(entity.getPrevMimicState(), entity, limbSwing,
                        limbSwingAmount, ageInTicks, progress * (1.0f - groundProgressNorm));
            }
        }
        animateForMimicGround(entity.getMimicState(), entity, limbSwing, limbSwingAmount,
                ageInTicks, notSitProgress * transProgress * groundProgressNorm);
        animateForMimicWater(entity.getMimicState(), entity, limbSwing, limbSwingAmount,
                ageInTicks, notSitProgress * transProgress * (1.0f - groundProgressNorm));
        if (swimProgress > 0.0f) {
            float rot = headPitch * Mth.DEG_TO_RAD;
            body.y += Math.abs(rot) * -7.0f;
            body.rotateX(-rot);
        }
        progressRotationPrev(mantle, sitProgress, rad(10), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftFrontArm1, sitProgress, 0.0f, rad(10), 0.0f, 5.0f);
        progressRotationPrev(leftFrontArm2, sitProgress, 0.0f, rad(-5), 0.0f, 5.0f);
        progressRotationPrev(leftBackArm1, sitProgress, 0.0f, rad(-10), 0.0f, 5.0f);
        progressRotationPrev(leftBackArm2, sitProgress, 0.0f, rad(-15), 0.0f, 5.0f);
        progressRotationPrev(rightFrontArm1, sitProgress, 0.0f, rad(-10), 0.0f, 5.0f);
        progressRotationPrev(rightFrontArm2, sitProgress, 0.0f, rad(5), 0.0f, 5.0f);
        progressRotationPrev(rightBackArm1, sitProgress, 0.0f, rad(10), 0.0f, 5.0f);
        progressRotationPrev(rightBackArm2, sitProgress, 0.0f, rad(15), 0.0f, 5.0f);
    }

    private void animateForMimicWater(EntityMimicOctopus.MimicState state, EntityMimicOctopus entity,
                                      float limbSwing, float limbSwingAmount, float ageInTicks,
                                      float swimProgress) {
        if (state == null) {
            return;
        }
        limbSwingAmount = limbSwingAmount * swimProgress * 0.2f;
        progressRotationPrev(body, swimProgress, 0.0f, rad(-180), 0.0f, 5.0f);
        progressRotationPrev(leftFrontArm1, swimProgress, rad(-90), rad(10), rad(-50), 5.0f);
        progressRotationPrev(leftFrontArm2, swimProgress, rad(-90), rad(20), rad(-20), 5.0f);
        progressRotationPrev(leftBackArm1, swimProgress, rad(-90), rad(50), rad(20), 5.0f);
        progressRotationPrev(leftBackArm2, swimProgress, rad(-90), rad(70), rad(50), 5.0f);
        progressPositionPrev(leftFrontArm1, swimProgress, -1.0f, -1.0f, 1.0f, 5.0f);
        progressPosition(leftFrontArm2, swimProgress, leftFrontArm1.x, leftFrontArm1.y,
                leftFrontArm1.z, 5.0f);
        progressPosition(leftBackArm1, swimProgress, leftFrontArm1.x, leftFrontArm1.y,
                leftFrontArm1.z, 5.0f);
        progressPosition(leftBackArm2, swimProgress, leftFrontArm1.x, leftFrontArm1.y,
                leftFrontArm1.z, 5.0f);
        progressRotationPrev(rightFrontArm1, swimProgress, rad(-90), rad(-10), rad(50), 5.0f);
        progressRotationPrev(rightFrontArm2, swimProgress, rad(-90), rad(-20), rad(20), 5.0f);
        progressRotationPrev(rightBackArm1, swimProgress, rad(-90), rad(-50), rad(-20), 5.0f);
        progressRotationPrev(rightBackArm2, swimProgress, rad(-90), rad(-70), rad(-50), 5.0f);
        progressPositionPrev(rightFrontArm1, swimProgress, 1.0f, -1.0f, 1.0f, 5.0f);
        progressPosition(rightFrontArm2, swimProgress, rightFrontArm1.x, rightFrontArm1.y,
                rightFrontArm1.z, 5.0f);
        progressPosition(rightBackArm1, swimProgress, rightFrontArm1.x, rightFrontArm1.y,
                rightFrontArm1.z, 5.0f);
        progressPosition(rightBackArm2, swimProgress, rightFrontArm1.x, rightFrontArm1.y,
                rightFrontArm1.z, 5.0f);
        if (state == EntityMimicOctopus.MimicState.GUARDIAN) {
            float degree = 1.6f;
            float speed = 0.5f;
            progressPositionPrev(body, swimProgress, 0.0f, -4.0f, 5.0f, 5.0f);
            progressPositionPrev(mantle, swimProgress, 0.0f, 2.0f, 0.0f, 5.0f);
            if (swimProgress > 0.0f) {
                float s = 1.0f + swimProgress * 0.1f;
                mantle.setScale(s, s, s);
            }
            progressRotationPrev(leftFrontArm1, swimProgress, rad(90), rad(45), rad(50), 5.0f);
            progressRotationPrev(rightFrontArm1, swimProgress, rad(-90), rad(-45), rad(-50), 5.0f);
            progressPositionPrev(leftFrontArm1, swimProgress, -1.0f, -1.0f, 0.0f, 5.0f);
            progressPositionPrev(rightFrontArm1, swimProgress, 1.0f, 1.0f, 0.0f, 5.0f);
            progressRotationPrev(leftFrontArm2, swimProgress, rad(90), rad(-40), rad(-15), 5.0f);
            progressPositionPrev(leftFrontArm2, swimProgress, 0.0f, 1.0f, 5.0f, 5.0f);
            progressRotationPrev(leftBackArm1, swimProgress, rad(90), rad(-20), rad(10), 5.0f);
            progressPositionPrev(leftBackArm1, swimProgress, -1.0f, 0.0f, 2.0f, 5.0f);
            progressRotationPrev(leftBackArm2, swimProgress, rad(90), rad(-70), rad(-15), 5.0f);
            progressPositionPrev(leftBackArm2, swimProgress, 0.0f, 1.0f, 5.0f, 5.0f);
            progressRotationPrev(rightFrontArm2, swimProgress, rad(90), rad(40), rad(15), 5.0f);
            progressPositionPrev(rightFrontArm2, swimProgress, 0.0f, 1.0f, 5.0f, 5.0f);
            progressRotationPrev(rightBackArm1, swimProgress, rad(90), rad(20), rad(-10), 5.0f);
            progressPositionPrev(rightBackArm1, swimProgress, 1.0f, 0.0f, 2.0f, 5.0f);
            progressRotationPrev(rightBackArm2, swimProgress, rad(90), rad(70), rad(15), 5.0f);
            progressPositionPrev(rightBackArm2, swimProgress, 0.0f, 1.0f, 5.0f, 5.0f);
            swing(leftFrontArm1, speed, degree * 0.25f, true, 0.0f, 0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightFrontArm1, speed, degree * 0.25f, true, 0.0f, 0.1f, limbSwing,
                    limbSwingAmount);
        } else {
            float f = 1.0f;
            if (state == EntityMimicOctopus.MimicState.CREEPER) {
                progressPositionPrev(body, swimProgress, 0.0f, -3.0f, -2.0f, 5.0f);
                progressPositionPrev(mantle, swimProgress, 0.0f, -2.0f, 1.0f, 5.0f);
                progressRotationPrev(mantle, swimProgress, rad(-60), 0.0f, 0.0f, 5.0f);
                f = 0.5f;
            }
            float degree = 1.6f;
            float speed = 0.5f;
            bob(body, speed, degree * 2.0f, false, limbSwing, limbSwingAmount);
            if (swimProgress > 0.0f) {
                if (state == EntityMimicOctopus.MimicState.PUFFERFISH) {
                    float f2 = 1.4f + 0.15f * Mth.sin(speed * limbSwing - 2.0f) * swimProgress
                            * 0.2f;
                    progressPositionPrev(mantle, swimProgress, 0.0f, 1.0f, 0.0f, 5.0f);
                    mantle.setScale(f2, f2, f2);
                } else {
                    float scale = 1.1f + 0.3f * f * Mth.sin(speed * limbSwing - 2.0f);
                    mantle.setScale((scale - 1.0f) * swimProgress * 0.05f + 1.0f,
                            (scale - 1.0f) * swimProgress * 0.05f + 1.0f,
                            (scale - 1.0f) * swimProgress * 0.2f + 1.0f);
                }
            }
            walk(rightEyeSpike, speed, degree * 0.2f, true, -2.0f, 0.1f, limbSwing,
                    limbSwingAmount);
            walk(leftEyeSpike, speed, degree * 0.2f, true, -2.0f, 0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftFrontArm1, speed, degree * 0.35f, true, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftFrontArm2, speed, degree * 0.35f, true, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftBackArm1, speed, degree * 0.35f, true, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftBackArm2, speed, degree * 0.35f, true, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightFrontArm1, speed, degree * 0.35f, false, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightFrontArm2, speed, degree * 0.35f, false, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightBackArm1, speed, degree * 0.35f, false, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightBackArm2, speed, degree * 0.35f, false, 0.0f, -0.1f, limbSwing,
                    limbSwingAmount);
        }
    }

    private void animateForMimicGround(EntityMimicOctopus.MimicState state,
                                       EntityMimicOctopus entity, float limbSwing,
                                       float limbSwingAmount, float ageInTicks,
                                       float groundProgress) {
        mantle.setScale(1.0f, 1.0f, 1.0f);
        if (state == null) {
            return;
        }
        limbSwingAmount = limbSwingAmount * groundProgress * 0.2f;
        float degree = 0.8f;
        float speed = 0.8f;
        if (state == EntityMimicOctopus.MimicState.CREEPER) {
            progressRotationPrev(body, groundProgress, 0.0f, rad(-180), 0.0f, 5.0f);
            progressRotationPrev(mantle, groundProgress, rad(-80), 0.0f, 0.0f, 5.0f);
            progressPositionPrev(mantle, groundProgress, 0.0f, -3.0f, -1.0f, 5.0f);
            progressPositionPrev(body, groundProgress, 0.0f, -13.0f, -2.0f, 5.0f);
            progressRotationPrev(leftFrontArm1, groundProgress, rad(-20), rad(55), rad(-20), 5.0f);
            progressPositionPrev(leftFrontArm1, groundProgress, -1.0f, 0.0f, 0.0f, 5.0f);
            progressRotationPrev(rightFrontArm1, groundProgress, rad(-20), rad(-55), rad(20), 5.0f);
            progressPositionPrev(rightFrontArm1, groundProgress, 1.0f, 0.0f, 0.0f, 5.0f);
            progressRotationPrev(leftFrontArm2, groundProgress, rad(-20), rad(73), rad(-20), 5.0f);
            progressPositionPrev(leftFrontArm2, groundProgress, 1.0f, 0.0f, -1.65f, 5.0f);
            progressRotationPrev(rightFrontArm2, groundProgress, rad(-20), rad(-73), rad(20), 5.0f);
            progressPositionPrev(rightFrontArm2, groundProgress, -1.0f, 0.0f, -1.65f, 5.0f);
            progressRotationPrev(leftBackArm1, groundProgress, rad(-20), rad(-78), rad(20), 5.0f);
            progressPositionPrev(leftBackArm1, groundProgress, -1.0f, 0.0f, 0.0f, 5.0f);
            progressRotationPrev(rightBackArm1, groundProgress, rad(-20), rad(78), rad(-20), 5.0f);
            progressPositionPrev(rightBackArm1, groundProgress, 1.0f, 0.0f, 0.0f, 5.0f);
            progressRotationPrev(leftBackArm2, groundProgress, rad(-20), rad(-51), rad(20), 5.0f);
            progressPositionPrev(leftBackArm2, groundProgress, 1.0f, 0.0f, -2.0f, 5.0f);
            progressRotationPrev(rightBackArm2, groundProgress, rad(-20), rad(51), rad(-20), 5.0f);
            progressPositionPrev(rightBackArm2, groundProgress, -1.0f, 0.0f, -2.0f, 5.0f);
            progressRotationPrev(creeperPivots1, groundProgress, rad(90), 0.0f, 0.0f, 5.0f);
            progressPositionPrev(creeperPivots1, groundProgress, 0.0f, -2.0f, -5.0f, 5.0f);
            progressRotationPrev(creeperPivots3, groundProgress, rad(90), 0.0f, 0.0f, 5.0f);
            progressPositionPrev(creeperPivots3, groundProgress, 0.0f, -2.0f, -5.0f, 5.0f);
            progressRotationPrev(creeperPivots2, groundProgress, rad(-90), 0.0f, 0.0f, 5.0f);
            progressPositionPrev(creeperPivots2, groundProgress, 0.0f, 3.0f, 2.0f, 5.0f);
            progressRotationPrev(creeperPivots4, groundProgress, rad(-90), 0.0f, 0.0f, 5.0f);
            progressPositionPrev(creeperPivots4, groundProgress, 0.0f, 3.0f, 2.0f, 5.0f);
            walk(creeperPivots1, speed, degree * 0.25f, true, 1.0f, 0.1f, limbSwing,
                    limbSwingAmount);
            walk(creeperPivots4, speed, degree * 0.25f, true, 1.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            walk(creeperPivots2, speed, degree * 0.25f, false, 1.0f, 0.1f, limbSwing,
                    limbSwingAmount);
            walk(creeperPivots3, speed, degree * 0.25f, false, 1.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            flap(mantle, speed, degree * 0.25f, true, 0.0f, 0.0f, limbSwing, limbSwingAmount);
        } else {
            float idleDegree = 0.02f;
            float idleSpeed = 0.05f;
            swing(leftFrontArm1, idleSpeed, idleDegree, true, 0.0f, -0.05f, ageInTicks,
                    groundProgress);
            swing(rightFrontArm1, idleSpeed, idleDegree, false, 0.0f, -0.05f, ageInTicks,
                    groundProgress);
            swing(leftFrontArm2, idleSpeed, idleDegree, true, -1.0f, -0.02f, ageInTicks,
                    groundProgress);
            swing(rightFrontArm2, idleSpeed, idleDegree, false, -1.0f, -0.02f, ageInTicks,
                    groundProgress);
            swing(leftBackArm1, idleSpeed, idleDegree, true, -2.0f, 0.02f, ageInTicks,
                    groundProgress);
            swing(rightBackArm1, idleSpeed, idleDegree, false, -2.0f, -0.02f, ageInTicks,
                    groundProgress);
            swing(leftBackArm2, idleSpeed, idleDegree, true, -3.0f, 0.05f, ageInTicks,
                    groundProgress);
            swing(rightBackArm2, idleSpeed, idleDegree, false, -3.0f, -0.05f, ageInTicks,
                    groundProgress);
            flap(leftEyeSpike, idleSpeed, idleDegree, false, -5.0f, 0.1f, ageInTicks,
                    groundProgress);
            flap(rightEyeSpike, idleSpeed, idleDegree, true, -5.0f, 0.1f, ageInTicks,
                    groundProgress);
            walk(mantle, speed, degree * 0.15f, true, 1.0f, 0.0f, limbSwing, limbSwingAmount);
            swing(mantle, speed, degree * 0.15f, true, 3.0f, 0.0f, limbSwing, limbSwingAmount);
            swing(body, speed, degree * 0.2f, true, -3.0f, 0.0f, limbSwing, limbSwingAmount);
            swing(leftFrontArm1, speed, degree * 0.3f, true, -1.0f, -0.3f, limbSwing,
                    limbSwingAmount);
            swing(leftFrontArm2, speed, degree * 0.3f, true, -2.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftBackArm1, speed, degree * 0.3f, true, -3.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(leftBackArm2, speed, degree * 0.3f, true, -4.0f, -0.2f, limbSwing,
                    limbSwingAmount);
            swing(rightFrontArm1, speed, degree * 0.3f, false, -1.0f, -0.3f, limbSwing,
                    limbSwingAmount);
            swing(rightFrontArm2, speed, degree * 0.3f, false, -2.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightBackArm1, speed, degree * 0.3f, false, -3.0f, -0.1f, limbSwing,
                    limbSwingAmount);
            swing(rightBackArm2, speed, degree * 0.3f, false, -4.0f, 0.2f, limbSwing,
                    limbSwingAmount);
            if (entity.hasGuardianLaser()) {
                progressRotationPrev(body, groundProgress, 0.0f, rad(180), 0.0f, 5.0f);
            }
        }
    }
}
