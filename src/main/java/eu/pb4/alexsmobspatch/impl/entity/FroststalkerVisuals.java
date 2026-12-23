package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFroststalker;

import java.util.Map;

/** Draws the froststalker with its mod model, its spiked and spike-less coats and its poses; see {@link MobVisuals}. */
final class FroststalkerVisuals extends MobVisuals<EntityFroststalker, FroststalkerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/froststalker",
            "nospikes", "alexsmobs:entity/froststalker_nospikes");

    FroststalkerVisuals(EntityFroststalker entity) {
        super(entity, new FroststalkerModel(), FroststalkerModel.GEOMETRY, TEXTURES,
                "froststalker", 1.0f, 0.5f, 1.5f, 0.0f, 0.4f);
    }

    @Override
    protected String variantOf(EntityFroststalker entity) {
        return entity.hasSpikes() ? "" : "nospikes";
    }

    @Override
    protected void setupAnim(FroststalkerModel model, EntityFroststalker entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(FroststalkerModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
        model.head.setShouldScaleChildren(true);
        model.horn.showModel = false;
    }

    @Override
    protected void clearBabyPose(FroststalkerModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.horn.showModel = true;
    }
}
