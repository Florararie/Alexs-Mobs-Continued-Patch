package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEnderiophage;

import java.util.List;
import java.util.Map;

/**
 * Draws the enderiophage with its three biome sheets and matching full-bright glow layers, its
 * body scale and missing-eye and passenger poses; see {@link MobVisuals}.
 */
final class EnderiophageVisuals extends MobVisuals<EntityEnderiophage, EnderiophageModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/enderiophage",
            "overworld", "alexsmobs:entity/enderiophage_overworld",
            "nether", "alexsmobs:entity/enderiophage_nether");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("glow", EnderiophageModel.GEOMETRY, true),
            new Overlay("glow_overworld", EnderiophageModel.GEOMETRY, true),
            new Overlay("glow_nether", EnderiophageModel.GEOMETRY, true));

    EnderiophageVisuals(EntityEnderiophage entity) {
        super(entity, new EnderiophageModel(), EnderiophageModel.GEOMETRY, TEXTURES,
                "enderiophage", 0.8f, 1.0f, 0.0f, 0.0f, 0.5f, OVERLAYS);
    }

    @Override
    protected void setupAnim(EnderiophageModel model, EntityEnderiophage entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityEnderiophage entity) {
        return switch (entity.getVariant()) {
            case 1 -> "overworld";
            case 2 -> "nether";
            default -> "";
        };
    }

    @Override
    protected boolean overlayVisible(String key, EntityEnderiophage entity) {
        String variant = this.variantOf(entity);
        if ("glow".equals(key)) {
            return variant.isEmpty();
        }
        if ("glow_overworld".equals(key)) {
            return "overworld".equals(variant);
        }
        if ("glow_nether".equals(key)) {
            return "nether".equals(variant);
        }
        return false;
    }

    @Override
    protected float scaleOf(EntityEnderiophage entity) {
        float phageScale = entity.prevEnderiophageScale
                + (entity.getPhageScale() - entity.prevEnderiophageScale) * 1.0f;
        return 0.8f * phageScale;
    }
}
