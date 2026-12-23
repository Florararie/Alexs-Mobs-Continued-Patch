package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeagull;

import java.util.List;

/**
 * The mod's {@code ModelSeagull} on the server: the same part tree, walking, flying, sitting and
 * pecking poses.
 */
final class SeagullModel extends MobModel<EntitySeagull> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2, -2.5f, -4.5f, 4, 5, 9, 0, 0)),
            "tail", List.of(MobGeometry.box(-1.5f, 0, 0, 3, 2, 5, 18, 0)),
            "head", List.of(MobGeometry.box(-1.5f, -6, -1.5f, 3, 8, 3, 16, 26)),
            "beak", List.of(MobGeometry.box(-1, -1, -4, 2, 2, 4, 11, 15)),
            "left_wing", List.of(MobGeometry.box(0, -1, -1, 1, 4, 8, 0, 15)),
            "left_wingtip_r1", List.of(MobGeometry.box(0, -1.5f, 0, 0, 3, 7, 19, 15)),
            "right_wing", List.of(MobGeometry.box(-1, -1, -1, 1, 4, 8, 0, 15, true)),
            "right_wingtip_r1", List.of(MobGeometry.box(0, -1.5f, 0, 0, 3, 7, 19, 15, true)),
            "left_leg", List.of(MobGeometry.box(-1, 0, -3, 3, 4, 3, 27, 8)),
            "right_leg", List.of(MobGeometry.box(-2, 0, -3, 3, 4, 3, 27, 8, true))
    ));

    final Part body;
    final Part tail;
    final Part head;
    final Part beak;
    final Part left_wing;
    final Part left_wingtip;
    final Part left_wingtip_r1;
    final Part right_wing;
    final Part right_wingtip;
    final Part right_wingtip_r1;
    final Part left_leg;
    final Part right_leg;

    SeagullModel() {
        this.body = new Part("body", 0.0f, 17.4f, -0.5f);
        this.tail = this.body.add(new Part("tail", 0.0f, -1.5f, 4.5f)
                .rotation(-0.3927f, 0.0f, 0.0f));
        this.head = this.body.add(new Part("head", 0.0f, -0.5f, -4.0f));
        this.head.setScale(0.9f, 0.9f, 0.9f);
        this.beak = this.head.add(new Part("beak", 0.0f, -4.0f, -1.5f));
        this.left_wing = this.body.add(new Part("left_wing", 2.0f, -1.5f, -2.5f));
        this.left_wingtip = this.left_wing.add(new Part(null, 1.5f, 0.0f, 8.0f));
        this.left_wingtip_r1 = this.left_wingtip.add(new Part("left_wingtip_r1", -1.0f, 1.0f, -3.0f)
                .rotation(0.2182f, 0.0f, 0.0f));
        this.right_wing = this.body.add(new Part("right_wing", -2.0f, -1.5f, -2.5f));
        this.right_wingtip = this.right_wing.add(new Part(null, -1.5f, 0.0f, 8.0f));
        this.right_wingtip_r1 = this.right_wingtip.add(new Part("right_wingtip_r1", 1.0f, 1.0f, -3.0f)
                .rotation(0.2182f, 0.0f, 0.0f));
        this.left_leg = this.body.add(new Part("left_leg", 1.0f, 2.5f, 2.0f));
        this.right_leg = this.body.add(new Part("right_leg", -1.0f, 2.5f, 2.0f));
        this.init(this.body);
    }

    void setupAnim(EntitySeagull entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float flapSpeed = 0.6f;
        float flapDegree = 0.2f;
        float walkSpeed = 0.8f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float groundProgress = 5f - flyProgress;
        float flapAmount = (entity.prevFlapAmount
                + (entity.flapAmount - entity.prevFlapAmount) * partialTick) * flyProgress * 0.2f;
        float biteProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTick;
        float sitProgress = entity.prevSitProgress
                + (entity.sitProgress - entity.prevSitProgress) * partialTick;
        this.progressPositionPrev(this.body, sitProgress, 0f, 4, 0f, 5f);
        this.progressPositionPrev(this.right_leg, sitProgress, 0f, -4, 0f, 5f);
        this.progressPositionPrev(this.left_leg, sitProgress, 0f, -4, 0f, 5f);
        this.progressRotationPrev(this.head, biteProgress, rad(60), 0, 0, 5f);
        this.progressPositionPrev(this.head, flyProgress, 0f, 1f, -1f, 5f);
        this.progressRotationPrev(this.left_leg, flyProgress, rad(85), 0, 0, 5f);
        this.progressRotationPrev(this.right_leg, flyProgress, rad(85), 0, 0, 5f);
        this.progressRotationPrev(this.right_wing, flyProgress, rad(-90), 0, rad(90), 5f);
        this.progressRotationPrev(this.left_wing, flyProgress, rad(-90), 0, rad(-90), 5f);
        this.progressPositionPrev(this.right_wing, flyProgress, -1f, 0, 2f, 5f);
        this.progressPositionPrev(this.left_wing, flyProgress, 1f, 0, 2f, 5f);
        this.progressPositionPrev(this.right_wingtip, flyProgress, 0, 0, 2, 5f);
        this.progressPositionPrev(this.left_wingtip, flyProgress, 0, 0, 2, 5f);
        this.progressRotationPrev(this.left_wingtip, flyProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.right_wingtip, flyProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(20), 0, 0, 5f);
        if (flyProgress > 0) {
            this.flap(this.left_wing, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, flapAmount);
            this.flap(this.right_wing, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, flapAmount);
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 10, true, ageInTicks, flapAmount);
            this.walk(this.head, flapSpeed, flapDegree * 0.4f, true, 2f, -0.1f, ageInTicks, 1);
            this.walk(this.tail, flapSpeed, flapDegree * 0.6f, true, 3f, 0.1f, ageInTicks, 1);
            this.walk(this.right_leg, flapSpeed, flapDegree * 0.5f, false, 0f, -0.2f, ageInTicks, 1);
            this.walk(this.left_leg, flapSpeed, flapDegree * 0.5f, true, 0f, 0.2f, ageInTicks, 1);
        } else {
            this.bob(this.body, walkSpeed, walkDegree * 1.3f, true, limbSwing, limbSwingAmount);
            this.walk(this.right_leg, walkSpeed, walkDegree * 1.85f, false, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.left_leg, walkSpeed, walkDegree * 1.85f, true, 0f, 0.2f, limbSwing,
                    limbSwingAmount);
            this.walk(this.head, walkSpeed, walkDegree * 0.4f, false, 2f, -0.01f, limbSwing,
                    limbSwingAmount);
            this.flap(this.tail, walkSpeed, walkDegree * 0.5f, false, 1f, 0f, limbSwing,
                    limbSwingAmount);
        }
        this.swing(this.tail, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1);
        this.bob(this.head, idleSpeed * 0.5f, idleDegree * 1.5f, true, ageInTicks, 1);
        this.head.rotateY((float) Math.toRadians(entity.getFlightLookYaw()) * flyProgress * 0.2f);
        this.head.rotateY(netHeadYaw / 57.295776f * groundProgress * 0.2f);
        this.head.rotateX(headPitch / 57.295776f * groundProgress * 0.2f);
    }
}
