package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCosmaw;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the cosmaw with its mod model and glow layer, its held item, its downshift and its
 * enlarged baby eyes; see {@link MobVisuals}.
 */
final class CosmawVisuals extends MobVisuals<EntityCosmaw, CosmawModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/cosmaw");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("glow", CosmawModel.GEOMETRY, true));

    CosmawVisuals(EntityCosmaw entity) {
        super(entity, new CosmawModel(), CosmawModel.GEOMETRY, TEXTURES, "cosmaw",
                1.0f, 0.5f, 1.5f, 0.0f, 0.9f, OVERLAYS);
    }

    @Override
    protected void setupAnim(CosmawModel model, EntityCosmaw entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityCosmaw entity) {
        return "glow".equals(key);
    }

    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        EntityModelTransforms.livingEntityTransform(this.entity, stack,
                matrix -> matrix.translate(0.0f, -0.5f, 0.0f));
    }

    @Override
    protected void onPartRendered(EntityCosmaw entity, String part, Matrix4f matrix) {
        if (!"mouthArm2".equals(part)) {
            return;
        }
        var item = entity.getMainHandItem();
        if (item.isEmpty()) {
            return;
        }
        Matrix4f m = new Matrix4f(matrix);
        m.translate(0.0f, 0.1f, -1.35f);
        m.rotateX(-45.0f * Mth.DEG_TO_RAD);
        m.rotateY(-180.0f * Mth.DEG_TO_RAD);
        m.rotateZ(135.0f * Mth.DEG_TO_RAD);
        m.scale(2.0f);
        this.showExtraItem("held", groundMatrix(m), item);
    }

    @Override
    protected void applyBabyPose(CosmawModel model) {
        model.eyesBase.setScale(1.5f, 1.5f, 1.5f);
        model.eyesBase.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CosmawModel model) {
        model.eyesBase.setScale(1.0f, 1.0f, 1.0f);
        model.eyesBase.setShouldScaleChildren(false);
    }
}
