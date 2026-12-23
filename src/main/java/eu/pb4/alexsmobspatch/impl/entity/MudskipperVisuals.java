package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMudskipper;

import java.util.Map;

/** Draws the mudskipper with its mod model, its open-mouth texture and its baby head; see {@link MobVisuals}. */
final class MudskipperVisuals extends MobVisuals<EntityMudskipper, MudskipperModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/mudskipper",
            "spit", "alexsmobs:entity/mudskipper_spit");

    MudskipperVisuals(EntityMudskipper entity) {
        super(entity, new MudskipperModel(), MudskipperModel.GEOMETRY, TEXTURES, "mudskipper",
                1.0f, 0.5f, 1.4f, 0.0f, 0.25f);
    }

    @Override
    protected String variantOf(EntityMudskipper entity) {
        return entity.isMouthOpen() ? "spit" : "";
    }

    @Override
    protected void setupAnim(MudskipperModel model, EntityMudskipper entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(MudskipperModel model) {
        model.head.setScale(1.45f, 1.45f, 1.45f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(MudskipperModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
