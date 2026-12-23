package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityStraddler;
import net.minecraft.util.Mth;

import java.util.List;

/** The straddler model, ported from the mod's {@code ModelStraddler}. */
final class StraddlerModel extends MobModel<EntityStraddler> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-14.0f, -12.0f, -7.0f, 28.0f, 11.0f, 14.0f, 0, 0)),
            "hair", List.of(MobGeometry.box(-6.0f, -4.0f, 0.0f, 12.0f, 5.0f, 0.0f, 23, 26)),
            "horn_left", List.of(MobGeometry.box(-2.5f, -18.0f, 0.0f, 6.0f, 18.0f, 10.0f, 0, 26)),
            "hair_left", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 0.0f, 6.0f, 16.0f, 33, 33)),
            "horn_right", List.of(MobGeometry.box(-3.5f, -18.0f, 0.0f, 6.0f, 18.0f, 10.0f,
                    0, 26, true)),
            "hair_right", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 0.0f, 6.0f, 16.0f,
                    33, 33, true)),
            "leg_left", List.of(MobGeometry.box(-3.0f, -0.5f, -3.0f, 6.0f, 15.0f, 6.0f, 50, 26)),
            "leg_right", List.of(MobGeometry.box(-3.0f, -0.5f, -3.0f, 6.0f, 15.0f, 6.0f,
                    50, 26, true))));

    final Part body;
    final Part hair;
    final Part horn_left;
    final Part hair_left;
    final Part horn_right;
    final Part hair_right;
    final Part leg_left;
    final Part leg_right;
    private final MobAnimator animator = new MobAnimator();

    StraddlerModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -14.0f, 0.0f));
        hair = body.add(new Part("hair", 0.0f, -13.0f, 0.0f));
        horn_left = body.add(new Part("horn_left", 9.5f, -12.0f, -4.0f));
        hair_left = horn_left.add(new Part("hair_left", -2.5f, -17.0f, 10.0f));
        hair_left.rotation(-0.5672f, -0.2618f, 0.0f);
        horn_right = body.add(new Part("horn_right", -9.5f, -12.0f, -4.0f));
        hair_right = horn_right.add(new Part("hair_right", 2.5f, -17.0f, 10.0f));
        hair_right.rotation(-0.5672f, 0.2618f, 0.0f);
        leg_left = body.add(new Part("leg_left", 7.0f, -0.5f, 0.0f));
        leg_right = body.add(new Part("leg_right", -7.0f, -0.5f, 0.0f));
        init(root);
    }

    private void animate(EntityStraddler entity) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityStraddler.ANIMATION_LAUNCH);
        animator.startKeyframe(5);
        animator.rotate(body, rad(-5), 0, 0);
        animator.rotate(leg_right, rad(5), 0, 0);
        animator.rotate(leg_left, rad(5), 0, 0);
        animator.rotate(horn_right, 0, 0, rad(-10));
        animator.rotate(horn_left, 0, 0, rad(10));
        animator.rotate(hair_left, 0, rad(-70), 0);
        animator.rotate(hair_right, 0, rad(70), 0);
        animator.endKeyframe();
        animator.setStaticKeyframe(5);
        animator.startKeyframe(10);
        animator.rotate(body, rad(-5), 0, 0);
        animator.rotate(leg_right, rad(5), 0, 0);
        animator.rotate(leg_left, rad(5), 0, 0);
        animator.rotate(horn_right, rad(-30), 0, rad(-10));
        animator.rotate(horn_left, rad(-30), 0, rad(10));
        animator.rotate(hair_left, rad(20), rad(-15), 0);
        animator.rotate(hair_right, rad(20), rad(15), 0);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.rotate(body, rad(25), 0, 0);
        animator.rotate(leg_right, rad(-25), 0, 0);
        animator.rotate(leg_left, rad(-25), 0, 0);
        animator.rotate(horn_right, rad(20), 0, rad(0));
        animator.rotate(horn_left, rad(20), 0, rad(0));
        animator.rotate(hair_left, rad(20), rad(-160), 0);
        animator.rotate(hair_right, rad(20), rad(160), 0);
        animator.move(horn_left, 0, 2.4f, 0);
        animator.move(horn_right, 0, 2.4f, 0);
        animator.endKeyframe();
        animator.resetKeyframe(5);
    }

    @Override
    protected void setupAnim(EntityStraddler entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        animate(entity);
        float walkSpeed = 0.5f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        walk(hair_left, idleSpeed, idleDegree, false, 0.0f, -0.1f, ageInTicks, 1);
        swing(hair_left, idleSpeed, idleDegree, false, 1.0f, 0.0f, ageInTicks, 1);
        walk(hair_right, idleSpeed, idleDegree, false, 0.0f, -0.1f, ageInTicks, 1);
        swing(hair_right, idleSpeed, idleDegree, true, 1.0f, 0.0f, ageInTicks, 1);
        walk(hair, idleSpeed, idleDegree, false, 3.0f, 0.0f, ageInTicks, 1);
        walk(leg_right, walkSpeed, walkDegree * 1.5f, false, 0.0f, 0.0f,
                limbSwing, limbSwingAmount);
        walk(leg_left, walkSpeed, walkDegree * 1.5f, true, 0.0f, 0.0f,
                limbSwing, limbSwingAmount);
        swing(body, walkSpeed, walkDegree * 0.3f, false, 0.0f, 0.0f,
                limbSwing, limbSwingAmount);
        flap(body, walkSpeed, walkDegree * 0.3f, false, -2.0f, 0.0f,
                limbSwing, limbSwingAmount);
        walk(body, walkSpeed, walkDegree * 0.3f, false, -1.0f, 0.0f,
                limbSwing, limbSwingAmount);
        swing(hair_left, walkSpeed, walkDegree * 0.8f, false, -1.0f, 0.0f,
                limbSwing, limbSwingAmount);
        swing(hair_right, walkSpeed, walkDegree * 0.8f, false, -1.0f, 0.0f,
                limbSwing, limbSwingAmount);
        if (entity.getPassengers().size() <= 0) {
            body.rotateX(headPitch * 0.5f * Mth.DEG_TO_RAD);
            leg_right.rotateX(-headPitch * 0.5f * Mth.DEG_TO_RAD);
            leg_left.rotateX(-headPitch * 0.5f * Mth.DEG_TO_RAD);
        }
    }
}
