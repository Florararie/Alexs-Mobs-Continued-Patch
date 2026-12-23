package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeaBear;

import java.util.List;

/**
 * The mod's {@code ModelSeaBear} on the server: the same sprawling bear with its swim and land
 * poses and the point and swipe animations.
 */
final class SeaBearModel extends MobModel<EntitySeaBear> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-8, -13, -20, 16, 28, 41, 0, 0),
                    MobGeometry.box(0, -22, -19, 0, 9, 39, 0, 70)),
            "head", List.of(MobGeometry.box(-5, -5, -6, 10, 10, 8, 0, 0)),
            "snout", List.of(MobGeometry.box(-2, 0, -5, 4, 5, 5, 21, 19)),
            "right_ear", List.of(MobGeometry.box(-1.5f, -2, -1, 3, 2, 2, 11, 19)),
            "left_ear", List.of(MobGeometry.box(-1.5f, -2, -1, 3, 2, 2, 11, 19, true)),
            "tail", List.of(MobGeometry.box(0, -13, 0, 0, 25, 17, 79, 70)),
            "left_arm", List.of(
                    MobGeometry.box(-1, 0, -5, 2, 13, 9, 0, 70),
                    MobGeometry.box(0, 13, -5, 0, 1, 9, 0, 19)),
            "right_arm", List.of(
                    MobGeometry.box(-1, 0, -5, 2, 13, 9, 0, 70, true),
                    MobGeometry.box(0, 13, -5, 0, 1, 9, 0, 19, true)),
            "left_leg", List.of(
                    MobGeometry.box(-1, 0, -3, 1, 8, 6, 40, 70),
                    MobGeometry.box(0, 8, -3, 0, 1, 6, 15, 30)),
            "right_leg", List.of(
                    MobGeometry.box(0, 0, -3, 1, 8, 6, 40, 70, true),
                    MobGeometry.box(0, 8, -3, 0, 1, 6, 15, 30, true))
    ));

    final Part body;
    final Part head;
    final Part snout;
    final Part rightEar;
    final Part leftEar;
    final Part tail;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;
    private final MobAnimator animator = new MobAnimator();

    SeaBearModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -15.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, 6.2f, -22.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, 0.0f, -6.0f));
        this.rightEar = this.head.add(new Part("right_ear", -3.5f, -5.0f, -3.0f));
        this.leftEar = this.head.add(new Part("left_ear", 3.5f, -5.0f, -3.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, 1.0f, 21.0f));
        this.leftArm = this.body.add(new Part("left_arm", 6.6f, 15.0f, -10.0f));
        this.rightArm = this.body.add(new Part("right_arm", -6.6f, 15.0f, -10.0f));
        this.leftLeg = this.body.add(new Part("left_leg", 7.7f, 15.0f, 16.0f));
        this.rightLeg = this.body.add(new Part("right_leg", -7.7f, 15.0f, 16.0f));
        this.init(root);
    }

    private void animate(EntitySeaBear entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntitySeaBear.ANIMATION_POINT);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(50), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(-10), 0);
        this.animator.rotate(this.head, 0, rad(10), 0);
        this.animator.rotate(this.tail, 0, rad(10), 0);
        this.animator.move(this.rightArm, 1, 0, -5);
        this.animator.rotate(this.rightArm, rad(-110), rad(10), rad(-10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(-10), 0);
        this.animator.rotate(this.head, 0, rad(10), 0);
        this.animator.rotate(this.tail, 0, rad(10), 0);
        this.animator.move(this.rightArm, 1, 0, -7);
        this.animator.rotate(this.rightArm, rad(-90), rad(10), rad(-10));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntitySeaBear.ANIMATION_ATTACK);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(-20), 0);
        this.animator.rotate(this.head, 0, rad(20), 0);
        this.animator.rotate(this.tail, 0, rad(20), 0);
        this.animator.move(this.rightArm, 1, 0, -5);
        this.animator.rotate(this.rightArm, rad(-110), rad(10), rad(-10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(20), 0);
        this.animator.rotate(this.head, 0, rad(-20), 0);
        this.animator.rotate(this.tail, 0, rad(-20), 0);
        this.animator.move(this.leftArm, -1, 0, -5);
        this.animator.rotate(this.leftArm, rad(-110), rad(-10), rad(10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(-20), 0);
        this.animator.rotate(this.head, 0, rad(20), 0);
        this.animator.rotate(this.tail, 0, rad(20), 0);
        this.animator.move(this.rightArm, 1, 0, -5);
        this.animator.rotate(this.rightArm, rad(-110), rad(10), rad(-10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(20), 0);
        this.animator.rotate(this.head, 0, rad(-20), 0);
        this.animator.rotate(this.tail, 0, rad(-20), 0);
        this.animator.move(this.leftArm, -1, 0, -5);
        this.animator.rotate(this.leftArm, rad(-110), rad(-10), rad(10));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntitySeaBear entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float idleSpeed = 0.14f;
        float idleDegree = 0.25f;
        float swimSpeed = 0.8f;
        float swimDegree = 0.75f;
        float partialTick = ageInTicks - entity.tickCount;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(-90), 5f);
        this.progressPositionPrev(this.body, landProgress, 0, 8, 0, 5f);

        this.flap(this.leftArm, idleSpeed, idleDegree, true, 1f, 0.1f, ageInTicks, 1);
        this.flap(this.rightArm, idleSpeed, idleDegree, false, 1f, 0.1f, ageInTicks, 1);
        this.flap(this.leftLeg, idleSpeed, idleDegree, true, 3f, 0.1f, ageInTicks, 1);
        this.flap(this.rightLeg, idleSpeed, idleDegree, false, 3f, 0.1f, ageInTicks, 1);
        this.swing(this.tail, idleSpeed, idleDegree, true, 5f, 0.0f, ageInTicks, 1);
        this.bob(this.body, idleSpeed, idleDegree * 2f, false, ageInTicks, 1);
        this.walk(this.body, swimSpeed, swimDegree * 0.1f, false, -3f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.body, swimSpeed, swimDegree * 0.2f, false, 2f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.head, swimSpeed, swimDegree * 0.2f, true, 2f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftArm, swimSpeed, swimDegree * 0.3f, false, -3f, 0.1f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightArm, swimSpeed, swimDegree * 0.3f, false, -3f, 0.1f, limbSwing,
                limbSwingAmount);
        this.flap(this.leftArm, swimSpeed, swimDegree, true, 0f, 0.4f, limbSwing, limbSwingAmount);
        this.flap(this.rightArm, swimSpeed, swimDegree, false, 0f, 0.4f, limbSwing,
                limbSwingAmount);
        this.flap(this.leftLeg, swimSpeed, swimDegree, true, 2f, 0.2f, limbSwing, limbSwingAmount);
        this.flap(this.rightLeg, swimSpeed, swimDegree, false, 2f, 0.2f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail, swimSpeed, swimDegree * 1.2f, true, 4f, 0f, limbSwing,
                limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1.0f, this.head);
    }
}
