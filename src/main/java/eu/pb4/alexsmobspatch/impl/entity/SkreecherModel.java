package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkreecher;

import java.util.List;

/**
 * The mod's {@code ModelSkreecher} on the server: the same part tree, the clinging and ceiling
 * pose, the clapping legs and the walk.
 */
final class SkreecherModel extends MobModel<EntitySkreecher> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3, -5, -1.5f, 6, 6, 3, 0, 26)),
            "head", List.of(MobGeometry.box(-5, -7, -4.2f, 10, 7, 5, -0.1f, 0, 13, false)),
            "upperJaw", List.of(MobGeometry.box(-6, 0, -4.8f, 12, 7, 5, 0, 0)),
            "leftEye", List.of(MobGeometry.box(-2, -2, -3, 4, 4, 4, 34, 16)),
            "rightEye", List.of(MobGeometry.box(-2, -2, -3, 4, 4, 4, 34, 16, true)),
            "leftLeg", List.of(MobGeometry.box(0, -1, -5, 0, 6, 7, 27, 25)),
            "leftFoot", List.of(MobGeometry.box(-1, 0, -4, 1, 6, 6, 1, 48)),
            "rightLeg", List.of(MobGeometry.box(0, -1, -5, 0, 6, 7, 27, 25, true)),
            "rightFoot", List.of(MobGeometry.box(-1, 0, -4, 1, 6, 6, 1, 48, true)),
            "leftArm", List.of(MobGeometry.box(-1, -1, -1, 2, 16, 2, 17, 34)),
            "leftHand", List.of(MobGeometry.box(-4, -0.1f, -2, 8, 3, 4, 31, 9)),
            "rightArm", List.of(MobGeometry.box(-1, -1, -1, 2, 16, 2, 17, 34, true)),
            "rightHand", List.of(MobGeometry.box(-4, -0.1f, -2, 8, 3, 4, 31, 9, true))
    ));

    final Part root;
    final Part body;
    final Part head;
    final Part upperJaw;
    final Part leftEye;
    final Part rightEye;
    final Part leftLeg;
    final Part leftFoot;
    final Part rightLeg;
    final Part rightFoot;
    final Part leftArm;
    final Part leftArmPivot;
    final Part leftHand;
    final Part rightArm;
    final Part rightArmPivot;
    final Part rightHand;

    SkreecherModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -14.0f, 0.0f)
                .rotation(-0.3927f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -5.0f, -1.0f)
                .rotation(0.5236f, 0.0f, 0.0f));
        this.upperJaw = this.head.add(new Part("upperJaw", 0.0f, -7.0f, 0.8f));
        this.leftEye = this.upperJaw.add(new Part("leftEye", 3.0f, 1.6f, -3.8f));
        this.rightEye = this.upperJaw.add(new Part("rightEye", -3.0f, 1.6f, -3.8f));
        this.leftLeg = this.body.add(new Part("leftLeg", 2.0f, 2.0f, 0.0f)
                .rotation(0.0f, -0.3054f, 0.0f));
        this.leftFoot = this.leftLeg.add(new Part("leftFoot", 0.0f, 2.0f, -4.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -2.0f, 2.0f, 0.0f)
                .rotation(0.0f, 0.3054f, 0.0f));
        this.rightFoot = this.rightLeg.add(new Part("rightFoot", 0.0f, 2.0f, -4.0f));
        this.leftArmPivot = this.body.add(new Part(null, 4.0f, -3.0f, 0.0f));
        this.leftArm = this.leftArmPivot.add(new Part("leftArm", 0.0f, 0.0f, 0.0f)
                .rotation(1.5708f, -1.1781f, -1.5708f));
        this.leftHand = this.leftArm.add(new Part("leftHand", 0.0f, 15.0f, 0.0f));
        this.rightArmPivot = this.body.add(new Part(null, -4.0f, -3.0f, 0.0f));
        this.rightArm = this.rightArmPivot.add(new Part("rightArm", 0.0f, 0.0f, 0.0f)
                .rotation(1.5708f, 1.1781f, 1.5708f));
        this.rightHand = this.rightArm.add(new Part("rightHand", 0.0f, 15.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntitySkreecher entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float clingProgress = entity.prevClingProgress
                + (entity.clingProgress - entity.prevClingProgress) * partialTick;
        float groundProgress = 5f - clingProgress;
        float clapProgress = entity.prevClapProgress
                + (entity.clapProgress - entity.prevClapProgress) * partialTick;
        float distanceToCeiling = entity.prevDistanceToCeiling
                + (entity.getDistanceToCeiling() - entity.prevDistanceToCeiling) * partialTick;
        float armScale = 0.3f + distanceToCeiling * clingProgress * 0.2f
                + 0.7f * groundProgress * 0.2f;
        float armDegree = (5f - distanceToCeiling) * 0.2f;
        float walkSpeed = 1f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float groundSpeed = groundProgress * 0.2f;
        float feetStill = (5f - clapProgress) * 0.2f;
        float clingSpeed = clingProgress * 0.2f;
        this.rightArm.setShouldScaleChildren(true);
        this.rightArm.setScale(1.0f, armScale, 1.0f);
        this.leftArm.setShouldScaleChildren(true);
        this.leftArm.setScale(1.0f, armScale, 1.0f);
        this.progressRotationPrev(this.rightArmPivot, clingProgress, rad(-210), 0, 0, 5f);
        this.progressRotationPrev(this.leftArmPivot, clingProgress, rad(-210), 0, 0, 5f);
        this.progressRotationPrev(this.body, clingProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.head, clingProgress, rad(-30), 0, 0, 5f);
        this.progressPositionPrev(this.body, clingProgress, 0, 8.5f, 0, 5f);
        this.progressPositionPrev(this.rightArmPivot, clingProgress, 0, -1f, 0, 5f);
        this.progressPositionPrev(this.leftArmPivot, clingProgress, 0, -1f, 0, 5f);
        this.progressPositionPrev(this.head, clingProgress, 0, 3f, 0f, 5f);
        this.progressRotationPrev(this.rightLeg, clapProgress, rad(-10), rad(-25), 0, 5f);
        this.progressRotationPrev(this.leftLeg, clapProgress, rad(-10), rad(25), 0, 5f);
        this.walk(this.body, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1f);
        this.walk(this.rightLeg, idleSpeed, idleDegree, false, -1f, 0f, ageInTicks, feetStill);
        this.walk(this.leftLeg, idleSpeed, idleDegree, false, -1f, 0f, ageInTicks, feetStill);
        this.walk(this.leftArmPivot, idleSpeed, idleDegree, true, 0f, 0f, ageInTicks, 1f);
        this.walk(this.rightArmPivot, idleSpeed, idleDegree, true, 0f, 0f, ageInTicks, 1f);
        this.bob(this.head, idleSpeed, -idleDegree * 2f, false, limbSwing, 1f);
        this.walk(this.body, walkSpeed, walkDegree, false, 0f, 0.3f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.walk(this.head, walkSpeed, walkDegree * 0.5f, true, 0.3f, 0.3f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.swing(this.leftArm, walkSpeed, walkDegree, true, 0f, 0f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.swing(this.rightArm, walkSpeed, walkDegree, false, 0f, 0f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.walk(this.rightLeg, walkSpeed, walkDegree, false, 1f, 0.3f, limbSwing,
                limbSwingAmount * groundSpeed * feetStill);
        this.walk(this.leftLeg, walkSpeed, walkDegree, false, 1f, 0.3f, limbSwing,
                limbSwingAmount * groundSpeed * feetStill);
        this.swing(this.leftArm, walkSpeed, walkDegree, false, -2f, -0.2f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.swing(this.rightArm, walkSpeed, walkDegree, false, -2f, 0.2f, limbSwing,
                limbSwingAmount * groundSpeed);
        this.swing(this.leftArm, walkSpeed, armDegree * walkDegree, false, 0f, 0f, limbSwing,
                limbSwingAmount * clingSpeed);
        this.swing(this.rightArm, walkSpeed, armDegree * walkDegree, false, 0f, 0f, limbSwing,
                limbSwingAmount * clingSpeed);
        this.walk(this.leftArm, walkSpeed, armDegree * walkDegree * 0.2f, true, 1f, 0f,
                limbSwing, limbSwingAmount * clingSpeed);
        this.walk(this.rightArm, walkSpeed, armDegree * walkDegree * 0.2f, false, 1f, 0f,
                limbSwing, limbSwingAmount * clingSpeed);
        this.walk(this.rightLeg, walkSpeed, walkDegree, false, 2f, 0.4f, limbSwing,
                limbSwingAmount * clingSpeed * feetStill);
        this.walk(this.leftLeg, walkSpeed, walkDegree, true, 2f, -0.4f, limbSwing,
                limbSwingAmount * clingSpeed * feetStill);
        this.swing(this.body, walkSpeed, walkDegree * 0.2f, false, 0f, 0f, limbSwing,
                limbSwingAmount * clingSpeed);
        this.swing(this.head, walkSpeed, walkDegree * 0.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount * clingSpeed);
        this.swing(this.head, 10f, 0.05f, false, 0f, 0f, ageInTicks, clapProgress * 0.2f);
        this.flap(this.leftLeg, 0.8f, 0.5f, false, 0f, -0.45f, ageInTicks, clapProgress * 0.2f);
        this.flap(this.rightLeg, 0.8f, 0.5f, true, 0f, -0.45f, ageInTicks, clapProgress * 0.2f);
        this.swing(this.leftLeg, 0.8f, 0.35f, false, 0f, -0.15f, ageInTicks, clapProgress * 0.2f);
        this.swing(this.rightLeg, 0.8f, 0.35f, true, 0f, -0.15f, ageInTicks, clapProgress * 0.2f);
        this.bob(this.body, idleSpeed * 3f, -idleDegree * 5f, false, ageInTicks, clingSpeed);
        this.bob(this.rightArmPivot, idleSpeed * 3f, idleDegree * 8f, false, ageInTicks,
                clingSpeed);
        this.bob(this.leftArmPivot, idleSpeed * 3f, idleDegree * 8f, false, ageInTicks,
                clingSpeed);
        this.faceTarget(netHeadYaw, headPitch, 1f, this.head);
    }
}
