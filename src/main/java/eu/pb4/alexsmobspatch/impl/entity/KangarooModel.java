package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityKangaroo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/** The kangaroo model, ported from the mod's {@code ModelKangaroo}. */
final class KangarooModel extends MobModel<EntityKangaroo> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5.0f, -6.0f, -6.0f, 10.0f, 11.0f, 13.0f, 0, 0)),
            "pouch", List.of(MobGeometry.box(-3.5f, -2.5f, -4.0f, 7.0f, 5.0f, 8.0f, -0.1f,
                    64, 6, false)),
            "tail1", List.of(MobGeometry.box(-2.5f, 0.0f, 0.0f, 5.0f, 6.0f, 15.0f, 0, 25)),
            "tail2", List.of(MobGeometry.box(-1.5f, -3.0f, 0.0f, 3.0f, 4.0f, 15.0f, 26, 32)),
            "leg_left", List.of(MobGeometry.box(-1.25f, -3.75f, -3.5f, 3.0f, 7.0f, 8.0f,
                    48, 28)),
            "knee_left", List.of(MobGeometry.box(-1.0f, 0.0f, 0.0f, 2.0f, 9.0f, 3.0f, 0, 0)),
            "foot_left", List.of(MobGeometry.box(-1.5f, 0.0f, -10.0f, 3.0f, 2.0f, 12.0f,
                    35, 13)),
            "leg_right", List.of(MobGeometry.box(-1.75f, -3.75f, -3.5f, 3.0f, 7.0f, 8.0f,
                    48, 28, true)),
            "knee_right", List.of(MobGeometry.box(-1.0f, 0.0f, 0.0f, 2.0f, 9.0f, 3.0f,
                    0, 0, true)),
            "foot_right", List.of(MobGeometry.box(-1.5f, 0.0f, -10.0f, 3.0f, 2.0f, 12.0f,
                    35, 13, true)),
            "chest", List.of(MobGeometry.box(-4.0f, 0.0f, -9.0f, 8.0f, 9.0f, 9.0f, 0, 47)),
            "arm_left", List.of(MobGeometry.box(-1.0f, -1.0f, -2.0f, 2.0f, 12.0f, 3.0f,
                    71, 49)),
            "arm_right", List.of(MobGeometry.box(-1.0f, -1.0f, -2.0f, 2.0f, 12.0f, 3.0f,
                    71, 49, true)),
            "neck", List.of(MobGeometry.box(-2.0f, -6.0f, -3.0f, 4.0f, 11.0f, 5.0f, 35, 52)),
            "head", List.of(MobGeometry.box(-2.5f, -4.0f, -3.5f, 5.0f, 4.0f, 6.0f, 34, 0)),
            "ear_left", List.of(MobGeometry.box(0.0f, -6.0f, -1.0f, 3.0f, 6.0f, 1.0f, 0, 47)),
            "ear_right", List.of(MobGeometry.box(-3.0f, -6.0f, -1.0f, 3.0f, 6.0f, 1.0f,
                    0, 47, true)),
            "snout", List.of(MobGeometry.box(-1.5f, -1.5f, -4.0f, 3.0f, 3.0f, 4.0f, 0, 25))));

    final Part body;
    final Part pouch;
    final Part tail1;
    final Part tail2;
    final Part leg_left;
    final Part knee_left;
    final Part foot_left;
    final Part leg_right;
    final Part knee_right;
    final Part foot_right;
    final Part chest;
    final Part arm_left;
    final Part arm_right;
    final Part neck;
    final Part head;
    final Part ear_left;
    final Part ear_right;
    final Part snout;
    private final MobAnimator animator = new MobAnimator();

    KangarooModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -15.0f, 4.0f));
        pouch = body.add(new Part("pouch", 0.0f, 2.7f, -2.2f));
        tail1 = body.add(new Part("tail1", 0.0f, -5.0f, 7.0f));
        tail1.rotation(-0.1745f, 0.0f, 0.0f);
        tail2 = tail1.add(new Part("tail2", 0.0f, 4.0f, 15.0f));
        leg_left = body.add(new Part("leg_left", 4.25f, 0.75f, -0.5f));
        knee_left = leg_left.add(new Part("knee_left", 0.25f, 3.25f, -3.5f));
        foot_left = knee_left.add(new Part("foot_left", 0.0f, 9.0f, 1.0f));
        leg_right = body.add(new Part("leg_right", -4.25f, 0.75f, -0.5f));
        knee_right = leg_right.add(new Part("knee_right", -0.25f, 3.25f, -3.5f));
        foot_right = knee_right.add(new Part("foot_right", 0.0f, 9.0f, 1.0f));
        chest = body.add(new Part("chest", 0.0f, -6.0f, -6.0f));
        chest.rotation(0.1745f, 0.0f, 0.0f);
        arm_left = chest.add(new Part("arm_left", 4.0f, 6.0f, -6.0f));
        arm_right = chest.add(new Part("arm_right", -4.0f, 6.0f, -6.0f));
        neck = chest.add(new Part("neck", 0.0f, 2.0f, -8.0f));
        head = neck.add(new Part("head", 0.0f, -6.0f, -0.5f));
        ear_left = head.add(new Part("ear_left", 0.4f, -4.0f, 1.5f));
        ear_left.rotation(-0.1745f, -0.3491f, 0.4363f);
        ear_right = head.add(new Part("ear_right", -0.4f, -4.0f, 1.5f));
        ear_right.rotation(-0.1745f, 0.3491f, -0.4363f);
        snout = head.add(new Part("snout", 0.0f, -1.5f, -3.5f));
        init(root);
    }

    private void animate(EntityKangaroo entity) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityKangaroo.ANIMATION_EAT_GRASS);
        animator.startKeyframe(5);
        animator.move(neck, 0.0f, 3.0f, -2.0f);
        animator.rotate(neck, rad(100), 0.0f, 0.0f);
        animator.rotate(chest, rad(10), 0.0f, 0.0f);
        animator.rotate(head, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_right, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.move(neck, 0.0f, 3.0f, -2.0f);
        animator.rotate(neck, rad(70), 0.0f, 0.0f);
        animator.rotate(chest, rad(10), 0.0f, 0.0f);
        animator.rotate(head, rad(-30), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_right, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.move(neck, 0.0f, 3.0f, -2.0f);
        animator.rotate(neck, rad(100), 0.0f, 0.0f);
        animator.rotate(chest, rad(10), 0.0f, 0.0f);
        animator.rotate(head, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_right, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.resetKeyframe(5);

        animator.setAnimation(EntityKangaroo.ANIMATION_KICK);
        animator.startKeyframe(5);
        animator.move(head, 0.0f, 1.0f, -1.0f);
        animator.rotate(body, rad(30), 0.0f, 0.0f);
        animator.rotate(leg_left, rad(-30), 0.0f, 0.0f);
        animator.rotate(leg_right, rad(-30), 0.0f, 0.0f);
        animator.rotate(chest, rad(10), 0.0f, 0.0f);
        animator.rotate(head, rad(-20), 0.0f, 0.0f);
        animator.rotate(neck, rad(-10), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(-20), 0.0f, 0.0f);
        animator.rotate(arm_right, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.setStaticKeyframe(2);
        animator.startKeyframe(5);
        animator.move(body, 0.0f, -4.0f, -20.0f);
        animator.move(chest, 0.0f, 2.0f, 2.0f);
        animator.move(knee_right, 0.0f, -1.0f, 0.0f);
        animator.move(knee_left, 0.0f, -1.0f, 0.0f);
        animator.rotate(body, rad(-40), 0.0f, 0.0f);
        animator.rotate(neck, rad(50), 0.0f, 0.0f);
        animator.rotate(tail1, rad(20), 0.0f, 0.0f);
        animator.rotate(tail2, rad(20), 0.0f, 0.0f);
        animator.rotate(leg_right, rad(-10), 0.0f, 0.0f);
        animator.rotate(leg_left, rad(-10), 0.0f, 0.0f);
        animator.rotate(knee_left, rad(-40), 0.0f, 0.0f);
        animator.rotate(knee_right, rad(-40), 0.0f, 0.0f);
        animator.rotate(foot_left, rad(50), 0.0f, 0.0f);
        animator.rotate(foot_right, rad(50), 0.0f, 0.0f);
        animator.rotate(arm_right, 0.0f, 0.0f, rad(-15));
        animator.rotate(arm_left, 0.0f, 0.0f, rad(15));
        animator.endKeyframe();
        animator.resetKeyframe(3);

        animator.setAnimation(EntityKangaroo.ANIMATION_PUNCH_R);
        animator.startKeyframe(3);
        animator.rotate(chest, rad(-10), rad(-30), 0.0f);
        animator.rotate(neck, 0.0f, rad(30), 0.0f);
        animator.rotate(arm_right, rad(15), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(15), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.startKeyframe(3);
        animator.rotate(chest, rad(10), rad(-10), 0.0f);
        animator.rotate(neck, 0.0f, rad(-40), 0.0f);
        animator.rotate(head, 0.0f, rad(30), 0.0f);
        animator.rotate(arm_right, rad(-125), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(15), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.resetKeyframe(5);

        animator.setAnimation(EntityKangaroo.ANIMATION_PUNCH_L);
        animator.startKeyframe(3);
        animator.rotate(chest, rad(-10), rad(30), 0.0f);
        animator.rotate(neck, 0.0f, rad(30), 0.0f);
        animator.rotate(arm_right, rad(15), 0.0f, 0.0f);
        animator.rotate(arm_left, rad(15), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.startKeyframe(3);
        animator.rotate(chest, rad(10), rad(10), 0.0f);
        animator.rotate(neck, 0.0f, rad(-40), 0.0f);
        animator.rotate(head, 0.0f, rad(30), 0.0f);
        animator.rotate(arm_left, rad(-125), 0.0f, 0.0f);
        animator.rotate(arm_right, rad(15), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.resetKeyframe(5);

        animator.setAnimation(EntityKangaroo.ANIMATION_STAB_R);
        animator.startKeyframe(5);
        animator.rotate(chest, rad(-15), rad(-25), 0.0f);
        animator.rotate(neck, rad(5), rad(25), 0.0f);
        animator.rotate(head, 0.0f, rad(10), 0.0f);
        animator.rotate(arm_right, rad(-145), 0.0f, rad(20));
        animator.rotate(arm_left, rad(-50), 0.0f, rad(-15));
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.startKeyframe(3);
        animator.move(chest, 0.0f, 0.0f, -2.0f);
        animator.rotate(chest, rad(20), rad(10), 0.0f);
        animator.rotate(neck, rad(-15), rad(-10), 0.0f);
        animator.rotate(arm_right, rad(-100), 0.0f, rad(5));
        animator.rotate(arm_left, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.setStaticKeyframe(2);
        animator.resetKeyframe(6);

        animator.setAnimation(EntityKangaroo.ANIMATION_STAB_L);
        animator.startKeyframe(5);
        animator.rotate(chest, rad(-15), rad(25), 0.0f);
        animator.rotate(neck, rad(5), rad(-25), 0.0f);
        animator.rotate(head, 0.0f, rad(-10), 0.0f);
        animator.rotate(arm_left, rad(-145), 0.0f, rad(-20));
        animator.rotate(arm_right, rad(-50), 0.0f, rad(15));
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.startKeyframe(3);
        animator.move(chest, 0.0f, 0.0f, -2.0f);
        animator.rotate(chest, rad(20), rad(-10), 0.0f);
        animator.rotate(neck, rad(-15), rad(10), 0.0f);
        animator.rotate(arm_left, rad(-100), 0.0f, rad(-5));
        animator.rotate(arm_right, rad(-20), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.setStaticKeyframe(2);
        animator.resetKeyframe(6);
    }

    @Override
    protected void setupAnim(EntityKangaroo entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity);
        float jumpRotation = Mth.sin(entity.getJumpCompletion(1.0f) * 3.1415927f);
        float walkSpeed = 1.0f;
        float walkDegree = 0.5f;
        float idleSpeed = 0.05f;
        float idleDegree = 0.1f;
        float sitProgress = entity.sitProgress;
        float pouchOpenProgress = entity.pouchProgress;
        float moveProgress = entity.totalMovingProgress;
        float stillProgress = Math.max(0.0f, entity.standProgress - moveProgress);
        if (entity.getVisualFlag() == 1) {
            progressRotationPrev(arm_left, 1.0f, rad(-65), 0.0f, rad(-45), 1.0f);
            progressRotationPrev(arm_right, 1.0f, rad(-65), 0.0f, rad(45), 1.0f);
        }
        progressRotationPrev(knee_left, sitProgress, rad(65), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(knee_right, sitProgress, rad(65), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(foot_left, sitProgress, rad(-65), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(foot_right, sitProgress, rad(-65), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(arm_left, sitProgress, rad(-15), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(arm_right, sitProgress, rad(-15), 0.0f, 0.0f, 5.0f);
        progressPositionPrev(foot_left, sitProgress, 0.0f, -1.0f, 0.7f, 5.0f);
        progressPositionPrev(foot_right, sitProgress, 0.0f, -1.0f, 0.7f, 5.0f);
        progressPositionPrev(body, sitProgress, 0.0f, 7.0f, 0.0f, 5.0f);
        progressPositionPrev(arm_right, sitProgress, 0.0f, -4.5f, 2.0f, 5.0f);
        progressPositionPrev(arm_left, sitProgress, 0.0f, -4.5f, 2.0f, 5.0f);
        progressRotationPrev(body, stillProgress, rad(-35), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leg_left, stillProgress, rad(35), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(leg_right, stillProgress, rad(35), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(chest, stillProgress, rad(-10), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(arm_left, stillProgress, rad(20), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(arm_right, stillProgress, rad(20), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(neck, stillProgress, rad(35), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(tail1, stillProgress, rad(25), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(tail2, stillProgress, rad(25), 0.0f, 0.0f, 5.0f);
        progressPositionPrev(tail1, stillProgress, 0.0f, 0.0f, -2.0f, 5.0f);
        progressPositionPrev(pouch, pouchOpenProgress, 0.0f, 3.0f, 0.0f, 5.0f);

        walk(arm_left, idleSpeed, idleDegree * 1.1f, true, 2.0f, 0.0f, ageInTicks, 1.0f);
        walk(arm_right, idleSpeed, idleDegree * 1.1f, true, 2.0f, 0.0f, ageInTicks, 1.0f);
        walk(chest, idleSpeed, idleDegree * 0.4f, true, 0.0f, -0.1f, ageInTicks, 1.0f);
        walk(neck, idleSpeed, idleDegree * 0.4f, true, 1.0f, 0.1f, ageInTicks, 1.0f);
        walk(tail1, idleSpeed, idleDegree * 1.1f, false, 2.0f, 0.0f, ageInTicks, 1.0f);
        walk(tail2, idleSpeed, idleDegree * 1.1f, false, 1.0f, 0.0f, ageInTicks, 1.0f);
        flap(ear_right, idleSpeed, idleDegree * -1.5f, false, 1.0f, -0.1f, ageInTicks, 1.0f);
        flap(ear_left, idleSpeed, idleDegree * 1.5f, false, 1.0f, 0.1f, ageInTicks, 1.0f);

        body.y -= jumpRotation * 4.0f;
        knee_left.y -= jumpRotation * 2.0f;
        knee_right.y -= jumpRotation * 2.0f;
        leg_right.y -= jumpRotation * 2.0f;
        leg_left.y -= jumpRotation * 2.0f;
        leg_right.z += jumpRotation * 2.0f;
        leg_left.z += jumpRotation * 2.0f;
        head.y += jumpRotation * 1.0f;
        leg_left.rotateX(rad(jumpRotation * 50.0f));
        leg_right.rotateX(rad(jumpRotation * 50.0f));
        foot_left.rotateX(rad(jumpRotation * 25.0f));
        foot_right.rotateX(rad(jumpRotation * 25.0f));
        knee_left.rotateX(rad(jumpRotation * -25.0f));
        knee_right.rotateX(rad(jumpRotation * -25.0f));
        neck.rotateX(rad(jumpRotation * 15.0f));
        head.rotateX(rad(jumpRotation * -10.0f));
        body.rotateX(rad(jumpRotation * 10.0f));
        arm_left.rotateX(rad(jumpRotation * 20.0f));
        arm_right.rotateX(rad(jumpRotation * 20.0f));
        chest.rotateX(rad(jumpRotation * -5.0f));
        foot_left.rotateX(rad(Math.max(0.0f, jumpRotation - 0.5f) * 25.0f));
        foot_right.rotateX(rad(Math.max(0.0f, jumpRotation - 0.5f) * 25.0f));

        ItemStack helmet = entity.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack hand = entity.getItemBySlot(EquipmentSlot.MAINHAND);
        if (!helmet.isEmpty()) {
            ear_left.rotateZ(rad(75));
            ear_right.rotateZ(rad(-75));
        }
        if (!hand.isEmpty()) {
            if (entity.isLeftHanded()) {
                arm_left.rotateX(-rad(25));
            } else {
                arm_right.rotateX(-rad(25));
            }
        }
        head.rotateY(netHeadYaw * 0.35f * Mth.DEG_TO_RAD);
        head.rotateX(headPitch * 0.65f * Mth.DEG_TO_RAD);
        neck.rotateY(netHeadYaw * 0.15f * Mth.DEG_TO_RAD);
        if (entity.isBaby() && entity.isPassenger()
                && entity.getVehicle() instanceof EntityKangaroo) {
            head.rotateX(-rad(50));
            neck.rotateX(rad(120));
            progressPositionPrev(head, 1.0f, 0.0f, 0.0f, -2.0f, 1.0f);
        }
    }
}
