package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFrilledShark;

import java.util.List;
import java.util.Map;

/** Draws the frilled shark with its kaiju and depressurized coats and glowing teeth; see {@link MobVisuals}. */
final class FrilledSharkVisuals extends MobVisuals<EntityFrilledShark, FrilledSharkModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/frilled_shark",
            "depressurized", "alexsmobs:entity/frilled_shark_depressurized",
            "kaiju", "alexsmobs:entity/frilled_shark_kaiju",
            "kaiju_depressurized", "alexsmobs:entity/frilled_shark_kaiju_depressurized");

    FrilledSharkVisuals(EntityFrilledShark entity) {
        super(entity, new FrilledSharkModel(), FrilledSharkModel.GEOMETRY, TEXTURES,
                "frilled_shark", 0.85f, 1.0f, 0.0f, 0.0f, 0.4f,
                List.of(new Overlay("teeth", FrilledSharkModel.GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(FrilledSharkModel model, EntityFrilledShark entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityFrilledShark entity) {
        if (entity.isKaiju()) {
            return entity.isDepressurized() ? "kaiju_depressurized" : "kaiju";
        }
        return entity.isDepressurized() ? "depressurized" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityFrilledShark entity) {
        return "teeth".equals(key);
    }
}
