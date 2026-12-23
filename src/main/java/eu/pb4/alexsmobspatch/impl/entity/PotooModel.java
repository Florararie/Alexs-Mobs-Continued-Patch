package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityPotoo;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelPotoo} on the server: the same part tree, walking, flying, perching,
 * mouth and eye poses.
 */
final class PotooModel extends MobModel<EntityPotoo> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-3.5f, -4, -3, 7, 8, 6, 0, 0)),
            "tail", List.of(MobGeometry.box(-2.5f, 0, -1, 5, 8, 2, 0, 26)),
            "left_wing", List.of(MobGeometry.box(0, -1, -2, 1, 8, 5, 22, 21)),
            "right_wing", List.of(MobGeometry.box(-1, -1, -2, 1, 8, 5, 22, 21, true)),
            "left_foot", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 2, 3, 21, 0)),
            "right_foot", List.of(MobGeometry.box(-1.5f, 0, -2, 3, 2, 3, 21, 0, true)),
            "head", List.of(
                    MobGeometry.box(-3.5f, -4, -6, 7, 4, 6, 0, 15),
                    MobGeometry.box(-3.5f, -0.7f, -6, 7, 0, 6, 21, 9),
                    MobGeometry.box(-0.5f, -1, -7, 1, 2, 1, 0, 0)),
            "left_eye", List.of(MobGeometry.box(-1, -1.5f, -1.5f, 2, 3, 3, 30, 16)),
            "left_pupil", List.of(MobGeometry.box(-1.08f, -0.5f, -0.5f, 2, 1, 1, 21, 16)),
            "right_eye", List.of(MobGeometry.box(-1, -1.5f, -1.5f, 2, 3, 3, 30, 16, true)),
            "right_pupil", List.of(MobGeometry.box(-0.92f, -0.5f, -0.5f, 2, 1, 1, 21, 16, true))
    ));

    final Part body;
    final Part tail;
    final Part left_wing;
    final Part right_wing;
    final Part left_foot;
    final Part right_foot;
    final Part head;
    final Part left_eye;
    final Part left_pupil;
    final Part right_eye;
    final Part right_pupil;

    PotooModel() {
        this.body = new Part("body", 0.0f, 19.0f, 0.0f);
        this.tail = this.body.add(new Part("tail", 0.0f, 4.0f, 2.0f));
        this.left_wing = this.body.add(new Part("left_wing", 3.5f, -2.0f, 0.0f));
        this.right_wing = this.body.add(new Part("right_wing", -3.5f, -2.0f, 0.0f));
        this.left_foot = this.body.add(new Part("left_foot", 2.5f, 3.9f, -2.0f));
        this.right_foot = this.body.add(new Part("right_foot", -2.5f, 3.9f, -2.0f));
        this.head = this.body.add(new Part("head", 0.0f, -4.0f, 3.0f));
        this.left_eye = this.head.add(new Part("left_eye", 4.0f, -2.4f, -4.4f));
        this.left_pupil = this.left_eye.add(new Part("left_pupil", 0.1f, 0.0f, 0.0f));
        this.right_eye = this.head.add(new Part("right_eye", -4.0f, -2.4f, -4.4f));
        this.right_pupil = this.right_eye.add(new Part("right_pupil", -0.1f, 0.0f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntityPotoo entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float flyProgress = entity.prevFlyProgress
                + (entity.flyProgress - entity.prevFlyProgress) * partialTick;
        float perchProgress = entity.prevPerchProgress
                + (entity.perchProgress - entity.prevPerchProgress) * partialTick;
        float mouthProgress = entity.prevMouthProgress
                + (entity.mouthProgress - entity.prevMouthProgress) * partialTick;
        float flapSpeed = 0.8f;
        float flapDegree = 0.2f;
        float walkSpeed = 1.6f;
        float walkDegree = 0.8f;
        float eyeScale = Mth.clamp((15f - entity.getEyeScale(10, partialTick)) / 15f, 0f, 1f);
        this.left_pupil.setScale(0.5f, 1.0f + eyeScale * 2.1f, 1.0f + eyeScale * 2.1f);
        this.left_pupil.x += 0.5f;
        this.right_pupil.setScale(0.5f, 1.0f + eyeScale * 2.1f, 1.0f + eyeScale * 2.1f);
        this.right_pupil.x -= 0.5f;
        if (entity.isSleeping()) {
            this.right_eye.showModel = false;
            this.right_pupil.showModel = false;
            this.left_eye.showModel = false;
            this.left_pupil.showModel = false;
        } else {
            this.right_eye.showModel = true;
            this.right_pupil.showModel = true;
            this.left_eye.showModel = true;
            this.left_pupil.showModel = true;
        }
        float walkAmount = (5f - flyProgress) * 0.2f;
        float walkSwingAmount = limbSwingAmount * walkAmount;

        this.progressRotationPrev(this.body, Math.min(walkSwingAmount, 0.5f), rad(20), 0, 0, 0.5f);
        this.progressRotationPrev(this.left_foot, Math.min(walkSwingAmount, 0.5f), rad(-20), 0, 0, 0.5f);
        this.progressRotationPrev(this.right_foot, Math.min(walkSwingAmount, 0.5f), rad(-20), 0, 0, 0.5f);
        this.progressRotationPrev(this.tail, 5f - perchProgress, rad(85), 0, 0, 5f);
        this.progressRotationPrev(this.body, flyProgress * limbSwingAmount, rad(80), 0, 0, 5f);
        this.progressRotationPrev(this.right_wing, flyProgress, rad(-90), rad(90), 0, 5f);
        this.progressRotationPrev(this.left_wing, flyProgress, rad(-90), rad(-90), 0, 5f);
        this.progressRotationPrev(this.tail, flyProgress, rad(-60), 0, 0, 5f);
        this.progressRotationPrev(this.head, mouthProgress, rad(-70), 0f, 0, 5f);
        this.progressPositionPrev(this.head, mouthProgress, 0f, 0.5f, -0.5f, 5f);
        this.flap(this.body, walkSpeed, walkDegree * 0.2f, true, 0f, 0f, limbSwing, walkSwingAmount);
        if (flyProgress > 0) {
            this.bob(this.body, flapSpeed * 0.5f, flapDegree * 4, true, ageInTicks, 1);
            this.swing(this.right_wing, flapSpeed, flapDegree * 5, true, 0f, 0f, ageInTicks, 1);
            this.swing(this.left_wing, flapSpeed, flapDegree * 5, false, 0f, 0f, ageInTicks, 1);
        }
        this.left_foot.z += 2 * (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.right_foot.z += 2 * (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.left_foot.y += (float) (Math.sin((double) (limbSwing * walkSpeed) - 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
        this.right_foot.y += (float) (Math.sin(-(double) (limbSwing * walkSpeed) + 2.5f)
                * (double) walkSwingAmount * (double) walkDegree
                - (double) (walkSwingAmount * walkDegree));
    }
}
