package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTusklin;

import java.util.List;
import java.util.Map;

/** Draws the tusklin with its mod model, coat, saddle and pig shoes; see {@link MobVisuals}. */
final class TusklinVisuals extends MobVisuals<EntityTusklin, TusklinModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/tusklin");

    TusklinVisuals(EntityTusklin entity) {
        super(entity, new TusklinModel(), TusklinModel.GEOMETRY, TEXTURES, "tusklin",
                1.0f, 0.45f, 1.6f, 0.125f, 1.0f,
                List.of(new Overlay("saddle", TusklinModel.GEOMETRY, false),
                        new Overlay("hooves", TusklinModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(TusklinModel model, EntityTusklin entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityTusklin entity) {
        return switch (key) {
            case "saddle" -> entity.isSaddled();
            case "hooves" -> !entity.getShoeStack().isEmpty();
            default -> false;
        };
    }

    @Override
    protected void applyBabyPose(TusklinModel model) {
        model.ear_left.setScale(2.2f, 2.2f, 2.2f);
        model.ear_right.setScale(2.2f, 2.2f, 2.2f);
        model.head.setScale(1.6f, 1.6f, 1.6f);
        model.head.setShouldScaleChildren(true);
        model.arm_left.setScale(1.0f, 1.4f, 1.0f);
        model.arm_right.setScale(1.0f, 1.4f, 1.0f);
        model.leg_left.setScale(1.0f, 1.4f, 1.0f);
        model.leg_right.setScale(1.0f, 1.4f, 1.0f);
        model.tusk_left.showModel = false;
        model.tusk_right.showModel = false;
    }

    @Override
    protected void clearBabyPose(TusklinModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.ear_left.setScale(1.0f, 1.0f, 1.0f);
        model.ear_right.setScale(1.0f, 1.0f, 1.0f);
        model.arm_left.setScale(1.0f, 1.0f, 1.0f);
        model.arm_right.setScale(1.0f, 1.0f, 1.0f);
        model.leg_left.setScale(1.0f, 1.0f, 1.0f);
        model.leg_right.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
        model.tusk_left.showModel = true;
        model.tusk_right.showModel = true;
    }
}
