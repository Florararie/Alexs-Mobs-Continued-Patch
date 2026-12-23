package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrow;

import java.util.List;

/**
 * The mod's {@code ModelCrow} on the server: the same part tree, walking, flying, sitting and
 * pecking poses.
 */
final class CrowModel extends MobModel<EntityCrow> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-1.5f, -5, 0, 3, 5, 3, 0, 0)),
            "leg_left", List.of(MobGeometry.box(-0.5f, -2, -2, 1, 2, 3, 0, 17)),
            "leg_right", List.of(MobGeometry.box(-0.5f, -2, -2, 1, 2, 3, 0, 17, true)),
            "wing_left", List.of(MobGeometry.box(-0.5f, 0, -1.7f, 1, 6, 3, 13, 13)),
            "wing_right", List.of(MobGeometry.box(-0.5f, 0, -1.7f, 1, 6, 3, 13, 13, true)),
            "tail", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 4, 2, -0.1f, 13, 0, false)),
            "head", List.of(MobGeometry.box(-1.5f, -2.8f, -1.5f, 3, 4, 3, -0.2f, 0, 9, false)),
            "beak", List.of(MobGeometry.box(-0.5f, -1, -1.8f, 1, 2, 3, 13, 7))
    ));

    final Part body;
    final Part leg_left;
    final Part leg_right;
    final Part wing_left;
    final Part wing_right;
    final Part tail;
    final Part head;
    final Part beak;

    CrowModel() {
        this.body = new Part("body", 0.0f, 21.9f, 0.0f).rotation(1.0036f, 0.0f, 0.0f);
        this.leg_left = this.body.add(new Part("leg_left", 0.9f, 0.0f, 0.0f)
                .rotation(0.5672f, 0.0f, 0.0f));
        this.leg_right = this.body.add(new Part("leg_right", -0.9f, 0.0f, 0.0f)
                .rotation(0.5672f, 0.0f, 0.0f));
        this.wing_left = this.body.add(new Part("wing_left", 1.5f, -4.9f, 1.7f)
                .rotation(0.0436f, 0.0f, 0.0f));
        this.wing_right = this.body.add(new Part("wing_right", -1.5f, -4.9f, 1.7f)
                .rotation(0.0436f, 0.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -0.1f, 3.0f)
                .rotation(-0.1309f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -4.8f, 1.7f)
                .rotation(-0.7418f, 0.0f, 0.0f));
        this.head.setScale(0.9f, 0.9f, 0.9f);
        this.beak = this.head.add(new Part("beak", 0.0f, -1.4f, -1.9f));
        this.init(this.body);
    }

    void setupAnim(EntityCrow entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flapSpeed = 0.8f;
        float flapDegree = 0.2f;
        float walkSpeed = 1.2f;
        float walkDegree = 0.78f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float runProgress = Math.max(0, (limbSwingAmount * 5f) - flyProgress);
        float biteProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        this.progressRotationPrev(this.head, biteProgress, rad(60), 0, 0, 5f);
        this.progressRotationPrev(this.body, biteProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, biteProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, biteProgress, rad(-25), 0, 0, 5f);
        this.walk(this.head, idleSpeed * 0.7f, idleDegree, false, -1f, 0.05f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed * 0.7f, idleDegree, false, 1f, 0.05f, ageInTicks, 1);
        this.progressRotationPrev(this.body, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.wing_right, flyProgress, rad(-90), rad(90), 0, 5f);
        this.progressRotationPrev(this.wing_left, flyProgress, rad(-90), rad(-90), 0, 5f);
        this.progressPositionPrev(this.wing_right, flyProgress, 0f, 2f, 1f, 5f);
        this.progressPositionPrev(this.wing_left, flyProgress, 0f, 2f, 1f, 5f);
        this.progressRotationPrev(this.body, runProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.head, runProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, runProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, runProgress, rad(-15), 0, 0, 5f);
        if (flyProgress > 0) {
            this.swing(this.wing_right, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, 1);
            this.swing(this.wing_left, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, 1);
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 4, true, ageInTicks, 1);
            this.walk(this.head, flapSpeed, flapDegree * 0.2f, true, 2f, -0.1f, ageInTicks, 1);
        } else {
            this.bob(this.body, walkSpeed, walkDegree * 1.3f, true, limbSwing, limbSwingAmount);
            this.walk(this.leg_right, walkSpeed, walkDegree * 1.85f, false, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.leg_left, walkSpeed, walkDegree * 1.85f, true, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.4f, false, 2f, -0.01f, limbSwing,
                    limbSwingAmount);
            this.flap(this.tail, walkSpeed, walkDegree * 0.2f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.progressRotationPrev(this.body, sitProgress, rad(-25), 0, 0, 5f);
        this.progressRotationPrev(this.leg_left, sitProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.leg_right, sitProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(25), 0, 0, 5f);
        this.head.rotateY(netHeadYaw / 57.295776f);
        this.head.rotateZ(headPitch / 57.295776f);
    }
}
