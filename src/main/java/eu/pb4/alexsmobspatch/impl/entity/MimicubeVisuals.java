package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityMimicube;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/**
 * Draws the mimicube with its translucent outer shell, its held items and its squish pose; see
 * {@link MobVisuals}. The head armour layer is not ported.
 */
final class MimicubeVisuals extends MobVisuals<EntityMimicube, MimicubeModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/mimicube");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("outer", MimicubeModel.GEOMETRY, false));

    MimicubeVisuals(EntityMimicube entity) {
        super(entity, new MimicubeModel(), MimicubeModel.GEOMETRY, TEXTURES, "mimicube",
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f, OVERLAYS);
    }

    @Override
    protected void setupAnim(MimicubeModel model, EntityMimicube entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityMimicube entity) {
        return "outer".equals(key);
    }

    /** {@code LayerMimicubeHeldItem}: the main and off hand items carried around the inner body. */
    @Override
    protected void onPartRendered(EntityMimicube entity, String part, Matrix4f matrix) {
        if (!"innerbody".equals(part)) {
            return;
        }
        // LayerMimicubeHelmet: the stolen helmet hovers over the inner body, turning into place
        // while the swap progress runs down.
        ItemStack helmet = entity.getItemBySlot(EquipmentSlot.HEAD);
        if (!helmet.isEmpty()) {
            var equippable = helmet.get(net.minecraft.core.component.DataComponents.EQUIPPABLE);
            if (equippable != null && equippable.slot() == EquipmentSlot.HEAD
                    && equippable.assetId().isPresent()) {
                // LayerMimicubeHelmet uses the outer humanoid armour mesh, not the flat icon.
                // The generated head model's cube is 8x8x8 centred 4 pixels above its origin, so
                // lift the origin by four pixels to centre the helmet on the 8x8x8 inner body;
                // then the swap scale and turn pivot around that same inner head centre. The
                // displayed humanoid head mesh already has the outer armour growth baked in, so
                // the mod's idle 1.3x scale made the helmet hang far outside the inner body; a
                // 0.8 fit factor keeps it at about one pixel of overhang per side like the mod's
                // helmet layer while preserving the same scale-in animation.
                float swap = Mth.clamp(Mth.lerp(1.0f, entity.prevHelmetSwapProgress,
                        entity.helmetSwapProgress) * 0.2f, 0.0f, 1.0f);
                var hm = new Matrix4f(matrix);
                hm.translate(0.0f, 4.0f / 16.0f, 0.0f);
                float hs = (1.0f + 0.3f * (1.0f - swap)) * 0.8f;
                hm.scale(hs, hs, hs);
                hm.rotateY((float) Math.toRadians(360.0f * swap));
                var armor = armorDisplayStack(helmet, EquipmentSlot.HEAD);
                if (armor != null) {
                    showExtraItem("helmet", hm, armor, false, false, null,
                            net.minecraft.world.item.ItemDisplayContext.FIXED);
                } else {
                    showExtraItem("helmet", extraItemMatrix(hm), helmet);
                }
            }
        }
        float ageInTicks = entity.tickCount + 1.0f;
        ItemStack right = entity.getMainHandItem();
        ItemStack left = entity.getOffhandItem();
        float rightSwap = Mth.lerp(1.0f, entity.prevRightSwapProgress, entity.rightSwapProgress) * 0.2f;
        float leftSwap = Mth.lerp(1.0f, entity.prevLeftSwapProgress, entity.leftSwapProgress) * 0.2f;
        float attack = Mth.lerp(1.0f, entity.prevAttackProgress, entity.attackProgress);
        double bob1 = Math.cos(ageInTicks * 0.1f) * 0.1f + 0.1f;
        double bob2 = Math.sin(ageInTicks * 0.1f) * 0.1f + 0.1f;
        if (!right.isEmpty()) {
            var m = new Matrix4f(matrix);
            m.translate(-0.5f, (float) (0.1f - bob1), -0.1f);
            float scale = 0.9f * (1.0f - rightSwap);
            m.scale(scale, scale, scale);
            m.rotateX((float) Math.toRadians(180.0f));
            m.rotateY((float) Math.toRadians(180.0f));
            if (right.getItem() instanceof ShieldItem) {
                m.translate(-0.1f, 0.0f, -0.4f);
                m.rotateY((float) Math.toRadians(90.0f));
            }
            m.rotateZ((float) Math.toRadians(-10.0f));
            m.rotateX((float) Math.toRadians(360.0f * rightSwap));
            m.rotateX((float) Math.toRadians(-40.0f * attack));
            showExtraItem("right", extraItemMatrix(m), right, false, false, null,
                    net.minecraft.world.item.ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
        }
        if (!left.isEmpty()) {
            var m = new Matrix4f(matrix);
            m.translate(0.45f, (float) (0.1f - bob2), -0.1f);
            float scale = 0.9f * (1.0f - leftSwap);
            m.scale(scale, scale, scale);
            m.rotateX((float) Math.toRadians(180.0f));
            m.rotateY((float) Math.toRadians(180.0f));
            if (left.getItem() instanceof ShieldItem) {
                m.translate(-0.2f, 0.0f, -0.4f);
                m.rotateY((float) Math.toRadians(90.0f));
            }
            m.rotateZ((float) Math.toRadians(10.0f));
            m.rotateX((float) Math.toRadians(360.0f * leftSwap));
            showExtraItem("left", extraItemMatrix(m), left, false, false, null,
                    net.minecraft.world.item.ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
        }
    }
}
