package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTusklin;
import com.github.alexthe666.alexsmobs.citadel.animation.IAnimatedEntity;

import java.util.List;

/**
 * The mod's {@code ModelTusklin} on the server: the same part tree, rut, gore, fling and buck
 * animations and its walk and idle poses.
 */
final class TusklinModel extends MobModel<EntityTusklin> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-8, -7, 0, 16, 15, 15, 52, 56)),
            "leg_left", List.of(MobGeometry.box(-3, -1, -3, 6, 11, 7, 58, 0)),
            "leg_right", List.of(MobGeometry.box(-3, -1, -3, 6, 11, 7, 58, 0, true)),
            "torso", List.of(
                    MobGeometry.box(-9, -11, -20, 18, 20, 21, 0, 0),
                    MobGeometry.box(0, -16, -20, 0, 5, 10, 0, 0)),
            "arm_left", List.of(MobGeometry.box(-3, -1, -3, 6, 9, 6, 0, 71)),
            "arm_right", List.of(MobGeometry.box(-3, -1, -3, 6, 9, 6, 0, 71, true)),
            "head", List.of(
                    MobGeometry.box(-7, -3, -17, 14, 9, 19, 0, 42),
                    MobGeometry.box(0, 6, -16, 0, 3, 7, 52, 50),
                    MobGeometry.box(0, -10, -5, 0, 7, 7, 0, 42)),
            "tusk_left", List.of(
                    MobGeometry.box(-1, -11, -1.5f, 2, 11, 3, 48, 42),
                    MobGeometry.box(-1, -11, 1.5f, 2, 3, 4, 59, 42)),
            "tusk_right", List.of(
                    MobGeometry.box(-1, -11, -1.5f, 2, 11, 3, 48, 42, true),
                    MobGeometry.box(-1, -11, 1.5f, 2, 3, 4, 59, 42, true)),
            "earLeft_r1", List.of(MobGeometry.box(-1, -1, -3, 1, 5, 4, 68, 46)),
            "earLeft_r2", List.of(MobGeometry.box(0, -1, -3, 1, 5, 4, 68, 46, true))
    ));

    final Part root;
    final Part body;
    final Part leg_left;
    final Part leg_right;
    final Part torso;
    final Part arm_left;
    final Part arm_right;
    final Part head;
    final Part tusk_left;
    final Part tusk_right;
    final Part ear_left;
    final Part ear_right;
    final Part earLeft_r1;
    final Part earLeft_r2;
    private final MobAnimator animator = new MobAnimator();

    TusklinModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -18.0f, 1.0f));
        this.leg_left = this.body.add(new Part("leg_left", 6.0f, 8.0f, 13.0f));
        this.leg_right = this.body.add(new Part("leg_right", -6.0f, 8.0f, 13.0f));
        this.torso = this.body.add(new Part("torso", 0.0f, 0.0f, -1.0f));
        this.arm_left = this.torso.add(new Part("arm_left", 5.5f, 10.0f, -14.0f));
        this.arm_right = this.torso.add(new Part("arm_right", -5.5f, 10.0f, -14.0f));
        this.head = this.torso.add(new Part("head", 0.0f, -5.0f, -22.0f)
                .rotation(0.5236f, 0.0f, 0.0f));
        this.tusk_left = this.head.add(new Part("tusk_left", 8.0f, 2.0f, -13.5f));
        this.tusk_right = this.head.add(new Part("tusk_right", -8.0f, 2.0f, -13.5f));
        this.ear_left = this.head.add(new Part(null, 7.0f, 0.0f, -1.0f)
                .rotation(0.0f, 0.0f, -0.48f));
        this.earLeft_r1 = this.ear_left.add(new Part("earLeft_r1", 1.0f, 0.0f, 2.0f)
                .rotation(-0.3927f, 0.0f, 0.0f));
        this.ear_right = this.head.add(new Part(null, -7.0f, 0.0f, -1.0f)
                .rotation(0.0f, 0.0f, 0.48f));
        this.earLeft_r2 = this.ear_right.add(new Part("earLeft_r2", -1.0f, 0.0f, 2.0f)
                .rotation(-0.3927f, 0.0f, 0.0f));
        this.init(this.root);
    }

    private void animate(EntityTusklin entity) {
        this.animator.update(entity);

        this.animator.setAnimation(EntityTusklin.ANIMATION_RUT);
        this.animator.startKeyframe(4);
        this.animator.move(this.head, 0, 4, 0);
        this.animator.rotate(this.head, rad(30), 0, 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.move(this.head, -1, 3, 0);
        this.animator.rotate(this.head, rad(40), rad(30), 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.move(this.head, 1, 3, 0);
        this.animator.rotate(this.head, rad(40), rad(-30), 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.move(this.head, -1, 3, 0);
        this.animator.rotate(this.head, rad(40), rad(30), 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.move(this.head, 1, 3, 0);
        this.animator.rotate(this.head, rad(40), rad(-30), 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.move(this.head, -1, 3, 0);
        this.animator.rotate(this.head, rad(40), rad(30), 0);
        this.animator.rotate(this.ear_left, 0, 0, rad(-30));
        this.animator.rotate(this.ear_right, 0, 0, rad(30));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);

        this.animator.setAnimation(EntityTusklin.ANIMATION_GORE_L);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.leg_right, rad(-30), 0, 0);
        this.animator.rotate(this.leg_left, rad(-30), 0, 0);
        this.animator.rotate(this.arm_right, rad(-30), 0, 0);
        this.animator.rotate(this.arm_left, rad(-30), 0, 0);
        this.animator.move(this.head, 0, 2, -2);
        this.animator.rotate(this.head, rad(40), rad(-45), rad(-90));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -2);
        this.animator.rotate(this.head, rad(-20), rad(45), rad(60));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityTusklin.ANIMATION_GORE_R);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.leg_right, rad(-30), 0, 0);
        this.animator.rotate(this.leg_left, rad(-30), 0, 0);
        this.animator.rotate(this.arm_right, rad(-30), 0, 0);
        this.animator.rotate(this.arm_left, rad(-30), 0, 0);
        this.animator.move(this.head, 0, 2, -2);
        this.animator.rotate(this.head, rad(40), rad(45), rad(90));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -2);
        this.animator.rotate(this.head, rad(-20), rad(-45), rad(-60));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityTusklin.ANIMATION_FLING);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 1, -2);
        this.animator.move(this.arm_left, 0, -1, 0);
        this.animator.move(this.arm_right, 0, -1, 0);
        this.animator.move(this.leg_right, 0, 1, 0);
        this.animator.move(this.leg_left, 0, 1, 0);
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.leg_left, rad(-10), 0, 0);
        this.animator.rotate(this.leg_right, rad(-10), 0, 0);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.rotate(this.arm_right, rad(-50), 0, rad(20));
        this.animator.rotate(this.arm_left, rad(-50), 0, rad(-20));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-60), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityTusklin.ANIMATION_BUCK);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, -5, 3);
        this.animator.move(this.arm_left, 0, -1, 0);
        this.animator.move(this.arm_right, 0, -1, 0);
        this.animator.rotate(this.body, rad(-30), 0, 0);
        this.animator.rotate(this.leg_left, rad(30), 0, 0);
        this.animator.rotate(this.leg_right, rad(30), 0, 0);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.animator.rotate(this.arm_right, rad(30), 0, rad(-10));
        this.animator.rotate(this.arm_left, rad(30), 0, rad(10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, -5, -2);
        this.animator.move(this.arm_left, 0, -1, 0);
        this.animator.move(this.arm_right, 0, -1, 0);
        this.animator.rotate(this.body, rad(20), 0, 0);
        this.animator.rotate(this.leg_left, rad(-20), 0, 0);
        this.animator.rotate(this.leg_right, rad(-20), 0, 0);
        this.animator.rotate(this.head, rad(-60), 0, 0);
        this.animator.rotate(this.arm_right, rad(-20), 0, rad(-10));
        this.animator.rotate(this.arm_left, rad(-20), 0, rad(10));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityTusklin entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 1.0f;
        float walkDegree = 0.8f;
        float idleSpeed = 0.125f;
        float idleDegree = 0.5f;
        if (entity.isBaby()) {
            this.head.y -= 4.0f;
            this.head.z += 2.0f;
        }
        this.walk(this.head, idleSpeed * 0.4f, idleDegree * 0.2f, true, 1f, -0.01f, ageInTicks, 1);
        this.flap(this.ear_right, idleSpeed * 0.7f, idleDegree * 0.2f, false, 0f, -0.01f, ageInTicks, 1);
        this.flap(this.ear_left, idleSpeed * 0.7f, idleDegree * 0.2f, true, 0f, -0.01f, ageInTicks, 1);
        this.walk(this.leg_left, walkSpeed, walkDegree * 1.85f, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.leg_right, walkSpeed, walkDegree * 1.85f, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.arm_left, walkSpeed, walkDegree * 1.85f, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.arm_right, walkSpeed, walkDegree * 1.85f, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 4f, true, limbSwing, limbSwingAmount);
        this.bob(this.head, walkSpeed * 0.6f, walkDegree * 2f, true, limbSwing, limbSwingAmount);
        this.bob(this.ear_right, walkSpeed, walkDegree * -0.75f, true, limbSwing, limbSwingAmount);
        this.bob(this.ear_left, walkSpeed, walkDegree * -0.75f, true, limbSwing, limbSwingAmount);
        if (entity.getAnimation() == IAnimatedEntity.NO_ANIMATION) {
            this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        }
    }
}
