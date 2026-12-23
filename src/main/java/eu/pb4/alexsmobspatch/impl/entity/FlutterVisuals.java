package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityFlutter;

import java.util.List;
import java.util.Map;

/**
 * Draws the flutter with its flying and potted models, its glowing eyes layer and its baby pose;
 * see {@link MobVisuals}.
 */
final class FlutterVisuals extends MobVisuals<EntityFlutter, MobModel<EntityFlutter>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/flutter");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("eyes", FlutterModel.GEOMETRY, true));
    static final List<Overlay> POTTED_OVERLAYS = List.of(
            new Overlay("eyes", FlutterPottedModel.GEOMETRY, true));

    private final FlutterModel normal;
    private final FlutterPottedModel potted;
    private boolean activePotted;

    FlutterVisuals(EntityFlutter entity) {
        this(entity, new FlutterModel(), new FlutterPottedModel());
    }

    private FlutterVisuals(EntityFlutter entity, FlutterModel normal, FlutterPottedModel potted) {
        super(entity, entity.isPotted() ? potted : normal,
                entity.isPotted() ? FlutterPottedModel.GEOMETRY : FlutterModel.GEOMETRY,
                TEXTURES, entity.isPotted() ? "flutter_potted" : "flutter",
                1.0f, 1.0f, 0.0f, 0.0f, 0.25f,
                entity.isPotted() ? POTTED_OVERLAYS : OVERLAYS);
        this.normal = normal;
        this.potted = potted;
        this.activePotted = entity.isPotted();
    }

    @Override
    protected void setupAnim(MobModel<EntityFlutter> model, EntityFlutter entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityFlutter entity) {
        boolean isPotted = entity.isPotted();
        if (isPotted == this.activePotted) {
            return;
        }
        this.activePotted = isPotted;
        if (isPotted) {
            switchModel(this.potted, "flutter_potted", FlutterPottedModel.GEOMETRY,
                    TEXTURES, POTTED_OVERLAYS);
        } else {
            switchModel(this.normal, "flutter", FlutterModel.GEOMETRY, TEXTURES, OVERLAYS);
        }
    }

    @Override
    protected boolean overlayVisible(String key, EntityFlutter entity) {
        return "eyes".equals(key);
    }
}
