package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAnteater;
import com.github.alexthe666.alexsmobs.entity.EntityLeafcutterAnt;

import java.util.List;

/** The worker leafcutter ant model, ported from the mod's {@code ModelLeafcutterAnt}. */
final class LeafcutterAntModel extends MobModel<EntityLeafcutterAnt> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-1.0f, -0.4f, -2.125f, 2.0f, 2.0f, 5.0f, 14, 5)),
            "legfront_left", List.of(MobGeometry.box(0.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f, 0, 19)),
            "legfront_right", List.of(MobGeometry.box(-4.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f,
                    0, 19, true)),
            "legmid_left", List.of(MobGeometry.box(0.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f, 0, 19)),
            "legmid_right", List.of(MobGeometry.box(-4.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f,
                    0, 19, true)),
            "legback_left", List.of(MobGeometry.box(0.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f, 0, 19)),
            "legback_right", List.of(MobGeometry.box(-4.0f, -1.0f, 0.0f, 4.0f, 4.0f, 0.0f,
                    0, 19, true)),
            "abdomen", List.of(MobGeometry.box(-2.0f, -3.0f, 0.0f, 4.0f, 4.0f, 5.0f, 0, 0)),
            "head", List.of(MobGeometry.box(-2.0f, -2.0f, -4.0f, 4.0f, 3.0f, 5.0f, 0, 10)),
            "leaf_r1", List.of(MobGeometry.box(0.0f, -14.0f, -6.0f, 0.0f, 14.0f, 13.0f, 6, 5)),
            "antenna_left", List.of(MobGeometry.box(0.0f, 0.0f, -6.0f, 5.0f, 0.0f, 6.0f, 12, 13)),
            "antenna_right", List.of(MobGeometry.box(-5.0f, 0.0f, -6.0f, 5.0f, 0.0f, 6.0f,
                    12, 13, true)),
            "fangs", List.of(MobGeometry.box(-1.0f, -1.0f, -1.0f, 2.0f, 1.0f, 2.0f, 14, 0))));

    final Part body;
    final Part legfront_left;
    final Part legfront_right;
    final Part legmid_left;
    final Part legmid_right;
    final Part legback_left;
    final Part legback_right;
    final Part abdomen;
    final Part head;
    final Part leaf;
    final Part leaf_r1;
    final Part antenna_left;
    final Part antenna_right;
    final Part fangs;
    private final MobAnimator animator = new MobAnimator();

    LeafcutterAntModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -4.0f, 0.125f));
        legfront_left = body.add(new Part("legfront_left", 1.0f, 1.0f, -1.125f));
        legfront_left.rotation(0.0f, 0.2618f, 0.0f);
        legfront_right = body.add(new Part("legfront_right", -1.0f, 1.0f, -1.125f));
        legfront_right.rotation(0.0f, -0.2618f, 0.0f);
        legmid_left = body.add(new Part("legmid_left", 1.0f, 1.0f, 0.875f));
        legmid_right = body.add(new Part("legmid_right", -1.0f, 1.0f, 0.875f));
        legback_left = body.add(new Part("legback_left", 1.0f, 1.0f, 2.875f));
        legback_left.rotation(0.0f, -0.3491f, 0.0f);
        legback_right = body.add(new Part("legback_right", -1.0f, 1.0f, 2.875f));
        legback_right.rotation(0.0f, 0.3491f, 0.0f);
        abdomen = body.add(new Part("abdomen", 0.0f, 0.0f, 2.875f));
        head = body.add(new Part("head", 0.0f, -0.5f, -2.125f));
        leaf = head.add(new Part(null, 0.0f, 1.0f, -5.0f));
        leaf.rotation(0.3491f, 0.0f, 0.0f);
        leaf_r1 = leaf.add(new Part("leaf_r1", 0.0f, 0.0f, 2.0f));
        leaf_r1.rotation(0.5672f, 0.0f, 0.0f);
        antenna_left = head.add(new Part("antenna_left", 0.0f, -2.0f, -4.0f));
        antenna_left.rotation(-0.3927f, -0.2618f, 0.1745f);
        antenna_right = head.add(new Part("antenna_right", 0.0f, -2.0f, -4.0f));
        antenna_right.rotation(-0.3927f, 0.2618f, -0.1745f);
        fangs = head.add(new Part("fangs", 0.0f, 1.0f, -5.0f));
        init(root);
    }

    /** ModelLeafcutterAnt.animateAnteater: the ant wriggles on the anteater's tongue. */
    void animateAnteater(EntityAnteater anteater, float partialTicks) {
        resetToDefaultPose();
        float ageInTicks = anteater.tickCount + partialTicks;
        swing(root, 0.5f, 0.8f, false, 0.0f, 0.0f, ageInTicks, 1.0f);
    }

    @Override
    protected void setupAnim(EntityLeafcutterAnt entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityLeafcutterAnt.ANIMATION_BITE);
        animator.startKeyframe(5);
        animator.move(body, 0.0f, 0.0f, -5.0f);
        animator.rotate(head, rad(-25), 0.0f, 0.0f);
        animator.rotate(abdomen, rad(25), 0.0f, 0.0f);
        animator.rotate(antenna_left, rad(-25), rad(-25), 0.0f);
        animator.rotate(antenna_right, rad(-25), rad(25), 0.0f);
        animator.endKeyframe();
        animator.startKeyframe(5);
        animator.move(body, 0.0f, 0.0f, 2.0f);
        animator.rotate(head, rad(25), 0.0f, 0.0f);
        animator.endKeyframe();
        animator.resetKeyframe(3);

        float idleSpeed = 0.25f;
        float idleDegree = 0.25f;
        float walkSpeed = 1.0f;
        float walkDegree = 1.0f;
        swing(antenna_left, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1.0f);
        swing(antenna_right, idleSpeed, idleDegree, false, 1.0f, 0.1f, ageInTicks, 1.0f);
        walk(antenna_left, idleSpeed, idleDegree * 0.25f, false, -1.0f, -0.05f, ageInTicks, 1.0f);
        walk(antenna_right, idleSpeed, idleDegree * 0.25f, false, -1.0f, -0.05f, ageInTicks, 1.0f);
        swing(legback_right, walkSpeed, walkDegree * 1.2f, false, 0.0f, 0.2f, limbSwing,
                limbSwingAmount);
        flap(legback_right, walkSpeed, walkDegree * 0.8f, false, -1.5f, 0.4f, limbSwing,
                limbSwingAmount);
        swing(legfront_right, walkSpeed, walkDegree, false, 0.0f, -0.3f, limbSwing,
                limbSwingAmount);
        flap(legfront_right, walkSpeed, walkDegree * 0.8f, false, -1.5f, 0.4f, limbSwing,
                limbSwingAmount);
        swing(legmid_left, walkSpeed, walkDegree, false, 0.0f, 0.0f, limbSwing, limbSwingAmount);
        flap(legmid_left, walkSpeed, walkDegree * 0.8f, false, -1.5f, -0.4f, limbSwing,
                limbSwingAmount);
        bob(body, walkSpeed * 2.0f, walkDegree * -0.6f, false, limbSwing, limbSwingAmount);
        float offsetleft = 2.0f;
        swing(legback_left, walkSpeed, -walkDegree * 1.2f, false, offsetleft, -0.2f, limbSwing,
                limbSwingAmount);
        flap(legback_left, walkSpeed, walkDegree * 0.8f, false, offsetleft - 1.5f, -0.4f,
                limbSwing, limbSwingAmount);
        swing(legfront_left, walkSpeed, -walkDegree, false, offsetleft, 0.3f, limbSwing,
                limbSwingAmount);
        flap(legfront_left, walkSpeed, walkDegree * 0.8f, false, offsetleft + 1.5f, -0.4f,
                limbSwing, limbSwingAmount);
        swing(legmid_right, walkSpeed, -walkDegree, false, offsetleft, 0.0f, limbSwing,
                limbSwingAmount);
        flap(legmid_right, walkSpeed, walkDegree * 0.8f, false, offsetleft - 1.5f, 0.4f,
                limbSwing, limbSwingAmount);
        swing(abdomen, walkSpeed, walkDegree * 0.2f, false, 3.0f, 0.0f, limbSwing,
                limbSwingAmount);
        faceTarget(netHeadYaw, headPitch, 1.2f, head);
    }
}
