package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRhinoceros;

import java.util.List;
import java.util.Map;

/** Draws the rhinoceros with its coats and the tinted potion overlay; see {@link MobVisuals}. */
final class RhinocerosVisuals extends MobVisuals<EntityRhinoceros, RhinocerosModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/rhinoceros",
            "angry", "alexsmobs:entity/rhinoceros_angry");

    RhinocerosVisuals(EntityRhinoceros entity) {
        super(entity, new RhinocerosModel(), RhinocerosModel.GEOMETRY, TEXTURES, "rhinoceros",
                1.1f, 0.5f, 1.3f, 0.0f, 0.9f,
                List.of(new Overlay("potion", RhinocerosModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(RhinocerosModel model, EntityRhinoceros entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityRhinoceros entity) {
        return "potion".equals(key) && entity.getPotionColor() != -1 && !entity.isInvisible();
    }

    @Override
    protected int overlayColor(String key, EntityRhinoceros entity) {
        return entity.getPotionColor() & 0xFFFFFF;
    }

    @Override
    protected String variantOf(EntityRhinoceros entity) {
        return entity.isAngry() ? "angry" : "";
    }

    @Override
    protected void applyBabyPose(RhinocerosModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
        model.horns.showModel = false;
        model.leftArm.setScale(1.0f, 1.3f, 1.0f);
        model.rightArm.setScale(1.0f, 1.3f, 1.0f);
        model.leftLeg.setScale(1.0f, 1.3f, 1.0f);
        model.rightLeg.setScale(1.0f, 1.3f, 1.0f);
    }

    @Override
    protected void clearBabyPose(RhinocerosModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
        model.horns.showModel = true;
        model.leftArm.setScale(1.0f, 1.0f, 1.0f);
        model.rightArm.setScale(1.0f, 1.0f, 1.0f);
        model.leftLeg.setScale(1.0f, 1.0f, 1.0f);
        model.rightLeg.setScale(1.0f, 1.0f, 1.0f);
    }
}
