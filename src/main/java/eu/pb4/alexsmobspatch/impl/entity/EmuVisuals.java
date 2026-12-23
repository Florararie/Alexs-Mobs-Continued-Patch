package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityEmu;

import java.util.Map;

/** Draws the emu with its mod model, its coats and its poses; see {@link MobVisuals}. */
final class EmuVisuals extends MobVisuals<EntityEmu, EmuModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/emu",
            "baby", "alexsmobs:entity/emu_baby",
            "blonde", "alexsmobs:entity/emu_blonde",
            "blonde_baby", "alexsmobs:entity/emu_baby_blonde",
            "blue", "alexsmobs:entity/emu_blue");

    EmuVisuals(EntityEmu entity) {
        super(entity, new EmuModel(), EmuModel.GEOMETRY, TEXTURES, "emu",
                0.85f, 0.35f, 2.8f, 0.0f, 0.45f);
    }

    @Override
    protected String variantOf(EntityEmu entity) {
        if (entity.getVariant() == 2) {
            return entity.isBaby() ? "blonde_baby" : "blonde";
        }
        if (entity.getVariant() == 1 && !entity.isBaby()) {
            return "blue";
        }
        return entity.isBaby() ? "baby" : "";
    }

    @Override
    protected void setupAnim(EmuModel model, EntityEmu entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void applyBabyPose(EmuModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(EmuModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
    }
}
