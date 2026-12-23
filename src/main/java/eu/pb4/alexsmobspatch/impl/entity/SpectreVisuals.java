package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySpectre;

import java.util.List;
import java.util.Map;

/**
 * Draws the spectre with its bone sheet, its glowing eyes, its membrane and its leash layer; see
 * {@link MobVisuals}.
 */
final class SpectreVisuals extends MobVisuals<EntitySpectre, SpectreModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/spectre_bone");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("glow", SpectreModel.GEOMETRY, true),
            new Overlay("membrane", SpectreModel.GEOMETRY, true),
            new Overlay("lead", SpectreModel.GEOMETRY, true));

    SpectreVisuals(EntitySpectre entity) {
        super(entity, new SpectreModel(), SpectreModel.GEOMETRY, TEXTURES, "spectre",
                1.3f, 1.0f, 0.0f, 0.0f, 0.5f, OVERLAYS);
    }

    @Override
    protected void setupAnim(SpectreModel model, EntitySpectre entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean fullBright(EntitySpectre entity) {
        return true;
    }

    @Override
    protected boolean overlayVisible(String key, EntitySpectre entity) {
        if ("glow".equals(key) || "membrane".equals(key)) {
            return true;
        }
        return "lead".equals(key) && entity.isLeashed();
    }
}
