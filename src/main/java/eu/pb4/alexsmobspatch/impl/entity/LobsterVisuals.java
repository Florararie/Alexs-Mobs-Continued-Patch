package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLobster;

import java.util.Map;

/** Draws the lobster with its mod model and six colour variants; see {@link MobVisuals}. */
final class LobsterVisuals extends MobVisuals<EntityLobster, LobsterModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/lobster_red",
            "1", "alexsmobs:entity/lobster_blue",
            "2", "alexsmobs:entity/lobster_yellow",
            "3", "alexsmobs:entity/lobster_redblue",
            "4", "alexsmobs:entity/lobster_black",
            "5", "alexsmobs:entity/lobster_white");

    LobsterVisuals(EntityLobster entity) {
        super(entity, new LobsterModel(), LobsterModel.GEOMETRY, TEXTURES, "lobster",
                1.0f, 1.0f, 0.0f, 0.0f, 0.25f);
    }

    @Override
    protected String variantOf(EntityLobster entity) {
        int variant = entity.getVariant();
        return variant >= 1 && variant <= 5 ? Integer.toString(variant) : "";
    }

    @Override
    protected void setupAnim(LobsterModel model, EntityLobster entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
