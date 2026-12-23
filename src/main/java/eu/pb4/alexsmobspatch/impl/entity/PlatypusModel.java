package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityPlatypus;

import java.util.List;

/**
 * The mod's {@code ModelPlatypus} on the server: the same part tree, swimming, digging, sensing
 * and walking poses.
 */
final class PlatypusModel extends MobModel<EntityPlatypus> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -3.4f, -5.9f, 7, 6, 11, 0, 2)),
            "head", List.of(MobGeometry.box(-3, -2.5f, -4, 6, 5, 4, 5, 51)),
            "beak", List.of(MobGeometry.box(-2, -2, -3, 4, 2, 4, 28, 0)),
            "fedora", List.of(
                    MobGeometry.box(-4, 0, -4, 8, 0, 8, 23, 20),
                    MobGeometry.box(-2, -2, -2, 4, 2, 4, 29, 30)),
            "arm_left", List.of(MobGeometry.box(0, -0.5f, 0, 3, 1, 3, 7, 39)),
            "arm_right", List.of(MobGeometry.box(-3, -0.5f, 0, 3, 1, 3, 7, 39, true)),
            "leg_left", List.of(MobGeometry.box(0, -0.5f, -0.5f, 3, 1, 3, 27, 43)),
            "leg_right", List.of(MobGeometry.box(-3, -0.5f, -0.5f, 3, 1, 3, 27, 43, true)),
            "tail", List.of(MobGeometry.box(-3, -1, 0, 6, 3, 8, 0, 24))
    ));

    final Part root;
    final Part body;
    final Part head;
    final Part beak;
    final Part fedora;
    final Part arm_left;
    final Part arm_right;
    final Part leg_left;
    final Part leg_right;
    final Part tail;

    PlatypusModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -2.6f, -0.1f));
        this.head = this.body.add(new Part("head", 0.0f, -0.4f, -5.9f));
        this.beak = this.head.add(new Part("beak", 0.0f, 2.0f, -5.0f));
        this.fedora = this.head.add(new Part("fedora", 0.0f, -2.6f, -1.9f));
        this.arm_left = this.body.add(new Part("arm_left", 3.5f, 2.1f, -4.9f));
        this.arm_right = this.body.add(new Part("arm_right", -3.5f, 2.1f, -4.9f));
        this.leg_left = this.body.add(new Part("leg_left", 3.5f, 2.1f, 2.6f));
        this.leg_right = this.body.add(new Part("leg_right", -3.5f, 2.1f, 2.6f));
        this.tail = this.body.add(new Part("tail", 0.0f, -0.4f, 5.1f));
        this.init(this.root);
    }

    void setupAnim(EntityPlatypus entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = 1f;
        float walkDegree = 1.3f;
        float idleSpeed = 0.3f;
        float idleDegree = 0.2f;
        float swimSpeed = 1.3f;
        float swimDegree = 1.3f;
        float partialTick = ageInTicks - entity.tickCount;
        float digProgress = entity.prevDigProgress
                + (entity.digProgress - entity.prevDigProgress) * partialTick;
        float swimProgress = entity.prevInWaterProgress
                + (entity.inWaterProgress - entity.prevInWaterProgress) * partialTick;
        this.progressPositionPrev(this.body, swimProgress, 0, -3.5f, 0, 5f);
        this.progressRotationPrev(this.arm_left, swimProgress, rad(-5), 0, rad(75), 5f);
        this.progressRotationPrev(this.arm_right, swimProgress, rad(-5), 0, rad(-75), 5f);
        this.progressRotationPrev(this.leg_left, swimProgress, rad(-5), 0, rad(75), 5f);
        this.progressRotationPrev(this.leg_right, swimProgress, rad(-5), 0, rad(-75), 5f);
        this.progressRotationPrev(this.tail, swimProgress, rad(-10), 0, 0, 5f);

        this.progressPositionPrev(this.body, digProgress, 0, -1.5f, 0, 5f);
        this.progressPositionPrev(this.arm_right, digProgress, 1, -1, -0.5f, 5f);
        this.progressPositionPrev(this.arm_left, digProgress, -1, -1, -0.5f, 5f);
        this.progressRotationPrev(this.body, digProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.tail, digProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.head, digProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, digProgress, rad(-30), rad(10), rad(-65), 5f);
        this.progressRotationPrev(this.arm_right, digProgress, rad(-30), rad(-10), rad(65), 5f);

        if (digProgress > 0f) {
            this.swing(this.body, 0.8f, idleDegree * 1.2f, false, 3f, 0f, ageInTicks, 1);
            this.swing(this.head, 0.8f, idleDegree * 0.7f, false, 3f, 0f, ageInTicks, 1);
            this.swing(this.arm_right, 0.8f, idleDegree * 2.6f, false, 1f, -0.25f, ageInTicks, 1);
            this.swing(this.arm_left, 0.8f, idleDegree * 2.6f, true, 1f, -0.25f, ageInTicks, 1);
        } else if (entity.isSensing() || entity.isSensingVisual()) {
            this.swing(this.head, swimSpeed, swimDegree * 0.25f, false, 2f, 0f, ageInTicks, 1);
            this.walk(this.head, swimSpeed, swimDegree * 0.25f, false, 1f, 0f, ageInTicks, 1);
        } else {
            this.faceTarget(netHeadYaw, headPitch, 1.2f, this.head);
        }
        if (swimProgress > 0f) {
            this.bob(this.body, idleSpeed, idleDegree * 2f, false, ageInTicks, 1);
            this.walk(this.tail, swimSpeed, swimDegree * 0.1f, false, 3f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.swing(this.tail, swimSpeed, swimDegree * 0.5f, false, 2f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.body, swimSpeed, swimDegree * 0.3f, false, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.head, swimSpeed, swimDegree * 0.5f, true, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.arm_right, swimSpeed, swimDegree * 0.9f, false, 1f, 0.85f, limbSwing,
                    limbSwingAmount);
            this.flap(this.arm_left, swimSpeed, swimDegree * 0.9f, true, 1f, 0.85f, limbSwing,
                    limbSwingAmount);
            this.flap(this.leg_right, swimSpeed, swimDegree * 0.9f, false, 3f, 0.85f, limbSwing,
                    limbSwingAmount);
            this.flap(this.leg_left, swimSpeed, swimDegree * 0.9f, true, 3f, 0.85f, limbSwing,
                    limbSwingAmount);
            this.walk(this.body, swimSpeed, swimDegree * 0.2f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
        } else {
            this.swing(this.tail, idleSpeed * 0.5f, idleDegree, false, 0f, 0f, ageInTicks, 1);
            this.bob(this.body, walkSpeed * 1.75f, walkDegree * 1f, false, limbSwing,
                    limbSwingAmount);
            this.swing(this.body, walkSpeed, walkDegree * 0.3f, false, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.head, walkSpeed, walkDegree * 0.2f, true, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.tail, walkSpeed, walkDegree * 0.3f, false, 3f, 0.1f, limbSwing,
                    limbSwingAmount);
            this.swing(this.arm_left, walkSpeed, walkDegree * 0.5f, true, 1f, 0.15f, limbSwing,
                    limbSwingAmount);
            this.flap(this.arm_left, walkSpeed, walkDegree * 0.5f, true, 0f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.swing(this.arm_right, walkSpeed, walkDegree * 0.5f, true, 1f, -0.15f, limbSwing,
                    limbSwingAmount);
            this.flap(this.arm_right, walkSpeed, walkDegree * 0.5f, true, 0f, -0.25f, limbSwing,
                    limbSwingAmount);
            this.swing(this.leg_left, walkSpeed, walkDegree * 0.5f, false, 1f, -0.15f, limbSwing,
                    limbSwingAmount);
            this.flap(this.leg_left, walkSpeed, walkDegree * 0.5f, false, 0f, -0.15f, limbSwing,
                    limbSwingAmount);
            this.swing(this.leg_right, walkSpeed, walkDegree * 0.5f, false, 1f, 0.15f, limbSwing,
                    limbSwingAmount);
            this.flap(this.leg_right, walkSpeed, walkDegree * 0.5f, false, 0f, 0.15f, limbSwing,
                    limbSwingAmount);
        }
    }
}
