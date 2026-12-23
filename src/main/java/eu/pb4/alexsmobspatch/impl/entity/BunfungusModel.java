package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBunfungus;

import java.util.List;

/**
 * The mod's {@code ModelBunfungus} on the server: the same part tree, the eat, belly and slam
 * keyframes, sleeping, jumping, falling and interested poses and its walk and idle motion.
 */
final class BunfungusModel extends MobModel<EntityBunfungus> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-10, -10, -10, 20, 20, 19, 0, 0)),
            "belly", List.of(MobGeometry.box(-11, -7, -7.5f, 22, 14, 15, -2.0f, 64, 25, false)),
            "tail", List.of(MobGeometry.box(-3, -5, -1, 6, 6, 6, 60, 0)),
            "head", List.of(MobGeometry.box(-6, -5, -9, 12, 8, 13, 0, 66)),
            "left_brow", List.of(MobGeometry.box(-2.5f, -0.5f, 0, 5, 1, 0, 90, 2)),
            "right_brow", List.of(MobGeometry.box(-2.5f, -0.5f, 0, 5, 1, 0, 90, 2, true)),
            "shroom_cap", List.of(MobGeometry.box(-10, -5, -8, 20, 5, 20, 0, 40)),
            "left_ear", List.of(MobGeometry.box(-2, -12, -1, 4, 12, 2, 0, 0)),
            "right_ear", List.of(MobGeometry.box(-2, -12, -1, 4, 12, 2, 0, 0, true)),
            "snout", List.of(MobGeometry.box(-3, -1, -1, 6, 4, 2, 0, 40)),
            "snout_r1", List.of(MobGeometry.box(-4, 0, 0, 8, 2, 0, 0, 48)),
            "left_arm", List.of(MobGeometry.box(-2.5f, -1, -2.5f, 5, 8, 5, 51, 77)),
            "right_arm", List.of(MobGeometry.box(-2.5f, -1, -2.5f, 5, 8, 5, 51, 77, true)),
            "left_foot", List.of(MobGeometry.box(-3, -1, -15, 6, 4, 17, 64, 55)),
            "right_foot", List.of(MobGeometry.box(-3, -1, -15, 6, 4, 17, 64, 55, true))
    ));

    final Part root;
    final Part body;
    final Part belly;
    final Part tail;
    final Part head;
    final Part left_brow;
    final Part right_brow;
    final Part shroom_cap;
    final Part left_ear;
    final Part right_ear;
    final Part snout;
    final Part snout_r1;
    final Part left_arm;
    final Part right_arm;
    final Part left_leg;
    final Part left_foot;
    final Part right_leg;
    final Part right_foot;
    private final MobAnimator animator = new MobAnimator();

    BunfungusModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -13.0f, 0.0f));
        this.belly = this.body.add(new Part("belly", 0.0f, 4.0f, -4.3f));
        this.tail = this.body.add(new Part("tail", 0.0f, 10.0f, 9.0f));
        this.head = this.body.add(new Part("head", 0.0f, -10.0f, -6.0f));
        this.left_brow = this.head.add(new Part("left_brow", 3.5f, -3.5f, -9.1f));
        this.right_brow = this.head.add(new Part("right_brow", -3.5f, -3.5f, -9.1f));
        this.shroom_cap = this.head.add(new Part("shroom_cap", 0.0f, -5.0f, -4.0f));
        this.left_ear = this.shroom_cap.add(new Part("left_ear", 3.0f, -4.0f, 1.0f)
                .rotation(0.0f, -0.6981f, 0.2182f));
        this.right_ear = this.shroom_cap.add(new Part("right_ear", -3.0f, -4.0f, 1.0f)
                .rotation(0.0f, 0.6981f, -0.2182f));
        this.snout = this.head.add(new Part("snout", 0.0f, 0.0f, -10.0f));
        this.snout_r1 = this.snout.add(new Part("snout_r1", 0.0f, 0.0f, -1.0f)
                .rotation(-0.1309f, 0.0f, 0.0f));
        this.left_arm = this.body.add(new Part("left_arm", 9.5f, -4.0f, -9.5f)
                .rotation(0.0f, 0.0f, 0.1745f));
        this.right_arm = this.body.add(new Part("right_arm", -9.5f, -4.0f, -9.5f)
                .rotation(0.0f, 0.0f, -0.1745f));
        this.left_leg = this.body.add(new Part(null, 6.0f, 2.0f, 0.0f));
        this.left_foot = this.left_leg.add(new Part("left_foot", 0.0f, 8.0f, 0.0f)
                .rotation(0.0f, -1.1345f, 0.0f));
        this.right_leg = this.body.add(new Part(null, -6.0f, 2.0f, 0.0f));
        this.right_foot = this.right_leg.add(new Part("right_foot", 0.0f, 8.0f, 0.0f)
                .rotation(0.0f, 1.1345f, 0.0f));
        this.init(this.root);
    }

    private void animate(EntityBunfungus entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityBunfungus.ANIMATION_EAT);
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(30), 0, 0);
        this.animator.rotate(this.right_arm, rad(-140), rad(-20), rad(70));
        this.animator.rotate(this.left_arm, rad(-140), rad(20), rad(-70));
        this.animator.move(this.head, 0, -2, -1);
        this.animator.move(this.right_arm, 1, 2, 0);
        this.animator.move(this.left_arm, -1, 2, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.rotate(this.right_arm, rad(-140), rad(-10), rad(70));
        this.animator.rotate(this.left_arm, rad(-140), rad(10), rad(-70));
        this.animator.move(this.head, 0, -2, -1);
        this.animator.move(this.right_arm, 1, 2, 0);
        this.animator.move(this.left_arm, -1, 2, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(30), 0, 0);
        this.animator.rotate(this.right_arm, rad(-140), rad(-20), rad(70));
        this.animator.rotate(this.left_arm, rad(-140), rad(20), rad(-70));
        this.animator.move(this.head, 0, -2, -1);
        this.animator.move(this.right_arm, 1, 2, 0);
        this.animator.move(this.left_arm, -1, 2, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.rotate(this.right_arm, rad(-140), rad(-10), rad(70));
        this.animator.rotate(this.left_arm, rad(-140), rad(10), rad(-70));
        this.animator.move(this.head, 0, -2, -1);
        this.animator.move(this.right_arm, 1, 2, 0);
        this.animator.move(this.left_arm, -1, 2, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);
        this.animator.endKeyframe();
        this.animator.setAnimation(EntityBunfungus.ANIMATION_BELLY);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.rotate(this.body, rad(-20), 0, 0);
        this.animator.rotate(this.right_arm, rad(-120), rad(30), rad(-10));
        this.animator.rotate(this.left_arm, rad(-120), rad(-30), rad(10));
        this.animator.move(this.belly, 0, 0, -10);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityBunfungus.ANIMATION_SLAM);
        this.animator.startKeyframe(5);
        this.animator.move(this.root, 0, 0, -20);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityBunfungus entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float walkSpeed = 0.7f;
        float walkDegree = 2f;
        float partialTicks = ageInTicks - entity.tickCount;
        float sleepProgress = entity.prevSleepProgress
                + (entity.sleepProgress - entity.prevSleepProgress) * partialTicks;
        float fallProgress = entity.prevReboundProgress
                + (entity.reboundProgress - entity.prevReboundProgress) * partialTicks;
        float jumpProgress = Math.max(0, entity.prevJumpProgress
                + (entity.jumpProgress - entity.prevJumpProgress) * partialTicks - fallProgress);
        float interestedProgress = entity.prevInterestedProgress
                + (entity.interestedProgress - entity.prevInterestedProgress) * partialTicks;
        float walkMod = 1f - (Math.max(jumpProgress, fallProgress) * 0.2f);
        float limbSwingMod = Math.min(limbSwingAmount, 0.38f) * walkMod;
        this.progressRotationPrev(this.body, sleepProgress, rad(90), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sleepProgress, rad(-70), 0, 0, 5f);
        this.progressRotationPrev(this.right_ear, sleepProgress, rad(50), rad(80), 0, 5f);
        this.progressRotationPrev(this.left_ear, sleepProgress, rad(50), rad(-80), 0, 5f);
        this.progressRotationPrev(this.head, sleepProgress, rad(-95), 0, rad(-5), 5f);
        this.progressRotationPrev(this.left_arm, sleepProgress, rad(-170), rad(-10), rad(35), 5f);
        this.progressRotationPrev(this.right_arm, sleepProgress, rad(-170), rad(10), rad(-35), 5f);
        this.progressRotationPrev(this.left_foot, sleepProgress, rad(70), rad(-30), 0, 5f);
        this.progressRotationPrev(this.right_foot, sleepProgress, rad(70), rad(30), 0, 5f);
        this.progressPositionPrev(this.body, sleepProgress, 0, 3, 0, 5f);
        this.progressPositionPrev(this.left_leg, sleepProgress, 0, 0, -8, 5f);
        this.progressPositionPrev(this.right_leg, sleepProgress, 0, 0, -8, 5f);
        this.progressPositionPrev(this.left_arm, sleepProgress, 0, -3, 2, 5f);
        this.progressPositionPrev(this.right_arm, sleepProgress, 0, -3, 2, 5f);
        this.progressPositionPrev(this.head, sleepProgress, 0, -3, -1, 5f);
        this.progressRotationPrev(this.left_foot, limbSwingMod, 0, rad(40), 0, 0.38f);
        this.progressRotationPrev(this.right_foot, limbSwingMod, 0, rad(-40), 0, 0.38f);
        this.progressRotationPrev(this.left_ear, limbSwingMod, rad(-30), rad(30), 0, 0.38f);
        this.progressRotationPrev(this.right_ear, limbSwingMod, rad(-30), rad(-30), 0, 0.38f);
        this.progressRotationPrev(this.body, jumpProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot, jumpProgress, rad(70), rad(40), 0, 5f);
        this.progressRotationPrev(this.right_foot, jumpProgress, rad(70), rad(-40), 0, 5f);
        this.progressRotationPrev(this.right_arm, jumpProgress, rad(-70), rad(40), 0, 5f);
        this.progressRotationPrev(this.left_arm, jumpProgress, rad(-70), rad(-40), 0, 5f);
        this.progressPositionPrev(this.body, jumpProgress, 0, -3, 0, 5f);
        this.progressPositionPrev(this.head, jumpProgress, 0, -1, 3, 5f);
        this.progressRotationPrev(this.body, fallProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.left_foot, fallProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.right_foot, fallProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, fallProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.head, fallProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, fallProgress, rad(-130), rad(20), 0, 5f);
        this.progressRotationPrev(this.left_arm, fallProgress, rad(-130), rad(-20), 0, 5f);
        this.progressPositionPrev(this.body, fallProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.left_foot, fallProgress, 0, 1, -1, 5f);
        this.progressPositionPrev(this.right_foot, fallProgress, 0, 1, -1, 5f);
        this.progressRotationPrev(this.head, interestedProgress, 0, rad(-20), rad(-10), 5f);
        this.progressRotationPrev(this.right_brow, interestedProgress, 0, 0, rad(10), 5f);
        this.progressPositionPrev(this.right_brow, interestedProgress, -0.5f, -0.75f, 0, 5f);
        this.progressPositionPrev(this.left_brow, interestedProgress, 0, 0.5f, 0, 5f);
        if (sleepProgress == 0) {
            this.faceTarget(netHeadYaw, headPitch, 1.3f, this.head);
        }
        this.flap(this.left_ear, idleSpeed, idleDegree, false, 1f, 0.2f, ageInTicks, 1);
        this.flap(this.right_ear, idleSpeed, idleDegree, true, 1f, 0.2f, ageInTicks, 1);
        this.swing(this.left_ear, idleSpeed, idleDegree, false, 2f, 0.2f, ageInTicks, 1);
        this.swing(this.right_ear, idleSpeed, idleDegree, true, 2f, 0.2f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed, idleDegree, false, 2f, 0.2f, ageInTicks, 1);
        this.walk(this.right_arm, idleSpeed, idleDegree, false, -2f, -0.1f, ageInTicks, 1);
        this.walk(this.left_arm, idleSpeed, idleDegree, false, -2f, -0.1f, ageInTicks, 1);
        this.flap(this.snout_r1, idleSpeed * 8, idleDegree, false, -2f, 0f, ageInTicks, 1);
        this.flap(this.body, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing,
                limbSwingMod);
        this.swing(this.body, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing, limbSwingMod);
        this.swing(this.right_foot, walkSpeed, walkDegree * 0.5f, false, -2.5f, 0f, limbSwing,
                limbSwingMod);
        this.swing(this.left_foot, walkSpeed, walkDegree * 0.5f, false, -2.5f, 0f, limbSwing,
                limbSwingMod);
        this.left_foot.rotateX(-(this.left_leg.xRot + this.body.xRot));
        this.left_foot.rotateZ(-this.body.zRot);
        this.right_foot.rotateX(-(this.right_leg.xRot + this.body.xRot));
        this.right_foot.rotateZ(-this.body.zRot);
        this.left_leg.y += 2f * (float) (Math.sin(limbSwing * walkSpeed + 2.5)
                * limbSwingMod * walkDegree - limbSwingMod * walkDegree);
        this.right_leg.y += 2f * (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5)
                * limbSwingMod * walkDegree - limbSwingMod * walkDegree);
        this.flap(this.head, walkSpeed, walkDegree * 0.5f, true, 0f, 0f, limbSwing, limbSwingMod);
        this.swing(this.head, walkSpeed, walkDegree * 0.5f, true, 1f, 0f, limbSwing, limbSwingMod);
        this.flap(this.tail, walkSpeed, walkDegree * 0.5f, true, 0f, 0f, limbSwing, limbSwingMod);
        this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, 2f, 0f, limbSwing,
                limbSwingMod);
    }
}
