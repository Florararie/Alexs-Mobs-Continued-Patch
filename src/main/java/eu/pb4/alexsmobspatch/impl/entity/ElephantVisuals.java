package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityElephant;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Draws the elephant with its mod model, tusk texture, chest and coloured or trader decor
 * layers, held trunk item, sit and stand poses and enlarged baby head, tail and trunk;
 * see {@link MobVisuals}.
 */
final class ElephantVisuals extends MobVisuals<EntityElephant, ElephantModel> {
    static final String[] DECOR_COLORS = {
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"};
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/elephant/elephant",
            "tusks", "alexsmobs:entity/elephant/elephant_tusks");
    static final List<Overlay> OVERLAYS = createOverlays();

    private static List<Overlay> createOverlays() {
        var list = new ArrayList<Overlay>();
        list.add(new Overlay("chest", ElephantModel.GEOMETRY, false));
        var grown = ElephantModel.GEOMETRY.grown(0.5f);
        for (String color : DECOR_COLORS) {
            list.add(new Overlay("decor_" + color, grown, false));
        }
        list.add(new Overlay("decor_trader", grown, false));
        return List.copyOf(list);
    }

    ElephantVisuals(EntityElephant entity) {
        super(entity, new ElephantModel(), ElephantModel.GEOMETRY, TEXTURES, "elephant",
                1.0f, 0.35f, 2.8f, 0.0f, 1.4f, OVERLAYS);
    }

    @Override
    protected void setupAnim(ElephantModel model, EntityElephant entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityElephant entity) {
        return entity.isTusked() && !entity.isBaby() ? "tusks" : "";
    }

    @Override
    protected float scaleOf(EntityElephant entity) {
        return entity.isTusked() ? 1.1f : 1.0f;
    }

    @Override
    protected boolean overlayVisible(String key, EntityElephant entity) {
        if ("chest".equals(key)) {
            return entity.isChested();
        }
        if ("decor_trader".equals(key)) {
            return entity.isTrader();
        }
        if (key.startsWith("decor_")) {
            if (entity.isTrader()) {
                return false;
            }
            DyeColor color = entity.getColor();
            return color != null && key.equals("decor_" + DECOR_COLORS[color.getId()]);
        }
        return false;
    }

    @Override
    protected void onPartRendered(EntityElephant entity, String part, Matrix4f matrix) {
        if (!"trunk2".equals(part)) {
            return;
        }
        var item = entity.getMainHandItem();
        if (item.isEmpty()) {
            return;
        }
        Matrix4f m = new Matrix4f(matrix);
        if (entity.isBaby()) {
            m.translate(0.0f, 0.2f, -0.22f);
        }
        m.translate(0.0f, 1.0f, 0.15f);
        m.rotateX(180.0f * Mth.DEG_TO_RAD);
        m.scale(1.3f, 1.3f, 1.3f);
        this.showExtraItem("held", groundMatrix(m), item);
    }

    @Override
    protected void applyBabyPose(ElephantModel model) {
        model.head.y = -10.0f;
        model.head.setScale(1.5f, 1.5f, 1.5f);
        model.head.setShouldScaleChildren(true);
        model.tail.setScale(1.5f, 1.5f, 1.5f);
        model.trunk1.setScale(0.75f, 0.75f, 0.75f);
        model.trunk1.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(ElephantModel model) {
        model.head.y = model.head.baseY;
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
        model.tail.setScale(1.0f, 1.0f, 1.0f);
        model.trunk1.setScale(1.0f, 1.0f, 1.0f);
        model.trunk1.setShouldScaleChildren(false);
    }
}
