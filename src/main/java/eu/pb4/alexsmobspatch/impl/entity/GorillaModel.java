package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGorilla;

import java.util.List;

/**
 * The mod's {@code ModelGorilla} on the server: the same part tree, chest pounding, eating,
 * sitting and standing poses and animations.
 */
final class GorillaModel extends MobModel<EntityGorilla> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4.5f, -4, -3, 9, 9, 7, 0, 23)),
            "chest", List.of(MobGeometry.box(-6.5f, -8, -11, 13, 11, 11, 0, 0)),
            "head", List.of(
                    MobGeometry.box(-3, -5, -4, 6, 7, 7, 22, 48),
                    MobGeometry.box(-3, -6, -4, 6, 1, 7, 38, 0),
                    MobGeometry.box(-3, -8, -5, 6, 4, 8, 0, 40)),
            "foreheadDK_r1", List.of(MobGeometry.box(0, -6, -4, 0, 6, 10, 0, 56)),
            "mouth", List.of(MobGeometry.box(-2, -2, -5, 4, 5, 4, 49, 9)),
            "leftArm", List.of(MobGeometry.box(-3, -2.5f, -2.5f, 6, 19, 5, 33, 23)),
            "rightArm", List.of(MobGeometry.box(-3, -2.5f, -2.5f, 6, 19, 5, 33, 23, true)),
            "leftLeg", List.of(MobGeometry.box(-2.5f, 0.5f, -2.5f, 5, 9, 5, 49, 48)),
            "rightLeg", List.of(MobGeometry.box(-2.5f, 0.5f, -2.5f, 5, 9, 5, 49, 48, true))
    ));

    final Part root;
    final Part body;
    final Part chest;
    final Part head;
    final Part foreheadDK_r1;
    final Part mouth;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;
    private final MobAnimator animator = new MobAnimator();

    GorillaModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -14.0f, 3.0f));
        this.chest = this.body.add(new Part("chest", 0.0f, 4.0f, -3.0f));
        this.head = this.chest.add(new Part("head", 0.0f, -8.0f, -11.0f));
        this.foreheadDK_r1 = this.head.add(new Part("foreheadDK_r1", 0.0f, -6.0f, -2.0f)
                .rotation(0.0f, 0.2182f, 0.0f));
        this.mouth = this.head.add(new Part("mouth", 0.0f, 0.0f, -1.0f));
        this.leftArm = this.chest.add(new Part("leftArm", 6.0f, -6.5f, -9.5f));
        this.rightArm = this.chest.add(new Part("rightArm", -6.0f, -6.5f, -9.5f));
        this.leftLeg = this.body.add(new Part("leftLeg", 3.0f, 4.5f, 2.5f));
        this.rightLeg = this.body.add(new Part("rightLeg", -3.0f, 4.5f, 2.5f));
        this.init(this.root);
    }

    private void animate(EntityGorilla entity, float limbSwing, float limbSwingAmount,
                         float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityGorilla.ANIMATION_BREAKBLOCK_R);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.chest, 0, rad(-10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(-10f));
        this.animator.rotate(this.rightArm, rad(65f), rad(-20f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.chest, 0, rad(20f), 0);
        this.animator.rotate(this.head, 0, 0, rad(0));
        this.animator.rotate(this.rightArm, rad(-80f), rad(-30f), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(6);

        this.animator.setAnimation(EntityGorilla.ANIMATION_BREAKBLOCK_L);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.chest, 0, rad(10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(10f));
        this.animator.rotate(this.leftArm, rad(65f), rad(20f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.chest, 0, rad(-20f), 0);
        this.animator.rotate(this.head, 0, 0, rad(0));
        this.animator.rotate(this.leftArm, rad(-80f), rad(30f), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(6);

        this.animator.setAnimation(EntityGorilla.ANIMATION_POUNDCHEST);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(20f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(-20f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.rightArm, 0, 5, 0);
        this.animator.rotate(this.head, rad(0), rad(10f), 0);
        this.animator.rotate(this.chest, 0, 0, rad(10f));
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(-80f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(-40f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.leftArm, 0, 5, 0);
        this.animator.rotate(this.head, rad(0), rad(-10f), 0);
        this.animator.rotate(this.chest, 0, 0, rad(-10f));
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(20f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(60f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.rightArm, 0, 5, 0);
        this.animator.rotate(this.head, rad(0), rad(10f), 0);
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(-80f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(-40f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.leftArm, 0, 5, 0);
        this.animator.rotate(this.head, rad(0), rad(-10f), 0);
        this.animator.rotate(this.chest, 0, 0, rad(-10f));
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(20f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(60f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.rightArm, 0, 5, 0);
        this.animator.rotate(this.chest, 0, 0, rad(10f));
        this.animator.rotate(this.head, rad(0), rad(10f), 0);
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(-80f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(-40f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.leftArm, 0, 5, 0);
        this.animator.rotate(this.chest, 0, 0, rad(-10f));
        this.animator.rotate(this.head, rad(0), rad(-10f), 0);
        this.animator.rotate(this.rightArm, rad(-60f), 0, rad(20f));
        this.animator.rotate(this.leftArm, rad(-60f), 0, rad(60f));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityGorilla.ANIMATION_ATTACK);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.leftArm, rad(65f), rad(10f), 0);
        this.animator.rotate(this.rightArm, rad(65f), rad(-10f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.leftArm, rad(-90f), rad(30f), 0);
        this.animator.rotate(this.rightArm, rad(-90f), rad(-30f), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(6);
    }

    void setupAnim(EntityGorilla entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float walkSpeed = 0.7f;
        float walkDegree = 0.5f;
        float eatSpeed = 0.8f;
        float eatDegree = 0.3f;
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float standProgress = entity.prevStandProgress
                + (entity.standProgress - entity.prevStandProgress) * partialTick;
        float rideProgress = entity.isPassenger() && entity.isBaby() ? 5f : 0;
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        this.progressRotationPrev(this.leftArm, rideProgress, rad(-20), rad(-20), rad(-40), 5f);
        this.progressRotationPrev(this.rightArm, rideProgress, rad(-20), rad(20), rad(40), 5f);
        this.progressRotationPrev(this.leftLeg, rideProgress, rad(-20), 0, rad(-80), 5f);
        this.progressRotationPrev(this.rightLeg, rideProgress, rad(-20), 0, rad(80), 5f);
        this.progressRotationPrev(this.head, rideProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.body, rideProgress, rad(-10), 0, 0, 5f);
        this.progressPositionPrev(this.body, rideProgress, 0, 5, 3, 5f);

        this.progressRotationPrev(this.body, sitProgress, rad(-80), 0, 0, 10f);
        this.progressRotationPrev(this.rightLeg, sitProgress, rad(-10), rad(-30), rad(30), 10f);
        this.progressRotationPrev(this.leftLeg, sitProgress, rad(-10), rad(30), rad(-30), 10f);
        this.progressRotationPrev(this.head, sitProgress, rad(80), 0, 0, 10f);
        this.progressRotationPrev(this.leftArm, sitProgress, rad(20), 0, 0, 10f);
        this.progressRotationPrev(this.rightArm, sitProgress, rad(20), 0, 0, 10f);
        this.progressPositionPrev(this.body, sitProgress, 0, 8, 0, 10f);
        this.progressPositionPrev(this.chest, sitProgress, 0, -0.5f, 1.5f, 10f);
        this.progressPositionPrev(this.head, sitProgress, 0, 4, -2, 10f);
        this.progressPositionPrev(this.leftArm, sitProgress, 0, 0, 2, 10f);
        this.progressPositionPrev(this.rightArm, sitProgress, 0, 0, 2, 10f);

        this.progressRotationPrev(this.body, standProgress, rad(-80), 0, 0, 10f);
        this.progressRotationPrev(this.rightLeg, standProgress, rad(80), 0, 0, 10f);
        this.progressRotationPrev(this.leftLeg, standProgress, rad(80), 0, 0, 10f);
        this.progressRotationPrev(this.head, standProgress, rad(80), 0, 0, 10f);
        this.progressRotationPrev(this.leftArm, standProgress, rad(80), 0, 0, 10f);
        this.progressRotationPrev(this.rightArm, standProgress, rad(80), 0, 0, 10f);
        this.progressPositionPrev(this.body, standProgress, 0, 1, 0, 10f);
        this.progressPositionPrev(this.rightLeg, standProgress, -1, -3, 1.2f, 10f);
        this.progressPositionPrev(this.leftLeg, standProgress, 1, -3, 1.2f, 10f);
        this.progressPositionPrev(this.leftArm, standProgress, 2, 1, 0, 10f);
        this.progressPositionPrev(this.rightArm, standProgress, -2, 1, 0, 10f);
        this.progressPositionPrev(this.head, standProgress, 0, 4, -2, 10f);

        this.walk(this.leftLeg, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightLeg, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftArm, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightArm, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.body, walkSpeed, walkDegree * 0.2f, true, 1f, 0f, limbSwing,
                limbSwingAmount);
        if (entity.isEating()) {
            this.walk(this.rightArm, eatSpeed, eatDegree, false, 1f, -0.3f, ageInTicks, 1);
            this.walk(this.leftArm, eatSpeed, eatDegree, false, 1f, -0.3f, ageInTicks, 1);
            this.walk(this.chest, eatSpeed, eatDegree * 0.1f, false, 2f, 0.3f, ageInTicks, 1);
            this.walk(this.head, eatSpeed, eatDegree * 0.3f, true, 1f, 0.3f, ageInTicks, 1);
        }
    }
}
