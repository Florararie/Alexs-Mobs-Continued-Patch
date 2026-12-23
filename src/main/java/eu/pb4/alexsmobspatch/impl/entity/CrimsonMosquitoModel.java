package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrimsonMosquito;

import java.util.List;

/**
 * The mod's {@code ModelCrimsonMosquito} on the server: the same part tree, flying and landed
 * poses, wing flaps, mouth scale, the riding pose and the blood-filled tail.
 */
final class CrimsonMosquitoModel extends MobModel<EntityCrimsonMosquito> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3, -3.5f, -3.75f, 6, 6, 6, 31, 65)),
            "wingL", List.of(MobGeometry.box(0, 0, -1, 18, 0, 5, 37, 59)),
            "wingR", List.of(MobGeometry.box(-18, 0, -1, 18, 0, 5, 37, 53)),
            "legL1", List.of(MobGeometry.box(0, -8, 0, 18, 15, 0, 0, 51)),
            "legL2", List.of(MobGeometry.box(0, -8, 0, 18, 15, 0, 37, 16)),
            "legL3", List.of(MobGeometry.box(0, -8, 0, 18, 15, 0, 37, 0)),
            "legR1", List.of(MobGeometry.box(-18, -8, 0, 18, 15, 0, 37, 37)),
            "legR2", List.of(MobGeometry.box(-18, -8, 0, 18, 15, 0, 0, 35)),
            "legR3", List.of(MobGeometry.box(-18, -8, 0, 18, 15, 0, 0, 19)),
            "tail", List.of(MobGeometry.box(-2, -1.4f, 0, 4, 4, 16, 48, 83)),
            "head", List.of(MobGeometry.box(-2, -2, -4, 4, 4, 4, 56, 65)),
            "antennaL", List.of(MobGeometry.box(0, -8, 0, 0, 8, 2, 5, 0)),
            "antennaR", List.of(MobGeometry.box(0, -8, 0, 0, 8, 2, 0, 0)),
            "mouth", List.of(MobGeometry.box(-0.5f, 0, -1, 1, 8, 1, 23, 0))
    ));

    final Part root;
    final Part body;
    final Part wingL;
    final Part wingR;
    final Part legL1;
    final Part legL2;
    final Part legL3;
    final Part legR1;
    final Part legR2;
    final Part legR3;
    final Part tail;
    final Part head;
    final Part antennaL;
    final Part antennaR;
    final Part mouth;

    CrimsonMosquitoModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -9.5f, -0.25f));
        this.wingL = this.body.add(new Part("wingL", 2.7f, -3.2f, -0.75f));
        this.wingR = this.body.add(new Part("wingR", -2.7f, -3.2f, -0.75f));
        Part legsL = this.body.add(new Part(null, 3.0f, 2.5f, -2.75f));
        this.legL1 = legsL.add(new Part("legL1", 0.0f, 0.0f, 0.0f)
                .rotation(0.0f, 0.5236f, 0.0f));
        this.legL2 = legsL.add(new Part("legL2", 0.0f, 0.0f, 0.4f));
        this.legL3 = legsL.add(new Part("legL3", 0.0f, 0.0f, 0.9f)
                .rotation(0.0f, -0.8727f, 0.0f));
        Part legsR = this.body.add(new Part(null, -3.0f, 2.5f, -2.75f));
        this.legR1 = legsR.add(new Part("legR1", 0.0f, 0.0f, 0.0f)
                .rotation(0.0f, -0.5236f, 0.0f));
        this.legR2 = legsR.add(new Part("legR2", 0.0f, 0.0f, 0.4f));
        this.legR3 = legsR.add(new Part("legR3", 0.0f, 0.0f, 0.9f)
                .rotation(0.0f, 0.8727f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.5f, 2.25f));
        this.head = this.body.add(new Part("head", 0.0f, 0.5f, -3.75f));
        this.antennaL = this.head.add(new Part("antennaL", 1.0f, -0.1f, -4.0f)
                .rotation(1.2217f, -0.48f, 0.0436f));
        this.antennaR = this.head.add(new Part("antennaR", -1.0f, -0.1f, -4.0f)
                .rotation(1.2217f, 0.48f, -0.0436f));
        this.mouth = this.head.add(new Part("mouth", 0.0f, 2.0f, -3.5f)
                .rotation(-1.0036f, 0.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityCrimsonMosquito entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flySpeed = 0.5f;
        float flyDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float shootProgress = entity.prevShootProgress
                + (entity.shootProgress - entity.prevShootProgress) * partialTick;
        this.walk(this.antennaR, flySpeed, flyDegree * 0.15f, false, 0, 0.1f, ageInTicks, 1);
        this.walk(this.antennaL, flySpeed, flyDegree * 0.15f, false, 0, 0.1f, ageInTicks, 1);
        boolean flappingWings = flyProgress > 0 || entity.randomWingFlapTick > 0;
        this.progressRotationPrev(this.head, shootProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.mouth, shootProgress, rad(-20), 0, 0, 5f);
        if (entity.isPassenger()) {
            this.progressRotationPrev(this.body, 5f, rad(-90), rad(180), 0, 5f);
            this.progressRotationPrev(this.head, 5f, rad(40), 0, 0, 5f);
            this.progressRotationPrev(this.mouth, 5f, rad(10), 0, 0, 5f);
            float legRot = 50;
            this.progressRotationPrev(this.legR1, 5f, 0, 0, rad(-legRot), 5f);
            this.progressRotationPrev(this.legR2, 5f, 0, 0, rad(-legRot), 5f);
            this.progressRotationPrev(this.legR3, 5f, 0, 0, rad(-legRot), 5f);
            this.progressRotationPrev(this.legL1, 5f, 0, 0, rad(legRot), 5f);
            this.progressRotationPrev(this.legL2, 5f, 0, 0, rad(legRot), 5f);
            this.progressRotationPrev(this.legL3, 5f, 0, 0, rad(legRot), 5f);
            this.mouth.setScale(1f, (float) (0.85f + Math.sin(ageInTicks) * 0.15f), 1f);
        } else {
            this.mouth.setScale(1f, 1f, 1f);
        }
        if (shootProgress > 0) {
            this.mouth.setScale(1f + shootProgress * 0.1f, 1f - shootProgress * 0.1f,
                    1f + shootProgress * 0.1f);
        }
        if (flappingWings) {
            this.flap(this.wingL, flySpeed * 3.3f, flyDegree, true, 0, 0.2f, ageInTicks, 1);
            this.flap(this.wingR, flySpeed * 3.3f, flyDegree, false, 0, 0.2f, ageInTicks, 1);
        } else {
            this.wingR.xRot = rad(30);
            this.wingR.yRot = rad(70);
            this.wingL.xRot = rad(30);
            this.wingL.yRot = rad(-70);
        }
        if (flyProgress > 0) {
            this.progressPositionPrev(this.body, flyProgress, 0, -10f, 0f, 5f);
            this.progressRotationPrev(this.legL1, flyProgress, 0, rad(-30), rad(60), 5f);
            this.progressRotationPrev(this.legR1, flyProgress, 0, rad(30), rad(-60), 5f);
            this.progressRotationPrev(this.legL2, flyProgress, 0, rad(-20), rad(60), 5f);
            this.progressRotationPrev(this.legR2, flyProgress, 0, rad(20), rad(-60), 5f);
            this.progressRotationPrev(this.legL3, flyProgress, 0, rad(-5), rad(60), 5f);
            this.progressRotationPrev(this.legR3, flyProgress, 0, rad(5), rad(-60), 5f);
            this.bob(this.body, flySpeed * 0.5f, flyDegree * 5, false, ageInTicks, 1);
            this.flap(this.legL1, flySpeed, flyDegree * 0.5f, true, 1, 0.1f, ageInTicks, 1);
            this.flap(this.legR1, flySpeed, flyDegree * 0.5f, false, 1, 0.1f, ageInTicks, 1);
            this.flap(this.legL2, flySpeed, flyDegree * 0.5f, true, 2, 0.1f, ageInTicks, 1);
            this.flap(this.legR2, flySpeed, flyDegree * 0.5f, false, 2, 0.1f, ageInTicks, 1);
            this.flap(this.legL3, flySpeed, flyDegree * 0.5f, true, 2, 0.1f, ageInTicks, 1);
            this.flap(this.legR3, flySpeed, flyDegree * 0.5f, false, 2, 0.1f, ageInTicks, 1);
            this.walk(this.tail, flySpeed, flyDegree * 0.15f, false, 0, -0.1f, ageInTicks, 1);
        }
        float bloatScale = 1f + entity.getBloodLevel() * 0.1f;
        this.tail.xRot -= entity.getBloodLevel() * 0.05f;
        this.tail.setScale(bloatScale, bloatScale, bloatScale);
    }
}
