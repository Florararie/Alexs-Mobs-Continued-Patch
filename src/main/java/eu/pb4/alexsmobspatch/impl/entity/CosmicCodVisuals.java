package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCosmicCod;

import java.util.List;
import java.util.Map;

/** Draws the cosmic cod with its mod model, coat and glowing eyes; see {@link MobVisuals}. */
final class CosmicCodVisuals extends MobVisuals<EntityCosmicCod, CosmicCodModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/cosmic_cod");

    CosmicCodVisuals(EntityCosmicCod entity) {
        super(entity, new CosmicCodModel(), CosmicCodModel.GEOMETRY, TEXTURES, "cosmic_cod",
                1.0f, 0.5f, 1.5f, 0.0f, 0.25f,
                List.of(new Overlay("eyes", CosmicCodModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(CosmicCodModel model, EntityCosmicCod entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityCosmicCod entity) {
        return "eyes".equals(key);
    }
}
