package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeaBear;

import java.util.Map;

/** Draws the sea bear with its mod model and swimming, pointing and swiping poses; see {@link MobVisuals}. */
final class SeaBearVisuals extends MobVisuals<EntitySeaBear, SeaBearModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/sea_bear");

    SeaBearVisuals(EntitySeaBear entity) {
        super(entity, new SeaBearModel(), SeaBearModel.GEOMETRY, TEXTURES, "sea_bear",
                1.0f, 1.0f, 0.0f, 0.0f, 1.2f);
    }

    @Override
    protected void setupAnim(SeaBearModel model, EntitySeaBear entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
