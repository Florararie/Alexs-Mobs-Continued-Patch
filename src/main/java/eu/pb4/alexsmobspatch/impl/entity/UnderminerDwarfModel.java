package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityUnderminer;

import java.util.List;

/** The underminer's dwarf model, ported from the mod's {@code ModelUnderminerDwarf}. */
final class UnderminerDwarfModel extends UnderminerBaseModel {
    static final MobGeometry GEOMETRY = new MobGeometry(128, 128, MobGeometry.map(
            "body", List.of(MobGeometry.box(-5.0f, -10.0f, -3.0f, 10.0f, 11.0f, 6.0f, 0, 36)),
            "head", List.of(
                    MobGeometry.box(-5.0f, -8.0f, -5.0f, 10.0f, 8.0f, 9.0f, 30, 24),
                    MobGeometry.box(-5.0f, -8.0f, -5.0f, 10.0f, 8.0f, 9.0f, 0.1f, 0, 15, false)),
            "helmet", List.of(
                    MobGeometry.box(-6.0f, -10.0f, -5.5f, 12.0f, 4.0f, 10.0f, 0.1f, 0, 0, false)),
            "beard", List.of(MobGeometry.box(-5.0f, 0.0f, -1.0f, 10.0f, 9.0f, 2.0f, 0, 54)),
            "left_arm", List.of(MobGeometry.box(-2.0f, -1.0f, -2.5f, 4.0f, 13.0f, 5.0f, 45, 0)),
            "right_arm", List.of(MobGeometry.box(-2.0f, -1.0f, -2.5f, 4.0f, 13.0f, 5.0f,
                    45, 0, true)),
            "left_leg", List.of(MobGeometry.box(-2.0f, -1.0f, -3.0f, 5.0f, 11.0f, 6.0f, 33, 42)),
            "right_leg", List.of(MobGeometry.box(-3.0f, -1.0f, -3.0f, 5.0f, 11.0f, 6.0f,
                    33, 42, true))));

    UnderminerDwarfModel() {
        body = new Part("body", 0.0f, 12.0f, 0.0f);
        root = body;
        head = body.add(new Part("head", 0.0f, -10.02f, 0.0f));
        head.add(new Part("helmet", 0.0f, 0.0f, 0.0f));
        head.add(new Part("beard", 0.0f, 0.1f, -4.1f));
        leftArm = body.add(new Part("left_arm", 7.0f, -9.0f, 0.0f));
        rightArm = body.add(new Part("right_arm", -7.0f, -9.0f, 0.0f));
        leftLeg = body.add(new Part("left_leg", 2.0f, 2.0f, 0.0f));
        rightLeg = body.add(new Part("right_leg", -2.0f, 2.0f, 0.0f));
        init(root);
    }

    @Override
    protected void setupAnim(EntityUnderminer entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        setupHumanoidAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
