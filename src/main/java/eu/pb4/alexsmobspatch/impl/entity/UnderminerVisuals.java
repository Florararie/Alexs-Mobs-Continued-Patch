package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityUnderminer;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import net.minecraft.util.Mth;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.List;
import java.util.Map;

/**
 * Draws the underminer's dwarf and tall forms with their skins, their held item and the hidden
 * state; see {@link MobVisuals}. The hide fade and the breaking-block overlay are not ported.
 */
final class UnderminerVisuals extends MobVisuals<EntityUnderminer, UnderminerBaseModel> {
    private static Map<String, String> fadeVariants(String texture0, String texture1) {
        var result = new java.util.LinkedHashMap<String, String>();
        for (int step = 0; step < 10; step++) {
            int alpha = (int) Math.round((1.0f - step * 0.1f) * 0.6f * 255.0f);
            result.put("0_" + step, "alpha:" + alpha + ":" + texture0);
            result.put("1_" + step, "alpha:" + alpha + ":"
                    + (texture1 != null ? texture1 : texture0));
        }
        return Map.copyOf(result);
    }

    static final Map<String, String> DWARF_TEXTURES = fadeVariants(
            "alexsmobs:entity/underminer_dwarf", null);
    static final Map<String, String> HUMANOID_TEXTURES = fadeVariants(
            "alexsmobs:entity/underminer_0", "alexsmobs:entity/underminer_1");

    private boolean activeDwarf;

    UnderminerVisuals(EntityUnderminer entity) {
        super(entity, entity.isDwarf() ? new UnderminerDwarfModel()
                        : new UnderminerHumanoidModel(),
                entity.isDwarf() ? UnderminerDwarfModel.GEOMETRY
                        : UnderminerHumanoidModel.GEOMETRY,
                entity.isDwarf() ? DWARF_TEXTURES : HUMANOID_TEXTURES,
                entity.isDwarf() ? "underminer_dwarf" : "underminer_humanoid",
                0.925f, 1.0f, 0.0f, 0.0f, 0.4f);
        this.activeDwarf = entity.isDwarf();
    }

    @Override
    protected void setupAnim(UnderminerBaseModel model, EntityUnderminer entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityUnderminer entity) {
        boolean dwarf = entity.isDwarf();
        if (dwarf == this.activeDwarf) {
            return;
        }
        this.activeDwarf = dwarf;
        if (dwarf) {
            switchModel(new UnderminerDwarfModel(), "underminer_dwarf",
                    UnderminerDwarfModel.GEOMETRY, DWARF_TEXTURES, List.of());
        } else {
            switchModel(new UnderminerHumanoidModel(), "underminer_humanoid",
                    UnderminerHumanoidModel.GEOMETRY, HUMANOID_TEXTURES, List.of());
        }
    }

    @Override
    protected String variantOf(EntityUnderminer entity) {
        int step = Math.max(0, Math.min(9, Math.round(entity.hidingProgress)));
        return (entity.getVariant() == 0 ? "0" : "1") + "_" + step;
    }

    /** RenderUnderminer's destroy overlay at the block being mined, one of ten crack stamps. */
    @Override
    protected void renderExtras(EntityUnderminer entity) {
        var miningPos = entity.getMiningPos();
        if (miningPos == null) {
            return;
        }
        float progress = Mth.clamp(entity.getMiningProgress(), 0.0f, 1.0f);
        int stage = Math.round(9.0f * progress);
        var delta = net.minecraft.world.phys.Vec3.atLowerCornerOf(miningPos)
                .subtract(entity.position());
        var matrix = new Matrix4f().translate((float) delta.x + 0.5f, (float) delta.y + 0.5f,
                (float) delta.z + 0.5f);
        showExtraModel("breaking", matrix,
                EntityVisuals.modelId("underminer_break_" + stage), false, false,
                net.minecraft.world.phys.Vec3.ZERO);
    }

    @Override
    protected boolean visible(EntityUnderminer entity) {
        return super.visible(entity) && !entity.isFullyHidden();
    }

    /** {@code RenderUnderminer}: the renderer flips death by zero degrees. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        float bodyYaw = EntityValueExtraction.getBodyYaw(this.entity);
        if (this.entity.isFullyFrozen()) {
            bodyYaw += (float) (Math.cos(this.entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        float baseScale = this.entity.getScale();
        stack.scale(baseScale);
        if (!this.entity.hasPose(Pose.SLEEPING)) {
            stack.rotateY((float) Math.toRadians(180.0f - bodyYaw));
        }
        if (this.entity.deathTime > 0) {
            // The mod's underminer flip degrees are zero.
        } else if (this.entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - this.entity.getXRot()));
            stack.rotateY((float) Math.toRadians(this.entity.tickCount * -75.0f));
        } else if (this.entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(this.entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, this.entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    /**
     * {@code LayerUnderminerItem}: the main-hand item in the main arm. The layer places the item
     * from the arm's local pivot, with the model's body lift baked in, and draws it with
     * {@code THIRD_PERSON_RIGHT_HAND}; the ghostly pickaxe is drawn at full brightness.
     */
    @Override
    protected void onPartRendered(EntityUnderminer entity, String part, Matrix4f parentMatrix,
                                  Matrix4f matrix) {
        HumanoidArm mainArm = entity.getMainArm();
        String armPart = mainArm == HumanoidArm.LEFT ? "left_arm" : "right_arm";
        if (!armPart.equals(part)) {
            return;
        }
        ItemStack stack = entity.getItemBySlot(EquipmentSlot.MAINHAND);
        if (stack.isEmpty()) {
            return;
        }
        var model = this.model;
        var bodyLocal = new Matrix4f();
        bodyLocal.translate(model.body.x / 16.0f, model.body.y / 16.0f, model.body.z / 16.0f);
        bodyLocal.rotate(new Quaternionf().rotationZYX(model.body.zRot, model.body.yRot,
                model.body.xRot));
        var root = new Matrix4f(parentMatrix).mul(new Matrix4f(bodyLocal).invert());

        var arm = mainArm == HumanoidArm.LEFT ? model.leftArm : model.rightArm;
        var armLocal = new Matrix4f();
        armLocal.translate(arm.x / 16.0f, arm.y / 16.0f, arm.z / 16.0f);
        armLocal.rotate(new Quaternionf().rotationZYX(arm.zRot, arm.yRot, arm.xRot));

        float f = mainArm == HumanoidArm.LEFT ? 0.1f : -0.1f;
        float f1 = entity.isDwarf() ? 0.5f : 0.45f;
        if (entity.isDwarf()) {
            f *= 0.3f;
        }
        var m = new Matrix4f(root);
        m.translate(0.0f, entity.isDwarf() ? 1.0f : 0.2f, 0.0f);
        m.mul(armLocal);
        m.translate(f, f1, -0.15f);
        m.rotateX((float) Math.toRadians(-90.0f));
        m.rotateY((float) Math.toRadians(180.0f));
        // The third-person right-hand display transform of the handheld item model.
        m.translate(0.0f, 4.0f / 16.0f, 0.5f / 16.0f);
        m.rotate(new Quaternionf().rotationXYZ(0.0f, (float) Math.toRadians(-90.0f),
                (float) Math.toRadians(55.0f)));
        m.scale(0.85f, 0.85f, 0.85f);
        boolean ghost = stack.is(AMItemRegistry.GHOSTLY_PICKAXE.get());
        showExtraItem("held", m, stack, ghost);
    }
}
