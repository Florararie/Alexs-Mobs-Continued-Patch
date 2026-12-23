package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityOrca;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelOrca} on the server: the same ten-part killer whale with its swim, wake
 * and bite and tail-swing animations.
 */
final class OrcaModel extends MobModel<EntityOrca> {
    static final MobGeometry GEOMETRY = new MobGeometry(256, 256, MobGeometry.map(
            "body", List.of(MobGeometry.box(-9, -14.6667f, -16.9167f, 18, 16, 33, 0, 0)),
            "fintop", List.of(MobGeometry.box(-1, -16, -1.5f, 2, 18, 8, 0, 0)),
            "fin_left", List.of(MobGeometry.box(-7.5f, -1.5f, -3, 12, 2, 17, 0, 92)),
            "fin_right", List.of(MobGeometry.box(-4.5f, -1.5f, -3, 12, 2, 17, 0, 92, true)),
            "tail1", List.of(MobGeometry.box(-7, -6.75f, 0.5f, 14, 13, 18, 70, 0)),
            "tail2", List.of(MobGeometry.box(-5, -4, 2, 10, 9, 16, 43, 97)),
            "tailend", List.of(MobGeometry.box(-16, -1, -2.5f, 32, 2, 13, 0, 50)),
            "head", List.of(
                    MobGeometry.box(-8, -8, -17, 16, 8, 17, 71, 71),
                    MobGeometry.box(-7, 0, -15, 14, 1, 15, 96, 97)),
            "jaw", List.of(
                    MobGeometry.box(-7, -2, -15, 14, 1, 18, 73, 50),
                    MobGeometry.box(-8, -1, -16, 16, 6, 19, 0, 66))
    ));

    final Part body;
    final Part fintop;
    final Part finLeft;
    final Part finRight;
    final Part tail1;
    final Part tail2;
    final Part tailend;
    final Part head;
    final Part jaw;
    private final MobAnimator animator = new MobAnimator();

    OrcaModel() {
        var root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -1.3333f, -0.0833f));
        this.fintop = this.body.add(new Part("fintop", 0.0f, -14.6667f, -2.4167f))
                .rotation(-0.2182f, 0.0f, 0.0f);
        this.finLeft = this.body.add(new Part("fin_left", 8.5f, -0.1667f, -8.9167f))
                .rotation(-0.6109f, 1.2217f, 0.0f);
        this.finRight = this.body.add(new Part("fin_right", -8.5f, -0.1667f, -8.9167f))
                .rotation(-0.6109f, -1.2217f, 0.0f);
        this.tail1 = this.body.add(new Part("tail1", 0.0f, -5.9167f, 15.5833f));
        this.tail2 = this.tail1.add(new Part("tail2", 0.0f, 0.25f, 16.5f));
        this.tailend = this.tail2.add(new Part("tailend", 0.0f, 0.5f, 16.5f));
        this.head = this.body.add(new Part("head", 0.0f, -5.6667f, -16.9167f));
        this.jaw = this.head.add(new Part("jaw", 0.0f, 1.0f, 0.0f));
        this.init(root);
    }

    private void animate(EntityOrca entity) {
        this.resetToDefaultPose();
        this.animator.update(entity);
        this.animator.setAnimation(EntityOrca.ANIMATION_BITE);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, 0, -5);
        this.animator.rotate(this.head, rad(-25), 0, 0);
        this.animator.rotate(this.jaw, rad(60), 0, 0);
        this.animator.endKeyframe();
        this.animator.resetKeyframe(3);
        this.animator.setAnimation(EntityOrca.ANIMATION_TAILSWING);
        this.animator.startKeyframe(5);
        this.animator.move(this.body, 0, -6, 15);
        this.animator.rotate(this.body, rad(-140), 0, 0);
        this.animator.rotate(this.tail1, rad(-35), 0, 0);
        this.animator.rotate(this.tail2, rad(-35), 0, 0);
        this.animator.rotate(this.tailend, rad(-25), 0, 0);
        this.animator.endKeyframe();
        this.animator.setStaticKeyframe(3);
        this.animator.resetKeyframe(12);
    }

    void setupAnim(EntityOrca entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        this.animate(entity);
        float swimSpeed = 0.2f;
        float swimDegree = 0.4f;
        Part[] tailBoxes = new Part[]{this.tail1, this.tail2, this.tailend};
        this.walk(this.body, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.bob(this.body, swimSpeed, swimDegree * 5f, false, limbSwing, limbSwingAmount);
        this.chainWave(tailBoxes, swimSpeed, swimDegree, 0.2f, limbSwing, limbSwingAmount);
        this.swing(this.finLeft, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.swing(this.finRight, swimSpeed, swimDegree * 0.2f, true, 0f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.finLeft, swimSpeed, swimDegree * 1.4f, true, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.flap(this.finRight, swimSpeed, swimDegree * 1.4f, false, 3f, 0f, limbSwing,
                limbSwingAmount);
        this.body.rotateX(headPitch * Mth.DEG_TO_RAD);
        this.body.rotateY(netHeadYaw * Mth.DEG_TO_RAD);
        var motion = entity.getDeltaMovement();
        if (motion.x * motion.x + motion.z * motion.z > 1.0e-7) {
            this.body.rotateX(-0.05f + -0.05f * Mth.cos(ageInTicks * 0.3f));
            this.tail1.rotateX(-0.1f * Mth.cos(ageInTicks * 0.3f));
            this.tailend.rotateX(-0.2f * Mth.cos(ageInTicks * 0.3f));
        }
    }
}
