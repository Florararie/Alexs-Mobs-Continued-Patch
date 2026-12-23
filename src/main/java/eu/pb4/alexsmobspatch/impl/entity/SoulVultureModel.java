package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySoulVulture;

import java.util.List;

/**
 * The mod's {@code ModelSoulVulture} on the server: the same part tree, flight, tackle and walk
 * poses, and the heart that grows with the stored soul level.
 */
final class SoulVultureModel extends MobModel<EntitySoulVulture> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-3, -6, -9, 6, 6, 10, 0, 15),
                    MobGeometry.box(-3.5f, -6.5f, -9.2f, 7, 6, 7, 26, 25)),
            "leftWing", List.of(
                    MobGeometry.box(-1, -1, -1, 7, 2, 2, 36, 15),
                    MobGeometry.box(-1, 0, 0, 24, 0, 14, 0, 0)),
            "rightWing", List.of(
                    MobGeometry.box(-6, -1, -1, 7, 2, 2, 36, 15, true),
                    MobGeometry.box(-23, 0, 0, 24, 0, 14, 0, 0, true)),
            "heart", List.of(MobGeometry.box(-1, -2, -1, 2, 2, 2, 0, 15)),
            "leftLeg", List.of(MobGeometry.box(-1, -1, -4, 1, 4, 4, 0, 6)),
            "leftFoot", List.of(MobGeometry.box(-2, 0, -2, 3, 2, 3, 0, 0)),
            "rightLeg", List.of(MobGeometry.box(0, -1, -4, 1, 4, 4, 0, 6, true)),
            "rightFoot", List.of(MobGeometry.box(-1, 0, -2, 3, 2, 3, 0, 0, true)),
            "neck", List.of(MobGeometry.box(-1.5f, -1.5f, -7, 3, 3, 8, 17, 39)),
            "head", List.of(
                    MobGeometry.box(-2.5f, -3, -5, 5, 4, 7, 0, 32),
                    MobGeometry.box(-1.5f, -2, -11, 3, 3, 6, 23, 15),
                    MobGeometry.box(-1.5f, 1, -11, 3, 1, 2, 32, 39))
    ));

    final Part body;
    final Part neck;
    final Part heart;
    final Part head;
    final Part leftWing;
    final Part rightWing;
    final Part leftLeg;
    final Part leftFoot;
    final Part rightLeg;
    final Part rightFoot;

    SoulVultureModel() {
        this.body = new Part("body", 0.0f, 19.0f, 4.0f).rotation(-0.3054f, 0.0f, 0.0f);
        this.leftWing = this.body.add(new Part("leftWing", 3.0f, -2.0f, -7.0f)
                .rotation(1.1345f, -1.3265f, 0.3491f));
        this.rightWing = this.body.add(new Part("rightWing", -3.0f, -2.0f, -7.0f)
                .rotation(1.1345f, 1.3265f, -0.3491f));
        this.heart = this.body.add(new Part("heart", 0.0f, 0.0f, -6.0f));
        this.leftLeg = this.body.add(new Part("leftLeg", 3.0f, 0.0f, 0.0f)
                .rotation(0.7418f, 0.0f, 0.0f));
        this.leftFoot = this.leftLeg.add(new Part("leftFoot", 0.0f, 3.0f, -4.0f)
                .rotation(-0.4363f, 0.0f, 0.0f));
        this.rightLeg = this.body.add(new Part("rightLeg", -3.0f, 0.0f, 0.0f)
                .rotation(0.7418f, 0.0f, 0.0f));
        this.rightFoot = this.rightLeg.add(new Part("rightFoot", 0.0f, 3.0f, -4.0f)
                .rotation(-0.4363f, 0.0f, 0.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, -2.5f, -10.0f)
                .rotation(0.48f, 0.0f, 0.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -2.5f, -6.0f)
                .rotation(-0.1745f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntitySoulVulture entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float flapSpeed = 0.4f;
        float flapDegree = 0.2f;
        float walkSpeed = 0.7f;
        float walkDegree = 0.4f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float tackleProgress = entity.prevTackleProgress
                + (entity.tackleProgress - entity.prevTackleProgress) * partialTick;
        this.progressRotationPrev(this.body, flyProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.neck, flyProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(25), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.rightWing, flyProgress, rad(-70), rad(-90), 0, 5f);
        this.progressRotationPrev(this.leftWing, flyProgress, rad(-70), rad(90), 0, 5f);
        this.progressPositionPrev(this.rightWing, flyProgress, 0, -2, -1, 5f);
        this.progressPositionPrev(this.leftWing, flyProgress, 0, -2, -1, 5f);
        this.progressPositionPrev(this.body, flyProgress, 0, 2, 0, 5f);
        this.progressPositionPrev(this.leftLeg, flyProgress, 0, -3, 1, 5f);
        this.progressPositionPrev(this.rightLeg, flyProgress, 0, -3, 1, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0, 3, -2, 5f);
        this.progressRotationPrev(this.body, tackleProgress, -rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.neck, tackleProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.head, tackleProgress, rad(90), 0, 0, 5f);
        this.progressRotationPrev(this.rightLeg, tackleProgress, rad(-100), 0, 0, 5f);
        this.progressRotationPrev(this.leftLeg, tackleProgress, rad(-100), 0, 0, 5f);
        this.progressPositionPrev(this.leftLeg, tackleProgress, 0, 3, -2, 5f);
        this.progressPositionPrev(this.rightLeg, tackleProgress, 0, 3, -2, 5f);
        if (flyProgress > 0) {
            this.walk(this.rightLeg, walkSpeed, walkDegree * 0.4f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.leftLeg, walkSpeed, walkDegree * 0.4f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 8, true, ageInTicks, 1);
            this.walk(this.neck, flapSpeed, flapDegree * 0.5f, false, 0f, 0f, ageInTicks, 1);
            this.walk(this.head, flapSpeed, flapDegree, true, 0f, -0.1f, ageInTicks, 1);
            this.flap(this.rightWing, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, 1);
            this.flap(this.leftWing, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, 1);
        } else {
            this.walk(this.body, walkSpeed, walkDegree * 0.5f, false, 2f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.neck, walkSpeed, walkDegree * 0.4f, true, 1f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.rightWing, walkSpeed, walkDegree * 0.4f, true, 1f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.swing(this.leftWing, walkSpeed, walkDegree * 0.4f, false, 1f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.rightLeg, walkSpeed, walkDegree * 1.85f, false, 0f, 0f, limbSwing,
                    limbSwingAmount);
            this.walk(this.leftLeg, walkSpeed, walkDegree * 1.85f, true, 0f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.walk(this.heart, idleSpeed, idleDegree, false, 2f, 0f, ageInTicks, 1);
        this.bob(this.heart, idleSpeed, idleDegree * 4, false, ageInTicks, 1);
        this.walk(this.neck, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.walk(this.head, idleSpeed, idleDegree, false, -1f, 0.2f, ageInTicks, 1);
        this.faceTarget(netHeadYaw, headPitch, 2, this.neck, this.head);
        float bloatScale = 1.0f + Math.min(1.0f, entity.getSoulLevel() * 0.5f);
        this.heart.setScale(bloatScale, bloatScale, bloatScale);
    }
}
