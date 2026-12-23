package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGazelle;

import java.util.List;

/**
 * The mod's {@code ModelGazelle} on the server: the same part tree, rest rotations and pose code,
 * including its tail flick, ear flick and grass-eating keyframes.
 */
final class GazelleModel extends MobModel<EntityGazelle> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -16.8f, -9, 8, 8, 18, 0, 0)),
            "neck", List.of(MobGeometry.box(-2, -7, -2, 4, 9, 4, 0, 0)),
            "head", List.of(MobGeometry.box(-2.5f, -4, -3, 5, 5, 5, 0, 27)),
            "earL", List.of(MobGeometry.box(-0.5f, -3.7f, -0.5f, 2, 4, 1, 0, 38)),
            "earR", List.of(MobGeometry.box(-1.5f, -3.7f, -0.5f, 2, 4, 1, 0, 38, true)),
            "snout", List.of(MobGeometry.box(-1.5f, -1.5f, -3.1f, 3, 3, 3, 34, 27)),
            "hornL", List.of(MobGeometry.box(-1, -9, -1, 2, 9, 2, 35, 0)),
            "hornR", List.of(MobGeometry.box(-1, -9, -1, 2, 9, 2, 35, 0, true)),
            "tail", List.of(MobGeometry.box(-2, 0, 0, 4, 5, 0, 35, 12)),
            "frontlegR", List.of(MobGeometry.box(-6.5f, -2, -1.5f, 3, 12, 3, 34, 34, true)),
            "frontlegL", List.of(MobGeometry.box(-1.5f, -2, -1.5f, 3, 12, 3, 34, 34)),
            "backlegL", List.of(MobGeometry.box(-1.5f, -1, -1.5f, 3, 12, 3, 21, 27)),
            "backlegR", List.of(MobGeometry.box(-1.5f, -1, -1.5f, 3, 12, 3, 21, 27, true))
    ));

    final Part body;
    final Part neck;
    final Part head;
    final Part earL;
    final Part earR;
    final Part snout;
    final Part hornL;
    final Part hornR;
    final Part tail;
    final Part frontlegR;
    final Part frontlegL;
    final Part backlegL;
    final Part backlegR;
    private final MobAnimator animator = new MobAnimator();

    GazelleModel() {
        this.body = new Part("body", 0.0f, 20.8f, 0.0f);
        this.neck = this.body.add(new Part("neck", 0.0f, -14.8f, -8.0f)
                .rotation(0.2618f, 0.0f, 0.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -7.0f, 0.0f)
                .rotation(-0.2618f, 0.0f, 0.0f));
        this.earL = this.head.add(new Part("earL", 1.5f, -3.3f, 0.5f)
                .rotation(-0.2618f, -0.5236f, 0.6109f));
        this.earR = this.head.add(new Part("earR", -1.5f, -3.3f, 0.5f)
                .rotation(-0.2618f, 0.5236f, -0.6109f));
        this.snout = this.head.add(new Part("snout", 0.0f, -0.5f, -2.9f));
        this.hornL = this.head.add(new Part("hornL", 1.3f, -3.4f, -1.9f)
                .rotation(-0.2618f, 0.0f, 0.2618f));
        this.hornR = this.head.add(new Part("hornR", -1.3f, -3.4f, -1.9f)
                .rotation(-0.2618f, 0.0f, -0.2618f));
        this.tail = this.body.add(new Part("tail", 0.0f, -13.8f, 9.0f)
                .rotation(0.3491f, 0.0f, 0.0f));
        this.frontlegR = this.body.add(new Part("frontlegR", 2.5f, -6.8f, -6.5f));
        this.frontlegL = this.body.add(new Part("frontlegL", 2.5f, -6.8f, -6.5f));
        this.backlegL = this.body.add(new Part("backlegL", 2.5f, -7.8f, 7.5f));
        this.backlegR = this.body.add(new Part("backlegR", -2.5f, -7.8f, 7.5f));
        this.init(this.body);
    }

    private void animate(EntityGazelle entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityGazelle.ANIMATION_FLICK_TAIL);
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, rad(50));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, rad(-50));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, rad(50));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.tail, 0, 0, rad(-50));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(2);

        this.animator.setAnimation(EntityGazelle.ANIMATION_FLICK_EARS);
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(25), rad(20), 0);
        this.animator.rotate(this.head, rad(5), 0, rad(10));
        this.animator.rotate(this.body, 0, rad(5), 0);
        this.animator.rotate(this.earR, 0, rad(25), rad(40));
        this.animator.rotate(this.earL, 0, rad(-25), rad(-40));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(25), rad(-20), 0);
        this.animator.rotate(this.head, rad(5), 0, rad(-10));
        this.animator.rotate(this.body, 0, rad(-5), 0);
        this.animator.rotate(this.earR, 0, 0, 0);
        this.animator.rotate(this.earL, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(25), rad(20), 0);
        this.animator.rotate(this.head, rad(5), 0, rad(10));
        this.animator.rotate(this.body, 0, rad(5), 0);
        this.animator.rotate(this.earR, 0, rad(5), rad(-40));
        this.animator.rotate(this.earL, 0, rad(-5), rad(40));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(25), rad(-20), 0);
        this.animator.rotate(this.head, rad(5), 0, rad(-10));
        this.animator.rotate(this.earR, 0, rad(25), rad(40));
        this.animator.rotate(this.earL, 0, rad(-25), rad(-40));
        this.animator.rotate(this.body, 0, rad(-5), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(25), rad(20), 0);
        this.animator.rotate(this.head, rad(5), 0, rad(10));
        this.animator.rotate(this.body, 0, rad(5), 0);
        this.animator.rotate(this.earR, 0, 0, 0);
        this.animator.rotate(this.earL, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, 0, 0, 0);
        this.animator.rotate(this.head, 0, 0, 0);
        this.animator.rotate(this.body, 0, rad(-5), 0);
        this.animator.rotate(this.earR, 0, rad(5), rad(-40));
        this.animator.rotate(this.earL, 0, rad(-5), rad(40));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(7);

        this.animator.setAnimation(EntityGazelle.ANIMATION_EAT_GRASS);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(100), 0, 0);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(120), 0, 0);
        this.animator.rotate(this.head, rad(-50), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(100), 0, 0);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(120), 0, 0);
        this.animator.rotate(this.head, rad(-50), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(100), 0, 0);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(120), 0, 0);
        this.animator.rotate(this.head, rad(-50), 0, 0);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    private void eatPose() {
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.move(this.body, 0, 2, 0);
        this.animator.rotate(this.backlegL, rad(-10), 0, 0);
        this.animator.rotate(this.backlegR, rad(-10), 0, 0);
        this.animator.rotate(this.frontlegL, rad(-10), 0, 0);
        this.animator.rotate(this.frontlegR, rad(-10), 0, 0);
        this.animator.move(this.frontlegL, 0.1f, -3, 0.0f);
        this.animator.move(this.frontlegR, -0.1f, -3, 0.0f);
        this.animator.move(this.backlegL, 0, -1, 0);
        this.animator.move(this.backlegR, 0, -1, 0);
        this.animator.move(this.neck, 0, 1, 0);
    }

    void setupAnim(EntityGazelle entityIn, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entityIn);
        boolean running = entityIn.isRunning();
        float runSpeed = 0.7f;
        float runDegree = 0.7f;
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.05f;
        float idleDegree = 0.1f;
        this.faceTarget(netHeadYaw, headPitch, 2, this.neck, this.head);

        this.walk(this.neck, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.flap(this.tail, idleSpeed * 3, idleDegree, false, 1f, 0f, ageInTicks, 1);
        this.walk(this.head, idleSpeed, -idleDegree, false, 0.5f, 0f, ageInTicks, 1);
        if (running) {
            this.walk(this.body, runSpeed, runDegree * 0.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.neck, runSpeed, runDegree * 0.2f, true, 1f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.frontlegR, runSpeed, runDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.frontlegL, runSpeed, runDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.bob(this.frontlegR, runSpeed, runDegree * 2f, true, limbSwing, limbSwingAmount);
            this.bob(this.frontlegL, runSpeed, runDegree * 2f, true, limbSwing, limbSwingAmount);
            this.walk(this.backlegR, runSpeed, runDegree * 1.2f, false, 0, 0f, limbSwing, limbSwingAmount);
            this.walk(this.backlegL, runSpeed, runDegree * 1.2f, false, 0, 0f, limbSwing, limbSwingAmount);
            this.flap(this.backlegR, runSpeed, runDegree * 0.2f, true, 0, -0.2f, limbSwing, limbSwingAmount);
            this.flap(this.backlegL, runSpeed, runDegree * 0.2f, false, 0, -0.2f, limbSwing, limbSwingAmount);
            this.bob(this.body, runSpeed, runDegree * 8f, false, limbSwing, limbSwingAmount);
        } else {
            this.walk(this.body, walkSpeed, walkDegree * 0.05f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.neck, walkSpeed, walkDegree * 0.5f, true, 1f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.head, walkSpeed, -walkDegree * 0.5f, true, 1f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.frontlegR, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.frontlegL, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.backlegR, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.backlegL, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
        }
    }
}
