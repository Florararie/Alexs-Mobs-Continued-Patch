package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEnderiophage;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.List;

/**
 * The mod's {@code ModelEnderiophage} on the server: the same part tree, tentacle waving, walking,
 * flying, riding and missing-eye poses, and the eye that follows the nearest player.
 */
final class EnderiophageModel extends MobModel<EntityEnderiophage> {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4, -2, -4, 8, 3, 8, 0, 30)),
            "mouth", List.of(MobGeometry.box(-1, -5, -1, 2, 7, 2, 0, 0)),
            "sheath", List.of(MobGeometry.box(-2, -14, -2, 4, 14, 4, 50, 43)),
            "collar", List.of(MobGeometry.box(-3, -1, -3, 6, 1, 6, 0, 55)),
            "capsid", List.of(MobGeometry.box(-7, -15, -7, 14, 15, 14, 0, 0)),
            "eye", List.of(MobGeometry.box(-3, -3, -3, 6, 6, 6, 43, 0)),
            "tailmid_left", List.of(MobGeometry.box(0, 0, 0, 12, 12, 0, 25, 43)),
            "tailmid_right", List.of(MobGeometry.box(-12, 0, 0, 12, 12, 0, 25, 43, true)),
            "tailback_left", List.of(MobGeometry.box(0, 0, 0, 12, 12, 0, 33, 30)),
            "tailback_right", List.of(MobGeometry.box(-12, 0, 0, 12, 12, 0, 33, 30, true)),
            "tailfront_left", List.of(MobGeometry.box(0, 0, 0, 12, 12, 0, 0, 42)),
            "tailfront_right", List.of(MobGeometry.box(-12, 0, 0, 12, 12, 0, 0, 42, true))
    ));

    final Part root;
    final Part body;
    final Part mouth;
    final Part sheath;
    final Part collar;
    final Part capsid;
    final Part eye;
    final Part tailmid_left;
    final Part tailmid_right;
    final Part tailback_left;
    final Part tailback_right;
    final Part tailfront_left;
    final Part tailfront_right;

    EnderiophageModel() {
        this.root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = this.root.add(new Part("body", 0.0f, -11.0f, 0.0f));
        this.mouth = this.body.add(new Part("mouth", 0.0f, 1.0f, 0.0f));
        this.sheath = this.body.add(new Part("sheath", 0.0f, -2.0f, 0.0f));
        this.collar = this.sheath.add(new Part("collar", 0.0f, -14.0f, 0.0f));
        this.capsid = this.collar.add(new Part("capsid", 0.0f, -1.0f, 0.0f));
        this.eye = this.capsid.add(new Part("eye", 0.0f, -8.0f, 0.0f));
        Part tailmidLeftPivot = this.body.add(new Part(null, 4.0f, -1.0f, 0.0f));
        this.tailmid_left = tailmidLeftPivot.add(new Part("tailmid_left", 0.0f, 0.0f, 0.0f));
        Part tailmidRightPivot = this.body.add(new Part(null, -4.0f, -1.0f, 0.0f));
        this.tailmid_right = tailmidRightPivot.add(new Part("tailmid_right", 0.0f, 0.0f, 0.0f));
        Part tailbackLeftPivot = this.body.add(new Part(null, 4.0f, -1.0f, 4.0f)
                .rotation(0.0f, -0.7854f, 0.0f));
        this.tailback_left = tailbackLeftPivot.add(new Part("tailback_left", 0.0f, 0.0f, 0.0f));
        Part tailbackRightPivot = this.body.add(new Part(null, -4.0f, -1.0f, 4.0f)
                .rotation(0.0f, 0.7854f, 0.0f));
        this.tailback_right = tailbackRightPivot.add(new Part("tailback_right", 0.0f, 0.0f, 0.0f));
        Part tailfrontLeftPivot = this.body.add(new Part(null, 4.0f, -1.0f, -4.0f)
                .rotation(0.0f, 0.6981f, 0.0f));
        this.tailfront_left = tailfrontLeftPivot.add(new Part("tailfront_left", 0.0f, 0.0f, 0.0f));
        Part tailfrontRightPivot = this.body.add(new Part(null, -4.0f, -1.0f, -4.0f)
                .rotation(0.0f, -0.6981f, 0.0f));
        this.tailfront_right = tailfrontRightPivot.add(new Part("tailfront_right", 0.0f, 0.0f, 0.0f));
        this.init(this.root);
    }

    void setupAnim(EntityEnderiophage entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTicks = ageInTicks - entity.tickCount;
        float idleSpeed = 0.25f;
        float idleDegree = 0.1f;
        float walkSpeed = 2f;
        float walkDegree = 0.6f;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTicks;
        float phagePitch = rad(Mth.rotLerp(partialTicks, entity.prevPhagePitch, entity.getPhagePitch()));
        float totalYaw = rad(Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot));
        float tentacleProgress = (5f - limbSwingAmount * 10f) * flyProgress * 0.2f;

        this.bob(this.eye, idleSpeed, idleDegree * -8, false, ageInTicks, 1);
        this.flap(this.tailback_left, idleSpeed, idleDegree, true, -2, 0.5f, ageInTicks, 1);
        this.flap(this.tailback_right, idleSpeed, idleDegree, false, -2, 0.5f, ageInTicks, 1);
        this.walk(this.tailback_left, idleSpeed, idleDegree, false, -2, 0.25f, ageInTicks, 1);
        this.walk(this.tailback_right, idleSpeed, idleDegree, false, -2, 0.25f, ageInTicks, 1);
        this.flap(this.tailmid_left, idleSpeed, idleDegree, true, -2, 0.5f, ageInTicks, 1);
        this.flap(this.tailmid_right, idleSpeed, idleDegree, false, -2, 0.5f, ageInTicks, 1);
        this.flap(this.tailfront_left, idleSpeed, idleDegree, true, -2, 0.5f, ageInTicks, 1);
        this.flap(this.tailfront_right, idleSpeed, idleDegree, false, -2, 0.5f, ageInTicks, 1);
        this.walk(this.tailfront_left, idleSpeed, idleDegree, true, -2, 0.25f, ageInTicks, 1);
        this.walk(this.tailfront_right, idleSpeed, idleDegree, true, -2, 0.25f, ageInTicks, 1);
        this.bob(this.body, idleSpeed, idleDegree * 8, false, ageInTicks, 1);
        this.body.y += 8f;

        if (flyProgress != 5) {
            limbSwingAmount = limbSwingAmount * (1 - flyProgress * 0.2f);
            this.walk(this.sheath, walkSpeed, walkDegree * 0.2f, true, 1, 0.05f, limbSwing,
                    limbSwingAmount);
            this.swing(this.tailfront_right, walkSpeed, walkDegree * -1.2f, false, 0, -0.3f,
                    limbSwing, limbSwingAmount);
            this.swing(this.tailfront_left, walkSpeed, walkDegree * -1.2f, false, 0, 0.3f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailfront_right, walkSpeed, walkDegree * -1.6f, false, 0, -0.2f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailfront_left, walkSpeed, walkDegree * -1.6f, false, 0, 0.2f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailfront_right, walkSpeed, walkDegree * -1.6f, true, 0, 0.3f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailfront_left, walkSpeed, walkDegree * -1.6f, false, 0, -0.3f,
                    limbSwing, limbSwingAmount);

            this.swing(this.tailmid_right, walkSpeed, walkDegree * -1.2f, false, -2.5f, 0.2f,
                    limbSwing, limbSwingAmount);
            this.swing(this.tailmid_left, walkSpeed, walkDegree * -1.2f, false, -2.5f, -0.2f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailmid_right, walkSpeed, walkDegree * -1.6f, false, -2.5f, 0.5f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailmid_left, walkSpeed, walkDegree * -1.6f, false, -2.5f, -0.5f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailmid_right, walkSpeed, walkDegree * -1.6f, true, -2.5f, 0.3f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailmid_left, walkSpeed, walkDegree * -1.6f, false, -2.5f, -0.3f,
                    limbSwing, limbSwingAmount);

            this.swing(this.tailback_right, walkSpeed, walkDegree * -1.2f, false, -5, -0.2f,
                    limbSwing, limbSwingAmount);
            this.swing(this.tailback_left, walkSpeed, walkDegree * -1.2f, false, -5, 0.2f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailback_right, walkSpeed, walkDegree * -1.6f, false, -5, 0.5f,
                    limbSwing, limbSwingAmount);
            this.flap(this.tailback_left, walkSpeed, walkDegree * -1.6f, false, -5, -0.5f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailback_right, walkSpeed, walkDegree * -1.6f, true, -5, 0.3f,
                    limbSwing, limbSwingAmount);
            this.walk(this.tailback_left, walkSpeed, walkDegree * -1.6f, false, -5, -0.3f,
                    limbSwing, limbSwingAmount);
            this.bob(this.body, walkSpeed * 1.5f, walkDegree * 6, false, limbSwing, limbSwingAmount);
            this.progressRotationPrev(this.body, limbSwingAmount, rad(-15), 0, 0, 1f);
            this.progressRotationPrev(this.sheath, limbSwingAmount, rad(-15), 0, 0, 1f);
            this.progressRotationPrev(this.tailfront_left, limbSwingAmount, rad(15), 0, 0, 1f);
            this.progressRotationPrev(this.tailfront_right, limbSwingAmount, rad(15), 0, 0, 1f);
        }

        this.eye.showModel = !entity.isMissingEye();
        if (entity.isPassenger()) {
            this.body.xRot += Mth.HALF_PI;
            this.body.yRot += Mth.HALF_PI * entity.passengerIndex;
            this.sheath.setScale(1f, (float) (0.85f + Math.sin(ageInTicks) * 0.15f), 1f);
            this.collar.y -= (float) (Math.sin(ageInTicks) * 0.15f - 0.15f) * 12f;
            this.capsid.setScale((float) (0.85f + Math.sin(ageInTicks + 2f) * 0.15f),
                    (float) (1f + Math.sin(ageInTicks) * 0.15f),
                    (float) (0.85f + Math.sin(ageInTicks + 2f) * 0.15f));
            this.mouth.y += (Math.sin(ageInTicks) + 1f) * 2f;
            tentacleProgress = -2f;
        } else {
            this.sheath.setScale(1f, 1f, 1f);
            this.capsid.setScale(1f, 1f, 1f);
            this.body.xRot -= phagePitch * flyProgress * 0.2f;
        }
        this.progressPositionPrev(this.body, tentacleProgress, 0, -6, 0, 5f);
        this.progressRotationPrev(this.tailfront_left, tentacleProgress, 0, 0, rad(-45), 5f);
        this.progressRotationPrev(this.tailmid_left, tentacleProgress, 0, 0, rad(-45), 5f);
        this.progressRotationPrev(this.tailback_left, tentacleProgress, 0, 0, rad(-45), 5f);
        this.progressRotationPrev(this.tailfront_right, tentacleProgress, 0, 0, rad(45), 5f);
        this.progressRotationPrev(this.tailmid_right, tentacleProgress, 0, 0, rad(45), 5f);
        this.progressRotationPrev(this.tailback_right, tentacleProgress, 0, 0, rad(45), 5f);

        Player look = entity.level().getNearestPlayer(entity, 32.0);
        if (look != null) {
            Vec3 lookEye = look.getEyePosition(partialTicks);
            Vec3 entityEye = entity.getEyePosition(partialTicks);
            Vec3 diff = lookEye.subtract(entityEye);
            this.eye.yRot += -(float) Mth.atan2(diff.x, diff.z) - totalYaw;
            this.eye.xRot += -Mth.clamp((float) (diff.y * 0.5f),
                    (float) (Math.PI * -0.5f), (float) (Math.PI * 0.5f))
                    + phagePitch * flyProgress * 0.2f;
        }
    }
}
