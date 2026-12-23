package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFarseer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/** The farseer model, ported from the mod's {@code ModelFarseer}. */
final class FarseerModel extends MobModel<EntityFarseer> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "bodyCube1", List.of(MobGeometry.box(-5.0f, -2.0f, -3.0f, 10.0f, 4.0f, 5.0f,
                    0, 56)),
            "head", List.of(MobGeometry.box(-10.5f, -5.0f, -6.0f, 21.0f, 9.0f, 13.0f, 0, 0)),
            "leftUpperMask", List.of(MobGeometry.box(0.0f, -0.5f, -7.9f, 11.0f, 7.0f, 8.0f,
                    0, 23)),
            "rightUpperMask", List.of(MobGeometry.box(-11.0f, -0.5f, -7.9f, 11.0f, 7.0f, 8.0f,
                    0, 23, true)),
            "leftLowerMask", List.of(MobGeometry.box(0.0f, -2.5f, -7.9f, 11.0f, 4.0f, 8.0f,
                    31, 31)),
            "rightLowerMask", List.of(MobGeometry.box(-11.0f, -2.5f, -7.9f, 11.0f, 4.0f, 8.0f,
                    31, 31, true)),
            "eye", List.of(MobGeometry.box(-4.5f, -8.0f, -6.0f, 9.0f, 4.0f, 2.0f, 56, 0)),
            "bodyCube2", List.of(MobGeometry.box(-6.0f, -3.0f, -3.0f, 10.0f, 5.0f, 6.0f,
                    33, 44)),
            "leftArm", List.of(MobGeometry.box(-1.0f, -1.5f, -2.0f, 16.0f, 3.0f, 4.0f,
                    31, 23)),
            "leftElbow", List.of(MobGeometry.box(-1.0f, -1.0f, -13.0f, 2.0f, 2.0f, 14.0f,
                    0, 39)),
            "leftUpperRFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftLowerRFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftLowerLFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftUpperLFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftArm2", List.of(MobGeometry.box(-1.0f, -1.5f, -2.0f, 16.0f, 3.0f, 4.0f,
                    31, 23)),
            "leftElbow2", List.of(MobGeometry.box(-1.0f, -1.0f, -13.0f, 2.0f, 2.0f, 14.0f,
                    0, 39)),
            "leftUpperRFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftLowerRFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftLowerLFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "leftUpperLFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0)),
            "rightArm", List.of(MobGeometry.box(-15.0f, -1.5f, -2.0f, 16.0f, 3.0f, 4.0f,
                    31, 23, true)),
            "rightElbow", List.of(MobGeometry.box(-1.0f, -1.0f, -13.0f, 2.0f, 2.0f, 14.0f,
                    0, 39, true)),
            "rightUpperRFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightLowerRFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightLowerLFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightUpperLFinger", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightArm2", List.of(MobGeometry.box(-15.0f, -1.5f, -2.0f, 16.0f, 3.0f, 4.0f,
                    31, 23, true)),
            "rightElbow2", List.of(MobGeometry.box(-1.0f, -1.0f, -13.0f, 2.0f, 2.0f, 14.0f,
                    0, 39, true)),
            "rightUpperRFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightLowerRFinger3", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightLowerLFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true)),
            "rightUpperLFinger2", List.of(MobGeometry.box(-1.0f, -6.0f, -3.0f, 2.0f, 7.0f, 4.0f,
                    0, 0, true))));

    final Part bodyCube1;
    final Part head;
    final Part leftUpperMask;
    final Part rightUpperMask;
    final Part leftLowerMask;
    final Part rightLowerMask;
    final Part eye;
    final Part bodyCube2;
    final Part leftArm;
    final Part leftElbow;
    final Part leftHand;
    final Part leftUpperRFinger;
    final Part leftLowerRFinger;
    final Part leftLowerLFinger;
    final Part leftUpperLFinger;
    final Part leftArm2;
    final Part leftElbow2;
    final Part leftHand2;
    final Part leftUpperRFinger2;
    final Part leftLowerRFinger2;
    final Part leftLowerLFinger2;
    final Part leftUpperLFinger2;
    final Part rightArm;
    final Part rightElbow;
    final Part rightHand;
    final Part rightUpperRFinger;
    final Part rightLowerRFinger2;
    final Part rightLowerLFinger;
    final Part rightUpperLFinger;
    final Part rightArm2;
    final Part rightElbow2;
    final Part rightHand2;
    final Part rightUpperRFinger2;
    final Part rightLowerRFinger3;
    final Part rightLowerLFinger2;
    final Part rightUpperLFinger2;
    private final MobAnimator animator = new MobAnimator();

    FarseerModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        bodyCube1 = root.add(new Part("bodyCube1", 2.0f, -8.0f, 0.0f));
        head = root.add(new Part("head", 0.0f, -15.0f, 0.0f));
        leftUpperMask = head.add(new Part("leftUpperMask", 0.0f, -5.0f, 1.0f));
        rightUpperMask = head.add(new Part("rightUpperMask", 0.0f, -5.0f, 1.0f));
        leftLowerMask = head.add(new Part("leftLowerMask", 0.0f, 3.0f, 1.0f));
        rightLowerMask = head.add(new Part("rightLowerMask", 0.0f, 3.0f, 1.0f));
        eye = head.add(new Part("eye", 0.0f, 4.0f, -1.0f));
        bodyCube2 = root.add(new Part("bodyCube2", 1.0f, -2.0f, 1.0f));
        leftArm = root.add(new Part("leftArm", 9.0f, -16.5f, 9.0f));
        leftArm.rotation(0.0f, 0.0f, -0.7854f);
        leftElbow = leftArm.add(new Part("leftElbow", 15.0f, 0.0f, 0.0f));
        leftHand = leftElbow.add(new Part(null, 0.0f, 0.0f, -12.0f));
        leftUpperRFinger = leftHand.add(new Part("leftUpperRFinger", -1.4f, -1.4f, 0.0f));
        leftUpperRFinger.rotation(0.0f, 0.0f, -0.7854f);
        leftLowerRFinger = leftHand.add(new Part("leftLowerRFinger", -1.4f, 1.4f, 0.0f));
        leftLowerRFinger.rotation(0.0f, 0.0f, -2.3562f);
        leftLowerLFinger = leftHand.add(new Part("leftLowerLFinger", 1.4f, 1.4f, 0.0f));
        leftLowerLFinger.rotation(0.0f, 0.0f, 2.3562f);
        leftUpperLFinger = leftHand.add(new Part("leftUpperLFinger", 1.4f, -1.4f, 0.0f));
        leftUpperLFinger.rotation(0.0f, 0.0f, 0.7854f);

        leftArm2 = root.add(new Part("leftArm2", 6.0f, -13.5f, 9.0f));
        leftArm2.rotation(0.0f, 0.0f, 0.6545f);
        leftElbow2 = leftArm2.add(new Part("leftElbow2", 15.0f, 0.0f, 0.0f));
        leftHand2 = leftElbow2.add(new Part(null, 0.0f, 0.0f, -12.0f));
        leftUpperRFinger2 = leftHand2.add(new Part("leftUpperRFinger2", -1.4f, -1.4f, 0.0f));
        leftUpperRFinger2.rotation(0.0f, 0.0f, -0.7854f);
        leftLowerRFinger2 = leftHand2.add(new Part("leftLowerRFinger2", -1.4f, 1.4f, 0.0f));
        leftLowerRFinger2.rotation(0.0f, 0.0f, -2.3562f);
        leftLowerLFinger2 = leftHand2.add(new Part("leftLowerLFinger2", 1.4f, 1.4f, 0.0f));
        leftLowerLFinger2.rotation(0.0f, 0.0f, 2.3562f);
        leftUpperLFinger2 = leftHand2.add(new Part("leftUpperLFinger2", 1.4f, -1.4f, 0.0f));
        leftUpperLFinger2.rotation(0.0f, 0.0f, 0.7854f);

        rightArm = root.add(new Part("rightArm", -9.0f, -16.5f, 9.0f));
        rightArm.rotation(0.0f, 0.0f, 0.7854f);
        rightElbow = rightArm.add(new Part("rightElbow", -15.0f, 0.0f, 0.0f));
        rightHand = rightElbow.add(new Part(null, 0.0f, 0.0f, -12.0f));
        rightUpperRFinger = rightHand.add(new Part("rightUpperRFinger", 1.4f, -1.4f, 0.0f));
        rightUpperRFinger.rotation(0.0f, 0.0f, 0.7854f);
        rightLowerRFinger2 = rightHand.add(new Part("rightLowerRFinger2", 1.4f, 1.4f, 0.0f));
        rightLowerRFinger2.rotation(0.0f, 0.0f, 2.3562f);
        rightLowerLFinger = rightHand.add(new Part("rightLowerLFinger", -1.4f, 1.4f, 0.0f));
        rightLowerLFinger.rotation(0.0f, 0.0f, -2.3562f);
        rightUpperLFinger = rightHand.add(new Part("rightUpperLFinger", -1.4f, -1.4f, 0.0f));
        rightUpperLFinger.rotation(0.0f, 0.0f, -0.7854f);

        rightArm2 = root.add(new Part("rightArm2", -6.0f, -13.5f, 9.0f));
        rightArm2.rotation(0.0f, 0.0f, -0.6545f);
        rightElbow2 = rightArm2.add(new Part("rightElbow2", -15.0f, 0.0f, 0.0f));
        rightHand2 = rightElbow2.add(new Part(null, 0.0f, 0.0f, -12.0f));
        rightUpperRFinger2 = rightHand2.add(new Part("rightUpperRFinger2", 1.4f, -1.4f, 0.0f));
        rightUpperRFinger2.rotation(0.0f, 0.0f, 0.7854f);
        rightLowerRFinger3 = rightHand2.add(new Part("rightLowerRFinger3", 1.4f, 1.4f, 0.0f));
        rightLowerRFinger3.rotation(0.0f, 0.0f, 2.3562f);
        rightLowerLFinger2 = rightHand2.add(new Part("rightLowerLFinger2", -1.4f, 1.4f, 0.0f));
        rightLowerLFinger2.rotation(0.0f, 0.0f, -2.3562f);
        rightUpperLFinger2 = rightHand2.add(new Part("rightUpperLFinger2", -1.4f, -1.4f, 0.0f));
        rightUpperLFinger2.rotation(0.0f, 0.0f, -0.7854f);
        init(root);
    }

    private void animate(EntityFarseer entity) {
        animator.update(entity);
        animator.setAnimation(EntityFarseer.ANIMATION_EMERGE);
        animator.startKeyframe(0);
        animator.move(root, 0.0f, 0.0f, 20.0f);
        animator.rotate(leftArm, 0.0f, rad(80), 0.0f);
        animator.rotate(leftElbow, rad(-20), rad(-30), 0.0f);
        animator.rotate(leftHand, rad(-35), rad(40), 0.0f);
        animator.move(leftArm, -1.0f, -5.0f, -6.0f);
        animator.rotate(rightArm, 0.0f, rad(-80), 0.0f);
        animator.rotate(rightElbow, rad(-40), rad(70), 0.0f);
        animator.rotate(rightHand, rad(5), rad(-60), 0.0f);
        animator.move(rightArm, 1.0f, -5.0f, -6.0f);
        animator.rotate(leftArm2, 0.0f, rad(60), 0.0f);
        animator.rotate(leftElbow2, rad(40), rad(-30), 0.0f);
        animator.rotate(leftHand2, rad(-15), rad(40), 0.0f);
        animator.move(leftArm2, 2.0f, 6.0f, -6.0f);
        animator.rotate(rightArm2, 0.0f, rad(-80), 0.0f);
        animator.rotate(rightElbow2, rad(20), rad(50), 0.0f);
        animator.rotate(rightHand2, rad(25), rad(-60), 0.0f);
        animator.move(rightArm2, -2.0f, 5.0f, -4.0f);
        animator.endKeyframe();
        animator.setStaticKeyframe(10);
        animator.startKeyframe(10);
        animator.move(root, 0.0f, 0.0f, 15.0f);
        animator.rotate(leftArm, 0.0f, rad(70), 0.0f);
        animator.rotate(leftElbow, rad(-20), rad(-30), 0.0f);
        animator.rotate(leftHand, rad(-5), rad(50), 0.0f);
        animator.move(leftArm, 1.0f, -5.0f, -1.0f);
        animator.rotate(rightArm, 0.0f, rad(-80), 0.0f);
        animator.rotate(rightElbow, rad(-40), rad(60), 0.0f);
        animator.rotate(rightHand, rad(5), rad(-70), 0.0f);
        animator.move(rightArm, -1.0f, -5.0f, -1.0f);
        animator.rotate(leftArm2, 0.0f, rad(60), 0.0f);
        animator.rotate(leftElbow2, rad(30), rad(-30), 0.0f);
        animator.rotate(leftHand2, rad(-5), rad(40), 0.0f);
        animator.move(leftArm2, 3.0f, 6.0f, -1.0f);
        animator.rotate(rightArm2, 0.0f, rad(-70), 0.0f);
        animator.rotate(rightElbow2, rad(20), rad(50), 0.0f);
        animator.rotate(rightHand2, rad(25), rad(-60), 0.0f);
        animator.move(rightArm2, -3.0f, 5.0f, 1.0f);
        animator.endKeyframe();
        animator.startKeyframe(10);
        animator.move(root, 0.0f, 0.0f, 10.0f);
        animator.rotate(leftArm, 0.0f, rad(60), 0.0f);
        animator.rotate(leftElbow, rad(-20), rad(-30), 0.0f);
        animator.rotate(leftHand, rad(-15), rad(50), 0.0f);
        animator.move(leftArm, 2.0f, -5.0f, 4.0f);
        animator.rotate(rightArm, 0.0f, rad(-72), 0.0f);
        animator.rotate(rightElbow, rad(-40), rad(60), 0.0f);
        animator.rotate(rightHand, rad(-5), rad(-75), 0.0f);
        animator.move(rightArm, -1.0f, -3.0f, 4.0f);
        animator.rotate(leftArm2, 0.0f, rad(55), 0.0f);
        animator.rotate(leftElbow2, rad(30), rad(-30), 0.0f);
        animator.rotate(leftHand2, rad(-15), rad(50), 0.0f);
        animator.move(leftArm2, 5.0f, 6.0f, 4.0f);
        animator.rotate(rightArm2, 0.0f, rad(-60), 0.0f);
        animator.rotate(rightElbow2, rad(20), rad(50), 0.0f);
        animator.rotate(rightHand2, rad(5), rad(-60), 0.0f);
        animator.move(rightArm2, -5.0f, 5.0f, 6.0f);
        animator.endKeyframe();
        animator.startKeyframe(10);
        animator.move(root, 0.0f, 0.0f, 5.0f);
        animator.rotate(leftArm, 0.0f, rad(60), 0.0f);
        animator.rotate(leftElbow, rad(-20), rad(-40), 0.0f);
        animator.rotate(leftHand, rad(-15), rad(85), 0.0f);
        animator.move(leftArm, 3.0f, -5.0f, 9.0f);
        animator.rotate(rightArm, 0.0f, rad(-72), 0.0f);
        animator.rotate(rightElbow, rad(-40), rad(60), 0.0f);
        animator.rotate(rightHand, rad(15), rad(-85), 0.0f);
        animator.move(rightArm, -5.0f, -4.0f, 9.0f);
        animator.rotate(leftArm2, 0.0f, rad(45), 0.0f);
        animator.rotate(leftElbow2, rad(30), rad(-40), 0.0f);
        animator.rotate(leftHand2, rad(-5), rad(70), 0.0f);
        animator.move(leftArm2, 8.0f, 4.0f, 7.0f);
        animator.rotate(rightArm2, 0.0f, rad(-50), 0.0f);
        animator.rotate(rightElbow2, rad(20), rad(50), 0.0f);
        animator.rotate(rightHand2, rad(25), rad(-70), 0.0f);
        animator.move(rightArm2, -5.0f, 5.0f, 11.0f);
        animator.endKeyframe();
        animator.resetKeyframe(10);
    }

    @Override
    protected void setupAnim(EntityFarseer entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        animate(entity);
        float idleSpeed = 0.15f;
        float invPortalDegree = 1.0f - entity.getFacingCameraAmount(1.0f);
        float idleDegree = invPortalDegree;
        float angryProgress = entity.angryProgress;
        float strike1 = entity.strikeProgress[0] * invPortalDegree;
        float strike2 = entity.strikeProgress[1] * invPortalDegree;
        float strike3 = entity.strikeProgress[2] * invPortalDegree;
        float strike4 = entity.strikeProgress[3] * invPortalDegree;
        float clasp1 = Math.max(strike1, entity.claspProgress[0] * invPortalDegree);
        float clasp2 = Math.max(strike2, entity.claspProgress[1] * invPortalDegree);
        float clasp3 = Math.max(strike3, entity.claspProgress[2] * invPortalDegree);
        float clasp4 = Math.max(strike4, entity.claspProgress[3] * invPortalDegree);
        float armYaw = (float) Math.toRadians(
                entity.getLatencyVar(5, 3, 1.0f) - entity.getLatencyVar(0, 3, 1.0f));
        Vec3 topArmOffset = entity.getLatencyOffsetVec(4, 1.0f).scale(-4.0f);
        Vec3 bottomArmOffset = entity.getLatencyOffsetVec(8, 1.0f).scale(-5.0f);
        Vec3 body1Offset = entity.getLatencyOffsetVec(8, 1.0f).scale(-3.0f);
        Vec3 body2Offset = entity.getLatencyOffsetVec(12, 1.0f).scale(-5.0f);
        Vec3 angryShake = entity.angryShakeVec.scale(angryProgress * 0.1f);

        progressRotationPrev(rightUpperMask, angryProgress, rad(-35), rad(13), 0.0f, 5.0f);
        progressRotationPrev(leftUpperMask, angryProgress, rad(-35), rad(-13), 0.0f, 5.0f);
        progressRotationPrev(rightLowerMask, angryProgress, rad(35), rad(13), 0.0f, 5.0f);
        progressRotationPrev(leftLowerMask, angryProgress, rad(35), rad(-13), 0.0f, 5.0f);
        progressPositionPrev(bodyCube1, angryProgress, 0.0f, 0.0f, 4.0f, 5.0f);
        progressPositionPrev(bodyCube2, angryProgress, 0.0f, 0.0f, 2.0f, 5.0f);

        progressRotationPrev(leftUpperRFinger, clasp1, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftLowerRFinger, clasp1, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftLowerLFinger, clasp1, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftUpperLFinger, clasp1, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightUpperRFinger, clasp2, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightLowerRFinger2, clasp2, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightLowerLFinger, clasp2, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightUpperLFinger, clasp2, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftUpperRFinger2, clasp3, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftLowerRFinger2, clasp3, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftLowerLFinger2, clasp3, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leftUpperLFinger2, clasp3, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightUpperRFinger2, clasp4, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightLowerRFinger3, clasp4, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightLowerLFinger2, clasp4, rad(45), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(rightUpperLFinger2, clasp4, rad(45), 0.0f, 0.0f, 5.0f);

        progressPositionPrev(leftArm, strike1, 4.0f, -4.0f, -9.0f, 5.0f);
        progressRotationPrev(leftArm, strike1, 0.0f, rad(90), 0.0f, 5.0f);
        progressRotationPrev(leftElbow, strike1, 0.0f, rad(-70), 0.0f, 5.0f);
        progressRotationPrev(leftHand, strike1, 0.0f, rad(-10), 0.0f, 5.0f);
        progressPositionPrev(rightArm, strike2, -4.0f, -4.0f, -9.0f, 5.0f);
        progressRotationPrev(rightArm, strike2, 0.0f, rad(-90), 0.0f, 5.0f);
        progressRotationPrev(rightElbow, strike2, 0.0f, rad(70), 0.0f, 5.0f);
        progressRotationPrev(rightHand, strike2, 0.0f, rad(10), 0.0f, 5.0f);
        progressPositionPrev(leftArm2, strike3, 6.0f, 4.0f, -9.0f, 5.0f);
        progressRotationPrev(leftArm2, strike3, 0.0f, rad(90), 0.0f, 5.0f);
        progressRotationPrev(leftElbow2, strike3, 0.0f, rad(-70), 0.0f, 5.0f);
        progressRotationPrev(leftHand2, strike3, 0.0f, rad(-10), 0.0f, 5.0f);
        progressPositionPrev(rightArm2, strike4, -6.0f, 4.0f, -9.0f, 5.0f);
        progressRotationPrev(rightArm2, strike4, 0.0f, rad(-90), 0.0f, 5.0f);
        progressRotationPrev(rightElbow2, strike4, 0.0f, rad(70), 0.0f, 5.0f);
        progressRotationPrev(rightHand2, strike4, 0.0f, rad(10), 0.0f, 5.0f);

        float t = ageInTicks * idleSpeed;
        leftArm.x += (topArmOffset.x + Math.sin(t + 1.3f)) * idleDegree;
        leftArm.y += (topArmOffset.y + Math.sin(t + 1.6f)) * idleDegree;
        leftArm.z += (topArmOffset.z + Math.cos(t + 1.9f)) * idleDegree;
        leftArm.rotateY(armYaw);
        leftArm2.x += (bottomArmOffset.x + Math.sin(t + 2.3f)) * idleDegree;
        leftArm2.y += (bottomArmOffset.y + Math.sin(t + 2.6f)) * idleDegree;
        leftArm2.z += (bottomArmOffset.z + Math.cos(t + 2.9f)) * idleDegree;
        leftArm2.rotateY(armYaw);
        rightArm.x += (topArmOffset.x + Math.sin(t + 3.3f)) * idleDegree;
        rightArm.y += (topArmOffset.y + Math.sin(t + 3.6f)) * idleDegree;
        rightArm.z += (topArmOffset.z + Math.cos(t + 3.9f)) * idleDegree;
        rightArm.rotateY(armYaw);
        rightArm2.x += (bottomArmOffset.x + Math.sin(t + 4.3f)) * idleDegree;
        rightArm2.y += (bottomArmOffset.y + Math.sin(t + 4.6f)) * idleDegree;
        rightArm2.z += (bottomArmOffset.z + Math.cos(t + 4.9f)) * idleDegree;
        rightArm2.rotateY(armYaw);
        bodyCube1.x += (body1Offset.x + Math.sin(t + 7.3f)) * idleDegree;
        bodyCube1.y += (body1Offset.y + Math.sin(t + 7.6f)) * idleDegree;
        bodyCube1.z += (body1Offset.z + Math.cos(t + 7.9f)) * idleDegree;
        bodyCube2.x += (body2Offset.x + Math.sin(t + 5.3f)) * idleDegree;
        bodyCube2.y += (body2Offset.y + Math.sin(t + 5.6f)) * idleDegree;
        bodyCube2.z += (body2Offset.z + Math.cos(t + 5.9f)) * idleDegree;
        head.x += angryShake.x;
        head.y += angryShake.y;
        head.z += angryShake.z;

        bob(root, idleSpeed, idleDegree, false, ageInTicks, 1.0f);
        swing(leftArm, idleSpeed, idleDegree * 0.2f, true, 1.0f, 0.0f, ageInTicks, 1.0f);
        swing(rightArm, idleSpeed, idleDegree * 0.2f, false, 2.0f, 0.0f, ageInTicks, 1.0f);
        swing(leftArm2, idleSpeed, idleDegree * 0.2f, true, 3.0f, 0.0f, ageInTicks, 1.0f);
        swing(rightArm2, idleSpeed, idleDegree * 0.2f, false, 4.0f, 0.0f, ageInTicks, 1.0f);
        walk(leftUpperMask, idleSpeed * 8.0f, 0.05f, true, 1.0f, 0.2f, ageInTicks,
                angryProgress * 0.2f);
        walk(rightUpperMask, idleSpeed * 8.0f, 0.05f, true, 2.0f, 0.2f, ageInTicks,
                angryProgress * 0.2f);
        walk(rightLowerMask, idleSpeed * 8.0f, 0.05f, false, 3.0f, 0.2f, ageInTicks,
                angryProgress * 0.2f);
        walk(leftLowerMask, idleSpeed * 8.0f, 0.05f, false, 4.0f, 0.2f, ageInTicks,
                angryProgress * 0.2f);
        head.rotateY(netHeadYaw * invPortalDegree * Mth.DEG_TO_RAD);
        head.rotateX(headPitch * invPortalDegree * Mth.DEG_TO_RAD);
    }
}
