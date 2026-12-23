package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityToucan;

import java.util.List;

/**
 * The mod's {@code ModelToucan} on the server: the same part tree, walking, flying and pecking
 * poses, with the mod's smaller head scale.
 */
final class ToucanModel extends MobModel<EntityToucan> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -3, -5, 4, 4, 7, 0, 0)),
            "tail", List.of(MobGeometry.box(-1.5f, -1, 0, 3, 2, 5, 18, 7)),
            "left_wing", List.of(MobGeometry.box(0, -1, -1, 1, 4, 6, 11, 16)),
            "left_wingtip", List.of(MobGeometry.box(0, -1, -1, 0, 3, 6, 20, 21)),
            "right_wing", List.of(MobGeometry.box(-1, -1, -1, 1, 4, 6, 11, 16, true)),
            "right_wingtip", List.of(MobGeometry.box(0, -1, -1, 0, 3, 6, 20, 21, true)),
            "left_leg", List.of(MobGeometry.box(-0.5f, 0, -2, 1, 3, 2, 0, 0)),
            "right_leg", List.of(MobGeometry.box(-0.5f, 0, -2, 1, 3, 2, 0, 0, true)),
            "head", List.of(MobGeometry.box(-1.5f, -4, -2, 3, 5, 3, 0, 24)),
            "beak", List.of(MobGeometry.box(-1, 0, -6, 2, 3, 6, 0, 12))
    ));

    final Part body;
    final Part tail;
    final Part left_wing;
    final Part left_wingtip;
    final Part right_wing;
    final Part right_wingtip;
    final Part left_leg;
    final Part right_leg;
    final Part head;
    final Part beak;

    ToucanModel() {
        this.body = new Part("body", 0.0f, 19.7f, 0.6f).rotation(-0.3491f, 0.0f, 0.0f);
        this.tail = this.body.add(new Part("tail", 0.0f, -2.0f, 2.0f)
                .rotation(0.3927f, 0.0f, 0.0f));
        this.left_wing = this.body.add(new Part("left_wing", 2.0f, -2.0f, -3.0f)
                .rotation(0.1309f, 0.0f, 0.0f));
        this.left_wingtip = this.left_wing.add(new Part("left_wingtip", 0.3f, 0.1f, 3.0f));
        this.right_wing = this.body.add(new Part("right_wing", -2.0f, -2.0f, -3.0f)
                .rotation(0.1309f, 0.0f, 0.0f));
        this.right_wingtip = this.right_wing.add(new Part("right_wingtip", -0.3f, 0.1f, 3.0f));
        this.left_leg = this.body.add(new Part("left_leg", 1.5f, 1.0f, 1.0f)
                .rotation(0.3491f, 0.0f, 0.0f));
        this.right_leg = this.body.add(new Part("right_leg", -1.5f, 1.0f, 1.0f)
                .rotation(0.3491f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -2.0f, -4.0f)
                .rotation(0.48f, 0.0f, 0.0f));
        this.head.setScale(0.9f, 0.9f, 0.9f);
        this.beak = this.head.add(new Part("beak", 0.0f, -4.0f, -1.8f));
        this.init(this.body);
    }

    void setupAnim(EntityToucan entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flapSpeed = 1.0f;
        float flapDegree = 0.2f;
        float walkSpeed = 1.2f;
        float walkDegree = 0.78f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float runProgress = Math.max(0, (limbSwingAmount * 5f) - flyProgress);
        float biteProgress = entity.prevPeckProgress
                + (entity.peckProgress - entity.prevPeckProgress) * partialTick;
        this.progressRotationPrev(this.head, biteProgress, rad(90), 0, 0, 5f);
        this.progressRotationPrev(this.body, biteProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, biteProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, biteProgress, rad(15), 0, 0, 5f);
        this.progressPositionPrev(this.head, biteProgress, 0, 1, -2, 5f);
        this.progressPositionPrev(this.left_leg, biteProgress, 0, -0.15f, 0, 5f);
        this.progressPositionPrev(this.right_leg, biteProgress, 0, -0.15f, 0, 5f);
        this.progressRotationPrev(this.head, runProgress, rad(-20), 0, 0, 5f);
        this.progressRotationPrev(this.body, runProgress, rad(15), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, runProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, runProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.body, flyProgress, rad(20), 0, 0, 5f);
        this.progressRotationPrev(this.head, flyProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.left_leg, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(-15), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, flyProgress, rad(55), 0, 0, 5f);
        this.progressRotationPrev(this.right_wing, flyProgress, rad(-90), 0, rad(90), 5f);
        this.progressRotationPrev(this.left_wing, flyProgress, rad(-90), 0, rad(-90), 5f);
        this.progressPositionPrev(this.right_wing, flyProgress, 0, 0, 2f, 5f);
        this.progressPositionPrev(this.left_wing, flyProgress, 0, 0, 2f, 5f);
        this.progressPositionPrev(this.right_wingtip, flyProgress, 0, 0, 2, 5f);
        this.progressPositionPrev(this.left_wingtip, flyProgress, 0, 0, 2, 5f);
        this.progressRotationPrev(this.left_wingtip, flyProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.right_wingtip, flyProgress, rad(10), 0, 0, 5f);
        if (flyProgress > 0) {
            this.flap(this.right_wing, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, 1);
            this.flap(this.left_wing, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, 1);
            this.swing(this.right_wingtip, flapSpeed, flapDegree * 0.5f, false, 0f, 0f, ageInTicks, 1);
            this.swing(this.left_wingtip, flapSpeed, flapDegree * 0.5f, true, 0f, 0f, ageInTicks, 1);
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 12, true, ageInTicks, 1);
            this.walk(this.head, flapSpeed, flapDegree * 0.2f, true, 2f, -0.1f, ageInTicks, 1);
        } else {
            this.walk(this.head, idleSpeed * 0.7f, idleDegree, false, 1f, 0.05f, ageInTicks, 1);
            this.walk(this.tail, idleSpeed * 0.7f, idleDegree, false, -1f, 0.05f, ageInTicks, 1);
            this.bob(this.body, walkSpeed, walkDegree * 1.3f, true, limbSwing, limbSwingAmount);
            this.walk(this.right_leg, walkSpeed, walkDegree * 1.85f, false, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_leg, walkSpeed, walkDegree * 1.85f, true, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.4f, false, 2f, -0.01f, limbSwing,
                    limbSwingAmount);
            this.swing(this.tail, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.faceTarget(netHeadYaw, headPitch, 1, this.head);
    }
}
