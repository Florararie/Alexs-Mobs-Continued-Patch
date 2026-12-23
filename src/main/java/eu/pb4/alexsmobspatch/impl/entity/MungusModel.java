package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMungus;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * The mod's {@code ModelMungus} on the server: the same part tree, swelling sack and eye that
 * tracks the mushroom beam target or the nearest player.
 */
final class MungusModel extends MobModel<EntityMungus> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-6, -16, -4, 12, 16, 8, 0, 0)),
            "hair", List.of(MobGeometry.box(-5, -5, 0, 10, 5, 0, 33, 0)),
            "eye", List.of(MobGeometry.box(-1, -1, 0, 2, 2, 1, 0, 0)),
            "leg_left", List.of(MobGeometry.box(-2, 0, -3, 5, 7, 6, 0, 39)),
            "leg_right", List.of(MobGeometry.box(-3, 0, -3, 5, 7, 6, 0, 25)),
            "nose", List.of(MobGeometry.box(-1, 0, -2, 2, 5, 2, 35, 43)),
            "sack", List.of(MobGeometry.box(-4, -8, 0, 8, 10, 3, 23, 25))
    ));

    final Part root;
    final Part body;
    final Part hair;
    final Part eye;
    final Part leg_left;
    final Part leg_right;
    final Part nose;
    final Part sack;

    MungusModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -7.0f, 0.0f));
        this.hair = this.body.add(new Part("hair", 0.0f, -16.0f, 0.0f));
        this.eye = this.body.add(new Part("eye", 0.0f, -11.0f, -4.1f));
        this.leg_left = this.body.add(new Part("leg_left", 3.0f, 0.0f, 0.0f));
        this.leg_right = this.body.add(new Part("leg_right", -3.0f, 0.0f, 0.0f));
        this.nose = this.body.add(new Part("nose", 0.0f, -9.0f, -4.0f));
        this.sack = this.body.add(new Part("sack", 0.0f, -7.0f, 4.0f));
        this.init(this.root);
    }

    void setupAnim(EntityMungus entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float walkSpeed = 0.7f;
        float walkDegree = 0.6f;
        float idleSpeed = 0.1f;
        float idleDegree = 0.1f;
        float partialTick = ageInTicks - entity.tickCount;
        float swell = Math.min(entity.prevSwellProgress
                + (entity.swellProgress - entity.prevSwellProgress) * partialTick, 10f);
        float glowyBob = (swell * 0.22f) + 0.95f
                + (Mth.cos(ageInTicks * (0.1f + swell * 0.2f)) + 1f) * (0.05f + swell * 0.02f);
        BlockPos targetPos = entity.getBeamTarget();
        Vec3 look = null;
        if (targetPos == null) {
            var player = entity.level().getNearestPlayer(entity, 32.0);
            if (player != null) {
                look = player.getEyePosition(0.0f);
            }
        } else {
            look = Vec3.atCenterOf(targetPos);
        }
        if (look != null) {
            Vec3 eyePos = entity.getEyePosition(0.0f);
            double d0 = look.y - eyePos.y;
            this.eye.y = d0 > 0.0 ? -11.0f : -10.0f;
            Vec3 view = entity.getViewVector(0.0f);
            view = new Vec3(view.x, 0.0, view.z);
            Vec3 side = new Vec3(eyePos.x - look.x, 0.0, eyePos.z - look.z)
                    .normalize().yRot(Mth.PI / 2f);
            double d1 = view.dot(side);
            this.eye.x += Mth.sqrt((float) Math.abs(d1)) * 2.0f * (float) Math.signum(d1);
        }
        this.walk(this.hair, idleSpeed, idleDegree, false, 1f, -0.1f, ageInTicks, 1);
        this.flap(this.nose, idleSpeed, idleDegree, false, 0f, 0f, ageInTicks, 1);
        this.sack.setScale(glowyBob, glowyBob, glowyBob + swell * 0.2f);
        this.sack.z += swell * 0.02f;
        this.progressRotationPrev(this.hair, limbSwingAmount, rad(-23), 0, 0, 1f);
        this.walk(this.leg_right, walkSpeed, walkDegree * 1.1f, true, 1, 0f, limbSwing, limbSwingAmount);
        this.bob(this.leg_right, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.walk(this.leg_left, walkSpeed, walkDegree * 1.1f, false, 1, 0f, limbSwing, limbSwingAmount);
        this.bob(this.leg_left, walkSpeed, walkDegree, false, limbSwing, limbSwingAmount);
        this.flap(this.body, walkSpeed, walkDegree * 0.4f, false, 0.5f, 0, limbSwing, limbSwingAmount);
        this.flap(this.nose, walkSpeed, walkDegree * 0.2f, false, 1f, 0, limbSwing, limbSwingAmount);
        this.bob(this.body, walkSpeed, walkDegree * 3f, true, limbSwing, limbSwingAmount);
    }
}
