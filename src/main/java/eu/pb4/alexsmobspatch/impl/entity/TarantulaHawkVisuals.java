package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTarantulaHawk;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the tarantula hawk with its adult and baby models, its angry and Nether coats, its drag
 * turn and its scared shake; see {@link MobVisuals}.
 */
final class TarantulaHawkVisuals extends MobVisuals<EntityTarantulaHawk, MobModel<EntityTarantulaHawk>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/tarantula_hawk",
            "angry", "alexsmobs:entity/tarantula_hawk_angry",
            "nether", "alexsmobs:entity/tarantula_hawk_nether",
            "nether_angry", "alexsmobs:entity/tarantula_hawk_nether_angry");
    static final Map<String, String> BABY_TEXTURES = Map.of(
            "", "alexsmobs:entity/tarantula_hawk_baby");

    private final TarantulaHawkModel adult;
    private final TarantulaHawkBabyModel baby;
    private boolean activeBaby;

    TarantulaHawkVisuals(EntityTarantulaHawk entity) {
        this(entity, new TarantulaHawkModel(), new TarantulaHawkBabyModel());
    }

    private TarantulaHawkVisuals(EntityTarantulaHawk entity, TarantulaHawkModel adult,
                                 TarantulaHawkBabyModel baby) {
        super(entity, entity.isBaby() ? baby : adult,
                entity.isBaby() ? TarantulaHawkBabyModel.GEOMETRY : TarantulaHawkModel.GEOMETRY,
                entity.isBaby() ? BABY_TEXTURES : TEXTURES,
                entity.isBaby() ? "tarantula_hawk_baby" : "tarantula_hawk",
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f);
        this.adult = adult;
        this.baby = baby;
        this.activeBaby = entity.isBaby();
    }

    @Override
    protected void setupAnim(MobModel<EntityTarantulaHawk> model, EntityTarantulaHawk entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityTarantulaHawk entity) {
        boolean isBaby = entity.isBaby();
        if (isBaby == this.activeBaby) {
            return;
        }
        this.activeBaby = isBaby;
        if (isBaby) {
            switchModel(this.baby, "tarantula_hawk_baby", TarantulaHawkBabyModel.GEOMETRY,
                    BABY_TEXTURES, List.of());
        } else {
            switchModel(this.adult, "tarantula_hawk", TarantulaHawkModel.GEOMETRY, TEXTURES,
                    List.of());
        }
    }

    @Override
    protected String variantOf(EntityTarantulaHawk entity) {
        if (entity.isBaby()) {
            return "";
        }
        if (entity.isNether()) {
            return entity.isAngry() ? "nether_angry" : "nether";
        }
        return entity.isAngry() ? "angry" : "";
    }

    /** {@code RenderTarantulaHawk.scale} plus the vanilla scared shake. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        float bodyYaw = EntityValueExtraction.getBodyYaw(this.entity);
        if (this.entity.isScared()) {
            bodyYaw += (float) (Math.cos((double) this.entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        EntityModelTransforms.livingEntityTransform(this.entity, stack, bodyYaw, matrix -> {
            if (!this.entity.isBaby()) {
                matrix.scale(0.9f);
                matrix.rotateY((float) Math.toRadians(this.entity.dragProgress * 180.0f * 0.2f));
            }
        });
    }
}
