package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityManedWolf;

import java.util.Map;

/** Draws the maned wolf with its mod model, dancing, shaking and ear poses; see {@link MobVisuals}. */
final class ManedWolfVisuals extends MobVisuals<EntityManedWolf, ManedWolfModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/maned_wolf",
            "ender", "alexsmobs:entity/maned_wolf_ender");

    ManedWolfVisuals(EntityManedWolf entity) {
        super(entity, new ManedWolfModel(), ManedWolfModel.GEOMETRY, TEXTURES, "maned_wolf",
                0.85f, 0.65f, 1.0f, 0.125f, 0.45f);
    }

    @Override
    protected String variantOf(EntityManedWolf entity) {
        return entity.isEnder() ? "ender" : "";
    }

    @Override
    protected void setupAnim(ManedWolfModel model, EntityManedWolf entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(ManedWolfModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
        model.leftArm.setScale(1.0f, 0.8f, 1.0f);
        model.rightArm.setScale(1.0f, 0.8f, 1.0f);
        model.leftLeg.setScale(1.0f, 0.8f, 1.0f);
        model.rightLeg.setScale(1.0f, 0.8f, 1.0f);
    }

    @Override
    protected void clearBabyPose(ManedWolfModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.leftArm.setScale(1.0f, 1.0f, 1.0f);
        model.rightArm.setScale(1.0f, 1.0f, 1.0f);
        model.leftLeg.setScale(1.0f, 1.0f, 1.0f);
        model.rightLeg.setScale(1.0f, 1.0f, 1.0f);
    }
}
