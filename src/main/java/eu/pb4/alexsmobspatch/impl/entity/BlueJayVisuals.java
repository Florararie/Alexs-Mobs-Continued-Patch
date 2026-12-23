package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBlueJay;

import java.util.List;
import java.util.Map;

/** Draws the blue jay with its mod model, texture and feeding shine; see {@link MobVisuals}. */
final class BlueJayVisuals extends MobVisuals<EntityBlueJay, BlueJayModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/blue_jay");

    BlueJayVisuals(EntityBlueJay entity) {
        super(entity, new BlueJayModel(), BlueJayModel.GEOMETRY, TEXTURES, "blue_jay",
                0.9f, 0.5f, 1.5f, 0.0f, 0.2f,
                List.of(new Overlay("shiny", BlueJayModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(BlueJayModel model, EntityBlueJay entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityBlueJay entity) {
        return "shiny".equals(key) && entity.getFeedTime() > 0;
    }

    @Override
    protected void applyBabyPose(BlueJayModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(BlueJayModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
