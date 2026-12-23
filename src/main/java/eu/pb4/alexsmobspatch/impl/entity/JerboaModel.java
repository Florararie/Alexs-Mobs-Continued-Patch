package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityJerboa;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelJerboa} on the server: the same part tree, idle movement, jump, rebound,
 * sleep and begging poses.
 */
final class JerboaModel extends MobModel<EntityJerboa> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2.5f, -2, -4, 5, 4, 8, 0, 19)),
            "leftEar", List.of(MobGeometry.box(-2, -5, 0, 4, 5, 0, 0, 0)),
            "rightEar", List.of(MobGeometry.box(-2, -5, 0, 4, 5, 0, 0, 0, true)),
            "leftArm", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 2, 0, 0, 6)),
            "rightArm", List.of(MobGeometry.box(-0.5f, 0, 0, 1, 2, 0, 0, 6, true)),
            "tail", List.of(MobGeometry.box(-1.5f, -6, 0, 3, 6, 12, 0, 0)),
            "legs", List.of(MobGeometry.box(-2, 0, -5, 4, 3, 5, 19, 0)),
            "feet", List.of(MobGeometry.box(-2, 0, -2, 4, 0, 2, 19, 9))
    ));

    final Part body;
    final Part leftEar;
    final Part rightEar;
    final Part leftArm;
    final Part rightArm;
    final Part tail;
    final Part legs;
    final Part feet;

    JerboaModel() {
        this.body = new Part("body", 0.0f, 17.0f, 0.0f);
        this.leftEar = this.body.add(new Part("leftEar", 2.0f, -1.0f, -2.0f)
                .rotation(-0.6981f, -0.6545f, 1.0036f));
        this.rightEar = this.body.add(new Part("rightEar", -2.0f, -1.0f, -2.0f)
                .rotation(-0.6981f, 0.6545f, -1.0036f));
        this.leftArm = this.body.add(new Part("leftArm", 1.0f, 2.0f, -2.0f)
                .rotation(1.309f, 0.0f, 0.0f));
        this.rightArm = this.body.add(new Part("rightArm", -1.0f, 2.0f, -2.0f)
                .rotation(1.309f, 0.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, 1.0f, 4.0f)
                .rotation(-0.3491f, 0.0f, 0.0f));
        this.legs = this.body.add(new Part("legs", 0.0f, 1.9f, 2.8f)
                .rotation(0.5236f, 0.0f, 0.0f));
        this.feet = this.legs.add(new Part("feet", 0.0f, 3.0f, -5.0f)
                .rotation(-0.5236f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntityJerboa entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTicks = ageInTicks - entity.tickCount;
        float idleSpeed = 0.1f;
        float idleDegree = 0.2f;
        float sleepProgress = entity.prevSleepProgress
                + (entity.sleepProgress - entity.prevSleepProgress) * partialTicks;
        float reboundProgress = entity.prevReboundProgress
                + (entity.reboundProgress - entity.prevReboundProgress) * partialTicks;
        float jumpProgress = Math.max(0, entity.prevJumpProgress
                + (entity.jumpProgress - entity.prevJumpProgress) * partialTicks - reboundProgress);
        float begProgress = entity.prevBegProgress
                + (entity.begProgress - entity.prevBegProgress) * partialTicks;
        this.walk(this.leftArm, idleSpeed, idleDegree, true, 2f, 0.3f, ageInTicks, 1);
        this.walk(this.rightArm, idleSpeed, idleDegree, true, 2f, 0.3f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed, idleDegree * 0.5f, true, 1f, -0.05f, ageInTicks, 1);
        this.walk(this.leftEar, idleSpeed, idleDegree * 0.5f, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.rightEar, idleSpeed, idleDegree * 0.5f, false, 0f, 0f, ageInTicks, 1);
        this.progressRotationPrev(this.legs, jumpProgress, rad(65), 0, 0, 5f);
        this.progressRotationPrev(this.body, jumpProgress, rad(-5), 0, 0, 5f);
        this.progressRotationPrev(this.tail, jumpProgress, rad(-20), 0, 0, 5f);
        this.progressPositionPrev(this.body, jumpProgress, 0, -2, 0, 5f);
        this.progressRotationPrev(this.legs, reboundProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.body, reboundProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, reboundProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.leftEar, reboundProgress, 0, rad(35), 0, 5f);
        this.progressRotationPrev(this.rightEar, reboundProgress, 0, rad(-35), 0, 5f);
        this.progressPositionPrev(this.body, reboundProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.body, sleepProgress, 0, 5f, 0, 5f);
        this.progressPositionPrev(this.legs, sleepProgress, 0, -2.2f, 0, 5f);
        this.progressRotationPrev(this.legs, sleepProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sleepProgress, rad(50), 0, rad(90), 5f);
        this.progressRotationPrev(this.leftEar, sleepProgress, 0, rad(35), 0, 5f);
        this.progressRotationPrev(this.rightEar, sleepProgress, 0, rad(-35), 0, 5f);
        this.progressRotationPrev(this.leftArm, begProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.rightArm, begProgress, rad(-15), 0, 0, 5f);

        if (begProgress > 0) {
            float f = this.body.xRot;
            this.walk(this.body, 0.7f, 0.1f, false, 2f, -0.7f, ageInTicks, begProgress * 0.2f);
            float f1 = this.body.xRot - f;
            this.legs.rotateX(-f1);
            this.tail.rotateX(-f1);
            this.legs.y += f1 * 3f;
            this.walk(this.rightArm, 0.7f, 1.2f, false, 0f, -1f, ageInTicks, begProgress * 0.2f);
            this.flap(this.rightArm, 0.7f, 0.25f, false, -1f, 0.2f, ageInTicks, begProgress * 0.2f);
            this.walk(this.leftArm, 0.7f, 1.2f, false, 0f, -1f, ageInTicks, begProgress * 0.2f);
            this.flap(this.leftArm, 0.7f, 0.25f, true, -1f, 0.2f, ageInTicks, begProgress * 0.2f);
        }
        float headY = netHeadYaw * 0.35f * Mth.DEG_TO_RAD;
        float headZ = headPitch * 0.65f * Mth.DEG_TO_RAD;
        if (Math.max(sleepProgress, begProgress) == 0) {
            this.body.rotateY(headY);
            this.legs.rotateY(-headY * 0.6f);
            this.body.rotateX(headZ);
            this.legs.rotateX(-headZ);
            this.tail.rotateX(-headZ * 1.2f);
            if (headPitch > 0) {
                this.body.y += Math.abs(headPitch) * 0.015f;
                this.legs.z -= Math.abs(headPitch) * 0.02f;
            } else {
                this.legs.y -= Math.abs(headPitch) * 0.0225f;
                this.legs.z -= Math.abs(headPitch) * 0.015f;
            }
        }
    }
}
