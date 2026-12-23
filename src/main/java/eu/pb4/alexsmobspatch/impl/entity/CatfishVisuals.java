package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCatfish;

import java.util.List;
import java.util.Map;

/**
 * Draws the catfish with its small, medium and large models and their spitting textures; see
 * {@link MobVisuals}.
 */
final class CatfishVisuals extends MobVisuals<EntityCatfish, MobModel<EntityCatfish>> {
    static final Map<String, String> SMALL_TEXTURES = Map.of(
            "", "alexsmobs:entity/catfish_small",
            "spit", "alexsmobs:entity/catfish_small_spit");
    static final Map<String, String> MEDIUM_TEXTURES = Map.of(
            "", "alexsmobs:entity/catfish_medium",
            "spit", "alexsmobs:entity/catfish_medium_spit");
    static final Map<String, String> LARGE_TEXTURES = Map.of(
            "", "alexsmobs:entity/catfish_large",
            "spit", "alexsmobs:entity/catfish_large_spit");

    private final CatfishSmallModel small;
    private final CatfishMediumModel medium;
    private final CatfishLargeModel large;
    private int activeSize;

    CatfishVisuals(EntityCatfish entity) {
        this(entity, new CatfishSmallModel(), new CatfishMediumModel(), new CatfishLargeModel());
    }

    private CatfishVisuals(EntityCatfish entity, CatfishSmallModel small, CatfishMediumModel medium,
                           CatfishLargeModel large) {
        super(entity, initialModel(entity, small, medium, large), geometryFor(entity),
                texturesFor(entity), keyFor(entity),
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f);
        this.small = small;
        this.medium = medium;
        this.large = large;
        this.activeSize = entity.getCatfishSize();
    }

    private static MobModel<EntityCatfish> initialModel(EntityCatfish entity, CatfishSmallModel small,
                                                        CatfishMediumModel medium,
                                                        CatfishLargeModel large) {
        return switch (entity.getCatfishSize()) {
            case 2 -> large;
            case 1 -> medium;
            default -> small;
        };
    }

    private static String keyFor(EntityCatfish entity) {
        return switch (entity.getCatfishSize()) {
            case 2 -> "catfish_large";
            case 1 -> "catfish_medium";
            default -> "catfish_small";
        };
    }

    private static MobGeometry geometryFor(EntityCatfish entity) {
        return switch (entity.getCatfishSize()) {
            case 2 -> CatfishLargeModel.GEOMETRY;
            case 1 -> CatfishMediumModel.GEOMETRY;
            default -> CatfishSmallModel.GEOMETRY;
        };
    }

    private static Map<String, String> texturesFor(EntityCatfish entity) {
        return switch (entity.getCatfishSize()) {
            case 2 -> LARGE_TEXTURES;
            case 1 -> MEDIUM_TEXTURES;
            default -> SMALL_TEXTURES;
        };
    }

    @Override
    protected void setupAnim(MobModel<EntityCatfish> model, EntityCatfish entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityCatfish entity) {
        int size = entity.getCatfishSize();
        if (size == this.activeSize) {
            return;
        }
        this.activeSize = size;
        switch (size) {
            case 2 -> switchModel(this.large, "catfish_large", CatfishLargeModel.GEOMETRY,
                    LARGE_TEXTURES, List.of());
            case 1 -> switchModel(this.medium, "catfish_medium", CatfishMediumModel.GEOMETRY,
                    MEDIUM_TEXTURES, List.of());
            default -> switchModel(this.small, "catfish_small", CatfishSmallModel.GEOMETRY,
                    SMALL_TEXTURES, List.of());
        }
    }

    @Override
    protected String variantOf(EntityCatfish entity) {
        return entity.isSpitting() ? "spit" : "";
    }
}
