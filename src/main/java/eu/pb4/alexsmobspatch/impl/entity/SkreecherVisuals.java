package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySkreecher;

import java.util.List;
import java.util.Map;

/** Draws the skreecher with its mod model, clinging pose and glowing layer; see {@link MobVisuals}. */
final class SkreecherVisuals extends MobVisuals<EntitySkreecher, SkreecherModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/skreecher");

    SkreecherVisuals(EntitySkreecher entity) {
        super(entity, new SkreecherModel(), SkreecherModel.GEOMETRY, TEXTURES, "skreecher",
                1.0f, 1.0f, 0.0f, 0.0f, 0.35f,
                List.of(new Overlay("glow", SkreecherModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(SkreecherModel model, EntitySkreecher entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntitySkreecher entity) {
        return "glow".equals(key);
    }
}
