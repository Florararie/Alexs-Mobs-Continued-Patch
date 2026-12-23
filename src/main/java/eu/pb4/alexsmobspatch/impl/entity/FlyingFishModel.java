package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFlyingFish;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelFlyingFish} on the server: the same seven-part fish with the swim, glide
 * and land poses.
 */
final class FlyingFishModel extends MobModel<EntityFlyingFish> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-1.5f, -2, -4, 3, 4, 8, 11, 16),
                    MobGeometry.box(-1.5f, -2, -5, 3, 3, 1, 10, 6)),
            "left_pectoralFin", List.of(MobGeometry.box(0, 0, -2, 13, 0, 5, 0, 0)),
            "right_pectoralFin", List.of(MobGeometry.box(-13, 0, -2, 13, 0, 5, 0, 0, true)),
            "tail", List.of(
                    MobGeometry.box(-1, -1, 0, 2, 3, 8, 26, 6),
                    MobGeometry.box(0, -2, 2, 0, 1, 2, 0, 0)),
            "tail_fin", List.of(MobGeometry.box(0, -5, -1, 0, 8, 9, 0, 6)),
            "left_pelvicFin", List.of(MobGeometry.box(0, 0, 0, 0, 4, 4, 0, 6)),
            "right_pelvicFin", List.of(MobGeometry.box(0, 0, 0, 0, 4, 4, 0, 6, true))
    ));

    final Part body;
    final Part left_pectoralFin;
    final Part right_pectoralFin;
    final Part tail;
    final Part tail_fin;
    final Part left_pelvicFin;
    final Part right_pelvicFin;

    FlyingFishModel() {
        this.body = new Part("body", 0.0f, 22.0f, -2.0f);
        this.left_pectoralFin = this.body.add(new Part("left_pectoralFin", 1.5f, 0.0f, -1.0f))
                .rotation(-0.7503f, -1.3169f, -0.8498f);
        this.right_pectoralFin = this.body.add(new Part("right_pectoralFin", -1.5f, 0.0f, -1.0f))
                .rotation(-0.7503f, 1.3169f, 0.8498f);
        this.tail = this.body.add(new Part("tail", 0.0f, -1.0f, 4.0f));
        this.tail_fin = this.tail.add(new Part("tail_fin", 0.0f, 1.0f, 6.0f));
        this.left_pelvicFin = this.tail.add(new Part("left_pelvicFin", 1.0f, 2.0f, 1.0f))
                .rotation(0.0f, 0.0f, -0.5672f);
        this.right_pelvicFin = this.tail.add(new Part("right_pelvicFin", -1.0f, 2.0f, 1.0f))
                .rotation(0.0f, 0.0f, 0.5672f);
        this.init(this.body);
    }

    void setupAnim(EntityFlyingFish entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.2f;
        float idleDegree = 0.3f;
        float swimSpeed = 0.55f;
        float swimDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        float swimProgress = Math.max(0, 5f - flyProgress) * 0.2f;
        Part[] tailBoxes = new Part[]{this.body, this.tail, this.tail_fin};
        this.progressRotationPrev(this.left_pectoralFin, flyProgress, rad(45), rad(80), rad(45), 5f);
        this.progressRotationPrev(this.right_pectoralFin, flyProgress, rad(45), rad(-80), rad(-45), 5f);
        this.progressRotationPrev(this.left_pelvicFin, flyProgress, 0, 0, rad(-35), 5f);
        this.progressRotationPrev(this.right_pelvicFin, flyProgress, 0, 0, rad(35), 5f);
        this.progressPositionPrev(this.left_pectoralFin, flyProgress, 0, -1, 1, 5f);
        this.progressPositionPrev(this.right_pectoralFin, flyProgress, 0, -1, 1, 5f);
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(-90), 5f);
        this.progressRotation(this.left_pectoralFin, landProgress, 0, 0, rad(70), 5f);
        this.progressRotation(this.right_pectoralFin, landProgress, 0, 0, rad(-80), 5f);
        this.bob(this.body, idleSpeed, idleDegree, false, ageInTicks, 1f);
        this.chainSwing(tailBoxes, idleSpeed, idleDegree * 0.1f, -2.5f, ageInTicks, 1f);
        this.flap(this.left_pelvicFin, idleSpeed, idleDegree, false, 3f, 0.05f, ageInTicks, 1f);
        this.flap(this.right_pelvicFin, idleSpeed, idleDegree, true, 3f, 0.05f, ageInTicks, 1f);
        this.flap(this.left_pectoralFin, idleSpeed, idleDegree * 0.25f, true, -1f, -0.12f, ageInTicks, 1f);
        this.flap(this.right_pectoralFin, idleSpeed, idleDegree * 0.25f, false, -1f, -0.12f, ageInTicks, 1f);
        this.chainSwing(tailBoxes, swimSpeed, swimDegree * 0.9f, -2, limbSwing,
                limbSwingAmount * swimProgress);
        this.chainSwing(tailBoxes, swimSpeed, swimDegree * 0.3f, -1, limbSwing,
                limbSwingAmount * flyProgress * 0.2f);
        this.flap(this.left_pectoralFin, swimSpeed * 2f, swimDegree * 0.2f, true, 1f, 0.1f,
                ageInTicks, flyProgress * 0.2f);
        this.flap(this.right_pectoralFin, swimSpeed * 2f, swimDegree * 0.2f, false, 1f, 0.1f,
                ageInTicks, flyProgress * 0.2f);
        this.flap(this.left_pelvicFin, swimSpeed * 2f, swimDegree * 0.2f, true, 1f, 0.3f,
                ageInTicks, flyProgress * 0.2f);
        this.flap(this.right_pelvicFin, swimSpeed * 2f, swimDegree * 0.2f, false, 1f, 0.3f,
                ageInTicks, flyProgress * 0.2f);
        this.body.rotateX(headPitch * Mth.DEG_TO_RAD);
    }
}
