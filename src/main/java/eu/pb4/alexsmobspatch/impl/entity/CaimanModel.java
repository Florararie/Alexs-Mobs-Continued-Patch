package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCaiman;

import java.util.List;

/**
 * The mod's {@code ModelCaiman} on the server: the sixteen-part caiman with its swim, grab,
 * bellow, sit and walk poses.
 */
final class CaimanModel extends MobModel<EntityCaiman> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -3, -8, 8, 6, 16, 0, 0)),
            "leftLeg", List.of(MobGeometry.box(-1, -1, -4, 3, 4, 5, 56, 13)),
            "leftFoot", List.of(MobGeometry.box(-2, -0.01f, -4, 5, 0, 5, 26, 55)),
            "rightLeg", List.of(MobGeometry.box(-2, -1, -4, 3, 4, 5, 56, 13, true)),
            "rightFoot", List.of(MobGeometry.box(-3, -0.01f, -4, 5, 0, 5, 26, 55, true)),
            "leftArm", List.of(MobGeometry.box(-1.2f, -1.2f, -1.5f, 3, 5, 3, 0, 0)),
            "leftHand", List.of(MobGeometry.box(-2.5f, -0.01f, -4, 5, 0, 5, 55, 39)),
            "rightArm", List.of(MobGeometry.box(-1.8f, -1.2f, -1.5f, 3, 5, 3, 0, 0, true)),
            "rightHand", List.of(MobGeometry.box(-2.5f, -0.01f, -4, 5, 0, 5, 55, 39, true)),
            "tail1", List.of(
                    MobGeometry.box(-3, -2, 1, 6, 5, 11, 0, 23),
                    MobGeometry.box(-2, -3, 7, 4, 1, 5, 24, 23),
                    MobGeometry.box(-4, -2, 1, 8, 0, 6, 50, 28)),
            "tail2", List.of(
                    MobGeometry.box(-1.5f, -2, 0, 3, 4, 10, 39, 13),
                    MobGeometry.box(-1.5f, -4, 0, 3, 2, 10, 43, 45)),
            "tail3", List.of(MobGeometry.box(0, -3, 0, 0, 5, 10, 15, 55)),
            "head", List.of(
                    MobGeometry.box(-3.5f, -5, -3, 7, 7, 5, 0, 52),
                    MobGeometry.box(-2.5f, -6, -3, 5, 1, 3, 58, 0)),
            "bottomJaw", List.of(
                    MobGeometry.box(-3, 0, -10, 6, 2, 9, 0, 40),
                    MobGeometry.box(-3, -1, -10, 6, 1, 9, 22, 44)),
            "topJaw", List.of(
                    MobGeometry.box(-3.5f, -1, -10, 7, 2, 10, 33, 0),
                    MobGeometry.box(-3.5f, 1, -10, 7, 3, 10, 25, 30))
    ));

    final Part body;
    final Part leftLeg;
    final Part leftFoot;
    final Part rightLeg;
    final Part rightFoot;
    final Part leftArm;
    final Part leftHand;
    final Part rightArm;
    final Part rightHand;
    final Part tail1;
    final Part tail2;
    final Part tail3;
    final Part head;
    final Part bottomJaw;
    final Part topJaw;

    CaimanModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -4.0f, 0.0f));
        this.leftLeg = this.body.add(new Part("leftLeg", 4.0f, 1.0f, 6.0f));
        this.leftFoot = this.leftLeg.add(new Part("leftFoot", 1.0f, 3.0f, -3.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -4.0f, 1.0f, 6.0f));
        this.rightFoot = this.rightLeg.add(new Part("rightFoot", -1.0f, 3.0f, -3.0f));
        this.leftArm = this.body.add(new Part("leftArm", 4.2f, 0.2f, -5.5f));
        this.leftHand = this.leftArm.add(new Part("leftHand", 0.3f, 3.8f, -0.5f));
        this.rightArm = this.body.add(new Part("rightArm", -4.2f, 0.2f, -5.5f));
        this.rightHand = this.rightArm.add(new Part("rightHand", -0.3f, 3.8f, -0.5f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, 0.0f, 7.0f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 1.0f, 12.0f));
        this.tail3 = this.tail2.add(new Part("tail3", 0.0f, 0.0f, 10.0f));
        this.head = this.body.add(new Part("head", 0.0f, 0.0f, -10.0f));
        this.bottomJaw = this.head.add(new Part("bottomJaw", 0.0f, -3.0f, -2.0f));
        this.topJaw = this.head.add(new Part("topJaw", 0.0f, -4.0f, -3.0f));
        this.init(root);
    }

    void setupAnim(EntityCaiman entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.05f;
        float idleDegree = 0.1f;
        float walkSpeed = 1f;
        float walkDegree = 1f;
        float swimSpeed = 0.65f;
        float swimDegree = 0.65f;
        float partialTick = ageInTicks - entity.tickCount;
        float swimProgress = (entity.prevSwimProgress
                + (entity.swimProgress - entity.prevSwimProgress) * partialTick) * 0.2f;
        float grabProgress = entity.prevHoldProgress
                + (entity.holdProgress - entity.prevHoldProgress) * partialTick;
        float vibrateProgress = (entity.prevVibrateProgress
                + (entity.vibrateProgress - entity.prevVibrateProgress) * partialTick) * 0.2f;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float walkAmount = (1f - swimProgress) * limbSwingAmount;
        float swimAmount = swimProgress * limbSwingAmount;
        this.progressRotationPrev(this.rightArm, swimProgress, rad(75), 0, rad(60), 1f);
        this.progressRotationPrev(this.leftArm, swimProgress, rad(75), 0, rad(-60), 1f);
        this.progressRotationPrev(this.rightLeg, swimProgress, rad(75), 0, rad(60), 1f);
        this.progressRotationPrev(this.leftLeg, swimProgress, rad(75), 0, rad(-60), 1f);
        this.progressPositionPrev(this.head, swimAmount, 0, 2, 0, 1f);
        this.progressPositionPrev(this.head, entity.holdProgress, 0, 0, 2, 5f);
        this.progressPositionPrev(this.bottomJaw, grabProgress, 0, 1, 0, 5f);
        this.progressRotationPrev(this.topJaw, grabProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.bottomJaw, grabProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(10), rad(-20), 0, 5f);
        this.progressRotationPrev(this.body, sitProgress, 0, rad(10), 0, 5f);
        this.progressPositionPrev(this.tail1, sitProgress, -1, 0, -1, 5f);
        this.progressRotationPrev(this.tail1, sitProgress, 0, rad(40), 0, 5f);
        this.progressRotationPrev(this.tail2, sitProgress, 0, rad(40), 0, 5f);
        this.progressRotationPrev(this.tail3, sitProgress, 0, rad(50), 0, 5f);
        this.bob(this.head, idleSpeed, idleDegree * 5, false, ageInTicks, 1);
        this.bob(this.body, 20, 0.5f, false, ageInTicks, vibrateProgress);
        this.swing(this.body, 20, 0.04f, false, 3f, 0f, ageInTicks, vibrateProgress);
        this.swing(this.head, 0.5f, 0.4f, true, 2, 0f, ageInTicks, grabProgress * 0.2f);
        this.swing(this.body, 0.5f, 0.4f, false, 2, 0f, ageInTicks, grabProgress * 0.2f);
        this.swing(this.tail1, 0.5f, 0.4f, false, 4, 0f, ageInTicks, grabProgress * 0.2f);
        this.swing(this.tail2, 0.5f, 0.4f, false, 3, 0f, ageInTicks, grabProgress * 0.2f);
        this.head.x += walkValue(ageInTicks, grabProgress * 0.2f, 0.5f, 2f, 2, false);
        this.swing(this.tail1, idleSpeed, idleDegree, false, 3f, 0f, ageInTicks, 1);
        this.swing(this.tail2, idleSpeed, idleDegree, false, 2f, 0f, ageInTicks, 1);
        this.swing(this.tail3, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1);
        this.flap(this.body, walkSpeed, walkDegree * 0.1f, true, 1f, 0f, limbSwing, walkAmount);
        this.flap(this.head, walkSpeed, walkDegree * 0.1f, false, 1f, 0f, limbSwing, walkAmount);
        this.flap(this.leftLeg, walkSpeed, walkDegree * 0.1f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.flap(this.rightLeg, walkSpeed, walkDegree * 0.1f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.flap(this.leftArm, walkSpeed, walkDegree * 0.1f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.flap(this.rightArm, walkSpeed, walkDegree * 0.1f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.flap(this.tail1, walkSpeed, walkDegree * 0.1f, true, -1f, 0f, limbSwing, walkAmount);
        this.swing(this.tail1, walkSpeed, walkDegree * 0.3f, false, 0f, 0f, limbSwing,
                walkAmount);
        this.swing(this.tail2, walkSpeed, walkDegree * 0.3f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.swing(this.tail3, walkSpeed, walkDegree * 0.3f, false, -1f, 0f, limbSwing,
                walkAmount);
        this.bob(this.head, walkSpeed, walkDegree * -1, false, limbSwing, walkAmount);
        float bodyBob = walkValue(limbSwing, walkAmount, walkSpeed, 0.5f, 1f, true)
                - walkAmount * 2;
        this.body.y += bodyBob;
        this.walk(this.leftArm, walkSpeed, walkDegree * 0.4f, true, 0f, 0f, limbSwing, walkAmount);
        this.walk(this.leftHand, walkSpeed, walkDegree * 0.2f, true, -3f, 0.1f, limbSwing,
                walkAmount);
        this.leftArm.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -1.5f, 3, false))
                - bodyBob;
        this.leftArm.z += walkValue(limbSwing, walkAmount, walkSpeed, -1.5f, walkDegree * 3,
                false);
        this.leftHand.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -2.5f,
                walkDegree * 1f, true));
        this.walk(this.rightArm, walkSpeed, walkDegree * 0.4f, false, 0f, 0f, limbSwing,
                walkAmount);
        this.walk(this.rightHand, walkSpeed, walkDegree * 0.2f, false, -3f, -0.1f, limbSwing,
                walkAmount);
        this.rightArm.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -1.5f, 3,
                true)) - bodyBob;
        this.rightArm.z += walkValue(limbSwing, walkAmount, walkSpeed, -1.5f, walkDegree * 3,
                true);
        this.rightHand.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -2.5f,
                walkDegree * 1f, false));
        this.walk(this.leftLeg, walkSpeed, walkDegree * 0.3f, false, 1f, 0f, limbSwing,
                walkAmount);
        this.walk(this.leftFoot, walkSpeed, walkDegree * 0.2f, false, -2f, -0.1f, limbSwing,
                walkAmount);
        this.leftLeg.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -0.5f, 3,
                true)) - bodyBob;
        this.leftLeg.z += walkValue(limbSwing, walkAmount, walkSpeed, -0.5f, walkDegree * 3,
                true);
        this.leftLeg.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -2f,
                walkDegree * 0.5f, false));
        this.walk(this.rightLeg, walkSpeed, walkDegree * 0.3f, true, 1f, 0f, limbSwing,
                walkAmount);
        this.walk(this.rightFoot, walkSpeed, walkDegree * 0.2f, true, -2f, 0.1f, limbSwing,
                walkAmount);
        this.rightLeg.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -0.5f, 3,
                false)) - bodyBob;
        this.rightLeg.z += walkValue(limbSwing, walkAmount, walkSpeed, -0.5f, walkDegree * 3,
                false);
        this.rightFoot.y += Math.min(0, walkValue(limbSwing, walkAmount, walkSpeed, -2f,
                walkDegree * 0.5f, true));
        this.walk(this.rightArm, swimSpeed, swimDegree, false, 0f, -0.25f, limbSwing, swimAmount);
        this.walk(this.leftArm, swimSpeed, swimDegree, false, 0f, -0.25f, limbSwing, swimAmount);
        this.walk(this.rightLeg, swimSpeed, swimDegree, true, 0f, 0.25f, limbSwing, swimAmount);
        this.walk(this.leftLeg, swimSpeed, swimDegree, true, 0f, 0.25f, limbSwing, swimAmount);
        this.swing(this.body, swimSpeed, swimDegree * 0.4f, false, 1.5f, 0f, limbSwing,
                swimAmount);
        this.swing(this.head, swimSpeed, swimDegree * 0.1f, true, 2f, 0f, limbSwing, swimAmount);
        this.chainSwing(new Part[]{this.tail1, this.tail2, this.tail3}, swimSpeed,
                swimDegree * 1f, -2.5f, limbSwing, swimAmount);
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
    }

    private static float walkValue(float limbSwing, float limbSwingAmount, float speed,
                                   float offset, float degree, boolean inverse) {
        return (float) ((Math.cos(limbSwing * speed + offset) * degree * limbSwingAmount)
                * (inverse ? -1 : 1));
    }
}
