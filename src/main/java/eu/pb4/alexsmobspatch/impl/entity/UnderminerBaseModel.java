package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityUnderminer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

/** Shared humanoid pose code for the underminer's dwarf and tall forms. */
abstract class UnderminerBaseModel extends MobModel<EntityUnderminer> {
    Part body;
    Part head;
    Part leftArm;
    Part rightArm;
    Part leftLeg;
    Part rightLeg;

    protected final void setupHumanoidAnim(EntityUnderminer entity, float limbSwing,
                                           float limbSwingAmount, float ageInTicks,
                                           float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float attackTime = entity.getAttackAnim(1.0f);
        head.rotateY(netHeadYaw * Mth.DEG_TO_RAD);
        head.rotateX(headPitch * Mth.DEG_TO_RAD);
        rightArm.rotateX(Mth.cos(limbSwing * 0.6662f + Mth.PI) * 2.0f * limbSwingAmount * 0.5f);
        leftArm.rotateX(Mth.cos(limbSwing * 0.6662f) * 2.0f * limbSwingAmount * 0.5f);
        rightLeg.rotateX(Mth.cos(limbSwing * 0.6662f) * 1.4f * limbSwingAmount);
        leftLeg.rotateX(Mth.cos(limbSwing * 0.6662f + Mth.PI) * 1.4f * limbSwingAmount);
        if (entity.isPassenger()) {
            rightArm.rotateX(-Mth.PI / 5.0f);
            leftArm.rotateX(-Mth.PI / 5.0f);
            rightLeg.xRot = rightLeg.baseXRot - 1.4137167f;
            rightLeg.yRot = rightLeg.baseYRot + Mth.PI / 10.0f;
            rightLeg.zRot = rightLeg.baseZRot + 0.07853982f;
            leftLeg.xRot = leftLeg.baseXRot - 1.4137167f;
            leftLeg.yRot = leftLeg.baseYRot - Mth.PI / 10.0f;
            leftLeg.zRot = leftLeg.baseZRot - 0.07853982f;
        }
        rightArm.yRot = rightArm.baseYRot;
        leftArm.yRot = leftArm.baseYRot;
        if (attackTime > 0.0f) {
            HumanoidArm attackArm = entity.swingingArm == InteractionHand.MAIN_HAND
                    ? entity.getMainArm() : entity.getMainArm().getOpposite();
            Part arm = attackArm == HumanoidArm.LEFT ? leftArm : rightArm;
            float f = attackTime;
            body.rotateY(Mth.sin(Mth.sqrt(f) * Mth.TWO_PI) * 0.2f);
            if (attackArm == HumanoidArm.LEFT) {
                body.yRot = -body.yRot;
            }
            head.rotateY(-body.yRot);
            leftLeg.rotateY(-body.yRot);
            rightLeg.rotateY(-body.yRot);
            leftArm.rotateX(body.yRot);
            f = 1.0f - attackTime;
            f *= f;
            f *= f;
            f = 1.0f - f;
            float f1 = Mth.sin(f * Mth.PI);
            float f2 = Mth.sin(attackTime * Mth.PI) * -(head.xRot - 0.7f) * 0.75f;
            arm.rotateX(-f1 * 1.2f - f2);
            arm.rotateY(body.yRot * 2.0f);
            arm.rotateZ(Mth.sin(attackTime * Mth.PI) * -0.4f);
        }
        if (entity.isCrouching()) {
            body.rotateX(0.5f);
            rightArm.rotateX(0.4f);
            leftArm.rotateX(0.4f);
        }
        rightArm.rotateZ(1.0f * (Mth.cos(ageInTicks * 0.09f) * 0.05f + 0.05f));
        rightArm.rotateX(1.0f * Mth.sin(ageInTicks * 0.067f) * 0.05f);
        leftArm.rotateZ(-1.0f * (Mth.cos(ageInTicks * 0.09f) * 0.05f + 0.05f));
        leftArm.rotateX(-1.0f * Mth.sin(ageInTicks * 0.067f) * 0.05f);
    }
}
