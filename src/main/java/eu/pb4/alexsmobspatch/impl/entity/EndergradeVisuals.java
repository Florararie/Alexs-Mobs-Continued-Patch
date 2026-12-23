package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEndergrade;

import java.util.List;
import java.util.Map;

/** Draws the endergrade with its mod model, coat and saddle; see {@link MobVisuals}. */
final class EndergradeVisuals extends MobVisuals<EntityEndergrade, EndergradeModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/endergrade");

    EndergradeVisuals(EntityEndergrade entity) {
        super(entity, new EndergradeModel(), EndergradeModel.GEOMETRY, TEXTURES, "endergrade",
                1.2f, 0.35f, 2.75f, 0.125f, 0.6f,
                List.of(new Overlay("saddle", EndergradeModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(EndergradeModel model, EntityEndergrade entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityEndergrade entity) {
        return "saddle".equals(key) && entity.isSaddled();
    }

    @Override
    protected void applyBabyPose(EndergradeModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(EndergradeModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
