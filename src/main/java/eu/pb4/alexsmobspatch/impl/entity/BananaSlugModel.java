package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBananaSlug;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * The mod's {@code ModelBananaSlug} on the server: the sliding body stretch, the antenna sway and
 * the slime trail turning with the slug.
 */
final class BananaSlugModel extends MobModel<EntityBananaSlug> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-2.5f, -2, -4, 5, 4, 7, 18, 23)),
            "goo", List.of(MobGeometry.box(-2.5f, -0.001f, 0, 5, 0, 17, 0, 0)),
            "leftAntenna", List.of(MobGeometry.box(0, -1, -5, 0, 3, 5, 0, 0)),
            "rightAntenna", List.of(MobGeometry.box(0, -1, -5, 0, 3, 5, 0, 0, true)),
            "tail", List.of(MobGeometry.box(-2, -1, 0, 4, 3, 8, 0, 18))
    ));

    final Part body;
    final Part goo;
    final Part leftAntenna;
    final Part rightAntenna;
    final Part tail;

    BananaSlugModel() {
        Part root = new Part(null, 0.0f, 24.0f, 0.0f);
        this.body = root.add(new Part("body", 0.0f, -2.0f, -2.0f));
        this.goo = this.body.add(new Part("goo", 0.0f, 2.0f, 0.0f));
        this.leftAntenna = this.body.add(new Part("leftAntenna", 2.0f, -1.0f, -4.0f)
                .rotation(0.0f, 0.0f, -0.0873f));
        this.rightAntenna = this.body.add(new Part("rightAntenna", -2.0f, -1.0f, -4.0f)
                .rotation(0.0f, 0.0f, 0.0873f));
        this.tail = this.body.add(new Part("tail", 0.0f, 0.0f, 3.0f));
        this.init(root);
    }

    void setupAnim(EntityBananaSlug entity, float limbSwing, float limbSwingAmount,
                   float ageInTicks, float netHeadYaw, float headPitch) {
        this.resetToDefaultPose();
        float idleSpeed = 0.25f;
        float idleDegree = 0.25f;
        float walkSpeed = 1.0f;
        float walkDegree = 0.2f;
        float partialTick = ageInTicks - entity.tickCount;
        this.swing(this.leftAntenna, idleSpeed, idleDegree * 0.2f, true, 1, 0.1f, ageInTicks, 1);
        this.swing(this.rightAntenna, idleSpeed, idleDegree * 0.2f, false, 1, 0.1f, ageInTicks, 1);
        this.walk(this.leftAntenna, idleSpeed, idleDegree * 0.5f, true, 3, 0.1f, ageInTicks, 1);
        this.walk(this.rightAntenna, idleSpeed, idleDegree * 0.5f, true, 3, 0.1f, ageInTicks, 1);
        this.swing(this.tail, walkSpeed, walkDegree, true, 3f, 0f, limbSwing, limbSwingAmount);
        float antennaBack = -0.5f + (float) Math.sin(ageInTicks * idleSpeed + 3) * 0.2f;
        this.leftAntenna.z -= antennaBack;
        this.rightAntenna.z -= antennaBack;
        float stretch1 = (float) (Math.sin(limbSwing * -walkSpeed) * limbSwingAmount)
                + limbSwingAmount;
        float stretch2 = (float) (Math.sin(limbSwing * -walkSpeed + 1f) * limbSwingAmount)
                + limbSwingAmount;
        this.body.setScale(1, 1 - stretch1 * 0.025f, 1 + stretch1 * 0.25f);
        this.tail.setScale(1, 1 - stretch2 * 0.05f, 1 + stretch2 * 0.5f);
        this.body.setShouldScaleChildren(false);
        this.body.z -= stretch1 * 2f;
        this.leftAntenna.z -= stretch1;
        this.rightAntenna.z -= stretch1;
        this.leftAntenna.rotateY(netHeadYaw * 0.6f * Mth.DEG_TO_RAD);
        this.leftAntenna.rotateX(headPitch * 0.3f * Mth.DEG_TO_RAD);
        this.rightAntenna.rotateY(netHeadYaw * 0.6f * Mth.DEG_TO_RAD);
        this.rightAntenna.rotateX(headPitch * 0.3f * Mth.DEG_TO_RAD);
        float yaw = entity.yBodyRotO + (entity.yBodyRot - entity.yBodyRotO) * partialTick;
        float slimeYaw = Mth.wrapDegrees(entity.prevTrailYaw
                + (entity.trailYaw - entity.prevTrailYaw) * partialTick - yaw) * 0.65f;
        this.goo.x = Mth.sin(limbSwing * -walkSpeed - 1f) * limbSwingAmount;
        this.goo.rotateY(rad(slimeYaw));
        this.tail.rotateY(rad(slimeYaw * 0.8f));
        this.goo.setScale(1, 0, 1 + limbSwingAmount);
    }
}
