package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeal;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelSeal} on the server: the same part tree, digging, swimming, walking and
 * the five basking poses the entity picks from its id.
 */
final class SealModel extends MobModel<EntitySeal> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6.5f, -6, -9, 13, 9, 18, 0, 0)),
            "tail", List.of(MobGeometry.box(-4, -4, 0, 8, 6, 14, 0, 28)),
            "leftLeg", List.of(MobGeometry.box(-1, -2, 0, 2, 4, 8, 45, 0)),
            "rightLeg", List.of(MobGeometry.box(-1, -2, 0, 2, 4, 8, 45, 0, true)),
            "leftArm", List.of(
                    MobGeometry.box(-1, -0.5f, -2, 8, 1, 5, 31, 28),
                    MobGeometry.box(7, 0.5f, -2, 0, 2, 5, 0, 7)),
            "rightArm", List.of(
                    MobGeometry.box(-7, -0.5f, -2, 8, 1, 5, 31, 28, true),
                    MobGeometry.box(-7, 0.5f, -2, 0, 2, 5, 0, 7, true)),
            "head", List.of(
                    MobGeometry.box(-3.5f, -3, -9, 7, 6, 10, 35, 39),
                    MobGeometry.box(-2.5f, 0, -12, 5, 3, 3, 0, 0)),
            "leftWhisker", List.of(MobGeometry.box(0, -2, 0, 2, 3, 0, 0, 7)),
            "rightWhisker", List.of(MobGeometry.box(-2, -2, 0, 2, 3, 0, 0, 7, true))
    ));

    final Part body;
    final Part tail;
    final Part leftLeg;
    final Part rightLeg;
    final Part leftArm;
    final Part rightArm;
    final Part head;
    final Part leftWhisker;
    final Part rightWhisker;

    SealModel() {
        this.body = new Part("body", 0.0f, 21.0f, 0.0f);
        this.tail = this.body.add(new Part("tail", 0.0f, 1.0f, 9.0f));
        this.leftLeg = this.tail.add(new Part("leftLeg", 2.0f, -0.2f, 13.4f)
                .rotation(0.0f, 0.3491f, 0.0f));
        this.rightLeg = this.tail.add(new Part("rightLeg", -2.0f, -0.2f, 13.4f)
                .rotation(0.0f, -0.3491f, 0.0f));
        this.leftArm = this.body.add(new Part("leftArm", 7.5f, 2.5f, -4.0f));
        this.rightArm = this.body.add(new Part("rightArm", -7.5f, 2.5f, -4.0f));
        this.head = this.body.add(new Part("head", 0.0f, -1.0f, -5.0f));
        this.leftWhisker = this.head.add(new Part("leftWhisker", 2.5f, 2.0f, -11.0f)
                .rotation(0.0f, -0.2182f, 0.0f));
        this.rightWhisker = this.head.add(new Part("rightWhisker", -2.5f, 2.0f, -11.0f)
                .rotation(0.0f, 0.2182f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntitySeal entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = entity.isBaby() ? 0.25f : 0.5f;
        float walkDegree = 1f;
        float swimSpeed = 0.5f;
        float swimDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float baskProgress = entity.prevBaskProgress
                + (entity.baskProgress - entity.prevBaskProgress) * partialTick;
        float swimAngle = entity.prevSwimAngle
                + (entity.getSwimAngle() - entity.prevSwimAngle) * partialTick;
        float diggingProgress = entity.prevDigProgress
                + (entity.digProgress - entity.prevDigProgress) * partialTick;
        float bobbingProgress = entity.prevBobbingProgress
                + (entity.bobbingProgress - entity.prevBobbingProgress) * partialTick;
        int baskType = entity.isTearsEasterEgg() ? -1 : entity.getId() % 5;
        this.progressRotationPrev(this.body, diggingProgress, rad(70), 0, 0, 5f);
        this.progressRotationPrev(this.head, diggingProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.tail, diggingProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.leftArm, diggingProgress, 0, rad(30), 0, 5f);
        this.progressRotationPrev(this.rightArm, diggingProgress, 0, rad(-30), 0, 5f);
        this.progressPositionPrev(this.body, diggingProgress, 0, -12, 2, 5f);
        this.progressPositionPrev(this.leftArm, diggingProgress, -1, 0, -2, 5f);
        this.progressPositionPrev(this.rightArm, diggingProgress, 1, 0, -2, 5f);
        this.head.z += (float) (Math.sin(ageInTicks * 0.7f) * 0.5f * bobbingProgress);
        if (diggingProgress > 0) {
            float amount = diggingProgress * 0.2f;
            this.swing(this.rightArm, 0.6f, 0.85f, true, 1f, -0.1f, ageInTicks, amount);
            this.swing(this.leftArm, 0.6f, 0.85f, false, 1f, -0.1f, ageInTicks, amount);
            this.walk(this.tail, 0.6f, 0.1f, false, 3f, -0.1f, ageInTicks, amount);
            this.bob(this.body, 0.3f, 3, true, ageInTicks, amount);
        }
        if (baskProgress > 0 && !entity.isTearsEasterEgg()) {
            this.walk(this.head, 0.05f, 0.2f, true, 1f, -0.1f, ageInTicks, 1);
            if (baskType == 0) {
                this.progressRotationPrev(this.body, baskProgress, 0, 0, rad(70), 5f);
                this.progressRotationPrev(this.head, baskProgress, 0, rad(-20), rad(20), 5f);
                this.progressRotationPrev(this.leftArm, baskProgress, 0, 0, rad(110), 5f);
                this.progressRotationPrev(this.rightArm, baskProgress, 0, 0, rad(-120), 5f);
                this.progressRotationPrev(this.tail, baskProgress, 0, rad(15), rad(-20), 5f);
                this.progressRotationPrev(this.leftLeg, baskProgress, 0, rad(-15), 0, 5f);
                this.progressRotationPrev(this.rightLeg, baskProgress, 0, rad(35), rad(30), 5f);
                this.progressPositionPrev(this.leftArm, baskProgress, -2, 0, 0, 5f);
                this.progressPositionPrev(this.rightArm, baskProgress, 1, 0, 0, 5f);
                this.progressPositionPrev(this.head, baskProgress, 0, 0, 1, 5f);
                this.progressPositionPrev(this.body, baskProgress, 0, -4, 1, 5f);
                this.flap(this.rightArm, 0.05f, 0.2f, true, 3f, -0.1f, ageInTicks, 1);
                this.flap(this.leftArm, 0.05f, 0.2f, true, 3f, -0.1f, ageInTicks, 1);
            } else if (baskType == 1) {
                this.progressRotationPrev(this.body, baskProgress, 0, 0, rad(-70), 5f);
                this.progressRotationPrev(this.head, baskProgress, 0, rad(20), rad(-20), 5f);
                this.progressRotationPrev(this.rightArm, baskProgress, 0, 0, rad(-110), 5f);
                this.progressRotationPrev(this.leftArm, baskProgress, 0, 0, rad(120), 5f);
                this.progressRotationPrev(this.tail, baskProgress, 0, rad(-15), rad(20), 5f);
                this.progressRotationPrev(this.rightLeg, baskProgress, 0, rad(15), 0, 5f);
                this.progressRotationPrev(this.leftLeg, baskProgress, 0, rad(-35), rad(-30), 5f);
                this.progressPositionPrev(this.rightArm, baskProgress, 2, 0, 0, 5f);
                this.progressPositionPrev(this.leftArm, baskProgress, -1, 0, 0, 5f);
                this.progressPositionPrev(this.head, baskProgress, 0, 0, 1, 5f);
                this.progressPositionPrev(this.body, baskProgress, 0, -4, 0, 5f);
                this.flap(this.rightArm, 0.05f, 0.2f, false, 3f, -0.1f, ageInTicks, 1);
                this.flap(this.leftArm, 0.05f, 0.2f, false, 3f, -0.1f, ageInTicks, 1);
            } else if (baskType == 2) {
                this.progressRotationPrev(this.rightArm, baskProgress, 0, 0, rad(30), 5f);
                this.progressRotationPrev(this.leftArm, baskProgress, 0, 0, rad(-40), 5f);
                this.progressRotationPrev(this.body, baskProgress, 0, 0, rad(160), 5f);
                this.progressRotationPrev(this.tail, baskProgress, rad(15), 0, 0, 5f);
                this.progressRotationPrev(this.head, baskProgress, rad(-10), rad(20), rad(30), 5f);
                this.progressPositionPrev(this.body, baskProgress, 0, -4, 0, 5f);
                this.progressPositionPrev(this.rightArm, baskProgress, 1, 0, 0, 5f);
                this.progressPositionPrev(this.leftArm, baskProgress, -1, 0, 0, 5f);
                this.flap(this.rightArm, 0.05f, 0.2f, true, 3f, -0.1f, ageInTicks, 1);
                this.flap(this.leftArm, 0.05f, 0.2f, false, 3f, -0.1f, ageInTicks, 1);
            } else if (baskType == 3) {
                this.progressRotationPrev(this.body, baskProgress, 0, rad(20), 0, 5f);
                this.progressRotationPrev(this.tail, baskProgress, 0, rad(25), 0, 5f);
                this.progressRotationPrev(this.head, baskProgress, 0, rad(-20), rad(25), 5f);
                this.progressRotationPrev(this.rightArm, baskProgress, 0, rad(-20), 0, 5f);
                this.progressRotationPrev(this.leftArm, baskProgress, 0, rad(30), 0, 5f);
                this.progressRotationPrev(this.leftLeg, baskProgress, 0, rad(30), 0, 5f);
                this.progressRotationPrev(this.rightLeg, baskProgress, 0, rad(30), 0, 5f);
                this.progressPositionPrev(this.head, baskProgress, 0, -1, 0, 5f);
                this.flap(this.rightArm, 0.05f, 0.2f, true, 3f, -0.1f, ageInTicks, 1);
                this.flap(this.leftArm, 0.05f, 0.2f, false, 3f, -0.1f, ageInTicks, 1);
            } else if (baskType == 4) {
                this.progressRotationPrev(this.body, baskProgress, 0, rad(-20), 0, 5f);
                this.progressRotationPrev(this.tail, baskProgress, 0, rad(-25), 0, 5f);
                this.progressRotationPrev(this.head, baskProgress, 0, rad(20), rad(-25), 5f);
                this.progressRotationPrev(this.rightArm, baskProgress, 0, rad(30), 0, 5f);
                this.progressRotationPrev(this.leftArm, baskProgress, 0, rad(-20), 0, 5f);
                this.progressPositionPrev(this.head, baskProgress, 0, -1, 0, 5f);
                this.progressRotationPrev(this.leftLeg, baskProgress, 0, rad(-30), 0, 5f);
                this.progressRotationPrev(this.rightLeg, baskProgress, 0, rad(-30), 0, 5f);
                this.flap(this.rightArm, 0.05f, 0.2f, true, 3f, -0.1f, ageInTicks, 1);
                this.flap(this.leftArm, 0.05f, 0.2f, false, 3f, -0.1f, ageInTicks, 1);
            }
        }
        Part[] bodyParts = new Part[]{this.head, this.body, this.tail};
        if (!entity.isInWater()) {
            float f = walkSpeed;
            float f1 = walkDegree * 0.3f;
            this.body.y += 1.4f * Math.min(0, (float) (Math.sin(limbSwing * f) * limbSwingAmount * f1
                    * 9 - (limbSwingAmount * f1 * 9)));
            this.body.z += (float) (Math.sin(limbSwing * f - 1.5f) * limbSwingAmount * f1 * 9
                    - (limbSwingAmount * f1 * 9));
            this.head.z += (float) (Math.sin(limbSwing * f - 2f) * limbSwingAmount * f1 * 2
                    - (limbSwingAmount * f1 * 2));
            this.walk(this.body, walkSpeed, walkDegree * 0.1f, false, 1f, 0.04f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.1f, true, 1f, 0.04f, limbSwing,
                    limbSwingAmount);
            this.walk(this.tail, walkSpeed, walkDegree * 0.15f, true, 1f, 0.06f, limbSwing,
                    limbSwingAmount);
            this.flap(this.rightArm, walkSpeed, walkDegree, true, 3f, 0, limbSwing,
                    limbSwingAmount);
            this.flap(this.leftArm, walkSpeed, walkDegree, false, 3f, 0, limbSwing,
                    limbSwingAmount);
            this.swing(this.rightArm, walkSpeed, walkDegree, false, 2f, -0.2f, limbSwing,
                    limbSwingAmount);
            this.swing(this.leftArm, walkSpeed, walkDegree, true, 2f, -0.2f, limbSwing,
                    limbSwingAmount);
        } else {
            this.body.xRot += headPitch * Mth.DEG_TO_RAD;
            this.body.y += (float) (Math.sin(limbSwing * swimSpeed) * limbSwingAmount
                    * swimDegree * 9 - (limbSwingAmount * swimDegree * 9));
            this.chainWave(bodyParts, swimSpeed, swimDegree, -3f, limbSwing, limbSwingAmount);
            this.flap(this.rightArm, swimSpeed, swimDegree * 2.5f, true, 3f, 0, limbSwing,
                    limbSwingAmount);
            this.flap(this.leftArm, swimSpeed, swimDegree * 2.5f, false, 3f, 0, limbSwing,
                    limbSwingAmount);
            this.walk(this.leftLeg, swimSpeed, swimDegree, false, -4f, 0, limbSwing,
                    limbSwingAmount);
            this.walk(this.rightLeg, swimSpeed, swimDegree, false, -4f, 0, limbSwing,
                    limbSwingAmount);
        }
        if (entity.isTearsEasterEgg() && !entity.isInWater()) {
            this.swing(this.head, 0.1f, 0.6f, true, 3f, 0f, ageInTicks, 1);
            this.walk(this.head, 0.1f, 0.1f, true, 2f, 0.3f, ageInTicks, 1);
        }
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        float yawAmount = swimAngle / 57.295776f * 0.5f;
        this.body.zRot += yawAmount;
    }
}
