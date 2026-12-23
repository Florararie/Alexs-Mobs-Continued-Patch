package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrocodile;

import java.util.List;

/**
 * The mod's {@code ModelCrocodile} on the server: the same part tree, lunge and death roll
 * animations, and its swimming, walking and basking poses.
 */
final class CrocodileModel extends MobModel<EntityCrocodile> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-8, -7, -13, 16, 12, 27, 0, 0)),
            "left_leg", List.of(MobGeometry.box(-2, -2, -5, 5, 8, 8, 0, 0)),
            "left_foot", List.of(MobGeometry.box(-2, -0.01f, -5, 5, 0, 6, 45, 42)),
            "right_leg", List.of(MobGeometry.box(-3, -2, -5, 5, 8, 8, 0, 0, true)),
            "right_foot", List.of(MobGeometry.box(-3, -0.01f, -5, 5, 0, 6, 45, 42, true)),
            "left_arm", List.of(MobGeometry.box(-2, -2, -2, 4, 10, 4, 0, 40)),
            "left_hand", List.of(MobGeometry.box(-2, -0.01f, -7, 6, 0, 7, 0, 17)),
            "right_arm", List.of(MobGeometry.box(-2, -2, -2, 4, 10, 4, 0, 40, true)),
            "right_hand", List.of(MobGeometry.box(-4, -0.01f, -7, 6, 0, 7, 0, 17, true)),
            "tail1", List.of(
                    MobGeometry.box(-5, -5, -2, 10, 10, 24, 0, 40),
                    MobGeometry.box(-5, -7, -2, 10, 2, 24, 45, 51)),
            "tail2", List.of(
                    MobGeometry.box(-3, -3, -2, 6, 7, 25, 62, 15),
                    MobGeometry.box(-2, -5, -2, 4, 2, 20, 43, 78)),
            "tail3", List.of(MobGeometry.box(0, -6, 0, 0, 10, 21, 0, 75)),
            "neck", List.of(
                    MobGeometry.box(-6, -5, -10, 12, 10, 12, 80, 89),
                    MobGeometry.box(-4, -6, -10, 8, 1, 12, 60, 0)),
            "head", List.of(
                    MobGeometry.box(-5, -4, -5, 10, 4, 6, 72, 78),
                    MobGeometry.box(-4, -5, -5, 8, 1, 5, 60, 14),
                    MobGeometry.box(-3, -4, -17, 6, 4, 12, 22, 78)),
            "crown", List.of(MobGeometry.box(-1.5f, -5, -2, 3, 5, 3, 49, 54)),
            "left_upperteeth", List.of(MobGeometry.box(0, 0, -0.025f, 3, 2, 11, 104, 23)),
            "right_upperteeth", List.of(MobGeometry.box(-3, 0, -0.025f, 3, 2, 11, 104, 23, true)),
            "jaw", List.of(
                    MobGeometry.box(-5.5f, -2, -6, 11, 5, 7, 0.001f, 100, 7, false),
                    MobGeometry.box(-3, 0, -17, 6, 3, 11, 90, 48)),
            "left_lowerteeth", List.of(MobGeometry.box(0, -2, -0.025f, 3, 2, 11, 105, 67)),
            "right_lowerteeth", List.of(MobGeometry.box(-3, -2, -0.025f, 3, 2, 11, 105, 67, true))
    ));

    final Part root;
    final Part body;
    final Part left_leg;
    final Part left_foot;
    final Part right_leg;
    final Part right_foot;
    final Part left_arm;
    final Part left_hand;
    final Part right_arm;
    final Part right_hand;
    final Part tail1;
    final Part tail2;
    final Part tail3;
    final Part neck;
    final Part head;
    final Part crown;
    final Part left_upperteeth;
    final Part right_upperteeth;
    final Part jaw;
    final Part left_lowerteeth;
    final Part right_lowerteeth;
    private final MobAnimator animator = new MobAnimator();

    CrocodileModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -9.0f, 0.0f));
        this.left_leg = this.body.add(new Part("left_leg", 8.0f, 3.0f, 10.0f));
        this.left_foot = this.left_leg.add(new Part("left_foot", 2.0f, 6.0f, -3.0f));
        this.right_leg = this.body.add(new Part("right_leg", -8.0f, 3.0f, 10.0f));
        this.right_foot = this.right_leg.add(new Part("right_foot", -2.0f, 6.0f, -3.0f));
        this.left_arm = this.body.add(new Part("left_arm", 9.0f, 1.0f, -9.0f));
        this.left_hand = this.left_arm.add(new Part("left_hand", 0.0f, 8.0f, 1.0f));
        this.right_arm = this.body.add(new Part("right_arm", -9.0f, 1.0f, -9.0f));
        this.right_hand = this.right_arm.add(new Part("right_hand", 0.0f, 8.0f, 1.0f));
        this.tail1 = this.body.add(new Part("tail1", 0.0f, 0.0f, 16.0f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 1.0f, 24.0f));
        this.tail3 = this.tail2.add(new Part("tail3", 0.0f, 0.0f, 18.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, 0.0f, -15.0f));
        this.head = this.neck.add(new Part("head", 0.0f, 1.0f, -11.0f));
        this.crown = this.head.add(new Part("crown", 0.0f, -5.0f, -2.0f));
        this.left_upperteeth = this.head.add(new Part("left_upperteeth", 0.0f, 0.0f, -17.0f)
                .rotation(0.0f, 0.0f, -0.0873f));
        this.right_upperteeth = this.head.add(new Part("right_upperteeth", 0.0f, 0.0f, -17.0f)
                .rotation(0.0f, 0.0f, 0.0873f));
        this.jaw = this.head.add(new Part("jaw", 0.0f, 0.0f, 0.0f));
        this.left_lowerteeth = this.jaw.add(new Part("left_lowerteeth", 0.0f, 0.0f, -17.0f)
                .rotation(0.0f, 0.0f, 0.0873f));
        this.right_lowerteeth = this.jaw.add(new Part("right_lowerteeth", 0.0f, 0.0f, -17.0f)
                .rotation(0.0f, 0.0f, -0.0873f));
        this.init(this.root);
    }

    private void animate(EntityCrocodile entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityCrocodile.ANIMATION_LUNGE);
        this.animator.startKeyframe(2);
        this.animator.move(this.body, 0, 0, 2);
        this.animator.rotate(this.head, rad(-55), 0, 0);
        this.animator.rotate(this.jaw, rad(60), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(1);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -14);
        this.animator.rotate(this.head, rad(-15), 0, 0);
        this.animator.rotate(this.jaw, rad(20), 0, 0);
        this.animator.rotate(this.right_arm, rad(45), 0, 0);
        this.animator.rotate(this.left_arm, rad(45), 0, 0);
        this.animator.rotate(this.right_leg, rad(45), 0, 0);
        this.animator.rotate(this.left_leg, rad(45), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 3);
        this.animator.rotate(this.head, rad(-10), 0, 0);
        this.animator.rotate(this.jaw, rad(15), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(10);

        this.animator.setAnimation(EntityCrocodile.ANIMATION_DEATHROLL);
        this.animator.startKeyframe(30);
        this.animator.rotate(this.body, 0, 0, rad(-360 * 3));
        this.animator.endKeyframe();
    }

    void setupAnim(EntityCrocodile entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.animate(entity);
        boolean swimAnimate = entity.isInWater();
        float walkSpeed = 0.7f;
        float walkDegree = 0.7f;
        float swimSpeed = 1.0f;
        float swimDegree = 0.2f;
        float partialTick = ageInTicks - entity.tickCount;
        float swimProgress = entity.prevSwimProgress
                + (entity.swimProgress - entity.prevSwimProgress) * partialTick;
        float baskProgress = entity.prevBaskingProgress
                + (entity.baskingProgress - entity.prevBaskingProgress) * partialTick;
        float grabProgress = entity.prevGrabProgress
                + (entity.grabProgress - entity.prevGrabProgress) * partialTick;
        if (!swimAnimate && grabProgress <= 0) {
            this.faceTarget(netHeadYaw, headPitch, 2, this.neck, this.head);
        }
        this.progressRotationPrev(this.jaw, grabProgress, rad(30), 0, 0, 10f);
        this.progressRotationPrev(this.head, grabProgress, rad(-10), 0, 0, 10f);
        if (entity.baskingType == 0) {
            this.progressRotationPrev(this.body, baskProgress, 0, rad(-7), 0, 10f);
            this.progressRotationPrev(this.tail1, baskProgress, 0, rad(30), 0, 10f);
            this.progressRotationPrev(this.tail2, baskProgress, 0, rad(20), 0, 10f);
            this.progressRotationPrev(this.tail3, baskProgress, 0, rad(30), 0, 10f);
            this.progressRotationPrev(this.neck, baskProgress, 0, rad(-10), 0, 10f);
            this.progressRotationPrev(this.head, baskProgress, rad(-60), rad(-10), 0, 10f);
            this.progressRotationPrev(this.jaw, baskProgress, rad(60), 0, 0, 10f);
        } else if (entity.baskingType == 1) {
            this.progressRotationPrev(this.body, baskProgress, 0, rad(7), 0, 10f);
            this.progressRotationPrev(this.tail1, baskProgress, 0, rad(-30), 0, 10f);
            this.progressRotationPrev(this.tail2, baskProgress, 0, rad(-20), 0, 10f);
            this.progressRotationPrev(this.tail3, baskProgress, 0, rad(-30), 0, 10f);
            this.progressRotationPrev(this.neck, baskProgress, 0, rad(10), 0, 10f);
            this.progressRotationPrev(this.head, baskProgress, rad(-60), rad(10), 0, 10f);
            this.progressRotationPrev(this.jaw, baskProgress, rad(60), 0, 0, 10f);
        }
        this.progressPositionPrev(this.body, baskProgress, 0, 3, -3, 10f);
        this.progressPositionPrev(this.tail1, baskProgress, 0, 0, -3, 10f);
        this.progressPositionPrev(this.right_leg, baskProgress, 0, -3, 0, 10f);
        this.progressPositionPrev(this.left_leg, baskProgress, 0, -3, 0, 10f);
        this.progressPositionPrev(this.right_arm, baskProgress, 0, -3, 0, 10f);
        this.progressPositionPrev(this.left_arm, baskProgress, 0, -3, 0, 10f);
        this.progressPositionPrev(this.right_arm, swimProgress, 0, 2, 0, 10f);
        this.progressRotationPrev(this.left_arm, baskProgress, 0, 0, rad(-30), 10f);
        this.progressRotationPrev(this.left_hand, baskProgress, 0, 0, rad(30), 10f);
        this.progressRotationPrev(this.right_arm, baskProgress, 0, 0, rad(30), 10f);
        this.progressRotationPrev(this.right_hand, baskProgress, 0, 0, rad(-30), 10f);
        this.progressRotationPrev(this.left_leg, baskProgress, 0, 0, rad(-30), 10f);
        this.progressRotationPrev(this.left_foot, baskProgress, 0, 0, rad(30), 10f);
        this.progressRotationPrev(this.right_leg, baskProgress, 0, 0, rad(30), 10f);
        this.progressRotationPrev(this.right_foot, baskProgress, 0, 0, rad(-30), 10f);

        this.progressRotationPrev(this.right_arm, swimProgress, rad(75), 0, rad(90), 10f);
        this.progressPositionPrev(this.left_arm, swimProgress, 0, 2, 0, 10f);
        this.progressRotationPrev(this.left_arm, swimProgress, rad(75), 0, rad(-90), 10f);
        this.progressPositionPrev(this.right_leg, swimProgress, 0, 2, 0, 10f);
        this.progressRotationPrev(this.right_leg, swimProgress, rad(75), 0, rad(90), 10f);
        this.progressPositionPrev(this.left_leg, swimProgress, 0, 2, 0, 10f);
        this.progressRotationPrev(this.left_leg, swimProgress, rad(75), 0, rad(-90), 10f);
        this.progressPositionPrev(this.left_foot, swimProgress, -2, 0, 0, 10f);
        this.progressRotationPrev(this.left_foot, swimProgress, rad(75), 0, 0, 10f);
        this.progressPositionPrev(this.right_foot, swimProgress, 2, 0, 0, 10f);
        this.progressRotationPrev(this.right_foot, swimProgress, rad(75), 0, 0, 10f);
        this.progressPositionPrev(this.left_hand, swimProgress, -1, 0, 0, 10f);
        this.progressRotationPrev(this.left_hand, swimProgress, rad(75), 0, 0, 10f);
        this.progressPositionPrev(this.right_hand, swimProgress, 1, 0, 0, 10f);
        this.progressRotationPrev(this.right_hand, swimProgress, rad(75), 0, 0, 10f);
        var tailBoxes = new Part[]{this.tail1, this.tail2, this.tail3};
        if (swimAnimate) {
            this.walk(this.right_arm, swimSpeed, swimDegree, false, 0f, -0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_arm, swimSpeed, swimDegree, false, 0f, -0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.right_leg, swimSpeed, swimDegree, true, 0f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_leg, swimSpeed, swimDegree, true, 0f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.swing(this.body, swimSpeed, swimDegree * 0.7f, false, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.neck, swimSpeed, swimDegree * 0.5f, true, 2f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.head, swimSpeed, swimDegree * 0.3f, true, 2f, 0f, limbSwing,
                    limbSwingAmount);
            this.chainSwing(tailBoxes, swimSpeed, swimDegree * 2f, -2.5f, limbSwing,
                    limbSwingAmount);
        } else {
            this.walk(this.right_arm, walkSpeed, walkDegree, false, 0f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_arm, walkSpeed, walkDegree, true, 0f, -0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.right_leg, walkSpeed, walkDegree, true, 0f, 0.25f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_leg, walkSpeed, walkDegree, false, 0f, -0.25f, limbSwing,
                    limbSwingAmount);
            this.swing(this.body, walkSpeed, walkDegree * 0.1f, false, 3f, 0f, limbSwing,
                    limbSwingAmount);
            this.swing(this.neck, walkSpeed, walkDegree * 0.1f, false, 2f, 0f, limbSwing,
                    limbSwingAmount);
            this.chainSwing(tailBoxes, walkSpeed, walkDegree * 0.3f, -2.5f, limbSwing,
                    limbSwingAmount);
        }
        if (baskProgress > 0) {
            this.walk(this.head, 0.1f, 0.1f, false, 1f, 0.1f, ageInTicks, 1);
            this.jaw.xRot = -this.head.xRot;
        }
    }
}
