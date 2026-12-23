package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityShoebill;

import java.util.List;

/**
 * The mod's {@code ModelShoebill} on the server: the same part tree, walking, flying and its
 * fishing, beak shake and attack animations.
 */
final class ShoebillModel extends MobModel<EntityShoebill> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -3, -7, 8, 6, 13, 0, 0)),
            "tail", List.of(MobGeometry.box(-3, -1, 0, 6, 2, 9, 42, 27)),
            "leftWing", List.of(MobGeometry.box(-1, -3, -2, 2, 6, 13, 0, 20)),
            "leftWingFeathers", List.of(MobGeometry.box(0.2f, -4, -3, 0, 6, 12, 31, 8)),
            "rightWing", List.of(MobGeometry.box(-1, -3, -2, 2, 6, 13, 0, 20, true)),
            "rightWingFeathers", List.of(MobGeometry.box(-0.2f, -4, -3, 0, 6, 12, 31, 8, true)),
            "leftLeg", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 12, 0, 18, 20)),
            "leftFoot", List.of(MobGeometry.box(-2.5f, 0, -3, 5, 0, 5, 30, 0)),
            "rightLeg", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 12, 0, 18, 20, true)),
            "rightFoot", List.of(MobGeometry.box(-2.5f, 0, -3, 5, 0, 5, 30, 0, true)),
            "head", List.of(
                    MobGeometry.box(-2.5f, -3, -11, 5, 5, 11, 20, 29),
                    MobGeometry.box(-2.5f, 2, -11, 5, 1, 1, 34, 47),
                    MobGeometry.box(0, -6, -12, 0, 6, 5, 0, 0)),
            "hair_r1", List.of(MobGeometry.box(-2.5f, -5, 0, 5, 5, 0, 30, 6)),
            "beak", List.of(
                    MobGeometry.box(-3, -1, 0, 6, 8, 3, 0, 40),
                    MobGeometry.box(-1, 7, 3, 2, 0, 1, 6, 0)),
            "jaw_r1", List.of(MobGeometry.box(-2.5f, -1.4f, -0.3f, 5, 7, 1, -0.03f, 0, 20, false))
    ));

    final Part body;
    final Part tail;
    final Part leftWing;
    final Part leftWingFeathers;
    final Part rightWing;
    final Part rightWingFeathers;
    final Part leftLeg;
    final Part leftFoot;
    final Part rightLeg;
    final Part rightFoot;
    final Part headPivot;
    final Part head;
    final Part backHair;
    final Part hair_r1;
    final Part beak;
    final Part jaw;
    final Part jaw_r1;
    private final MobAnimator animator = new MobAnimator();

    ShoebillModel() {
        this.body = new Part("body", 0.0f, 7.0f, 2.0f).rotation(-0.9599f, 0.0f, 0.0f);
        this.tail = this.body.add(new Part("tail", 0.0f, -2.0f, 6.0f));
        this.leftWing = this.body.add(new Part("leftWing", 4.0f, 0.3f, -3.4f));
        this.leftWingFeathers = this.leftWing.add(new Part("leftWingFeathers", 0.0f, 0.0f, 9.0f));
        this.rightWing = this.body.add(new Part("rightWing", -4.0f, 0.3f, -3.4f));
        this.rightWingFeathers = this.rightWing.add(new Part("rightWingFeathers", 0.0f, 0.0f, 9.0f));
        this.leftLeg = this.body.add(new Part("leftLeg", 2.5f, 3.0f, 4.0f)
                .rotation(0.9599f, 0.0f, 0.0f));
        this.leftFoot = this.leftLeg.add(new Part("leftFoot", 0.0f, 12.0f, 0.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -2.5f, 3.0f, 4.0f)
                .rotation(0.9599f, 0.0f, 0.0f));
        this.rightFoot = this.rightLeg.add(new Part("rightFoot", 0.0f, 12.0f, 0.0f));
        this.headPivot = this.body.add(new Part(null, 0.0f, 1.0f, -4.0f)
                .rotation(-0.6109f, 0.0f, 0.0f));
        this.head = this.headPivot.add(new Part("head", 0.0f, 0.0f, 0.0f));
        this.backHair = this.head.add(new Part(null, 0.0f, -3.0f, -10.0f));
        this.hair_r1 = this.backHair.add(new Part("hair_r1", 0.0f, 0.0f, -1.0f)
                .rotation(-0.5236f, 0.0f, 0.0f));
        this.beak = this.head.add(new Part("beak", 0.0f, 2.0f, -9.0f)
                .rotation(0.3927f, 0.0f, 0.0f));
        this.jaw = this.beak.add(new Part(null, 0.0f, 1.0f, 3.0f));
        this.jaw_r1 = this.jaw.add(new Part("jaw_r1", 0.0f, 0.0f, 0.3f)
                .rotation(-0.1745f, 0.0f, 0.0f));
        this.init(this.body);
    }

    private void animate(EntityShoebill entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityShoebill.ANIMATION_FISH);
        this.animator.startKeyframe(15);
        this.animator.rotate(this.head, rad(-40), 0, 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, rad(40), 0, 0);
        this.animator.rotate(this.leftLeg, rad(-40), 0, 0);
        this.animator.rotate(this.rightLeg, rad(-40), 0, 0);
        this.animator.rotate(this.head, rad(80), 0, 0);
        this.animator.rotate(this.jaw, rad(20), 0, 0);
        this.animator.move(this.body, 0, 1f, 0);
        this.animator.move(this.head, 0, 0f, -2f);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityShoebill.ANIMATION_BEAKSHAKE);
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(40), rad(40), 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(40), rad(-40), 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(40), rad(40), 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.head, rad(40), rad(-40), 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);

        this.animator.setAnimation(EntityShoebill.ANIMATION_ATTACK);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-20), 0, 0);
        this.animator.rotate(this.jaw, rad(30), 0, 0);
        this.animator.move(this.head, 0, 0.5f, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(60), 0, 0);
        this.animator.rotate(this.jaw, rad(5), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityShoebill entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.05f;
        float idleDegree = 0.2f;
        float flapSpeed = 0.4f;
        float flapDegree = 0.2f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float scaledLimbSwing = Math.min(1.0f, limbSwingAmount * 1.6f);
        float runProgress = Math.max(5f * scaledLimbSwing - flyProgress, 0);
        this.progressRotationPrev(this.body, runProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, runProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, runProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.head, runProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.body, flyProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, flyProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, flyProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.rightFoot, flyProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.leftFoot, flyProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.rightWing, flyProgress, rad(90), 0, rad(-80), 5f);
        this.progressRotationPrev(this.leftWing, flyProgress, rad(90), 0, rad(80), 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(10), 0, 0, 5f);
        this.progressPositionPrev(this.rightLeg, flyProgress, 0, -1f, 0, 5f);
        this.progressPositionPrev(this.leftLeg, flyProgress, 0, -1f, 0, 5f);
        this.progressPositionPrev(this.body, flyProgress, 0, 5f, 0, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0, 1.5f, 0, 5f);

        this.walk(this.head, -idleSpeed, idleDegree * 0.2f, false, 2f, 0f, ageInTicks, 1);
        this.flap(this.tail, idleSpeed * 2f, idleDegree * 0.5f, true, 0f, 0f, ageInTicks, 1);
        if (flyProgress > 0) {
            this.walk(this.rightLeg, walkSpeed, walkDegree * 0.2f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.leftLeg, walkSpeed, walkDegree * 0.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.flap(this.rightWing, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, 1);
            this.flap(this.leftWing, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, 1);
            this.walk(this.head, flapSpeed, flapDegree * 0.85f, true, 0f, 0f, ageInTicks, 1);
            this.bob(this.body, flapSpeed * 0.3f, flapDegree * 4, true, ageInTicks, 1);
        } else {
            this.walk(this.rightLeg, walkSpeed, walkDegree * 1.85f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.leftLeg, walkSpeed, walkDegree * 1.85f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.rightFoot, walkSpeed, walkDegree * 1.85f, true, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.leftFoot, walkSpeed, walkDegree * 1.85f, false, 0f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.85f, true, 2f, 0f, limbSwing, limbSwingAmount);
            this.walk(this.tail, walkSpeed * 0.5f, walkDegree * 0.15f, true, -2f, 0.2f, limbSwing, limbSwingAmount);
        }
        this.head.rotateZ(netHeadYaw * net.minecraft.util.Mth.DEG_TO_RAD);
    }
}
