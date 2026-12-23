package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySugarGlider;

import java.util.List;

/**
 * The mod's {@code ModelSugarGlider} on the server: the same part tree, gliding, sitting,
 * foraging and walking poses, and the ear flicks.
 */
final class SugarGliderModel extends MobModel<EntitySugarGlider> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -1, -3, 4, 3, 7, 0, 0)),
            "leftArm", List.of(MobGeometry.box(-1, 0, -2, 6, 0, 6, 12, 11)),
            "rightArm", List.of(MobGeometry.box(-5, 0, -2, 6, 0, 6, 12, 11, true)),
            "leftLeg", List.of(MobGeometry.box(-1, 0, -2, 6, 0, 5, 15, 0)),
            "rightLeg", List.of(MobGeometry.box(-5, 0, -2, 6, 0, 5, 15, 0, true)),
            "tail", List.of(MobGeometry.box(-1, -1, 0, 2, 2, 8, 0, 11)),
            "head", List.of(
                    MobGeometry.box(-2.5f, -2, -4, 5, 4, 4, 17, 18),
                    MobGeometry.box(-1.5f, 0, -5, 3, 2, 1, 0, 22)),
            "leftEar", List.of(MobGeometry.box(0, -2, 0, 2, 2, 1, 0, 0)),
            "rightEar", List.of(MobGeometry.box(-2, -2, 0, 2, 2, 1, 0, 0, true))
    ));

    final Part root;
    final Part body;
    final Part leftArm;
    final Part rightArm;
    final Part leftLeg;
    final Part rightLeg;
    final Part tail;
    final Part head;
    final Part leftEar;
    final Part rightEar;

    SugarGliderModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -2.0f, -1.0f));
        this.leftArm = this.body.add(new Part("leftArm", 1.0f, 1.0f, -3.0f)
                .rotation(0.0f, 0.0f, 0.20944f));
        this.rightArm = this.body.add(new Part("rightArm", -1.0f, 1.0f, -3.0f)
                .rotation(0.0f, 0.0f, -0.20944f));
        this.leftLeg = this.body.add(new Part("leftLeg", 1.0f, 1.0f, 3.0f)
                .rotation(0.0f, 0.0f, 0.20944f));
        this.rightLeg = this.body.add(new Part("rightLeg", -1.0f, 1.0f, 3.0f)
                .rotation(0.0f, 0.0f, -0.20944f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 4.0f));
        this.head = this.body.add(new Part("head", 0.0f, 0.0f, -3.0f));
        this.leftEar = this.head.add(new Part("leftEar", 2.2f, -1.6f, -2.9f)
                .rotation(0.0f, -0.6109f, 0.0f));
        this.rightEar = this.head.add(new Part("rightEar", -2.2f, -1.6f, -2.9f)
                .rotation(0.0f, 0.6109f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntitySugarGlider entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.1f;
        float idleDegree = 0.25f;
        float walkSpeed = 0.9f;
        float walkDegree = 0.5f;
        float glideSpeed = 1.3f;
        float glideDegree = 0.6f;
        float partialTick = ageInTicks - entity.tickCount;
        float glideProgress = entity.prevGlideProgress
                + (entity.glideProgress - entity.prevGlideProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float forageProgress = entity.forageProgress
                + (entity.forageProgress - entity.prevForageProgress) * partialTick;
        float glideSwingAmount = glideProgress * 0.2f;
        float walkSwingAmount = (1.0f - glideSwingAmount) * limbSwingAmount;
        this.progressRotationPrev(this.body, glideProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.tail, glideProgress, rad(12), 0, 0, 5f);
        this.progressRotationPrev(this.head, glideProgress, rad(12), 0, 0, 5f);
        this.progressRotationPrev(this.leftArm, glideProgress, 0, 0, rad(-20), 5f);
        this.progressRotationPrev(this.leftLeg, glideProgress, 0, 0, rad(-20), 5f);
        this.progressRotationPrev(this.rightArm, glideProgress, 0, 0, rad(20), 5f);
        this.progressRotationPrev(this.rightLeg, glideProgress, 0, 0, rad(20), 5f);
        this.progressPositionPrev(this.body, glideProgress, 0, -2, 2, 5f);
        this.progressPositionPrev(this.leftArm, glideProgress, 2, 0, 0, 5f);
        this.progressPositionPrev(this.rightArm, glideProgress, -2, 0, 0, 5f);
        this.progressPositionPrev(this.leftLeg, glideProgress, 2, 0, 0, 5f);
        this.progressPositionPrev(this.rightLeg, glideProgress, -2, 0, 0, 5f);
        this.progressRotationPrev(this.head, forageProgress, rad(35), 0, 0, 5f);
        this.progressRotationPrev(this.tail, forageProgress, rad(10), 0, 0, 5f);
        this.progressPositionPrev(this.head, forageProgress, 0, -1, 1, 5f);
        this.progressRotationPrev(this.body, sitProgress, rad(-170), 0, 0, 5f);
        this.progressRotationPrev(this.tail, sitProgress, rad(-50), 0, 0, 5f);
        this.progressRotationPrev(this.head, sitProgress, rad(150), 0, 0, 5f);
        this.progressRotationPrev(this.leftArm, sitProgress, 0, 0, rad(20), 5f);
        this.progressRotationPrev(this.leftLeg, sitProgress, 0, 0, rad(20), 5f);
        this.progressRotationPrev(this.rightArm, sitProgress, 0, 0, rad(-20), 5f);
        this.progressRotationPrev(this.rightLeg, sitProgress, 0, 0, rad(-20), 5f);
        this.progressPositionPrev(this.body, sitProgress, 0, 1, 1, 5f);
        this.progressPositionPrev(this.head, sitProgress, 0, 2, -2, 5f);
        this.flap(this.rightEar, idleSpeed, idleDegree, false, 0f, -0.05f, ageInTicks, 1);
        this.flap(this.leftEar, idleSpeed, idleDegree, true, 0f, -0.05f, ageInTicks, 1);
        this.swing(this.leftArm, walkSpeed, walkDegree, false, 1.5f, -0.2f, limbSwing,
                walkSwingAmount);
        this.swing(this.leftLeg, walkSpeed, walkDegree, true, 1.5f, -0.2f, limbSwing,
                walkSwingAmount);
        this.swing(this.rightArm, walkSpeed, walkDegree, false, 1.5f, -0.2f, limbSwing,
                walkSwingAmount);
        this.swing(this.rightLeg, walkSpeed, walkDegree, true, 1.5f, -0.2f, limbSwing,
                walkSwingAmount);
        this.swing(this.tail, walkSpeed, walkDegree, true, 0f, 0f, limbSwing, walkSwingAmount);
        this.bob(this.head, walkSpeed * 0.5f, walkDegree, true, limbSwing, walkSwingAmount);
        this.flap(this.leftArm, glideSpeed, glideDegree * 0.1f, true, 0f, -0.05f, ageInTicks,
                glideSwingAmount);
        this.flap(this.leftLeg, glideSpeed, glideDegree * 0.1f, true, 0f, -0.05f, ageInTicks,
                glideSwingAmount);
        this.flap(this.rightArm, glideSpeed, glideDegree * 0.1f, false, 0f, 0.05f, ageInTicks,
                glideSwingAmount);
        this.flap(this.rightLeg, glideSpeed, glideDegree * 0.1f, false, 0f, 0.05f, ageInTicks,
                glideSwingAmount);
        this.swing(this.head, glideSpeed * 0.2f, glideDegree * 0.4f, false, 0f, 0f, ageInTicks,
                glideSwingAmount);
        this.swing(this.body, glideSpeed * 0.2f, glideDegree * 0.4f, true, 1f, 0f, ageInTicks,
                glideSwingAmount);
        this.swing(this.tail, glideSpeed * 0.2f, glideDegree, true, -1f, 0f, ageInTicks,
                glideSwingAmount);
        this.bob(this.head, 1f, 0.6f, false, ageInTicks, forageProgress * 0.2f);
        this.swing(this.head, 0.5f, 0.6f, true, -1f, 0f, ageInTicks, forageProgress * 0.2f);
        if (forageProgress == 0) {
            this.faceTarget(netHeadYaw, headPitch, 1.2f, this.head);
        }
    }
}
