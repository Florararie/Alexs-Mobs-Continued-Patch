package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCapuchinMonkey;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;

import java.util.Map;

/** Draws the capuchin monkey with its coats, held dart and thrown cobblestone; see {@link MobVisuals}. */
final class CapuchinMonkeyVisuals extends MobVisuals<EntityCapuchinMonkey, CapuchinMonkeyModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/capuchin_monkey_0",
            "1", "alexsmobs:entity/capuchin_monkey_1",
            "2", "alexsmobs:entity/capuchin_monkey_2",
            "3", "alexsmobs:entity/capuchin_monkey_3");

    CapuchinMonkeyVisuals(EntityCapuchinMonkey entity) {
        super(entity, new CapuchinMonkeyModel(), CapuchinMonkeyModel.GEOMETRY, TEXTURES,
                "capuchin_monkey", 0.8f, 0.5f, 1.5f, 0.125f, 0.25f);
    }

    @Override
    protected void setupAnim(CapuchinMonkeyModel model, EntityCapuchinMonkey entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityCapuchinMonkey entity) {
        return switch (entity.getVariant()) {
            case 1 -> "1";
            case 2 -> "2";
            case 3 -> "3";
            default -> "";
        };
    }

    @Override
    protected void onPartRendered(EntityCapuchinMonkey entity, String part, Matrix4f matrix) {
        if (!"arm_right".equals(part)) {
            return;
        }
        boolean throwing = entity.getAnimation() == EntityCapuchinMonkey.ANIMATION_THROW;
        float tick = entity.getAnimationTick() + 1.0f;
        if (entity.hasDart()) {
            float spin = 0.0f;
            if (throwing) {
                spin = entity.getAnimationTick() < 6 ? Math.min(3.0f, tick) * 60.0f
                        : (12.0f - tick) * 30.0f;
            }
            var m = new Matrix4f(matrix);
            m.translate(0.0f, 0.5f, 0.0f);
            m.scale(1.2f);
            m.rotateX((float) Math.toRadians(spin));
            showExtraItem("dart", groundMatrix(m),
                    new ItemStack(AMItemRegistry.ANCIENT_DART.get()));
        } else if (throwing && entity.getAnimationTick() <= 5) {
            var m = new Matrix4f(matrix);
            if (entity.isBaby()) {
                m.translate(-0.4f, 0.75f, 0.0f);
            } else {
                m.translate(0.125f, 0.5f, 0.1f);
            }
            m.rotateY((float) Math.toRadians(-2.5f));
            m.rotateX((float) Math.toRadians(-90.0f));
            showExtraItem("held", groundMatrix(m), new ItemStack(Items.COBBLESTONE));
        }
    }

    @Override
    protected void applyBabyPose(CapuchinMonkeyModel model) {
        model.head.setScale(1.75f, 1.75f, 1.75f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(CapuchinMonkeyModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
