package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityBlobfish;

import java.util.List;
import java.util.Map;

/**
 * Draws the blobfish with its normal and depressurised models, its squish pose and its per-entity
 * scale; see {@link MobVisuals}.
 */
final class BlobfishVisuals extends MobVisuals<EntityBlobfish, MobModel<EntityBlobfish>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/blobfish");
    static final Map<String, String> DEPRESSURIZED_TEXTURES = Map.of(
            "", "alexsmobs:entity/blobfish_depressurized");

    private final BlobfishModel normal;
    private final BlobfishDepressurizedModel depressurized;
    private boolean activeDepressurized;

    BlobfishVisuals(EntityBlobfish entity) {
        this(entity, new BlobfishModel(), new BlobfishDepressurizedModel());
    }

    private BlobfishVisuals(EntityBlobfish entity, BlobfishModel normal,
                            BlobfishDepressurizedModel depressurized) {
        super(entity, entity.isDepressurized() ? depressurized : normal,
                entity.isDepressurized() ? BlobfishDepressurizedModel.GEOMETRY
                        : BlobfishModel.GEOMETRY,
                entity.isDepressurized() ? DEPRESSURIZED_TEXTURES : TEXTURES,
                entity.isDepressurized() ? "blobfish_depressurized" : "blobfish",
                1.0f, 1.0f, 0.0f, 0.0f, 0.35f);
        this.normal = normal;
        this.depressurized = depressurized;
        this.activeDepressurized = entity.isDepressurized();
    }

    @Override
    protected void setupAnim(MobModel<EntityBlobfish> model, EntityBlobfish entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityBlobfish entity) {
        boolean value = entity.isDepressurized();
        if (value == this.activeDepressurized) {
            return;
        }
        this.activeDepressurized = value;
        if (value) {
            switchModel(this.depressurized, "blobfish_depressurized",
                    BlobfishDepressurizedModel.GEOMETRY, DEPRESSURIZED_TEXTURES, List.of());
        } else {
            switchModel(this.normal, "blobfish", BlobfishModel.GEOMETRY, TEXTURES, List.of());
        }
    }

    @Override
    protected float scaleOf(EntityBlobfish entity) {
        return entity.getBlobfishScale();
    }
}
