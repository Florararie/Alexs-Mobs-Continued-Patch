package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBoneSerpent;

import java.util.Map;

/** Draws the bone serpent's head. */
final class BoneSerpentVisuals extends MobVisuals<EntityBoneSerpent, BoneSerpentModel<EntityBoneSerpent>> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/bone_serpent_head");

    BoneSerpentVisuals(EntityBoneSerpent entity) {
        super(entity, new BoneSerpentModel<>(BoneSerpentModel.Kind.HEAD),
                BoneSerpentModel.HEAD_GEOMETRY, TEXTURES, "bone_serpent",
                1.0f, 1.0f, 0.0f, 0.0f, 0.3f);
    }

    @Override
    protected void setupAnim(BoneSerpentModel<EntityBoneSerpent> model, EntityBoneSerpent entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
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
