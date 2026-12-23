package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySunbird;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/** Draws the sunbird with its mod model and its scorch glow; see {@link MobVisuals}. */
final class SunbirdVisuals extends MobVisuals<EntitySunbird, SunbirdModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/sunbird");

    SunbirdVisuals(EntitySunbird entity) {
        super(entity, new SunbirdModel(), SunbirdModel.GEOMETRY, TEXTURES, "sunbird",
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f,
                List.of(new Overlay("glow", SunbirdModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(SunbirdModel model, EntitySunbird entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntitySunbird entity) {
        return "glow".equals(key) && entity.getScorchProgress(1.0f) > 0.0f;
    }

    /** RenderSunbird.getBlockLightLevel returns 15: the whole bird is drawn full bright. */
    @Override
    protected boolean fullBright(EntitySunbird entity) {
        return true;
    }

    /** RenderSunbird's rotating, camera-facing shine quad. */
    @Override
    protected void renderExtras(EntitySunbird entity) {
        float ageInTicks = entity.tickCount + 1.0f;
        float size = (12.0f + Mth.sin(ageInTicks * 0.3f)) * entity.getScorchProgress(1.0f);
        if (size <= 0.0f) {
            return;
        }
        var m = new Matrix4f()
                .rotateZ((float) Math.toRadians(ageInTicks * 8.0f))
                .scale(size);
        showExtraModel("shine", m, EntityVisuals.modelId("sunbird_shine"), true, true);
    }
}
