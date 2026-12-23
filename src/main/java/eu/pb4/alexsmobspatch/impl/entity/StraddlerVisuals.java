package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityStraddler;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.Map;

/** Draws the straddler with its mod model and launch animation; see {@link MobVisuals}. */
final class StraddlerVisuals extends MobVisuals<EntityStraddler, StraddlerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/straddler");

    private final StradpoleModel stradpole = new StradpoleModel();

    StraddlerVisuals(EntityStraddler entity) {
        super(entity, new StraddlerModel(), StraddlerModel.GEOMETRY, TEXTURES, "straddler",
                1.2f, 1.0f, 0.0f, 0.0f, 0.6f);
    }

    @Override
    protected void setupAnim(StraddlerModel model, EntityStraddler entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /** RenderStraddler.StradpoleLayer: a stradpole flashes out behind the straddler on launch. */
    @Override
    protected void onPartRendered(EntityStraddler entity, String part, Matrix4f matrix) {
        if (!"body".equals(part)
                || entity.getAnimation() != EntityStraddler.ANIMATION_LAUNCH) {
            return;
        }
        int tick = entity.getAnimationTick();
        if (tick < 7 || tick >= 20) {
            return;
        }
        float back = tick <= 15 ? (tick - 6) * 0.05f : 0.25f;
        var m = new Matrix4f(matrix);
        m.translate(0.0f, -2.5f + back * 0.5f, 0.35f + back);
        var stack = new Matrix4fStack(16);
        stack.mul(m);
        this.stradpole.render(stack, (polePart, parent, poleMatrix) -> {
            if (polePart.geometry != null) {
                showExtraModel("stradpole_" + polePart.geometry, poleMatrix,
                        EntityVisuals.mobPartModel("stradpole", "", polePart.geometry), false, false);
            }
        });
    }
}
