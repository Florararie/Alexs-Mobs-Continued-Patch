package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTarantulaHawk;

import java.util.List;

/** The baby tarantula hawk model, ported from the mod's {@code ModelTarantulaHawkBaby}. */
final class TarantulaHawkBabyModel extends MobModel<EntityTarantulaHawk> {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "body", List.of(MobGeometry.box(-4.0f, -3.0f, 0.0f, 8.0f, 6.0f, 15.0f, 0, 0)),
            "head", List.of(MobGeometry.box(-3.5f, -3.0f, -3.0f, 7.0f, 5.0f, 3.0f, 0, 22))));

    final Part body;
    final Part head;

    TarantulaHawkBabyModel() {
        root = new Part(null, 0.0f, 24.0f, 0.0f);
        body = root.add(new Part("body", 0.0f, -3.0f, -7.0f));
        head = body.add(new Part("head", 0.0f, 0.9f, 0.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityTarantulaHawk entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        resetToDefaultPose();
        float walkSpeed = 1.0f;
        float walkDegree = 0.75f;
        float stretch = (float) (Math.sin(limbSwing * 0.25f) * limbSwingAmount) + limbSwingAmount;
        body.setScale(1.0f, 1.0f - stretch * 0.05f, 1.0f + stretch * 0.5f);
        body.z -= stretch * 4.0f;
        walk(head, 0.25f, 0.075f, false, -1, 0, ageInTicks, 1);
        walk(head, walkSpeed, walkDegree * 0.1f, false, -1, 0, limbSwing, limbSwingAmount);
    }
}
