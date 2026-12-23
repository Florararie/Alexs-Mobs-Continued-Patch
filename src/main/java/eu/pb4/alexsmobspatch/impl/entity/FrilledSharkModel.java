package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFrilledShark;

import java.util.List;

/**
 * The mod's {@code ModelFrilledShark} on the server: the swimming tail wave, the flop on land and
 * the lunging bite.
 */
final class FrilledSharkModel extends MobModel<EntityFrilledShark> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-3, -3, -15, 6, 6, 18, 0, 0),
                    MobGeometry.box(0, -9, -14, 0, 6, 17, 66, 59)),
            "head", List.of(MobGeometry.box(-3, -1, -7, 6, 3, 7, 31, 0)),
            "jaw", List.of(MobGeometry.box(-2.5f, 0, -7, 5, 2, 7, 41, 25)),
            "pectoralfin_left", List.of(MobGeometry.box(0, 0, 0, 5, 0, 7, 41, 42)),
            "pectoralfin_right", List.of(MobGeometry.box(-5, 0, 0, 5, 0, 7, 41, 42, true)),
            "tail1", List.of(
                    MobGeometry.box(-2, -2, 0, 4, 5, 11, 21, 25),
                    MobGeometry.box(0, -5, 5, 0, 3, 6, 0, 25)),
            "pelvicfin_left", List.of(MobGeometry.box(0, 0, -1, 0, 3, 5, 21, 25)),
            "pelvicfin_right", List.of(MobGeometry.box(0, 0, -1, 0, 3, 5, 21, 25, true)),
            "tail2", List.of(MobGeometry.box(0, -6, 0, 0, 11, 20, 0, 25))
    ));

    final Part body;
    final Part head;
    final Part jaw;
    final Part pectoralfin_left;
    final Part pectoralfin_right;
    final Part tail1;
    final Part pelvicfin_left;
    final Part pelvicfin_right;
    final Part tail2;
    private final MobAnimator animator = new MobAnimator();

    FrilledSharkModel() {
        Part root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -3.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -2.0f, -15.0f));
        this.jaw = this.head.add(new Part("jaw", 0.0f, 2.4f, 0.4f)
                .rotation(0.2618f, 0.0f, 0.0f));
        this.pectoralfin_left = this.body.add(new Part("pectoralfin_left", 3.0f, 2.4f, -10.0f)
                .rotation(0.0f, 0.0f, 0.48f));
        this.pectoralfin_right = this.body.add(new Part("pectoralfin_right", -3.0f, 2.4f, -10.0f)
                .rotation(0.0f, 0.0f, -0.48f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -0.9f, 3.0f));
        this.pelvicfin_left = this.tail1.add(new Part("pelvicfin_left", 2.0f, 3.0f, 5.0f)
                .rotation(0.0f, 0.0f, -0.9599f));
        this.pelvicfin_right = this.tail1.add(new Part("pelvicfin_right", -2.0f, 3.0f, 5.0f)
                .rotation(0.0f, 0.0f, 0.9599f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 0.1f, 11.0f));
        this.init(root);
    }

    void setupAnim(EntityFrilledShark entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityFrilledShark.ANIMATION_ATTACK);
        this.animator.startKeyframe(5);
        this.animator.rotate(this.jaw, rad(-20), 0, 0);
        this.animator.move(this.head, 0, 0.5f, 3);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(-10), 0, 0);
        this.animator.rotate(this.jaw, rad(40), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.rotate(this.head, rad(5), 0, 0);
        this.animator.rotate(this.jaw, rad(-20), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(2);

        Part[] tailBoxes = new Part[]{this.head, this.body, this.tail1, this.tail2};
        float idleSpeed = 0.14f;
        float idleDegree = 0.25f;
        float swimSpeed = 0.8f;
        float swimDegree = 0.75f;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress)
                * (ageInTicks - entity.tickCount);
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(-100), 5f);
        this.progressRotationPrev(this.pectoralfin_right, landProgress, 0, 0, rad(-50), 5f);
        this.progressRotationPrev(this.pectoralfin_left, landProgress, 0, 0, rad(50), 5f);
        this.walk(this.jaw, idleSpeed, idleDegree, true, 1f, -0.1f, ageInTicks, 1);
        if (landProgress >= 5f) {
            this.chainWave(tailBoxes, idleSpeed, idleDegree * 0.9f, -3, ageInTicks, 1);
            this.flap(this.pectoralfin_right, idleSpeed, idleDegree * 2f, true, 3, 0.3f,
                    ageInTicks, 1);
            this.flap(this.pectoralfin_left, idleSpeed, idleDegree * -2f, true, 3, 0.1f,
                    ageInTicks, 1);
        } else {
            this.chainSwing(tailBoxes, swimSpeed, swimDegree * 0.9f, -3, limbSwing, limbSwingAmount);
            this.flap(this.pectoralfin_right, swimSpeed, swimDegree, true, 1f, 0.3f, limbSwing,
                    limbSwingAmount);
            this.flap(this.pectoralfin_left, swimSpeed, swimDegree, true, 1f, 0.3f, limbSwing,
                    limbSwingAmount);
            this.flap(this.pelvicfin_right, swimSpeed, -swimDegree, true, 3, 0.1f, limbSwing,
                    limbSwingAmount);
            this.flap(this.pelvicfin_left, swimSpeed, -swimDegree, true, 3, 0.1f, limbSwing,
                    limbSwingAmount);
        }
    }
}
