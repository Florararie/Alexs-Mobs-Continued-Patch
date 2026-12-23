package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMudskipper;

import java.util.List;

/**
 * The mod's {@code ModelMudskipper} on the server: the same part tree, the blinking eyes, the
 * display, swimming, sitting and mud poses and the walk.
 */
final class MudskipperModel extends MobModel<EntityMudskipper> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "head", List.of(MobGeometry.box(-3.5f, -3, -4, 7, 5, 6, 0, 15)),
            "eyes", List.of(MobGeometry.box(-2.5f, -2, -1.5f, 5, 2, 3, 19, 0)),
            "tail", List.of(
                    MobGeometry.box(-2, -2, -1, 4, 4, 10, 0, 0),
                    MobGeometry.box(0, -4, 4, 0, 2, 6, 23, 9)),
            "dorsalFin", List.of(MobGeometry.box(0, -5, -1, 0, 5, 7, 0, 27)),
            "tailFin", List.of(MobGeometry.box(0, -3, -1, 0, 6, 7, 20, 20)),
            "leftFin", List.of(MobGeometry.box(0, 0, 0, 3, 0, 3, 28, 18)),
            "rightFin", List.of(MobGeometry.box(-3, 0, 0, 3, 0, 3, 28, 18, true))
    ));

    final Part head;
    final Part eyes;
    final Part tail;
    final Part dorsalFin;
    final Part tailFin;
    final Part leftFin;
    final Part rightFin;

    MudskipperModel() {
        this.head = new Part("head", 0.0f, 22.0f, -5.0f);
        this.eyes = this.head.add(new Part("eyes", 0.0f, -3.0f, -1.5f));
        this.tail = this.head.add(new Part("tail", 0.0f, 0.0f, 3.0f));
        this.dorsalFin = this.tail.add(new Part("dorsalFin", 0.0f, -2.0f, -2.0f));
        this.tailFin = this.tail.add(new Part("tailFin", 0.0f, 0.0f, 9.0f));
        this.leftFin = this.tail.add(new Part("leftFin", 2.0f, 2.0f, -1.0f));
        this.rightFin = this.tail.add(new Part("rightFin", -2.0f, 2.0f, -1.0f));
        this.init(this.head);
    }

    void setupAnim(EntityMudskipper entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float blinkAmount = Math.max(0f, ((float) Math.sin(ageInTicks * 0.1f) - 0.5f) * 2f);
        float partialTick = ageInTicks - entity.tickCount;
        float displayProgress = entity.prevDisplayProgress
                + (entity.displayProgress - entity.prevDisplayProgress) * partialTick;
        float swimProgress = entity.prevSwimProgress
                + (entity.swimProgress - entity.prevSwimProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        float mudProgress = entity.prevMudProgress
                + (entity.mudProgress - entity.prevMudProgress) * partialTick;
        float walkSpeed = 1f;
        float walkDegree = 0.7f;
        float swimSpeed = 0.4f;
        float swimDegree = 0.5f;
        float displaySpeed = 0.3f;
        float displayDegree = 0.4f;
        // so the model does not sink in mud
        this.progressPositionPrev(this.head, mudProgress, 0, -2f, 0f, 1f);
        this.progressPositionPrev(this.eyes, blinkAmount, 0f, 1.5f, 0f, 1f);
        this.progressPositionPrev(this.dorsalFin, 5f - displayProgress, 0f, 2f, 0f, 5f);
        this.progressRotationPrev(this.head, displayProgress, rad(-10), 0f, 0f, 5f);
        this.progressRotationPrev(this.tail, displayProgress, rad(20), 0f, 0f, 5f);
        this.progressRotationPrev(this.dorsalFin, displayProgress, rad(-10), 0f, 0f, 5f);
        this.progressRotationPrev(this.rightFin, displayProgress, rad(-10), 0f, 0f, 5f);
        this.progressRotationPrev(this.leftFin, displayProgress, rad(-10), 0f, 0f, 5f);
        this.progressRotationPrev(this.tailFin, displayProgress, rad(10), 0f, 0f, 5f);
        this.progressPositionPrev(this.head, displayProgress, 0f, -0.5f, 0f, 5f);
        this.progressPositionPrev(this.rightFin, displayProgress, 0f, -0.5f, 0f, 5f);
        this.progressPositionPrev(this.leftFin, displayProgress, 0f, -0.5f, 0f, 5f);
        this.progressRotationPrev(this.head, sitProgress, 0f, rad(-10), 0f, 5f);
        this.progressRotationPrev(this.tail, sitProgress, 0f, rad(30), 0f, 5f);
        this.progressRotationPrev(this.tailFin, sitProgress, 0f, rad(10), 0f, 5f);
        this.progressRotationPrev(this.leftFin, sitProgress, 0f, rad(-20), 0f, 5f);
        this.progressRotationPrev(this.rightFin, sitProgress, 0f, rad(-20), 0f, 5f);
        this.progressPositionPrev(this.rightFin, sitProgress, 0.5f, 0f, 0f, 5f);
        this.progressPositionPrev(this.leftFin, sitProgress, 0f, 0f, 1f, 5f);
        float walkSwingAmount = limbSwingAmount * (1f - 0.2f * swimProgress);
        float swimSwingAmount = limbSwingAmount * 0.2f * swimProgress;
        this.swing(this.head, swimSpeed, 0.4f * swimDegree, true, 1f, 0f,
                limbSwing, swimSwingAmount);
        this.swing(this.tail, swimSpeed, swimDegree, false, 0, 0f, limbSwing, swimSwingAmount);
        this.swing(this.tailFin, swimSpeed, swimDegree, false, -1f, 0f,
                limbSwing, swimSwingAmount);
        this.flap(this.rightFin, swimSpeed, swimDegree, false, 2f, 0.1f,
                limbSwing, swimSwingAmount);
        this.flap(this.leftFin, swimSpeed, swimDegree, true, 2f, 0.1f,
                limbSwing, swimSwingAmount);
        this.bob(this.head, swimSpeed, swimDegree, false, limbSwing, swimSwingAmount);
        this.swing(this.head, displaySpeed, displayDegree * 0.3f, false, 0f, 0f, ageInTicks,
                displayProgress * 0.2f);
        this.swing(this.tail, displaySpeed, displayDegree, true, 0, 0f, ageInTicks,
                displayProgress * 0.2f);
        this.swing(this.tailFin, displaySpeed, displayDegree, true, 0, 0f, ageInTicks,
                displayProgress * 0.2f);
        this.flap(this.dorsalFin, displaySpeed, displayDegree, true, 0, 0f, ageInTicks,
                displayProgress * 0.2f);
        float f = walkSpeed;
        float f1 = walkDegree * 0.15f;
        float headUp = 1.6f * Math.min(0, (float) (Math.sin(limbSwing * f)
                * (double) walkSwingAmount * (double) f1 * 9D - (walkSwingAmount * f1 * 9D)));
        this.head.y += headUp;
        this.head.z += (float) (Math.sin(limbSwing * f - 1.5f) * (double) walkSwingAmount
                * (double) f1 * 9D - (walkSwingAmount * f1 * 9D));
        this.rightFin.y += headUp;
        this.leftFin.y += headUp;
        this.walk(this.tail, walkSpeed, walkDegree * 0.5f, true, 1f, 0.04f,
                limbSwing, walkSwingAmount);
        this.walk(this.tailFin, walkSpeed, walkDegree * 0.65f, false, 2f, -0.04f,
                limbSwing, walkSwingAmount);
        this.walk(this.head, walkSpeed, walkDegree * 0.5f, false, 0f, 0.04f,
                limbSwing, walkSwingAmount);
        this.flap(this.rightFin, walkSpeed, walkDegree, true, 3f, -0.3f,
                limbSwing, walkSwingAmount);
        this.flap(this.leftFin, walkSpeed, walkDegree, false, 3f, -0.3f,
                limbSwing, walkSwingAmount);
        this.swing(this.rightFin, walkSpeed, walkDegree, false, 2f, -0.3f,
                limbSwing, walkSwingAmount);
        this.swing(this.leftFin, walkSpeed, walkDegree, true, 2f, -0.3f,
                limbSwing, walkSwingAmount);
    }
}
