package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRattlesnake;

import java.util.List;

/**
 * The mod's {@code ModelRattlesnake} on the server: the same seven-part snake with the bite
 * animation, curled and rattling poses, tongue and body sway.
 */
final class RattlesnakeModel extends MobModel<EntityRattlesnake> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -3, -4, 4, 3, 7, 0, 0)),
            "tail1", List.of(MobGeometry.box(-1.5f, -1.25f, 0.05f, 3, 3, 7, 0, 11)),
            "tail2", List.of(MobGeometry.box(-1, -1, 0, 2, 2, 6, 15, 16)),
            "neck1", List.of(MobGeometry.box(-1.5f, -1.5f, -5, 3, 3, 5, 18, 6)),
            "neck2", List.of(MobGeometry.box(-1, -1.5f, -5.1f, 2, 3, 5, 12, 25)),
            "head", List.of(MobGeometry.box(-2, -1, -3.8f, 4, 2, 4, 0, 22)),
            "tongue", List.of(MobGeometry.box(-0.5f, 0, -2, 1, 0, 2, 0, 0))
    ));

    final Part body;
    final Part tail1;
    final Part tail2;
    final Part neck1;
    final Part neck2;
    final Part head;
    final Part tongue;
    private final MobAnimator animator = new MobAnimator();

    RattlesnakeModel() {
        this.body = new Part("body", 0.0f, 24.0f, 0.0f);
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -1.75f, 2.95f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 0.45f, 7.05f));
        this.neck1 = this.body.add(new Part("neck1", 0.0f, -1.5f, -4.0f));
        this.neck2 = this.neck1.add(new Part("neck2", 0.0f, 0.0f, -4.9f));
        this.head = this.neck2.add(new Part("head", 0.0f, 0.0f, -5.0f));
        this.tongue = this.head.add(new Part("tongue", 0.0f, 0.0f, -3.8f));
        this.init(this.body);
    }

    private void animate(EntityRattlesnake entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityRattlesnake.ANIMATION_BITE);
        this.animator.startKeyframe(7);
        this.animator.move(this.body, 0, 0, 2);
        this.animator.rotate(this.neck1, rad(-45), 0, 0);
        this.animator.rotate(this.neck2, rad(15), 0, 0);
        this.animator.rotate(this.tail1, 0, rad(15), 0);
        this.animator.rotate(this.tail2, 0, rad(-15), 0);
        this.animator.rotate(this.head, rad(20), 0, 0);
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -2);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
    }

    void setupAnim(EntityRattlesnake entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float walkSpeed = 1.0f;
        float walkDegree = 0.4f;
        float partialTick = ageInTicks - entity.tickCount;
        Part[] bodyParts = new Part[]{this.neck1, this.neck2, this.body, this.tail1, this.tail2};
        float curlProgress = entity.prevCurlProgress
                + (entity.curlProgress - entity.prevCurlProgress) * partialTick;
        this.progressPositionPrev(this.body, curlProgress, 0, 0, 3, 5f);
        this.progressRotationPrev(this.body, curlProgress, 0, rad(-90), 0, 5f);
        this.progressRotationPrev(this.tail1, curlProgress, rad(-10), rad(-70), 0, 5f);
        this.progressRotationPrev(this.neck1, curlProgress, rad(-20), rad(60), 0, 5f);
        this.progressRotationPrev(this.neck2, curlProgress, rad(-20), rad(60), 0, 5f);
        this.progressRotationPrev(this.head, curlProgress, rad(20), rad(-30), rad(10), 5f);
        this.tongue.showModel = entity.randomToungeTick > 0;
        this.walk(this.tongue, 1f, 0.5f, false, 1f, 0f, ageInTicks, 1f);
        if (entity.isRattling()) {
            this.progressRotationPrev(this.tail2, curlProgress, rad(70), rad(-60), 0, 5f);
            this.walk(this.tail2, 18f, 0.1f, false, 1f, 0.2f, ageInTicks, 1f);
            this.swing(this.tail2, 18f, 0.1f, false, 0f, 0f, ageInTicks, 1f);
        } else {
            this.progressRotationPrev(this.tail2, curlProgress, rad(10), rad(-90), 0, 5f);
        }
        this.faceTarget(netHeadYaw, headPitch, 2, this.neck2, this.head);
        this.chainSwing(bodyParts, walkSpeed, walkDegree, -5, limbSwing, limbSwingAmount);
    }
}
