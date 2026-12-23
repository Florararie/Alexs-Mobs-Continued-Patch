package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFly;
import org.joml.Matrix4fStack;

import java.util.Map;

/** Draws the fly with its mod model and texture, and shakes it in the Nether; see {@link MobVisuals}. */
final class FlyVisuals extends MobVisuals<EntityFly, FlyModel> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/fly");

    FlyVisuals(EntityFly entity) {
        super(entity, new FlyModel(), FlyModel.GEOMETRY, TEXTURES, "fly",
                1.0f, 0.65f, 0.95f, 0.125f, 0.2f);
    }

    @Override
    protected void setupAnim(FlyModel model, EntityFly entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks);
    }

    /** {@code RenderFly.setupRotations} wobbles the fly while it is in the Nether. */
    @Override
    protected void applyRenderJitter(Matrix4fStack stack) {
        if (!this.entity.isInNether()) {
            return;
        }
        float yaw = (float) (Math.cos((double) this.entity.tickCount * 7.0) * Math.PI * 0.9);
        stack.rotateY((float) Math.toRadians(yaw));
        float vibrate = 0.05f;
        var random = this.entity.getRandom();
        stack.translate((random.nextFloat() - 0.5f) * vibrate, (random.nextFloat() - 0.5f) * vibrate,
                (random.nextFloat() - 0.5f) * vibrate);
    }
}
