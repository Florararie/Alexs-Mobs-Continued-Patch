package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCachalotWhale;
import net.minecraft.util.Mth;

import java.util.List;

/** The cachalot whale model, ported from the mod's {@code ModelCachalotWhale}. */
final class CachalotWhaleModel extends MobModel<EntityCachalotWhale> {
    static final MobGeometry GEOMETRY = new MobGeometry(512, 512, MobGeometry.map(
            "body", List.of(MobGeometry.box(-21.0f, -30.0f, -60.0f, 42.0f, 60.0f, 112.0f, 0, 0)),
            "top_fin", List.of(MobGeometry.box(-3.0f, -4.0f, -10.0f, 6.0f, 8.0f, 20.0f, 0, 0)),
            "arm_left", List.of(MobGeometry.box(0.0f, -2.0f, -3.0f, 36.0f, 4.0f, 21.0f, 304, 220)),
            "arm_right", List.of(MobGeometry.box(-36.0f, -2.0f, -3.0f, 36.0f, 4.0f, 21.0f,
                    304, 220, true)),
            "tail1", List.of(MobGeometry.box(-15.0f, -22.0f, 0.0f, 30.0f, 45.0f, 80.0f, 163, 227)),
            "tail2", List.of(MobGeometry.box(-9.0f, -14.0f, 0.0f, 18.0f, 28.0f, 65.0f, 197, 0)),
            "tail3", List.of(MobGeometry.box(-33.0f, -5.0f, -5.0f, 66.0f, 9.0f, 37.0f, 158, 173)),
            "head", List.of(MobGeometry.box(-18.0f, -28.0f, -85.0f, 36.0f, 48.0f, 85.0f, 0, 173)),
            "jaw", List.of(MobGeometry.box(-7.0f, 0.0f, -71.0f, 14.0f, 9.0f, 71.0f, 293, 23)),
            "teeth", List.of(MobGeometry.box(-4.0f, -4.0f, -59.0f, 8.0f, 4.0f, 60.0f, 32, 370))));

    final Part body;
    final Part top_fin;
    final Part arm_left;
    final Part arm_right;
    final Part tail1;
    final Part tail2;
    final Part tail3;
    final Part head;
    final Part jaw;
    final Part teeth;

    CachalotWhaleModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -30.0f, 0.0f));
        top_fin = body.add(new Part("top_fin", 0.0f, -34.0f, 42.0f));
        arm_left = body.add(new Part("arm_left", 21.0f, 26.0f, -38.0f));
        arm_right = body.add(new Part("arm_right", -21.0f, 26.0f, -38.0f));
        tail1 = body.add(new Part("tail1", 0.0f, -1.0f, 52.0f));
        tail2 = tail1.add(new Part("tail2", 0.0f, -1.0f, 80.0f));
        tail3 = tail2.add(new Part("tail3", 0.0f, 2.0f, 56.0f));
        head = body.add(new Part("head", 0.0f, -2.0f, -60.0f));
        jaw = head.add(new Part("jaw", 0.0f, 20.0f, 0.0f));
        teeth = jaw.add(new Part("teeth", 0.0f, 0.0f, -7.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityCachalotWhale entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float partialTicks = ageInTicks - entity.tickCount;
        float renderYaw = (float) entity.getMovementOffsets(0, partialTicks)[0];
        float properPitch = entity.xRotO + (entity.getXRot() - entity.xRotO) * partialTicks;
        float chargeProgress = entity.prevChargingProgress
                + (entity.chargeProgress - entity.prevChargingProgress) * partialTicks;
        float sleepProgress = entity.prevSleepProgress
                + (entity.sleepProgress - entity.prevSleepProgress) * partialTicks;
        float beachedProgress = entity.prevBeachedProgress
                + (entity.beachedProgress - entity.prevBeachedProgress) * partialTicks;
        float grabProgress = entity.prevGrabProgress
                + (entity.grabProgress - entity.prevGrabProgress) * partialTicks;
        float f = Mth.clamp((float) entity.getMovementOffsets(7, partialTicks)[0] - renderYaw,
                -50.0f, 50.0f);
        tail1.rotateY(Mth.clamp((float) entity.getMovementOffsets(15, partialTicks)[0] - renderYaw,
                -50.0f, 50.0f) * 0.017453292F);
        tail2.rotateY(Mth.clamp((float) entity.getMovementOffsets(17, partialTicks)[0] - renderYaw,
                -50.0f, 50.0f) * 0.017453292F);
        body.rotateX(Math.min(properPitch, sleepProgress * -9.0f) * Mth.DEG_TO_RAD);
        body.rotateZ(f * 0.017453292F);
        head.rotateY(Mth.sin((entity.grabTime + partialTicks) * 0.3f) * 0.1f * grabProgress);
        Part[] tailBoxes = new Part[]{tail1, tail2, tail3};
        float swimSpeed = 0.2f;
        float swimDegree = 0.4f;
        float beachedSpeed = 0.05f;
        float beachedIdle = 0.4f;
        progressRotationPrev(jaw, Math.max(chargeProgress, grabProgress * 0.8f), rad(30), 0, 0, 10);
        progressRotationPrev(jaw, beachedProgress, rad(20), rad(5), 0, 10);
        progressRotationPrev(body, beachedProgress, 0, 0, rad(80), 10);
        progressRotationPrev(tail1, beachedProgress, rad(-30), rad(10), 0, 10);
        progressRotationPrev(tail2, beachedProgress, rad(-30), rad(-30), rad(-30), 10);
        progressRotationPrev(tail3, beachedProgress, 0, rad(-10), rad(-60), 10);
        progressRotationPrev(head, beachedProgress, 0, rad(-10), 0, 10);
        progressRotationPrev(arm_right, beachedProgress, 0, 0, rad(-110), 10);
        progressRotationPrev(arm_left, beachedProgress, 0, 0, rad(110), 10);
        progressPositionPrev(tail1, beachedProgress, -2.0f, -1.0f, -10.0f, 10);
        progressPositionPrev(tail2, beachedProgress, 0.0f, -1.0f, -4.0f, 10);
        progressPositionPrev(tail3, beachedProgress, 0.0f, 2.0f, 0.0f, 10);
        progressPositionPrev(body, beachedProgress, 0.0f, 5.0f, 0.0f, 10);
        progressPositionPrev(head, beachedProgress, 0.0f, 0.0f, 3.0f, 10);
        if (beachedProgress > 0) {
            swing(arm_left, beachedSpeed, beachedIdle * 0.2f, true, 1.0f, 0.0f, ageInTicks, 1);
            flap(arm_right, beachedSpeed, beachedIdle * 0.2f, true, 3.0f, 0.06f, ageInTicks, 1);
            walk(jaw, beachedSpeed, beachedIdle * 0.2f, true, 2.0f, 0.06f, ageInTicks, 1);
            walk(tail1, beachedSpeed, beachedIdle * 0.2f, false, 4.0f, 0.06f, ageInTicks, 1);
            walk(tail2, beachedSpeed, beachedIdle * 0.2f, false, 4.0f, 0.06f, ageInTicks, 1);
        } else {
            walk(jaw, swimSpeed * 0.4f, swimDegree * 0.15f, true, 1.0f, -0.01f,
                    ageInTicks, 1);
            flap(arm_left, swimSpeed * 0.4f, swimDegree * 0.5f, true, 2.5f, -0.4f,
                    ageInTicks, 1);
            flap(arm_right, swimSpeed * 0.4f, swimDegree * 0.5f, false, 2.5f, -0.4f,
                    ageInTicks, 1);
            swing(arm_left, swimSpeed, swimDegree * 0.2f, true, 0.0f, 0.0f,
                    limbSwing, limbSwingAmount);
            swing(arm_right, swimSpeed, swimDegree * 0.2f, true, 0.0f, 0.0f,
                    limbSwing, limbSwingAmount);
            flap(arm_left, swimSpeed, swimDegree * 1.4f, true, 2.5f, 0.0f,
                    limbSwing, limbSwingAmount);
            flap(arm_right, swimSpeed, swimDegree * 1.4f, false, 2.5f, 0.0f,
                    limbSwing, limbSwingAmount);
            bob(body, swimSpeed, swimDegree * 20.0f, false, limbSwing, limbSwingAmount);
            chainWave(tailBoxes, swimSpeed, swimDegree * 0.8f, -2.0f, limbSwing, limbSwingAmount);
            walk(head, swimSpeed, swimDegree * 0.1f, false, 2.0f, 0.0f,
                    limbSwing, limbSwingAmount);
            tail1.z -= 4.0f * limbSwingAmount;
            tail2.z -= 2.0f * limbSwingAmount;
        }
    }
}
