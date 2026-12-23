package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTriops;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelTriops} on the server: the same part tree, the land and swimming poses
 * and the tail's own tracking yaw.
 */
final class TriopsModel extends MobModel<EntityTriops> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -1.1f, -3.5f, 7, 3, 7, 0, 0)),
            "leftAntenna", List.of(MobGeometry.box(-1, -1, 0, 4, 1, 3, 15, 21)),
            "rightAntenna", List.of(MobGeometry.box(-3, -1, 0, 4, 1, 3, 15, 21, true)),
            "leftLegs", List.of(MobGeometry.box(0, 0, -2, 3, 0, 4, 22, 0)),
            "rightLegs", List.of(MobGeometry.box(-3, 0, -2, 3, 0, 4, 22, 0, true)),
            "tail1", List.of(
                    MobGeometry.box(-1.5f, -1, -0.8f, 3, 2, 4, 0, 18),
                    MobGeometry.box(1.5f, 1, -0.8f, 2, 0, 4, 22, 11),
                    MobGeometry.box(-3.5f, 1, -0.8f, 2, 0, 4, 22, 11, true)),
            "tail2", List.of(MobGeometry.box(-1.5f, -1.2f, 0, 3, 2, 4, 11, 14)),
            "leftTailFlipper", List.of(MobGeometry.box(0, 0, -1, 1, 0, 6, 0, 11)),
            "rightTailFlipper", List.of(MobGeometry.box(-1, 0, -1, 1, 0, 6, 0, 11, true))
    ));

    final Part body;
    final Part leftAntenna;
    final Part rightAntenna;
    final Part leftLegs;
    final Part rightLegs;
    final Part tail1;
    final Part tail2;
    final Part leftTailFlipper;
    final Part rightTailFlipper;

    TriopsModel() {
        this.body = new Part("body", 0.0f, 22.0f, -2.0f);
        this.leftAntenna = this.body.add(new Part("leftAntenna", 3.5f, 2.0f, -2.0f));
        this.rightAntenna = this.body.add(new Part("rightAntenna", -3.5f, 2.0f, -2.0f));
        this.leftLegs = this.body.add(new Part("leftLegs", 0.0f, 1.9f, 0.0f))
                .rotation(0.0f, 0.0f, 0.0873f);
        this.rightLegs = this.body.add(new Part("rightLegs", 0.0f, 1.9f, 0.0f))
                .rotation(0.0f, 0.0f, -0.0873f);
        this.tail1 = this.body.add(new Part("tail1", 0.0f, 1.0f, 2.3f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 0.2f, 3.2f));
        this.leftTailFlipper = this.tail2.add(new Part("leftTailFlipper", 0.7f, -1.0f, 4.8f))
                .rotation(0.2618f, 0.2618f, 0.0f);
        this.rightTailFlipper = this.tail2.add(new Part("rightTailFlipper", -0.7f, -1.0f, 4.8f))
                .rotation(0.2618f, -0.2618f, 0.0f);
        this.init(this.body);
    }

    void setupAnim(EntityTriops entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.5f;
        float idleDegree = 0.2f;
        float swimSpeed = 0.65f;
        float swimDegree = 0.25f;
        float partialTick = ageInTicks - entity.tickCount;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        float swimAmount = 1f - landProgress * 0.2f;
        float swimRot = swimAmount
                * (entity.prevSwimRot + (entity.swimRot - entity.prevSwimRot) * partialTick);
        float yaw = entity.yBodyRotO + (entity.yBodyRot - entity.yBodyRotO) * partialTick;
        float tail1Rot = Mth.wrapDegrees(entity.prevTail1Yaw
                + (entity.tail1Yaw - entity.prevTail1Yaw) * partialTick - yaw) * 0.35f;
        float tail2Rot = Mth.wrapDegrees(entity.prevTail2Yaw
                + (entity.tail2Yaw - entity.prevTail2Yaw) * partialTick - yaw) * 0.35f;
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(-180), 5f);
        this.progressPositionPrev(this.body, limbSwingAmount, 0, -3, 0, 1f);
        this.progressRotationPrev(this.leftAntenna, 1f - limbSwingAmount, 0, rad(20), 0, 1f);
        this.progressRotationPrev(this.rightAntenna, 1f - limbSwingAmount, 0, rad(-20), 0, 1f);
        this.body.rotateX(headPitch * Mth.DEG_TO_RAD * swimAmount);
        this.body.rotateZ(rad(swimRot));
        this.swing(this.rightAntenna, idleSpeed, idleDegree, false, 1f, -0.2f, ageInTicks, 1);
        this.swing(this.leftAntenna, idleSpeed, idleDegree, true, 1f, -0.2f, ageInTicks, 1);
        this.walk(this.leftTailFlipper, idleSpeed, idleDegree, false, 3f, 0.1f, ageInTicks, 1);
        this.walk(this.rightTailFlipper, idleSpeed, idleDegree, false, 3f, 0.1f, ageInTicks, 1);
        this.flap(this.leftLegs, idleSpeed * 3, idleDegree, true, 1f, -0.2f, ageInTicks, 1);
        this.flap(this.rightLegs, idleSpeed * 3, idleDegree, false, 1f, -0.2f, ageInTicks, 1);
        this.walk(this.body, swimSpeed, swimDegree, false, 2.5f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.tail1, swimSpeed, swimDegree, false, 1.5f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.tail2, swimSpeed, swimDegree * 1.5f, false, 0.5f, 0f,
                limbSwing, limbSwingAmount);
        this.walk(this.leftTailFlipper, swimSpeed, swimDegree, false, 0f, -0.1f,
                limbSwing, limbSwingAmount);
        this.walk(this.rightTailFlipper, swimSpeed, swimDegree, false, 0f, -0.1f,
                limbSwing, limbSwingAmount);
        this.walk(this.tail1, idleSpeed, idleDegree, false, 0, -0.1f, ageInTicks,
                landProgress * 0.2f);
        this.walk(this.tail2, idleSpeed, idleDegree * 1.5f, false, 0, -0.3f, ageInTicks,
                landProgress * 0.2f);
        this.walk(this.leftTailFlipper, idleSpeed, idleDegree, false, 0f, -0.3f, ageInTicks,
                landProgress * 0.2f);
        this.walk(this.rightTailFlipper, idleSpeed, idleDegree, false, 0f, -0.3f, ageInTicks,
                landProgress * 0.2f);
        this.tail1.rotateY(rad(tail1Rot));
        this.tail2.rotateY(rad(tail2Rot));
    }
}
