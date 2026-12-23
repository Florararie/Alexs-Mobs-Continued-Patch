package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFlutter;
import net.minecraft.util.Mth;

import java.util.List;

/** The flutter sitting in its flower pot, ported from the mod's {@code ModelFlutterPotted}. */
final class FlutterPottedModel extends MobModel<EntityFlutter> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "pot", List.of(
                    MobGeometry.box(-3.0f, -6.0f, -3.0f, 6.0f, 6.0f, 6.0f, 24, 43),
                    MobGeometry.box(-3.0f, -5.8f, -3.0f, 6.0f, 0.0f, 6.0f, 3, 42)),
            "left_foot", List.of(MobGeometry.box(-1.0f, 0.0f, -2.0f, 2.0f, 1.0f, 2.0f, 1, 50)),
            "right_foot", List.of(MobGeometry.box(-1.0f, 0.0f, -2.0f, 2.0f, 1.0f, 2.0f,
                    1, 50, true)),
            "body", List.of(
                    MobGeometry.box(-3.5f, -3.0f, -3.5f, 7.0f, 5.0f, 7.0f, 0, 13),
                    MobGeometry.box(-3.5f, -3.0f, -3.5f, 7.0f, 5.0f, 7.0f, -0.2f, 0, 0, false)),
            "eyes", List.of(MobGeometry.box(-1.5f, -0.5f, 0.0f, 3.0f, 1.0f, 0.0f, 23, 30)),
            "front_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26)),
            "left_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26)),
            "right_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f,
                    0, 26, true)),
            "back_petal", List.of(MobGeometry.box(-3.5f, -7.0f, 0.0f, 7.0f, 7.0f, 0.0f, 0, 26))));

    final Part root;
    final Part pot;
    final Part left_foot;
    final Part right_foot;
    final Part body;
    final Part eyes;
    final Part petals;
    final Part front_petal;
    final Part left_petal;
    final Part right_petal;
    final Part back_petal;

    FlutterPottedModel() {
        root = new Part(null, 0.0f, 23.0f, 0.0f);
        pot = root.add(new Part("pot", 0.0f, 0.0f, 0.0f));
        left_foot = pot.add(new Part("left_foot", 1.6f, 0.0f, 0.8f));
        right_foot = pot.add(new Part("right_foot", -1.6f, 0.0f, 0.8f));
        body = pot.add(new Part("body", 0.0f, -7.9f, 0.0f));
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
        if (entity.isShakingHead()) {
            eyes.x += Mth.sin(ageInTicks);
            body.yRot += Mth.sin(ageInTicks) * 0.1f;
            eyes.y = -0.5f;
        } else {
            eyes.y = -1.0f;
        }
        walk(left_foot, walkSpeed, walkDegree, false, 1.0f, -0.1f,
                limbSwing, limbSwingAmount * groundProgress);
        walk(right_foot, walkSpeed, walkDegree, false, 1.0f, -0.1f,
                limbSwing, limbSwingAmount * groundProgress);
        walk(root, walkSpeed, walkDegree * 0.2f, false, 1.0f, 0.1f,
                limbSwing, limbSwingAmount * groundProgress);
        flap(root, walkSpeed * 0.5f, walkDegree * 0.2f, false, 2.0f, 0.0f,
                limbSwing, limbSwingAmount * groundProgress);
        bob(root, walkSpeed * 0.5f, walkDegree * 6.0f, true, limbSwing,
                limbSwingAmount * groundProgress);
        walk(front_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        walk(back_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        flap(right_petal, idleSpeed, idleDegree, false, 1.0f, 0.1f, ageInTicks, 1);
        flap(left_petal, idleSpeed, idleDegree, true, 1.0f, 0.1f, ageInTicks, 1);
        flap(body, 0.4f, 0.2f, false, 2.0f, 0.0f,
                limbSwing, limbSwingAmount * flyProgress * 0.2f);
        flap(pot, 0.4f, 0.2f, true, 2.0f, 0.0f,
                limbSwing, limbSwingAmount * flyProgress * 0.2f);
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
        progressPositionPrev(root, tentacleProgress, 0, -3, 0, 5);
        progressRotationPrev(front_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(back_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(right_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressRotationPrev(left_petal, tentacleProgress, rad(5), 0, 0, 5);
        progressPositionPrev(root, sitProgress, 0, 1, 0, 5);
        float feetUp = Math.max(flyProgress, sitProgress);
        progressPositionPrev(left_foot, feetUp, 0, -1, 0, 5);
        progressPositionPrev(right_foot, feetUp, 0, -1, 0, 5);
        root.rotateX(-flutterPitch * flyProgress * 0.1f);
        body.yRot += Math.toRadians(Mth.wrapDegrees(shootProgress * 360.0f * 0.2f));
        float petalScale = 1.0f + invertTentacle * 0.05f;
        front_petal.setScale(1.0f, petalScale, 1.0f);
        back_petal.setScale(1.0f, petalScale, 1.0f);
        left_petal.setScale(1.0f, petalScale, 1.0f);
        right_petal.setScale(1.0f, petalScale, 1.0f);
        if (entity.isBaby()) {
            pot.setScale(1.0f, 1.0f, 1.0f);
            body.y += 1.5f;
            pot.y += 0.5f;
            body.setShouldScaleChildren(true);
            body.setScale(0.5f, 0.5f, 0.5f);
            left_foot.setScale(0.5f, 0.5f, 0.5f);
            right_foot.setScale(0.5f, 0.5f, 0.5f);
        } else {
            pot.setScale(1.0f, 1.0f, 1.0f);
            body.setScale(1.0f, 1.0f, 1.0f);
            left_foot.setScale(1.0f, 1.0f, 1.0f);
            right_foot.setScale(1.0f, 1.0f, 1.0f);
        }
    }
}
