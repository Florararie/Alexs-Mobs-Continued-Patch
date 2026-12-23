package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityDevilsHolePupfish;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelDevilsHolePupfish} on the server: the same part tree, the land, feeding
 * and swimming poses.
 */
final class DevilsHolePupfishModel extends MobModel<EntityDevilsHolePupfish> {
    static final MobGeometry GEOMETRY = new MobGeometry(32, 32, MobGeometry.map(
            "body", List.of(MobGeometry.box(-1.5f, -2, -5, 3, 4, 9, 0, 0)),
            "bottom_fin", List.of(MobGeometry.box(0, 0, 0, 0, 2, 3, 0, 0)),
            "dorsal_fin", List.of(MobGeometry.box(0, -3, -2, 0, 3, 5, 11, 14)),
            "tail", List.of(MobGeometry.box(0, -3, 0, 0, 6, 5, 0, 14)),
            "left_fin", List.of(MobGeometry.box(0, -1, 0, 0, 2, 2, 0, 14)),
            "right_fin", List.of(MobGeometry.box(0, -1, 0, 0, 2, 2, 0, 14, true))
    ));

    final Part body;
    final Part bottom_fin;
    final Part dorsal_fin;
    final Part tail;
    final Part left_fin;
    final Part right_fin;

    DevilsHolePupfishModel() {
        this.body = new Part("body", 0.0f, 22.0f, 0.0f);
        this.bottom_fin = this.body.add(new Part("bottom_fin", 0.0f, 2.0f, 1.0f));
        this.dorsal_fin = this.body.add(new Part("dorsal_fin", 0.0f, -2.0f, 0.0f));
        this.tail = this.body.add(new Part("tail", 0.0f, -1.0f, 4.0f));
        this.left_fin = this.body.add(new Part("left_fin", 1.5f, 1.0f, -2.0f)
                .rotation(0.0f, 0.48f, 0.0f));
        this.right_fin = this.body.add(new Part("right_fin", -1.5f, 1.0f, -2.0f)
                .rotation(0.0f, -0.48f, 0.0f));
        this.init(this.body);
    }

    void setupAnim(EntityDevilsHolePupfish entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.3f;
        float idleDegree = 0.5f;
        float swimSpeed = 1.0f;
        float swimDegree = 0.5f;
        float partialTick = ageInTicks - entity.tickCount;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        float feedingProgress = entity.prevFeedProgress
                + (entity.feedProgress - entity.prevFeedProgress) * partialTick;
        this.progressRotationPrev(this.dorsal_fin, limbSwingAmount, rad(-20), 0, 0, 1f);
        this.progressPositionPrev(this.dorsal_fin, limbSwingAmount, 0, 0.5f, 0, 1f);
        this.progressRotationPrev(this.bottom_fin, limbSwingAmount, rad(10), 0, 0, 1f);
        this.progressPositionPrev(this.bottom_fin, limbSwingAmount, 0, -0.5f, -0.5f, 1f);
        this.progressRotationPrev(this.body, landProgress, 0, 0, rad(90), 5f);
        this.bob(this.body, idleSpeed, idleDegree, false, ageInTicks, 1f);
        this.swing(this.body, idleSpeed, idleDegree * 0.1f, false, 1f, 0, ageInTicks, 1f);
        this.swing(this.tail, idleSpeed, idleDegree * 0.3f, false, -1f, 0, ageInTicks, 1f);
        this.swing(this.tail, swimSpeed, swimDegree, false, 0, 0, limbSwing, limbSwingAmount);
        this.swing(this.body, swimSpeed, swimDegree * 0.3f, false, 1f, 0, limbSwing, limbSwingAmount);
        this.swing(this.left_fin, swimSpeed, swimDegree, false, 3f, 0.6f, limbSwing, limbSwingAmount);
        this.swing(this.right_fin, swimSpeed, swimDegree, true, 3f, 0.6f, limbSwing, limbSwingAmount);
        this.body.rotateX(headPitch * Mth.DEG_TO_RAD);
        this.body.rotateX(feedingProgress * Mth.cos(ageInTicks * 0.3f) * 0.2f
                * (float) Math.PI * 0.1f);
        this.body.z += feedingProgress * Mth.abs(Mth.sin(ageInTicks * 0.3f));
    }
}
