package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAnaconda;

import java.util.Map;

/** Draws the anaconda head and its sheets, yellow and shedding variants included. */
final class AnacondaVisuals extends MobVisuals<EntityAnaconda, AnacondaModel<EntityAnaconda>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/anaconda",
            "shedding", "alexsmobs:entity/anaconda_shedding",
            "yellow", "alexsmobs:entity/anaconda_yellow",
            "yellow_shedding", "alexsmobs:entity/anaconda_yellow_shedding");

    AnacondaVisuals(EntityAnaconda entity) {
        super(entity, new AnacondaModel<>(AnacondaModel.Kind.HEAD), AnacondaModel.HEAD_GEOMETRY,
                TEXTURES, "anaconda", 1.0f, 1.0f, 0.0f, 0.0f, 0.3f);
    }

    @Override
    protected void setupAnim(AnacondaModel<EntityAnaconda> model, EntityAnaconda entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /** Three ticks of interpolation keep the head smooth between server updates. */
    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }

    /** RenderAnaconda.scale and the vanilla entity scale both apply getScale(). */
    @Override
    protected float scaleOf(EntityAnaconda entity) {
        return entity.getScale();
    }

    @Override
    protected String variantOf(EntityAnaconda entity) {
        return anacondaVariant(entity.isYellow(), entity.isShedding());
    }

    static String anacondaVariant(boolean yellow, boolean shedding) {
        if (yellow && shedding) {
            return "yellow_shedding";
        }
        if (yellow) {
            return "yellow";
        }
        return shedding ? "shedding" : "";
    }
}
