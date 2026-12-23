package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCombJelly;

import java.util.List;
import java.util.Map;

/** Draws the comb jelly with its three colours and glowing stripes; see {@link MobVisuals}. */
final class CombJellyVisuals extends MobVisuals<EntityCombJelly, CombJellyModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/comb_jelly_blue",
            "1", "alexsmobs:entity/comb_jelly_green",
            "2", "alexsmobs:entity/comb_jelly_red");

    CombJellyVisuals(EntityCombJelly entity) {
        super(entity, new CombJellyModel(), CombJellyModel.GEOMETRY, TEXTURES, "comb_jelly",
                1.0f, 1.0f, 0.0f, 0.0f, 0.3f,
                List.of(new Overlay("rainbow", CombJellyModel.GEOMETRY.grown(0.05f), true)));
    }

    @Override
    protected void setupAnim(CombJellyModel model, EntityCombJelly entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityCombJelly entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            default -> "";
        };
    }

    @Override
    protected boolean overlayVisible(String key, EntityCombJelly entity) {
        return "rainbow".equals(key);
    }

    @Override
    protected float scaleOf(EntityCombJelly entity) {
        return entity.getJellyScale();
    }
}
