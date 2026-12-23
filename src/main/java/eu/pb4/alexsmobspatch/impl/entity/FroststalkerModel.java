package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFroststalker;

import java.util.List;

/**
 * The mod's {@code ModelFroststalker} on the server: the fourteen-part froststalker with its
 * biped, quadruped, tackle and spike-shake poses and its bite, speak, slash and shove keyframes.
 */
final class FroststalkerModel extends MobModel<EntityFroststalker> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3, -4, -10, 6, 7, 16, 0, 0)),
            "tail1", List.of(
                    MobGeometry.box(-2, -3, 1, 4, 5, 9, 34, 24),
                    MobGeometry.box(-1, -5, 1, 2, 2, 9, 0, 41)),
            "tail2", List.of(
                    MobGeometry.box(-1, -1, 1, 2, 3, 11, 29, 0),
                    MobGeometry.box(0, -7, 1, 0, 8, 12, 21, 29)),
            "icespikesleft", List.of(MobGeometry.box(0, -6, -5.5f, 0, 6, 11, 35, 39)),
            "icespikesright", List.of(MobGeometry.box(0, -6, -5.5f, 0, 6, 11, 35, 39, true)),
            "neck", List.of(MobGeometry.box(-1.5f, -4, -3, 3, 6, 5, 52, 18)),
            "head", List.of(
                    MobGeometry.box(-2, -4, -2, 4, 4, 5, 44, 62),
                    MobGeometry.box(-2, -4, -9, 4, 3, 7, 5, 29),
                    MobGeometry.box(-1, -6, 0, 2, 6, 6, 17, 50),
                    MobGeometry.box(-2, -1, -9, 4, 2, 7, 47, 39)),
            "horn", List.of(MobGeometry.box(-1, -2, -8, 2, 2, 9, 47, 6)),
            "jaw", List.of(MobGeometry.box(-1.5f, 0, -7, 3, 1, 7, 40, 79)),
            "armleft", List.of(
                    MobGeometry.box(-1, -1, -1.5f, 2, 10, 3, 0, 53),
                    MobGeometry.box(-3, 7, -1.5f, 2, 2, 2, 0, 24)),
            "armright", List.of(
                    MobGeometry.box(-1, -1, -1.5f, 2, 10, 3, 0, 53, true),
                    MobGeometry.box(1, 7, -1.5f, 2, 2, 2, 0, 24, true)),
            "legleft", List.of(MobGeometry.box(-1, -2, -2, 3, 11, 4, 0, 0)),
            "legright", List.of(MobGeometry.box(-2, -2, -2, 3, 11, 4, 0, 0, true))
    ));

    final Part body;
    final Part tail1;
    final Part tail2;
    final Part icespikesleft;
    final Part icespikesright;
    final Part neck;
    final Part head;
    final Part horn;
    final Part jaw;
    final Part armleft;
    final Part armright;
    final Part legleft;
    final Part legright;
    private final MobAnimator animator = new MobAnimator();

    FroststalkerModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -11.0f, 2.0f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -1.0f, 5.0f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, -2.0f, 9.0f));
        this.icespikesleft = this.body.add(new Part("icespikesleft", 0.0f, -4.0f, 0.5f))
                .rotation(0.0f, -0.3927f, 0.0f);
        this.icespikesright = this.body.add(new Part("icespikesright", 0.0f, -4.0f, 0.5f))
                .rotation(0.0f, 0.3927f, 0.0f);
        this.neck = this.body.add(new Part("neck", 0.0f, -2.0f, -8.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -4.0f, -1.0f));
        this.horn = this.head.add(new Part("horn", 0.0f, -3.0f, -3.0f))
                .rotation(-0.3927f, 0.0f, 0.0f);
        this.jaw = this.head.add(new Part("jaw", 0.0f, -1.0f, -2.0f));
        this.armleft = this.body.add(new Part("armleft", 3.0f, 2.0f, -7.5f));
        this.armright = this.body.add(new Part("armright", -3.0f, 2.0f, -7.5f));
        this.legleft = this.body.add(new Part("legleft", 1.5f, 2.0f, 3.9f));
        this.legright = this.body.add(new Part("legright", -1.5f, 2.0f, 3.9f));
        this.init(root);
    }

    private void animate(EntityFroststalker entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityFroststalker.ANIMATION_BITE);
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(-30), 0, 0);
        this.animator.rotate(this.head, rad(40), 0, 0);
        this.animator.rotate(this.jaw, rad(40), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(4);
        this.animator.rotate(this.neck, rad(50), 0, 0);
        this.animator.rotate(this.head, rad(-50), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityFroststalker.ANIMATION_SPEAK);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.rotate(this.jaw, rad(25), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(3);
        this.animator.setAnimation(EntityFroststalker.ANIMATION_SLASH_L);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, rad(-15), rad(-15), 0);
        this.animator.rotate(this.neck, rad(15), rad(15), 0);
        this.animator.rotate(this.legright, rad(15), rad(15), 0);
        this.animator.rotate(this.legleft, rad(15), rad(15), 0);
        this.animator.rotate(this.armleft, rad(-50), 0, rad(-105));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(-20), 0, 0);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.move(this.armleft, 0, 0, -2);
        this.animator.rotate(this.armleft, rad(-90), 0, rad(15));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityFroststalker.ANIMATION_SLASH_R);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.body, rad(-15), rad(15), 0);
        this.animator.rotate(this.neck, rad(15), rad(-15), 0);
        this.animator.rotate(this.legright, rad(15), rad(-15), 0);
        this.animator.rotate(this.legleft, rad(15), rad(-15), 0);
        this.animator.rotate(this.armright, rad(-50), 0, rad(105));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.neck, rad(-20), 0, 0);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.move(this.armright, 0, 0, -2);
        this.animator.rotate(this.armright, rad(-90), 0, rad(-15));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityFroststalker.ANIMATION_SHOVE);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 4);
        this.animator.move(this.legright, 0, 0, -1);
        this.animator.move(this.legleft, 0, 0, -1);
        this.animator.rotate(this.legright, rad(-25), 0, 0);
        this.animator.rotate(this.legleft, rad(-25), 0, 0);
        this.animator.rotate(this.neck, rad(35), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.move(this.body, 0, 0, -7);
        this.animator.rotate(this.legright, rad(25), 0, 0);
        this.animator.rotate(this.legleft, rad(25), 0, 0);
        this.animator.rotate(this.neck, rad(25), 0, 0);
        this.animator.rotate(this.head, rad(15), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityFroststalker entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float spikeSpeed = 0.9f;
        float spikeDegree = 0.4f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.4f;
        float partialTick = ageInTicks - entity.tickCount;
        float turnAngle = entity.prevTurnAngle
                + (entity.getTurnAngle() - entity.prevTurnAngle) * partialTick;
        float bipedProgress = entity.prevBipedProgress
                + (entity.bipedProgress - entity.prevBipedProgress) * partialTick;
        float quadProgress = 5.0f - bipedProgress;
        float tackleProgress = entity.prevTackleProgress
                + (entity.tackleProgress - entity.prevTackleProgress) * partialTick;
        float spikeProgress = entity.prevSpikeShakeProgress
                + (entity.spikeShakeProgress - entity.prevSpikeShakeProgress) * partialTick;
        var tailBoxes = new Part[]{this.tail1, this.tail2};
        this.chainSwing(tailBoxes, idleSpeed, idleDegree * 0.3f, -2f, ageInTicks, 1.0f);
        this.walk(this.neck, idleSpeed * 0.4f, idleDegree * 0.2f, false, 1f, -0.01f, ageInTicks, 1);
        this.walk(this.head, idleSpeed * 0.4f, idleDegree * 0.2f, true, 1f, -0.01f, ageInTicks, 1);
        this.chainSwing(tailBoxes, walkSpeed, walkDegree, -3, limbSwing, limbSwingAmount);
        this.walk(this.body, walkSpeed, walkDegree * 0.1f, false, -1f, 0f, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.walk(this.legleft, walkSpeed, walkDegree * 1.85f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.legright, walkSpeed, walkDegree * 1.85f, true, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.armleft, walkSpeed, walkDegree * 1.85f, true, 2f, 0f, limbSwing,
                limbSwingAmount * quadProgress * 0.2f);
        this.walk(this.armright, walkSpeed, walkDegree * 1.85f, false, 2f, 0f, limbSwing,
                limbSwingAmount * quadProgress * 0.2f);
        this.bob(this.body, walkSpeed * 0.5f, walkDegree * 4f, true, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.progressRotationPrev(this.armright, bipedProgress, rad(20), rad(10), 0, 5f);
        this.progressRotationPrev(this.armleft, bipedProgress, rad(20), rad(-10), 0, 5f);
        this.progressRotationPrev(this.neck, bipedProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.head, bipedProgress, rad(-30), 0, 0, 5f);
        this.progressPositionPrev(this.neck, bipedProgress, 0, 0, -1, 5f);
        this.progressPositionPrev(this.head, bipedProgress, 0, 0, -1, 5f);
        this.progressPositionPrev(this.tail1, quadProgress, 0, 0, -1, 5f);
        this.progressRotationPrev(this.tail1, quadProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.tail2, quadProgress, rad(10), 0, 0, 5f);
        this.flap(this.neck, walkSpeed, walkDegree * 0.5f, false, 4f, 0, limbSwing,
                limbSwingAmount * quadProgress * 0.2f);
        this.flap(this.head, walkSpeed, walkDegree * 0.5f, true, 4f, 0, limbSwing,
                limbSwingAmount * quadProgress * 0.2f);
        this.walk(this.armleft, walkSpeed, walkDegree * 0.5f, true, 3f, 0.12f, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.walk(this.armright, walkSpeed, walkDegree * 0.5f, true, 3f, 0.12f, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.walk(this.neck, walkSpeed, walkDegree * 0.5f, false, 2f, -0.1f, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.walk(this.head, walkSpeed, walkDegree * 0.5f, true, 2f, -0.1f, limbSwing,
                limbSwingAmount * bipedProgress * 0.2f);
        this.armleft.y -= bipedProgress * 0.5f;
        this.armright.y -= bipedProgress * 0.5f;
        float yawAmount = turnAngle / 57.295776f * 0.5f * bipedProgress * 0.2f * limbSwingAmount;
        this.head.rotateY(-yawAmount * 0.5f);
        this.neck.rotateY(-yawAmount);
        this.body.rotateZ(yawAmount);
        this.legleft.rotateZ(-yawAmount);
        this.legright.y += 1.5f * yawAmount;
        this.legleft.y -= 1.5f * yawAmount;
        this.legright.rotateZ(-yawAmount);
        this.progressRotationPrev(this.body, tackleProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.neck, tackleProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.head, tackleProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.armright, tackleProgress, rad(-50), 0, rad(40), 5f);
        this.progressRotationPrev(this.armleft, tackleProgress, rad(-50), 0, rad(-40), 5f);
        this.progressRotationPrev(this.legright, tackleProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.legleft, tackleProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.tail1, tackleProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.jaw, tackleProgress, rad(20), 0, 0, 5f);
        this.chainSwing(tailBoxes, spikeSpeed, spikeDegree, 0, ageInTicks, spikeProgress * 0.2f);
        this.flap(this.body, spikeSpeed, spikeDegree, false, 0f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.flap(this.neck, spikeSpeed, spikeDegree, false, 1f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.flap(this.head, spikeSpeed, spikeDegree, true, 2f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.swing(this.body, spikeSpeed, spikeDegree * 0.5f, false, 1f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.flap(this.legleft, spikeSpeed, spikeDegree, true, 0f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.flap(this.legright, spikeSpeed, spikeDegree, true, 0f, 0f, ageInTicks,
                spikeProgress * 0.2f);
        this.faceTarget(netHeadYaw, headPitch, 1.0f, this.head, this.neck);
    }
}
