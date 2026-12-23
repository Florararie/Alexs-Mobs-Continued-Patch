package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBoneSerpentPart;

import java.util.List;
import java.util.Map;

/** Draws a bone serpent body segment, with the last segment using the tail model. */
final class BoneSerpentPartVisuals extends MobVisuals<EntityBoneSerpentPart, BoneSerpentModel<EntityBoneSerpentPart>> {
    static final Map<String, String> BODY_TEXTURES = Map.of("", "alexsmobs:entity/bone_serpent_mid");
    static final Map<String, String> TAIL_TEXTURES = Map.of("", "alexsmobs:entity/bone_serpent_tail");

    private boolean tail;

    BoneSerpentPartVisuals(EntityBoneSerpentPart entity) {
        super(entity, modelFor(entity.isTail()), geometryFor(entity.isTail()),
                texturesFor(entity.isTail()), keyFor(entity.isTail()),
                1.0f, 1.0f, 0.0f, 0.0f, 0.3f);
        this.tail = entity.isTail();
    }

    private static BoneSerpentModel<EntityBoneSerpentPart> modelFor(boolean tail) {
        return new BoneSerpentModel<>(tail ? BoneSerpentModel.Kind.TAIL : BoneSerpentModel.Kind.BODY);
    }

    private static MobGeometry geometryFor(boolean tail) {
        return tail ? BoneSerpentModel.TAIL_GEOMETRY : BoneSerpentModel.BODY_GEOMETRY;
    }

    private static Map<String, String> texturesFor(boolean tail) {
        return tail ? TAIL_TEXTURES : BODY_TEXTURES;
    }

    private static String keyFor(boolean tail) {
        return tail ? "bone_serpent_part_tail" : "bone_serpent_part";
    }

    @Override
    protected void setupAnim(BoneSerpentModel<EntityBoneSerpentPart> model,
                             EntityBoneSerpentPart entity, float limbSwing, float limbSwingAmount,
                             float ageInTicks, float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityBoneSerpentPart entity) {
        boolean isTail = entity.isTail();
        if (isTail == this.tail) {
            return;
        }
        this.tail = isTail;
        switchModel(modelFor(isTail), keyFor(isTail), geometryFor(isTail),
                texturesFor(isTail), List.of());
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
