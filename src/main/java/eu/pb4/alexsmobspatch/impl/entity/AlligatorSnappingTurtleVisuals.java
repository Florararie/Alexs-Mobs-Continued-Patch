package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityAlligatorSnappingTurtle;

import java.util.List;
import java.util.Map;

/** Draws the alligator snapping turtle with its mod model, texture and moss; see {@link MobVisuals}. */
final class AlligatorSnappingTurtleVisuals
        extends MobVisuals<EntityAlligatorSnappingTurtle, AlligatorSnappingTurtleModel> {
    static final Map<String, String> TEXTURES = Map.of("",
            "alexsmobs:entity/alligator_snapping_turtle");

    AlligatorSnappingTurtleVisuals(EntityAlligatorSnappingTurtle entity) {
        super(entity, new AlligatorSnappingTurtleModel(),
                AlligatorSnappingTurtleModel.GEOMETRY, TEXTURES, "alligator_snapping_turtle",
                1.0f, 0.25f, 4.5f, 0.125f, 0.75f,
                List.of(new Overlay("moss", AlligatorSnappingTurtleModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(AlligatorSnappingTurtleModel model,
                             EntityAlligatorSnappingTurtle entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityAlligatorSnappingTurtle entity) {
        return "moss".equals(key) && entity.getMoss() > 0;
    }

    /** The mod scales the whole turtle by its per-entity turtle scale. */
    @Override
    protected float scaleOf(EntityAlligatorSnappingTurtle entity) {
        float scale = entity.getTurtleScale();
        return scale < 0.01f ? 1.0f : scale;
    }

    @Override
    protected void applyBabyPose(AlligatorSnappingTurtleModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
    }

    @Override
    protected void clearBabyPose(AlligatorSnappingTurtleModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
