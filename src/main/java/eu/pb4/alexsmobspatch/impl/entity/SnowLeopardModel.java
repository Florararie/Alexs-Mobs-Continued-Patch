package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySnowLeopard;

import java.util.List;

/**
 * The mod's {@code ModelSnowLeopard} on the server: the thirteen-part leopard with its stalking,
 * tackling, sitting and sleeping poses, its sleeping breath bubble and its swipe keyframes.
 */
final class SnowLeopardModel extends MobModel<EntitySnowLeopard> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -4, -9, 8, 9, 18, 0, 0)),
            "tail1", List.of(MobGeometry.box(-1.5f, -2, -2, 3, 3, 13, 0, 28)),
            "tail2", List.of(MobGeometry.box(-1.5f, -8, -2, 3, 9, 3, 0.1f, 0, 28, false)),
            "tail3", List.of(MobGeometry.box(-1.5f, -2, -8, 3, 3, 9, 0.2f, 20, 28, false)),
            "head", List.of(
                    MobGeometry.box(-3.5f, -4, -4, 7, 5, 5, 35, 0),
                    MobGeometry.box(-2.5f, -2, -6, 5, 3, 2, 35, 11),
                    MobGeometry.box(1.5f, -6, -3, 2, 2, 3, 36, 28),
                    MobGeometry.box(-3.5f, -6, -3, 2, 2, 3, 36, 28, true)),
            "bubble", List.of(MobGeometry.box(-2, -2, -2, 2, 2, 2, 7, 13)),
            "whiskersLeft", List.of(MobGeometry.box(0, -1.5f, 0, 3, 3, 0, 11, 0)),
            "whiskersRight", List.of(MobGeometry.box(-3, -1.5f, 0, 3, 3, 0, 11, 0, true)),
            "armLeft", List.of(MobGeometry.box(-1.4f, -2, -2, 3, 9, 4, 0, 0)),
            "armRight", List.of(MobGeometry.box(-1.6f, -2, -2, 3, 9, 4, 0, 0, true)),
            "legLeft", List.of(MobGeometry.box(-1.4f, -1, -2, 3, 8, 4, 29, 41)),
            "legRight", List.of(MobGeometry.box(-1.6f, -1, -2, 3, 8, 4, 29, 41, true))
    ));

    final Part body;
    final Part tail1;
    final Part tail2;
    final Part tail3;
    final Part head;
    final Part bubble;
    final Part whiskersLeft;
    final Part whiskersRight;
    final Part armLeft;
    final Part armRight;
    final Part legLeft;
    final Part legRight;
    private final MobAnimator animator = new MobAnimator();

    SnowLeopardModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -11.0f, 0.0f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -1.0f, 9.0f))
                .rotation(-0.7418f, 0.0f, 0.0f);
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, -0.2f, 11.0f))
                .rotation(-1.0472f, 0.0f, 0.0f);
        this.tail3 = this.tail2.add(new Part("tail3", 0.0f, -7.3f, -1.3f))
                .rotation(-0.9599f, 0.0f, 0.0f);
        this.head = this.body.add(new Part("head", 0.0f, -1.0f, -9.0f));
        this.bubble = this.head.add(new Part("bubble", 0.0f, -2.0f, -6.0f));
        this.whiskersLeft = this.head.add(new Part("whiskersLeft", 2.5f, -0.5f, -5.0f))
                .rotation(0.0f, -0.5236f, 0.0f);
        this.whiskersRight = this.head.add(new Part("whiskersRight", -2.5f, -0.5f, -5.0f))
                .rotation(0.0f, 0.5236f, 0.0f);
        this.armLeft = this.body.add(new Part("armLeft", 2.9f, 4.0f, -6.0f));
        this.armRight = this.body.add(new Part("armRight", -2.9f, 4.0f, -6.0f));
        this.legLeft = this.body.add(new Part("legLeft", 2.9f, 4.0f, 8.0f));
        this.legRight = this.body.add(new Part("legRight", -2.9f, 4.0f, 8.0f));
        this.init(root);
    }

    private void animate(EntitySnowLeopard entity, float limbSwing, float limbSwingAmount,
                         float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.update(entity);
        this.animator.setAnimation(EntitySnowLeopard.ANIMATION_ATTACK_R);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(-10f), 0);
        this.animator.rotate(this.head, 0, rad(-10f), rad(-10f));
        this.animator.rotate(this.armRight, rad(25f), rad(-20f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, 0, 0, rad(0));
        this.animator.rotate(this.armRight, rad(-90f), rad(-30f), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntitySnowLeopard.ANIMATION_ATTACK_L);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.body, 0, rad(10f), 0);
        this.animator.rotate(this.head, 0, rad(10f), rad(10f));
        this.animator.rotate(this.armLeft, rad(25f), rad(20f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, 0, 0, rad(0));
        this.animator.rotate(this.armLeft, rad(-90f), rad(30f), 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntitySnowLeopard entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float walkSpeed = 0.7f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float runProgress = 5f * limbSwingAmount;
        float partialTick = ageInTicks - entity.tickCount;
        float stalkProgress = entity.prevSneakProgress
                + (entity.sneakProgress - entity.prevSneakProgress) * partialTick;
        float tackleProgress = entity.prevTackleProgress
                + (entity.tackleProgress - entity.prevTackleProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float sleepProgress = entity.prevSleepProgress
                + (entity.sleepProgress - entity.prevSleepProgress) * partialTick;
        float sitSleepProgress = Math.max(sitProgress, sleepProgress);
        this.swing(this.tail1, idleSpeed, idleDegree * 2f, false, 2f, 0f, ageInTicks,
                1 - limbSwingAmount);
        this.swing(this.tail2, idleSpeed, idleDegree * 1.5f, false, 2f, 0f, ageInTicks,
                1 - limbSwingAmount);
        this.flap(this.tail3, idleSpeed * 1.2f, idleDegree * 1.5f, false, 2f, 0f, ageInTicks,
                1 - limbSwingAmount);
        this.swing(this.tail3, idleSpeed * 1.2f, idleDegree * 1.5f, false, 2f, 0f, ageInTicks,
                1 - limbSwingAmount);
        this.walk(this.head, idleSpeed * 0.3f, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.head, idleSpeed * 0.3f, -idleDegree, false, 0.5f, 0f, ageInTicks, 1);
        this.walk(this.armRight, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.armRight, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.armLeft, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.armLeft, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.legRight, walkSpeed, walkDegree * 1.1f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.legRight, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.legLeft, walkSpeed, walkDegree * 1.1f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.legLeft, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        var tailBoxes = new Part[]{this.tail1, this.tail2, this.tail3};
        this.chainSwing(tailBoxes, walkSpeed, walkDegree * 0.5f, -2.5f, limbSwing, limbSwingAmount);
        this.progressRotationPrev(this.tail1, runProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.tail2, runProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail3, runProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.body, stalkProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.legLeft, stalkProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.legRight, stalkProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.armLeft, stalkProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.armRight, stalkProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.head, stalkProgress, rad(5), 0, 0, 5f);
        this.progressRotationPrev(this.head, stalkProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail1, stalkProgress, rad(-20), 0, 0, 5f);
        this.progressPositionPrev(this.body, stalkProgress, 0, -0.5f, 4, 5f);
        this.progressPositionPrev(this.legLeft, stalkProgress, 0, 1.6f, -2, 5f);
        this.progressPositionPrev(this.legRight, stalkProgress, 0, 1.6f, -2, 5f);
        this.progressPositionPrev(this.armLeft, stalkProgress, 0, -0.4f, 0, 5f);
        this.progressPositionPrev(this.armRight, stalkProgress, 0, -0.4f, 0, 5f);
        this.progressRotationPrev(this.body, tackleProgress, rad(-45), 0, 0, 3f);
        this.progressRotationPrev(this.head, tackleProgress, rad(45), 0, 0, 3f);
        this.progressRotationPrev(this.tail1, tackleProgress, rad(60), 0, 0, 3f);
        this.progressRotationPrev(this.armRight, tackleProgress, rad(-25), 0, rad(45), 3f);
        this.progressRotationPrev(this.armLeft, tackleProgress, rad(-25), 0, rad(-45), 3f);
        this.progressRotationPrev(this.legLeft, tackleProgress, rad(-15), 0, rad(-25), 3f);
        this.progressRotationPrev(this.legRight, tackleProgress, rad(-15), 0, rad(25), 3f);
        this.progressPositionPrev(this.body, tackleProgress, 0, -5f, 0, 3f);
        this.progressPositionPrev(this.head, tackleProgress, 0, 2, 0, 3f);
        this.progressPositionPrev(this.armLeft, tackleProgress, 1f, 2f, 0, 3f);
        this.progressPositionPrev(this.armRight, tackleProgress, -1f, 2f, 0, 3f);
        this.progressPositionPrev(this.tail1, tackleProgress, 0, 0f, -1f, 3f);
        float tailAngle = entity.getId() % 2 == 0 ? 1 : -1;
        this.progressRotationPrev(this.legLeft, sitSleepProgress, rad(-90), rad(-20), 0, 5f);
        this.progressRotationPrev(this.legRight, sitSleepProgress, rad(-90), rad(20), 0, 5f);
        this.progressRotationPrev(this.armLeft, sitSleepProgress, rad(-90), 0, 0, 5f);
        this.progressRotationPrev(this.armRight, sitSleepProgress, rad(-90), 0, 0, 5f);
        this.progressPositionPrev(this.body, sitSleepProgress, 0, 3, 0, 5f);
        this.progressPositionPrev(this.armRight, sitSleepProgress, 0, 2f, 0, 5f);
        this.progressPositionPrev(this.armLeft, sitSleepProgress, 0, 2f, 0, 5f);
        this.progressPositionPrev(this.legRight, sitSleepProgress, 0, 2.8f, -0.5f, 5f);
        this.progressPositionPrev(this.legLeft, sitSleepProgress, 0, 2.8f, -0.5f, 5f);
        this.progressRotationPrev(this.tail1, sitProgress, rad(20), rad(tailAngle * 30), 0, 5f);
        this.progressRotationPrev(this.tail2, sitProgress, rad(-5), rad(tailAngle * 50), 0, 5f);
        this.progressRotationPrev(this.tail3, sitProgress, rad(10), rad(tailAngle * 20),
                rad(tailAngle * 20), 5f);
        this.progressRotationPrev(this.tail1, sleepProgress, rad(20), rad(tailAngle * -60), 0, 5f);
        this.progressRotationPrev(this.tail2, sleepProgress, rad(10), rad(tailAngle * -70),
                rad(tailAngle * -50), 5f);
        this.progressRotationPrev(this.tail3, sleepProgress, rad(-30), rad(tailAngle * -50),
                rad(tailAngle * -30), 5f);
        this.progressRotationPrev(this.body, sleepProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.armLeft, sleepProgress, rad(-10), rad(-30), 0, 5f);
        this.progressRotationPrev(this.armRight, sleepProgress, rad(-10), rad(30), 0, 5f);
        this.progressRotationPrev(this.legRight, sleepProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.legRight, sleepProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.tail1, sleepProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.head, sleepProgress, rad(-10), 0, rad(-10), 5f);
        this.progressPositionPrev(this.head, sleepProgress, 0, 5, -1, 5f);
        if (sleepProgress >= 5f) {
            float f = (float) (sleepProgress * Math.max(Math.sin(ageInTicks * 0.05f), 0f) * 0.2f);
            this.bubble.showModel = true;
            this.bubble.setScale(f, f, f);
        } else {
            this.bubble.showModel = false;
        }
        if (sleepProgress <= 0.0f) {
            this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        }
    }
}
