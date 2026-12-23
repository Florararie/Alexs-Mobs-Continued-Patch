package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityDropBear;

import java.util.List;
import java.util.Map;

/** Draws the drop bear with its mod model, texture and glowing eyes; see {@link MobVisuals}. */
final class DropBearVisuals extends MobVisuals<EntityDropBear, DropBearModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/dropbear");

    DropBearVisuals(EntityDropBear entity) {
        super(entity, new DropBearModel(), DropBearModel.GEOMETRY, TEXTURES, "dropbear",
                1.0f, 1.0f, 0.0f, 0.0f, 0.7f,
                List.of(new Overlay("eyes", DropBearModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(DropBearModel model, EntityDropBear entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityDropBear entity) {
        return "eyes".equals(key);
    }
}
