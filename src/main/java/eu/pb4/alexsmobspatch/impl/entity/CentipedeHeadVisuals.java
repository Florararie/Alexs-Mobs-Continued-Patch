package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCentipedeHead;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.ChatFormatting;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/** Draws the cave centipede head with its glowing eye layer and custom death rotation. */
final class CentipedeHeadVisuals extends MobVisuals<EntityCentipedeHead, CaveCentipedeModel<EntityCentipedeHead>> {
    static final Map<String, String> TEXTURES = Map.of("", "alexsmobs:entity/cave_centipede");

    CentipedeHeadVisuals(EntityCentipedeHead entity) {
        super(entity, new CaveCentipedeModel<>(CaveCentipedeModel.Kind.HEAD),
                CaveCentipedeModel.HEAD_GEOMETRY, TEXTURES, "cave_centipede_head",
                1.0f, 1.0f, 0.0f, 0.0f, 0.5f,
                List.of(new Overlay("eyes", CaveCentipedeModel.HEAD_GEOMETRY, true)));
    }

    @Override
    protected void setupAnim(CaveCentipedeModel<EntityCentipedeHead> model, EntityCentipedeHead entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected boolean overlayVisible(String key, EntityCentipedeHead entity) {
        return "eyes".equals(key);
    }

    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        var entity = this.entity;
        stack.scale(entity.getScale());
        float yaw = EntityValueExtraction.getBodyYaw(entity);
        if (entity.isFullyFrozen()) {
            yaw += (float) (Math.cos((double) entity.tickCount * 3.25) * Math.PI * 0.4);
        }
        if (!entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - yaw));
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.translate(0.0f, f * 1.0f, 0.0f);
            stack.rotateZ((float) Math.toRadians(f * 180.0f));
        } else if (entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    @Override
    protected int teleportDuration() {
        return 1;
    }

    @Override
    protected int interpolationDuration() {
        return 1;
    }
}
