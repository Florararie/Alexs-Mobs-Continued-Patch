package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCachalotWhale;

import java.util.Map;

/**
 * Draws the cachalot whale with its albino and sleeping sheets and its baby scale and head; see
 * {@link MobVisuals}.
 */
final class CachalotWhaleVisuals extends MobVisuals<EntityCachalotWhale, CachalotWhaleModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/cachalot/cachalot_whale",
            "sleeping", "alexsmobs:entity/cachalot/cachalot_whale_sleeping",
            "albino", "alexsmobs:entity/cachalot/cachalot_whale_albino",
            "albino_sleeping", "alexsmobs:entity/cachalot/cachalot_whale_albino_sleeping");

    CachalotWhaleVisuals(EntityCachalotWhale entity) {
        super(entity, new CachalotWhaleModel(), CachalotWhaleModel.GEOMETRY, TEXTURES,
                "cachalot_whale", 1.0f, 0.5f, 1.5f, 0.125f, 4.2f);
    }

    @Override
    protected void setupAnim(CachalotWhaleModel model, EntityCachalotWhale entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityCachalotWhale entity) {
        boolean sleeping = entity.isSleeping() || entity.isBeached();
        if (entity.isAlbino()) {
            return sleeping ? "albino_sleeping" : "albino";
        }
        return sleeping ? "sleeping" : "";
    }

    @Override
    protected void applyBabyPose(CachalotWhaleModel model) {
        model.head.setScale(1.25f, 1.25f, 1.25f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CachalotWhaleModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
