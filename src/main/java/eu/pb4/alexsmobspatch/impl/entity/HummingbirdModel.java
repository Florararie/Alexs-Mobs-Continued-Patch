package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityHummingbird;

import java.util.List;

/**
 * The mod's {@code ModelHummingbird} on the server: the same part tree, flight and zoom poses and
 * wing flutter.
 */
final class HummingbirdModel extends MobModel<EntityHummingbird> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-1.5f, -4.7f, -1.4f, 3, 5, 3, 0, 6)),
            "head", List.of(
                    MobGeometry.box(-1.5f, -3.1f, -2.1f, 3, 3, 3, 0.1f, 10, 12, false),
                    MobGeometry.box(-0.5f, -2.1f, -5.2f, 1, 1, 3, 12, 0)),
            "wingL_r1", List.of(MobGeometry.box(0, 0, -0.1f, 1, 5, 2, 0, 15)),
            "wingR_r1", List.of(MobGeometry.box(-1, 0, -0.1f, 1, 5, 2, 0, 15, true)),
            "tail", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 0, 5, 0, 0)),
            "legL", List.of(MobGeometry.box(-0.5f, 0, -1, 1, 1, 1, 0, 0)),
            "legR", List.of(MobGeometry.box(-0.5f, 0, -1, 1, 1, 1, 0, 0, true))
    ));

    final Part body;
    final Part head;
    final Part wingL;
    final Part wingR;
    final Part tail;
    final Part legL;
    final Part legR;

    HummingbirdModel() {
        this.body = new Part("body", 0.0f, 23.5f, -0.5f).rotation(0.2618f, 0.0f, 0.0f);
        this.head = this.body.add(new Part("head", 0.0f, -4.4f, 0.6f)
                .rotation(-0.2182f, 0.0f, 0.0f));
        this.wingL = this.body.add(new Part(null, 1.5f, -4.5f, 0.5f));
        this.wingL.add(new Part("wingL_r1", -0.3f, 0.0f, -1.0f)
                .rotation(0.0f, 0.0f, -0.0873f));
        this.wingR = this.body.add(new Part(null, -1.5f, -4.5f, 0.5f));
        this.wingR.add(new Part("wingR_r1", 0.3f, 0.0f, -1.0f)
                .rotation(0.0f, 0.0f, 0.0873f));
        this.tail = this.body.add(new Part("tail", 0.0f, -0.1f, 1.5f)
                .rotation(-0.48f, 0.0f, 0.0f));
        this.legL = this.body.add(new Part("legL", 0.9f, -0.7f, -1.1f)
                .rotation(-0.2618f, 0.0f, 0.0f));
        this.legR = this.body.add(new Part("legR", -0.9f, -0.7f, -1.1f)
                .rotation(-0.2618f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntityHummingbird entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks) {
        this.resetToDefaultPose();
        float flySpeed = 1.0f;
        float flyDegree = 0.8f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float zoomProgress = entity.prevMovingProgress
                + (entity.movingProgress - entity.prevMovingProgress) * partialTick;
        float sipProgress = entity.prevSipProgress
                + (entity.sipProgress - entity.prevSipProgress) * partialTick;
        this.progressRotationPrev(this.body, flyProgress, rad(30), 0, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-30), 0, 0, 5f);
        this.progressRotationPrev(this.wingL, flyProgress, rad(15), rad(55), rad(-100), 5f);
        this.progressRotationPrev(this.wingR, flyProgress, rad(15), rad(-55), rad(100), 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.legL, flyProgress, rad(-45), 0, 0, 5f);
        this.progressRotationPrev(this.legR, flyProgress, rad(-45), 0, 0, 5f);
        this.progressPositionPrev(this.wingL, flyProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.wingR, flyProgress, 0, 1, 0, 5f);
        this.progressPositionPrev(this.legL, flyProgress, 0, -0.4f, 0, 5f);
        this.progressPositionPrev(this.legR, flyProgress, 0, -0.4f, 0, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0, -0.5f, -1f, 5f);
        if (flyProgress > 0) {
            this.progressRotationPrev(this.body, zoomProgress, rad(25), 0, 0, 5f);
            this.progressRotationPrev(this.head, zoomProgress, rad(-25), 0, 0, 5f);
            this.progressRotationPrev(this.wingL, zoomProgress, rad(20), 0, 0, 5f);
            this.progressRotationPrev(this.wingR, zoomProgress, rad(20), 0, 0, 5f);
        }
        this.progressPositionPrev(this.body, sipProgress, 0, -1, 3, 5f);
        this.progressRotationPrev(this.head, sipProgress, rad(60), 0, 0, 5f);
        if (entity.isFlying()) {
            this.flap(this.wingL, flySpeed * 2.3f, flyDegree * 2.3f, false, 0, 0f,
                    ageInTicks, 1);
            this.walk(this.wingL, flySpeed * 2.3f, flyDegree, false, 0, -0.4f,
                    ageInTicks, 1);
            this.flap(this.wingR, flySpeed * 2.3f, flyDegree * 2.3f, true, 0, 0f,
                    ageInTicks, 1);
            this.walk(this.wingR, flySpeed * 2.3f, flyDegree, false, 0, -0.4f,
                    ageInTicks, 1);
            this.bob(this.legL, flySpeed * 0.3f, flyDegree * -0.2f, false, ageInTicks, 1);
            this.bob(this.legR, flySpeed * 0.3f, flyDegree * -0.2f, false, ageInTicks, 1);
            this.walk(this.body, flySpeed * 0.3f, flyDegree * 0.05f, false, 0, 0.1f,
                    ageInTicks, 1);
            this.walk(this.tail, flySpeed * 0.3f, flyDegree * 0.1f, false, 1, 0.1f,
                    ageInTicks, 1);
            this.walk(this.head, flySpeed * 0.3f, flyDegree * 0.05f, true, 2, 0.1f,
                    ageInTicks, 1);
            this.bob(this.body, flySpeed * 0.3f, flyDegree * 0.3f, true, ageInTicks, 1);
        }
    }
}
