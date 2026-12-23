package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGorilla;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

import java.util.Locale;
import java.util.Map;

/** Draws the gorilla with its coats, held item and the "Harambe" halo; see {@link MobVisuals}. */
final class GorillaVisuals extends MobVisuals<EntityGorilla, GorillaModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/gorilla",
            "silverback", "alexsmobs:entity/gorilla_silverback",
            "dk", "alexsmobs:entity/gorilla_dk",
            "funky", "alexsmobs:entity/gorilla_funky");

    GorillaVisuals(EntityGorilla entity) {
        super(entity, new GorillaModel(), GorillaModel.GEOMETRY, TEXTURES, "gorilla",
                1.0f, 1.0f, 0.0f, 0.0f, 0.7f);
    }

    @Override
    protected void setupAnim(GorillaModel model, EntityGorilla entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityGorilla entity) {
        if (entity.isFunkyKong()) {
            return "funky";
        }
        if (entity.isDonkeyKong()) {
            return "dk";
        }
        return entity.isSilverback() ? "silverback" : "";
    }

    @Override
    protected void onPartRendered(EntityGorilla entity, String part, Matrix4f matrix) {
        if ("leftArm".equals(part)) {
            var stack = entity.getMainHandItem();
            if (!stack.isEmpty()) {
                var m = new Matrix4f(matrix);
                m.translate(-0.4f, 0.75f, 0.0f);
                m.rotateY((float) Math.toRadians(-2.5f));
                m.rotateX((float) Math.toRadians(-90.0f));
                if (stack.getItem() instanceof BlockItem) {
                    m.scale(2.0f);
                }
                showExtraItem("held", groundMatrix(m), stack);
            }
        } else if ("head".equals(part) && entity.getName().getString().toLowerCase(Locale.ROOT)
                .contains("harambe")) {
            float bob = 0.1f * (float) Math.sin((entity.tickCount + 1.0f) * 0.1f)
                    + (entity.isBaby() ? 0.2f : 0.0f);
            var m = new Matrix4f(matrix);
            m.translate(0.0f, -0.7f - bob, -0.2f);
            m.rotateX((float) Math.toRadians(90.0f));
            m.scale(1.3f);
            showExtraItem("halo", groundMatrix(m), new ItemStack(AMItemRegistry.HALO.get()));
        }
    }

    /** The mod scales the whole gorilla through its renderer, including the baby size. */
    @Override
    protected float scaleOf(EntityGorilla entity) {
        return entity.getGorillaScale();
    }

    @Override
    protected void applyBabyPose(GorillaModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(GorillaModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
