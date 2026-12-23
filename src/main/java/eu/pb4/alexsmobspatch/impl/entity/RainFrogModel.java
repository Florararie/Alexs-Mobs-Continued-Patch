package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRainFrog;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelRainFrog} on the server: the same part tree, walking, digging, dancing,
 * tongue attack and stance poses.
 */
final class RainFrogModel extends MobModel<EntityRainFrog> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -3, -4.5f, 7, 5, 9, 0, 0)),
            "tongue", List.of(MobGeometry.box(-1, 0, -2, 2, 0, 2, 0, 0)),
            "left_arm", List.of(MobGeometry.box(-3, -0.01f, -2, 4, 3, 4, 0, 15)),
            "right_arm", List.of(MobGeometry.box(-1, -0.01f, -2, 4, 3, 4, 0, 15, true)),
            "left_leg", List.of(
                    MobGeometry.box(-0.5f, -1.25f, -0.25f, 2, 3, 2, 15, 21),
                    MobGeometry.box(-0.5f, 1.749f, -2.25f, 4, 0, 4, 17, 15)),
            "right_leg", List.of(
                    MobGeometry.box(-1.5f, -1.25f, -0.25f, 2, 3, 2, 15, 21, true),
                    MobGeometry.box(-3.5f, 1.749f, -2.25f, 4, 0, 4, 17, 15, true)),
            "left_eye", List.of(MobGeometry.box(-1, -1, -2, 2, 1, 3, 0, 23)),
            "right_eye", List.of(MobGeometry.box(-1, -1, -2, 2, 1, 3, 0, 23, true))
    ));

    final Part body;
    final Part tongue;
    final Part left_arm;
    final Part right_arm;
    final Part left_leg;
    final Part right_leg;
    final Part left_eye;
    final Part right_eye;

    RainFrogModel() {
        this.body = new Part("body", 0.0f, 21.0f, -0.5f);
        this.tongue = this.body.add(new Part("tongue", 0.0f, -1.0f, -4.5f));
        this.left_arm = this.body.add(new Part("left_arm", 3.5f, 0.0f, -3.0f));
        this.right_arm = this.body.add(new Part("right_arm", -3.5f, 0.0f, -3.0f));
        this.left_leg = this.body.add(new Part("left_leg", 2.5f, 1.25f, 2.25f));
        this.right_leg = this.body.add(new Part("right_leg", -2.5f, 1.25f, 2.25f));
        this.left_eye = this.body.add(new Part("left_eye", 1.5f, -3.0f, -2.5f));
        this.right_eye = this.body.add(new Part("right_eye", -1.5f, -3.0f, -2.5f));
        this.init(this.body);
    }

    void setupAnim(EntityRainFrog entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks) {
        this.resetToDefaultPose();
        float walkSpeed = entity.isBaby() ? 1.0f : 2.3f;
        float walkDegree = 1.0f;
        float digSpeed = 0.8f;
        float digDegree = 0.5f;
        float danceSpeed = 0.8f;
        float danceDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float burrowProgress = entity.prevBurrowProgress
                + (entity.burrowProgress - entity.prevBurrowProgress) * partialTick;
        float danceProgress = entity.prevDanceProgress
                + (entity.danceProgress - entity.prevDanceProgress) * partialTick;
        float attackProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        float stanceProgress = entity.prevStanceProgress
                + (entity.stanceProgress - entity.prevStanceProgress) * partialTick;
        float blinkAmount = Math.max(0, ((float) Math.sin(ageInTicks * 0.1f) - 0.5f) * 2f)
                * (5f - stanceProgress) * 0.2f;
        float digAmount = Mth.clamp((float) Math.sin(burrowProgress * Math.PI / 5f), 0, 1f);
        this.progressPositionPrev(this.right_eye, blinkAmount, 0f, 0.9f, 0.1f, 1f);
        this.progressPositionPrev(this.left_eye, blinkAmount, 0f, 0.9f, 0.1f, 1f);
        this.progressPositionPrev(this.body, danceProgress, 0f, -2f, 0f, 5f);
        this.progressPositionPrev(this.right_leg, danceProgress, 0f, 0.7f, 0f, 5f);
        this.progressPositionPrev(this.left_leg, danceProgress, 0f, 0.7f, 0f, 5f);
        this.progressPositionPrev(this.body, burrowProgress, 0f, 5f, 0f, 5f);
        this.progressPositionPrev(this.tongue, 5f - attackProgress, 0f, 0, 3f, 5f);
        this.progressPositionPrev(this.body, attackProgress, 0f, 0, -2f, 5f);
        this.progressRotationPrev(this.body, attackProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, attackProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, attackProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.left_arm, attackProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.right_arm, attackProgress, rad(10), 0, 0, 5f);
        this.progressPositionPrev(this.left_leg, attackProgress, 0f, -1, 0f, 5f);
        this.progressPositionPrev(this.right_leg, attackProgress, 0f, -1, 0f, 5f);
        this.progressPositionPrev(this.body, stanceProgress, 0f, -2f, 0f, 5f);
        this.progressPositionPrev(this.left_leg, stanceProgress, 0f, 2f, 0f, 5f);
        this.progressPositionPrev(this.right_leg, stanceProgress, 0f, 2f, 0f, 5f);
        this.progressPositionPrev(this.left_arm, stanceProgress, 0f, 2f, 0f, 5f);
        this.progressPositionPrev(this.right_arm, stanceProgress, 0f, 2f, 0f, 5f);
        this.progressPositionPrev(this.left_eye, stanceProgress, 0f, -1, 0f, 5f);
        this.progressPositionPrev(this.right_eye, stanceProgress, 0f, -1, 0f, 5f);
        this.body.setScale(1f + stanceProgress * 0.025f, 1f + stanceProgress * 0.075f,
                1f + stanceProgress * 0.025f);
        this.swing(this.body, digSpeed, digDegree * 0.5f, false, 3f, 0f, ageInTicks, digAmount);
        this.walk(this.right_arm, digSpeed, digDegree, false, -1.5f, -0.2f, ageInTicks, digAmount);
        this.walk(this.left_arm, digSpeed, digDegree, false, -1.5f, -0.2f, ageInTicks, digAmount);
        this.walk(this.right_leg, digSpeed, digDegree, false, -1.5f, 0.2f, ageInTicks, digAmount);
        this.walk(this.left_leg, digSpeed, digDegree, false, -1.5f, 0.2f, ageInTicks, digAmount);
        this.flap(this.body, walkSpeed, walkDegree * 0.35f, false, 0f, 0f,
                limbSwing, limbSwingAmount);
        this.swing(this.body, walkSpeed, walkDegree * 0.35f, false, 1f, 0f,
                limbSwing, limbSwingAmount);
        this.walk(this.left_arm, walkSpeed, walkDegree * 1.2f, false, -2.5f, -0.2f,
                limbSwing, limbSwingAmount);
        this.walk(this.right_arm, walkSpeed, walkDegree * 1.2f, true, -2.5f, 0.2f,
                limbSwing, limbSwingAmount);
        this.walk(this.right_leg, walkSpeed, walkDegree, false, -2.5f, 0.3f,
                limbSwing, limbSwingAmount);
        this.walk(this.left_leg, walkSpeed, walkDegree, true, -2.5f, -0.3f,
                limbSwing, limbSwingAmount);
        float leftLegS = (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) limbSwingAmount * (double) walkDegree
                - (double) (limbSwingAmount * walkDegree));
        float rightLegS = (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) limbSwingAmount * (double) walkDegree
                - (double) (limbSwingAmount * walkDegree));
        this.left_leg.y += 1.5f * leftLegS;
        this.right_leg.y += 1.5f * rightLegS;
        this.left_leg.z -= 2f * leftLegS;
        this.right_leg.z -= 2f * rightLegS;
        this.right_arm.y += 1.5f * leftLegS;
        this.left_arm.y += 1.5f * rightLegS;
        this.right_arm.z += 1f * leftLegS;
        this.left_arm.z += 1f * rightLegS;
        this.swing(this.body, danceSpeed, danceDegree * 0.5f, false, 1f, 0f,
                ageInTicks, danceProgress * 0.2f);
        this.walk(this.body, danceSpeed, danceDegree * 0.5f, false, 3f, -0.4f,
                ageInTicks, danceProgress * 0.2f);
        this.flap(this.right_arm, danceSpeed, danceDegree, false, 0f, 0.3f,
                ageInTicks, danceProgress * 0.2f);
        this.flap(this.left_arm, danceSpeed, danceDegree, true, 0f, 0.3f,
                ageInTicks, danceProgress * 0.2f);
        this.left_leg.rotateX(-this.body.xRot);
        this.left_leg.rotateY(-this.body.yRot);
        this.left_leg.rotateZ(-this.body.zRot);
        this.right_leg.rotateX(-this.body.xRot);
        this.right_leg.rotateY(-this.body.yRot);
        this.right_leg.rotateZ(-this.body.zRot);
    }
}
