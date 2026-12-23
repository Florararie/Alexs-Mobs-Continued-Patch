package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityWarpedToad;

import java.util.List;
import java.util.Map;

/** Draws the warped toad with its coats, blinking and glowing glands; see {@link MobVisuals}. */
final class WarpedToadVisuals extends MobVisuals<EntityWarpedToad, WarpedToadModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/warped_toad",
            "blink", "alexsmobs:entity/warped_toad_blink",
            "pepe", "alexsmobs:entity/warped_toad_pepe",
            "pepe_blink", "alexsmobs:entity/warped_toad_pepe_blink");

    WarpedToadVisuals(EntityWarpedToad entity) {
        super(entity, new WarpedToadModel(), WarpedToadModel.GEOMETRY, TEXTURES, "warped_toad",
                1.25f, 0.35f, 2.75f, 0.125f, 0.85f,
                List.of(new Overlay("glow", WarpedToadModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(WarpedToadModel model, EntityWarpedToad entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityWarpedToad entity) {
        if (entity.isBased()) {
            return entity.isBlinking() ? "pepe_blink" : "pepe";
        }
        return entity.isBlinking() ? "blink" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityWarpedToad entity) {
        return !entity.isBased();
    }

    /**
     * The glow sheet changes for the blink. Keeping the same displays and only swapping their
     * model avoids the short-lived second glow copy that appeared at the start of each blink.
     */
    @Override
    protected String overlayLayer(String key, EntityWarpedToad entity) {
        return entity.isBlinking() ? "glow_blink" : "glow";
    }
}
