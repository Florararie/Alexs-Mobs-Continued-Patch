package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFlyingFish;

import java.util.Map;

/** Draws the flying fish with its mod model and three textures; see {@link MobVisuals}. */
final class FlyingFishVisuals extends MobVisuals<EntityFlyingFish, FlyingFishModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/flying_fish_0",
            "1", "alexsmobs:entity/flying_fish_1",
            "2", "alexsmobs:entity/flying_fish_2");

    FlyingFishVisuals(EntityFlyingFish entity) {
        super(entity, new FlyingFishModel(), FlyingFishModel.GEOMETRY, TEXTURES, "flying_fish",
                0.8f, 1.0f, 0.0f, 0.0f, 0.2f);
    }

    @Override
    protected String variantOf(EntityFlyingFish entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            default -> "";
        };
    }

    @Override
    protected void setupAnim(FlyingFishModel model, EntityFlyingFish entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
