package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEmu;

import java.util.List;

/**
 * The mod's {@code ModelEmu} on the server: the tall bird with its walking neck bobs and its
 * dodge, puzzled, peck and scratch keyframes.
 */
final class EmuModel extends MobModel<EntityEmu> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6, -4.375f, -10.875f, 12, 11, 21, 0, 0)),
            "leg_left", List.of(MobGeometry.box(-1, 0, -1, 2, 11, 2, 0, 55)),
            "legfur_left", List.of(MobGeometry.box(-2, 0, -2, 4, 3, 4, 31, 33)),
            "foot_left", List.of(MobGeometry.box(-1.5f, 0, -4, 3, 2, 6, 0, 10)),
            "leg_right", List.of(MobGeometry.box(-1, 0, -1, 2, 11, 2, 0, 55, true)),
            "legfur_right", List.of(MobGeometry.box(-2, 0, -2, 4, 3, 4, 31, 33, true)),
            "foot_right", List.of(MobGeometry.box(-1.5f, 0, -4, 3, 2, 6, 0, 10, true)),
            "neck1", List.of(MobGeometry.box(-3, -9, -6, 6, 12, 6, 41, 41)),
            "neck2", List.of(MobGeometry.box(-2, -7, -2, 4, 7, 4, 46, 0)),
            "head", List.of(
                    MobGeometry.box(-2, -4, -3, 5, 4, 5, 0, 0),
                    MobGeometry.box(0.5f, -6, -3, 0, 6, 7, 71, 54)),
            "beak", List.of(MobGeometry.box(-2, -1, -3, 4, 2, 3, 46, 12)),
            "tail", List.of(MobGeometry.box(-5, -0.5f, -5, 10, 11, 10, 0, 33))
    ));

    final Part body;
    final Part leg_left;
    final Part legfur_left;
    final Part foot_left;
    final Part leg_right;
    final Part legfur_right;
    final Part foot_right;
    final Part neck1;
    final Part neck2;
    final Part headPivot;
    final Part head;
    final Part beak;
    final Part tail;
    private final MobAnimator animator = new MobAnimator();

    EmuModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -19.625f, -0.125f));
        this.leg_left = this.body.add(new Part("leg_left", 3.0f, 6.625f, 0.125f));
        this.legfur_left = this.leg_left.add(new Part("legfur_left", 0.0f, 0.0f, 0.0f));
        this.foot_left = this.leg_left.add(new Part("foot_left", 0.0f, 11.0f, -1.0f));
        this.leg_right = this.body.add(new Part("leg_right", -3.0f, 6.625f, 0.125f));
        this.legfur_right = this.leg_right.add(new Part("legfur_right", 0.0f, 0.0f, 0.0f));
        this.foot_right = this.leg_right.add(new Part("foot_right", 0.0f, 11.0f, -1.0f));
        this.neck1 = this.body.add(new Part("neck1", 0.0f, 0.625f, -9.5f));
        this.neck2 = this.neck1.add(new Part("neck2", 0.0f, -8.5f, -2.0f));
        this.headPivot = this.neck2.add(new Part(null, -0.5f, -6.5f, 0.0f));
        this.head = this.headPivot.add(new Part("head", 0.0f, 0.0f, 0.0f));
        this.beak = this.head.add(new Part("beak", 0.5f, -1.0f, -3.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -0.875f, 9.125f));
        this.init(root);
    }

    private void animate(EntityEmu entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityEmu.ANIMATION_DODGE_RIGHT);
        this.animator.startKeyframe(4);
        this.animator.move(this.body, 0, -5, 0);
        this.animator.rotate(this.leg_left, 0, 0, rad(-60));
        this.animator.rotate(this.leg_right, 0, 0, rad(-45));
        this.animator.rotate(this.body, 0, 0, rad(25));
        this.animator.rotate(this.neck1, rad(-15), 0, rad(20));
        this.animator.rotate(this.neck2, rad(-15), 0, rad(10));
        this.animator.rotate(this.headPivot, rad(-45), 0, 0);
        this.animator.rotate(this.foot_left, rad(15), 0, 0);
        this.animator.rotate(this.foot_right, rad(15), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(1);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityEmu.ANIMATION_DODGE_LEFT);
        this.animator.startKeyframe(4);
        this.animator.move(this.body, 0, -5, 0);
        this.animator.rotate(this.leg_left, 0, 0, rad(60));
        this.animator.rotate(this.leg_right, 0, 0, rad(45));
        this.animator.rotate(this.body, 0, 0, rad(-25));
        this.animator.rotate(this.neck1, rad(-15), 0, rad(-20));
        this.animator.rotate(this.neck2, rad(-15), 0, rad(-10));
        this.animator.rotate(this.headPivot, rad(-45), 0, 0);
        this.animator.rotate(this.foot_left, rad(15), 0, 0);
        this.animator.rotate(this.foot_right, rad(15), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(1);
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityEmu.ANIMATION_PUZZLED);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(-10), 0, 0);
        this.animator.rotate(this.leg_left, rad(10), 0, 0);
        this.animator.rotate(this.leg_right, rad(10), 0, 0);
        this.animator.rotate(this.neck1, rad(15), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, rad(-10));
        this.animator.rotate(this.headPivot, rad(-10), rad(-10), rad(-35));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(-10), 0, 0);
        this.animator.rotate(this.leg_left, rad(10), 0, 0);
        this.animator.rotate(this.leg_right, rad(10), 0, 0);
        this.animator.rotate(this.neck1, rad(15), 0, 0);
        this.animator.rotate(this.neck2, 0, 0, rad(10));
        this.animator.rotate(this.headPivot, rad(-10), rad(10), rad(35));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.leg_left, rad(-10), 0, 0);
        this.animator.rotate(this.leg_right, rad(-10), 0, 0);
        this.animator.rotate(this.neck1, rad(-15), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, rad(-10));
        this.animator.rotate(this.headPivot, rad(-10), rad(-10), rad(-35));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.leg_left, rad(-10), 0, 0);
        this.animator.rotate(this.leg_right, rad(-10), 0, 0);
        this.animator.rotate(this.neck1, rad(15), 0, 0);
        this.animator.rotate(this.neck2, 0, 0, rad(10));
        this.animator.rotate(this.headPivot, rad(-10), rad(10), rad(35));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(-2), 0, 0);
        this.animator.rotate(this.leg_left, rad(2), 0, 0);
        this.animator.rotate(this.leg_right, rad(2), 0, 0);
        this.animator.rotate(this.neck1, rad(-15), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, rad(-10));
        this.animator.rotate(this.headPivot, rad(-10), rad(-10), rad(-35));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityEmu.ANIMATION_PECK_GROUND);
        this.animator.startKeyframe(10);
        this.animator.move(this.neck1, 0, -0.2f, -0.2f);
        this.animator.rotate(this.neck1, rad(145), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, 0);
        this.animator.rotate(this.headPivot, rad(-60), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.neck1, 0, -0.2f, -0.2f);
        this.animator.rotate(this.neck1, rad(135), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, 0);
        this.animator.rotate(this.headPivot, rad(-60), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.neck1, 0, -1, -0.2f);
        this.animator.rotate(this.neck1, rad(145), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, 0);
        this.animator.rotate(this.headPivot, rad(-60), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityEmu.ANIMATION_SCRATCH);
        this.animator.startKeyframe(5);
        this.animator.move(this.leg_right, 0, -0.5f, 2);
        this.animator.move(this.leg_left, 0, -0.5f, 2);
        this.animator.rotate(this.body, rad(-20), 0, 0);
        this.animator.rotate(this.leg_left, rad(20), 0, 0);
        this.animator.rotate(this.leg_right, rad(20), 0, 0);
        this.animator.rotate(this.neck1, rad(10), 0, 0);
        this.animator.rotate(this.neck2, rad(-20), 0, 0);
        this.animator.rotate(this.headPivot, rad(24), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.move(this.leg_right, 0, -0.5f, 2);
        this.animator.rotate(this.body, rad(-40), 0, rad(-10));
        this.animator.rotate(this.leg_left, rad(-70), 0, 0);
        this.animator.rotate(this.foot_left, rad(70), 0, 0);
        this.animator.rotate(this.leg_right, rad(40), 0, rad(30));
        this.animator.rotate(this.neck1, rad(10), 0, 0);
        this.animator.rotate(this.neck2, rad(-20), 0, 0);
        this.animator.rotate(this.headPivot, rad(24), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.move(this.leg_right, 0, -0.5f, 2);
        this.animator.move(this.leg_left, 0, -0.5f, 2);
        this.animator.rotate(this.body, rad(-20), 0, 0);
        this.animator.rotate(this.leg_left, rad(20), 0, 0);
        this.animator.rotate(this.leg_right, rad(20), 0, 0);
        this.animator.rotate(this.neck1, rad(10), 0, 0);
        this.animator.rotate(this.neck2, rad(-20), 0, 0);
        this.animator.rotate(this.headPivot, rad(24), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.move(this.leg_right, 0, -0.5f, 2);
        this.animator.rotate(this.body, rad(-40), 0, rad(10));
        this.animator.rotate(this.leg_right, rad(-70), 0, 0);
        this.animator.rotate(this.foot_right, rad(70), 0, 0);
        this.animator.rotate(this.leg_left, rad(40), 0, rad(30));
        this.animator.rotate(this.neck1, rad(10), 0, 0);
        this.animator.rotate(this.neck2, rad(-20), 0, 0);
        this.animator.rotate(this.headPivot, rad(24), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityEmu emu, float limbSwing, float limbSwingAmount, float ageInTicks,
                   float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(emu);
        float walkSpeed = 0.4f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.05f;
        float idleDegree = 0.1f;
        this.walk(this.neck1, idleSpeed, idleDegree, false, 0f, -0.1f, ageInTicks, 1);
        this.walk(this.neck2, idleSpeed, idleDegree, true, 1f, 0.15f, ageInTicks, 1);
        this.walk(this.head, idleSpeed, idleDegree, false, 1f, 0.25f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed, idleDegree, false, 2f, -0.05f, ageInTicks, 1);
        this.walk(this.leg_right, walkSpeed, walkDegree * 2f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leg_left, walkSpeed, walkDegree * 2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.foot_right, walkSpeed, walkDegree * 1.5f, false, 2f, 0.2f, limbSwing,
                limbSwingAmount);
        this.walk(this.foot_left, walkSpeed, walkDegree * 1.5f, true, 2f, 0.2f, limbSwing,
                limbSwingAmount);
        this.walk(this.neck1, walkSpeed, walkDegree, false, 1f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.neck2, walkSpeed, walkDegree * 0.8f, true, 1.3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.head, walkSpeed, walkDegree * 0.25f, true, 1.3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.tail, walkSpeed, walkDegree * 0.4f, true, 1.3f, -0.4f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 14f, true, limbSwing, limbSwingAmount);
        this.flap(this.body, walkSpeed, walkDegree * 0.7f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.leg_left, walkSpeed, walkDegree * 0.7f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.leg_right, walkSpeed, walkDegree * 0.7f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.neck1, walkSpeed, walkDegree * 0.8f, true, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.neck2, walkSpeed, walkDegree * 0.4f, true, 3.2f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 0.8f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1f, this.neck2, this.head);
        float runProgress = 5f * limbSwingAmount;
        if (emu.getAnimation() != EntityEmu.ANIMATION_PECK_GROUND) {
            this.progressPositionPrev(this.neck1, runProgress, 0, -3, -1.5f, 5f);
        }
        this.progressPositionPrev(this.neck2, runProgress, 0, 0.5f, -1.5f, 5f);
        this.progressPositionPrev(this.headPivot, runProgress, 0, 0.5f, -0.5f, 5f);
        this.progressRotationPrev(this.neck1, runProgress, rad(120), 0, 0, 5f);
        this.progressRotationPrev(this.neck2, runProgress, rad(-60), 0, 0, 5f);
        this.progressRotationPrev(this.headPivot, runProgress, rad(-50), 0, 0, 5f);
    }
}
