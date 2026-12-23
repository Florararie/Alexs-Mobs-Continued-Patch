package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMoose;

import java.util.List;
import java.util.Map;

/** Draws the moose with its coats, snowy layer, antlers and jostle pose; see {@link MobVisuals}. */
final class MooseVisuals extends MobVisuals<EntityMoose, MooseModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/moose",
            "antlered", "alexsmobs:entity/moose_antlered");

    MooseVisuals(EntityMoose entity) {
        super(entity, new MooseModel(), MooseModel.GEOMETRY, TEXTURES, "moose",
                1.0f, 0.35f, 2.25f, 0.125f, 0.8f,
                List.of(new Overlay("snowy", MooseModel.GEOMETRY, false),
                        new Overlay("snowy_antlered", MooseModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(MooseModel model, EntityMoose entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityMoose entity) {
        return entity.isAntlered() && !entity.isBaby() ? "antlered" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityMoose entity) {
        if (!entity.isSnowy()) {
            return false;
        }
        boolean antlered = entity.isAntlered() && !entity.isBaby();
        return "snowy_antlered".equals(key) ? antlered : !antlered && "snowy".equals(key);
    }

    @Override
    protected void applyBabyPose(MooseModel model) {
        float feet = 1.45f;
        float lift = feet - 1.0f;
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
        model.left_arm.setScale(1.0f, feet, 1.0f);
        model.right_arm.setScale(1.0f, feet, 1.0f);
        model.left_leg.setScale(1.0f, feet, 1.0f);
        model.right_leg.setScale(1.0f, feet, 1.0f);
        model.left_arm.y -= lift;
        model.right_arm.y -= lift;
        model.left_leg.y -= lift;
        model.right_leg.y -= lift;
    }

    @Override
    protected void clearBabyPose(MooseModel model) {
        float feet = 1.45f;
        float lift = feet - 1.0f;
        model.left_arm.y += lift;
        model.right_arm.y += lift;
        model.left_leg.y += lift;
        model.right_leg.y += lift;
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.left_arm.setScale(1.0f, 1.0f, 1.0f);
        model.right_arm.setScale(1.0f, 1.0f, 1.0f);
        model.left_leg.setScale(1.0f, 1.0f, 1.0f);
        model.right_leg.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
