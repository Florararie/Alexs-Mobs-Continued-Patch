package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMantisShrimp;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelMantisShrimp} on the server: the same part tree, the swimming pose,
 * the punch, the whipping whiskers and independent eyes.
 */
final class MantisShrimpModel extends MobModel<EntityMantisShrimp> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6, -2, 0, 12, 10, 25, 0, 0)),
            "tail", List.of(MobGeometry.box(-7, 0, 0, 14, 9, 9, 50, 0)),
            "legs_front", List.of(MobGeometry.box(-5, 0, 0, 10, 9, 8, 0, 61)),
            "legs_back", List.of(MobGeometry.box(-5, 0, 0, 10, 6, 18, 0, 36)),
            "head", List.of(MobGeometry.box(-6, -14, -8, 12, 14, 8, 0.1f, 49, 53, false)),
            "flapper_left", List.of(MobGeometry.box(0, 0, 0, 14, 5, 0, 50, 19)),
            "flapper_right", List.of(MobGeometry.box(-14, 0, 0, 14, 5, 0, 50, 19, true)),
            "eye_left", List.of(MobGeometry.box(-2, -4, -2, 4, 4, 4, 0, 15)),
            "eye_right", List.of(MobGeometry.box(-2, -4, -2, 4, 4, 4, 0, 15, true)),
            "arm_left", List.of(MobGeometry.box(-2.5f, -9, -2, 5, 10, 3, 0, 36)),
            "fist_left", List.of(MobGeometry.box(-1, -1, -4, 4, 10, 4, 0, 0)),
            "arm_right", List.of(MobGeometry.box(-2.5f, -9, -2, 5, 10, 3, 0, 36, true)),
            "fist_right", List.of(MobGeometry.box(-3, -1, -4, 4, 10, 4, 0, 0, true)),
            "whisker_left", List.of(MobGeometry.box(0, 0, -13, 8, 0, 13, 39, 39)),
            "whisker_right", List.of(MobGeometry.box(-8, 0, -13, 8, 0, 13, 39, 39, true))
    ));

    final Part root;
    final Part body;
    final Part tail;
    final Part legs_front;
    final Part legs_back;
    final Part head;
    final Part flapper_left;
    final Part flapper_right;
    final Part eye_left;
    final Part eye_right;
    final Part arm_left;
    final Part fist_left;
    final Part arm_right;
    final Part fist_right;
    final Part whisker_left;
    final Part whisker_right;

    MantisShrimpModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -14.0f, -5.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 21.0f)
                .rotation(-0.2182f, 0.0f, 0.0f));
        this.legs_front = this.body.add(new Part("legs_front", 0.0f, 5.0f, -7.0f));
        this.legs_back = this.body.add(new Part("legs_back", 0.0f, 8.0f, 1.0f));
        this.head = this.body.add(new Part("head", 0.0f, 4.0f, 2.0f)
                .rotation(0.3491f, 0.0f, 0.0f));
        this.flapper_left = this.head.add(new Part("flapper_left", 4.0f, -14.0f, -8.0f)
                .rotation(-0.48f, 0.2182f, 0.0f));
        this.flapper_right = this.head.add(new Part("flapper_right", -4.0f, -14.0f, -8.0f)
                .rotation(-0.48f, -0.2182f, 0.0f));
        this.eye_left = this.head.add(new Part("eye_left", 3.0f, -14.0f, -4.0f));
        this.eye_right = this.head.add(new Part("eye_right", -3.0f, -14.0f, -4.0f));
        this.arm_left = this.head.add(new Part("arm_left", 4.0f, -1.0f, -8.0f));
        this.fist_left = this.arm_left.add(new Part("fist_left", -1.0f, -7.0f, -1.0f));
        this.arm_right = this.head.add(new Part("arm_right", -4.0f, -1.0f, -8.0f));
        this.fist_right = this.arm_right.add(new Part("fist_right", 1.0f, -7.0f, -1.0f));
        this.whisker_left = this.head.add(new Part("whisker_left", 1.0f, -14.0f, -8.0f)
                .rotation(0.0f, -0.3927f, 0.0f));
        this.whisker_right = this.head.add(new Part("whisker_right", -1.0f, -14.0f, -8.0f)
                .rotation(0.0f, 0.3927f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityMantisShrimp entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 0.3f;
        float walkSpeed = 0.9f;
        float walkDegree = 0.6f;
        float partialTick = ageInTicks - entity.tickCount;
        float swimProgress = (Math.min(limbSwingAmount, 0.25f) * 4f)
                * (entity.prevInWaterProgress
                + (entity.inWaterProgress - entity.prevInWaterProgress) * partialTick);
        float punchProgress = entity.prevPunchProgress
                + (entity.punchProgress - entity.prevPunchProgress) * partialTick;
        float leftEyePitch = entity.prevLeftPitch
                + (entity.getEyePitch(true) - entity.prevLeftPitch) * partialTick;
        float rightEyePitch = entity.prevRightPitch
                + (entity.getEyePitch(false) - entity.prevRightPitch) * partialTick;
        float leftEyeYaw = entity.prevLeftYaw
                + (entity.getEyeYaw(true) - entity.prevLeftYaw) * partialTick;
        float rightEyeYaw = entity.prevRightYaw
                + (entity.getEyeYaw(false) - entity.prevRightYaw) * partialTick;
        this.eye_left.rotateX(leftEyePitch * Mth.DEG_TO_RAD);
        this.eye_left.rotateY(leftEyeYaw * Mth.DEG_TO_RAD);
        this.eye_right.rotateX(rightEyePitch * Mth.DEG_TO_RAD);
        this.eye_right.rotateY(rightEyeYaw * Mth.DEG_TO_RAD);
        this.head.rotateY(netHeadYaw * 0.5f * Mth.DEG_TO_RAD);
        this.head.rotateX(headPitch * 0.8f * Mth.DEG_TO_RAD);
        this.walk(this.whisker_left, idleSpeed * 1.5f, idleDegree, false, 0f, -0.25f,
                ageInTicks, 1);
        this.walk(this.whisker_right, idleSpeed * 1.5f, idleDegree, true, 0f, 0.25f, ageInTicks,
                1);
        this.swing(this.whisker_left, idleSpeed * 1f, idleDegree * 0.75f, false, 1f, 0f,
                ageInTicks, 1);
        this.swing(this.whisker_right, idleSpeed * 1f, idleDegree * 0.75f, false, 1f, 0f,
                ageInTicks, 1);
        this.swing(this.flapper_left, idleSpeed * 1f, idleDegree * 0.75f, false, 2f, -0.3f,
                ageInTicks, 1);
        this.swing(this.flapper_right, idleSpeed * 1f, idleDegree * 0.75f, true, 2f, -0.3f,
                ageInTicks, 1);
        this.swing(this.arm_left, idleSpeed * 1f, idleDegree * 0.5f, false, 1f, -0.2f,
                ageInTicks, 1);
        this.swing(this.arm_right, idleSpeed * 1f, idleDegree * 0.5f, true, 1f, -0.2f,
                ageInTicks, 1);
        this.walk(this.legs_front, walkSpeed, walkDegree, true, 2, 0, limbSwing,
                limbSwingAmount);
        this.bob(this.legs_front, walkSpeed * 0.5f, walkDegree * 4f, true, limbSwing,
                limbSwingAmount);
        this.walk(this.legs_back, walkSpeed, walkDegree * 0.2f, true, 2, 0, limbSwing,
                limbSwingAmount);
        this.bob(this.legs_back, walkSpeed * 0.5f, walkDegree * 4f, true, limbSwing,
                limbSwingAmount);
        this.progressRotationPrev(this.head, Math.max(0, swimProgress - punchProgress * 2.5f),
                rad(45), 0, 0, 5f);
        this.progressRotationPrev(this.whisker_left, swimProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.whisker_right, swimProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.arm_left, swimProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.arm_right, swimProgress, rad(20), 0, 0, 5f);
        this.progressPositionPrev(this.head, swimProgress, 0, -6, 0, 5f);
        this.progressPositionPrev(this.arm_left, swimProgress, 0, -3, 0, 5f);
        this.progressPositionPrev(this.arm_right, swimProgress, 0, -3, 0, 5f);
        if (swimProgress > 0) {
            this.bob(this.body, walkSpeed * 0.5f, walkDegree * 4f, true, limbSwing,
                    limbSwingAmount);
            this.walk(this.body, walkSpeed, walkDegree * 0.2f, true, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.tail, walkSpeed, walkDegree * 0.5f, true, 3f, -0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.1f, true, 2f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.progressPositionPrev(this.arm_right, punchProgress, 1, -7, 0, 2f);
        this.progressPositionPrev(this.arm_left, punchProgress, -1, -7, 0, 2f);
        this.progressPositionPrev(this.fist_right, punchProgress, 0, -2, -2, 2f);
        this.progressPositionPrev(this.fist_left, punchProgress, 0, -2, -2, 2f);
        this.progressRotationPrev(this.arm_right, punchProgress, rad(70), 0, 0, 2f);
        this.progressRotationPrev(this.fist_right, punchProgress, rad(-240), 0, rad(10), 2f);
        this.progressRotationPrev(this.arm_left, punchProgress, rad(70), 0, 0, 2f);
        this.progressRotationPrev(this.fist_left, punchProgress, rad(-240), 0, rad(-10), 2f);
        this.progressRotationPrev(this.flapper_right, punchProgress, 0, rad(50), 0, 2f);
        this.progressRotationPrev(this.flapper_left, punchProgress, 0, rad(-50), 0, 2f);
    }
}
