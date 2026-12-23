package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityKomodoDragon;

import java.util.List;
import java.util.Map;

/** Draws the komodo dragon with its mod model, saddle and maid outfit; see {@link MobVisuals}. */
final class KomodoDragonVisuals extends MobVisuals<EntityKomodoDragon, KomodoDragonModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/komodo_dragon");
    static final MobGeometry SADDLE_GEOMETRY = KomodoDragonModel.GEOMETRY.grown(0.5f);
    static final MobGeometry MAID_GEOMETRY = KomodoDragonModel.GEOMETRY.grown(0.3f);

    KomodoDragonVisuals(EntityKomodoDragon entity) {
        super(entity, new KomodoDragonModel(), KomodoDragonModel.GEOMETRY, TEXTURES,
                "komodo_dragon", 1.0f, 0.35f, 2.75f, 0.125f, 0.6f,
                List.of(new Overlay("saddle", SADDLE_GEOMETRY, false),
                        new Overlay("maid", MAID_GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(KomodoDragonModel model, EntityKomodoDragon entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityKomodoDragon entity) {
        return switch (key) {
            case "saddle" -> entity.isSaddled();
            case "maid" -> entity.isMaid();
            default -> false;
        };
    }

    @Override
    protected void applyBabyPose(KomodoDragonModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(KomodoDragonModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
