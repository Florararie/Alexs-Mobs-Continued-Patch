package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGeladaMonkey;

import java.util.List;

/**
 * The mod's {@code ModelGeladaMonkey} on the server: the baboon-like monkey with its swipe, chest
 * beat and groom keyframes and its sitting pose.
 */
final class GeladaMonkeyModel extends MobModel<EntityGeladaMonkey> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -3, -5, 7, 7, 9, 30, 36)),
            "tail", List.of(MobGeometry.box(-1.5f, -1.5f, 0, 3, 3, 20, 0, 0)),
            "torso", List.of(
                    MobGeometry.box(-4.5f, -5, -9, 9, 10, 10, 0, 24),
                    MobGeometry.box(-4.5f, 5, -9, 9, 3, 10, 27, 0)),
            "neck", List.of(
                    MobGeometry.box(-5, -5, -3, 10, 7, 4, 39, 24),
                    MobGeometry.box(-8, -5, -2, 16, 11, 0, 50, 67),
                    MobGeometry.box(-4, -5, -2.4f, 8, 7, 3, 25, 60)),
            "head", List.of(MobGeometry.box(-2.5f, -2, -2, 5, 4, 3, 0, 0)),
            "mouth", List.of(MobGeometry.box(-1.5f, -1.5f, -1.2f, 3, 6, 4, 0, 8)),
            "left_arm", List.of(MobGeometry.box(-1, 0, -1, 2, 8, 2, 11, 45)),
            "right_arm", List.of(MobGeometry.box(-1, 0, -1, 2, 8, 2, 11, 45, true)),
            "left_leg", List.of(MobGeometry.box(-1, -1, -1, 2, 7, 3, 0, 45)),
            "right_leg", List.of(MobGeometry.box(-1, -1, -1, 2, 7, 3, 0, 45, true))
    ));

    final Part body;
    final Part tail;
    final Part torso;
    final Part neck;
    final Part head;
    final Part mouth;
    final Part left_arm;
    final Part right_arm;
    final Part left_leg;
    final Part right_leg;
    private final MobAnimator animator = new MobAnimator();

    GeladaMonkeyModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -11.0f, 4.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.5f, 3.0f))
                .rotation(0.5672f, 0.0f, 0.0f);
        this.torso = this.body.add(new Part("torso", 0.0f, 0.0f, -4.0f));
        this.neck = this.torso.add(new Part("neck", 0.0f, -0.9f, -8.6f));
        this.head = this.neck.add(new Part("head", 0.0f, -1.0f, -2.0f));
        this.mouth = this.head.add(new Part("mouth", 0.0f, 1.0f, -1.0f))
                .rotation(-1.0908f, 0.0f, 0.0f);
        this.left_arm = this.torso.add(new Part("left_arm", 2.0f, 3.0f, -7.0f));
        this.right_arm = this.torso.add(new Part("right_arm", -2.0f, 3.0f, -7.0f));
        this.left_leg = this.body.add(new Part("left_leg", 2.3f, 5.0f, 2.0f));
        this.right_leg = this.body.add(new Part("right_leg", -2.3f, 5.0f, 2.0f));
        this.init(root);
    }

    private void animate(EntityGeladaMonkey entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityGeladaMonkey.ANIMATION_SWIPE_L);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(5), 0);
        this.animator.rotate(this.head, 0, rad(-5), 0);
        this.animator.rotate(this.left_arm, rad(25), rad(10), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(-15), 0, 0);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.rotate(this.right_arm, rad(15), 0, 0);
        this.animator.rotate(this.right_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_arm, rad(-80), rad(-20), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityGeladaMonkey.ANIMATION_SWIPE_R);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, 0, rad(-5), 0);
        this.animator.rotate(this.head, 0, rad(5), 0);
        this.animator.rotate(this.right_arm, rad(25), rad(-10), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, rad(-15), 0, 0);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.rotate(this.left_arm, rad(15), 0, 0);
        this.animator.rotate(this.right_leg, rad(15), 0, 0);
        this.animator.rotate(this.left_leg, rad(15), 0, 0);
        this.animator.rotate(this.right_arm, rad(-80), rad(20), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityGeladaMonkey.ANIMATION_CHEST);
        this.animator.startKeyframe(5);
        this.standPose();
        this.animator.rotate(this.right_arm, 0, 0, rad(25));
        this.animator.rotate(this.left_arm, 0, 0, rad(-25));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.standPose();
        this.animator.rotate(this.neck, 0, 0, rad(25));
        this.animator.rotate(this.right_arm, 0, 0, rad(25));
        this.animator.rotate(this.left_arm, 0, 0, rad(-25));
        this.animator.endKeyframe();
        this.animator.startKeyframe(10);
        this.standPose();
        this.animator.rotate(this.neck, 0, 0, rad(-25));
        this.animator.rotate(this.right_arm, 0, 0, rad(5));
        this.animator.rotate(this.left_arm, 0, 0, rad(-5));
        this.animator.endKeyframe();
        this.animator.startKeyframe(10);
        this.standPose();
        this.animator.rotate(this.neck, 0, 0, rad(25));
        this.animator.rotate(this.right_arm, 0, 0, rad(25));
        this.animator.rotate(this.left_arm, 0, 0, rad(-25));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityGeladaMonkey.ANIMATION_GROOM);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.left_arm, rad(-10), 0, 0);
        this.animator.rotate(this.right_arm, rad(-90), rad(-10), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(20), 0, rad(20));
        this.animator.rotate(this.left_arm, rad(-10), 0, 0);
        this.animator.rotate(this.right_arm, rad(-90), rad(-10), 0);
        this.animator.move(this.neck, 1, 0, -1);
        this.animator.move(this.right_arm, 0, 0, 3);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(5), 0, rad(10));
        this.animator.rotate(this.left_arm, rad(-10), 0, 0);
        this.animator.rotate(this.right_arm, rad(-130), rad(-10), 0);
        this.animator.move(this.neck, 1, 0, -1);
        this.animator.move(this.right_arm, 0, 0, 2);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.right_arm, rad(-10), 0, 0);
        this.animator.rotate(this.left_arm, rad(-90), rad(10), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(20), 0, rad(-20));
        this.animator.rotate(this.right_arm, rad(-10), 0, 0);
        this.animator.rotate(this.left_arm, rad(-90), rad(10), 0);
        this.animator.move(this.neck, -1, 0, -1);
        this.animator.move(this.right_arm, 0, 0, 3);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.neck, rad(5), 0, rad(-10));
        this.animator.rotate(this.right_arm, rad(-10), 0, 0);
        this.animator.rotate(this.left_arm, rad(-130), rad(10), 0);
        this.animator.move(this.neck, -1, 0, -1);
        this.animator.move(this.right_arm, 0, 0, 2);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    private void standPose() {
        this.animator.rotate(this.body, rad(-65), 0, 0);
        this.animator.rotate(this.neck, rad(65), 0, 0);
        this.animator.rotate(this.right_leg, rad(65), 0, 0);
        this.animator.rotate(this.left_leg, rad(65), 0, 0);
        this.animator.rotate(this.right_arm, rad(65), 0, 0);
        this.animator.rotate(this.left_arm, rad(65), 0, 0);
        this.animator.rotate(this.tail, rad(50), 0, 0);
        this.animator.move(this.body, 0, 0.5f, -2);
        this.animator.move(this.neck, 0, -1, -2);
        this.animator.move(this.right_leg, 0, -1, 1);
        this.animator.move(this.left_leg, 0, -1, 1);
        this.animator.move(this.right_arm, -1, 1, -1);
        this.animator.move(this.left_arm, 1, 1, -1);
    }

    void setupAnim(EntityGeladaMonkey entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        boolean running = entity.isAggro();
        float runSpeed = 0.7f;
        float runDegree = 0.7f;
        float walkSpeed = 0.9f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.15f;
        float idleDegree = 0.5f;
        float stillProgress = (1f - limbSwingAmount) * 5f;
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        this.progressRotationPrev(this.tail, stillProgress, rad(-40), 0, 0, 5f);
        this.swing(this.tail, idleSpeed, idleDegree, true, 0, 0f, ageInTicks, 1);
        this.bob(this.neck, idleSpeed * 0.5f, idleDegree * 0.25f, false, ageInTicks, 1);
        if (running) {
            this.walk(this.body, runSpeed, runDegree * 0.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.tail, runSpeed, runDegree * 0.5f, true, 0f, 0.3f, limbSwing, limbSwingAmount);
            this.walk(this.neck, runSpeed, runDegree * 0.2f, true, 1f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.right_arm, runSpeed, runDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.left_arm, runSpeed, runDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.right_leg, runSpeed, runDegree * 1.2f, false, 0, 0f, limbSwing, limbSwingAmount);
            this.walk(this.left_leg, runSpeed, runDegree * 1.2f, false, 0, 0f, limbSwing, limbSwingAmount);
            this.flap(this.right_leg, runSpeed, runDegree * 0.2f, true, 0, -0.2f, limbSwing, limbSwingAmount);
            this.flap(this.left_leg, runSpeed, runDegree * 0.2f, false, 0, -0.2f, limbSwing, limbSwingAmount);
            this.bob(this.body, runSpeed, runDegree * 3f, false, limbSwing, limbSwingAmount);
        } else {
            this.walk(this.tail, walkSpeed, -walkDegree * 0.2f, true, 1f, 0.1f, limbSwing, limbSwingAmount);
            this.walk(this.body, walkSpeed, walkDegree * 0.1f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.neck, walkSpeed, -walkDegree * 0.1f, true, 1f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.right_arm, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.left_arm, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.right_leg, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.left_leg, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.bob(this.right_leg, walkSpeed, walkDegree * -1.2f, true, limbSwing, limbSwingAmount);
            this.bob(this.left_leg, walkSpeed, walkDegree * -1.2f, true, limbSwing, limbSwingAmount);
        }
        this.progressRotationPrev(this.body, sitProgress, rad(-40), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, sitProgress, rad(-45), rad(-20), 0, 5f);
        this.progressRotationPrev(this.right_leg, sitProgress, rad(-45), rad(20), 0, 5f);
        this.progressRotationPrev(this.left_arm, sitProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, sitProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sitProgress, rad(50), 0, 0, 5f);
        this.progressRotationPrev(this.neck, sitProgress, rad(40), 0, 0, 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 5f, 0, 5f);
        this.progressPositionPrev(this.left_leg, sitProgress, 0, -2.5f, 0, 5f);
        this.progressPositionPrev(this.right_leg, sitProgress, 0, -2.5f, 0, 5f);
        this.progressPositionPrev(this.left_arm, sitProgress, 0, 2, 2, 5f);
        this.progressPositionPrev(this.right_arm, sitProgress, 0, 2, 2, 5f);
        this.neck.rotateY(netHeadYaw / 57.295776f * 0.5f);
        this.neck.rotateX(headPitch / 57.295776f);
        if (entity.isBaby()) {
            this.head.setScale(1.3f, 1.3f, 1.3f);
            this.neck.setScale(1.25f, 1.25f, 1.25f);
        } else {
            this.neck.setScale(1.0f, 1.0f, 1.0f);
            this.head.setScale(1.0f, 1.0f, 1.0f);
        }
    }
}
