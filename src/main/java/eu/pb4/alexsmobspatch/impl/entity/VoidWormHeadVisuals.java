package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityVoidWorm;

import java.util.List;
import java.util.Map;

/** Draws the void worm head and its full-bright glow layer. */
final class VoidWormHeadVisuals extends MobVisuals<EntityVoidWorm, VoidWormHeadModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/void_worm/void_worm_head");

    VoidWormHeadVisuals(EntityVoidWorm entity) {
        super(entity, new VoidWormHeadModel(), VoidWormHeadModel.GEOMETRY, TEXTURES,
                "void_worm_head", 1.0f, 1.0f, 0.0f, 0.0f, 1.0f,
                List.of(new Overlay("glow", VoidWormHeadModel.GEOMETRY.grown(1.001f), true)));
    }

    @Override
    protected void setupAnim(VoidWormHeadModel model, EntityVoidWorm entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean visible(EntityVoidWorm entity) {
        return super.visible(entity) && entity.getPortalTicks() <= 0;
    }

    @Override
    protected boolean overlayVisible(String key, EntityVoidWorm entity) {
        return "glow".equals(key);
    }

    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }
}
