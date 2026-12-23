package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMurmur;

import java.util.Map;

/** Draws the murmur body, switching to its angry sheet. */
final class MurmurBodyVisuals extends MobVisuals<EntityMurmur, MurmurBodyModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/murmur",
            "angry", "alexsmobs:entity/murmur_angry");

    MurmurBodyVisuals(EntityMurmur entity) {
        super(entity, new MurmurBodyModel(), MurmurBodyModel.GEOMETRY, TEXTURES, "murmur_body",
                0.85f, 1.0f, 0.0f, 0.0f, 0.5f);
    }

    @Override
    protected void setupAnim(MurmurBodyModel model, EntityMurmur entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityMurmur entity) {
        return entity.isAngry() ? "angry" : "";
    }

    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }
}
