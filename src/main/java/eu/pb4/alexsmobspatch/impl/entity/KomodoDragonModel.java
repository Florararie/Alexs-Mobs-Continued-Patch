package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityKomodoDragon;

import java.util.List;

/**
 * The mod's {@code ModelKomodoDragon} on the server: the same part tree, walking pose, sitting
 * and the jostling pose and tongue flick.
 */
final class KomodoDragonModel extends MobModel<EntityKomodoDragon> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5, -4, -11, 10, 9, 23, 0, 0)),
            "neck", List.of(MobGeometry.box(-3.5f, -3, -7, 7, 7, 6, 0, 60)),
            "head", List.of(MobGeometry.box(-3.5f, -2, -10, 7, 5, 10, 44, 0)),
            "tongue", List.of(MobGeometry.box(-1.5f, 0, -7, 3, 0, 7, 60, 26)),
            "tail1", List.of(MobGeometry.box(-3, -2, 1, 6, 6, 20, 0, 33)),
            "tail2", List.of(MobGeometry.box(-1.5f, -2, 1, 3, 4, 18, 35, 42)),
            "left_arm", List.of(
                    MobGeometry.box(-2, -3, -2, 4, 12, 4, 0, 33),
                    MobGeometry.box(-4, 8.99f, -5, 8, 0, 7, 57, 34)),
            "right_arm", List.of(
                    MobGeometry.box(-2, -3, -2, 4, 12, 4, 0, 33, true),
                    MobGeometry.box(-4, 8.99f, -5, 8, 0, 7, 57, 34, true)),
            "left_leg", List.of(
                    MobGeometry.box(-1, -3, -2, 4, 12, 5, 0, 0),
                    MobGeometry.box(-3, 8.99f, -5, 8, 0, 7, 33, 33)),
            "right_leg", List.of(
                    MobGeometry.box(-3, -3, -2, 4, 12, 5, 0, 0, true),
                    MobGeometry.box(-5, 8.99f, -5, 8, 0, 7, 33, 33, true))
    ));

    final Part root;
    final Part body;
    final Part neck;
    final Part head;
    final Part tongue;
    final Part tail1;
    final Part tail2;
    final Part left_shoulder;
    final Part left_arm;
    final Part right_shoulder;
    final Part right_arm;
    final Part left_hip;
    final Part left_leg;
    final Part right_hip;
    final Part right_leg;

    KomodoDragonModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -11.0f, -1.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, -1.0f, -10.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -1.0f, -7.0f));
        this.tongue = this.head.add(new Part("tongue", 0.0f, 1.0f, -10.0f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -1.0f, 11.0f)
                .rotation(rad(-23f), 0.0f, 0.0f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 1.0f, 20.0f)
                .rotation(rad(23f), 0.0f, 0.0f));
        this.left_shoulder = this.body.add(new Part(null, 1.5f, 2.0f, -5.5f));
        this.left_arm = this.left_shoulder.add(new Part("left_arm", 4.5f, 0.0f, -0.5f));
        this.right_shoulder = this.body.add(new Part(null, -1.5f, 2.0f, -5.5f));
        this.right_arm = this.right_shoulder.add(new Part("right_arm", -4.5f, 0.0f, -0.5f));
        this.left_hip = this.body.add(new Part(null, 1.5f, 2.0f, 7.5f));
        this.left_leg = this.left_hip.add(new Part("left_leg", 2.5f, 0.0f, 0.5f));
        this.right_hip = this.body.add(new Part(null, -1.5f, 2.0f, 7.5f));
        this.right_leg = this.right_hip.add(new Part("right_leg", -2.5f, 0.0f, 0.5f));
        this.init(this.root);
    }

    void setupAnim(EntityKomodoDragon entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.7f;
        float idleDegree = 0.7f;
        float walkSpeed = 0.5f;
        float walkDegree = 0.7f;
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float jostleProgress = entity.prevJostleProgress
                + (entity.jostleProgress - entity.prevJostleProgress) * partialTick;
        float jostleAngle = entity.prevJostleAngle
                + (entity.getJostleAngle() - entity.prevJostleAngle) * partialTick;
        float toungeF = (float) Math.min(Math.sin(ageInTicks * 0.3f), 0) * 9f;
        float toungeMinus = (float) Math.max(Math.sin(ageInTicks * 0.3f), 0);
        this.progressRotationPrev(this.tail1, limbSwingAmount, rad(13), 0, 0, 1f);
        this.progressRotationPrev(this.tail2, limbSwingAmount, rad(-13), 0, 0, 1f);
        this.progressPositionPrev(this.body, sitProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.right_leg, sitProgress, 0, 3, 0, 5f);
        this.progressPositionPrev(this.left_leg, sitProgress, 0, 3, 0, 5f);
        this.progressPositionPrev(this.left_arm, sitProgress, 0, 1.5f, 0, 5f);
        this.progressPositionPrev(this.right_arm, sitProgress, 0, 1.5f, 0, 5f);
        this.progressRotationPrev(this.body, sitProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(8), 0, 0, 5f);
        this.progressRotationPrev(this.tail1, sitProgress, rad(35), rad(15), 0, 5f);
        this.progressRotationPrev(this.right_leg, sitProgress, rad(25), rad(-25), rad(70), 5f);
        this.progressRotationPrev(this.left_leg, sitProgress, rad(25), rad(25), rad(-70), 5f);
        this.progressRotationPrev(this.right_arm, sitProgress, rad(25), rad(-15), 0, 5f);
        this.progressRotationPrev(this.left_arm, sitProgress, rad(25), rad(15), 0, 5f);
        this.progressRotationPrev(this.body, jostleProgress, rad(-55), 0, 0, 5f);
        this.progressPositionPrev(this.body, jostleProgress, 0, -6, -3, 5f);
        this.progressRotationPrev(this.right_leg, jostleProgress, rad(55), rad(-15), 0, 5f);
        this.progressRotationPrev(this.left_leg, jostleProgress, rad(55), rad(15), 0, 5f);
        this.progressRotationPrev(this.tail1, jostleProgress, rad(60), 0, 0, 5f);
        this.progressRotationPrev(this.neck, jostleProgress, rad(2), 0, 0, 5f);
        this.progressRotationPrev(this.head, jostleProgress, rad(14), 0, 0, 5f);
        this.progressPositionPrev(this.right_arm, jostleProgress, 0, 0, -2, 5f);
        this.progressPositionPrev(this.left_arm, jostleProgress, 0, 0, -2, 5f);
        this.progressRotationPrev(this.right_arm, jostleProgress, rad(-10), rad(90), 0, 5f);
        this.progressRotationPrev(this.left_arm, jostleProgress, rad(-10), rad(-90), 0, 5f);

        this.flap(this.body, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.body, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.neck, walkSpeed, walkDegree * -0.25f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.neck, walkSpeed, walkDegree * -0.25f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.head, walkSpeed, walkDegree * -0.25f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.head, walkSpeed, walkDegree * -0.25f, false, 1f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.tail1, walkSpeed, walkDegree * -0.5f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail1, walkSpeed, walkDegree * 0.5f, false, 2f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.tail2, walkSpeed, walkDegree * 0.5f, false, 2f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree * 1.2f, false, -2.5f, -0.25f, limbSwing,
                limbSwingAmount);
        this.walk(this.right_arm, walkSpeed, walkDegree * 1.2f, true, -2.5f, 0.25f, limbSwing,
                limbSwingAmount);
        this.walk(this.right_leg, walkSpeed, walkDegree * 1.2f, false, -2.5f, 0.25f, limbSwing,
                limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree * 1.2f, true, -2.5f, -0.25f, limbSwing,
                limbSwingAmount);
        this.flap(this.left_arm, walkSpeed, walkDegree, false, -2.5f, -0.25f, limbSwing,
                limbSwingAmount);
        this.flap(this.right_arm, walkSpeed, walkDegree, false, -2.5f, 0.25f, limbSwing,
                limbSwingAmount);
        this.flap(this.right_leg, walkSpeed, walkDegree, false, -2.5f, 0.25f, limbSwing,
                limbSwingAmount);
        this.flap(this.left_leg, walkSpeed, walkDegree, false, -2.5f, -0.25f, limbSwing,
                limbSwingAmount);

        this.left_arm.y += 1.5f * (float) (Math.sin(limbSwing * walkSpeed - 2.5f)
                * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
        this.right_arm.y += 1.5f * (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5f)
                * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
        this.left_leg.y += 1.5f * (float) (Math.sin(limbSwing * walkSpeed - 2.5f)
                * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
        this.right_leg.y += 1.5f * (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5f)
                * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);

        this.walk(this.tongue, idleSpeed * 2f, idleDegree, false, 0f, 0f, ageInTicks,
                toungeMinus);
        this.walk(this.neck, idleSpeed * 0.1f, idleDegree * 0.1f, false, 2f, 0f, ageInTicks, 1f);
        this.walk(this.head, idleSpeed * 0.1f, idleDegree * 0.1f, false, 4f, 0f, ageInTicks, 1f);
        this.tongue.z -= toungeF;
        this.progressPositionPrev(this.neck, jostleProgress, 0, 0, 1, 5f);
        this.progressPositionPrev(this.head, jostleProgress, 0, 0, 1, 5f);
        if (jostleProgress > 0) {
            float jostleScale = 2.5f;
            float yawAmount = jostleAngle / 57.295776f * jostleProgress * 0.2f * jostleScale;
            float inv = (10f - Math.abs(jostleAngle)) / 57.295776f * jostleProgress * 0.2f
                    * jostleScale * 0.5f;
            this.right_shoulder.rotateX(yawAmount);
            this.left_shoulder.rotateX(yawAmount);
            this.neck.rotateY(yawAmount);
            this.head.rotateY(yawAmount);
            this.neck.rotateX(-inv);
            this.head.rotateX(-inv);
        } else {
            this.faceTarget(netHeadYaw, headPitch, 1, this.neck, this.head);
        }
    }
}
