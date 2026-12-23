package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMurmurHead;
import net.minecraft.util.Mth;

import java.util.List;

/** Port of the murmur head model, hair physics and anger pose. */
final class MurmurHeadModel extends MobModel<EntityMurmurHead> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "head", List.of(
                    MobGeometry.box(-4.5f, -8.0f, -4.5f, 9.0f, 9.0f, 9.0f, 0.0f, 37, 41, false),
                    MobGeometry.box(-4.5f, -8.0f, -4.5f, 9.0f, 9.0f, 9.0f, 0.2f, 0, 41, false)),
            "backHair", List.of(
                    MobGeometry.box(-5.5f, -2.0f, -1.5f, 11.0f, 20.0f, 3.0f, 49, 0)),
            "leftHair", List.of(
                    MobGeometry.box(-1.0f, -2.0f, -2.5f, 2.0f, 16.0f, 5.0f, 17, 60)),
            "rightHair", List.of(
                    MobGeometry.box(-1.0f, -2.0f, -2.5f, 2.0f, 16.0f, 5.0f, 17, 60, true))));

    private final Part head;
    private final Part backHair;
    private final Part leftHair;
    private final Part rightHair;

    MurmurHeadModel() {
        Part root = new Part(null, 0.0f, 24.0f, 0.0f);
        head = root.add(new Part("head", 0.0f, -1.0f, 0.0f));
        backHair = head.add(new Part("backHair", 0.0f, -5.0f, 5.0f));
        leftHair = head.add(new Part("leftHair", 4.5f, -5.0f, 1.0f));
        rightHair = head.add(new Part("rightHair", -4.5f, -5.0f, 1.0f));
        init(root);
    }

    private void animateHair(float ageInTicks) {
        float idleSpeed = 0.05f;
        float idleDegree = 0.1f;
        this.walk(this.backHair, idleSpeed, idleDegree * 0.5f, false, 0.0f, -0.05f,
                ageInTicks, 1.0f);
        this.flap(this.rightHair, idleSpeed, idleDegree * 0.5f, false, 1.0f, 0.05f,
                ageInTicks, 1.0f);
        this.flap(this.leftHair, idleSpeed, idleDegree * 0.5f, true, 1.0f, 0.05f,
                ageInTicks, 1.0f);
    }

    @Override
    protected void setupAnim(EntityMurmurHead entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float partialTicks = ageInTicks - entity.tickCount;
        float angerProgress = entity.prevAngerProgress
                + (entity.angerProgress - entity.prevAngerProgress) * partialTicks;
        if (ageInTicks > 5.0f) {
            float hairAnimateScale = Math.min(1.0f, (ageInTicks - 5.0f) / 10.0f);
            double d0 = Mth.lerp(partialTicks, entity.prevXHair, entity.xHair)
                    - Mth.lerp(partialTicks, entity.xo, entity.getX());
            double d1 = Mth.lerp(partialTicks, entity.prevYHair, entity.yHair)
                    - Mth.lerp(partialTicks, entity.yo, entity.getY());
            double d2 = Mth.lerp(partialTicks, entity.prevZHair, entity.zHair)
                    - Mth.lerp(partialTicks, entity.zo, entity.getZ());
            float f = entity.yBodyRotO + (entity.yBodyRot - entity.yBodyRotO) * partialTicks;
            double d3 = Mth.sin(f * Mth.DEG_TO_RAD);
            double d4 = -Mth.cos(f * Mth.DEG_TO_RAD);
            float f1 = (float) d1 * 10.0f;
            f1 = Mth.clamp(f1, -6.0f, 32.0f) * hairAnimateScale;
            float f2 = (float) (d0 * d3 + d2 * d4) * 100.0f;
            f2 = Mth.clamp(f2, 0.0f, 150.0f) * hairAnimateScale;
            float f3 = (float) (d0 * d4 - d2 * d3) * 100.0f;
            f3 = Mth.clamp(f3, -20.0f, 20.0f) * hairAnimateScale;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            f1 += Mth.sin(Mth.lerp(partialTicks, entity.amWalkDistO, entity.amWalkDist) * 6.0f)
                    * 32.0f;
            float hairX = rad(6.0f + f2 / 2.0f + f1 - 180.0f);
            float hairY = rad(f3 / 2.0f);
            float hairZ = rad(180.0f - f3 / 2.0f);
            this.backHair.rotateX(-hairX);
            this.backHair.rotateY(-hairY);
            this.backHair.rotateZ(-hairZ);
            this.rightHair.rotateX(-hairX);
            this.rightHair.rotateY(-hairY);
            this.rightHair.rotateZ(-hairZ);
            this.leftHair.rotateX(-hairX);
            this.leftHair.rotateY(-hairY);
            this.leftHair.rotateZ(-hairZ);
        }
        this.animateHair(ageInTicks);
        this.faceTarget(netHeadYaw, headPitch, 1.0f, this.head);
        this.progressRotationPrev(this.backHair, angerProgress, rad(-20.0f), 0.0f, 0.0f, 5.0f);
        this.progressRotationPrev(this.rightHair, angerProgress, rad(-10.0f), 0.0f,
                rad(25.0f), 5.0f);
        this.progressRotationPrev(this.leftHair, angerProgress, rad(-10.0f), 0.0f,
                rad(-25.0f), 5.0f);
    }
}
