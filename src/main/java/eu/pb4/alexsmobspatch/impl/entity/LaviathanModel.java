package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLaviathan;
import net.minecraft.util.Mth;

import java.util.List;

/** The laviathan model, ported from the mod's {@code ModelLaviathan}. */
final class LaviathanModel extends MobModel<EntityLaviathan> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-20.0f, -27.0f, -31.0f, 40.0f, 27.0f, 64.0f, 0, 0)),
            "left_arm", List.of(
                    MobGeometry.box(0.0f, -2.0f, -3.0f, 21.0f, 4.0f, 13.0f, 150, 151),
                    MobGeometry.box(13.0f, -1.9f, 1.0f, 10.0f, 0.0f, 14.0f, 0, 49)),
            "right_arm", List.of(
                    MobGeometry.box(-21.0f, -2.0f, -3.0f, 21.0f, 4.0f, 13.0f, 150, 151, true),
                    MobGeometry.box(-23.0f, -1.9f, 1.0f, 10.0f, 0.0f, 14.0f, 0, 49, true)),
            "left_leg", List.of(
                    MobGeometry.box(0.0f, -2.0f, -5.0f, 25.0f, 4.0f, 17.0f, 65, 151),
                    MobGeometry.box(23.0f, -1.9f, -4.0f, 4.0f, 0.0f, 18.0f, 0, 30)),
            "right_leg", List.of(
                    MobGeometry.box(-25.0f, -2.0f, -5.0f, 25.0f, 4.0f, 17.0f, 65, 151, true),
                    MobGeometry.box(-27.0f, -1.9f, -4.0f, 4.0f, 0.0f, 18.0f, 0, 30, true)),
            "tail", List.of(MobGeometry.box(-7.0f, -4.0f, 0.0f, 14.0f, 9.0f, 49.0f, 92, 92)),
            "neck", List.of(
                    MobGeometry.box(-7.0f, -5.0f, -35.0f, 14.0f, 11.0f, 36.0f, 0, 138),
                    MobGeometry.box(-1.0f, -7.0f, -34.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -7.0f, -25.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -7.0f, -16.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -7.0f, -7.0f, 2.0f, 2.0f, 6.0f, 0, 0)),
            "neck2", List.of(
                    MobGeometry.box(-5.0f, -4.0f, -39.0f, 10.0f, 9.0f, 39.0f, 145, 0),
                    MobGeometry.box(-1.0f, -6.0f, -35.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -6.0f, -26.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -6.0f, -17.0f, 2.0f, 2.0f, 6.0f, 0, 0),
                    MobGeometry.box(-1.0f, -6.0f, -8.0f, 2.0f, 2.0f, 6.0f, 0, 0)),
            "head", List.of(
                    MobGeometry.box(-6.0f, -5.0f, -16.0f, 12.0f, 12.0f, 17.0f, 0, 0),
                    MobGeometry.box(1.0f, -10.0f, -14.0f, 3.0f, 5.0f, 3.0f, 0, 49),
                    MobGeometry.box(-3.0f, -7.0f, -8.0f, 2.0f, 2.0f, 2.0f, 0, 41),
                    MobGeometry.box(0.0f, -8.0f, -4.0f, 2.0f, 3.0f, 2.0f, 27, 30)),
            "bottom_jaw", List.of(
                    MobGeometry.box(-4.0f, 0.0f, -9.0f, 8.0f, 3.0f, 9.0f, 27, 30),
                    MobGeometry.box(-3.5f, -2.0f, -9.0f, 7.0f, 2.0f, 9.0f, 0, 92)),
            "top_jaw", List.of(
                    MobGeometry.box(-3.0f, -4.0f, -9.0f, 6.0f, 4.0f, 9.0f, 103, 92),
                    MobGeometry.box(-3.0f, 0.0f, -9.0f, 6.0f, 2.0f, 9.0f, 0, 104),
                    MobGeometry.box(-2.0f, -4.0f, -11.0f, 4.0f, 8.0f, 2.0f, 0, 30)),
            "shell", List.of(MobGeometry.box(-16.0f, -7.0f, -19.0f, 32.0f, 7.0f, 38.0f, 0, 92)),
            "vent1", List.of(MobGeometry.box(-2.5f, -10.0f, -2.5f, 5.0f, 10.0f, 5.0f, 224, 65)),
            "vent2", List.of(MobGeometry.box(-2.0f, -7.0f, -2.0f, 4.0f, 7.0f, 4.0f, 216, 104)),
            "vent3", List.of(MobGeometry.box(-2.5f, -14.0f, -2.5f, 5.0f, 14.0f, 5.0f, 182, 103)),
            "vent4", List.of(MobGeometry.box(-3.0f, -13.0f, -3.0f, 6.0f, 13.0f, 6.0f, 226, 124))));

    final Part body;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;
    final Part tail;
    final Part neck;
    final Part neck2;
    final Part head;
    final Part bottomJaw;
    final Part topJaw;
    final Part shell;
    final Part vent1;
    final Part vent2;
    final Part vent3;
    final Part vent4;

    LaviathanModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, 0.0f, 0.0f));
        leftArm = body.add(new Part("left_arm", 20.0f, -9.0f, -28.0f));
        rightArm = body.add(new Part("right_arm", -20.0f, -9.0f, -28.0f));
        leftLeg = body.add(new Part("left_leg", 20.0f, -8.0f, 21.0f));
        rightLeg = body.add(new Part("right_leg", -20.0f, -8.0f, 21.0f));
        tail = body.add(new Part("tail", 0.0f, -20.0f, 33.0f));
        neck = body.add(new Part("neck", 0.0f, -19.0f, -32.0f));
        neck2 = neck.add(new Part("neck2", 0.0f, 0.0f, -35.0f));
        head = neck2.add(new Part("head", 0.0f, -1.0f, -40.0f));
        bottomJaw = head.add(new Part("bottom_jaw", 0.0f, 2.0f, -16.0f));
        topJaw = head.add(new Part("top_jaw", 0.0f, 2.0f, -16.0f));
        shell = body.add(new Part("shell", 0.0f, -27.0f, 1.0f));
        vent1 = body.add(new Part("vent1", 10.5f, -27.0f, -26.5f));
        vent2 = body.add(new Part("vent2", 7.0f, -27.0f, 27.0f));
        vent3 = body.add(new Part("vent3", -6.5f, -27.0f, 24.5f));
        vent4 = body.add(new Part("vent4", -6.0f, -27.0f, -23.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityLaviathan entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float rawHeadHeight = entity.getHeadHeight() / 3.0f;
        float clampedNeckRot = Mth.clamp(-rawHeadHeight, -1.0f, 1.0f);
        float headStillProgress = 1.0f - Math.abs(clampedNeckRot);
        float swimProgress = entity.swimProgress;
        float onLandProgress = Math.max(0.0f, 5.0f - swimProgress);
        float biteProgress = entity.biteProgress;
        neck.rotateX(clampedNeckRot);
        neck.z += Math.abs(clampedNeckRot) * 2.0f;
        neck2.rotateX(-clampedNeckRot * 0.4f);
        neck2.z += Math.abs(clampedNeckRot) * 2.0f;
        head.rotateX(-clampedNeckRot * 0.6f);
        head.z += Math.abs(clampedNeckRot) * 2.0f;
        float headYaw = entity.getHeadYaw(1.0f);
        neck.y -= Mth.clamp(Math.abs(headYaw) / 50.0f, 0.0f, 1.0f);
        neck.rotateY((float) Math.toRadians(headYaw * 0.65f));
        neck2.rotateY((float) Math.toRadians(headYaw * 0.6f));
        head.rotateY((float) Math.toRadians(headYaw * 0.45f));
        progressRotationPrev(rightLeg, onLandProgress, 0.0f, 0.0f, rad(-15), 5.0f);
        progressRotationPrev(leftLeg, onLandProgress, 0.0f, 0.0f, rad(15), 5.0f);
        progressRotationPrev(rightArm, onLandProgress, 0.0f, 0.0f, rad(-20), 5.0f);
        progressRotationPrev(leftArm, onLandProgress, 0.0f, 0.0f, rad(20), 5.0f);
        progressRotationPrev(head, biteProgress, rad(-10), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(topJaw, biteProgress, rad(-20), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(bottomJaw, biteProgress, rad(40), 0.0f, 0.0f, 5.0f);
        progressRotationPrev(neck, biteProgress, rad(10), 0.0f, 0.0f, 5.0f);
        progressPositionPrev(bottomJaw, biteProgress, 0.0f, 2.0f, -1.0f, 5.0f);
        progressPositionPrev(neck, biteProgress, 0.0f, 0.0f, 2.0f, 5.0f);
        float idleSpeed = 0.04f;
        float idleDegree = 0.3f;
        float walkSpeed = 0.9f;
        if (entity.swimProgress >= 5.0f) {
            walkSpeed = 0.3f;
        }
        float walkDegree = 0.5f + swimProgress * 0.05f;
        Part[] neckBoxes = new Part[]{neck, neck2, head};
        chainWave(neckBoxes, idleSpeed, idleDegree * 0.2f, 9.0, ageInTicks, 1.0f);
        walk(tail, idleSpeed, idleDegree * 0.4f, false, 1.3f, -0.2f, ageInTicks, 1.0f);
        walk(bottomJaw, idleSpeed * 2.0f, idleDegree * 0.4f, false, 1.0f, 0.1f, ageInTicks,
                1.0f);
        swing(leftLeg, walkSpeed, walkDegree, true, 2.0f, 0.2f, limbSwing,
                limbSwingAmount * onLandProgress * 0.2f);
        swing(rightLeg, walkSpeed, walkDegree, false, 2.0f, 0.2f, limbSwing,
                limbSwingAmount * onLandProgress * 0.2f);
        swing(leftArm, walkSpeed, walkDegree, false, 2.0f, -0.25f, limbSwing,
                limbSwingAmount * onLandProgress * 0.2f);
        swing(rightArm, walkSpeed, walkDegree, true, 2.0f, -0.25f, limbSwing,
                limbSwingAmount * onLandProgress * 0.2f);
        bob(body, -walkSpeed * 0.5f, walkDegree * 3.0f, true, limbSwing, limbSwingAmount);
        chainSwing(neckBoxes, walkSpeed, walkDegree * 0.3f, -21.0, limbSwing,
                limbSwingAmount * swimProgress * 0.2f * headStillProgress);
        swing(tail, walkSpeed, walkDegree * 0.5f, false, -3.0f, 0.0f, limbSwing,
                limbSwingAmount * swimProgress * 0.2f);
        flap(leftLeg, walkSpeed, walkDegree, true, 2.0f, 0.2f, limbSwing,
                limbSwingAmount * swimProgress * 0.2f);
        flap(rightLeg, walkSpeed, walkDegree, false, 2.0f, 0.2f, limbSwing,
                limbSwingAmount * swimProgress * 0.2f);
        flap(leftArm, walkSpeed, walkDegree, false, 2.0f, -0.25f, limbSwing,
                limbSwingAmount * swimProgress * 0.2f);
        flap(rightArm, walkSpeed, walkDegree, true, 2.0f, -0.25f, limbSwing,
                limbSwingAmount * swimProgress * 0.2f);
        flap(leftLeg, idleSpeed, idleDegree, false, 1.0f, 0.2f, ageInTicks,
                swimProgress * 0.2f);
        flap(rightLeg, idleSpeed, idleDegree, true, 1.0f, 0.2f, ageInTicks,
                swimProgress * 0.2f);
        flap(leftArm, idleSpeed, idleDegree, false, 1.0f, 0.2f, ageInTicks,
                swimProgress * 0.2f);
        flap(rightArm, idleSpeed, idleDegree, true, 1.0f, 0.2f, ageInTicks,
                swimProgress * 0.2f);
        tail.z -= limbSwingAmount * swimProgress * 0.2f;
    }
}
