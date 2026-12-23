package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGuster;

import java.util.List;
import java.util.Map;

/** Draws the guster with its variants, googly eyes and glowing eye layer; see {@link MobVisuals}. */
final class GusterVisuals extends MobVisuals<EntityGuster, GusterModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/guster",
            "red", "alexsmobs:entity/guster_red",
            "soul", "alexsmobs:entity/guster_soul",
            "silly", "alexsmobs:entity/guster_silly");

    GusterVisuals(EntityGuster entity) {
        super(entity, new GusterModel(), GusterModel.GEOMETRY, TEXTURES, "guster",
                1.0f, 1.0f, 0.0f, 0.0f, 0.25f,
                List.of(new Overlay("eyes", GusterModel.GEOMETRY, true),
                        new Overlay("eyes_soul", GusterModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(GusterModel model, EntityGuster entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityGuster entity) {
        if (entity.isGooglyEyes()) {
            return "silly";
        }
        return switch (entity.getVariant()) {
            case 1 -> "red";
            case 2 -> "soul";
            default -> "";
        };
    }

    @Override
    protected boolean overlayVisible(String key, EntityGuster entity) {
        if (entity.isGooglyEyes()) {
            return false;
        }
        int variant = entity.getVariant();
        return switch (key) {
            case "eyes" -> variant != 2;
            case "eyes_soul" -> variant == 2;
            default -> false;
        };
    }
}
