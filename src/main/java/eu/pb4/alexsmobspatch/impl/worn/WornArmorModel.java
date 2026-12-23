package eu.pb4.alexsmobspatch.impl.worn;

import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.EntityModel;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

/**
 * One wearable's humanoid model, posed the way the wearer moves.
 *
 * <p>This ports the parts of vanilla's {@code HumanoidModel.setupAnim(HumanoidRenderState)} that
 * matter for an armor model: head look, the walk swing, passenger and crouching positions, arm bob
 * and the swimming leg kick. The root bones start from the model's own initial pose, which carries
 * the equipment z-offset, so the pose is rebuilt from that every tick.
 */
public class WornArmorModel extends EntityModel<Player> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    private float walkPosition;
    private float walkSpeed;

    public WornArmorModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    /**
     * Players do not update their walk animation on the server, so the holder tracks it from their
     * position and hands it over here.
     */
    public void setWalk(float position, float speed) {
        this.walkPosition = position;
        this.walkSpeed = speed;
    }

    /**
     * The rolling rock shell replaces the whole player and uses the mod's rolling model, whose
     * pose is always the default one. It must stay visible even though the wearer has the roll
     * invisibility effect, because the shell is the only body shown while rolling.
     */
    public void setupRolling() {
        this.resetPose();
        this.root.visible = true;
    }

    @Override
    public void setupAnim(Player player) {
        super.setupAnim(player);

        float swimAmount = player.getSwimAmount(1.0F);
        boolean fallFlying = player.isFallFlying();

        this.head.xRot = player.getXRot() * Mth.DEG_TO_RAD;
        this.head.yRot = Mth.wrapDegrees(player.getYHeadRot() - EntityValueExtraction.getBodyYaw(player))
                * Mth.DEG_TO_RAD;
        if (fallFlying) {
            this.head.xRot = -Mth.PI / 4.0F;
        } else if (swimAmount > 0.0F) {
            this.head.xRot = Mth.rotLerpRad(swimAmount, this.head.xRot, -Mth.PI / 4.0F);
        }

        float speedValue = 1.0F;
        if (fallFlying) {
            speedValue = (float) player.getDeltaMovement().lengthSqr() / 0.2F;
            speedValue = speedValue * speedValue * speedValue;
        }
        if (speedValue < 1.0F) {
            speedValue = 1.0F;
        }

        this.rightArm.xRot = Mth.cos(this.walkPosition * 0.6662F + Mth.PI) * 2.0F * this.walkSpeed * 0.5F / speedValue;
        this.leftArm.xRot = Mth.cos(this.walkPosition * 0.6662F) * 2.0F * this.walkSpeed * 0.5F / speedValue;
        this.rightLeg.xRot = Mth.cos(this.walkPosition * 0.6662F) * 1.4F * this.walkSpeed / speedValue;
        this.leftLeg.xRot = Mth.cos(this.walkPosition * 0.6662F + Mth.PI) * 1.4F * this.walkSpeed / speedValue;
        this.rightLeg.yRot = 0.005F;
        this.leftLeg.yRot = -0.005F;
        this.rightLeg.zRot = 0.005F;
        this.leftLeg.zRot = -0.005F;

        if (player.isPassenger()) {
            this.rightArm.xRot += -0.62831855F;
            this.leftArm.xRot += -0.62831855F;
            this.rightLeg.xRot = -1.4137167F;
            this.rightLeg.yRot = 0.31415927F;
            this.rightLeg.zRot = 0.07853982F;
            this.leftLeg.xRot = -1.4137167F;
            this.leftLeg.yRot = -0.31415927F;
            this.leftLeg.zRot = -0.07853982F;
        }

        if (player.isCrouching()) {
            this.body.xRot = 0.5F;
            this.rightArm.xRot += 0.4F;
            this.leftArm.xRot += 0.4F;
            this.rightLeg.z += 4.0F;
            this.leftLeg.z += 4.0F;
            this.head.y += 4.2F;
            this.body.y += 3.2F;
            this.leftArm.y += 3.2F;
            this.rightArm.y += 3.2F;
        }

        bobModelPart(this.rightArm, player.tickCount, 1.0F);
        bobModelPart(this.leftArm, player.tickCount, -1.0F);

        if (swimAmount > 0.0F) {
            float kick = 0.3F * Mth.cos(this.walkPosition * 0.33333334F + Mth.PI);
            float kickOther = 0.3F * Mth.cos(this.walkPosition * 0.33333334F);
            this.leftLeg.xRot = Mth.lerp(swimAmount, this.leftLeg.xRot, kick);
            this.rightLeg.xRot = Mth.lerp(swimAmount, this.rightLeg.xRot, kickOther);
        }
    }

    private static void bobModelPart(ModelPart part, float ageInTicks, float direction) {
        part.zRot += direction * (Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F);
        part.xRot += direction * Mth.sin(ageInTicks * 0.067F) * 0.05F;
    }
}
