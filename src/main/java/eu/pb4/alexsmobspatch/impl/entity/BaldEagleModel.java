package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBaldEagle;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelBaldEagle} on the server: the same part tree, flying, perching, tackling
 * and swooping poses, and the head turn.
 */
final class BaldEagleModel extends MobModel<EntityBaldEagle> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, 0, -1.8f, 4, 8, 5, 1, 12)),
            "legL", List.of(MobGeometry.box(-0.5f, 0.2f, -0.5f, 1, 4, 1, 0, 26)),
            "footL", List.of(MobGeometry.box(-1.5f, 0, -1.9f, 3, 2, 4, 5, 25)),
            "legR", List.of(MobGeometry.box(-0.5f, 0.2f, -0.5f, 1, 4, 1, 0, 26)),
            "footR", List.of(MobGeometry.box(-1.5f, 0, -1.9f, 3, 2, 4, 5, 25)),
            "tail", List.of(MobGeometry.box(-1.5f, -1, -1, 3, 7, 1, 24, 1)),
            "head", List.of(MobGeometry.box(-1.5f, -4.4f, -1, 3, 6, 3, 1, 3)),
            "topHead", List.of(MobGeometry.box(-1.5f, -0.5f, -1.5f, 3, 1, 4, 10, 0)),
            "beak1", List.of(MobGeometry.box(-0.5f, -1, -1.94f, 1, 2, 2, 21, 9)),
            "beak2", List.of(MobGeometry.box(-0.5f, 0.01f, -0.4f, 1, 3, 1, 16, 9)),
            "hood_tie", List.of(MobGeometry.box(0, -4, -2, 0, 5, 4, 40, -4)),
            "hood", List.of(MobGeometry.box(-1.5f, -0.5f, -1.5f, 3, 4, 4, 36, 7)),
            "wingR", List.of(MobGeometry.box(-0.5f, -1, -4.5f, 1, 12, 5, 20, 14, true)),
            "feathersR", List.of(MobGeometry.box(0.5f, -1.5f, -3.1f, 0, 16, 2, 52, 10, true)),
            "tipR", List.of(MobGeometry.box(0.5f, -6, -6, 0, 13, 8, 36, 10, true)),
            "wingL", List.of(MobGeometry.box(-0.5f, -1, -4.5f, 1, 12, 5, 20, 14)),
            "feathersL", List.of(MobGeometry.box(-0.5f, -1.5f, -3.1f, 0, 16, 2, 52, 10)),
            "tipL", List.of(MobGeometry.box(-0.5f, -6, -6, 0, 13, 8, 36, 10))
    ));

    final Part root;
    final Part body;
    final Part legL;
    final Part footL;
    final Part legR;
    final Part footR;
    final Part tail;
    final Part head;
    final Part topHead;
    final Part beak1;
    final Part beak2;
    final Part hood_tie;
    final Part hood;
    final Part wingR;
    final Part feathersR;
    final Part tipR;
    final Part wingL;
    final Part feathersL;
    final Part tipL;

    BaldEagleModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -9.3f, -2.0f)
                .rotation(0.8727f, 0.0f, 0.0f));
        this.legL = this.body.add(new Part("legL", -1.4f, 5.5f, -1.15f)
                .rotation(-0.8727f, 0.1745f, 0.0f));
        this.footL = this.legL.add(new Part("footL", 0.0f, 4.2f, 0.5f)
                .rotation(0.0f, 0.1745f, -0.1745f));
        this.legR = this.body.add(new Part("legR", 1.4f, 5.5f, -1.15f)
                .rotation(-0.8727f, -0.1745f, 0.0f));
        this.footR = this.legR.add(new Part("footR", 0.0f, 4.2f, 0.5f)
                .rotation(0.0f, -0.1745f, 0.1745f));
        this.tail = this.body.add(new Part("tail", 0.0f, 8.07f, 1.36f)
                .rotation(0.392f, 0.0f, 0.0f));
        Part headPivot = this.body.add(new Part(null, 0.0f, -0.51f, 0.64f)
                .rotation(-0.576f, 0.0f, 0.0f));
        this.head = headPivot.add(new Part("head", 0.0f, 0.0f, 0.0f));
        this.topHead = this.head.add(new Part("topHead", 0.0f, -4.9f, -0.5f));
        this.beak1 = this.head.add(new Part("beak1", 0.0f, -3.5f, -0.7f)
                .rotation(-0.1745f, 0.0f, 0.0f));
        this.beak2 = this.beak1.add(new Part("beak2", 0.0f, -1.0f, -2.54f));
        this.hood_tie = this.head.add(new Part("hood_tie", 0.0f, -3.65f, 1.85f)
                .rotation(-0.2215f, 0.0f, 0.0f));
        this.hood = this.head.add(new Part("hood", 0.0f, -4.9f, -0.5f));
        this.hood.setScale(1.1f, 1.1f, 1.1f);
        this.wingR = this.body.add(new Part("wingR", -1.9f, 0.0f, 2.0f)
                .rotation(0.576f, 0.1571f, 0.1396f));
        this.feathersR = this.wingR.add(new Part("feathersR", -0.5f, 0.8f, 1.6f));
        this.tipR = this.wingR.add(new Part("tipR", -0.51f, 11.8f, 0.5f)
                .rotation(0.0f, 0.0f, 0.0873f));
        this.wingL = this.body.add(new Part("wingL", 1.9f, 0.0f, 2.0f)
                .rotation(0.576f, -0.1571f, -0.1396f));
        this.feathersL = this.wingL.add(new Part("feathersL", 0.5f, 0.8f, 1.6f));
        this.tipL = this.wingL.add(new Part("tipL", 0.51f, 11.8f, 0.5f)
                .rotation(0.0f, 0.0f, -0.0873f));
        this.init(this.root);
    }

    void setupAnim(EntityBaldEagle entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flapSpeed = 0.4f;
        float flapDegree = 0.2f;
        float walkSpeed = 0.5f;
        float walkDegree = 0.5f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTicks = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTicks;
        float perchProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTicks;
        float tackleProgress = Math.min(entity.prevTackleProgress
                + (entity.tackleProgress - entity.prevTackleProgress) * partialTicks, flyProgress);
        float swoopProgress = Math.min(entity.prevSwoopProgress
                + (entity.swoopProgress - entity.prevSwoopProgress) * partialTicks, flyProgress);
        float flyFeetProgress = Math.max(0, flyProgress - tackleProgress);
        float biteProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTicks;
        float flapAmount = (entity.prevFlapAmount
                + (entity.flapAmount - entity.prevFlapAmount) * partialTicks) * flyProgress * 0.2f
                * (5f - swoopProgress) * 0.2f;
        this.progressRotationPrev(this.body, flyProgress, rad(40), 0, 0, 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.legL, flyFeetProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.legR, flyFeetProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.footL, flyFeetProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.footR, flyFeetProgress, rad(30), 0, 0, 5f);
        this.progressPositionPrev(this.legL, flyFeetProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.legR, flyFeetProgress, 0, -1, 0, 5f);
        this.progressRotationPrev(this.wingR, flyProgress, rad(-120), rad(90), 0, 5f);
        this.progressPositionPrev(this.wingR, flyProgress, -1, 5, 0, 5f);
        this.progressRotationPrev(this.wingL, flyProgress, rad(-120), rad(-90), 0, 5f);
        this.progressPositionPrev(this.wingL, flyProgress, 1, 5, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-30), 0, 0, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0, 0, -1.5f, 5f);
        this.progressPositionPrev(this.body, flyProgress, 0, 4, -1.5f, 5f);
        this.progressRotationPrev(this.body, perchProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.legL, perchProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.legR, perchProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.tail, perchProgress, rad(10), 0, 0, 5f);
        this.progressPositionPrev(this.body, perchProgress, 0, -1, 0, 5f);
        this.progressRotationPrev(this.body, tackleProgress, rad(-20), 0, 0, 5f);
        this.progressPositionPrev(this.body, tackleProgress, 0, -1, 0, 5f);
        this.progressRotationPrev(this.legL, tackleProgress, rad(-60), 0, 0, 5f);
        this.progressRotationPrev(this.legR, tackleProgress, rad(-60), 0, 0, 5f);
        this.progressPositionPrev(this.legL, tackleProgress, 0, -1, 1, 5f);
        this.progressPositionPrev(this.legR, tackleProgress, 0, -1, 1, 5f);
        this.progressRotationPrev(this.wingL, swoopProgress, rad(60), rad(50), 0, 5f);
        this.progressPositionPrev(this.wingL, swoopProgress, -2, -2, 0, 5f);
        this.progressRotationPrev(this.wingR, swoopProgress, rad(60), rad(-50), 0, 5f);
        this.progressPositionPrev(this.wingR, swoopProgress, 2, -2, 0, 5f);
        this.progressRotationPrev(this.head, swoopProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.head, biteProgress, rad(70), 0, 0, 2.5f);
        if (flyProgress > 0) {
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 4, true, ageInTicks, 1);
            this.swing(this.wingL, flapSpeed, flapDegree * 3, true, 0f, 0f, ageInTicks, flapAmount);
            this.swing(this.wingR, flapSpeed, flapDegree * 3, false, 0f, 0f, ageInTicks,
                    flapAmount);
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 4, true, ageInTicks, flapAmount);
        } else {
            float walk = Math.min(limbSwingAmount, 1f);
            this.progressRotationPrev(this.body, walk, rad(15), 0, 0, 1);
            this.progressRotationPrev(this.legL, walk, rad(-15), 0, 0, 1);
            this.progressRotationPrev(this.legR, walk, rad(-15), 0, 0, 1);
            this.progressRotationPrev(this.wingL, walk, rad(-15), 0, 0, 1);
            this.progressRotationPrev(this.wingR, walk, rad(-15), 0, 0, 1);
            this.progressPositionPrev(this.body, walk, 0, 1, 0, 1);
            this.bob(this.body, walkSpeed, walkDegree * 1.3f, true, limbSwing, limbSwingAmount);
            this.walk(this.legL, walkSpeed, walkDegree * 1.85f, false, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.legR, walkSpeed, walkDegree * 1.85f, true, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.footL, walkSpeed, walkDegree * 0.4f, true, 2f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.footR, walkSpeed, walkDegree * 0.4f, false, 2f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.3f, false, 1f, -0.2f, limbSwing,
                    limbSwingAmount);
            this.flap(this.tail, walkSpeed, walkDegree * 0.2f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.flap(this.body, walkSpeed, walkDegree * 0.2f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.walk(this.head, idleSpeed * 0.7f, idleDegree, false, -1f, 0.05f, ageInTicks, 1);
        this.walk(this.tail, idleSpeed * 0.7f, idleDegree, false, 1f, 0.05f, ageInTicks, 1);
        if (!entity.isVehicle()) {
            this.head.rotateY(netHeadYaw / 57.295776f);
            this.head.rotateZ(headPitch / 57.295776f);
        }
        float birdPitch = entity.prevBirdPitch
                + (entity.birdPitch - entity.prevBirdPitch) * partialTicks;
        this.body.rotateX(birdPitch * flyProgress * 0.2f * Mth.DEG_TO_RAD);
    }
}
