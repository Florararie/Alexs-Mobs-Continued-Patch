package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCapuchinMonkey;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

/**
 * The mod's {@code ModelCapuchinMonkey} on the server: the same part tree, throw, scratch and
 * head tilt keyframes, sitting, riding and walking poses.
 */
final class CapuchinMonkeyModel extends MobModel<EntityCapuchinMonkey> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3, -2.1f, -9.9f, 6, 5, 11, 0, 0)),
            "arm_left", List.of(MobGeometry.box(-1, -1.5f, -1, 2, 9, 2, 28, 17)),
            "arm_right", List.of(MobGeometry.box(-1, -1.5f, -1, 2, 9, 2, 28, 17, true)),
            "leg_left", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 0, 0)),
            "leg_right", List.of(MobGeometry.box(-1, 0, -1, 2, 7, 2, 0, 0, true)),
            "tail1", List.of(MobGeometry.box(-1, -1, 0, 2, 2, 8, 15, 22)),
            "tail2_r1", List.of(MobGeometry.box(-1, -0.8125f, -0.2209f, 2, 3, 9, -0.1f, 0, 17, false)),
            "head", List.of(MobGeometry.box(-2, -3, -3, 4, 4, 3, 24, 0)),
            "hair", List.of(MobGeometry.box(-3, -2, 0, 6, 4, 0, 6, 38)),
            "snout", List.of(MobGeometry.box(-1, -2, -1, 2, 2, 1, 0, 17))
    ));

    final Part root;
    final Part body;
    final Part arm_left;
    final Part arm_right;
    final Part leg_left;
    final Part leg_right;
    final Part tail1;
    final Part tail2;
    final Part tail2_r1;
    final Part head;
    final Part hair;
    final Part snout;
    private final MobAnimator animator = new MobAnimator();

    CapuchinMonkeyModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -9.9f, 3.9f));
        this.arm_left = this.body.add(new Part("arm_left", 2.1f, 2.4f, -8.8f));
        this.arm_right = this.body.add(new Part("arm_right", -2.1f, 2.4f, -8.8f));
        this.leg_left = this.body.add(new Part("leg_left", 2.0f, 2.9f, 0.1f));
        this.leg_right = this.body.add(new Part("leg_right", -2.0f, 2.9f, 0.1f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -1.1f, 0.5f)
                .rotation(0.6981f, 0.0f, 0.0f));
        this.tail2 = this.tail1.add(new Part(null, 0.0f, -0.2f, 7.7f)
                .rotation(0.6981f, 0.0f, 0.0f));
        this.tail2_r1 = this.tail2.add(new Part("tail2_r1", 0.0f, -0.1875f, -0.0791f)
                .rotation(-1.4399f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -1.1f, -9.9f));
        this.hair = this.head.add(new Part("hair", 0.0f, -1.0f, -2.0f));
        this.snout = this.head.add(new Part("snout", 0.0f, 1.0f, -3.0f));
        this.init(this.root);
    }

    private void animate(EntityCapuchinMonkey entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityCapuchinMonkey.ANIMATION_THROW);
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-35), 0, 0);
        this.animator.rotate(this.head, rad(30), 0, 0);
        this.animator.rotate(this.tail1, rad(45), 0, 0);
        this.animator.rotate(this.leg_left, rad(35), 0, 0);
        this.animator.rotate(this.leg_right, rad(35), 0, 0);
        this.animator.rotate(this.arm_right, rad(-70), 0, rad(25));
        this.animator.rotate(this.arm_left, rad(-70), 0, rad(-25));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-45), 0, 0);
        this.animator.rotate(this.head, rad(35), 0, 0);
        this.animator.rotate(this.tail1, rad(45), 0, 0);
        this.animator.rotate(this.leg_left, rad(45), 0, 0);
        this.animator.rotate(this.leg_right, rad(45), 0, 0);
        this.animator.move(this.arm_right, -1, -2, 1);
        this.animator.move(this.arm_left, 1, -2, 1);
        this.animator.rotate(this.arm_right, rad(-160), 0, rad(5));
        this.animator.rotate(this.arm_left, rad(-160), 0, rad(-5));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-25), 0, 0);
        this.animator.rotate(this.head, rad(25), 0, 0);
        this.animator.rotate(this.tail1, rad(25), 0, 0);
        this.animator.rotate(this.leg_left, rad(25), 0, 0);
        this.animator.rotate(this.leg_right, rad(25), 0, 0);
        this.animator.move(this.arm_right, -1, -2, -1);
        this.animator.move(this.arm_left, 1, -2, -1);
        this.animator.rotate(this.arm_right, rad(-50), 0, rad(5));
        this.animator.rotate(this.arm_left, rad(-50), 0, rad(-5));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(4);

        this.animator.setAnimation(EntityCapuchinMonkey.ANIMATION_SCRATCH);
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-25), 0, 0);
        this.animator.rotate(this.head, rad(25), 0, 0);
        this.animator.rotate(this.tail1, rad(25), 0, 0);
        this.animator.rotate(this.leg_left, rad(25), 0, 0);
        this.animator.rotate(this.leg_right, rad(25), 0, 0);
        this.animator.rotate(this.arm_right, rad(-50), 0, rad(15));
        this.animator.rotate(this.arm_left, rad(10), 0, rad(-15));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-25), 0, 0);
        this.animator.rotate(this.head, rad(25), 0, 0);
        this.animator.rotate(this.tail1, rad(25), 0, 0);
        this.animator.rotate(this.leg_left, rad(25), 0, 0);
        this.animator.rotate(this.leg_right, rad(25), 0, 0);
        this.animator.rotate(this.arm_right, rad(10), 0, rad(15));
        this.animator.rotate(this.arm_left, rad(-50), 0, rad(-15));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-25), 0, 0);
        this.animator.rotate(this.head, rad(25), 0, 0);
        this.animator.rotate(this.tail1, rad(25), 0, 0);
        this.animator.rotate(this.leg_left, rad(25), 0, 0);
        this.animator.rotate(this.leg_right, rad(25), 0, 0);
        this.animator.rotate(this.arm_right, rad(-50), 0, rad(15));
        this.animator.rotate(this.arm_left, rad(10), 0, rad(-15));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 1, 0);
        this.animator.rotate(this.body, rad(-25), 0, 0);
        this.animator.rotate(this.head, rad(25), 0, 0);
        this.animator.rotate(this.tail1, rad(25), 0, 0);
        this.animator.rotate(this.leg_left, rad(25), 0, 0);
        this.animator.rotate(this.leg_right, rad(25), 0, 0);
        this.animator.rotate(this.arm_right, rad(10), 0, rad(15));
        this.animator.rotate(this.arm_left, rad(-50), 0, rad(-15));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityCapuchinMonkey.ANIMATION_HEADTILT);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, 0, 0, rad(25));
        this.animator.move(this.head, 0, 1, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.startKeyframe(5);
        this.animator.move(this.head, 0, 1, 0);
        this.animator.rotate(this.head, 0, 0, rad(-25));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityCapuchinMonkey entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float idleSpeed = 0.2f;
        float idleDegree = 0.4f;
        float walkSpeed = 0.8f;
        float walkDegree = 0.7f;
        float stillProgress = 5f * (1f - limbSwingAmount);
        float partialTick = ageInTicks - entity.tickCount;
        float sitProgress = entity.isPassenger() ? 0
                : entity.prevSitProgress + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float rideProgress = entity.isPassenger()
                && entity.getVehicle() instanceof LivingEntity vehicle
                && entity.isOwnedBy(vehicle) ? 10 : 0;
        this.progressPositionPrev(this.body, rideProgress, 3, 12f, 0, 10f);
        this.progressRotationPrev(this.body, rideProgress, 0, rad(90), 0, 10f);
        this.progressRotationPrev(this.head, rideProgress, 0, rad(-90), 0, 10f);
        this.progressRotationPrev(this.leg_right, rideProgress, 0, 0, rad(-15), 10f);
        this.progressRotationPrev(this.arm_right, rideProgress, 0, 0, rad(-15), 10f);

        this.progressRotationPrev(this.tail1, stillProgress, rad(-55), 0, 0, 5f);
        this.progressRotationPrev(this.tail2, stillProgress, rad(15), 0, 0, 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 6f, 0, 10f);
        this.progressRotationPrev(this.tail1, sitProgress, rad(-15), rad(15), rad(90), 10f);
        this.progressRotationPrev(this.arm_left, sitProgress, rad(-85), rad(-15), 0, 10f);
        this.progressRotationPrev(this.arm_right, sitProgress, rad(-85), rad(15), 0, 10f);
        this.progressRotationPrev(this.leg_left, sitProgress, rad(85), rad(-15), 0, 10f);
        this.progressRotationPrev(this.leg_right, sitProgress, rad(85), rad(-15), 0, 10f);

        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
        this.swing(this.tail1, idleSpeed, idleDegree * 0.2f, false, 0.3f, 0f, ageInTicks, 1);
        this.swing(this.tail2, idleSpeed, idleDegree * 0.2f, false, 0.3f, 0f, ageInTicks, 1);
        this.walk(this.tail1, walkSpeed, walkDegree * 0.2f, false, 1, 0f, limbSwing, limbSwingAmount);
        this.walk(this.tail2, walkSpeed, walkDegree * 0.2f, false, 1.3f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.tail2_r1, walkSpeed, walkDegree * 0.2f, false, 1.5f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.body, walkSpeed, walkDegree * 0.2f, false, 0, 0f, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 2f, false, limbSwing, limbSwingAmount);
        this.walk(this.arm_left, walkSpeed, walkDegree, false, 1.4f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.arm_right, walkSpeed, walkDegree, false, 1.4f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leg_left, walkSpeed, walkDegree, false, -2f, 0f, limbSwing, limbSwingAmount);
        this.walk(this.leg_right, walkSpeed, walkDegree, false, -2f, 0f, limbSwing, limbSwingAmount);
    }
}
