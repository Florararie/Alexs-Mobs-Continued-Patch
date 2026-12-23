package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityDropBear;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelDropBear} on the server: the same part tree, bite, swipe and jump up
 * animations, walking, upside-down fall and idle ear and nose flicks.
 */
final class DropBearModel extends MobModel<EntityDropBear> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6, -8, -7, 12, 13, 13, 0, 31)),
            "leg_left", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 8, 5, 0, 58)),
            "leg_right", List.of(MobGeometry.box(-2.5f, 0, -2.5f, 5, 8, 5, 0, 58, true)),
            "front_body", List.of(MobGeometry.box(-8, -8, -14, 16, 16, 14, 0, 0)),
            "head", List.of(MobGeometry.box(-5, -5, -9, 10, 8, 9, 42, 49)),
            "nose", List.of(MobGeometry.box(-1, -1.5f, -0.5f, 2, 3, 1, 0, 7)),
            "ear_left", List.of(
                    MobGeometry.box(-0.75f, -5.25f, -1.5f, 6, 6, 3, 21, 58),
                    MobGeometry.box(2.25f, 0.75f, -1.5f, 3, 3, 3, 0, 0)),
            "ear_right", List.of(
                    MobGeometry.box(-5.25f, -5.25f, -1.5f, 6, 6, 3, 21, 58, true),
                    MobGeometry.box(-5.25f, 0.75f, -1.5f, 3, 3, 3, 0, 0, true)),
            "jaw", List.of(MobGeometry.box(-5, 0, -9, 10, 4, 9, 47, 0)),
            "arm_left", List.of(MobGeometry.box(-1.75f, -3, -2.25f, 5, 14, 5, 56, 26)),
            "claws_left", List.of(MobGeometry.box(-3, 0, -2, 6, 2, 5, 61, 14)),
            "arm_right", List.of(MobGeometry.box(-3.25f, -3, -2.25f, 5, 14, 5, 56, 26, true)),
            "claws_right", List.of(MobGeometry.box(-3, 0, -2, 6, 2, 5, 61, 14, true))
    ));

    final Part root;
    final Part body;
    final Part leg_left;
    final Part leg_right;
    final Part front_body;
    final Part head;
    final Part nose;
    final Part ear_left;
    final Part ear_right;
    final Part jaw;
    final Part arm_left;
    final Part claws_left;
    final Part arm_right;
    final Part claws_right;
    private final MobAnimator animator = new MobAnimator();

    DropBearModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -13.0f, 8.0f));
        this.leg_left = this.body.add(new Part("leg_left", 3.4f, 5.0f, 2.5f));
        this.leg_right = this.body.add(new Part("leg_right", -3.4f, 5.0f, 2.5f));
        this.front_body = this.body.add(new Part("front_body", 0.0f, -2.0f, -7.0f));
        this.head = this.front_body.add(new Part("head", 0.0f, -1.0f, -14.0f));
        this.nose = this.head.add(new Part("nose", 0.0f, -0.5f, -9.5f));
        this.ear_left = this.head.add(new Part("ear_left", 2.75f, -2.75f, -3.5f));
        this.ear_right = this.head.add(new Part("ear_right", -2.75f, -2.75f, -3.5f));
        this.jaw = this.head.add(new Part("jaw", 0.0f, 1.0f, 0.0f));
        this.arm_left = this.front_body.add(new Part("arm_left", 6.75f, 3.0f, -8.75f));
        this.claws_left = this.arm_left.add(new Part("claws_left", 0.25f, 11.0f, -2.25f));
        this.arm_right = this.front_body.add(new Part("arm_right", -6.75f, 3.0f, -8.75f));
        this.claws_right = this.arm_right.add(new Part("claws_right", -0.25f, 11.0f, -2.25f));
        this.init(this.root);
    }

    private void animate(EntityDropBear entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityDropBear.ANIMATION_BITE);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.animator.rotate(this.jaw, rad(80), 0, 0);
        this.animator.move(this.head, 0, 0, 2f);
        this.animator.move(this.ear_left, 0, 0, -2f);
        this.animator.move(this.ear_right, 0, 0, -2f);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(1);
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(-5), 0, 0);
        this.animator.rotate(this.jaw, rad(10), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(1);

        this.animator.setAnimation(EntityDropBear.ANIMATION_SWIPE_L);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.front_body, 0, rad(10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(10f));
        this.animator.rotate(this.arm_left, rad(65f), 0, rad(-100f));
        this.animator.rotate(this.arm_right, rad(-15f), 0, rad(10f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.front_body, 0, rad(-20f), 0);
        this.animator.rotate(this.arm_left, rad(-90f), 0, rad(20f));
        this.animator.rotate(this.arm_right, rad(-15f), 0, rad(20f));
        this.animator.move(this.arm_left, 0, 0, -6f);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);

        this.animator.setAnimation(EntityDropBear.ANIMATION_SWIPE_R);
        this.animator.startKeyframe(7);
        this.animator.rotate(this.front_body, 0, rad(10f), 0);
        this.animator.rotate(this.head, 0, 0, rad(10f));
        this.animator.rotate(this.arm_right, rad(65f), 0, rad(100f));
        this.animator.rotate(this.arm_left, rad(-15f), 0, rad(-10f));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.front_body, 0, rad(-20f), 0);
        this.animator.rotate(this.arm_right, rad(-90f), 0, rad(-20f));
        this.animator.rotate(this.arm_left, rad(-15f), 0, rad(-20f));
        this.animator.move(this.arm_right, 0, 0, -6f);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);

        this.animator.setAnimation(EntityDropBear.ANIMATION_JUMPUP);
        this.animator.startKeyframe(10);
        this.animator.move(this.body, 0, 5, 0);
        this.animator.rotate(this.arm_right, 0, 0, rad(40f));
        this.animator.rotate(this.arm_left, 0, 0, rad(-40f));
        this.animator.rotate(this.leg_right, 0, 0, rad(40f));
        this.animator.rotate(this.leg_left, 0, 0, rad(-40f));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityDropBear entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float upsideDownProgress = entity.prevUpsideDownProgress
                + (entity.upsideDownProgress - entity.prevUpsideDownProgress)
                * (ageInTicks - entity.tickCount);
        float walkSpeed = 0.7f;
        float walkDegree = 0.7f;
        float idleSpeed = 0.2f;
        float idleDegree = 0.1f;
        float invert = upsideDownProgress > 0 ? -1f : 1f;
        this.progressPositionPrev(this.body, upsideDownProgress, 0, 1, 0, 5f);
        this.progressRotationPrev(this.body, upsideDownProgress, 0, 0,
                rad(180) * (entity.fallRotation ? -1f : 1f), 5f);
        this.walk(this.leg_left, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.bob(this.leg_left, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.leg_right, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.bob(this.leg_right, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.arm_right, walkSpeed, walkDegree, false, 0f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.arm_left, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.bob(this.arm_left, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.bob(this.arm_right, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.flap(this.front_body, walkSpeed, walkDegree * 0.2f, false, -2f, 0, limbSwing,
                limbSwingAmount);
        this.flap(this.head, walkSpeed, walkDegree * 0.2f, true, -2f, 0, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.flap(this.ear_right, walkSpeed, walkDegree * 0.2f, false, -1f, 0, limbSwing,
                limbSwingAmount);
        this.flap(this.ear_left, walkSpeed, walkDegree * 0.2f, true, -1f, 0, limbSwing,
                limbSwingAmount);
        this.flap(this.ear_right, idleSpeed, idleDegree, false, -1f, 0, ageInTicks, 1);
        this.flap(this.ear_left, idleSpeed, idleDegree, true, -1f, 0, ageInTicks, 1);
        this.flap(this.nose, idleSpeed * 0.5f, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.head.rotateY(netHeadYaw * 0.9f * invert * Mth.DEG_TO_RAD);
        this.head.rotateX(headPitch * 0.9f * invert * Mth.DEG_TO_RAD);
    }
}
