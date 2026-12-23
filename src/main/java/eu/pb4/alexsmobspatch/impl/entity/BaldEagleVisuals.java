package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBaldEagle;

import java.util.List;
import java.util.Map;

/** Draws the bald eagle with its mod model, cap overlay and big-headed baby; see {@link MobVisuals}. */
final class BaldEagleVisuals extends MobVisuals<EntityBaldEagle, BaldEagleModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/bald_eagle");

    BaldEagleVisuals(EntityBaldEagle entity) {
        super(entity, new BaldEagleModel(), BaldEagleModel.GEOMETRY, TEXTURES, "bald_eagle",
                1.0f, 0.5f, 1.5f, 0.0f, 0.3f,
                List.of(new Overlay("hood", BaldEagleModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(BaldEagleModel model, EntityBaldEagle entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityBaldEagle entity) {
        return "hood".equals(key) && entity.hasCap();
    }

    @Override
    protected void applyBabyPose(BaldEagleModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(BaldEagleModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
