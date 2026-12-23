package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityManedWolf;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelManedWolf} on the server: the same long-legged wolf with its ear pivots,
 * run and dance poses and stink shake.
 */
final class ManedWolfModel extends MobModel<EntityManedWolf> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-3, -4, -10, 6, 8, 17, 0, 0),
                    MobGeometry.box(-3.5f, -4.4f, -10.1f, 7, 5, 8, 0, 26)),
            "neck", List.of(
                    MobGeometry.box(-2.5f, -3, -6, 5, 5, 7, 30, 0),
                    MobGeometry.box(-1.5f, -6, -5, 3, 3, 6, 42, 39)),
            "head", List.of(
                    MobGeometry.box(-3, -2, -4, 6, 5, 5, 0, 40),
                    MobGeometry.box(-1.5f, 0, -8, 3, 3, 4, 44, 22)),
            "left_ear", List.of(MobGeometry.box(-1, -5, -0.4f, 3, 6, 1, 47, 13)),
            "right_ear", List.of(MobGeometry.box(-2, -5, -0.4f, 3, 6, 1, 47, 13, true)),
            "tail", List.of(MobGeometry.box(-2, -1, -1, 4, 14, 4, 31, 26)),
            "left_arm", List.of(MobGeometry.box(-1, -1, -1, 2, 13, 2, 0, 0)),
            "right_arm", List.of(MobGeometry.box(-1, -1, -1, 2, 13, 2, 0, 0, true)),
            "left_leg", List.of(MobGeometry.box(-0.8f, -2, -0.9f, 2, 16, 3, 23, 42)),
            "right_leg", List.of(MobGeometry.box(-1.2f, -2, -0.9f, 2, 16, 3, 23, 42, true))
    ));

    final Part body;
    final Part neck;
    final Part headPivot;
    final Part head;
    final Part leftEarPivot;
    final Part rightEarPivot;
    final Part leftEar;
    final Part rightEar;
    final Part tail;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;

    ManedWolfModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -17.0f, 2.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, -1.0f, -9.0f))
                .rotation(-0.6545f, 0.0f, 0.0f);
        this.headPivot = this.neck.add(new Part(null, 0.0f, -0.8f, -6.0f))
                .rotation(0.6545f, 0.0f, 0.0f);
        this.head = this.headPivot.add(new Part("head", 0.0f, 0.0f, 0.0f));
        this.leftEarPivot = this.head.add(new Part(null, 2.0f, -2.0f, -1.6f));
        this.rightEarPivot = this.head.add(new Part(null, -2.0f, -2.0f, -1.6f));
        this.leftEar = this.leftEarPivot.add(new Part("left_ear", 0.0f, 0.0f, 0.0f))
                .rotation(-0.0479f, -0.2129f, 0.2233f);
        this.rightEar = this.rightEarPivot.add(new Part("right_ear", 0.0f, 0.0f, 0.0f))
                .rotation(-0.0479f, 0.2129f, -0.2233f);
        this.tail = this.body.add(new Part("tail", 0.0f, -2.0f, 7.0f));
        this.leftArm = this.body.add(new Part("left_arm", 1.8f, 5.0f, -8.0f));
        this.rightArm = this.body.add(new Part("right_arm", -1.8f, 5.0f, -8.0f));
        this.leftLeg = this.body.add(new Part("left_leg", 2.0f, 3.0f, 5.0f));
        this.rightLeg = this.body.add(new Part("right_leg", -2.0f, 3.0f, 5.0f));
        this.init(root);
    }

    void setupAnim(EntityManedWolf entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = 0.5f;
        float walkDegree = 0.8f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float shakeSpeed = 0.9f;
        float shakeDegree = 0.4f;
        float partialTick = ageInTicks - entity.tickCount;
        float runProgress = 5f * 2f * Math.min(limbSwingAmount, 0.5f);
        float danceProgress = entity.prevDanceProgress
                + (entity.danceProgress - entity.prevDanceProgress) * partialTick;
        float shakeProgress = entity.prevShakeProgress
                + (entity.shakeProgress - entity.prevShakeProgress) * partialTick;
        float earPitch = entity.prevEarPitch
                + (entity.getEarPitch() - entity.prevEarPitch) * partialTick;
        float earYaw = entity.prevEarYaw + (entity.getEarYaw() - entity.prevEarYaw) * partialTick;
        this.leftEarPivot.rotateX(earPitch * Mth.DEG_TO_RAD);
        this.leftEarPivot.rotateY(earYaw * Mth.DEG_TO_RAD);
        this.rightEarPivot.rotateX(earPitch * Mth.DEG_TO_RAD);
        this.rightEarPivot.rotateY(-earYaw * Mth.DEG_TO_RAD);
        this.head.rotateY(netHeadYaw * 0.5f * Mth.DEG_TO_RAD);

        this.progressRotationPrev(this.tail, runProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.neck, runProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.head, runProgress, rad(-40), 0, 0, 5f);

        this.progressRotationPrev(this.body, danceProgress, rad(-40), 0, 0, 5f);
        this.progressRotationPrev(this.leftArm, danceProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.rightArm, danceProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, danceProgress, rad(-30), 0, rad(-15), 5f);
        this.progressRotationPrev(this.rightLeg, danceProgress, rad(-30), 0, rad(15), 5f);
        this.progressRotationPrev(this.head, danceProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, danceProgress, rad(20), rad(20), 0, 5f);
        this.progressPositionPrev(this.body, danceProgress, 0, 6, 0, 5f);
        this.progressPositionPrev(this.leftArm, danceProgress, 0, -2, 1, 5f);
        this.progressPositionPrev(this.rightArm, danceProgress, 0, -2, 1, 5f);
        this.progressRotationPrev(this.neck, shakeProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.head, shakeProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.tail, shakeProgress, rad(20), 0, 0, 5f);
        this.swing(this.body, 0.25f, 0.5f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.body, 0.5f, 0.3f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.leftLeg, 0.5f, -0.3f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.rightLeg, 0.5f, -0.3f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.leftArm, 0.5f, -0.6f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.rightArm, 0.5f, -0.6f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.walk(this.neck, 0.5f, 0.3f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.flap(this.neck, 0.25f, 0.9f, false, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.swing(this.head, 0.25f, 0.9f, true, 0f, 0, ageInTicks, danceProgress * 0.2f);
        this.flap(this.tail, 0.25f, 0.9f, true, 1, 0, ageInTicks, danceProgress * 0.2f);
        float f1 = 0.2f * danceProgress
                * (float) (-Math.abs(Math.sin(ageInTicks * 0.5f * 0.5f) * 8f));
        float f2 = 0.2f * danceProgress * 6f * Mth.cos(ageInTicks * 0.5f)
                * 0.3f * (danceProgress * 0.2f);
        this.body.y += f1;
        this.body.z -= f2;
        this.rightLeg.y += 0.25f * f2;
        this.leftLeg.y += 0.25f * f2;
        this.rightLeg.rotateX((float) -Math.toRadians(f1 * 5));
        this.leftLeg.rotateX((float) -Math.toRadians(f1 * 5));
        this.rightArm.y += f2;
        this.leftArm.y += f2;
        this.rightArm.z -= -f2 + 0.25f * f1;
        this.leftArm.z -= -f2 + 0.25f * f1;
        this.flap(this.tail, idleSpeed, idleDegree * 0.2f, false, 1f, 0, ageInTicks, 1);
        this.walk(this.head, idleSpeed, idleDegree * 0.2f, true, 2f, 0, ageInTicks, 1);
        this.walk(this.neck, idleSpeed, idleDegree * 0.2f, false, 2f, 0, ageInTicks, 1);
        this.walk(this.rightLeg, walkSpeed, walkDegree * 1.1f, true, -1f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftLeg, walkSpeed, walkDegree * 1.1f, false, -1f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree, true, limbSwing, limbSwingAmount);
        this.walk(this.rightArm, walkSpeed, walkDegree * -1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.rightArm, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.bob(this.leftArm, -walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.leftArm, walkSpeed, walkDegree * -1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.neck, walkSpeed, walkDegree * 0.2f, false, -1f, 0, limbSwing,
                limbSwingAmount);
        this.walk(this.head, walkSpeed, walkDegree * 0.2f, true, -1f, 0, limbSwing,
                limbSwingAmount);
        if (danceProgress <= 0) {
            this.faceTarget(netHeadYaw, headPitch, 1.0f, this.neck, this.head);
        }

        this.flap(this.body, shakeSpeed, shakeDegree, false, 0f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.neck, shakeSpeed, shakeDegree, false, 1f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.head, shakeSpeed, shakeDegree, true, 2f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.tail, shakeSpeed, shakeDegree, true, 2f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.swing(this.body, shakeSpeed, shakeDegree * 0.5f, false, 1f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.leftLeg, shakeSpeed, shakeDegree, true, 0f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.rightLeg, shakeSpeed, shakeDegree, true, 0f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.leftArm, shakeSpeed, shakeDegree, true, 0f, 0f, ageInTicks,
                shakeProgress * 0.2f);
        this.flap(this.rightArm, shakeSpeed, shakeDegree, true, 0f, 0f, ageInTicks,
                shakeProgress * 0.2f);
    }
}
