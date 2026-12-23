package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMoose;

import java.util.List;

/**
 * The mod's {@code ModelMoose} on the server: the same part tree, the eat-grass and attack
 * keyframes, its walk and idle poses and the jostle pose.
 */
final class MooseModel extends MobModel<EntityMoose> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6, -8, -4, 12, 15, 20, 37, 80)),
            "left_arm", List.of(MobGeometry.box(-2, 1, -2, 4, 21, 4, 19, 58)),
            "right_arm", List.of(MobGeometry.box(-2, 1, -2, 4, 21, 4, 19, 58, true)),
            "left_leg", List.of(MobGeometry.box(-2, 1, -3, 4, 21, 5, 0, 58)),
            "right_leg", List.of(MobGeometry.box(-2, 1, -3, 4, 21, 5, 0, 58, true)),
            "upper_body", List.of(MobGeometry.box(-7, -10, -13, 14, 18, 13, 52, 45)),
            "neck", List.of(MobGeometry.box(-4, -3, -6, 8, 9, 7, 45, 0)),
            "head", List.of(
                    MobGeometry.box(-3, -3, -15, 6, 7, 16, 51, 18),
                    MobGeometry.box(3, -12, -7, 18, 9, 14, 0, 34),
                    MobGeometry.box(-21, -12, -7, 18, 9, 14, 0, 34, true)),
            "left_ear", List.of(MobGeometry.box(-0.3f, -4, -0.5f, 2, 4, 1, 11, 0)),
            "right_ear", List.of(MobGeometry.box(-1.7f, -4, -0.5f, 2, 4, 1, 11, 0, true)),
            "beard", List.of(MobGeometry.box(0, 0, -4, 0, 6, 5, 0, 0))
    ));

    final Part root;
    final Part body;
    final Part left_arm;
    final Part right_arm;
    final Part left_leg;
    final Part right_leg;
    final Part upper_body;
    final Part neck;
    final Part head;
    final Part left_ear;
    final Part right_ear;
    final Part beard;
    private final MobAnimator animator = new MobAnimator();

    MooseModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -28.0f, 0.0f));
        this.left_arm = this.body.add(new Part("left_arm", 4.7f, 6.0f, -13.0f));
        this.right_arm = this.body.add(new Part("right_arm", -4.7f, 6.0f, -13.0f));
        this.left_leg = this.body.add(new Part("left_leg", 3.7f, 6.0f, 14.0f));
        this.right_leg = this.body.add(new Part("right_leg", -3.7f, 6.0f, 14.0f));
        this.upper_body = this.body.add(new Part("upper_body", 0.0f, -1.0f, -4.0f));
        this.neck = this.upper_body.add(new Part("neck", 0.0f, -6.0f, -14.0f));
        this.head = this.neck.add(new Part("head", 0.0f, 0.0f, -7.0f));
        this.left_ear = this.head.add(new Part("left_ear", 1.3f, -3.0f, 0.5f)
                .rotation(-0.3054f, -0.2618f, 0.3927f));
        this.right_ear = this.head.add(new Part("right_ear", -1.3f, -3.0f, 0.5f)
                .rotation(-0.3054f, 0.2618f, -0.3927f));
        this.beard = this.head.add(new Part("beard", 0.0f, 4.0f, 0.0f));
        this.init(this.root);
    }

    private void eatPose() {
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.move(this.body, 0, 2, 0);
        this.animator.rotate(this.left_leg, rad(-10), 0, 0);
        this.animator.rotate(this.right_leg, rad(-10), 0, 0);
        this.animator.rotate(this.left_arm, rad(-10), 0, rad(-10));
        this.animator.rotate(this.right_arm, rad(-10), 0, rad(10));
        this.animator.move(this.left_arm, 0.1f, -3, 0);
        this.animator.move(this.right_arm, -0.1f, -3, 0);
        this.animator.move(this.left_leg, 0, -0.2f, 0);
        this.animator.move(this.right_leg, 0, -0.2f, 0);
        this.animator.move(this.neck, 0, 1, 0);
    }

    private void animate(EntityMoose entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);

        this.animator.setAnimation(EntityMoose.ANIMATION_EAT_GRASS);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(50), 0, 0);
        this.animator.rotate(this.head, rad(4), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(70), 0, 0);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(50), 0, 0);
        this.animator.rotate(this.head, 0, 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(70), 0, 0);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(50), 0, 0);
        this.animator.rotate(this.head, 0, 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(70), 0, 0);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityMoose.ANIMATION_ATTACK);
        this.animator.startKeyframe(8);
        this.eatPose();
        this.animator.rotate(this.neck, rad(50), 0, 0);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.neck, rad(-34), 0, 0);
        this.animator.rotate(this.head, rad(-20), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);
    }

    void setupAnim(EntityMoose entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float jostleProgress = entity.prevJostleProgress
                + (entity.jostleProgress - entity.prevJostleProgress) * partialTick;
        float jostleAngle = entity.prevJostleAngle
                + (entity.getJostleAngle() - entity.prevJostleAngle) * partialTick;
        this.flap(this.beard, idleSpeed, idleDegree * 4, false, 0f, 0f, ageInTicks, 1);
        this.flap(this.left_ear, idleSpeed, idleDegree, false, 1f, -0.2f, ageInTicks, 1);
        this.flap(this.right_ear, idleSpeed, idleDegree, true, 1f, 0.2f, ageInTicks, 1);
        this.walk(this.neck, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.head, idleSpeed, -idleDegree, false, 0.5f, 0f, ageInTicks, 1);
        this.walk(this.body, walkSpeed, walkDegree * 0.05f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.neck, walkSpeed, walkDegree * 0.25f, true, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.head, walkSpeed, -walkDegree * 0.25f, true, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.right_arm, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.right_arm, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.left_arm, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.right_leg, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.right_leg, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.left_leg, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.progressRotationPrev(this.neck, jostleProgress, rad(7), 0, 0, 5f);
        this.progressRotationPrev(this.head, jostleProgress, rad(80), 0, 0, 5f);
        this.progressPositionPrev(this.neck, jostleProgress, 0, 0, 1, 5f);
        this.progressPositionPrev(this.head, jostleProgress, 0, 0, -1, 5f);
        if (jostleProgress > 0) {
            float yawAmount = jostleAngle / 57.295776f * 0.5f * jostleProgress * 0.2f;
            this.neck.rotateY(yawAmount);
            this.head.rotateY(yawAmount);
            this.head.rotateZ(yawAmount);
        } else {
            this.faceTarget(netHeadYaw, headPitch, 2, this.neck, this.head);
        }
    }
}
