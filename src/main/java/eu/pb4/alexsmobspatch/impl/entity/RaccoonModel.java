package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRaccoon;

import java.util.List;

/**
 * The mod's {@code ModelRaccoon} on the server: the same part tree, the attack keyframes, and
 * the begging, standing, sitting and washing poses.
 */
final class RaccoonModel extends MobModel<EntityRaccoon> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5.5f, -4, -7.5f, 11, 8, 15, 0, 0)),
            "tail", List.of(MobGeometry.box(-3, -2, 0, 5, 5, 19, 0, 24)),
            "arm_left", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 0, 24)),
            "arm_right", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 0, 24, true)),
            "leg_left", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 9, 32)),
            "leg_right", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 9, 32, true)),
            "head", List.of(MobGeometry.box(-4.5f, -4, -4, 9, 7, 5, 30, 30)),
            "ear_left", List.of(MobGeometry.box(-1, -2, 0, 2, 2, 1, 9, 24)),
            "ear_right", List.of(MobGeometry.box(-1, -2, 0, 2, 2, 1, 9, 24, true)),
            "snout", List.of(MobGeometry.box(-2, -1.5f, -2, 4, 3, 3, 0, 0))
    ));

    final Part root;
    final Part body;
    final Part tail;
    final Part arm_left;
    final Part arm_right;
    final Part leg_left;
    final Part leg_right;
    final Part head;
    final Part ear_left;
    final Part ear_right;
    final Part snout;
    private final MobAnimator animator = new MobAnimator();

    RaccoonModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -11.0f, 0.5f));
        this.tail = this.body.add(new Part("tail", 0.5f, -1.0f, 7.5f));
        this.arm_left = this.body.add(new Part("arm_left", 3.0f, 4.0f, -5.5f));
        this.arm_right = this.body.add(new Part("arm_right", -3.0f, 4.0f, -5.5f));
        this.leg_left = this.body.add(new Part("leg_left", 3.0f, 4.0f, 6.5f));
        this.leg_right = this.body.add(new Part("leg_right", -3.0f, 4.0f, 6.5f));
        this.head = this.body.add(new Part("head", 0.0f, 0.5f, -8.5f));
        this.ear_left = this.head.add(new Part("ear_left", 3.5f, -4.0f, -2.0f));
        this.ear_right = this.head.add(new Part("ear_right", -3.5f, -4.0f, -2.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, 1.5f, -5.0f));
        this.init(this.root);
    }

    private void animate(EntityRaccoon entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityRaccoon.ANIMATION_ATTACK);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-20), 0, 0);
        this.animator.rotate(this.arm_right, rad(-120), 0, rad(30));
        this.animator.rotate(this.arm_left, rad(-40), 0, rad(-20));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-20), 0, 0);
        this.animator.rotate(this.arm_right, rad(-40), 0, rad(20));
        this.animator.rotate(this.arm_left, rad(-120), 0, rad(-30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-20), 0, 0);
        this.animator.rotate(this.arm_right, rad(-120), 0, rad(30));
        this.animator.rotate(this.arm_left, rad(-40), 0, rad(-20));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
    }

    void setupAnim(EntityRaccoon entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float partialTicks = ageInTicks - entity.tickCount;
        float normalProgress = 5f;
        float walkSpeed = 1f;
        float walkDegree = 0.8f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float runProgress = 5f * limbSwingAmount;
        float begProgress = entity.prevBegProgress
                + (entity.begProgress - entity.prevBegProgress) * partialTicks;
        float standProgress0 = entity.prevStandProgress
                + (entity.standProgress - entity.prevStandProgress) * partialTicks;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTicks;
        float standProgress = Math.max(Math.max(begProgress, standProgress0) - sitProgress, 0);
        float washProgress = entity.prevWashProgress
                + (entity.washProgress - entity.prevWashProgress) * partialTicks;
        this.progressRotationPrev(this.body, standProgress, rad(-70), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, standProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.arm_right, standProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, standProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, standProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.head, standProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.body, sitProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sitProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, sitProgress, rad(-75), 0, 0, 5f);
        this.progressRotationPrev(this.arm_right, sitProgress, rad(-75), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, sitProgress, rad(-80), rad(-20), 0, 5f);
        this.progressRotationPrev(this.leg_right, sitProgress, rad(-80), rad(20), 0, 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 4, 0, 5f);
        this.progressPositionPrev(this.leg_left, sitProgress, 1.5f, 1, 0, 5f);
        this.progressPositionPrev(this.leg_right, sitProgress, -1.5f, 1, 0, 5f);
        this.progressPositionPrev(this.arm_left, sitProgress, 0, 2.5f, 1, 5f);
        this.progressPositionPrev(this.arm_right, sitProgress, 0, 2.5f, 1, 5f);
        this.progressPositionPrev(this.head, standProgress, 0, -2f, 0, 5f);
        this.progressPositionPrev(this.body, standProgress, 0, -3f, 0, 5f);
        this.progressPositionPrev(this.leg_left, standProgress, 0, -2f, 0, 5f);
        this.progressPositionPrev(this.leg_right, standProgress, 0, -2f, 0, 5f);
        this.progressPositionPrev(this.arm_left, standProgress, 0, 1f, 0, 5f);
        this.progressPositionPrev(this.arm_right, standProgress, 0, 1f, 0, 5f);
        this.progressRotationPrev(this.tail, standProgress, rad(80), 0, 0, 5f);
        this.progressRotationPrev(this.body, normalProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.head, normalProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, normalProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.arm_right, normalProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, normalProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, normalProgress, rad(-10), 0, 0, 5f);
        this.progressPositionPrev(this.body, normalProgress, 0, 1f, 0, 5f);
        this.progressPositionPrev(this.arm_left, normalProgress, 0, -1.9f, 0, 5f);
        this.progressPositionPrev(this.arm_right, normalProgress, 0, -1.9f, 0, 5f);
        this.progressPositionPrev(this.leg_left, normalProgress, 0, 0f, -1, 5f);
        this.progressPositionPrev(this.leg_right, normalProgress, 0, 0f, -1, 5f);
        this.progressRotationPrev(this.tail, 5f - runProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.tail, runProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.ear_left, Math.max(runProgress, begProgress), rad(-20), 0,
                rad(20), 5f);
        this.progressRotationPrev(this.ear_right, Math.max(runProgress, begProgress), rad(-20), 0,
                rad(-20), 5f);
        this.progressRotationPrev(this.arm_right, begProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, begProgress, rad(-25), 0, 0, 5f);
        if (begProgress > 0) {
            this.walk(this.head, 0.7f, 0.2f, false, 2f, -0.2f, ageInTicks, begProgress * 0.2f);
            this.walk(this.arm_right, 0.7f, 1.2f, false, 0f, -1.0f, ageInTicks,
                    begProgress * 0.2f);
            this.flap(this.arm_right, 0.7f, 0.25f, false, -1f, 0.2f, ageInTicks,
                    begProgress * 0.2f);
            this.walk(this.arm_left, 0.7f, 1.2f, false, 0f, -1.0f, ageInTicks,
                    begProgress * 0.2f);
            this.flap(this.arm_left, 0.7f, 0.25f, true, -1f, 0.2f, ageInTicks,
                    begProgress * 0.2f);
        }
        this.progressRotationPrev(this.body, washProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, washProgress, rad(-90), 0, 0, 5f);
        this.progressRotationPrev(this.arm_right, washProgress, rad(-90), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, washProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, washProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.tail, washProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.head, washProgress, rad(15), 0, 0, 5f);
        this.progressPositionPrev(this.head, washProgress, 0, -3f, 0.4f, 5f);
        this.progressPositionPrev(this.body, washProgress, 0, 1.5f, -10, 5f);
        this.progressPositionPrev(this.arm_left, washProgress, 0, 1f, -1.4f, 5f);
        this.progressPositionPrev(this.arm_right, washProgress, 0, 1f, -1.4f, 5f);
        if (washProgress > 0) {
            this.arm_left.y -= (float) (-Math.abs(
                    Math.sin(ageInTicks * 0.5f) * washProgress * 0.2 * 1));
            this.arm_left.z -= (float) (-Math.abs(
                    Math.sin(ageInTicks * 0.25f) * washProgress * 0.2 * 3));
            this.arm_right.y -= (float) (-Math.abs(
                    Math.sin(ageInTicks * 0.5f) * washProgress * 0.2 * 1));
            this.arm_right.z -= (float) (-Math.abs(
                    Math.cos(ageInTicks * 0.25f) * washProgress * 0.2 * 3));
            this.swing(this.arm_right, 0.5f, 0.25f, false, 2f, -0.1f, ageInTicks,
                    washProgress * 0.2f);
            this.swing(this.arm_left, 0.5f, 0.25f, true, 2f, -0.1f, ageInTicks,
                    washProgress * 0.2f);
            float bodyFlap = (float) (Math.sin(ageInTicks * 0.5f) * washProgress * 0.2 * 0.15);
            this.body.rotateZ(bodyFlap);
            this.tail.rotateY(bodyFlap);
            this.head.rotateZ(-bodyFlap);
            this.leg_left.rotateZ(-bodyFlap);
            this.leg_right.rotateZ(-bodyFlap);
        } else {
            this.faceTarget(netHeadYaw, headPitch, 1.3f, this.head);
        }
        if (standProgress <= 0) {
            this.walk(this.arm_right, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.arm_left, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.swing(this.tail, idleSpeed, idleDegree, false, 2f, 0f, ageInTicks, 1);
        this.swing(this.body, walkSpeed, walkDegree * 0.3f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 1, false, 4f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leg_right, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leg_left, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
    }
}
