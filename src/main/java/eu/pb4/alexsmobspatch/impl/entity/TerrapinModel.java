package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTerrapin;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelTerrapin} on the server: the same part tree, swimming, retreating,
 * spinning, walking and idle poses.
 */
final class TerrapinModel extends MobModel<EntityTerrapin> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -1, -4, 7, 2, 8, 0, 14)),
            "head", List.of(MobGeometry.box(-1.5f, -1.5f, -4, 3, 3, 5, 0, 25)),
            "tail", List.of(MobGeometry.box(-0.5f, -0.5f, 0, 1, 1, 3, 28, 26)),
            "shell", List.of(MobGeometry.box(-4.5f, -3, -5, 9, 3, 10, 0, 0)),
            "left_arm", List.of(MobGeometry.box(-1, -1, -1, 2, 3, 2, 0, 0)),
            "left_hand", List.of(MobGeometry.box(-1, -0.01f, -2, 3, 0, 3, 28, 22)),
            "right_arm", List.of(MobGeometry.box(-1, -1, -1, 2, 3, 2, 0, 0, true)),
            "right_hand", List.of(MobGeometry.box(-2, 0, -2, 3, 0, 3, 28, 22, true)),
            "left_leg", List.of(MobGeometry.box(-1, -1, -2, 2, 3, 3, 17, 25)),
            "left_foot", List.of(MobGeometry.box(-1, -0.01f, -5, 3, 0, 5, 23, 14)),
            "right_leg", List.of(MobGeometry.box(-1, -1, -2, 2, 3, 3, 17, 25, true)),
            "right_foot", List.of(MobGeometry.box(-2, 0, -4, 3, 0, 5, 23, 14, true))
    ));

    final Part root;
    final Part body;
    final Part head;
    final Part tail;
    final Part shell;
    final Part left_arm;
    final Part left_hand;
    final Part right_arm;
    final Part right_hand;
    final Part left_leg;
    final Part left_foot;
    final Part right_leg;
    final Part right_foot;

    TerrapinModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -2.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -1.3f, -5.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.5f, 4.0f));
        this.shell = this.body.add(new Part("shell", 0.0f, 0.0f, 0.0f));
        this.left_arm = this.body.add(new Part("left_arm", 4.0f, 0.0f, -3.6f));
        this.left_hand = this.left_arm.add(new Part("left_hand", 0.0f, 2.0f, -1.0f));
        this.right_arm = this.body.add(new Part("right_arm", -4.0f, 0.0f, -3.6f));
        this.right_hand = this.right_arm.add(new Part("right_hand", 0.0f, 2.0f, -1.0f));
        this.left_leg = this.body.add(new Part("left_leg", 4.0f, 0.0f, 4.4f));
        this.left_foot = this.left_leg.add(new Part("left_foot", 0.0f, 2.0f, 0.0f));
        this.right_leg = this.body.add(new Part("right_leg", -4.0f, 0.0f, 4.4f));
        this.right_foot = this.right_leg.add(new Part("right_foot", 0.0f, 2.0f, 0.0f));
        this.head.setScale(0.9f, 0.9f, 0.9f);
        this.init(this.root);
    }

    void setupAnim(EntityTerrapin entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float walkSpeed = 0.3f;
        float walkDegree = 0.7f;
        float swimSpeed = 0.5f;
        float swimDegree = 0.8f;
        float idleSpeed = 0.15f;
        float idleDegree = 0.7f;
        float spinProgress = entity.prevSpinProgress
                + (entity.spinProgress - entity.prevSpinProgress) * partialTick;
        float retreatProgress = Math.max(spinProgress, entity.prevRetreatProgress
                + (entity.retreatProgress - entity.prevRetreatProgress) * partialTick);
        float swimProgress = (entity.prevSwimProgress
                + (entity.swimProgress - entity.prevSwimProgress) * partialTick)
                * (5f - retreatProgress) * 0.2f;
        float standUnderwaterProgress = Math.max(0,
                (1f - Math.min(limbSwingAmount * 3f, 1f)) * swimProgress - retreatProgress);
        float spinDegree = 0.6f;
        this.progressRotationPrev(this.left_arm, swimProgress, rad(-20), 0, rad(-70), 5f);
        this.progressRotationPrev(this.left_hand, swimProgress, 0, 0, rad(70), 5f);
        this.progressRotationPrev(this.right_arm, swimProgress, rad(-20), 0, rad(70), 5f);
        this.progressRotationPrev(this.right_hand, swimProgress, 0, 0, rad(-70), 5f);
        this.progressRotationPrev(this.left_leg, swimProgress, rad(30), 0, rad(-70), 5f);
        this.progressRotationPrev(this.left_foot, swimProgress, 0, 0, rad(70), 5f);
        this.progressRotationPrev(this.right_leg, swimProgress, rad(30), 0, rad(70), 5f);
        this.progressRotationPrev(this.right_foot, swimProgress, 0, 0, rad(-70), 5f);
        this.progressRotationPrev(this.body, standUnderwaterProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.head, standUnderwaterProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.tail, standUnderwaterProgress, rad(30), 0, 0, 5f);
        this.progressPositionPrev(this.body, standUnderwaterProgress, 0, -1f, 0, 5f);
        this.progressPositionPrev(this.tail, swimProgress, 0, -0.5f, 1, 5f);
        this.progressRotationPrev(this.left_arm, retreatProgress, 0, 0, rad(-90), 5f);
        this.progressRotationPrev(this.right_arm, retreatProgress, 0, 0, rad(90), 5f);
        this.progressRotationPrev(this.left_leg, retreatProgress, 0, 0, rad(-90), 5f);
        this.progressRotationPrev(this.right_leg, retreatProgress, 0, 0, rad(90), 5f);
        this.progressPositionPrev(this.body, retreatProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.head, retreatProgress, 0, 1, 3, 5f);
        this.progressPositionPrev(this.tail, retreatProgress, 0, -0.1f, -4, 5f);
        this.progressPositionPrev(this.left_arm, retreatProgress, -3, -0.1f, 3, 5f);
        this.progressPositionPrev(this.right_arm, retreatProgress, 3, -0.1f, 3, 5f);
        this.progressPositionPrev(this.left_leg, retreatProgress, -3, -0.1f, -2, 5f);
        this.progressPositionPrev(this.right_leg, retreatProgress, 3, -0.1f, -2, 5f);
        this.swing(this.tail, idleSpeed, idleDegree, true, -2f, 0, ageInTicks, 1);
        if (!entity.hasRetreated() && !entity.isSpinning()) {
            this.faceTarget(netHeadYaw, headPitch, 1.3f, this.head);
        }
        if (entity.isSpinning()) {
            float timeSpinning = entity.spinCounter + partialTick;
            this.body.yRot = timeSpinning * 0.2f * spinProgress * spinDegree;
            entity.clientSpin = this.body.yRot;
            this.bob(this.body, spinDegree, 1, true, timeSpinning, 0.2f * spinProgress);
        } else {
            float rollDeg = (float) Mth.wrapDegrees(Math.toDegrees(entity.clientSpin));
            this.body.yRot = spinProgress * 0.2f * rad(rollDeg);
            if (swimProgress <= 0f) {
                this.flap(this.body, walkSpeed, walkDegree * 0.5f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.swing(this.body, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.head, walkSpeed, walkDegree * -0.5f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.swing(this.head, walkSpeed, walkDegree * -0.5f, false, 1f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.tail, walkSpeed, walkDegree * -0.5f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, 2f, 0f, limbSwing,
                        limbSwingAmount);
                this.walk(this.left_arm, walkSpeed, walkDegree, false, -2.5f, -0.1f, limbSwing,
                        limbSwingAmount);
                this.walk(this.right_arm, walkSpeed, walkDegree, true, -2.5f, 0.1f, limbSwing,
                        limbSwingAmount);
                this.walk(this.right_leg, walkSpeed, walkDegree, false, -2.5f, 0.1f, limbSwing,
                        limbSwingAmount);
                this.walk(this.left_leg, walkSpeed, walkDegree, true, -2.5f, -0.1f, limbSwing,
                        limbSwingAmount);
                this.left_hand.rotateX(-(this.left_arm.xRot + this.body.xRot));
                this.left_hand.rotateZ(-this.body.zRot);
                this.right_hand.rotateX(-(this.right_arm.xRot + this.body.xRot));
                this.right_hand.rotateZ(-this.body.zRot);
                this.left_foot.rotateX(-(this.left_leg.xRot + this.body.xRot));
                this.left_foot.rotateZ(-this.body.zRot);
                this.right_foot.rotateX(-(this.right_leg.xRot + this.body.xRot));
                this.right_foot.rotateZ(-this.body.zRot);
                this.left_arm.y += 1.5f * (float) (Math.sin(limbSwing * walkSpeed - 2.5)
                        * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
                this.right_arm.y += 1.5f * (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5)
                        * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
                this.left_leg.y += 1.5f * (float) (Math.sin(limbSwing * walkSpeed - 2.5)
                        * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
                this.right_leg.y += 1.5f * (float) (Math.sin(-(limbSwing * walkSpeed) + 2.5)
                        * limbSwingAmount * walkDegree - limbSwingAmount * walkDegree);
            } else {
                this.flap(this.tail, walkSpeed, walkDegree * -0.5f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.body, swimSpeed, swimDegree * 0.2f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.head, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.left_arm, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.right_arm, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.left_leg, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.right_leg, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.flap(this.tail, swimSpeed, swimDegree * -0.2f, false, 0f, 0f, limbSwing,
                        limbSwingAmount);
                this.walk(this.left_arm, swimSpeed, swimDegree, false, 3f, 0.3f, limbSwing,
                        limbSwingAmount);
                this.walk(this.right_arm, swimSpeed, swimDegree, false, 3f, 0.3f, limbSwing,
                        limbSwingAmount);
                this.walk(this.left_leg, swimSpeed, swimDegree, false, 2f, 0.3f, limbSwing,
                        limbSwingAmount);
                this.walk(this.right_leg, swimSpeed, swimDegree, false, 2f, 0.3f, limbSwing,
                        limbSwingAmount);
            }
        }
    }
}
