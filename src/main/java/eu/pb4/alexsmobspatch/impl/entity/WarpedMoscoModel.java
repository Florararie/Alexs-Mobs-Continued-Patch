package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityWarpedMosco;

import java.util.List;

/**
 * The mod's {@code ModelWarpedMosco} on the server: the same part tree, its punch, slam, suck
 * and spit keyframes, its wing flight, side dashes, walking motion and head tracking.
 */
final class WarpedMoscoModel extends MobModel<EntityWarpedMosco> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-8, -10, -7, 16, 14, 14, 0, 31)),
            "back", List.of(MobGeometry.box(-5, -1, 0, 10, 10, 17, 44, 44)),
            "legfront_left", List.of(MobGeometry.box(-3.5f, -2, -3.5f, 7, 12, 7, 72, 86)),
            "kneefront_left", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 12, 5, 101, 81)),
            "legfront_right", List.of(MobGeometry.box(-3.5f, -2, -3.5f, 7, 12, 7, 72, 86, true)),
            "kneefront_right", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 12, 5, 101, 81, true)),
            "legback_left", List.of(MobGeometry.box(-3.5f, -2, -3.5f, 7, 12, 7, 72, 86)),
            "kneeback_left", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 12, 5, 101, 81)),
            "legback_right", List.of(MobGeometry.box(-3.5f, -2, -3.5f, 7, 12, 7, 72, 86, true)),
            "kneeback_right", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 12, 5, 101, 81, true)),
            "chest", List.of(MobGeometry.box(-12, -14, -8, 24, 14, 16, 0, 0)),
            "wingtop_left", List.of(MobGeometry.box(0, -11, 0, 33, 19, 0, 24, 109)),
            "wingtop_right", List.of(MobGeometry.box(-33, -11, 0, 33, 19, 0, 24, 109, true)),
            "wingbottom_left_r1", List.of(MobGeometry.box(0, -11, 0, 33, 19, 0, 24, 109)),
            "wingbottom_right_r1", List.of(MobGeometry.box(-33, -11, 0, 33, 19, 0, 24, 109, true)),
            "shoulder_left", List.of(MobGeometry.box(-4, -6, -6, 12, 12, 12, 0, 60)),
            "shoulderspikes_left", List.of(MobGeometry.box(-6.5f, -8, 0, 13, 16, 0, 101, 101)),
            "arm_left", List.of(MobGeometry.box(-5, 0, -7, 10, 11, 10, 71, 21)),
            "hand_left", List.of(MobGeometry.box(-4, 0, -7, 8, 12, 10, 0, 85)),
            "shoulder_right", List.of(MobGeometry.box(-8, -6, -6, 12, 12, 12, 0, 60, true)),
            "shoulderspikes_right", List.of(MobGeometry.box(-6.5f, -8, 0, 13, 16, 0, 101, 101, true)),
            "arm_right", List.of(MobGeometry.box(-5, 0, -7, 10, 11, 10, 71, 21, true)),
            "hand_right", List.of(MobGeometry.box(-4, 0, -7, 8, 12, 10, 0, 85, true)),
            "head", List.of(MobGeometry.box(-5, -5, -5, 10, 5, 10, 82, 43)),
            "antenna_left", List.of(MobGeometry.box(-1, -20, 0, 6, 20, 0, 102, 59)),
            "antenna_right", List.of(MobGeometry.box(-5, -20, 0, 6, 20, 0, 102, 59, true)),
            "proboscis_r1", List.of(MobGeometry.box(-1, 0, -15, 2, 1, 15, 37, 86))
    ));

    final Part root;
    final Part body;
    final Part back;
    final Part legfront_left;
    final Part kneefront_left;
    final Part legfront_right;
    final Part kneefront_right;
    final Part legback_left;
    final Part kneeback_left;
    final Part legback_right;
    final Part kneeback_right;
    final Part chest;
    final Part wingtop_left;
    final Part wingtop_right;
    final Part wingbottom_left;
    final Part wingbottom_left_r1;
    final Part wingbottom_right;
    final Part wingbottom_right_r1;
    final Part shoulder_left;
    final Part shoulderspikes_left;
    final Part arm_left;
    final Part hand_left;
    final Part shoulder_right;
    final Part shoulderspikes_right;
    final Part arm_right;
    final Part hand_right;
    final Part head;
    final Part antenna_left;
    final Part antenna_right;
    final Part proboscis;
    final Part proboscis_r1;
    private final MobAnimator animator = new MobAnimator();

    WarpedMoscoModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -24.0f, 0.0f));
        this.back = this.body.add(new Part("back", 0.0f, -4.0f, 7.0f)
                .rotation(-0.4363f, 0.0f, 0.0f));
        this.legfront_left = this.body.add(new Part("legfront_left", 5.5f, 2.0f, -4.5f)
                .rotation(0.0f, -0.5236f, 0.0f));
        this.kneefront_left = this.legfront_left.add(new Part("kneefront_left", 0.0f, 10.0f, 0.0f));
        this.legfront_right = this.body.add(new Part("legfront_right", -5.5f, 2.0f, -4.5f)
                .rotation(0.0f, 0.5236f, 0.0f));
        this.kneefront_right = this.legfront_right.add(new Part("kneefront_right", 0.0f, 10.0f, 0.0f));
        this.legback_left = this.body.add(new Part("legback_left", 5.5f, 2.0f, 5.5f)
                .rotation(0.0f, 0.6981f, 0.0f));
        this.kneeback_left = this.legback_left.add(new Part("kneeback_left", 0.0f, 10.0f, 0.0f));
        this.legback_right = this.body.add(new Part("legback_right", -5.5f, 2.0f, 5.5f)
                .rotation(0.0f, -0.6981f, 0.0f));
        this.kneeback_right = this.legback_right.add(new Part("kneeback_right", 0.0f, 10.0f, 0.0f));
        this.chest = this.body.add(new Part("chest", 0.0f, -10.0f, 0.0f));
        this.wingtop_left = this.chest.add(new Part("wingtop_left", 0.5f, -7.0f, 8.0f)
                .rotation(0.0f, -0.0873f, -0.2182f));
        this.wingtop_right = this.chest.add(new Part("wingtop_right", -0.5f, -7.0f, 8.0f)
                .rotation(0.0f, 0.0873f, 0.2182f));
        this.wingbottom_left = this.chest.add(new Part(null, 0.5f, -6.0f, 8.0f)
                .rotation(0.0f, -0.0873f, -0.2182f));
        this.wingbottom_left_r1 = this.wingbottom_left.add(new Part("wingbottom_left_r1",
                0.0f, 0.0f, 0.0f).rotation(0.0436f, 0.0f, 0.829f));
        this.wingbottom_right = this.chest.add(new Part(null, -0.5f, -6.0f, 8.0f)
                .rotation(0.0f, 0.0873f, 0.2182f));
        this.wingbottom_right_r1 = this.wingbottom_right.add(new Part("wingbottom_right_r1",
                0.0f, 0.0f, 0.0f).rotation(0.0436f, 0.0f, -0.829f));
        this.shoulder_left = this.chest.add(new Part("shoulder_left", 16.0f, -11.0f, 0.0f));
        this.shoulderspikes_left = this.shoulder_left.add(new Part("shoulderspikes_left",
                6.5f, -4.0f, 0.0f));
        this.arm_left = this.shoulder_left.add(new Part("arm_left", 1.1f, 6.0f, 2.0f));
        this.hand_left = this.arm_left.add(new Part("hand_left", 0.0f, 11.0f, 0.0f));
        this.shoulder_right = this.chest.add(new Part("shoulder_right", -16.0f, -11.0f, 0.0f));
        this.shoulderspikes_right = this.shoulder_right.add(new Part("shoulderspikes_right",
                -6.5f, -4.0f, 0.0f));
        this.arm_right = this.shoulder_right.add(new Part("arm_right", -1.2f, 6.0f, 2.0f));
        this.hand_right = this.arm_right.add(new Part("hand_right", 0.0f, 11.0f, 0.0f));
        this.head = this.chest.add(new Part("head", 0.0f, -14.0f, -1.0f));
        this.antenna_left = this.head.add(new Part("antenna_left", 2.0f, -5.0f, -5.0f)
                .rotation(-0.829f, 0.0f, 0.0f));
        this.antenna_right = this.head.add(new Part("antenna_right", -2.0f, -5.0f, -5.0f)
                .rotation(-0.829f, 0.0f, 0.0f));
        this.proboscis = this.head.add(new Part(null, 0.0f, -1.0f, -6.0f));
        this.proboscis_r1 = this.proboscis.add(new Part("proboscis_r1", 0.0f, -1.0f, 1.0f)
                .rotation(0.3054f, 0.0f, 0.0f));
        this.init(this.root);
    }

    private void suckPose() {
        this.animator.rotate(this.chest, rad(20), 0, 0);
        this.animator.rotate(this.head, rad(-60), 0, 0);
        this.animator.rotate(this.shoulder_left, rad(-100), rad(20), rad(-10));
        this.animator.rotate(this.shoulder_right, rad(-100), rad(-20), rad(10));
        this.animator.rotate(this.arm_right, rad(-20), 0, 0);
        this.animator.rotate(this.arm_left, rad(-20), 0, 0);
    }

    private void crouchPose() {
        this.animator.rotate(this.chest, rad(60), 0, 0);
        this.animator.rotate(this.body, rad(40), 0, 0);
        this.animator.rotate(this.head, rad(-60), 0, 0);
        this.animator.rotate(this.legfront_left, rad(-40), 0, 0);
        this.animator.rotate(this.legfront_right, rad(-40), 0, 0);
        this.animator.rotate(this.legback_left, rad(-40), 0, rad(-30));
        this.animator.rotate(this.legback_right, rad(-40), 0, rad(30));
        this.animator.rotate(this.shoulder_left, rad(-100), rad(20), rad(-10));
        this.animator.rotate(this.shoulder_right, rad(-100), rad(-20), rad(10));
        this.animator.rotate(this.arm_right, rad(-20), 0, 0);
        this.animator.rotate(this.arm_left, rad(-20), 0, 0);
        this.animator.move(this.legfront_left, 0, -3, 0);
        this.animator.move(this.legfront_right, 0, -3, 0);
        this.animator.move(this.legback_left, 0, 6, 0);
        this.animator.move(this.legback_right, 0, 6, 0);
        this.animator.move(this.shoulder_left, 0, -3, 0);
        this.animator.move(this.shoulder_right, 0, -3, 0);
        this.animator.move(this.body, 0, 0, 2);
    }

    private void animate(EntityWarpedMosco entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityWarpedMosco.ANIMATION_PUNCH_R);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.chest, 0, rad(40), 0);
        this.animator.rotate(this.shoulder_right, rad(40), rad(20), 0);
        this.animator.rotate(this.arm_right, rad(-80), 0, 0);
        this.animator.rotate(this.hand_right, rad(-30), 0, 0);
        this.animator.rotate(this.shoulder_left, rad(20), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(-20), 0);
        this.animator.rotate(this.chest, 0, rad(-40), 0);
        this.animator.rotate(this.head, 0, rad(30), 0);
        this.animator.rotate(this.shoulder_right, rad(-20), rad(20), rad(20));
        this.animator.rotate(this.arm_right, rad(-20), 0, 0);
        this.animator.rotate(this.hand_right, rad(-30), rad(-30), 0);
        this.animator.rotate(this.shoulder_left, rad(20), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityWarpedMosco.ANIMATION_PUNCH_L);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.chest, 0, rad(-40), 0);
        this.animator.rotate(this.shoulder_left, rad(40), rad(-20), 0);
        this.animator.rotate(this.arm_left, rad(-80), 0, 0);
        this.animator.rotate(this.hand_right, rad(-30), 0, 0);
        this.animator.rotate(this.shoulder_right, rad(20), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(20), 0);
        this.animator.rotate(this.chest, 0, rad(40), 0);
        this.animator.rotate(this.head, 0, rad(-30), 0);
        this.animator.rotate(this.shoulder_left, rad(-20), rad(-20), rad(-20));
        this.animator.rotate(this.arm_left, rad(-20), 0, 0);
        this.animator.rotate(this.hand_left, rad(-30), rad(30), 0);
        this.animator.rotate(this.shoulder_right, rad(20), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityWarpedMosco.ANIMATION_SLAM);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.chest, rad(-30), 0, 0);
        this.animator.rotate(this.shoulder_left, rad(-160), rad(20), rad(-10));
        this.animator.rotate(this.shoulder_right, rad(-160), rad(-20), rad(10));
        this.animator.rotate(this.arm_right, rad(-20), 0, 0);
        this.animator.rotate(this.arm_left, rad(-20), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.startKeyframe(5);
        this.crouchPose();
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(10);
        this.animator.setAnimation(EntityWarpedMosco.ANIMATION_SUCK);
        this.animator.startKeyframe(10);
        this.crouchPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(15);
        this.suckPose();
        this.animator.endKeyframe();
        for (int i = 0; i < 5; i++) {
            this.animator.startKeyframe(5);
            this.suckPose();
            this.animator.move(this.proboscis, 0, i % 2 == 0 ? -1 : 0, i % 2 == 0 ? 4 : 0);
            this.animator.endKeyframe();
        }
        this.animator.resetKeyframe(10);
        this.animator.setAnimation(EntityWarpedMosco.ANIMATION_SPIT);
        for (int i = 0; i < 4; i++) {
            this.animator.startKeyframe(5);
            this.animator.rotate(this.chest, rad(-25), 0, 0);
            this.animator.rotate(this.head, rad(-25), 0, 0);
            this.animator.endKeyframe();
            this.animator.startKeyframe(5);
            this.animator.rotate(this.chest, rad(20), 0, 0);
            this.animator.rotate(this.head, rad(-30), 0, 0);
            this.animator.endKeyframe();
        }
        this.animator.resetKeyframe(10);
    }

    void setupAnim(EntityWarpedMosco entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float flySpeed = 0.5f;
        float flyDegree = 0.5f;
        float walkSpeed = 0.5f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTicks = ageInTicks - entity.tickCount;
        float flyLeftProgress = entity.prevLeftFlyProgress
                + (entity.flyLeftProgress - entity.prevLeftFlyProgress) * partialTicks;
        float flyRightProgress = entity.prevFlyRightProgress
                + (entity.flyRightProgress - entity.prevFlyRightProgress) * partialTicks;
        float flyProgress = Math.max(flyLeftProgress, flyRightProgress);
        float walkProgress = (5f - flyProgress) * limbSwingAmount;
        this.walk(this.antenna_left, idleSpeed, idleDegree, false, 0, -0.1f, ageInTicks, 1);
        this.walk(this.antenna_right, idleSpeed, idleDegree, false, 0, -0.1f, ageInTicks, 1);
        this.walk(this.shoulder_left, idleSpeed, idleDegree, false, 0, -0.1f, ageInTicks, 1);
        this.walk(this.shoulder_right, idleSpeed, idleDegree, false, 0, -0.1f, ageInTicks, 1);
        this.flap(this.shoulder_left, idleSpeed, idleDegree * 0.5f, false, 0, -0.1f, ageInTicks, 1);
        this.flap(this.shoulder_right, idleSpeed, idleDegree * 0.5f, true, 0, -0.1f, ageInTicks, 1);
        this.walk(this.hand_left, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.hand_right, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.head, idleSpeed, idleDegree * 0.25f, false, -1, 0.05f, ageInTicks, 1);
        this.walk(this.chest, idleSpeed, idleDegree * 0.15f, false, -2, 0.05f, ageInTicks, 1);
        this.bob(this.body, idleSpeed, idleDegree * 5, false, ageInTicks, 1);
        this.walk(this.legfront_right, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.kneefront_right, idleSpeed, idleDegree, true, 1, -0.1f, ageInTicks, 1);
        this.walk(this.legfront_left, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.kneefront_left, idleSpeed, idleDegree, true, 1, -0.1f, ageInTicks, 1);
        this.walk(this.legback_right, idleSpeed, idleDegree, true, 1, -0.1f, ageInTicks, 1);
        this.walk(this.kneeback_right, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.walk(this.legback_left, idleSpeed, idleDegree, true, 1, -0.1f, ageInTicks, 1);
        this.walk(this.kneeback_left, idleSpeed, idleDegree, false, 1, -0.1f, ageInTicks, 1);
        this.progressRotationPrev(this.chest, walkProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.wingbottom_left, walkProgress, 0, rad(-50), 0, 5f);
        this.progressRotationPrev(this.wingbottom_right, walkProgress, 0, rad(50), 0, 5f);
        this.progressRotationPrev(this.wingtop_left, walkProgress, 0, rad(-50), 0, 5f);
        this.progressRotationPrev(this.wingtop_right, walkProgress, 0, rad(50), 0, 5f);
        this.progressRotationPrev(this.head, walkProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.back, walkProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.body, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.legback_left, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.legback_right, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.legfront_left, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.legfront_right, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.chest, flyLeftProgress, 0, rad(30), 0, 5f);
        this.progressRotationPrev(this.head, flyLeftProgress, 0, rad(-30), 0, 5f);
        this.progressRotationPrev(this.shoulder_left, flyLeftProgress, rad(-30), rad(-30), 0, 5f);
        this.progressRotationPrev(this.arm_left, flyLeftProgress, rad(-40), rad(10), 0, 5f);
        this.progressRotationPrev(this.hand_left, flyLeftProgress, rad(-30), rad(60), rad(20), 5f);
        this.progressRotationPrev(this.chest, flyRightProgress, 0, rad(-30), 0, 5f);
        this.progressRotationPrev(this.head, flyRightProgress, 0, rad(30), 0, 5f);
        this.progressRotationPrev(this.shoulder_right, flyRightProgress, rad(-30), rad(30), 0, 5f);
        this.progressRotationPrev(this.arm_right, flyRightProgress, rad(-40), rad(-10), 0, 5f);
        this.progressRotationPrev(this.hand_right, flyRightProgress, rad(-30), rad(-60), rad(-20), 5f);
        if (flyProgress <= 0f) {
            this.walk(this.kneefront_left, walkSpeed, walkDegree * 0.4f, true, 0, -0.1f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legfront_left, walkSpeed, walkDegree * 0.8f, false, 2.0f, -0.3f, limbSwing,
                    limbSwingAmount);
            this.walk(this.kneefront_right, walkSpeed, walkDegree * 0.4f, false, 0, 0.1f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legfront_right, walkSpeed, walkDegree * 0.8f, true, 2.0f, 0.3f, limbSwing,
                    limbSwingAmount);
            this.walk(this.kneeback_left, walkSpeed, walkDegree * 0.4f, false, 0, -0.1f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legback_left, walkSpeed, walkDegree * 0.8f, true, 2.0f, -0.3f, limbSwing,
                    limbSwingAmount);
            this.walk(this.kneeback_right, walkSpeed, walkDegree * 0.4f, true, 0, 0.1f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legback_right, walkSpeed, walkDegree * 0.8f, false, 2.0f, 0.3f, limbSwing,
                    limbSwingAmount);
            this.swing(this.chest, walkSpeed, walkDegree * 0.3f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.shoulder_left, walkSpeed, walkDegree * 0.6f, true, 0, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.shoulder_right, walkSpeed, walkDegree * 0.6f, false, 0, 0.0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.arm_left, walkSpeed, walkDegree * 0.6f, true, 0.6f, 0.9f, limbSwing,
                    limbSwingAmount);
            this.walk(this.arm_right, walkSpeed, walkDegree * 0.6f, false, 0.6f, -0.9f, limbSwing,
                    limbSwingAmount);
            this.walk(this.hand_left, walkSpeed, walkDegree * 0.6f, true, 0.6f, 0.3f, limbSwing,
                    limbSwingAmount);
            this.walk(this.hand_right, walkSpeed, walkDegree * 0.6f, false, 0.6f, -0.3f, limbSwing,
                    limbSwingAmount);
            this.swing(this.legfront_left, walkSpeed, walkDegree * 0.4f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.legfront_right, walkSpeed, walkDegree * 0.4f, true, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.legback_left, walkSpeed, walkDegree * 0.4f, true, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.legback_right, walkSpeed, walkDegree * 0.4f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.body, walkSpeed, walkDegree * 5, false, limbSwing, limbSwingAmount);
        } else {
            this.swing(this.wingbottom_left, flySpeed * 3.3f, flyDegree, true, 0, 0.2f, ageInTicks, 1);
            this.swing(this.wingbottom_right, flySpeed * 3.3f, flyDegree, false, 0, 0.2f, ageInTicks, 1);
            this.swing(this.wingtop_left, flySpeed * 3.3f, flyDegree * 1.3f, true, 1, 0.5f, ageInTicks, 1);
            this.swing(this.wingtop_right, flySpeed * 3.3f, flyDegree * 1.3f, false, 1, 0.5f,
                    ageInTicks, 1);
            this.bob(this.body, flySpeed, flyDegree * 5, false, ageInTicks, 1);
        }
        if (entity.getAnimation() != EntityWarpedMosco.ANIMATION_SUCK) {
            this.head.rotateY(netHeadYaw * 0.6f * (float) Math.PI / 180.0f);
            this.head.rotateX(headPitch * 0.9f * (float) Math.PI / 180.0f);
        }
    }
}
