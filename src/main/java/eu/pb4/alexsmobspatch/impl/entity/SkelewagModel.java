package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkelewag;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelSkelewag} on the server: the swordfish skeleton with its stab and slash
 * keyframes, its land flop and its death fall-apart.
 */
final class SkelewagModel extends MobModel<EntitySkelewag> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(
                    MobGeometry.box(-1, -1, -16, 2, 2, 20, 17, 11),
                    MobGeometry.box(-0.5f, -16, -15, 1, 15, 2, 50, 66),
                    MobGeometry.box(-0.5f, -12, -11, 1, 11, 2, 23, 34),
                    MobGeometry.box(-0.5f, -9, -7, 1, 8, 2, 19, 6),
                    MobGeometry.box(-0.5f, -7, -3, 1, 6, 2, 26, 6),
                    MobGeometry.box(0, -4, 1, 0, 3, 2, 0, 0),
                    MobGeometry.box(-2, 1, -12, 4, 6, 10, 45, 34)),
            "head", List.of(
                    MobGeometry.box(-2, -1, -7, 5, 7, 8, 23, 54),
                    MobGeometry.box(-0.5f, -1, -19, 2, 2, 12, 50, 51),
                    MobGeometry.box(0, -1, -31, 1, 1, 12, 42, 17)),
            "flag", List.of(MobGeometry.box(0, -5, 0, 0, 12, 18, 0, 0)),
            "left_fin", List.of(MobGeometry.box(0, 0, -2, 10, 1, 4, 19, 0)),
            "right_fin", List.of(MobGeometry.box(-10, 0, -2, 10, 1, 4, 19, 0, true)),
            "tail", List.of(
                    MobGeometry.box(-1, -1, -1, 2, 2, 17, 23, 34),
                    MobGeometry.box(0, -3, 0, 0, 2, 2, 9, 0),
                    MobGeometry.box(0, -2, 4, 0, 1, 10, 57, 17),
                    MobGeometry.box(-2, 1, 2, 4, 5, 11, 42, 0),
                    MobGeometry.box(0, 4, 5, 0, 6, 8, 0, 0)),
            "tail_fin", List.of(MobGeometry.box(0, -12, 0, 0, 25, 11, 0, 31))
    ));

    final Part body;
    final Part head;
    final Part flag;
    final Part left_fin;
    final Part right_fin;
    final Part tail;
    final Part tail_fin;
    private final MobAnimator animator = new MobAnimator();

    SkelewagModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -9.0f, -3.0f));
        this.head = this.body.add(new Part("head", -0.5f, 0.0f, -17.0f));
        this.flag = this.body.add(new Part("flag", 0.5f, -10.0f, -15.0f))
                .rotation(0.0f, 0.1309f, 0.0f);
        this.left_fin = this.body.add(new Part("left_fin", 2.0f, 7.0f, -10.0f))
                .rotation(0.0f, 0.0f, 0.7854f);
        this.right_fin = this.body.add(new Part("right_fin", -2.0f, 7.0f, -10.0f))
                .rotation(0.0f, 0.0f, -0.7854f);
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 5.0f));
        this.tail_fin = this.tail.add(new Part("tail_fin", 0.0f, 0.0f, 15.0f));
        this.init(root);
    }

    private void animate(EntitySkelewag entity) {
        this.animator.update(entity);
        this.animator.setAnimation(EntitySkelewag.ANIMATION_STAB);
        this.animator.startKeyframe(3);
        this.animator.move(this.body, 0, 0, 10);
        this.animator.move(this.head, 1, 0, -1);
        this.animator.rotate(this.body, rad(-10), 0, 0);
        this.animator.rotate(this.head, rad(10), rad(-5), 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(2);
        this.animator.startKeyframe(2);
        this.animator.move(this.body, 0, 0, -10);
        this.animator.rotate(this.body, 0, 0, rad(-10));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
        this.animator.setAnimation(EntitySkelewag.ANIMATION_SLASH);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.body, 0, rad(-40), 0);
        this.animator.rotate(this.tail, 0, rad(20), 0);
        this.animator.rotate(this.head, rad(10), rad(-10), rad(-10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.body, 0, rad(40), 0);
        this.animator.rotate(this.tail, 0, rad(-20), 0);
        this.animator.rotate(this.head, rad(-10), rad(10), rad(10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.body, 0, rad(-40), 0);
        this.animator.rotate(this.tail, 0, rad(20), 0);
        this.animator.rotate(this.head, rad(-10), rad(-10), rad(-10));
        this.animator.endKeyframe();
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, 5);
        this.animator.rotate(this.body, 0, rad(40), 0);
        this.animator.rotate(this.tail, 0, rad(-20), 0);
        this.animator.rotate(this.head, rad(10), rad(10), rad(10));
        this.animator.endKeyframe();
        this.animator.resetKeyframe(5);
    }

    void setupAnim(EntitySkelewag entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float idleSpeed = 0.2f;
        float idleDegree = 0.3f;
        float swimSpeed = 0.55f;
        float swimDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        float fallApartProgress = entity.deathTime > 0
                ? (entity.deathTime + partialTick) / 20f : 0;
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(-90), 5f);
        this.progressPositionPrev(this.body, landProgress, 0, 3, 6, 5f);
        this.progressPositionPrev(this.tail, fallApartProgress, 0, 0, 4, 1f);
        this.progressPositionPrev(this.tail_fin, fallApartProgress, 0, 0, 4, 1f);
        this.progressPositionPrev(this.right_fin, fallApartProgress, 0, 1, 2, 1f);
        this.progressPositionPrev(this.left_fin, fallApartProgress, 0, 1, 2, 1f);
        this.progressPositionPrev(this.head, fallApartProgress, 0, 0, -1, 1f);
        this.progressRotationPrev(this.right_fin, fallApartProgress, 0, rad(25), 0, 1f);
        this.progressRotationPrev(this.left_fin, fallApartProgress, 0, rad(-25), 0, 1f);
        var tailBoxes = new Part[]{this.body, this.tail, this.tail_fin};
        this.chainSwing(tailBoxes, idleSpeed, idleDegree * 0.1f, 3, ageInTicks, 1);
        this.bob(this.body, idleSpeed, idleDegree, false, ageInTicks, 1);
        this.bob(this.left_fin, idleSpeed, idleDegree, false, ageInTicks, 1);
        this.bob(this.right_fin, idleSpeed, idleDegree, false, ageInTicks, 1);
        this.swing(this.flag, idleSpeed, idleDegree * 0.2f, false, 3, 0.05f, ageInTicks, 1);
        this.chainSwing(tailBoxes, swimSpeed, swimDegree, -2, limbSwing, limbSwingAmount);
        this.swing(this.head, swimSpeed, swimDegree, true, -0.5f, 0, limbSwing, limbSwingAmount);
        this.flap(this.left_fin, swimSpeed, swimDegree, true, -1, 0, limbSwing, limbSwingAmount);
        this.flap(this.right_fin, swimSpeed, swimDegree, false, -1, 0, limbSwing, limbSwingAmount);
        this.bob(this.left_fin, swimSpeed, -1.5f * swimDegree, false, limbSwing, limbSwingAmount);
        this.bob(this.right_fin, swimSpeed, -1.5f * swimDegree, false, limbSwing, limbSwingAmount);
        this.swing(this.flag, swimSpeed, swimDegree * 0.6f, false, 2, 0.3f, limbSwing, limbSwingAmount);
        this.body.rotateX(headPitch * Mth.DEG_TO_RAD);
        this.head.rotateX(-headPitch * 0.5f * Mth.DEG_TO_RAD);
    }
}
