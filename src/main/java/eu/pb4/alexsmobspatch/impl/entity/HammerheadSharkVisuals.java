package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityHammerheadShark;

import java.util.Map;

/** Draws the hammerhead shark with its mod model and texture; see {@link MobVisuals}. */
final class HammerheadSharkVisuals extends MobVisuals<EntityHammerheadShark, HammerheadSharkModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/hammerhead_shark");

    HammerheadSharkVisuals(EntityHammerheadShark entity) {
        super(entity, new HammerheadSharkModel(), HammerheadSharkModel.GEOMETRY, TEXTURES,
                "hammerhead_shark", 1.0f, 1.0f, 0.0f, 0.0f, 0.8f);
    }

    @Override
    protected void setupAnim(HammerheadSharkModel model, EntityHammerheadShark entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
}
