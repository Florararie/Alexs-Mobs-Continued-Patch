package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntitySeal;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/** Draws the seal with its coats, held item and crying easter egg; see {@link MobVisuals}. */
final class SealVisuals extends MobVisuals<EntitySeal, SealModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/seal/seal_brown_0",
            "brown_1", "alexsmobs:entity/seal/seal_brown_1",
            "arctic_0", "alexsmobs:entity/seal/seal_arctic_0",
            "arctic_1", "alexsmobs:entity/seal/seal_arctic_1",
            "arctic_baby", "alexsmobs:entity/seal/seal_arctic_baby");

    SealVisuals(EntitySeal entity) {
        super(entity, new SealModel(), SealModel.GEOMETRY, TEXTURES, "seal",
                1.0f, 0.5f, 1.5f, 0.0f, 0.45f,
                List.of(new Overlay("tears", SealModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(SealModel model, EntitySeal entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntitySeal entity) {
        if (entity.isArctic()) {
            if (entity.isBaby()) {
                return "arctic_baby";
            }
            return entity.getVariant() == 1 ? "arctic_1" : "arctic_0";
        }
        return entity.getVariant() == 1 ? "brown_1" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntitySeal entity) {
        return "tears".equals(key) && entity.isTearsEasterEgg();
    }

    /** RenderSeal.renderNameTag's split "he was" easter-egg nameplate. */
    @Override
    protected void renderExtras(EntitySeal entity) {
        if (!entity.isTearsEasterEgg() || !entity.hasCustomName()) {
            return;
        }
        String[] split = entity.getDisplayName().getString(512).split(" ");
        StringBuilder recombined = new StringBuilder();
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (int i = 0; i < split.length; i++) {
            recombined.append(split[i]).append(" ");
            if (recombined.length() > 15 || i == split.length - 1) {
                lines.add(recombined.toString());
                recombined = new StringBuilder();
            }
        }
        var text = Component.literal(String.join("\n", lines)).withStyle(ChatFormatting.WHITE);
        var m = new Matrix4f().translate(0.0f, entity.getBbHeight() + 0.5f, 0.0f);
        showExtraText("tears_name", m, text);
    }

    @Override
    protected void onPartRendered(EntitySeal entity, String part, Matrix4f matrix) {
        if ("head".equals(part)) {
            var stack = entity.getMainHandItem();
            if (!stack.isEmpty()) {
                var m = new Matrix4f(matrix);
                if (entity.isBaby()) {
                    m.translate(0.0f, 0.1f, -0.6f);
                }
                m.translate(-0.1f, 0.15f, -0.6f);
                m.rotateY((float) Math.toRadians(-45.0f));
                m.rotateX((float) Math.toRadians(-90.0f));
                showExtraItem("held", groundMatrix(m), stack);
            }
        }
    }

    @Override
    protected void applyBabyPose(SealModel model) {
        model.head.setScale(1.65f, 1.65f, 1.65f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(SealModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
