package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityUnderminer;

import java.util.List;

/** The underminer's tall form, built from the standard humanoid geometry. */
final class UnderminerHumanoidModel extends UnderminerBaseModel {
    static final MobGeometry GEOMETRY = new MobGeometry(64, 64, MobGeometry.map(
            "head", List.of(MobGeometry.box(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, 0, 0)),
            "body", List.of(MobGeometry.box(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, 16, 16)),
            "right_arm", List.of(
                    MobGeometry.box(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, 40, 16)),
            "left_arm", List.of(
                    MobGeometry.box(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, 40, 16, true)),
            "right_leg", List.of(
                    MobGeometry.box(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, 0, 16)),
            "left_leg", List.of(
                    MobGeometry.box(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, 0, 16, true))));

    UnderminerHumanoidModel() {
        root = new Part(null, 0.0f, 0.0f, 0.0f);
        head = root.add(new Part("head", 0.0f, 0.05f, 0.0f));
        body = root.add(new Part("body", 0.0f, 0.05f, 0.0f));
        rightArm = root.add(new Part("right_arm", -5.0f, 2.05f, 0.0f));
        leftArm = root.add(new Part("left_arm", 5.0f, 2.05f, 0.0f));
        rightLeg = root.add(new Part("right_leg", -1.9f, 12.05f, 0.0f));
        leftLeg = root.add(new Part("left_leg", 1.9f, 12.05f, 0.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityUnderminer entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        setupHumanoidAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
