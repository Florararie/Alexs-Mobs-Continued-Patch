package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAnteater;

import java.util.List;

/**
 * The mod's {@code ModelAnteater} on the server: standing on its hind legs, the tongue stretch
 * and the two claw slashes.
 */
final class AnteaterModel extends MobModel<EntityAnteater> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -5, -14, 8, 10, 21, 0, 0)),
            "head", List.of(MobGeometry.box(-2, -1, -7, 4, 5, 8, 38, 0)),
            "left_ear", List.of(MobGeometry.box(-1, -2, 0, 2, 2, 0, 11, 0)),
            "right_ear", List.of(MobGeometry.box(-1, -2, 0, 2, 2, 0, 11, 0, true)),
            "snout", List.of(MobGeometry.box(-1, -1, -10, 2, 3, 10, 28, 32)),
            "tongue1", List.of(MobGeometry.box(-0.5f, 0, -6, 1, 0, 6, 43, 32)),
            "tongue2", List.of(MobGeometry.box(-0.5f, 0, -6, 1, 0, 6, 38, 14)),
            "left_leg", List.of(MobGeometry.box(-1.5f, 1, -2, 3, 8, 4, 0, 32)),
            "right_leg", List.of(MobGeometry.box(-1.5f, 1, -2, 3, 8, 4, 0, 32, true)),
            "left_arm", List.of(MobGeometry.box(-2, -1, -2, 3, 10, 4, 0, 0)),
            "left_claws", List.of(
                    MobGeometry.box(0, -2, 0, 1, 2, 2, 13, 13),
                    MobGeometry.box(-1, -2, 0, 0, 2, 2, 0, 15)),
            "right_arm", List.of(MobGeometry.box(-1, -1, -2, 3, 10, 4, 0, 0, true)),
            "right_claws", List.of(
                    MobGeometry.box(-1, -2, 0, 1, 2, 2, 13, 13, true),
                    MobGeometry.box(1, -2, 0, 0, 2, 2, 0, 15, true)),
            "tail", List.of(MobGeometry.box(-2, 0, 0, 4, 11, 19, 0, 32))
    ));

    final Part root;
    final Part body;
    final Part head;
    final Part left_ear;
    final Part right_ear;
    final Part snout;
    final Part tongue1;
    final Part tongue2;
    final Part left_leg;
    final Part right_leg;
    final Part left_arm;
    final Part left_claws;
    final Part right_arm;
    final Part right_claws;
    final Part tail;
    private final MobAnimator animator = new MobAnimator();

    AnteaterModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -13.0f, 4.0f));
        this.head = this.body.add(new Part("head", 0.0f, -4.0f, -15.0f));
        this.left_ear = this.head.add(new Part("left_ear", 2.0f, 0.0f, -4.0f));
        this.right_ear = this.head.add(new Part("right_ear", -2.0f, 0.0f, -4.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, 1.5f, -6.5f)
                .rotation(0.2618f, 0.0f, 0.0f));
        this.tongue1 = this.snout.add(new Part("tongue1", 0.0f, 1.0f, -10.0f));
        this.tongue2 = this.tongue1.add(new Part("tongue2", 0.0f, 0.0f, -6.0f));
        this.left_leg = this.body.add(new Part("left_leg", 2.5f, 4.0f, 5.0f));
        this.right_leg = this.body.add(new Part("right_leg", -2.5f, 4.0f, 5.0f));
        this.left_arm = this.body.add(new Part("left_arm", 3.1f, 4.0f, -11.9f));
        this.left_claws = this.left_arm.add(new Part("left_claws", -1.0f, 9.0f, 2.0f));
        this.right_arm = this.body.add(new Part("right_arm", -3.1f, 4.0f, -11.9f));
        this.right_claws = this.right_arm.add(new Part("right_claws", 1.0f, 9.0f, 2.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -5.0f, 7.0f));
        this.init(this.root);
    }

    void setupAnim(EntityAnteater entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float standProgress = entity.prevStandProgress
                + (entity.standProgress - entity.prevStandProgress) * partialTick;
        float walkProgress = standProgress * 0.2f;
        float inverseStandProgress = 1.0f - walkProgress;

        this.animator.update(entity);
        this.animator.setAnimation(EntityAnteater.ANIMATION_SLASH_L);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, rad(-15), rad(-15), 0);
        this.animator.rotate(this.tail, rad(25), rad(15), 0);
        this.animator.rotate(this.head, rad(15), rad(15), 0);
        this.animator.rotate(this.right_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_arm, rad(-50), 0, rad(-45));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.move(this.left_arm, 0, 2, 0);
        this.animator.rotate(this.left_arm, rad(-10) + rad(-70) * inverseStandProgress, 0,
                rad(65) * walkProgress);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityAnteater.ANIMATION_SLASH_R);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, rad(-15), rad(15), 0);
        this.animator.rotate(this.tail, rad(25), rad(-15), 0);
        this.animator.rotate(this.head, rad(15), rad(-15), 0);
        this.animator.rotate(this.right_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_leg, rad(15), 0, 0);
        this.animator.rotate(this.right_arm, rad(-50), 0, rad(45));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.move(this.right_arm, 0, 2, 0);
        this.animator.rotate(this.right_arm, rad(-10) + rad(-70) * inverseStandProgress, 0,
                rad(-65) * walkProgress);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        float tongueSpeed = 0.7f;
        float tongueDegree = 0.35f;
        float walkSpeed = 0.5f;
        float walkDegree = 1.0f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float feedProgress = entity.prevTongueProgress
                + (entity.tongueProgress - entity.prevTongueProgress) * partialTick;
        float leaningProgress = entity.prevLeaningProgress
                + (entity.leaningProgress - entity.prevLeaningProgress) * partialTick;
        this.progressRotationPrev(this.body, standProgress, rad(-80), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, standProgress, rad(80), rad(10), 0, 5f);
        this.progressRotationPrev(this.right_leg, standProgress, rad(80), rad(-10), 0, 5f);
        this.progressRotationPrev(this.tail, standProgress, rad(80), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm, standProgress, rad(45), rad(-70), rad(-120), 5f);
        this.progressRotationPrev(this.right_arm, standProgress, rad(45), rad(70), rad(120), 5f);
        this.progressRotationPrev(this.head, standProgress, rad(80), 0, 0, 5f);
        this.progressPositionPrev(this.head, standProgress, 0, 1, -2, 5f);
        this.progressPositionPrev(this.body, standProgress, 0, -1, -2, 5f);
        this.progressPositionPrev(this.tail, standProgress, 0, 2, -3, 5f);
        this.progressPositionPrev(this.left_leg, standProgress, 0, -2, 0, 5f);
        this.progressPositionPrev(this.right_leg, standProgress, 0, -2, 0, 5f);
        this.progressPositionPrev(this.left_arm, standProgress, 1, -1, 2, 5f);
        this.progressPositionPrev(this.right_arm, standProgress, -1, -1, 2, 5f);
        if (entity.isBaby() && entity.isPassenger()) {
            this.progressRotationPrev(this.left_arm, 1, 0, rad(-90), rad(-60), 1);
            this.progressRotationPrev(this.right_arm, 1, 0, rad(90), rad(60), 1);
            this.progressRotationPrev(this.left_leg, 1, rad(20), 0, rad(-60), 1);
            this.progressRotationPrev(this.right_leg, 1, rad(20), 0, rad(60), 1);
            this.progressRotationPrev(this.tail, 1, rad(-20), 0, 0, 1);
        }
        this.progressRotationPrev(this.head, leaningProgress, rad(50), 0, 0, 20f);
        double tongueM = Math.min(Math.sin(ageInTicks * 0.15f), 0);
        float tongueF = 12.0f + 12.0f * (float) tongueM * (feedProgress * 0.2f);
        float tongueMinus = (float) -tongueM * (feedProgress * 0.2f);
        this.walk(this.tongue1, tongueSpeed * 2f, tongueDegree, false, 0f, 0f, ageInTicks,
                tongueMinus);
        this.walk(this.tongue2, tongueSpeed * 2f, tongueDegree, false, 0f, 0f, ageInTicks,
                tongueMinus);
        this.tongue1.z += tongueF;
        this.walk(this.tail, idleSpeed, idleDegree, true, 2f, 0.2f, ageInTicks, 1);
        this.walk(this.right_arm, idleSpeed, idleDegree, true, 2f, 0.2f, ageInTicks,
                standProgress * 0.2f);
        this.walk(this.left_arm, idleSpeed, idleDegree, true, 2f, 0.2f, ageInTicks,
                standProgress * 0.2f);
        this.walk(this.right_leg, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_arm, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 0.2f, true, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 2f, true, limbSwing, limbSwingAmount);
        this.bob(this.head, walkSpeed, walkDegree, true, limbSwing, limbSwingAmount);
        if (standProgress <= 0.0f) {
            this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        }
    }
}
