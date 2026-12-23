package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFlutter;
import net.minecraft.util.Mth;

import java.util.List;

/** The flying flutter model, ported from the mod's {@code ModelFlutter}. */
final class FlutterModel extends MobModel<EntityFlutter> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-3.5f, -3.0f, -3.5f, 7.0f, 5.0f, 7.0f, 0, 13),
                    MobGeometry.box(-3.5f, -3.0f, -3.5f, 7.0f, 5.0f, 7.0f, -0.2f, 0, 0, false)),
            "eyes", List.of(MobGeometry.box(-1.5f, -0.5f, 0.0f, 3.0f, 1.0f, 0.0f, 23, 30)),
            "front_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26)),
            "left_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26)),
            "right_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f,
                    0, 26, true)),
            "back_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26)),
            "left_arm", List.of(MobGeometry.box(-0.5f, 0.0f, -2.0f, 1.0f, 2.0f, 2.0f, 0, 0)),
            "left_leg", List.of(MobGeometry.box(-0.5f, 0.0f, -2.0f, 1.0f, 2.0f, 2.0f, 0, 0)),
            "right_leg", List.of(MobGeometry.box(-0.5f, 0.0f, -2.0f, 1.0f, 2.0f, 2.0f,
                    0, 0, true)),
            "right_arm", List.of(MobGeometry.box(-0.5f, 0.0f, -2.0f, 1.0f, 2.0f, 2.0f,
                    0, 0, true))));

    final Part root;
    final Part body;
    final Part eyes;
    final Part petals;
    final Part front_petal;
    final Part left_petal;
    final Part right_petal;
    final Part back_petal;
    final Part left_arm;
    final Part left_leg;
    final Part right_leg;
    final Part right_arm;

    FlutterModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -3.9f, 0.0f));
        eyes = body.add(new Part("eyes", 0.0f, -1.0f, -3.0f));
        petals = body.add(new Part(null, 0.0f, -3.0f, 0.0f));
        front_petal = petals.add(new Part("front_petal", 0.0f, 0.0f, -1.5f));
        front_petal.rotation(1.1781f, 0.0f, 0.0f);
        left_petal = petals.add(new Part("left_petal", 1.5f, 0.0f, 0.0f));
        left_petal.rotation(1.1781f, -1.5708f, 0.0f);
        right_petal = petals.add(new Part("right_petal", -1.5f, 0.0f, 0.0f));
        right_petal.rotation(1.1781f, 1.5708f, 0.0f);
        back_petal = petals.add(new Part("back_petal", 0.0f, 0.0f, 1.5f));
        back_petal.rotation(1.1781f, 3.1416f, 0.0f);
        left_arm = body.add(new Part("left_arm", 3.0f, 1.9f, -3.0f));
        left_arm.rotation(0.0f, -0.7418f, 0.0f);
        left_leg = body.add(new Part("left_leg", 3.0f, 1.9f, 3.0f));
        left_leg.rotation(-3.1416f, -0.7418f, 3.1416f);
        right_leg = body.add(new Part("right_leg", -3.0f, 1.9f, 3.0f));
        right_leg.rotation(-3.1416f, 0.7418f, -3.1416f);
        right_arm = body.add(new Part("right_arm", -3.0f, 1.9f, -3.0f));
        right_arm.rotation(0.0f, 0.7418f, 0.0f);
        init(root);
    }

    @Override
    protected void setupAnim(EntityFlutter entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float idleSpeed = 0.25f;
        float idleDegree = 0.1f;
        float walkSpeed = 1.6f;
        float walkDegree = 1.2f;
        float partialTicks = ageInTicks - entity.tickCount;
        float shootProgress = entity.prevShootProgress
                + (entity.shootProgress - entity.prevShootProgress) * partialTicks;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTicks;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTicks;
        float groundProgress = (5.0f - flyProgress) * 0.2f;
        float tentacleProgress = (5.0f - limbSwingAmount * 5.0f) * flyProgress * 0.2f;
        float invertTentacle = (entity.prevTentacleProgress
                + (entity.tentacleProgress - entity.prevTentacleProgress) * partialTicks)
                * flyProgress * 0.2f;
        float flutterPitch = rad(Mth.rotLerp(partialTicks, entity.prevFlutterPitch,
                entity.getFlutterPitch()));
        // The client model aims the eyes at the local camera. There is no camera on the server,
        // so the eyes keep their rest position unless the head is shaking.
        if (entity.isShakingHead()) {
            eyes.x += Mth.sin(ageInTicks);
            body.yRot += Mth.sin(ageInTicks) * 0.1f;
            eyes.y = -0.5f;
        } else {
            eyes.y = -1.0f;
        }
        walk(right_arm, walkSpeed, walkDegree * 1.5f, true, 0.0f, 0.3f,
                limbSwing, limbSwingAmount * groundProgress);
        walk(left_arm, walkSpeed, walkDegree * 1.5f, false, 0.0f, -0.3f,
                limbSwing, limbSwingAmount * groundProgress);
        walk(right_leg, walkSpeed, walkDegree * 1.5f, false, 0.0f, -0.3f,
                limbSwing, limbSwingAmount * groundProgress);
        walk(left_leg, walkSpeed, walkDegree * 1.5f, true, 0.0f, 0.3f,
                limbSwing, limbSwingAmount * groundProgress);
        swing(body, walkSpeed, walkDegree * 0.2f, true, 0.0f, 0.0f,
                limbSwing, limbSwingAmount * groundProgress);
        flap(body, walkSpeed, walkDegree * 0.2f, true, 0.0f, 0.0f,
                limbSwing, limbSwingAmount * groundProgress);
        bob(body, walkSpeed * 1.5f, walkDegree, false, limbSwing,
                limbSwingAmount * groundProgress);
        walk(front_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        walk(back_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        flap(right_petal, idleSpeed, idleDegree, false, 1.0f, 0.1f, ageInTicks, 1);
        flap(left_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        float petalsOut = Math.max(shootProgress, invertTentacle);
        progressRotationPrev(front_petal, petalsOut, rad(-45), 0, 0, 5);
        progressRotationPrev(back_petal, petalsOut, rad(-45), 0, 0, 5);
        progressRotationPrev(right_petal, petalsOut, 0, 0, rad(45), 5);
        progressRotationPrev(left_petal, petalsOut, 0, 0, rad(-45), 5);
        float invertOut = Math.max(invertTentacle - shootProgress, 0);
        progressRotationPrev(front_petal, invertOut, rad(-45), 0, 0, 5);
        progressRotationPrev(back_petal, invertOut, rad(-45), 0, 0, 5);
        progressRotationPrev(right_petal, invertOut, 0, 0, rad(45), 5);
        progressRotationPrev(left_petal, invertOut, 0, 0, rad(-45), 5);
        progressRotationPrev(front_petal, flyProgress, rad(15), 0, 0, 5);
        progressRotationPrev(back_petal, flyProgress, rad(15), 0, 0, 5);
        progressRotationPrev(right_petal, flyProgress, 0, 0, rad(-15), 5);
        progressRotationPrev(left_petal, flyProgress, 0, 0, rad(15), 5);
        progressPositionPrev(body, tentacleProgress, 0, -3, 0, 5);
        progressRotationPrev(right_leg, tentacleProgress, rad(105), 0, 0, 5);
        progressRotationPrev(left_leg, tentacleProgress, rad(105), 0, 0, 5);
        progressRotationPrev(right_arm, tentacleProgress, rad(105), 0, 0, 5);
        progressRotationPrev(left_arm, tentacleProgress, rad(105), 0, 0, 5);
        progressRotationPrev(front_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(back_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(right_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(left_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressPositionPrev(body, sitProgress, 0, 2, 0, 5);
        progressRotationPrev(right_leg, sitProgress, rad(-45), 0, 0, 5);
        progressRotationPrev(left_leg, sitProgress, rad(-45), 0, 0, 5);
        progressRotationPrev(right_arm, sitProgress, rad(-45), 0, 0, 5);
        progressRotationPrev(left_arm, sitProgress, rad(-45), 0, 0, 5);
        root.rotateX(-flutterPitch * flyProgress * 0.2f);
        body.yRot += Math.toRadians(Mth.wrapDegrees(shootProgress * 360.0f * 0.2f));
        float petalScale = 1.0f + invertTentacle * 0.05f;
        front_petal.setScale(1.0f, petalScale, 1.0f);
        back_petal.setScale(1.0f, petalScale, 1.0f);
        left_petal.setScale(1.0f, petalScale, 1.0f);
        right_petal.setScale(1.0f, petalScale, 1.0f);
        if (entity.isBaby()) {
            root.y += 1.5f;
            body.setScale(0.5f, 0.5f, 0.5f);
            body.setShouldScaleChildren(true);
        } else {
            body.setScale(1.0f, 1.0f, 1.0f);
        }
    }
}
