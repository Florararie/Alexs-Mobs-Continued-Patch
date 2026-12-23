package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityStradpole;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelStradpole} on the server: the same part tree, the swimming pitch and the
 * idle, walking and tail poses.
 */
final class StradpoleModel extends MobModel<EntityStradpole> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -4, -4, 8, 8, 8, 0, 0)),
            "hair_left", List.of(MobGeometry.box(0, 0, -3, 9, 0, 8, 0, 17)),
            "hair_right", List.of(MobGeometry.box(-9, 0, -3, 9, 0, 8, 0, 17, true)),
            "tail", List.of(MobGeometry.box(0, -4, 0, 0, 8, 14, 24, 24))
    ));

    final Part body;
    final Part hair_left;
    final Part hair_right;
    final Part tail;

    StradpoleModel() {
        this.body = new Part("body", 0.0f, 20.0f, 0.0f);
        this.hair_left = this.body.add(new Part("hair_left", 4.0f, -4.0f, 0.0f)
                .rotation(0.0f, 0.0f, 1.1345f));
        this.hair_right = this.body.add(new Part("hair_right", -4.0f, -4.0f, 0.0f)
                .rotation(0.0f, 0.0f, -1.1345f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 4.0f));
        this.init(this.body);
    }

    void setupAnim(EntityStradpole entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float walkSpeed = 1.0f;
        float walkDegree = 0.4f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.25f;
        this.flap(this.hair_right, idleSpeed, idleDegree, true, 1f, 0f, ageInTicks, 1f);
        this.flap(this.hair_left, idleSpeed, idleDegree, false, 1f, 0f, ageInTicks, 1f);
        this.flap(this.body, walkSpeed, walkDegree * 0.2f, true, 0f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.body, walkSpeed, walkDegree * 0.4f, true, 2f, 0f, limbSwing, limbSwingAmount);
        this.swing(this.tail, walkSpeed * 1.4f, walkDegree * 2f, false, 2f, 0f,
                limbSwing, limbSwingAmount);
        this.faceTarget(netHeadYaw, headPitch, 1.2f, this.body);
        float swimPitch = entity.prevSwimPitch
                + (entity.swimPitch - entity.prevSwimPitch) * partialTick;
        this.body.rotateX(swimPitch * Mth.DEG_TO_RAD);
    }
}
