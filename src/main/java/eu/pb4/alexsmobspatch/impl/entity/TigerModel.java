package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTiger;

import java.util.List;

/**
 * The mod's {@code ModelTiger} on the server: the same part tree, paw swipes, tail flick, leap,
 * sitting, sleeping and holding poses and its walk and run motion.
 */
final class TigerModel extends MobModel<EntityTiger> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5, -6, -12, 10, 11, 22, 0, 0)),
            "tail", List.of(MobGeometry.box(-1.5f, -1, 0, 3, 9, 3, 46, 34)),
            "tail2", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 9, 3, -0.1f, 43, 0, false)),
            "head", List.of(
                    MobGeometry.box(-4, -4, -6, 8, 7, 6, 0, 34),
                    MobGeometry.box(4, -1, -5, 1, 4, 2, 9, 15),
                    MobGeometry.box(-5, -1, -5, 1, 4, 2, 9, 15, true)),
            "earleft", List.of(MobGeometry.box(0, -2, -2, 1, 2, 3, 0, 15)),
            "earright", List.of(MobGeometry.box(-1, -2, -2, 1, 2, 3, 0, 15, true)),
            "snout", List.of(MobGeometry.box(-2, 0, -3, 4, 4, 3, 43, 13)),
            "legleft", List.of(MobGeometry.box(-2, -2, -3, 4, 11, 5, 0, 48)),
            "legright", List.of(MobGeometry.box(-2, -2, -3, 4, 11, 5, 0, 48, true)),
            "armleft", List.of(MobGeometry.box(-2, -5.5f, -2, 4, 21, 4, 29, 34)),
            "armright", List.of(MobGeometry.box(-2, -5.5f, -2, 4, 21, 4, 29, 34, true))
    ));

    final Part root;
    final Part body;
    final Part tail;
    final Part tail2;
    final Part head;
    final Part earleft;
    final Part earright;
    final Part snout;
    final Part legleft;
    final Part legright;
    final Part armleft;
    final Part armright;
    private final MobAnimator animator = new MobAnimator();

    TigerModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -14.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -4.0f, 8.6f)
                .rotation(0.0873f, 0.0f, 0.0f));
        this.tail2 = this.tail.add(new Part("tail2", 0.0f, 7.9f, 0.0f)
                .rotation(0.2182f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -4.0f, -12.0f));
        this.earleft = this.head.add(new Part("earleft", 3.0f, -4.0f, -2.0f));
        this.earright = this.head.add(new Part("earright", -3.0f, -4.0f, -2.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, -1.0f, -6.0f)
                .rotation(0.1745f, 0.0f, 0.0f));
        this.legleft = this.body.add(new Part("legleft", 2.9f, 5.0f, 7.9f));
        this.legright = this.body.add(new Part("legright", -2.9f, 5.0f, 7.9f));
        this.armleft = this.body.add(new Part("armleft", 3.5f, -1.5f, -9.0f));
        this.armright = this.body.add(new Part("armright", -3.5f, -1.5f, -9.0f));
        this.init(this.root);
    }

    private void animate(EntityTiger entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntityTiger.ANIMATION_PAW_R);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.rotate(this.tail, rad(10), 0, 0);
        this.animator.rotate(this.armleft, rad(-20), 0, 0);
        this.animator.rotate(this.armright, rad(-20), 0, 0);
        this.animator.move(this.body, 0, 0, 3);
        this.animator.move(this.armright, 0, 1, 0);
        this.animator.move(this.armleft, 0, 1, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(35), 0, 0);
        this.animator.rotate(this.armleft, rad(-30), 0, 0);
        this.animator.rotate(this.armright, rad(-70), 0, rad(20));
        this.animator.rotate(this.tail, rad(50), 0, 0);
        this.animator.rotate(this.tail2, rad(10), 0, 0);
        this.animator.move(this.body, 0, -3, -3);
        this.animator.rotate(this.body, rad(-30), 0, 0);
        this.animator.rotate(this.legleft, rad(30), 0, 0);
        this.animator.rotate(this.legright, rad(30), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(35), 0, 0);
        this.animator.rotate(this.armleft, rad(10), 0, rad(-10));
        this.animator.rotate(this.armright, rad(-40), 0, rad(-20));
        this.animator.rotate(this.tail, rad(50), 0, 0);
        this.animator.rotate(this.tail2, rad(10), 0, 0);
        this.animator.move(this.body, 0, -3, -3);
        this.animator.move(this.armright, -1, 0, 0);
        this.animator.rotate(this.body, rad(-30), 0, 0);
        this.animator.rotate(this.legleft, rad(30), 0, 0);
        this.animator.rotate(this.legright, rad(30), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityTiger.ANIMATION_PAW_L);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.rotate(this.tail, rad(10), 0, 0);
        this.animator.rotate(this.armleft, rad(-20), 0, 0);
        this.animator.rotate(this.armright, rad(-20), 0, 0);
        this.animator.move(this.body, 0, 0, 3);
        this.animator.move(this.armright, 0, 1, 0);
        this.animator.move(this.armleft, 0, 1, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(35), 0, 0);
        this.animator.rotate(this.armleft, rad(-70), 0, rad(-20));
        this.animator.rotate(this.armright, rad(-30), 0, 0);
        this.animator.rotate(this.tail, rad(50), 0, 0);
        this.animator.rotate(this.tail2, rad(10), 0, 0);
        this.animator.move(this.body, 0, -3, -3);
        this.animator.rotate(this.body, rad(-30), 0, 0);
        this.animator.rotate(this.legleft, rad(30), 0, 0);
        this.animator.rotate(this.legright, rad(30), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, rad(35), 0, 0);
        this.animator.rotate(this.armleft, rad(-40), 0, rad(10));
        this.animator.rotate(this.armright, rad(10), 0, rad(20));
        this.animator.rotate(this.tail, rad(50), 0, 0);
        this.animator.rotate(this.tail2, rad(10), 0, 0);
        this.animator.move(this.body, 0, -3, -3);
        this.animator.move(this.armleft, 1, 0, 0);
        this.animator.rotate(this.body, rad(-30), 0, 0);
        this.animator.rotate(this.legleft, rad(30), 0, 0);
        this.animator.rotate(this.legright, rad(30), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityTiger.ANIMATION_TAIL_FLICK);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.tail, rad(10), 0, rad(30));
        this.animator.rotate(this.tail2, rad(10), 0, rad(20));
        this.animator.endKeyframe();
        this.animator.startKeyframe(10);
        this.animator.rotate(this.tail, rad(10), 0, rad(-30));
        this.animator.rotate(this.tail2, rad(10), 0, rad(-20));
        this.animator.endKeyframe();
        this.animator.startKeyframe(10);
        this.animator.rotate(this.tail, rad(10), 0, rad(30));
        this.animator.rotate(this.tail2, rad(10), 0, rad(20));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
        this.animator.setAnimation(EntityTiger.ANIMATION_LEAP);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 1, 3);
        this.animator.move(this.head, 0, 2, 0);
        this.animator.move(this.armright, 0, 1, 2);
        this.animator.move(this.armleft, 0, 1, 2);
        this.animator.rotate(this.head, rad(-15), 0, 0);
        this.animator.rotate(this.tail, rad(10), 0, 0);
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.armleft, rad(-50), 0, 0);
        this.animator.rotate(this.armright, rad(-50), 0, 0);
        this.animator.rotate(this.legright, rad(-20), 0, 0);
        this.animator.rotate(this.legleft, rad(-20), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.tail, rad(90), 0, 0);
        this.animator.rotate(this.tail2, rad(-10), 0, 0);
        this.animator.rotate(this.legleft, rad(30), 0, rad(-10));
        this.animator.rotate(this.legright, rad(30), 0, rad(10));
        this.animator.rotate(this.armright, rad(-60), 0, rad(30));
        this.animator.rotate(this.armleft, rad(-60), 0, rad(-30));
        this.animator.move(this.armright, -1, -1, 1);
        this.animator.move(this.armleft, 1, -1, 1);
        this.animator.move(this.legright, 0, -4, -1);
        this.animator.move(this.legleft, 0, -4, -1);
        this.animator.move(this.body, 0, -5, 4);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityTiger entity, float limbSwing, float limbSwingAmount, float ageInTicks,
                   float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.8f;
        float runSpeed = 1.0f;
        float runDegree = 0.8f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float moveProgress = 5f * limbSwingAmount;
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float holdProgress = entity.prevHoldProgress
                + (entity.holdProgress - entity.prevHoldProgress) * partialTick;
        float sleepProgress = entity.prevSleepProgress
                + (entity.sleepProgress - entity.prevSleepProgress) * partialTick;
        boolean leftSleep = entity.getId() % 2 == 0;
        this.walk(this.tail, idleSpeed, idleDegree, false, -2f, 0.1f, ageInTicks, 1);
        this.flap(this.tail, idleSpeed, idleDegree * 1.2f, false, 2f, 0f, ageInTicks, 1);
        this.flap(this.tail2, idleSpeed, idleDegree * 2f, false, 2f, 0f, ageInTicks, 1);
        Part[] tailBoxes = new Part[]{this.tail, this.tail2};
        this.progressRotationPrev(this.tail, moveProgress, rad(40), 0, 0, 5f);
        this.progressPositionPrev(this.head, Math.min(moveProgress * 2f, 5f), 0, 2, 0, 5f);
        this.progressPositionPrev(this.tail, moveProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.body, moveProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.armleft, moveProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.armright, moveProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.legleft, moveProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.legright, moveProgress, 0, -1, 0, 5f);
        if (entity.isRunning()) {
            this.chainFlap(tailBoxes, runSpeed, runDegree * 0.5f, -1, limbSwing, limbSwingAmount);
            this.bob(this.body, runSpeed, runDegree * 2, false, limbSwing, limbSwingAmount);
            this.bob(this.head, runSpeed, runDegree * -1, false, limbSwing, limbSwingAmount);
            this.walk(this.armleft, runSpeed, runDegree * 0.75f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.armright, runSpeed, runDegree * 0.75f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legright, runSpeed, runDegree, false, 0.5f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legleft, runSpeed, runDegree, false, 0.5f, 0f, limbSwing,
                    limbSwingAmount);
        } else {
            this.chainFlap(tailBoxes, walkSpeed, walkDegree, -1, limbSwing, limbSwingAmount);
            this.flap(this.body, walkSpeed, walkDegree * 0.3f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.head, walkSpeed, -walkDegree * 0.3f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.armleft, walkSpeed, -walkDegree * 0.1f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.armright, walkSpeed, -walkDegree * 0.1f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.legleft, walkSpeed, -walkDegree * 0.3f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.legright, walkSpeed, -walkDegree * 0.3f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.armright, walkSpeed, walkDegree * 0.5f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.armright, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
            this.walk(this.armleft, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.armleft, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
            this.walk(this.legright, walkSpeed, walkDegree * 0.8f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.legright, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
            this.walk(this.legleft, walkSpeed, walkDegree * 0.8f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.legleft, walkSpeed, -walkDegree, false, limbSwing, limbSwingAmount);
            this.bob(this.body, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        }
        this.progressRotationPrev(this.legleft, sitProgress, rad(-90), rad(-20), 0, 5f);
        this.progressRotationPrev(this.legright, sitProgress, rad(-90), rad(20), 0, 5f);
        this.progressRotationPrev(this.armleft, sitProgress, rad(-50), 0, 0, 5f);
        this.progressRotationPrev(this.armright, sitProgress, rad(-50), 0, 0, 5f);
        float tailAngle = entity.getId() % 2 == 0 ? 1 : -1;
        this.progressRotationPrev(this.tail, sitProgress, rad(20), rad(tailAngle * -15),
                rad(tailAngle * 15), 5f);
        this.progressRotationPrev(this.tail2, sitProgress, rad(20), rad(tailAngle * -30),
                rad(tailAngle * 30), 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 5, 0, 5f);
        this.progressPositionPrev(this.tail, sitProgress, 0, 2, 0, 5f);
        this.progressPositionPrev(this.tail2, sitProgress, tailAngle, 0, 0, 5f);
        this.progressPositionPrev(this.armright, sitProgress, 0, -1, 4, 5f);
        this.progressPositionPrev(this.armleft, sitProgress, 0, -1, 4, 5f);
        this.progressPositionPrev(this.legright, sitProgress, 0, 2.8f, -0.5f, 5f);
        this.progressPositionPrev(this.legleft, sitProgress, 0, 2.8f, -0.5f, 5f);
        if (leftSleep) {
            this.progressRotationPrev(this.body, sleepProgress, 0, 0, rad(-90), 5f);
            this.progressRotationPrev(this.head, sleepProgress, 0, 0, rad(73), 5f);
            this.progressRotationPrev(this.tail, sleepProgress, 0, 0, rad(20), 5f);
            this.progressRotationPrev(this.tail2, sleepProgress, 0, 0, rad(-20), 5f);
            this.progressRotationPrev(this.armleft, sleepProgress, rad(-10), 0, rad(10), 5f);
            this.progressRotationPrev(this.armright, sleepProgress, rad(-20), 0, 0, 5f);
            this.progressRotationPrev(this.legright, sleepProgress, rad(-20), 0, 0, 5f);
            this.progressRotationPrev(this.legleft, sleepProgress, rad(10), 0, rad(20), 5f);
            this.progressPositionPrev(this.armleft, sleepProgress, 1, -1, 0, 5f);
            this.progressPositionPrev(this.armright, sleepProgress, 0.5f, -1, 1, 5f);
            this.progressPositionPrev(this.body, sleepProgress, 0, 9, 0, 5f);
            this.progressPositionPrev(this.head, sleepProgress, 0, 1, 0, 5f);
        } else {
            this.progressRotationPrev(this.body, sleepProgress, 0, 0, rad(90), 5f);
            this.progressRotationPrev(this.head, sleepProgress, 0, 0, rad(-73), 5f);
            this.progressRotationPrev(this.tail, sleepProgress, 0, 0, rad(-20), 5f);
            this.progressRotationPrev(this.tail2, sleepProgress, 0, 0, rad(20), 5f);
            this.progressRotationPrev(this.armright, sleepProgress, rad(-10), 0, rad(-10), 5f);
            this.progressRotationPrev(this.armleft, sleepProgress, rad(-20), 0, 0, 5f);
            this.progressRotationPrev(this.legleft, sleepProgress, rad(-20), 0, 0, 5f);
            this.progressRotationPrev(this.legright, sleepProgress, rad(10), 0, rad(-20), 5f);
            this.progressPositionPrev(this.armright, sleepProgress, -1, -1, 0, 5f);
            this.progressPositionPrev(this.armleft, sleepProgress, -0.5f, -1, 1, 5f);
            this.progressPositionPrev(this.body, sleepProgress, 0, 9, 0, 5f);
            this.progressPositionPrev(this.head, sleepProgress, 0, 1, 0, 5f);
        }
        this.progressRotationPrev(this.body, holdProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, holdProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.legleft, holdProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.legright, holdProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.armright, holdProgress, rad(-60), rad(-5), 0, 5f);
        this.progressRotationPrev(this.armleft, holdProgress, rad(-60), rad(5), 0, 5f);
        this.progressPositionPrev(this.body, holdProgress, 0, 3, 0, 5f);
        this.progressPositionPrev(this.head, holdProgress, 0, -1, 1, 5f);
        this.progressPositionPrev(this.armleft, holdProgress, 2, -2, -1, 5f);
        this.progressPositionPrev(this.armright, holdProgress, -2, -2, -1, 5f);
        this.flap(this.head, 0.85f, 0.3f, false, 0f, 0f, ageInTicks, holdProgress * 0.2f);
        this.flap(this.tail, 0.85f, 0.3f, false, 0f, 0f, ageInTicks, holdProgress * 0.2f);
        this.flap(this.tail2, 0.85f, 0.3f, false, 0f, 0f, ageInTicks, holdProgress * 0.2f);
        this.flap(this.earleft, 0.85f, 0.3f, false, -1f, 0f, ageInTicks, holdProgress * 0.2f);
        this.flap(this.earright, 0.85f, 0.3f, false, -1f, 0f, ageInTicks, holdProgress * 0.2f);
        if (sleepProgress == 0) {
            this.faceTarget(netHeadYaw, headPitch, 1.2f, this.head);
        }
    }
}
