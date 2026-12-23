package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGiantSquid;

import java.util.List;
import java.util.Map;

/**
 * Draws the giant squid with its mod model, its blue variant and its depressurised skin layer;
 * see {@link MobVisuals}.
 */
final class GiantSquidVisuals extends MobVisuals<EntityGiantSquid, GiantSquidModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/giant_squid",
            "blue", "alexsmobs:entity/giant_squid_blue");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("depressurized", GiantSquidModel.GEOMETRY, false));

    GiantSquidVisuals(EntityGiantSquid entity) {
        super(entity, new GiantSquidModel(), GiantSquidModel.GEOMETRY, TEXTURES, "giant_squid",
                1.0f, 1.0f, 0.0f, 0.0f, 1.0f, OVERLAYS);
    }

    @Override
    protected void setupAnim(GiantSquidModel model, EntityGiantSquid entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityGiantSquid entity) {
        return entity.isBlue() ? "blue" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityGiantSquid entity) {
        return "depressurized".equals(key) && entity.getDepressurization() > 0.05f;
    }
}
