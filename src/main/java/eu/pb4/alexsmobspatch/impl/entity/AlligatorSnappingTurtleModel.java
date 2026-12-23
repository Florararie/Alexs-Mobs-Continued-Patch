package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAlligatorSnappingTurtle;

import java.util.List;

/**
 * The mod's {@code ModelAlligatorSnappingTurtle} on the server: the same part tree, open mouth,
 * bite snap, walking and swimming legs and tail sway.
 */
final class AlligatorSnappingTurtleModel extends MobModel<EntityAlligatorSnappingTurtle> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-7, -6, -8, 14, 6, 16, 0, 22)),
            "arm_left", List.of(MobGeometry.box(-0.5f, -1.5f, -2, 9, 3, 4, 47, 45)),
            "arm_right", List.of(MobGeometry.box(-8.5f, -1.5f, -2, 9, 3, 4, 47, 45, true)),
            "leg_left", List.of(MobGeometry.box(-0.5f, -1.5f, -3, 8, 3, 5, 45, 22)),
            "leg_right", List.of(MobGeometry.box(-7.5f, -1.5f, -3, 8, 3, 5, 45, 22, true)),
            "shell", List.of(MobGeometry.box(-8, -1, -9, 16, 3, 18, 0, 0)),
            "spikes_left", List.of(MobGeometry.box(-4, -1, -8, 7, 2, 16, 0, 45)),
            "spikes_right", List.of(MobGeometry.box(-3, -1, -8, 7, 2, 16, 0, 45, true)),
            "neck", List.of(MobGeometry.box(-3.5f, -3, -3, 7, 5, 3, 51, 9)),
            "head", List.of(MobGeometry.box(-3, -2.25f, -4.95f, 6, 3, 5, 51, 0)),
            "head_inside", List.of(MobGeometry.box(-3, -2.25f, -4.95f, 6, 3, 5, 73, 0)),
            "jaw", List.of(MobGeometry.box(-2.5f, -0.5f, -5, 5, 2, 5, 51, 53)),
            "tail", List.of(MobGeometry.box(-1.5f, -1.5f, 0, 3, 3, 9, 31, 45))
    ));

    final Part root;
    final Part body;
    final Part arm_left;
    final Part arm_right;
    final Part leg_left;
    final Part leg_right;
    final Part shell;
    final Part spikes_left;
    final Part spikes_right;
    final Part neck;
    final Part head;
    final Part head_inside;
    final Part jaw;
    final Part tail;

    AlligatorSnappingTurtleModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, 0.0f, 0.0f));
        this.arm_left = this.body.add(new Part("arm_left", 6.1f, -1.7f, -6.4f)
                .rotation(0.0f, 0.5672f, 0.0436f));
        this.arm_right = this.body.add(new Part("arm_right", -6.1f, -1.7f, -6.4f)
                .rotation(0.0f, -0.5672f, -0.0436f));
        this.leg_left = this.body.add(new Part("leg_left", 6.1f, -1.7f, 6.6f)
                .rotation(0.0f, -0.6109f, 0.0436f));
        this.leg_right = this.body.add(new Part("leg_right", -6.1f, -1.7f, 6.6f)
                .rotation(0.0f, 0.6109f, -0.0436f));
        this.shell = this.body.add(new Part("shell", 0.0f, -6.0f, 0.0f));
        this.spikes_left = this.shell.add(new Part("spikes_left", 4.0f, -2.0f, 0.0f));
        this.spikes_right = this.shell.add(new Part("spikes_right", -4.0f, -2.0f, 0.0f));
        this.neck = this.body.add(new Part("neck", 0.0f, -2.0f, -8.0f));
        this.head = this.neck.add(new Part("head", 0.0f, -0.75f, -3.05f));
        this.head_inside = this.head.add(new Part("head_inside", 0.0f, 0.0f, 0.0f));
        this.head_inside.setScale(0.99f, 0.99f, 0.99f);
        this.jaw = this.head.add(new Part("jaw", 0.0f, 1.15f, 0.15f)
                .rotation(-0.2182f, 0.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -2.5f, 8.0f));
        this.init(this.root);
    }

    void setupAnim(EntityAlligatorSnappingTurtle entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.05f;
        float idleDegree = 0.25f;
        float walkSpeed = entity.isInWater() ? 0.5f : 1f;
        float walkDegree = 0.75f;
        float partialTicks = ageInTicks - entity.tickCount;
        float openProgress = entity.prevOpenMouthProgress
                + (entity.openMouthProgress - entity.prevOpenMouthProgress) * partialTicks;
        float snapProgress = entity.prevAttackProgress
                + (entity.attackProgress - entity.prevAttackProgress) * partialTicks;
        this.progressRotationPrev(this.neck, openProgress, rad(-10), 0, 0, 5f);
        this.progressRotationPrev(this.head, openProgress, rad(-35), 0, 0, 5f);
        this.progressRotationPrev(this.jaw, openProgress, rad(65), 0, 0, 5f);
        this.progressPositionPrev(this.jaw, openProgress, 0, -1, 0, 5f);
        this.progressPositionPrev(this.neck, snapProgress, 0, 0, 0, 5f);
        this.neck.setScale(1 - snapProgress * 0.05f, 1 - snapProgress * 0.05f,
                1 + snapProgress * 0.5f);
        this.head.z -= 1.45f * snapProgress;
        this.progressRotationPrev(this.head, snapProgress, rad(10), 0, 0, 5f);
        this.progressRotationPrev(this.jaw, snapProgress, rad(-10), 0, 0, 5f);
        this.swing(this.tail, idleSpeed, idleDegree * 1.15f, false, 3, 0f, ageInTicks, 1);
        this.swing(this.leg_right, walkSpeed, walkDegree, true, 1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.leg_left, walkSpeed, walkDegree, false, 1, 0f, limbSwing, limbSwingAmount);
        this.swing(this.arm_right, walkSpeed, walkDegree, false, 0, 0.1f, limbSwing,
                limbSwingAmount);
        this.swing(this.arm_left, walkSpeed, walkDegree, true, 0, 0.1f, limbSwing, limbSwingAmount);
        this.swing(this.tail, walkSpeed * 1.35f, walkDegree * 1.15f, false, 3, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.neck, walkSpeed * 0.75f, walkDegree * 0.15f, false, -2, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.head, walkSpeed * 0.75f, walkDegree * 0.15f, false, -2, 0f, limbSwing,
                limbSwingAmount);
    }
}
