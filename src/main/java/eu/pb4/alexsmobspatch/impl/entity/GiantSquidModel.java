package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGiantSquid;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * The mod's {@code ModelGiantSquid} on the server: the same part tree, mantle breathing and dry
 * shrink, arm ring-buffer tracking, grab and capture poses, tentacle and arm waves, flailing,
 * beak chatter and pupil tracking of the nearest player.
 */
final class GiantSquidModel extends MobModel<EntityGiantSquid> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "head", List.of(MobGeometry.box(-5, -9, -5, 10, 14, 10, 43, 35)),
            "beak", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 2, 4, 41, 0)),
            "left_FrontTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "left_FrontTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "left_FrontMidTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "left_FrontMidTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "right_FrontMidTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "right_FrontMidTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "left_BackMidTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "left_BackMidTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "right_BackMidTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "right_BackMidTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "left_BackTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "left_BackTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70)),
            "right_BackTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "right_BackTentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "right_FrontTentacle", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "right_tentacleEnd", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 18, 70, true)),
            "left_arm", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 32, 66)),
            "left_arm2", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60)),
            "left_arm3", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60)),
            "left_arm4", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60)),
            "left_hand", List.of(MobGeometry.box(-3, 0, -1.3f, 6, 14, 3, 54, 60)),
            "right_arm", List.of(MobGeometry.box(-1, 0, -1, 2, 20, 2, 32, 66, true)),
            "right_arm2", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60, true)),
            "right_arm3", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60, true)),
            "right_arm4", List.of(MobGeometry.box(-1, 0, -1, 2, 35, 2, 45, 60, true)),
            "right_hand", List.of(MobGeometry.box(-3, 0, -1.3f, 6, 14, 3, 54, 60, true)),
            "left_eye", List.of(MobGeometry.box(-1.5f, -3.5f, -3.5f, 3, 7, 7, 53, 19)),
            "left_pupil", List.of(MobGeometry.box(0, -2.5f, -2.5f, 0, 5, 5, 0, 0)),
            "right_eye", List.of(MobGeometry.box(-1.5f, -3.5f, -3.5f, 3, 7, 7, 53, 19, true)),
            "right_pupil", List.of(MobGeometry.box(0, -2.5f, -2.5f, 0, 5, 5, 0, 0, true)),
            "mantle", List.of(MobGeometry.box(-7, -31, -6, 14, 32, 12, 0, 0)),
            "mantle_end", List.of(MobGeometry.box(-4, -7, -4, 8, 10, 8, 53, 0)),
            "left_membrane", List.of(MobGeometry.box(0, -12, 0, 17, 24, 0, 0, 45)),
            "right_membrane", List.of(MobGeometry.box(-17, -12, 0, 17, 24, 0, 0, 45, true))
    ));

    final Part root;
    final Part head;
    final Part beak;
    final Part left_FrontTentacle;
    final Part left_FrontTentacleEnd;
    final Part left_FrontMidTentacle;
    final Part left_FrontMidTentacleEnd;
    final Part right_FrontMidTentacle;
    final Part right_FrontMidTentacleEnd;
    final Part left_BackMidTentacle;
    final Part left_BackMidTentacleEnd;
    final Part right_BackMidTentacle;
    final Part right_BackMidTentacleEnd;
    final Part left_BackTentacle;
    final Part left_BackTentacleEnd;
    final Part right_BackTentacle;
    final Part right_BackTentacleEnd;
    final Part right_FrontTentacle;
    final Part right_tentacleEnd;
    final Part left_arm;
    final Part left_arm2;
    final Part left_arm3;
    final Part left_arm4;
    final Part left_hand;
    final Part right_arm;
    final Part right_arm2;
    final Part right_arm3;
    final Part right_arm4;
    final Part right_hand;
    final Part left_eye;
    final Part left_pupil;
    final Part left_pupil_pivot;
    final Part right_pupil_pivot;
    final Part right_eye;
    final Part right_pupil;
    final Part mantle;
    final Part mantle_end;
    final Part left_membrane;
    final Part right_membrane;

    GiantSquidModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.head = this.root.add(new Part("head", 0.0f, -5.0f, 0.0f));
        this.beak = this.head.add(new Part("beak", 0.0f, 5.0f, 0.0f));
        this.left_FrontTentacle = this.head.add(new Part("left_FrontTentacle", 1.5f, 5.0f, -4.0f));
        this.left_FrontTentacleEnd = this.left_FrontTentacle.add(
                new Part("left_FrontTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.left_FrontMidTentacle = this.head.add(
                new Part("left_FrontMidTentacle", 4.0f, 5.0f, -2.0f)
                        .rotation(0.0f, -1.5708f, 0.0f));
        this.left_FrontMidTentacleEnd = this.left_FrontMidTentacle.add(
                new Part("left_FrontMidTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.right_FrontMidTentacle = this.head.add(
                new Part("right_FrontMidTentacle", -4.0f, 5.0f, -2.0f)
                        .rotation(0.0f, 1.5708f, 0.0f));
        this.right_FrontMidTentacleEnd = this.right_FrontMidTentacle.add(
                new Part("right_FrontMidTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.left_BackMidTentacle = this.head.add(
                new Part("left_BackMidTentacle", 4.0f, 5.0f, 2.0f)
                        .rotation(0.0f, -1.3963f, 0.0f));
        this.left_BackMidTentacleEnd = this.left_BackMidTentacle.add(
                new Part("left_BackMidTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.right_BackMidTentacle = this.head.add(
                new Part("right_BackMidTentacle", -4.0f, 5.0f, 2.0f)
                        .rotation(0.0f, 1.3963f, 0.0f));
        this.right_BackMidTentacleEnd = this.right_BackMidTentacle.add(
                new Part("right_BackMidTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.left_BackTentacle = this.head.add(
                new Part("left_BackTentacle", 2.0f, 5.0f, 4.0f)
                        .rotation(0.0f, 3.1416f, 0.0f));
        this.left_BackTentacleEnd = this.left_BackTentacle.add(
                new Part("left_BackTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.right_BackTentacle = this.head.add(
                new Part("right_BackTentacle", -2.0f, 5.0f, 4.0f)
                        .rotation(0.0f, -3.1416f, 0.0f));
        this.right_BackTentacleEnd = this.right_BackTentacle.add(
                new Part("right_BackTentacleEnd", 0.0f, 20.0f, 0.0f));
        this.right_FrontTentacle = this.head.add(
                new Part("right_FrontTentacle", -1.5f, 5.0f, -4.0f));
        this.right_tentacleEnd = this.right_FrontTentacle.add(
                new Part("right_tentacleEnd", 0.0f, 20.0f, 0.0f));
        this.left_arm = this.head.add(new Part("left_arm", 3.0f, 5.0f, 0.0f)
                .rotation(0.0f, -1.5708f, 0.0f));
        this.left_arm2 = this.left_arm.add(new Part("left_arm2", 0.0f, 20.0f, 0.0f));
        this.left_arm3 = this.left_arm2.add(new Part("left_arm3", 0.0f, 35.0f, 0.0f));
        this.left_arm4 = this.left_arm3.add(new Part("left_arm4", 0.0f, 35.0f, 0.0f));
        this.left_hand = this.left_arm4.add(new Part("left_hand", 0.0f, 35.0f, 0.0f));
        this.right_arm = this.head.add(new Part("right_arm", -3.0f, 5.0f, 0.0f)
                .rotation(0.0f, 1.5708f, 0.0f));
        this.right_arm2 = this.right_arm.add(new Part("right_arm2", 0.0f, 20.0f, 0.0f));
        this.right_arm3 = this.right_arm2.add(new Part("right_arm3", 0.0f, 35.0f, 0.0f));
        this.right_arm4 = this.right_arm3.add(new Part("right_arm4", 0.0f, 35.0f, 0.0f));
        this.right_hand = this.right_arm4.add(new Part("right_hand", 0.0f, 35.0f, 0.0f));
        this.left_eye = this.head.add(new Part("left_eye", 5.9f, 0.5f, 0.0f));
        this.left_pupil_pivot = this.left_eye.add(new Part(null, 1.55f, 0.0f, 0.0f));
        this.left_pupil = this.left_pupil_pivot.add(new Part("left_pupil", 0.0f, 0.0f, 0.0f));
        this.right_eye = this.head.add(new Part("right_eye", -5.9f, 0.5f, 0.0f));
        this.right_pupil_pivot = this.right_eye.add(new Part(null, -1.55f, 0.0f, 0.0f));
        this.right_pupil = this.right_pupil_pivot.add(new Part("right_pupil", 0.0f, 0.0f, 0.0f));
        this.mantle = this.head.add(new Part("mantle", 0.0f, -5.0f, 0.0f));
        this.mantle_end = this.mantle.add(new Part("mantle_end", 0.0f, -31.0f, 0.0f));
        this.left_membrane = this.mantle_end.add(new Part("left_membrane", 0.0f, -2.0f, 0.0f));
        this.right_membrane = this.mantle_end.add(new Part("right_membrane", 0.0f, -2.0f, 0.0f));
        this.init(this.root);
    }

    private float getArmRot(EntityGiantSquid entity, int offset, float partialTick, boolean pitch) {
        float rotWrap = Mth.wrapDegrees(entity.getRingBuffer(offset, partialTick, pitch)
                - entity.getRingBuffer(0, partialTick, pitch));
        return Mth.clamp(rotWrap, -50, 50) * 0.4f * Mth.DEG_TO_RAD;
    }

    void setupAnim(EntityGiantSquid entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float swimSpeed = 0.2f;
        float swimDegree = 0.4f;
        float idleSpeed = 0.05f;
        float idleDegree = 0.02f;
        float flailSpeed = 0.3f;
        float flailDegree = 0.4f;
        float partialTick = ageInTicks - entity.tickCount;
        float dryProgress = entity.prevDryProgress
                + (entity.dryProgress - entity.prevDryProgress) * partialTick;
        float capturedProgress = entity.prevCapturedProgress
                + (entity.capturedProgress - entity.prevCapturedProgress) * partialTick;
        float grabProgress = entity.prevGrabProgress
                + (entity.grabProgress - entity.prevGrabProgress) * partialTick;
        float pitch = entity.prevSquidPitch
                + (entity.getSquidPitch() - entity.prevSquidPitch) * partialTick;
        float f = (pitch - 90f) * Mth.DEG_TO_RAD;
        float f1 = (float) Math.sin(swimSpeed * limbSwing) * swimDegree * limbSwingAmount;
        float stretchy = 0.9f + 0.2f * f1;
        float stretchyXZ = 0.95f - 0.1f * f1;
        float flailAmount = capturedProgress * 0.2f;
        this.head.rotateX(f);
        this.right_pupil_pivot.rotateX(-f);
        this.left_pupil_pivot.rotateX(-f);
        this.mantle.setScale(stretchyXZ, stretchy, stretchyXZ - dryProgress * 0.05f);
        this.mantle.setShouldScaleChildren(true);
        float contractFromGrab = 1f - 0.2f * grabProgress;
        this.right_arm2.rotateX(-contractFromGrab * this.getArmRot(entity, 2, partialTick, false));
        this.left_arm2.rotateX(contractFromGrab * this.getArmRot(entity, 2, partialTick, false));
        this.right_arm2.rotateX(-contractFromGrab * this.getArmRot(entity, 4, partialTick, false));
        this.left_arm2.rotateX(contractFromGrab * this.getArmRot(entity, 4, partialTick, false));
        this.right_arm3.rotateX(-contractFromGrab * this.getArmRot(entity, 8, partialTick, false));
        this.left_arm3.rotateX(contractFromGrab * this.getArmRot(entity, 8, partialTick, false));
        this.right_arm4.rotateX(-contractFromGrab * this.getArmRot(entity, 12, partialTick, false));
        this.left_arm4.rotateX(contractFromGrab * this.getArmRot(entity, 12, partialTick, false));
        this.right_arm2.rotateZ(contractFromGrab * this.getArmRot(entity, 2, partialTick, true));
        this.left_arm2.rotateZ(-contractFromGrab * this.getArmRot(entity, 2, partialTick, true));
        this.right_arm2.rotateZ(contractFromGrab * this.getArmRot(entity, 4, partialTick, true));
        this.left_arm2.rotateZ(-contractFromGrab * this.getArmRot(entity, 4, partialTick, true));
        this.right_arm3.rotateZ(contractFromGrab * this.getArmRot(entity, 6, partialTick, true));
        this.left_arm3.rotateZ(-contractFromGrab * this.getArmRot(entity, 6, partialTick, true));
        this.right_arm4.rotateZ(contractFromGrab * this.getArmRot(entity, 8, partialTick, true));
        this.left_arm4.rotateZ(-contractFromGrab * this.getArmRot(entity, 8, partialTick, true));

        this.progressRotationPrev(this.mantle_end, dryProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.right_membrane, dryProgress, 0, rad(20), 0, 5f);
        this.progressRotationPrev(this.left_membrane, dryProgress, 0, rad(-20), 0, 5f);
        this.progressRotationPrev(this.mantle, dryProgress, 0, 0, rad(15), 5f);
        this.progressRotationPrev(this.left_FrontTentacle, dryProgress, rad(10), 0, rad(-25), 5f);
        this.progressRotationPrev(this.left_FrontTentacleEnd, dryProgress, rad(5), 0, rad(-15), 5f);
        this.progressRotationPrev(this.right_FrontTentacle, dryProgress, rad(10), 0, rad(15), 5f);
        this.progressRotationPrev(this.right_tentacleEnd, dryProgress, rad(5), 0, rad(15), 5f);
        this.progressRotationPrev(this.left_BackTentacle, dryProgress, 0, 0, rad(-15), 5f);
        this.progressRotationPrev(this.left_BackTentacleEnd, dryProgress, 0, 0, rad(-15), 5f);
        this.progressRotationPrev(this.right_BackTentacle, dryProgress, 0, 0, rad(20), 5f);
        this.progressRotationPrev(this.right_BackTentacleEnd, dryProgress, 0, 0, rad(25), 5f);
        this.progressRotationPrev(this.right_BackMidTentacle, dryProgress, rad(20), 0, rad(20), 5f);
        this.progressRotationPrev(this.left_BackMidTentacle, dryProgress, rad(15), 0, rad(-50), 5f);
        this.progressRotationPrev(this.left_FrontMidTentacle, dryProgress, rad(35), rad(15), rad(-50), 5f);
        this.progressRotationPrev(this.left_FrontMidTentacleEnd, dryProgress, rad(35), rad(-15), 0, 5f);
        this.progressRotationPrev(this.right_FrontMidTentacle, dryProgress, rad(35), rad(-15), rad(50), 5f);
        this.progressRotationPrev(this.right_FrontMidTentacleEnd, dryProgress, rad(35), rad(15), 0, 5f);
        this.progressRotationPrev(this.left_arm, dryProgress, rad(10), rad(90), 0, 5f);
        this.progressRotationPrev(this.left_arm2, dryProgress, rad(-10), 0, rad(2), 5f);
        this.progressRotationPrev(this.left_arm3, dryProgress, 0, 0, rad(-20), 5f);
        this.progressRotationPrev(this.left_arm4, dryProgress, 0, 0, rad(-8), 5f);
        this.progressRotationPrev(this.right_arm, dryProgress, rad(10), rad(-90), 0, 5f);
        this.progressRotationPrev(this.right_arm2, dryProgress, rad(-10), 0, rad(-4), 5f);
        this.progressRotationPrev(this.right_arm3, dryProgress, 0, 0, rad(-12), 5f);
        this.progressRotationPrev(this.right_arm4, dryProgress, 0, 0, rad(20), 5f);
        this.progressRotationPrev(this.left_arm, grabProgress, rad(-110), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, grabProgress, rad(-110), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm2, grabProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm2, grabProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm3, grabProgress, rad(100), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm3, grabProgress, rad(100), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm4, grabProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm4, grabProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.left_hand, grabProgress, rad(-120), 0, 0, 5f);
        this.progressRotationPrev(this.right_hand, grabProgress, rad(-120), 0, 0, 5f);
        this.progressPositionPrev(this.left_arm, grabProgress, 0, 2, 0, 5f);
        this.progressPositionPrev(this.right_arm, grabProgress, 0, 2, 0, 5f);
        this.progressPositionPrev(this.left_arm4, grabProgress, 0, -2, 1, 5f);
        this.progressPositionPrev(this.right_arm4, grabProgress, 0, -2, 1, 5f);
        float tentacleGrab = Math.max(grabProgress, capturedProgress);
        this.progressRotationPrev(this.left_FrontTentacle, tentacleGrab, rad(-20), rad(-20), 0, 5f);
        this.progressRotationPrev(this.right_FrontTentacle, tentacleGrab, rad(-20), rad(20), 0, 5f);
        this.progressRotationPrev(this.left_BackTentacle, tentacleGrab, rad(-20), rad(20), 0, 5f);
        this.progressRotationPrev(this.right_BackTentacle, tentacleGrab, rad(-20), rad(-20), 0, 5f);
        this.progressRotationPrev(this.left_FrontMidTentacle, tentacleGrab, rad(-20), rad(20), 0, 5f);
        this.progressRotationPrev(this.right_FrontMidTentacle, tentacleGrab, rad(-20), rad(-20), 0, 5f);
        this.progressRotationPrev(this.left_BackMidTentacle, tentacleGrab, rad(-20), rad(-20), 0, 5f);
        this.progressRotationPrev(this.right_BackMidTentacle, tentacleGrab, rad(-20), rad(20), 0, 5f);
        this.progressRotationPrev(this.mantle, capturedProgress, rad(-20), 0, 0, 5f);
        this.progressPositionPrev(this.mantle, capturedProgress, 0, -2, 0, 5f);
        this.progressRotationPrev(this.head, capturedProgress, rad(20), 0, 0, 5f);

        this.swing(this.right_membrane, swimSpeed, swimDegree, false, 2f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.left_membrane, swimSpeed, swimDegree, true, 2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_FrontTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.flap(this.left_FrontTentacle, swimSpeed, swimDegree, true, 0f, 0.35f, limbSwing, limbSwingAmount);
        this.walk(this.right_FrontTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.flap(this.right_FrontTentacle, swimSpeed, swimDegree, false, 0f, 0.35f, limbSwing, limbSwingAmount);
        this.walk(this.left_BackTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.flap(this.left_BackTentacle, swimSpeed, swimDegree, true, 0f, 0.35f, limbSwing, limbSwingAmount);
        this.walk(this.right_BackTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.flap(this.right_BackTentacle, swimSpeed, swimDegree, false, 0f, 0.35f, limbSwing, limbSwingAmount);
        this.walk(this.right_BackMidTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.swing(this.right_BackMidTentacle, swimSpeed, swimDegree, true, 0f, -0.75f, limbSwing, limbSwingAmount);
        this.walk(this.right_FrontMidTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.swing(this.right_FrontMidTentacle, swimSpeed, swimDegree, false, 0f, -0.75f, limbSwing, limbSwingAmount);
        this.walk(this.left_BackMidTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.swing(this.left_BackMidTentacle, swimSpeed, swimDegree, false, 0f, -0.75f, limbSwing, limbSwingAmount);
        this.walk(this.left_FrontMidTentacle, swimSpeed, swimDegree, true, 0f, 0.5f, limbSwing, limbSwingAmount);
        this.swing(this.left_FrontMidTentacle, swimSpeed, swimDegree, true, 0f, -0.75f, limbSwing, limbSwingAmount);
        this.walk(this.left_FrontTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_tentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_BackTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_BackTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_BackMidTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_BackMidTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_FrontMidTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_FrontMidTentacleEnd, swimSpeed, swimDegree, true, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm, swimSpeed, swimDegree * 0.1f, true, 0f, 0.1f, limbSwing, limbSwingAmount);
        this.walk(this.right_arm, swimSpeed, swimDegree * 0.1f, true, 0f, 0.1f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm2, swimSpeed, swimDegree * 0.1f, false, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_arm2, swimSpeed, swimDegree * 0.1f, false, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm3, swimSpeed, swimDegree * 0.1f, true, -4f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_arm3, swimSpeed, swimDegree * 0.1f, true, -4f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.left_arm4, swimSpeed, swimDegree * 0.2f, true, -6f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.right_arm4, swimSpeed, swimDegree * 0.2f, true, -6f, 0f, limbSwing, limbSwingAmount);

        this.walk(this.left_arm, flailSpeed, flailDegree, true, 2f, 0.7f, ageInTicks, flailAmount);
        this.swing(this.left_arm, flailSpeed, flailDegree, true, 6f, 0.7f, ageInTicks, flailAmount);
        this.walk(this.right_arm, flailSpeed, flailDegree, false, 2f, -0.7f, ageInTicks, flailAmount);
        this.swing(this.right_arm, flailSpeed, flailDegree, false, 6f, -0.7f, ageInTicks, flailAmount);
        this.walk(this.left_arm2, flailSpeed, flailDegree, true, 0f, 0.7f, ageInTicks, flailAmount);
        this.walk(this.right_arm2, flailSpeed, flailDegree, false, 0f, -0.7f, ageInTicks, flailAmount);
        this.walk(this.left_arm3, flailSpeed, flailDegree, true, 0f, 0.7f, ageInTicks, flailAmount);
        this.walk(this.right_arm3, flailSpeed, flailDegree, false, 0f, -0.7f, ageInTicks, flailAmount);
        this.walk(this.left_arm4, flailSpeed, flailDegree, true, 0f, 0.2f, ageInTicks, flailAmount);
        this.walk(this.right_arm4, flailSpeed, flailDegree, false, 0f, -0.2f, ageInTicks, flailAmount);
        this.walk(this.left_hand, flailSpeed, flailDegree, true, 0f, 0.2f, ageInTicks, flailAmount);
        this.walk(this.right_hand, flailSpeed, flailDegree, false, 0f, -0.2f, ageInTicks, flailAmount);
        this.walk(this.left_FrontTentacle, flailSpeed, flailDegree * 0.5f, false, 0f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.left_FrontTentacle, flailSpeed, flailDegree * 0.5f, false, 0f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.left_FrontTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 0f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.right_FrontTentacle, flailSpeed, flailDegree * 0.5f, false, 2f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.right_FrontTentacle, flailSpeed, flailDegree * 0.5f, true, 2f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.right_tentacleEnd, flailSpeed, flailDegree * 0.5f, false, 2f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.left_BackTentacle, flailSpeed, flailDegree * 0.5f, false, 4f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.left_BackTentacle, flailSpeed, flailDegree * 0.5f, false, 4f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.left_BackTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 4f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.right_BackTentacle, flailSpeed, flailDegree * 0.5f, false, 8f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.right_BackTentacle, flailSpeed, flailDegree * 0.5f, true, 8f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.right_BackTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 8f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.left_BackMidTentacle, flailSpeed, flailDegree * 0.5f, false, 10f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.left_BackMidTentacle, flailSpeed, flailDegree * 0.5f, false, 10f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.left_BackMidTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 10f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.right_BackMidTentacle, flailSpeed, flailDegree * 0.5f, false, 12f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.right_BackMidTentacle, flailSpeed, flailDegree * 0.5f, true, 12f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.right_BackMidTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 12f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.left_FrontMidTentacle, flailSpeed, flailDegree * 0.5f, false, 14f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.left_FrontMidTentacle, flailSpeed, flailDegree * 0.5f, false, 14f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.left_FrontMidTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 14f, -0.85f, ageInTicks, flailAmount);
        this.walk(this.right_FrontMidTentacle, flailSpeed, flailDegree * 0.5f, false, 16f, -0.5f, ageInTicks, flailAmount);
        this.flap(this.right_FrontMidTentacle, flailSpeed, flailDegree * 0.5f, true, 16f, -0.15f, ageInTicks, flailAmount);
        this.walk(this.right_FrontMidTentacleEnd, flailSpeed, flailDegree * 0.5f, false, 16f, -0.85f, ageInTicks, flailAmount);

        this.walk(this.left_FrontTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.left_FrontTentacle, idleSpeed, idleDegree, true, 0f, 0.035f, ageInTicks, 1);
        this.walk(this.right_FrontTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.right_FrontTentacle, idleSpeed, idleDegree, false, 0f, 0.035f, ageInTicks, 1);
        this.walk(this.left_BackTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.left_BackTentacle, idleSpeed, idleDegree, true, 0f, 0.035f, ageInTicks, 1);
        this.walk(this.right_BackTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.right_BackTentacle, idleSpeed, idleDegree, false, 0f, 0.035f, ageInTicks, 1);
        this.walk(this.right_BackMidTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.swing(this.right_BackMidTentacle, idleSpeed, idleDegree, true, 0f, -0.075f, ageInTicks, 1);
        this.walk(this.right_FrontMidTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.swing(this.right_FrontMidTentacle, idleSpeed, idleDegree, false, 0f, -0.075f, ageInTicks, 1);
        this.walk(this.left_BackMidTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.swing(this.left_BackMidTentacle, idleSpeed, idleDegree, false, 0f, -0.075f, ageInTicks, 1);
        this.walk(this.left_FrontMidTentacle, idleSpeed, idleDegree, true, 0f, 0.05f, ageInTicks, 1);
        this.swing(this.left_FrontMidTentacle, idleSpeed, idleDegree, true, 0f, -0.075f, ageInTicks, 1);
        this.walk(this.left_FrontTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.right_tentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.left_BackTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.right_BackTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.right_BackMidTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.left_BackMidTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.right_FrontMidTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.left_FrontMidTentacleEnd, idleSpeed, idleDegree, true, -2f, 0f, ageInTicks, 1);
        this.walk(this.left_arm, idleSpeed, idleDegree * 0.1f, true, 0f, 0.01f, ageInTicks, 1);
        this.walk(this.right_arm, idleSpeed, idleDegree * 0.1f, true, 0f, 0.01f, ageInTicks, 1);
        this.walk(this.left_arm2, idleSpeed, idleDegree * 0.1f, false, -2f, 0f, ageInTicks, 1);
        this.walk(this.right_arm2, idleSpeed, idleDegree * 0.1f, false, -2f, 0f, ageInTicks, 1);
        this.walk(this.left_arm3, idleSpeed, idleDegree * 0.1f, true, -4f, 0f, ageInTicks, 1);
        this.walk(this.right_arm3, idleSpeed, idleDegree * 0.1f, true, -4f, 0f, ageInTicks, 1);
        this.walk(this.left_arm4, idleSpeed, idleDegree * 0.2f, true, -6f, 0f, ageInTicks, 1);
        this.walk(this.right_arm4, idleSpeed, idleDegree * 0.2f, true, -6f, 0f, ageInTicks, 1);

        this.left_pupil.rotateX(f);
        this.right_pupil.rotateX(f);
        if (grabProgress >= 5f) {
            this.walk(this.beak, 0.7f, 0.35f, true, 0f, 0f, ageInTicks, 1);
            this.bob(this.beak, 0.7f, 0.35f, true, ageInTicks, 1);
        }
        Player look = entity.level().getNearestPlayer(entity, 32.0);
        if (look != null) {
            Vec3 vector3d = look.getEyePosition(partialTick);
            Vec3 vector3d1 = entity.getEyePosition(partialTick);
            float dist = Mth.clamp((float) vector3d.subtract(vector3d1).length() * 0.2f, 0.4f, 1.0f);
            float eyeScale = 1.4f - dist;
            float maxEyeDist = 0.7f;
            double d0 = vector3d.y - vector3d1.y;
            Vec3 vector3d2 = entity.getViewVector(0.0f);
            vector3d2 = new Vec3(vector3d2.x, 0.0, vector3d2.z);
            Vec3 vector3d3 = new Vec3(vector3d.x - vector3d1.x, 0.0, vector3d.z - vector3d1.z).normalize();
            double d1 = vector3d2.dot(vector3d3);
            double eyeXz = Mth.sqrt((float) Math.abs(d1)) * -2f * (float) Math.signum(d1);
            this.left_pupil.setScale(eyeScale, eyeScale, eyeScale);
            this.left_pupil.z -= (float) Mth.clamp(-eyeXz, -maxEyeDist / eyeScale, maxEyeDist / eyeScale);
            this.left_pupil.y += (float) Mth.clamp(-d0, -maxEyeDist / eyeScale, maxEyeDist / eyeScale);
            this.right_pupil.setScale(eyeScale, eyeScale, eyeScale);
            this.right_pupil.z += (float) Mth.clamp(eyeXz, -maxEyeDist / eyeScale, maxEyeDist / eyeScale);
            this.right_pupil.y += (float) Mth.clamp(-d0, -maxEyeDist / eyeScale, maxEyeDist / eyeScale);
        }
    }
}
