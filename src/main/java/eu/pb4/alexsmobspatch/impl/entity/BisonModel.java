package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBison;

import java.util.List;

/** The adult bison model, ported from the mod's {@code ModelBison}. */
final class BisonModel extends MobModel<EntityBison> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-9.0f, -11.0f, -1.0f, 18.0f, 20.0f, 19.0f, 0, 54)),
            "left_leg", List.of(MobGeometry.box(-3.0f, 4.0f, -3.0f, 6.0f, 14.0f, 7.0f, 75, 80)),
            "right_leg", List.of(MobGeometry.box(-3.0f, 4.0f, -3.0f, 6.0f, 14.0f, 7.0f, 75, 80, true)),
            "tail_r1", List.of(MobGeometry.box(-1.5f, 0.0f, 0.0f, 3.0f, 14.0f, 0.0f, 0, 54)),
            "torso", List.of(MobGeometry.box(-10.0f, -14.0f, -28.0f, 20.0f, 27.0f, 26.0f, 0, 0)),
            "head", List.of(
                    MobGeometry.box(-4.0f, 0.0f, -8.0f, 8.0f, 15.0f, 10.0f, 76, 54),
                    MobGeometry.box(-6.0f, -6.0f, -9.9f, 12.0f, 10.0f, 12.0f, 67, 0)),
            "horn_r1", List.of(
                    MobGeometry.box(-1.0f, -4.5f, -1.0f, 2.0f, 7.0f, 2.0f, 0, 0, true),
                    MobGeometry.box(1.0f, -0.5f, -1.0f, 3.0f, 3.0f, 2.0f, 11, 1, true),
                    MobGeometry.box(10.0f, -0.5f, -1.0f, 3.0f, 3.0f, 2.0f, 11, 1),
                    MobGeometry.box(13.0f, -4.5f, -1.0f, 2.0f, 7.0f, 2.0f, 0, 0)),
            "left_ear", List.of(MobGeometry.box(0.0f, -1.0f, 0.0f, 5.0f, 2.0f, 1.0f, 0, 23)),
            "right_ear", List.of(MobGeometry.box(-5.0f, -1.0f, 0.0f, 5.0f, 2.0f, 1.0f, 0, 23, true)),
            "beard", List.of(MobGeometry.box(0.0f, -5.0f, -5.0f, 0.0f, 13.0f, 10.0f, 0, 0)),
            "left_arm", List.of(MobGeometry.box(-3.0f, 3.0f, -3.0f, 5.0f, 13.0f, 5.0f, 93, 23)),
            "right_arm", List.of(MobGeometry.box(-2.0f, 3.0f, -3.0f, 5.0f, 13.0f, 5.0f, 93, 23, true))));

    final Part body;
    final Part left_leg;
    final Part right_leg;
    final Part tail;
    final Part tail_r1;
    final Part torso;
    final Part head;
    final Part horn_r1;
    final Part left_ear;
    final Part right_ear;
    final Part beard;
    final Part left_arm;
    final Part right_arm;
    private final MobAnimator animator = new MobAnimator();

    BisonModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -23.0f, 4.0f));
        left_leg = body.add(new Part("left_leg", 5.8f, 5.0f, 14.0f));
        right_leg = body.add(new Part("right_leg", -5.8f, 5.0f, 14.0f));
        tail = body.add(new Part(null, 0.0f, -6.0f, 18.0f));
        tail_r1 = tail.add(new Part("tail_r1", 0.0f, 0.0f, 0.0f));
        tail_r1.rotation(0.0436f, 0.0f, 0.0f);
        torso = body.add(new Part("torso", 0.0f, -3.0f, 1.0f));
        head = torso.add(new Part("head", 0.0f, 0.0f, -27.0f));
        head.rotation(-0.2618f, 0.0f, 0.0f);
        horn_r1 = head.add(new Part("horn_r1", -7.0f, 0.5f, -5.0f));
        horn_r1.rotation(0.3927f, 0.0f, 0.0f);
        left_ear = head.add(new Part("left_ear", 4.0f, 3.0f, -3.0f));
        left_ear.rotation(0.0f, -0.6981f, 0.4363f);
        right_ear = head.add(new Part("right_ear", -4.0f, 3.0f, -3.0f));
        right_ear.rotation(0.0f, 0.6981f, -0.4363f);
        beard = head.add(new Part("beard", 0.0f, 15.0f, 1.0f));
        beard.rotation(0.2182f, 0.0f, 0.0f);
        left_arm = torso.add(new Part("left_arm", 7.8f, 10.0f, -15.0f));
        right_arm = torso.add(new Part("right_arm", -7.8f, 10.0f, -15.0f));
        init(root);
    }

    private void animate(EntityBison entity) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityBison.ANIMATION_PREPARE_CHARGE);
        animator.startKeyframe(5);
        animator.rotate(head, 0, rad(-20), 0);
        animator.rotate(torso, 0, rad(15), 0);
        animator.rotate(body, 0, rad(5), 0);
        animator.rotate(right_arm, rad(30), 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
        animator.startKeyframe(5);
        animator.rotate(head, 0, rad(20), 0);
        animator.rotate(torso, 0, rad(-15), 0);
        animator.rotate(body, 0, rad(-5), 0);
        animator.rotate(left_arm, rad(30), 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
        animator.startKeyframe(5);
        animator.rotate(head, rad(40), rad(-20), 0);
        animator.rotate(torso, 0, rad(15), 0);
        animator.rotate(body, 0, rad(5), 0);
        animator.rotate(right_arm, rad(30), 0, 0);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.rotate(head, rad(40), 0, 0);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.rotate(head, rad(40), rad(20), 0);
        animator.rotate(torso, 0, rad(-15), 0);
        animator.rotate(body, 0, rad(-5), 0);
        animator.rotate(left_arm, rad(30), 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);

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

        animator.setAnimation(EntityBison.ANIMATION_ATTACK);
        animator.startKeyframe(5);
        animator.move(head, 0, 2, 1);
        animator.rotate(head, rad(30), 0, 0);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.move(body, 0, -2, 0);
        animator.move(left_arm, 0, -1, 0);
        animator.move(right_arm, 0, -1, 0);
        animator.rotate(head, rad(-30), 0, 0);
        animator.rotate(body, rad(-10), 0, 0);
        animator.rotate(left_leg, rad(10), 0, 0);
        animator.rotate(right_leg, rad(10), 0, 0);
        animator.rotate(left_arm, rad(20), 0, 0);
        animator.rotate(right_arm, rad(20), 0, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
    }

    private void eatPose() {
        animator.rotate(head, rad(-10), 0, 0);
        animator.rotate(torso, rad(15), 0, 0);
        animator.move(torso, 0, 0, 2);
        animator.rotate(left_arm, rad(-15), 0, 0);
        animator.rotate(right_arm, rad(-15), 0, 0);
        animator.rotate(beard, rad(20), 0, 0);
        animator.move(left_arm, 0, -5.0f, -1.0f);
        animator.move(right_arm, 0, -5.0f, -1.0f);
        animator.move(head, 0, 4, 1);
    }

    @Override
    protected void setupAnim(EntityBison entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float runProgress = entity.prevChargeProgress
                + (entity.chargeProgress - entity.prevChargeProgress) * partialTick;
        progressPositionPrev(head, runProgress, 0, 1, -3.5f, 5.0f);
        progressRotationPrev(head, runProgress, rad(30), 0, 0, 5.0f);
        if (runProgress > 0) {
            walk(right_arm, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
            walk(left_arm, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
            flap(right_arm, walkSpeed, walkDegree * 0.25f, true, 0, 0, limbSwing, limbSwingAmount);
            flap(left_arm, walkSpeed, walkDegree * 0.25f, false, 0, 0, limbSwing, limbSwingAmount);
            walk(right_leg, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
            walk(left_leg, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
            flap(right_leg, walkSpeed, walkDegree * 0.25f, true, 0, 0, limbSwing, limbSwingAmount);
            flap(left_leg, walkSpeed, walkDegree * 0.25f, false, 0, 0, limbSwing, limbSwingAmount);
            walk(tail, walkSpeed, walkDegree * 0.2f, true, 1.0f, -0.6f, limbSwing, limbSwingAmount);
            bob(body, walkSpeed * 0.5f, walkDegree * 5.0f, true, limbSwing, limbSwingAmount);
            bob(head, walkSpeed * 0.5f, -walkDegree * 2.0f, false, limbSwing, limbSwingAmount);
        } else {
            walk(right_arm, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
            walk(left_arm, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
            walk(right_leg, walkSpeed, walkDegree, true, 0, 0, limbSwing, limbSwingAmount);
            walk(left_leg, walkSpeed, walkDegree, false, 0, 0, limbSwing, limbSwingAmount);
            walk(tail, walkSpeed, walkDegree * 0.1f, true, 1.0f, -0.6f, limbSwing, limbSwingAmount);
            bob(body, walkSpeed, walkDegree, true, limbSwing, limbSwingAmount);
            bob(head, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
        }
        flap(beard, idleSpeed, idleDegree, false, 2.0f, 0, ageInTicks, 1);
        swing(left_ear, idleSpeed, idleDegree * 0.5f, true, 3.0f, -0.2f, ageInTicks, 1);
        swing(right_ear, idleSpeed, idleDegree * 0.5f, true, 3.0f, 0.2f, ageInTicks, 1);
        walk(tail, idleSpeed, idleDegree, false, 1.0f, 0.1f, ageInTicks, 1);
        bob(head, idleSpeed, idleDegree, false, ageInTicks, 1);
        head.yRot += netHeadYaw * 0.35f * (float) Math.PI / 180.0f;
        head.xRot += headPitch * (float) Math.PI / 180.0f;
    }
}
