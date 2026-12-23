package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTarantulaHawk;

import java.util.List;

/** The adult tarantula hawk model, ported from the mod's {@code ModelTarantulaHawk}. */
final class TarantulaHawkModel extends MobModel<EntityTarantulaHawk> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.0f, -3.0f, -5.0f, 6.0f, 6.0f, 10.0f, 33, 54)),
            "wing_left", List.of(MobGeometry.box(0.0f, 0.0f, -1.0f, 20.0f, 0.0f, 21.0f, 0, 0)),
            "wing_right", List.of(MobGeometry.box(-20.0f, 0.0f, -1.0f, 20.0f, 0.0f, 21.0f, 0, 0, true)),
            "legback_left", List.of(MobGeometry.box(0.0f, -3.0f, 0.0f, 21.0f, 15.0f, 0.0f, 0, 41)),
            "legback_right", List.of(MobGeometry.box(-21.0f, -3.0f, 0.0f, 21.0f, 15.0f, 0.0f, 0, 41, true)),
            "legmid_left", List.of(MobGeometry.box(0.0f, -3.0f, 0.0f, 19.0f, 15.0f, 0.0f, 43, 38)),
            "legmid_right", List.of(MobGeometry.box(-19.0f, -3.0f, 0.0f, 19.0f, 15.0f, 0.0f, 43, 38, true)),
            "legfront_left", List.of(MobGeometry.box(0.0f, -3.0f, 0.0f, 19.0f, 15.0f, 0.0f, 41, 22)),
            "legfront_right", List.of(MobGeometry.box(-19.0f, -3.0f, 0.0f, 19.0f, 15.0f, 0.0f, 41, 22, true)),
            "head", List.of(MobGeometry.box(-4.0f, -2.0f, -4.0f, 8.0f, 7.0f, 4.0f, 0, 57)),
            "fang_left", List.of(MobGeometry.box(-1.0f, -1.0f, -1.0f, 3.0f, 4.0f, 1.0f, 0, 22)),
            "fang_right", List.of(MobGeometry.box(-2.0f, -1.0f, -1.0f, 3.0f, 4.0f, 1.0f, 0, 22, true)),
            "antenna_left", List.of(MobGeometry.box(0.0f, 0.0f, -8.0f, 0.0f, 11.0f, 8.0f, 0, 0)),
            "antenna_right", List.of(MobGeometry.box(0.0f, 0.0f, -8.0f, 0.0f, 11.0f, 8.0f, 0, 0, true)),
            "abdomen", List.of(MobGeometry.box(-4.0f, 0.0f, 0.0f, 8.0f, 6.0f, 12.0f, 0, 22)),
            "stinger", List.of(MobGeometry.box(0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 5.0f, 9, 0))));

    final Part body;
    final Part wing_left;
    final Part wing_right;
    final Part legback_left;
    final Part legback_right;
    final Part legmid_left;
    final Part legmid_right;
    final Part legfront_left;
    final Part legfront_right;
    final Part head;
    final Part fang_left;
    final Part fang_right;
    final Part antenna_left;
    final Part antenna_right;
    final Part abdomen;
    final Part stinger;

    TarantulaHawkModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -15.0f, 0.0f));
        wing_left = body.add(new Part("wing_left", 1.0f, -3.0f, -3.0f));
        wing_left.rotation(0.0f, 0.0f, -0.1309f);
        wing_right = body.add(new Part("wing_right", -1.0f, -3.0f, -3.0f));
        wing_right.rotation(0.0f, 0.0f, 0.1309f);
        legback_left = body.add(new Part("legback_left", 2.0f, 3.0f, 3.0f));
        legback_left.rotation(0.0f, -0.3054f, 0.0f);
        legback_right = body.add(new Part("legback_right", -2.0f, 3.0f, 3.0f));
        legback_right.rotation(0.0f, 0.3054f, 0.0f);
        legmid_left = body.add(new Part("legmid_left", 2.0f, 3.0f, 0.0f));
        legmid_right = body.add(new Part("legmid_right", -2.0f, 3.0f, 0.0f));
        legfront_left = body.add(new Part("legfront_left", 2.0f, 3.0f, -3.0f));
        legfront_left.rotation(0.0f, 0.2618f, 0.0f);
        legfront_right = body.add(new Part("legfront_right", -2.0f, 3.0f, -3.0f));
        legfront_right.rotation(0.0f, -0.2618f, 0.0f);
        head = body.add(new Part("head", 0.0f, 0.0f, -5.0f));
        fang_left = head.add(new Part("fang_left", 1.0f, 4.5f, -3.3f));
        fang_right = head.add(new Part("fang_right", -1.0f, 4.5f, -3.3f));
        antenna_left = head.add(new Part("antenna_left", 1.0f, -2.0f, -4.0f));
        antenna_left.rotation(0.0f, -0.3927f, -0.3491f);
        antenna_right = head.add(new Part("antenna_right", -1.0f, -2.0f, -4.0f));
        antenna_right.rotation(0.0f, 0.3927f, 0.3491f);
        abdomen = body.add(new Part("abdomen", 0.0f, -2.0f, 5.0f));
        stinger = abdomen.add(new Part("stinger", 0.0f, 3.0f, 12.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityTarantulaHawk entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float idleSpeed = 0.25f;
        float idleDegree = 0.25f;
        float walkSpeed = entity.isDragging() ? 2.0f : 0.8f;
        float walkDegree = 0.4f;
        float flySpeed = 0.25f;
        float flyDegree = 0.6f;
        float digSpeed = 0.85f;
        float digDegree = 0.6f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float dragProgress = entity.prevDragProgress + (entity.dragProgress - entity.prevDragProgress) * partialTick;
        float sitProgress = entity.prevSitProgress + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float digProgress = entity.prevDigProgress + (entity.digProgress - entity.prevDigProgress) * partialTick;
        float stingProgress = entity.prevAttackProgress + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        float walkProgress = 5.0f - flyProgress;
        float stingFlyProgress = stingProgress * flyProgress * 0.2f;
        float stingGroundProgress = stingProgress * walkProgress * 0.2f;
        float flyAngle = entity.prevFlyAngle + (entity.getFlyAngle() - entity.prevFlyAngle) * partialTick;

        flap(antenna_left, idleSpeed, idleDegree, false, 1, 0, ageInTicks, 1);
        flap(antenna_right, idleSpeed, idleDegree, true, 1, 0, ageInTicks, 1);
        walk(antenna_right, idleSpeed, idleDegree * 2.0f, true, -1, 0, ageInTicks, 1);
        walk(antenna_left, idleSpeed, idleDegree * 2.0f, false, -1, 0, ageInTicks, 1);
        flap(fang_right, idleSpeed, idleDegree * -0.5f, false, -1, 0, ageInTicks, 1);
        flap(fang_left, idleSpeed, idleDegree * 0.5f, false, -1, 0, ageInTicks, 1);
        walk(abdomen, idleSpeed, idleDegree * 0.4f, true, 0, 0.1f, ageInTicks, 1);

        progressPositionPrev(body, flyProgress, 0, -3, -2, 5.0f);
        progressPositionPrev(legfront_right, flyProgress, 0, -1, 2, 5.0f);
        progressPositionPrev(legfront_left, flyProgress, 0, -1, 2, 5.0f);
        progressRotationPrev(legfront_left, flyProgress, rad(35), rad(-20), rad(30), 5.0f);
        progressRotationPrev(legfront_right, flyProgress, rad(35), rad(20), rad(-30), 5.0f);
        progressRotationPrev(legmid_left, flyProgress, rad(35), rad(-35), rad(20), 5.0f);
        progressRotationPrev(legmid_right, flyProgress, rad(35), rad(35), rad(-20), 5.0f);
        progressRotationPrev(legback_left, flyProgress, rad(35), rad(-35), rad(20), 5.0f);
        progressRotationPrev(legback_right, flyProgress, rad(35), rad(35), rad(-20), 5.0f);
        progressRotationPrev(wing_left, flyProgress, 0, rad(35), 0, 5.0f);
        progressRotationPrev(wing_right, flyProgress, 0, rad(-35), 0, 5.0f);
        progressRotationPrev(head, flyProgress, rad(-20), 0, 0, 5.0f);
        progressRotationPrev(wing_left, walkProgress, rad(20), rad(-20), rad(20), 5.0f);
        progressRotationPrev(wing_right, walkProgress, rad(20), rad(20), rad(-20), 5.0f);
        progressRotationPrev(wing_right, walkProgress * limbSwingAmount, rad(20), rad(15), 0, 5.0f);
        progressRotationPrev(wing_left, walkProgress * limbSwingAmount, rad(20), rad(-15), 0, 5.0f);
        progressRotationPrev(head, dragProgress, rad(-70), 0, 0, 5.0f);
        progressRotationPrev(fang_right, dragProgress, 0, 0, rad(20), 5.0f);
        progressRotationPrev(fang_left, dragProgress, 0, 0, rad(-20), 5.0f);
        progressPositionPrev(head, dragProgress, 0, 3, -1, 5.0f);
        progressPositionPrev(fang_right, dragProgress, 0, 1, 0, 5.0f);
        progressPositionPrev(fang_left, dragProgress, 0, 1, 0, 5.0f);
        progressPositionPrev(body, sitProgress, 0, 7, 0, 5.0f);
        progressRotationPrev(legfront_right, sitProgress, 0, rad(-25), rad(27), 5.0f);
        progressRotationPrev(legfront_left, sitProgress, 0, rad(25), rad(-27), 5.0f);
        progressRotationPrev(legmid_right, sitProgress, 0, 0, rad(21), 5.0f);
        progressRotationPrev(legmid_left, sitProgress, 0, 0, rad(-21), 5.0f);
        progressRotationPrev(legback_right, sitProgress, 0, rad(25), rad(27), 5.0f);
        progressRotationPrev(legback_left, sitProgress, 0, rad(-25), rad(-27), 5.0f);
        progressRotationPrev(head, sitProgress, rad(-20), 0, 0, 5.0f);
        progressRotationPrev(abdomen, stingGroundProgress, rad(-70), 0, 0, 5.0f);
        progressRotationPrev(stinger, stingGroundProgress, rad(-30), 0, 0, 5.0f);
        progressRotationPrev(body, stingGroundProgress, rad(-40), 0, 0, 5.0f);
        progressPositionPrev(body, stingGroundProgress, 0, -2, 0, 5.0f);
        progressPositionPrev(abdomen, stingGroundProgress, 0, 0, 2, 5.0f);
        progressPositionPrev(stinger, stingGroundProgress, 0, 1, 0, 5.0f);
        progressRotationPrev(legfront_right, stingGroundProgress, rad(40), 0, rad(-40), 5.0f);
        progressRotationPrev(legfront_left, stingGroundProgress, rad(40), 0, rad(40), 5.0f);
        progressRotationPrev(legmid_right, stingGroundProgress, rad(40), 0, rad(-10), 5.0f);
        progressRotationPrev(legmid_left, stingGroundProgress, rad(40), 0, rad(10), 5.0f);
        progressRotationPrev(legback_left, stingGroundProgress, rad(40), 0, rad(-10), 5.0f);
        progressRotationPrev(legback_right, stingGroundProgress, rad(40), 0, rad(10), 5.0f);
        progressRotationPrev(body, stingFlyProgress, rad(-70), 0, 0, 5.0f);
        progressRotationPrev(abdomen, stingFlyProgress, rad(-50), 0, 0, 5.0f);
        progressRotationPrev(stinger, stingFlyProgress, rad(-30), 0, 0, 5.0f);
        progressPositionPrev(body, stingFlyProgress, 0, -5, 0, 5.0f);
        progressPositionPrev(abdomen, stingFlyProgress, 0, 0, 2, 5.0f);
        progressPositionPrev(stinger, 5.0f - stingProgress, 0, 0, -3, 5.0f);
        stinger.setScale(1.0f, 1.0f, 1.0f + stingProgress * 0.15f);
        progressRotationPrev(body, digProgress, rad(40), 0, 0, 5.0f);
        progressRotationPrev(head, digProgress, rad(-20), 0, 0, 5.0f);
        progressRotationPrev(legfront_right, digProgress, rad(-50), 0, rad(20), 5.0f);
        progressRotationPrev(legfront_left, digProgress, rad(-50), 0, rad(-20), 5.0f);
        progressRotationPrev(legmid_right, digProgress, rad(-10), 0, rad(-10), 5.0f);
        progressRotationPrev(legmid_left, digProgress, rad(-10), 0, rad(10), 5.0f);
        progressRotationPrev(legback_left, digProgress, rad(-30), 0, rad(30), 5.0f);
        progressRotationPrev(legback_right, digProgress, rad(-30), 0, rad(-30), 5.0f);
        swing(legfront_left, digSpeed, digDegree, false, 1, -0.5f, ageInTicks, digProgress * 0.2f);
        swing(legfront_right, digSpeed, digDegree, false, 1, 0.5f, ageInTicks, digProgress * 0.2f);
        swing(head, digSpeed, digDegree, false, 0, 0, ageInTicks, digProgress * 0.2f);

        if (flyProgress > 0) {
            bob(body, flySpeed, flyDegree * 5.0f, false, ageInTicks, 1);
            flap(legfront_left, flySpeed, flyDegree * 0.5f, true, 1, 0.1f, ageInTicks, 1);
            flap(legfront_right, flySpeed, flyDegree * 0.5f, false, 1, 0.1f, ageInTicks, 1);
            flap(legmid_left, flySpeed, flyDegree * 0.5f, true, 2, 0.1f, ageInTicks, 1);
            flap(legmid_right, flySpeed, flyDegree * 0.5f, false, 2, 0.1f, ageInTicks, 1);
            flap(legback_left, flySpeed, flyDegree * 0.5f, true, 2, 0.1f, ageInTicks, 1);
            flap(legback_right, flySpeed, flyDegree * 0.5f, false, 2, 0.1f, ageInTicks, 1);
            walk(abdomen, flySpeed, flyDegree * 0.35f, false, 0, -0.1f, ageInTicks, 1);
            walk(head, flySpeed, flyDegree * 0.15f, true, 0, -0.1f, ageInTicks, 1);
            flap(wing_left, flySpeed * 7.0f, flyDegree, true, 0, 0.1f, ageInTicks, 1);
            flap(wing_right, flySpeed * 7.0f, flyDegree, false, 0, 0.1f, ageInTicks, 1);
        } else {
            swing(legback_right, walkSpeed, walkDegree * 1.2f, false, 0, 0.2f, limbSwing, limbSwingAmount);
            flap(legback_right, walkSpeed, walkDegree * 0.8f, false, -1.5f, 0.4f, limbSwing, limbSwingAmount);
            swing(legfront_right, walkSpeed, walkDegree, false, 0, -0.3f, limbSwing, limbSwingAmount);
            flap(legfront_right, walkSpeed, walkDegree * 0.8f, false, -1.5f, 0.4f, limbSwing, limbSwingAmount);
            swing(legmid_left, walkSpeed, walkDegree, false, 0, 0.0f, limbSwing, limbSwingAmount);
            flap(legmid_left, walkSpeed, walkDegree * 0.8f, false, -1.5f, -0.4f, limbSwing, limbSwingAmount);
            bob(body, walkSpeed * 2.0f, walkDegree * -3.0f, false, limbSwing, limbSwingAmount);
            float offsetleft = 2.0f;
            swing(legback_left, walkSpeed, -walkDegree * 1.2f, false, offsetleft, -0.2f, limbSwing, limbSwingAmount);
            flap(legback_left, walkSpeed, walkDegree * 0.8f, false, offsetleft - 1.5f, -0.4f, limbSwing, limbSwingAmount);
            swing(legfront_left, walkSpeed, -walkDegree, false, offsetleft, 0.3f, limbSwing, limbSwingAmount);
            flap(legfront_left, walkSpeed, walkDegree * 0.8f, false, offsetleft + 1.5f, -0.4f, limbSwing, limbSwingAmount);
            swing(legmid_right, walkSpeed, -walkDegree, false, offsetleft, 0, limbSwing, limbSwingAmount);
            flap(legmid_right, walkSpeed, walkDegree * 0.8f, false, offsetleft - 1.5f, 0.4f, limbSwing, limbSwingAmount);
            swing(abdomen, walkSpeed, walkDegree * 0.4f, false, 3, 0, limbSwing, limbSwingAmount);
            walk(head, walkSpeed, walkDegree * 0.4f, false, 3, 0, limbSwing, limbSwingAmount);
        }
        body.zRot += rad(flyAngle);
        if (dragProgress == 0) {
            faceTarget(netHeadYaw, headPitch, 1.2f, head);
        }
    }
}
