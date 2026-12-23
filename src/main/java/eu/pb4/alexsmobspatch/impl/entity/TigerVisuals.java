package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTiger;
import net.minecraft.world.level.LightLayer;

import java.util.List;
import java.util.Map;

/**
 * Draws the tiger with its mod model, its coat variants, night-vision eyes and enlarged baby
 * head; see {@link MobVisuals}.
 */
final class TigerVisuals extends MobVisuals<EntityTiger, TigerModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/tiger/tiger",
            "angry", "alexsmobs:entity/tiger/tiger_angry",
            "sleeping", "alexsmobs:entity/tiger/tiger_sleeping",
            "white", "alexsmobs:entity/tiger/tiger_white",
            "white_angry", "alexsmobs:entity/tiger/tiger_white_angry",
            "white_sleeping", "alexsmobs:entity/tiger/tiger_white_sleeping");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("eyes", TigerModel.GEOMETRY, true),
            new Overlay("anger_eyes", TigerModel.GEOMETRY, true),
            new Overlay("white_eyes", TigerModel.GEOMETRY, true));

    TigerVisuals(EntityTiger entity) {
        super(entity, new TigerModel(), TigerModel.GEOMETRY, TEXTURES, "tiger",
                1.0f, 0.5f, 1.5f, 0.0f, 0.6f, OVERLAYS);
    }

    @Override
    protected void setupAnim(TigerModel model, EntityTiger entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityTiger entity) {
        boolean white = entity.isWhite();
        if (entity.isSleeping()) {
            return white ? "white_sleeping" : "sleeping";
        }
        if (entity.getRemainingPersistentAngerTime() > 0) {
            return white ? "white_angry" : "angry";
        }
        return white ? "white" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityTiger entity) {
        if (entity.isSleeping()) {
            return false;
        }
        boolean angry = entity.getRemainingPersistentAngerTime() > 0;
        boolean white = entity.isWhite();
        String wanted = angry ? "anger_eyes" : white ? "white_eyes" : "eyes";
        if (!wanted.equals(key)) {
            return false;
        }
        if (angry) {
            return true;
        }
        long dayTime = entity.level().getOverworldClockTime() % 24000L;
        boolean night = dayTime >= 13000L && dayTime <= 22000L;
        var pos = entity.getLightPosition();
        int sky = entity.level().getBrightness(LightLayer.SKY, pos);
        int block = entity.level().getBrightness(LightLayer.BLOCK, pos);
        int brightness = night ? block : Math.max(sky, block);
        return brightness < 7;
    }

    @Override
    protected void applyBabyPose(TigerModel model) {
        model.head.setScale(1.5f, 1.5f, 1.5f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(TigerModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
