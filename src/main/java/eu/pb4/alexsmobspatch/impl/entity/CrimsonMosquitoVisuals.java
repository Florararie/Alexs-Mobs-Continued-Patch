package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrimsonMosquito;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the crimson mosquito with its four sheets, full-bright blood layer, scale, sick and
 * fleeing shake and riding pose; see {@link MobVisuals}.
 */
final class CrimsonMosquitoVisuals extends MobVisuals<EntityCrimsonMosquito, CrimsonMosquitoModel> {
    /** The base mod's flying dimensions (FLIGHT_SIZE), used as the interaction box at all times. */
    static final float INTERACTION_WIDTH = 1.2f;
    static final float INTERACTION_HEIGHT = 1.8f;
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/crimson_mosquito",
            "sick", "alexsmobs:entity/crimson_mosquito_blue",
            "fly", "alexsmobs:entity/crimson_mosquito_fly",
            "fly_sick", "alexsmobs:entity/crimson_mosquito_fly_blue");
    static final List<Overlay> OVERLAYS = List.of(
            new Overlay("blood", CrimsonMosquitoModel.GEOMETRY, true),
            new Overlay("blood_blue", CrimsonMosquitoModel.GEOMETRY, true));

    CrimsonMosquitoVisuals(EntityCrimsonMosquito entity) {
        super(entity, new CrimsonMosquitoModel(), CrimsonMosquitoModel.GEOMETRY, TEXTURES,
                "crimson_mosquito", 1.2f, 1.0f, 0.0f, 0.0f, 0.6f, OVERLAYS);
    }

    @Override
    protected void setupAnim(CrimsonMosquitoModel model, EntityCrimsonMosquito entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityCrimsonMosquito entity) {
        if (entity.isSick()) {
            return entity.isFromFly() ? "fly_sick" : "sick";
        }
        return entity.isFromFly() ? "fly" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityCrimsonMosquito entity) {
        if (entity.getBloodLevel() <= 0) {
            return false;
        }
        if ("blood".equals(key)) {
            return !entity.isSick();
        }
        if ("blood_blue".equals(key)) {
            return entity.isSick();
        }
        return false;
    }

    @Override
    protected float interactionWidth() {
        return INTERACTION_WIDTH;
    }

    @Override
    protected float interactionHeight() {
        return INTERACTION_HEIGHT;
    }

    @Override
    protected float scaleOf(EntityCrimsonMosquito entity) {
        float mosScale = entity.prevMosquitoScale
                + (entity.getMosquitoScale() - entity.prevMosquitoScale) * 1.0f;
        return mosScale * 1.2f;
    }

    /** {@code RenderCrimsonMosquito.setupRotations}: vanilla transform with the sick shake. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        if (this.entity.hasPose(Pose.SLEEPING)) {
            Direction direction = this.entity.getBedOrientation();
            if (direction != null) {
                float f = this.entity.getEyeHeight(Pose.STANDING) - 0.1f;
                stack.translate(-direction.getStepX() * f, 0.0f, -direction.getStepZ() * f);
            }
        }
        float scaleVal = this.entity.getScale();
        stack.scale(scaleVal);
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity),
                1.0f, scaleVal);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityCrimsonMosquito entity, Matrix4fStack stack,
                                float rotationYaw, float partialTicks, float baseHeight) {
        if (entity.isSick() || entity.getFleeingEntityId() != -1) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 7.0f) * Math.PI * 0.9f);
            float vibrate = 0.05f * entity.getMosquitoScale();
            stack.translate((entity.getRandom().nextFloat() - 0.5f) * vibrate,
                    (entity.getRandom().nextFloat() - 0.5f) * vibrate,
                    (entity.getRandom().nextFloat() - 0.5f) * vibrate);
        }
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(Mth.floor(entity.tickCount) * 3.25f)
                    * Math.PI * 0.4f);
        }
        if (!entity.hasPose(Pose.SLEEPING)) {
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
        } else if (entity.hasPose(Pose.SLEEPING)) {
            Direction direction = entity.getBedOrientation();
            float yaw = direction != null ? bedYaw(direction) : rotationYaw;
            stack.rotateY((float) Math.toRadians(yaw));
            stack.rotateZ((float) Math.toRadians(90.0f));
            stack.rotateY((float) Math.toRadians(270.0f));
        } else if (entity.hasCustomName()) {
            String name = entity.getCustomName().getString();
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, (entity.getBbHeight() + 0.1f) / baseHeight, 0.0f);
                stack.rotateZ((float) Math.PI);
            }
        }
    }

    private static float bedYaw(Direction direction) {
        return switch (direction) {
            case SOUTH -> 90.0f;
            case WEST -> 0.0f;
            case NORTH -> 270.0f;
            case EAST -> 180.0f;
            default -> 0.0f;
        };
    }
}
