package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRattlesnake;

import java.util.Map;

/** Draws the rattlesnake with its mod model, bite, curl and rattle; see {@link MobVisuals}. */
final class RattlesnakeVisuals extends MobVisuals<EntityRattlesnake, RattlesnakeModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/rattlesnake");

    RattlesnakeVisuals(EntityRattlesnake entity) {
        super(entity, new RattlesnakeModel(), RattlesnakeModel.GEOMETRY, TEXTURES, "rattlesnake",
                1.0f, 0.35f, 2.75f, 0.125f, 0.2f);
    }

    @Override
    protected void setupAnim(RattlesnakeModel model, EntityRattlesnake entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(RattlesnakeModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(RattlesnakeModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
