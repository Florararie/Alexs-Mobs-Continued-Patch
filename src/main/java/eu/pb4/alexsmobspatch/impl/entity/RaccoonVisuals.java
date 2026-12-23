package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityRaccoon;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.LightLayer;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/** Draws the raccoon with its mod model, Rigby coat, glowing eyes, bandana and held item; see {@link MobVisuals}. */
final class RaccoonVisuals extends MobVisuals<EntityRaccoon, RaccoonModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/raccoon",
            "rigby", "alexsmobs:entity/raccoon_rigby");

    RaccoonVisuals(EntityRaccoon entity) {
        super(entity, new RaccoonModel(), RaccoonModel.GEOMETRY, TEXTURES, "raccoon",
                0.75f, 0.5f, 1.5f, 0.0f, 0.4f,
                List.of(new Overlay("eyes", RaccoonModel.GEOMETRY, true),
                        new Overlay("bandana", RaccoonModel.GEOMETRY, false)));
    }

    @Override
    protected void setupAnim(RaccoonModel model, EntityRaccoon entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityRaccoon entity) {
        return entity.isRigby() ? "rigby" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityRaccoon entity) {
        return switch (key) {
            case "eyes" -> eyesGlow(entity);
            case "bandana" -> entity.getColor() != null;
            default -> false;
        };
    }

    @Override
    protected int overlayColor(String key, EntityRaccoon entity) {
        if (!"bandana".equals(key)) {
            return -1;
        }
        DyeColor color = entity.getColor();
        if (color == null) {
            return -1;
        }
        if (entity.hasCustomName() && "jeb_".equals(entity.getName().getString())) {
            int index = entity.tickCount / 25 + entity.getId();
            int count = DyeColor.values().length;
            int first = DyeColor.byId(index % count).getTextureDiffuseColor();
            int second = DyeColor.byId((index + 1) % count).getTextureDiffuseColor();
            float partialTick = 1.0f;
            float f = ((entity.tickCount % 25) + partialTick) / 25.0f;
            float r = (ARGB.red(first) / 255.0f) * (1.0f - f)
                    + (ARGB.red(second) / 255.0f) * f;
            float g = (ARGB.green(first) / 255.0f) * (1.0f - f)
                    + (ARGB.green(second) / 255.0f) * f;
            float b = (ARGB.blue(first) / 255.0f) * (1.0f - f)
                    + (ARGB.blue(second) / 255.0f) * f;
            return pack(r, g, b);
        }
        return color.getTextureDiffuseColor() & 0xFFFFFF;
    }

    private static boolean eyesGlow(EntityRaccoon entity) {
        long roundedTime = entity.level().getOverworldClockTime() % 24000L;
        boolean night = roundedTime >= 13000L && roundedTime <= 22000L;
        BlockPos pos = entity.getLightPosition();
        int sky = entity.level().getBrightness(LightLayer.SKY, pos);
        int block = entity.level().getBrightness(LightLayer.BLOCK, pos);
        int brightness = night ? block : Math.max(sky, block);
        return brightness < 7 && !entity.isRigby();
    }

    private static int pack(float r, float g, float b) {
        int red = Math.max(0, Math.min(255, Math.round(r * 255.0f)));
        int green = Math.max(0, Math.min(255, Math.round(g * 255.0f)));
        int blue = Math.max(0, Math.min(255, Math.round(b * 255.0f)));
        return (red << 16) | (green << 8) | blue;
    }

    @Override
    protected void onPartRendered(EntityRaccoon entity, String part, Matrix4f matrix) {
        boolean inHand = entity.begProgress > 0 || entity.standProgress > 0
                || entity.washProgress > 0;
        if (inHand ? !"arm_right".equals(part) : !"head".equals(part)) {
            return;
        }
        var stack = entity.getMainHandItem();
        if (stack.isEmpty()) {
            return;
        }
        var m = new Matrix4f(matrix);
        if (inHand) {
            m.translate(0.2f, 0.4f, 0.0f);
            m.rotateX((float) Math.toRadians(90.0f * entity.washProgress * 0.2f));
        } else {
            m.translate(0.0f, 0.1f, -0.35f);
        }
        m.rotateY((float) Math.toRadians(-2.5f));
        m.rotateX((float) Math.toRadians(-90.0f));
        showExtraItem("held", groundMatrix(m), stack);
    }

    @Override
    protected void applyBabyPose(RaccoonModel model) {
        model.head.setScale(1.65f, 1.65f, 1.65f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(RaccoonModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
