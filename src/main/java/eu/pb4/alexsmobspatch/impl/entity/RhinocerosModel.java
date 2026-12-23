package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRhinoceros;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelRhinoceros} on the server: the same part tree and its ear flick, grass
 * eating, fling and slash animations.
 */
final class RhinocerosModel extends MobModel<EntityRhinoceros> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-9, -10, -6, 18, 20, 21, 0, 44)),
            "leftLeg", List.of(MobGeometry.box(-4, -1, -4, 8, 11, 9, 70, 77)),
            "rightLeg", List.of(MobGeometry.box(-4, -1, -4, 8, 11, 9, 70, 77, true)),
            "chest", List.of(MobGeometry.box(-11, -10, -14, 22, 23, 20, 0, 0)),
            "head", List.of(
                    MobGeometry.box(-6, -6, -8, 12, 14, 9, 76, 35),
                    MobGeometry.box(-4, 0, -18, 8, 8, 10, 65, 0)),
            "horns", List.of(
                    MobGeometry.box(-2, -12, -18, 4, 12, 5, 0, 0),
                    MobGeometry.box(-2, -4, -13, 4, 4, 4, 0, 44)),
            "leftEar", List.of(MobGeometry.box(-1, -5, 0, 3, 6, 1, 0, 53)),
            "rightEar", List.of(MobGeometry.box(-2, -5, 0, 3, 6, 1, 0, 53, true)),
            "leftArm", List.of(MobGeometry.box(-4, 2, -4, 7, 10, 7, 79, 59)),
            "rightArm", List.of(MobGeometry.box(-3, 2, -4, 7, 10, 7, 79, 59, true))
    ));

    final Part root;
    final Part body;
    final Part leftLeg;
    final Part rightLeg;
    final Part chest;
    final Part head;
    final Part horns;
    final Part leftEar;
    final Part rightEar;
    final Part leftArm;
    final Part rightArm;
    private final MobAnimator animator = new MobAnimator();

    RhinocerosModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -19.0f, 4.0f));
        this.leftLeg = this.body.add(new Part("leftLeg", 6.0f, 9.0f, 12.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -6.0f, 9.0f, 12.0f));
        this.chest = this.body.add(new Part("chest", 0.0f, -4.0f, -10.0f));
        this.head = this.chest.add(new Part("head", 0.0f, 3.0f, -14.0f)
                .rotation(0.3927f, 0.0f, 0.0f));
        this.horns = this.head.add(new Part("horns", 0.0f, 0.0f, 0.0f));
        this.leftEar = this.head.add(new Part("leftEar", 6.0f, -5.0f, -4.0f)
                .rotation(-0.2443f, -0.2443f, 0.7679f));
        this.rightEar = this.head.add(new Part("rightEar", -6.0f, -5.0f, -4.0f)
                .rotation(-0.2443f, 0.2443f, -0.7679f));
        this.leftArm = this.chest.add(new Part("leftArm", 7.3f, 11.0f, -8.0f));
        this.rightArm = this.chest.add(new Part("rightArm", -7.3f, 11.0f, -8.0f));
        this.init(this.root);
    }

    private void eatPose() {
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.rightLeg, rad(-10), 0, 0);
        this.animator.rotate(this.leftLeg, rad(-10), 0, 0);
        this.animator.rotate(this.rightArm, rad(-10), 0, 0);
        this.animator.rotate(this.leftArm, rad(-10), 0, 0);
        this.animator.rotate(this.head, rad(30), 0, 0);
        this.animator.move(this.head, 0, -4f, -2);
        this.animator.move(this.rightLeg, 0, 1.8f, -2);
        this.animator.move(this.leftLeg, 0, 1.8f, -2);
        this.animator.move(this.rightArm, 0, -3, 0);
        this.animator.move(this.leftArm, 0, -3, 0);
    }

    private void animate(EntityRhinoceros entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityRhinoceros.ANIMATION_FLICK_EARS);
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, rad(10));
        this.animator.rotate(this.rightEar, 0, rad(25), rad(40));
        this.animator.rotate(this.leftEar, 0, rad(-25), rad(-40));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, rad(-10));
        this.animator.rotate(this.rightEar, 0, 0, 0);
        this.animator.rotate(this.leftEar, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, rad(10));
        this.animator.rotate(this.rightEar, 0, rad(5), rad(-40));
        this.animator.rotate(this.leftEar, 0, rad(-5), rad(40));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, rad(-10));
        this.animator.rotate(this.rightEar, 0, rad(25), rad(40));
        this.animator.rotate(this.leftEar, 0, rad(-25), rad(-40));
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, rad(10));
        this.animator.rotate(this.rightEar, 0, 0, 0);
        this.animator.rotate(this.leftEar, 0, 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(2);
        this.animator.rotate(this.head, 0, 0, 0);
        this.animator.rotate(this.rightEar, 0, rad(5), rad(-40));
        this.animator.rotate(this.leftEar, 0, rad(-5), rad(40));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(7);

        this.animator.setAnimation(EntityRhinoceros.ANIMATION_EAT_GRASS);
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.move(this.head, 0, 1, 1);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.move(this.head, 0, 1, 1);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.eatPose();
        this.animator.move(this.head, 0, 1, 1);
        this.animator.rotate(this.head, rad(10), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityRhinoceros.ANIMATION_FLING);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 1, -2);
        this.animator.move(this.leftArm, 0, -1, 0);
        this.animator.move(this.rightArm, 0, -1, 0);
        this.animator.move(this.rightLeg, 0, 1, 0);
        this.animator.move(this.leftLeg, 0, 1, 0);
        this.animator.rotate(this.body, rad(10), 0, 0);
        this.animator.rotate(this.leftLeg, rad(-10), 0, 0);
        this.animator.rotate(this.rightLeg, rad(-10), 0, 0);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.rotate(this.rightArm, rad(-50), 0, rad(5));
        this.animator.rotate(this.leftArm, rad(-50), 0, rad(-5));
        this.animator.endKeyframe();
        this.animator.startKeyframe(3);
        this.animator.rotate(this.head, rad(-60), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.resetKeyframe(5);

        this.animator.setAnimation(EntityRhinoceros.ANIMATION_SLASH);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.rightLeg, rad(-30), 0, 0);
        this.animator.rotate(this.leftLeg, rad(-30), 0, 0);
        this.animator.rotate(this.rightArm, rad(-30), 0, 0);
        this.animator.rotate(this.leftArm, rad(-30), 0, 0);
        this.animator.move(this.head, 0, 0, -4);
        this.animator.rotate(this.head, rad(40), rad(45), rad(70));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -2);
        this.animator.move(this.head, 0, 0, -2);
        this.animator.rotate(this.head, rad(-20), rad(-45), rad(-50));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.head, 0, 0, -4);
        this.animator.rotate(this.head, rad(40), rad(-45), rad(-70));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -2);
        this.animator.move(this.head, 0, 0, -2);
        this.animator.rotate(this.head, rad(-20), rad(45), rad(50));
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(5);
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntityRhinoceros entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        float walkSpeed = 0.7f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        this.walk(this.leftArm, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightArm, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.leftLeg, walkSpeed, walkDegree * 1.2f, false, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.walk(this.rightLeg, walkSpeed, walkDegree * 1.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 2f, true, limbSwing, limbSwingAmount);
        this.bob(this.head, walkSpeed, walkDegree * 2f, true, limbSwing, limbSwingAmount);
        this.walk(this.head, idleSpeed, idleDegree * 0.5f, false, 0f, 0.05f, ageInTicks, 1);
        this.flap(this.leftEar, idleSpeed, idleDegree, false, -1f, 0f, ageInTicks, 1);
        this.walk(this.rightEar, idleSpeed, idleDegree, false, -1f, 0f, ageInTicks, 1);
        this.head.rotateY(netHeadYaw * 0.8f * Mth.DEG_TO_RAD);
        this.head.rotateX(headPitch * Mth.DEG_TO_RAD);
    }
}
