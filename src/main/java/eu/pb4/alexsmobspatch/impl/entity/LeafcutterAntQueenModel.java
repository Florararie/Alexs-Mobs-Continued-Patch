package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLeafcutterAnt;

import java.util.List;

/** The leafcutter ant queen model, ported from the mod's {@code ModelLeafcutterAntQueen}. */
final class LeafcutterAntQueenModel extends MobModel<EntityLeafcutterAnt> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -5.0f, -5.0f, 7.0f, 9.0f, 11.0f, 0, 25)),
            "legront_left", List.of(MobGeometry.box(0.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f, 38, 46)),
            "legront_right", List.of(MobGeometry.box(-9.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f,
                    38, 46, true)),
            "legmid_left", List.of(MobGeometry.box(0.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f, 19, 46)),
            "legmid_right", List.of(MobGeometry.box(-9.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f,
                    19, 46, true)),
            "legback_left", List.of(MobGeometry.box(0.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f, 0, 46)),
            "legback_right", List.of(MobGeometry.box(-9.0f, -2.0f, 0.0f, 9.0f, 8.0f, 0.0f,
                    0, 46, true)),
            "abdomen", List.of(MobGeometry.box(-4.5f, -2.0f, 0.0f, 9.0f, 9.0f, 15.0f, 0, 0)),
            "head", List.of(MobGeometry.box(-4.5f, -4.0f, -7.0f, 9.0f, 7.0f, 7.0f, 37, 25)),
            "antenna_left", List.of(MobGeometry.box(0.0f, 0.0f, -12.0f, 9.0f, 0.0f, 12.0f,
                    34, 0)),
            "antenna_right", List.of(MobGeometry.box(-9.0f, 0.0f, -12.0f, 9.0f, 0.0f, 12.0f,
                    34, 0, true)),
            "fangs", List.of(MobGeometry.box(-4.5f, -1.0f, -3.0f, 9.0f, 2.0f, 3.0f, 37, 40))));

    final Part body;
    final Part legront_left;
    final Part legront_right;
    final Part legmid_left;
    final Part legmid_right;
    final Part legback_left;
    final Part legback_right;
    final Part abdomen;
    final Part head;
    final Part antenna_left;
    final Part antenna_right;
    final Part fangs;
    private final MobAnimator animator = new MobAnimator();

    LeafcutterAntQueenModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -10.0f, 0.0f));
        legront_left = body.add(new Part("legront_left", 3.5f, 4.0f, -4.0f));
        legront_left.rotation(0.0f, 0.3927f, 0.0f);
        legront_right = body.add(new Part("legront_right", -3.5f, 4.0f, -4.0f));
        legront_right.rotation(0.0f, -0.3927f, 0.0f);
        legmid_left = body.add(new Part("legmid_left", 3.5f, 4.0f, 0.0f));
        legmid_right = body.add(new Part("legmid_right", -3.5f, 4.0f, 0.0f));
        legback_left = body.add(new Part("legback_left", 3.5f, 4.0f, 4.0f));
        legback_left.rotation(0.0f, -0.3927f, 0.0f);
        legback_right = body.add(new Part("legback_right", -3.5f, 4.0f, 4.0f));
        legback_right.rotation(0.0f, 0.3927f, 0.0f);
        abdomen = body.add(new Part("abdomen", 0.0f, -1.0f, 6.0f));
        head = body.add(new Part("head", 0.0f, 0.0f, -5.0f));
        antenna_left = head.add(new Part("antenna_left", 0.5f, -4.0f, -7.0f));
        antenna_left.rotation(0.0f, -0.5672f, 0.3054f);
        antenna_right = head.add(new Part("antenna_right", -0.5f, -4.0f, -7.0f));
        antenna_right.rotation(0.0f, 0.5672f, -0.3054f);
        fangs = head.add(new Part("fangs", 0.0f, 2.0f, -7.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityLeafcutterAnt entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        animator.update(entity);
        animator.setAnimation(EntityLeafcutterAnt.ANIMATION_BITE);
        animator.startKeyframe(5);
        animator.move(body, 0.0f, 0.0f, -5.0f);
        animator.move(fangs, 0.0f, 0.0f, 1.0f);
        animator.rotate(head, rad(-25), 0.0f, 0.0f);
        animator.rotate(abdomen, rad(5), 0.0f, 0.0f);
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
        swing(legront_right, walkSpeed, walkDegree, false, 0.0f, -0.3f, limbSwing,
                limbSwingAmount);
        flap(legront_right, walkSpeed, walkDegree * 0.8f, false, -1.5f, 0.4f, limbSwing,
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
        swing(legront_left, walkSpeed, -walkDegree, false, offsetleft, 0.3f, limbSwing,
                limbSwingAmount);
        flap(legront_left, walkSpeed, walkDegree * 0.8f, false, offsetleft + 1.5f, -0.4f,
                limbSwing, limbSwingAmount);
        swing(legmid_right, walkSpeed, -walkDegree, false, offsetleft, 0.0f, limbSwing,
                limbSwingAmount);
        flap(legmid_right, walkSpeed, walkDegree * 0.8f, false, offsetleft - 1.5f, 0.4f,
                limbSwing, limbSwingAmount);
        swing(abdomen, walkSpeed, walkDegree * 0.4f, false, 3.0f, 0.0f, limbSwing,
                limbSwingAmount);
        faceTarget(netHeadYaw, headPitch, 1.2f, head);
    }
}
