package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCombJelly;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelCombJelly} on the server: the pulsing body and the way it flops over when
 * it is out of water.
 */
final class CombJellyModel extends MobModel<EntityCombJelly> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5, -2, -5, 10, 15, 10, 0, 0)),
            "inner_body", List.of(MobGeometry.box(-3, -1, -3, 6, 13, 6, 40, 6))
    ));

    final Part body;
    final Part inner_body;

    CombJellyModel() {
        Part root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -13.0f, 0.0f));
        this.inner_body = this.body.add(new Part("inner_body", 0.0f, -3.0f, 0.0f));
        this.init(root);
    }

    void setupAnim(EntityCombJelly entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float partialTick = ageInTicks - entity.tickCount;
        float birdPitch = entity.prevjellyPitch
                + (entity.getJellyPitch() - entity.prevjellyPitch) * partialTick;
        float landProgress = entity.prevOnLandProgress
                + (entity.onLandProgress - entity.prevOnLandProgress) * partialTick;
        float girateSpeed = 0.1f * ageInTicks * (1f - landProgress * 0.2f);
        float widthScale = 0.95f + (float) Math.sin(girateSpeed) * 0.1f;
        float heightScale = 0.95f + (float) Math.cos(girateSpeed) * 0.1f;
        float squishedScale = widthScale - 0.1f * landProgress;
        this.body.setScale(squishedScale, heightScale, widthScale);
        this.inner_body.setScale(squishedScale, heightScale, widthScale);
        this.body.xRot = birdPitch * Mth.DEG_TO_RAD * (1f - landProgress * 0.2f);
        this.body.zRot = landProgress * 0.2f * Mth.HALF_PI;
        this.body.y += landProgress * 1.85f;
        this.body.y += Math.abs(birdPitch * 0.07f);
        this.body.x += landProgress;
        this.bob(this.body, 0.1f, 1f, false, ageInTicks, 1f - landProgress * 0.2f);
    }
}
