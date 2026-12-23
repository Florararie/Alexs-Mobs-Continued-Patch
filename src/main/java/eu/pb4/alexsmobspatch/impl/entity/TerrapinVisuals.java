package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityTerrapin;
import com.github.alexthe666.alexsmobs.entity.util.TerrapinTypes;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the terrapin with its mod model, six painted textures, Koopa name variant, tinted shell
 * and skin patterns and its own spinning, retreating and upside-down transform; see
 * {@link MobVisuals}.
 */
final class TerrapinVisuals extends MobVisuals<EntityTerrapin, TerrapinModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/terrapin/terrapin_green",
            "black", "alexsmobs:entity/terrapin/terrapin_black",
            "brown", "alexsmobs:entity/terrapin/terrapin_brown",
            "koopa", "alexsmobs:entity/terrapin/terrapin_koopa",
            "painted", "alexsmobs:entity/terrapin/terrapin_painted",
            "red_eared", "alexsmobs:entity/terrapin/terrapin_red_eared",
            "overlay", "alexsmobs:entity/terrapin/overlay/terrapin_with_overlays");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("tint", TerrapinModel.GEOMETRY, false),
            new Overlay("shell0", TerrapinModel.GEOMETRY, false),
            new Overlay("shell1", TerrapinModel.GEOMETRY, false),
            new Overlay("shell2", TerrapinModel.GEOMETRY, false),
            new Overlay("shell3", TerrapinModel.GEOMETRY, false),
            new Overlay("shell4", TerrapinModel.GEOMETRY, false),
            new Overlay("shell5", TerrapinModel.GEOMETRY, false),
            new Overlay("skin0", TerrapinModel.GEOMETRY, false),
            new Overlay("skin1", TerrapinModel.GEOMETRY, false),
            new Overlay("skin2", TerrapinModel.GEOMETRY, false),
            new Overlay("skin3", TerrapinModel.GEOMETRY, false));

    TerrapinVisuals(EntityTerrapin entity) {
        super(entity, new TerrapinModel(), TerrapinModel.GEOMETRY, TEXTURES, "terrapin",
                1.0f, 0.5f, 1.5f, 0.0f, 0.3f, OVERLAYS);
    }

    @Override
    protected void setupAnim(TerrapinModel model, EntityTerrapin entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityTerrapin entity) {
        if (entity.isKoopa()) {
            return "koopa";
        }
        return switch (entity.getTurtleType()) {
            case BLACK -> "black";
            case BROWN -> "brown";
            case KOOPA -> "koopa";
            case PAINTED -> "painted";
            case RED_EARED -> "red_eared";
            case OVERLAY -> "overlay";
            default -> "";
        };
    }

    @Override
    protected boolean overlayVisible(String key, EntityTerrapin entity) {
        if (entity.getTurtleType() != TerrapinTypes.OVERLAY || entity.isKoopa()) {
            return false;
        }
        if ("tint".equals(key)) {
            return true;
        }
        if (key.startsWith("shell")) {
            return entity.getShellType() % 6 == key.charAt(5) - '0';
        }
        if (key.startsWith("skin")) {
            return entity.getSkinType() % 4 == key.charAt(4) - '0';
        }
        return false;
    }

    @Override
    protected int overlayColor(String key, EntityTerrapin entity) {
        if ("tint".equals(key)) {
            return entity.getTurtleColor() & 0xFFFFFF;
        }
        if (key.startsWith("shell")) {
            return entity.getShellColor() & 0xFFFFFF;
        }
        if (key.startsWith("skin")) {
            return entity.getSkinColor() & 0xFFFFFF;
        }
        return -1;
    }

    /** {@code RenderTerrapin.setupRotations}: the mod replaces the whole living rotation. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity),
                1.0f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityTerrapin entity, Matrix4fStack stack, float rotationYaw,
                                float partialTicks) {
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        if (entity.getPose() != Pose.SLEEPING && !entity.isSpinning()) {
            stack.rotateY((float) Math.toRadians(180.0f - rotationYaw));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + partialTicks - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        } else if (entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - entity.getXRot()));
            stack.rotateY((float) Math.toRadians((entity.tickCount + partialTicks) * -75.0f));
        } else if (entity.getPose() == Pose.SLEEPING) {
            // No rotation while sleeping, as the mod's renderer does.
        } else if (entity.hasCustomName()) {
            String name = entity.getCustomName().getString();
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.PI);
            }
        }
    }

    @Override
    protected void applyBabyPose(TerrapinModel model) {
        model.head.setScale(1.35f, 1.35f, 1.35f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(TerrapinModel model) {
        model.head.setScale(0.9f, 0.9f, 0.9f);
        model.head.setShouldScaleChildren(false);
    }
}
