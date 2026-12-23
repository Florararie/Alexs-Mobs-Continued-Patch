package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityElephant;

import java.util.List;

/**
 * The mod's {@code ModelElephant} on the server: the same part tree, trunk, ear and stomp
 * keyframes, trunk and ear idle motion, sitting and standing poses, walking gait, head tracking
 * and enlarged baby head, tail and trunk.
 */
final class ElephantModel extends MobModel<EntityElephant> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-14, -15, -24, 28, 29, 47, 0, 0)),
            "cabin", List.of(
                    MobGeometry.box(-13, -29, -11.5f, 26, 28, 23, 0, 165),
                    MobGeometry.box(-16, -29.1f, -13.5f, 32, 7, 27, 109, 176)),
            "left_chest", List.of(MobGeometry.box(0, -2, -10, 9, 13, 19, 57, 125)),
            "right_chest", List.of(MobGeometry.box(-9, -2, -10, 9, 13, 19, 57, 125, true)),
            "tail", List.of(MobGeometry.box(-4, 0, 0, 8, 20, 0, 42, 114)),
            "left_arm", List.of(MobGeometry.box(-5.5f, 4.5f, -5.5f, 11, 27, 11, 0, 0)),
            "right_arm", List.of(MobGeometry.box(-5.5f, 4.5f, -5.5f, 11, 27, 11, 0, 0, true)),
            "left_leg", List.of(MobGeometry.box(-5.5f, 2.5f, -5.5f, 11, 27, 11, 71, 77)),
            "right_leg", List.of(MobGeometry.box(-5.5f, 2.5f, -5.5f, 11, 27, 11, 71, 77, true)),
            "head", List.of(MobGeometry.box(-10, -12, -14, 20, 21, 15, 0, 77)),
            "left_tusk", List.of(MobGeometry.box(-1.5f, 0, -1.5f, 3, 12, 3, 104, 25)),
            "right_tusk", List.of(MobGeometry.box(-1.5f, 0, -1.5f, 3, 12, 3, 104, 25, true)),
            "left_megatusk", List.of(
                    MobGeometry.box(-1.5f, 0, -2.5f, 4, 28, 4, 0, 114),
                    MobGeometry.box(-1.5f, 24, -19.5f, 4, 4, 17, 104, 25)),
            "right_megatusk", List.of(
                    MobGeometry.box(-2.5f, 0, -2.5f, 4, 28, 4, 0, 114, true),
                    MobGeometry.box(-2.5f, 24, -19.5f, 4, 4, 17, 104, 25, true)),
            "left_ear", List.of(MobGeometry.box(0, -4, -1, 20, 22, 2, 104, 0)),
            "right_ear", List.of(MobGeometry.box(-20, -4, -1, 20, 22, 2, 104, 0, true)),
            "trunk1", List.of(MobGeometry.box(-4, -4, -5, 8, 24, 8, 108, 108)),
            "trunk2", List.of(MobGeometry.box(-3, 0, -3, 6, 18, 6, 17, 114))
    ));

    final Part root;
    final Part body;
    final Part cabin;
    final Part left_chest;
    final Part right_chest;
    final Part tail;
    final Part left_arm;
    final Part right_arm;
    final Part left_leg;
    final Part right_leg;
    final Part head;
    final Part left_tusk;
    final Part right_tusk;
    final Part left_megatusk;
    final Part right_megatusk;
    final Part left_ear;
    final Part right_ear;
    final Part trunk1;
    final Part trunk2;
    private final MobAnimator animator = new MobAnimator();

    ElephantModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -41.0f, 1.0f));
        this.cabin = this.body.add(new Part("cabin", 0.0f, -14.0f, -11.5f));
        this.left_chest = this.body.add(new Part("left_chest", 14.0f, -8.0f, 10.0f));
        this.right_chest = this.body.add(new Part("right_chest", -14.0f, -8.0f, 10.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -5.0f, 23.0f)
                .rotation(0.1745f, 0.0f, 0.0f));
        this.left_arm = this.body.add(new Part("left_arm", 8.1f, 9.5f, -18.2f));
        this.right_arm = this.body.add(new Part("right_arm", -8.1f, 9.5f, -18.2f));
        this.left_leg = this.body.add(new Part("left_leg", 8.2f, 11.5f, 17.2f));
        this.right_leg = this.body.add(new Part("right_leg", -8.2f, 11.5f, 17.2f));
        this.head = this.body.add(new Part("head", 0.0f, -2.0f, -25.0f));
        this.left_tusk = this.head.add(new Part("left_tusk", 6.5f, 8.0f, -11.5f)
                .rotation(-0.4887f, -0.1571f, -0.2967f));
        this.right_tusk = this.head.add(new Part("right_tusk", -6.5f, 8.0f, -11.5f)
                .rotation(-0.4887f, 0.1571f, 0.2967f));
        this.left_megatusk = this.head.add(new Part("left_megatusk", 6.5f, 8.0f, -11.5f)
                .rotation(-0.2618f, 0.0524f, -0.2269f));
        this.right_megatusk = this.head.add(new Part("right_megatusk", -6.5f, 8.0f, -11.5f)
                .rotation(-0.2618f, -0.0524f, 0.2269f));
        this.left_ear = this.head.add(new Part("left_ear", 9.0f, -3.0f, -3.0f)
                .rotation(0.0f, -0.6981f, 0.0f));
        this.right_ear = this.head.add(new Part("right_ear", -9.0f, -3.0f, -3.0f)
                .rotation(0.0f, 0.6981f, 0.0f));
        this.trunk1 = this.head.add(new Part("trunk1", 0.0f, 3.0f, -16.0f));
        this.trunk2 = this.trunk1.add(new Part("trunk2", 0.0f, 20.0f, 0.0f));
        this.init(this.root);
    }

    private void animate(EntityElephant entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityElephant.ANIMATION_TRUMPET_0);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-25), 0, 0);
        this.animator.rotate(this.left_ear, 0, rad(25), 0);
        this.animator.rotate(this.right_ear, 0, rad(-25), 0);
        this.animator.rotate(this.trunk1, rad(-65), 0, 0);
        this.animator.rotate(this.trunk2, rad(-35), 0, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-35), 0, 0);
        this.animator.rotate(this.left_ear, 0, rad(45), 0);
        this.animator.rotate(this.right_ear, 0, rad(-45), 0);
        this.animator.rotate(this.trunk1, rad(-75), 0, 0);
        this.animator.rotate(this.trunk2, rad(-55), 0, 0);
        this.animator.move(this.trunk2, 0, -2, 1);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.resetKeyframe(7);
        this.animator.setAnimation(EntityElephant.ANIMATION_TRUMPET_1);
        for (int i = 0; i < 2; i++) {
            this.animator.startKeyframe(5);
            this.animator.rotate(this.head, rad(-25), 0, rad(-25));
            this.animator.rotate(this.left_ear, 0, rad(25), 0);
            this.animator.rotate(this.right_ear, 0, rad(-25), 0);
            this.animator.rotate(this.trunk1, rad(-75), rad(25), 0);
            this.animator.rotate(this.trunk2, rad(-35), rad(10), 0);
            this.animator.move(this.trunk2, 0, -2, 0);
            this.animator.endKeyframe();
            this.animator.startKeyframe(5);
            this.animator.rotate(this.head, rad(-25), 0, rad(25));
            this.animator.rotate(this.left_ear, 0, rad(25), 0);
            this.animator.rotate(this.right_ear, 0, rad(-25), 0);
            this.animator.rotate(this.trunk1, rad(-75), rad(-25), 0);
            this.animator.rotate(this.trunk2, rad(-35), rad(-10), 0);
            this.animator.move(this.trunk2, 0, -2, 0);
            this.animator.endKeyframe();
        }
        this.animator.resetKeyframe(10);
        this.animator.setAnimation(EntityElephant.ANIMATION_CHARGE_PREPARE);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.body, rad(15), 0, 0);
        this.animator.rotate(this.head, rad(-30), 0, 0);
        this.animator.rotate(this.right_ear, 0, rad(-20), 0);
        this.animator.rotate(this.left_ear, 0, rad(20), 0);
        this.animator.rotate(this.left_arm, rad(-15), 0, rad(-15));
        this.animator.rotate(this.right_arm, rad(-15), 0, rad(15));
        this.animator.rotate(this.left_leg, rad(-15), 0, 0);
        this.animator.rotate(this.right_leg, rad(-15), 0, 0);
        this.animator.rotate(this.trunk1, rad(-15), 0, 0);
        this.animator.rotate(this.trunk2, rad(45), 0, 0);
        this.animator.move(this.right_arm, 0, -9, 0);
        this.animator.move(this.left_arm, 0, -9, 0);
        this.animator.move(this.left_leg, 0, -1, 0);
        this.animator.move(this.right_leg, 0, -1, 0);
        this.animator.move(this.head, 0, 2, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.move(this.body, 0, 6, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(10);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityElephant.ANIMATION_STOMP);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.body, rad(-35), 0, 0);
        this.animator.rotate(this.head, rad(-10), 0, 0);
        this.animator.rotate(this.left_leg, rad(35), 0, 0);
        this.animator.rotate(this.right_leg, rad(35), 0, 0);
        this.animator.rotate(this.left_arm, rad(35), rad(-15), 0);
        this.animator.rotate(this.right_arm, rad(35), rad(15), 0);
        this.animator.rotate(this.trunk1, rad(-15), 0, 0);
        this.animator.rotate(this.trunk2, rad(45), 0, 0);
        this.animator.rotate(this.tail, rad(45), 0, 0);
        this.animator.move(this.body, 0, -6, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.move(this.left_leg, 0, -1, 0);
        this.animator.move(this.right_leg, 0, -1, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(7);
        this.animator.resetKeyframe(3);
        this.animator.setAnimation(EntityElephant.ANIMATION_FLING);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.head, rad(15), 0, 0);
        this.animator.rotate(this.left_ear, 0, rad(25), 0);
        this.animator.rotate(this.right_ear, 0, rad(-25), 0);
        this.animator.rotate(this.trunk1, rad(10), 0, 0);
        this.animator.rotate(this.trunk2, rad(15), 0, 0);
        this.animator.move(this.head, 0, 3, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.head, 0, -2, -1);
        this.animator.rotate(this.head, rad(-45), 0, 0);
        this.animator.rotate(this.left_ear, 0, rad(25), 0);
        this.animator.rotate(this.right_ear, 0, rad(-25), 0);
        this.animator.rotate(this.trunk1, rad(-55), 0, 0);
        this.animator.rotate(this.trunk2, rad(-55), 0, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.resetKeyframe(8);
        this.animator.setAnimation(EntityElephant.ANIMATION_EAT);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-10), 0, 0);
        this.animator.rotate(this.trunk1, rad(-15), 0, 0);
        this.animator.rotate(this.trunk2, rad(-45), 0, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(8);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.rotate(this.trunk1, rad(-45), 0, 0);
        this.animator.rotate(this.trunk2, rad(120), 0, 0);
        this.animator.move(this.trunk1, 0, 0, -1);
        this.animator.move(this.trunk2, 0, -2, 1);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(9);
        this.animator.setAnimation(EntityElephant.ANIMATION_BREAKLEAVES);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-5), 0, 0);
        this.animator.rotate(this.left_ear, 0, rad(5), 0);
        this.animator.rotate(this.right_ear, 0, rad(-5), 0);
        this.animator.rotate(this.trunk1, rad(-40), 0, 0);
        this.animator.rotate(this.trunk2, rad(-60), 0, 0);
        this.animator.move(this.trunk2, 0, -2, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityElephant entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float standProgress = entity.prevStandProgress
                + (entity.standProgress - entity.prevStandProgress) * partialTick;
        this.progressRotationPrev(this.body, standProgress, rad(-60), 0, 0, 5f);
        this.progressRotationPrev(this.tail, standProgress, rad(60), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, standProgress, rad(60), rad(10), 0, 5f);
        this.progressRotationPrev(this.left_arm, standProgress, rad(60), rad(-10), 0, 5f);
        this.progressRotationPrev(this.right_leg, standProgress, rad(60), rad(-15), 0, 5f);
        this.progressRotationPrev(this.left_leg, standProgress, rad(60), rad(15), 0, 5f);
        this.progressPositionPrev(this.body, standProgress, 0, -9, 0, 5f);
        this.progressPositionPrev(this.right_arm, standProgress, 0, 0, 2, 5f);
        this.progressPositionPrev(this.left_arm, standProgress, 0, 0, 2, 5f);
        this.progressRotationPrev(this.tail, limbSwingAmount, rad(20), 0, 0, 1f);
        this.progressRotationPrev(this.right_arm, sitProgress, rad(-90), rad(10), 0, 5f);
        this.progressRotationPrev(this.left_arm, sitProgress, rad(-90), rad(-10), 0, 5f);
        this.progressRotationPrev(this.right_leg, sitProgress, rad(90), rad(5), 0, 5f);
        this.progressRotationPrev(this.left_leg, sitProgress, rad(90), rad(-5), 0, 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 14, 0, 5f);
        this.progressPositionPrev(this.right_arm, sitProgress, 0, 5, 5, 5f);
        this.progressPositionPrev(this.left_arm, sitProgress, 0, 5, 5, 5f);
        this.progressPositionPrev(this.right_leg, sitProgress, 0, 5, -3, 5f);
        this.progressPositionPrev(this.left_leg, sitProgress, 0, 5, -3, 5f);
        this.progressPositionPrev(this.head, sitProgress, 0, -3, 0, 5f);
        this.progressPositionPrev(this.trunk1, sitProgress, 0, -2, 0, 5f);
        this.progressPositionPrev(this.trunk2, sitProgress, 0, 1, 0, 5f);
        this.progressRotationPrev(this.trunk1, sitProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.trunk2, sitProgress, rad(60), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sitProgress, rad(50), 0, 0, 5f);
        this.swing(this.right_ear, idleSpeed, idleDegree, false, 1f, -0.1f, ageInTicks, 1);
        this.swing(this.left_ear, idleSpeed, idleDegree, true, 1f, -0.1f, ageInTicks, 1);
        this.walk(this.head, idleSpeed * 0.7f, idleDegree * 0.1f, false, -1f, 0.05f, ageInTicks, 1);
        this.walk(this.trunk1, idleSpeed * 0.4f, idleDegree * 0.7f, false, 0f, 0.1f, ageInTicks, 1);
        this.flap(this.trunk1, idleSpeed * 0.4f, idleDegree * 0.7f, false, 2f, 0f, ageInTicks, 1);
        this.walk(this.trunk2, idleSpeed * 0.4f, idleDegree * 0.35f, false, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.tail, idleSpeed, idleDegree * 0.7f, false, -1f, 0f, ageInTicks, 1);
        this.walk(this.right_arm, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_leg, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.head, walkSpeed, walkDegree * 0.1f, true, 0f, 0.2f, limbSwing, limbSwingAmount);
        this.walk(this.trunk1, walkSpeed, walkDegree * 0.1f, true, 0f, -0.1f, limbSwing, limbSwingAmount);
        this.walk(this.trunk2, walkSpeed, walkDegree * 0.1f, true, 0f, -0.3f, limbSwing, limbSwingAmount);
        this.swing(this.right_ear, walkSpeed, walkDegree * 0.34f, false, 1f, -0.01f, limbSwing,
                limbSwingAmount);
        this.swing(this.left_ear, walkSpeed, walkDegree * 0.34f, true, 1f, -0.01f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed * 2f, walkDegree * 2f, false, limbSwing, limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 2, this.head);
    }
}
