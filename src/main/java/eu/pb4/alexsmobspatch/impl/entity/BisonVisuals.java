package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBison;

import java.util.List;
import java.util.Map;

/**
 * Draws the bison with its adult and baby models, its sheared coat and snowy layer; see
 * {@link MobVisuals}.
 */
final class BisonVisuals extends MobVisuals<EntityBison, MobModel<EntityBison>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/bison",
            "sheared", "alexsmobs:entity/bison_sheared");
    static final Map<String, String> BABY_TEXTURES = Map.of(
            "", "alexsmobs:entity/bison_baby");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("snowy", BisonModel.GEOMETRY, false));
    static final List<Overlay> BABY_OVERLAYS = List.of(
            new Overlay("snowy", BisonBabyModel.GEOMETRY, false));

    private final BisonModel adult;
    private final BisonBabyModel baby;
    private boolean activeBaby;

    BisonVisuals(EntityBison entity) {
        this(entity, new BisonModel(), new BisonBabyModel());
    }

    private BisonVisuals(EntityBison entity, BisonModel adult, BisonBabyModel baby) {
        super(entity, entity.isBaby() ? baby : adult,
                entity.isBaby() ? BisonBabyModel.GEOMETRY : BisonModel.GEOMETRY,
                entity.isBaby() ? BABY_TEXTURES : TEXTURES,
                entity.isBaby() ? "bison_baby" : "bison",
                1.0f, 1.0f, 0.0f, 0.0f, 0.8f,
                entity.isBaby() ? BABY_OVERLAYS : OVERLAYS);
        this.adult = adult;
        this.baby = baby;
        this.activeBaby = entity.isBaby();
    }

    @Override
    protected void setupAnim(MobModel<EntityBison> model, EntityBison entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityBison entity) {
        boolean isBaby = entity.isBaby();
        if (isBaby == this.activeBaby) {
            return;
        }
        this.activeBaby = isBaby;
        if (isBaby) {
            switchModel(this.baby, "bison_baby", BisonBabyModel.GEOMETRY, BABY_TEXTURES,
                    BABY_OVERLAYS);
        } else {
            switchModel(this.adult, "bison", BisonModel.GEOMETRY, TEXTURES, OVERLAYS);
        }
    }

    @Override
    protected String variantOf(EntityBison entity) {
        return entity.isSheared() && !entity.isBaby() ? "sheared" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityBison entity) {
        return "snowy".equals(key) && entity.isSnowy();
    }
}
