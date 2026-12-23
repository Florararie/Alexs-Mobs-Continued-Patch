package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySoulVulture;

import java.util.List;
import java.util.Map;

/** Draws the soul vulture with its mod model, glow and animated soul flames; see {@link MobVisuals}. */
final class SoulVultureVisuals extends MobVisuals<EntitySoulVulture, SoulVultureModel> {
    static final Map<String, String> TEXTURES = Map.of("",
            "alexsmobs:entity/soul_vulture/soul_vulture");

    SoulVultureVisuals(EntitySoulVulture entity) {
        super(entity, new SoulVultureModel(), SoulVultureModel.GEOMETRY, TEXTURES, "soul_vulture",
                1.0f, 1.0f, 0.0f, 0.0f, 0.3f,
                List.of(new Overlay("glow", SoulVultureModel.GEOMETRY, true),
                        new Overlay("flames0", SoulVultureModel.GEOMETRY, true),
                        new Overlay("flames1", SoulVultureModel.GEOMETRY, true),
                        new Overlay("flames2", SoulVultureModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(SoulVultureModel model, EntitySoulVulture entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntitySoulVulture entity) {
        if ("glow".equals(key)) {
            return true;
        }
        int frame = entity.tickCount / 3 % 3;
        return entity.hasSoulHeart() && ("flames" + frame).equals(key);
    }
}
