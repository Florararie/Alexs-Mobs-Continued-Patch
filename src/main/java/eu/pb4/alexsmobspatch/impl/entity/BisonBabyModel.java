package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBison;

import java.util.List;

/** The baby bison model, ported from the mod's {@code ModelBisonBaby}. */
final class BisonBabyModel extends MobModel<EntityBison> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.0f, -3.5f, -1.0f, 6.0f, 8.0f, 10.0f, 0, 19)),
            "torso", List.of(MobGeometry.box(-3.5f, -4.0f, -9.0f, 7.0f, 9.0f, 9.0f, 0, 0)),
            "left_arm", List.of(MobGeometry.box(-1.0f, 1.0f, -1.5f, 2.0f, 9.0f, 3.0f, 0, 38)),
            "right_arm", List.of(MobGeometry.box(-1.0f, 1.0f, -1.5f, 2.0f, 9.0f, 3.0f, 0, 38, true)),
            "head", List.of(MobGeometry.box(-2.5f, -3.0f, -8.0f, 5.0f, 6.0f, 9.0f, 24, 10)),
            "left_ear", List.of(MobGeometry.box(0.0f, -1.0f, -0.5f, 4.0f, 2.0f, 1.0f, 24, 0)),
            "right_ear", List.of(MobGeometry.box(-4.0f, -1.0f, -0.5f, 4.0f, 2.0f, 1.0f, 24, 0, true)),
            "tail", List.of(MobGeometry.box(-1.0f, -1.0f, 0.0f, 2.0f, 6.0f, 1.0f, 0, 0)),
            "left_leg", List.of(MobGeometry.box(-1.0f, 1.0f, -1.5f, 2.0f, 9.0f, 3.0f, 33, 26)),
            "right_leg", List.of(MobGeometry.box(-1.0f, 1.0f, -1.5f, 2.0f, 9.0f, 3.0f, 33, 26, true))));

    final Part body;
    final Part torso;
    final Part left_arm;
    final Part right_arm;
    final Part head;
    final Part left_ear;
    final Part right_ear;
    final Part tail;
    final Part left_leg;
    final Part right_leg;
    private final MobAnimator animator = new MobAnimator();

    BisonBabyModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -13.5f, 0.0f));
        torso = body.add(new Part("torso", 0.0f, -0.4f, 0.0f));
        left_arm = torso.add(new Part("left_arm", 2.4f, 3.9f, -6.5f));
        right_arm = torso.add(new Part("right_arm", -2.4f, 3.9f, -6.5f));
        head = torso.add(new Part("head", 0.0f, -2.1f, -9.0f));
        head.rotation(0.6981f, 0.0f, 0.0f);
        left_ear = head.add(new Part("left_ear", 2.5f, -2.6f, -0.3f));
        left_ear.rotation(-0.8378f, -1.3875f, 0.8727f);
        right_ear = head.add(new Part("right_ear", -2.5f, -2.6f, -0.3f));
        right_ear.rotation(-0.8378f, 1.3875f, -0.8727f);
        tail = body.add(new Part("tail", 0.0f, -1.5f, 9.0f));
        tail.rotation(0.2618f, 0.0f, 0.0f);
        left_leg = body.add(new Part("left_leg", 1.8f, 3.5f, 7.5f));
        right_leg = body.add(new Part("right_leg", -1.8f, 3.5f, 7.5f));
        init(root);
    }

    private void animate(EntityBison entity) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityBison.ANIMATION_EAT);
        for (int i = 0; i < 3; i++) {
            animator.startKeyframe(5);
            eatPose();
            animator.endKeyframe();
            animator.startKeyframe(5);
            eatPose();
            animator.move(head, 0, 1, 1);
            animator.rotate(head, rad(10), 0, 0);
            animator.endKeyframe();
        }
        animator.resetKeyframe(5);
    }

    private void eatPose() {
        animator.rotate(head, rad(-10), 0, 0);
        animator.rotate(torso, rad(15), 0, 0);
        animator.move(torso, 0, 0, 2);
        animator.rotate(left_arm, rad(-15), 0, 0);
        animator.rotate(right_arm, rad(-15), 0, 0);
        animator.move(left_arm, 0, -2.5f, 0);
        animator.move(right_arm, 0, -2.5f, 0);
        animator.move(head, 0, 4, 0);
    }

    @Override
    protected void setupAnim(EntityBison entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity);
        float walkSpeed = 0.4f;
        float walkDegree = 0.7f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        walk(right_arm, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
        walk(left_arm, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
        walk(right_leg, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
        walk(left_leg, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
        walk(tail, walkSpeed, walkDegree * 0.1f, true, 1.0f, -0.6f, limbSwing, limbSwingAmount);
        bob(body, walkSpeed, walkDegree, true, limbSwing, limbSwingAmount);
        bob(head, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
        swing(left_ear, idleSpeed, idleDegree * 0.5f, true, 3.0f, -0.2f, ageInTicks, 1);
        swing(right_ear, idleSpeed, idleDegree * 0.5f, true, 3.0f, 0.2f, ageInTicks, 1);
        walk(tail, idleSpeed, idleDegree, false, 1.0f, 0.1f, ageInTicks, 1);
        bob(head, idleSpeed, idleDegree, false, ageInTicks, 1);
        head.yRot += netHeadYaw * 0.75f * (float) Math.PI / 180.0f;
        head.xRot += headPitch * (float) Math.PI / 180.0f;
    }
}
