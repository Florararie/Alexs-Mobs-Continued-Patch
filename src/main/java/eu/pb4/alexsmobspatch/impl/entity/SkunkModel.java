package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkunk;

import java.util.List;

/**
 * The mod's {@code ModelSkunk} on the server: the same part tree, the spraying pose and the
 * walking and head poses.
 */
final class SkunkModel extends MobModel<EntitySkunk> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -4, -4.5f, 7, 6, 9, 0, 0)),
            "leftLeg", List.of(MobGeometry.box(-1, -1, -3, 2, 2, 4, 0, 33)),
            "rightLeg", List.of(MobGeometry.box(-1, -1, -3, 2, 2, 4, 0, 33, true)),
            "leftArm", List.of(MobGeometry.box(-1, -1, -3, 2, 2, 4, 32, 31)),
            "rightArm", List.of(MobGeometry.box(-1, -1, -3, 2, 2, 4, 32, 31, true)),
            "tail", List.of(
                    MobGeometry.box(-3, -10, 0, 6, 12, 4, 0, 16),
                    MobGeometry.box(-3, -10, 4, 6, 7, 5, 21, 16)),
            "head", List.of(
                    MobGeometry.box(-3, -2, -3, 6, 4, 4, 24, 0),
                    MobGeometry.box(-2, 0, -6, 4, 2, 3, 21, 29))
    ));

    final Part body;
    final Part leftLeg;
    final Part rightLeg;
    final Part leftArm;
    final Part rightArm;
    final Part tail;
    final Part head;

    SkunkModel() {
        this.body = new Part("body", 0.0f, 21.0f, 0.0f);
        this.leftLeg = this.body.add(new Part("leftLeg", 4.0f, 2.0f, 4.0f)
                .rotation(0.0f, -0.7418f, 0.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -4.0f, 2.0f, 4.0f)
                .rotation(0.0f, 0.7418f, 0.0f));
        this.leftArm = this.body.add(new Part("leftArm", 3.5f, 2.0f, -3.0f)
                .rotation(0.0f, -0.5672f, 0.0f));
        this.rightArm = this.body.add(new Part("rightArm", -3.5f, 2.0f, -3.0f)
                .rotation(0.0f, 0.5672f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.0f, 4.5f));
        this.head = this.body.add(new Part("head", 0.0f, 0.0f, -5.5f));
        this.init(this.body);
    }

    void setupAnim(EntitySkunk entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 0.15f;
        float walkSpeed = 1.25f;
        float walkDegree = 0.5f;
        float partialTicks = ageInTicks - entity.tickCount;
        float sprayProgress = entity.prevSprayProgress
                + (entity.sprayProgress - entity.prevSprayProgress) * partialTicks;
        float legsStill = Math.max(sprayProgress * 0.2f, limbSwingAmount);
        this.progressRotationPrev(this.leftArm, sprayProgress, rad(80), 0, 0, 5f);
        this.progressRotationPrev(this.rightArm, sprayProgress, rad(80), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, sprayProgress, rad(100), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, sprayProgress, rad(100), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sprayProgress, rad(30), 0, 0, 5f);
        this.progressPositionPrev(this.body, sprayProgress, 0, -2.4f, 0, 5f);
        this.progressPositionPrev(this.tail, sprayProgress, 0, -2f, -1f, 5f);
        float sprayAmount = sprayProgress * 0.2f;
        this.walk(this.body, 0.5f, 0.2f, true, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.body, 0.5f, 0.2f, true, 1.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.head, 0.5f, 0.2f, false, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.head, 0.5f, 0.2f, false, 1.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.leftArm, 0.5f, 0.2f, false, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.leftArm, 0.5f, 0.2f, false, 1.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.rightArm, 0.5f, 0.2f, false, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.rightArm, 0.5f, 0.2f, false, 1.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.leftLeg, 0.5f, 0.2f, false, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.leftLeg, 0.5f, 0.2f, false, 1.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.rightLeg, 0.5f, 0.2f, false, 4f, 0f, ageInTicks, sprayAmount);
        this.swing(this.rightLeg, 0.5f, 0.2f, false, 1.5f, 0f, ageInTicks, sprayAmount);
        this.flap(this.tail, 0.5f, 0.5f, false, 2.5f, 0f, ageInTicks, sprayAmount);
        this.walk(this.tail, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1f);
        float still = Math.min(legsStill, 0.5f);
        this.progressRotationPrev(this.leftArm, still, 0, rad(30), 0, 0.5f);
        this.progressRotationPrev(this.rightArm, still, 0, rad(-30), 0, 0.5f);
        this.progressRotationPrev(this.leftLeg, still, 0, rad(40), 0, 0.5f);
        this.progressRotationPrev(this.rightLeg, still, 0, rad(-40), 0, 0.5f);
        this.progressPositionPrev(this.head, still, 0, -1f, 0, 0.5f);
        this.swing(this.body, walkSpeed, walkDegree * 0.5f, false, 3f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.head, walkSpeed, walkDegree * 0.5f, true, 2f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, 4f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.tail, walkSpeed, walkDegree * 0.2f, true, 2f, 0.3f, limbSwing, limbSwingAmount);
        this.walk(this.leftArm, walkSpeed, walkDegree * 1.2f, true, -2.5f, -0.2f, limbSwing, limbSwingAmount);
        this.walk(this.rightArm, walkSpeed, walkDegree * 1.2f, false, -2.5f, 0.2f, limbSwing, limbSwingAmount);
        this.walk(this.rightLeg, walkSpeed, walkDegree * 1.2f, true, -2.5f, -0.2f, limbSwing, limbSwingAmount);
        this.walk(this.leftLeg, walkSpeed, walkDegree * 1.2f, false, -2.5f, 0.2f, limbSwing, limbSwingAmount);
        this.flap(this.body, walkSpeed, walkSpeed * 0.3f, false, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.rightLeg, walkSpeed, walkSpeed * 0.3f, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.leftLeg, walkSpeed, walkSpeed * 0.3f, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.rightArm, walkSpeed, walkSpeed * 0.3f, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.leftArm, walkSpeed, walkSpeed * 0.3f, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.head, walkSpeed, walkSpeed * 0.3f, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.tail, walkSpeed, walkSpeed * 0.2f, true, -1, 0, limbSwing, limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1.2f, this.head);
        float leftLegS = (float) (Math.sin(limbSwing * walkSpeed - 2.5f) * limbSwingAmount
                * walkDegree - limbSwingAmount * walkDegree);
        float rightLegS = (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5f) * limbSwingAmount
                * walkDegree - limbSwingAmount * walkDegree);
        this.rightArm.y += 3 * leftLegS;
        this.leftArm.y += 3 * rightLegS;
        this.rightArm.z += leftLegS;
        this.leftArm.z += rightLegS;
        this.leftLeg.y += 3 * leftLegS;
        this.rightLeg.y += 3 * rightLegS;
        this.leftLeg.z += leftLegS;
        this.rightLeg.z += rightLegS;
    }
}
