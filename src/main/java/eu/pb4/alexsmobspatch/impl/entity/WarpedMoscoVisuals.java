package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityWarpedMosco;

import java.util.List;
import java.util.Map;

/**
 * Draws the warped mosco with its mod model and its flickering full-bright glow layer;
 * see {@link MobVisuals}.
 */
final class WarpedMoscoVisuals extends MobVisuals<EntityWarpedMosco, WarpedMoscoModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/warped_mosco");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("glow", WarpedMoscoModel.GEOMETRY, true));

    WarpedMoscoVisuals(EntityWarpedMosco entity) {
        super(entity, new WarpedMoscoModel(), WarpedMoscoModel.GEOMETRY, TEXTURES,
                "warped_mosco", 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, OVERLAYS);
    }

    @Override
    protected void setupAnim(WarpedMoscoModel model, EntityWarpedMosco entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityWarpedMosco entity) {
        return "glow".equals(key);
    }

    @Override
    protected int overlayColor(String key, EntityWarpedMosco entity) {
        return 0x80FFFF;
    }
}
