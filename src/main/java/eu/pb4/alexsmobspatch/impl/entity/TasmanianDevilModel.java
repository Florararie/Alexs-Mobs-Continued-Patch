package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTasmanianDevil;

import java.util.List;

/**
 * The mod's {@code ModelTasmanianDevil} on the server: the same nine-part devil with its sitting,
 * basking, howl and bite poses.
 */
final class TasmanianDevilModel extends MobModel<EntityTasmanianDevil> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -3, -5, 7, 6, 11, 0, 0)),
            "armLeft", List.of(MobGeometry.box(-1, -1, -1, 2, 4, 2, 26, 18)),
            "armRight", List.of(MobGeometry.box(-1, -1, -1, 2, 4, 2, 26, 18, true)),
            "legLeft", List.of(MobGeometry.box(-1, -1, -1, 2, 4, 2, 0, 0)),
            "legRight", List.of(MobGeometry.box(-1, -1, -1, 2, 4, 2, 0, 0, true)),
            "head", List.of(
                    MobGeometry.box(-3, -2, -3, 6, 4, 4, 0, 18),
                    MobGeometry.box(-2, -2, -6, 4, 4, 3, 26, 0)),
            "earLeft", List.of(MobGeometry.box(-1, -3, -1, 3, 3, 1, 0, 27)),
            "earRight", List.of(MobGeometry.box(-2, -3, -1, 3, 3, 1, 0, 27, true)),
            "tail", List.of(MobGeometry.box(-1, 0, 0, 2, 2, 6, 15, 21))
    ));

    final Part body;
    final Part armLeft;
    final Part armRight;
    final Part legLeft;
    final Part legRight;
    final Part head;
    final Part earLeft;
    final Part earRight;
    final Part tail;
    private final MobAnimator animator = new MobAnimator();

    TasmanianDevilModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -6.0f, 0.0f));
        this.armLeft = this.body.add(new Part("armLeft", 2.6f, 3.0f, -3.0f));
        this.armRight = this.body.add(new Part("armRight", -2.6f, 3.0f, -3.0f));
        this.legLeft = this.body.add(new Part("legLeft", 2.6f, 3.0f, 4.0f));
        this.legRight = this.body.add(new Part("legRight", -2.6f, 3.0f, 4.0f));
        this.head = this.body.add(new Part("head", 0.0f, -2.0f, -6.0f));
        this.earLeft = this.head.add(new Part("earLeft", 2.0f, -1.0f, 0.0f))
                .rotation(0.2182f, 0.0f, 0.3054f);
        this.earRight = this.head.add(new Part("earRight", -2.0f, -1.0f, 0.0f))
                .rotation(0.2182f, 0.0f, -0.3054f);
        this.tail = this.body.add(new Part("tail", 0.0f, -2.0f, 6.0f))
                .rotation(-0.5236f, 0.0f, 0.0f);
        this.init(root);
    }

    private void animate(EntityTasmanianDevil entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityTasmanianDevil.ANIMATION_ATTACK);
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(10f), 0, 0);
        this.animator.move(this.head, 0, -1, 1.5f);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(-15f), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
        this.animator.endKeyframe();
        this.animator.setAnimation(EntityTasmanianDevil.ANIMATION_HOWL);
        this.animator.startKeyframe(10);
        this.animator.rotate(this.head, rad(-45f), rad(45f), 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(20);
        this.animator.rotate(this.head, rad(-45f), rad(-45f), 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityTasmanianDevil entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float walkSpeed = 1f;
        float walkDegree = 0.5f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float baskProgress0 = entity.prevBaskProgress
                + (entity.baskProgress - entity.prevBaskProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float baskProgress = Math.max(0, baskProgress0 - sitProgress);
        this.progressRotationPrev(this.tail, limbSwingAmount, rad(10), 0, 0, 1f);
        this.progressRotationPrev(this.body, sitProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.armRight, sitProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.armLeft, sitProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sitProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.legRight, sitProgress, rad(-40), rad(40), 0, 5f);
        this.progressRotationPrev(this.legLeft, sitProgress, rad(-40), rad(-40), 0, 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 0.5f, 0f, 5f);
        this.progressPositionPrev(this.armRight, sitProgress, 0, 1f, 1.2f, 5f);
        this.progressPositionPrev(this.armLeft, sitProgress, 0, 1f, 1.2f, 5f);
        this.progressPositionPrev(this.legLeft, sitProgress, 1, -1.5f, 0f, 5f);
        this.progressPositionPrev(this.legRight, sitProgress, -1, -1.5f, 0f, 5f);
        this.progressRotationPrev(this.armRight, baskProgress, rad(-80), rad(40), 0, 5f);
        this.progressRotationPrev(this.armLeft, baskProgress, rad(-80), rad(-40), 0, 5f);
        this.progressRotationPrev(this.legRight, baskProgress, rad(80), rad(-20), 0, 5f);
        this.progressRotationPrev(this.legLeft, baskProgress, rad(80), rad(20), 0, 5f);
        this.progressRotationPrev(this.tail, baskProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.head, baskProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.earRight, baskProgress, 0, rad(40), 0, 5f);
        this.progressRotationPrev(this.earLeft, baskProgress, 0, rad(-40), 0, 5f);
        this.progressPositionPrev(this.body, baskProgress, 0, 3, 0f, 5f);
        this.progressPositionPrev(this.head, baskProgress, 0, 1.2f, 0f, 5f);
        this.progressPositionPrev(this.armRight, baskProgress, 0, -1, -1.2f, 5f);
        this.progressPositionPrev(this.armLeft, baskProgress, 0, -1, -1.2f, 5f);
        this.progressPositionPrev(this.legLeft, baskProgress, 1, -1, 0f, 5f);
        this.progressPositionPrev(this.legRight, baskProgress, -1, -1, 0f, 5f);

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
        this.swing(this.body, walkSpeed, walkDegree * 0.6f, true, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 0.6f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.head, walkSpeed, walkDegree * 0.6f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.body, walkSpeed, walkDegree * 0.05f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.tail, walkSpeed, walkDegree * 0.6f, true, -1f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.bob(this.head, walkSpeed, walkDegree * 0.6f, false, limbSwing, limbSwingAmount);
        this.swing(this.earRight, walkSpeed, walkDegree * 0.6f, false, -1f, 0.3f, limbSwing,
                limbSwingAmount);
        this.swing(this.earLeft, walkSpeed, walkDegree * 0.6f, true, -1f, 0.3f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail, idleSpeed, idleDegree * 0.9f, false, 1f, 0f, ageInTicks, 1);
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
    }
}
