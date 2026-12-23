package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLobster;

import java.util.List;

/**
 * The mod's {@code ModelLobster} on the server: the same part tree and the attacking, idle and
 * walking poses.
 */
final class LobsterModel extends MobModel<EntityLobster> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -1.4f, -7, 4, 2, 7, 0, 11)),
            "antenna_left", List.of(MobGeometry.box(0, -0.9f, -5, 0, 1, 5, 18, 18)),
            "antenna_right", List.of(MobGeometry.box(0, -0.9f, -5, 0, 1, 5, 18, 20, true)),
            "arm_left", List.of(MobGeometry.box(0, 0, -0.5f, 4, 0, 1, 15, 5)),
            "hand_left", List.of(MobGeometry.box(0, -1, -1.9f, 3, 1, 2, 0, 21)),
            "arm_right", List.of(MobGeometry.box(-4, 0, -0.5f, 4, 0, 1, 15, 6, true)),
            "hand_right", List.of(MobGeometry.box(-3, -1, -1.9f, 3, 1, 2, 0, 25, true)),
            "tail", List.of(MobGeometry.box(-1.5f, -1, 0, 3, 2, 8, 0, 0)),
            "tail2", List.of(MobGeometry.box(-4, 0, 0, 8, 0, 4, 15, 0)),
            "legs_left", List.of(MobGeometry.box(0, 0, -3.55f, 3, 0, 5, 16, 11)),
            "legs_right", List.of(MobGeometry.box(-3, 0, -3.55f, 3, 0, 5, 25, 11, true))
    ));

    final Part body;
    final Part antenna_left;
    final Part antenna_right;
    final Part arm_left;
    final Part hand_left;
    final Part arm_right;
    final Part hand_right;
    final Part tail;
    final Part tail2;
    final Part legs_left;
    final Part legs_right;

    LobsterModel() {
        this.body = new Part("body", 0.0f, 23.0f, 0.0f);
        this.antenna_left = this.body.add(new Part("antenna_left", 1.4f, -0.5f, -7.0f))
                .rotation(-0.3054f, -0.4363f, 0.0f);
        this.antenna_right = this.body.add(new Part("antenna_right", -1.4f, -0.5f, -7.0f))
                .rotation(-0.3054f, 0.4363f, 0.0f);
        this.arm_left = this.body.add(new Part("arm_left", 1.7f, -0.4f, -5.0f))
                .rotation(0.0f, 0.6981f, 0.3491f);
        this.hand_left = this.arm_left.add(new Part("hand_left", 4.0f, 0.4f, 0.4f))
                .rotation(0.0f, 0.6981f, 0.0f);
        this.arm_right = this.body.add(new Part("arm_right", -1.7f, -0.4f, -5.0f))
                .rotation(0.0f, -0.6981f, -0.3491f);
        this.hand_right = this.arm_right.add(new Part("hand_right", -4.0f, 0.4f, 0.4f))
                .rotation(0.0f, -0.6981f, 0.0f);
        this.tail = this.body.add(new Part("tail", 0.0f, -0.4f, 0.0f));
        this.tail2 = this.tail.add(new Part("tail2", 0.0f, 0.0f, 6.0f));
        this.legs_left = this.body.add(new Part("legs_left", 2.0f, 0.1f, -1.45f))
                .rotation(0.0f, 0.0f, 0.3054f);
        this.legs_right = this.body.add(new Part("legs_right", -2.0f, 0.1f, -1.45f))
                .rotation(0.0f, 0.0f, -0.3054f);
        this.init(this.body);
    }

    void setupAnim(EntityLobster entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 0.3f;
        float walkSpeed = 3f;
        float walkDegree = 0.6f;
        float partialTick = ageInTicks - entity.tickCount;
        float attackProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        this.progressRotationPrev(this.arm_left, attackProgress, 0, rad(45), 0, 5f);
        this.progressRotationPrev(this.arm_right, attackProgress, 0, rad(-45), 0, 5f);
        this.progressRotationPrev(this.hand_left, attackProgress, 0, rad(-30), 0, 5f);
        this.progressRotationPrev(this.hand_right, attackProgress, 0, rad(30), 0, 5f);
        this.walk(this.antenna_left, idleSpeed * 1.5f, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.antenna_right, idleSpeed * 1.5f, idleDegree, true, 0f, 0f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed, idleDegree * 0.2f, false, 1f, -0.1f, ageInTicks, 1);
        this.walk(this.tail2, idleSpeed, idleDegree * 0.15f, false, 1f, 0.1f, ageInTicks, 1);
        this.walk(this.legs_left, walkSpeed, walkDegree * 0.8f, false, 0f, 0f,
                limbSwing, limbSwingAmount);
        this.swing(this.legs_left, walkSpeed, walkDegree, false, 1f, 0.1f,
                limbSwing, limbSwingAmount);
        this.walk(this.legs_right, walkSpeed, walkDegree * 0.8f, false, 0f, 0f,
                limbSwing, limbSwingAmount);
        this.swing(this.legs_right, walkSpeed, walkDegree, true, 1f, 0.1f,
                limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed * 0.5f, walkDegree * 4f, true, limbSwing, limbSwingAmount);
        this.swing(this.arm_left, walkSpeed, walkDegree, true, 2, 0, limbSwing, limbSwingAmount);
        this.swing(this.arm_right, walkSpeed, walkDegree, true, 2, 0, limbSwing, limbSwingAmount);
    }
}
