package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCosmaw;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelCosmaw} on the server: the same part tree, the idle and walk cycles,
 * the mouth opening, the bite and clutch poses and the eyes that follow the head.
 */
final class CosmawModel extends MobModel<EntityCosmaw> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6.5f, -7, -20, 13, 14, 32, 0, 0)),
            "leftArm", List.of(
                    MobGeometry.box(-1, 0, -0.8f, 2, 4, 3, 17, 47),
                    MobGeometry.box(0, 2, 1.2f, 0, 4, 3, 0, 13)),
            "rightArm", List.of(
                    MobGeometry.box(-1, 0, -0.8f, 2, 4, 3, 17, 47, true),
                    MobGeometry.box(0, 2, 1.2f, 0, 4, 3, 0, 13, true)),
            "leftFin", List.of(MobGeometry.box(0, 0, -5, 9, 0, 27, 33, 47)),
            "rightFin", List.of(MobGeometry.box(-9, 0, -5, 9, 0, 27, 33, 47, true)),
            "mouthArm1", List.of(MobGeometry.box(-2, -1, -20, 4, 4, 22, 65, 75)),
            "mouthArm2", List.of(MobGeometry.box(-2, -4, -17, 4, 4, 17, -0.1f, 79, 32, false)),
            "topJaw", List.of(MobGeometry.box(-2.5f, -3, -7, 5, 3, 8, 0, 13)),
            "lowerJaw", List.of(MobGeometry.box(-3, 0, -9, 6, 3, 9, 0, 0)),
            "eyesBase", List.of(MobGeometry.box(-11, -1, -1, 23, 2, 2, 3, 69)),
            "leftEye", List.of(MobGeometry.box(-1, -3, -3, 2, 6, 6, 0, 47)),
            "rightEye", List.of(MobGeometry.box(-1, -3, -4, 2, 6, 6, 0, 47, true)),
            "tail", List.of(MobGeometry.box(-4.5f, -5, 0, 9, 11, 20, 59, 0)),
            "leftLeg", List.of(
                    MobGeometry.box(-1, 0, -0.8f, 2, 4, 3, 19, 13),
                    MobGeometry.box(0, 2, 1.2f, 0, 4, 3, 0, 0)),
            "rightLeg", List.of(
                    MobGeometry.box(-1, 0, -0.8f, 2, 4, 3, 19, 13, true),
                    MobGeometry.box(0, 2, 1.2f, 0, 4, 3, 0, 0, true)),
            "tailFin", List.of(MobGeometry.box(0, -10, -3, 0, 19, 32, 0, 47))
    ));

    final Part root;
    final Part body;
    final Part leftArm;
    final Part rightArm;
    final Part leftFin;
    final Part rightFin;
    final Part mouthArm1;
    final Part mouthArm2;
    final Part topJaw;
    final Part lowerJaw;
    final Part eyesBase;
    final Part leftEye;
    final Part rightEye;
    final Part tail;
    final Part leftLeg;
    final Part rightLeg;
    final Part tailFin;

    CosmawModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -10.0f, 0.0f));
        this.leftArm = this.body.add(new Part("leftArm", 5.0f, 7.0f, -12.2f));
        this.rightArm = this.body.add(new Part("rightArm", -5.0f, 7.0f, -12.2f));
        this.leftFin = this.body.add(new Part("leftFin", 4.5f, -6.0f, 0.0f));
        this.rightFin = this.body.add(new Part("rightFin", -4.5f, -6.0f, 0.0f));
        this.mouthArm1 = this.body.add(new Part("mouthArm1", 0.0f, -3.0f, -20.0f)
                .rotation(1.0908f, 0.0f, 0.0f));
        this.mouthArm2 = this.mouthArm1.add(new Part("mouthArm2", 0.0f, 3.0f, -20.0f)
                .rotation(-1.0472f, 0.0f, 0.0f));
        Part mouth = this.mouthArm2.add(new Part(null, 0.0f, -1.4f, -16.7f));
        this.topJaw = mouth.add(new Part("topJaw", 0.0f, 0.0f, -1.0f));
        this.lowerJaw = mouth.add(new Part("lowerJaw", 0.0f, -1.0f, 0.3f));
        this.eyesBase = this.body.add(new Part("eyesBase", 0.0f, -7.0f, -11.0f));
        this.leftEye = this.eyesBase.add(new Part("leftEye", 13.0f, 0.0f, 0.0f));
        this.rightEye = this.eyesBase.add(new Part("rightEye", -12.0f, 0.0f, 1.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.8f, 11.6f));
        this.leftLeg = this.tail.add(new Part("leftLeg", 3.0f, 5.8f, 3.2f));
        this.rightLeg = this.tail.add(new Part("rightLeg", -3.0f, 5.8f, 3.2f));
        this.tailFin = this.tail.add(new Part("tailFin", 0.0f, 1.0f, 7.0f));
        this.init(this.root);
    }

    void setupAnim(EntityCosmaw entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float partialTick = ageInTicks - entity.tickCount;
        float clutchProgress = entity.prevClutchProgress
                + (entity.clutchProgress - entity.prevClutchProgress) * partialTick;
        float biteProgress = entity.prevBiteProgress
                + (entity.biteProgress - entity.prevBiteProgress) * partialTick;
        float openProgress = Math.max(Math.max(entity.prevOpenProgress
                + (entity.openProgress - entity.prevOpenProgress) * partialTick, clutchProgress),
                biteProgress);
        float cosmawPitch = (float) (Math.toRadians(entity.getClampedCosmawPitch(partialTick))
                * (5f - clutchProgress) * 0.2f);
        float cosmawPitchPos = (entity.getClampedCosmawPitch(partialTick) / 90f)
                * (5f - clutchProgress) * 0.2f;
        this.body.xRot += cosmawPitch;
        this.eyesBase.xRot -= cosmawPitch;
        this.mouthArm1.xRot -= cosmawPitch * 0.2f;
        this.mouthArm2.xRot -= cosmawPitch * 1.7f;
        this.lowerJaw.xRot -= cosmawPitch * 0.3f;
        this.topJaw.xRot -= cosmawPitch * 0.3f;
        if (cosmawPitchPos > 0) {
            this.mouthArm2.y -= Math.min(cosmawPitchPos * 6, 3f);
        } else {
            this.mouthArm2.z -= cosmawPitchPos * 3;
            this.mouthArm2.y += cosmawPitchPos;
        }
        this.walk(this.body, idleSpeed, idleDegree * 0.1f, false, -1f, 0.05f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed, idleDegree * -0.15f, true, -1f, 0.05f, ageInTicks, 1);
        this.swing(this.leftFin, idleSpeed, idleDegree * 0.22f, false, -2f, 0.05f, ageInTicks, 1);
        this.swing(this.rightFin, idleSpeed, idleDegree * 0.22f, true, -2f, 0.05f, ageInTicks, 1);
        this.walk(this.eyesBase, idleSpeed, idleDegree * 0.1f, true, -1f, 0.05f, ageInTicks, 1);
        this.walk(this.lowerJaw, idleSpeed, idleDegree * 0.2f, true, 1f, -0.05f, ageInTicks, 1);
        this.walk(this.topJaw, idleSpeed, idleDegree * 0.2f, true, 1f, 0.05f, ageInTicks, 1);
        this.walk(this.mouthArm1, idleSpeed, idleDegree * 0.4f, false, 2f, 0.05f, ageInTicks, 1);
        this.walk(this.mouthArm2, idleSpeed, idleDegree * 0.6f, true, 2f, 0.05f, ageInTicks, 1);
        this.bob(this.body, idleSpeed * 2f, idleDegree * 4f, false, ageInTicks, 1);
        this.walk(this.leftArm, idleSpeed, idleDegree * 0.3f, false, -2f, -0.05f, ageInTicks, 1);
        this.walk(this.rightArm, idleSpeed, idleDegree * 0.3f, false, -2f, -0.05f, ageInTicks, 1);
        this.walk(this.leftLeg, idleSpeed, idleDegree * 0.3f, false, -3f, -0.05f, ageInTicks, 1);
        this.walk(this.rightLeg, idleSpeed, idleDegree * 0.3f, false, -3f, -0.05f, ageInTicks, 1);
        this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, -1f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tailFin, walkSpeed, walkDegree * 0.25f, false, -1f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.leftFin, walkSpeed, walkDegree * 0.7f, false, -2f, 0.05f, limbSwing,
                limbSwingAmount);
        this.flap(this.rightFin, walkSpeed, walkDegree * 0.7f, true, -2f, 0.05f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftArm, walkSpeed, walkDegree * 0.3f, false, -2f, -0.05f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightArm, walkSpeed, walkDegree * 0.3f, false, -2f, -0.05f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 4f, false, limbSwing, limbSwingAmount);
        this.progressRotationPrev(this.topJaw, openProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.lowerJaw, openProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.body, clutchProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.eyesBase, clutchProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.mouthArm1, clutchProgress, rad(-5), 0, 0, 5f);
        this.progressRotationPrev(this.mouthArm2, clutchProgress, rad(120), 0, 0, 5f);
        this.progressPositionPrev(this.mouthArm2, clutchProgress, 0, -2, 3, 5f);
        this.progressPositionPrev(this.body, clutchProgress, 0, -10, 33, 5f);
        this.progressPositionPrev(this.body, biteProgress, 0, 0, 20, 5f);
        this.progressRotationPrev(this.mouthArm1, biteProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.mouthArm2, biteProgress, rad(50), 0, 0, 5f);
        this.progressRotationPrev(this.leftArm, biteProgress, rad(10), 0, rad(-30), 5f);
        this.progressRotationPrev(this.rightArm, biteProgress, rad(10), 0, rad(30), 5f);
        float eyeYaw = Mth.clamp(netHeadYaw, -40, 40) / 57.295776f;
        this.eyesBase.yRot += eyeYaw * 0.35f;
    }
}
