package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRockyRoller;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelRockyRoller} on the server: the spiked boulder with its walking and
 * rolling poses.
 */
final class RockyRollerModel extends MobModel<EntityRockyRoller> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-9, -8, -10, 18, 16, 20, 0, 29),
                    MobGeometry.box(0, 1, -13, 15, 0, 28, 64, 85),
                    MobGeometry.box(-15, 1, -13, 15, 0, 28, 64, 85, true)),
            "hSpikesR1", List.of(MobGeometry.box(-14.5f, 0, -14, 15, 0, 28, 0, 0, true)),
            "hSpikesR2", List.of(MobGeometry.box(-0.5f, 0, -14, 15, 0, 28, 0, 0)),
            "vSpikesR1", List.of(MobGeometry.box(0, -18, -14, 0, 18, 28, 1, 69)),
            "vSpikesR2", List.of(MobGeometry.box(0, -18, -14, 0, 18, 28, 1, 69, true)),
            "vSpikesR3", List.of(MobGeometry.box(0, -16, -14, 0, 18, 28, 49, 38, true)),
            "vSpikesR4", List.of(MobGeometry.box(0, -16, -14, 0, 18, 28, 49, 38)),
            "tail", List.of(
                    MobGeometry.box(-2, -2, 0, 4, 4, 12, 59, 0),
                    MobGeometry.box(0, -4, 8, 0, 2, 4, 19, 8)),
            "head", List.of(
                    MobGeometry.box(-3, -3, -4, 6, 6, 5, 0, 0),
                    MobGeometry.box(0, -5, -4, 0, 2, 3, 21, 15)),
            "leftArm", List.of(
                    MobGeometry.box(-1, 0, -1, 3, 5, 3, 0, 29),
                    MobGeometry.box(0, 3, 2, 2, 2, 2, 18, 0)),
            "rightArm", List.of(
                    MobGeometry.box(-2, 0, -1, 3, 5, 3, 0, 29, true),
                    MobGeometry.box(-2, 3, 2, 2, 2, 2, 18, 0, true)),
            "leftLeg", List.of(MobGeometry.box(-3, -1, -3, 5, 8, 5, 0, 12)),
            "rightLeg", List.of(MobGeometry.box(-2, -1, -3, 5, 8, 5, 0, 12, true))
    ));

    final Part body;
    final Part hSpikesR1;
    final Part hSpikesR2;
    final Part vSpikesR1;
    final Part vSpikesR2;
    final Part vSpikesR3;
    final Part vSpikesR4;
    final Part tail;
    final Part head;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;

    RockyRollerModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -16.0f, 0.0f));
        this.hSpikesR1 = this.body.add(new Part("hSpikesR1", -0.5f, -4.0f, 1.0f))
                .rotation(0.0f, 0.0f, 0.0873f);
        this.hSpikesR2 = this.body.add(new Part("hSpikesR2", 0.5f, -4.0f, 1.0f))
                .rotation(0.0f, 0.0f, -0.0873f);
        this.vSpikesR1 = this.body.add(new Part("vSpikesR1", -6.0f, 4.0f, 1.0f))
                .rotation(0.0f, 0.0f, -0.1745f);
        this.vSpikesR2 = this.body.add(new Part("vSpikesR2", 6.0f, 4.0f, 1.0f))
                .rotation(0.0f, 0.0f, 0.1745f);
        this.vSpikesR3 = this.body.add(new Part("vSpikesR3", -2.0f, 2.0f, 1.0f))
                .rotation(0.0f, 0.0f, -0.0436f);
        this.vSpikesR4 = this.body.add(new Part("vSpikesR4", 2.0f, 2.0f, 1.0f))
                .rotation(0.0f, 0.0f, 0.0436f);
        this.tail = this.body.add(new Part("tail", 0.0f, 7.0f, 10.0f))
                .rotation(-0.6109f, 0.0f, 0.0f);
        this.head = this.body.add(new Part("head", 0.0f, 6.0f, -10.6f))
                .rotation(0.2618f, 0.0f, 0.0f);
        this.leftArm = this.body.add(new Part("leftArm", 4.0f, 8.0f, -7.0f));
        this.rightArm = this.body.add(new Part("rightArm", -4.0f, 8.0f, -7.0f));
        this.leftLeg = this.body.add(new Part("leftLeg", 6.0f, 9.0f, 6.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -6.0f, 9.0f, 6.0f));
        this.init(root);
    }

    void setupAnim(EntityRockyRoller entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float rollProgress = entity.prevRollProgress
                + (entity.rollProgress - entity.prevRollProgress) * partialTick;
        float walkProgress = 5f - rollProgress;
        float walkSpeed = 1.2f;
        float walkDegree = 0.8f;
        float idleSpeed = 0.15f;
        float idleDegree = 0.3f;
        float rollDegree = 0.2f;
        float timeRolling = entity.rollCounter + partialTick;
        this.progressPositionPrev(this.body, rollProgress, 0, 6f, 0, 5f);
        this.progressRotationPrev(this.leftArm, walkProgress * limbSwingAmount, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.rightArm, walkProgress * limbSwingAmount, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.tail, walkProgress * limbSwingAmount, rad(30), 0, 0, 5f);
        this.progressPositionPrev(this.tail, walkProgress * limbSwingAmount, 0, -1, -1, 5f);
        if (entity.isRolling()) {
            this.body.xRot = timeRolling * 0.2f * rollProgress * rollDegree;
            entity.clientRoll = this.body.xRot;
            this.bob(this.body, rollDegree, 10, true, timeRolling, 0.2f * rollProgress);
        } else {
            float rollDeg = (float) Mth.wrapDegrees(Math.toDegrees(entity.clientRoll));
            this.body.xRot = rollProgress * 0.2f * rad(rollDeg);
        }
        this.swing(this.tail, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1);
        this.bob(this.head, idleSpeed * 0.5f, idleDegree * 1.5f, false, ageInTicks, 1);
        this.bob(this.leftArm, idleSpeed * 0.25f, idleDegree * 2f, true, ageInTicks, 1);
        this.bob(this.rightArm, idleSpeed * 0.25f, idleDegree * 2f, true, ageInTicks, 1);
        this.walk(this.rightArm, idleSpeed, idleDegree, true, 1f, 0.1f, ageInTicks, 1);
        this.walk(this.leftArm, idleSpeed, idleDegree, false, 1f, -0.1f, ageInTicks, 1);
        this.walk(this.rightLeg, walkSpeed, walkDegree * 1.25f, false, 0f, 0.2f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftLeg, walkSpeed, walkDegree * 1.25f, true, 0f, 0.2f, limbSwing,
                limbSwingAmount);
        this.bob(this.rightLeg, walkSpeed, walkDegree * 3, false, limbSwing, limbSwingAmount);
        this.bob(this.leftLeg, -walkSpeed, walkDegree * 3, false, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed * 0.8f, walkDegree, true, limbSwing,
                limbSwingAmount * walkProgress * 0.2f);
        this.walk(this.tail, walkSpeed, walkDegree * 0.35f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.head.rotateY(netHeadYaw / 57.295776f);
        this.head.rotateX(headPitch / 57.295776f * 0.5f);
    }
}
