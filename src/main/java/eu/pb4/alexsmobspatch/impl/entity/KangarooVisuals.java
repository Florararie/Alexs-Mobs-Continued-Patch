package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityKangaroo;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.joml.Matrix4fStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

import java.util.Map;

/**
 * Draws the kangaroo with its jump, sit, stand, pouch and item animations, its held item and the
 * baby head peeked out of an adult's pouch; see {@link MobVisuals}. The armour layer is not ported.
 */
final class KangarooVisuals extends MobVisuals<EntityKangaroo, KangarooModel> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/kangaroo");

    private final KangarooModel pouchBabyModel = new KangarooModel();
    private final Matrix4f bodyMatrix = new Matrix4f();
    private final Matrix4f chestMatrix = new Matrix4f();

    KangarooVisuals(EntityKangaroo entity) {
        super(entity, new KangarooModel(), KangarooModel.GEOMETRY, TEXTURES, "kangaroo",
                1.0f, 0.5f, 1.5f, 0.0f, 0.5f);
    }

    @Override
    protected void setupAnim(KangarooModel model, EntityKangaroo entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    /** RenderKangaroo hides a baby kangaroo while it rides in an adult's pouch. */
    @Override
    protected boolean visible(EntityKangaroo entity) {
        return super.visible(entity)
                && !(entity.isBaby() && entity.getVehicle() instanceof EntityKangaroo);
    }

    /** {@code LayerKangarooBaby}: only the head of a baby passenger is drawn in the pouch. */
    @Override
    protected void renderExtras(EntityKangaroo entity) {
        if (entity.isBaby() || !entity.isVehicle()) {
            return;
        }
        int index = 0;
        for (Entity passenger : entity.getPassengers()) {
            if (passenger instanceof EntityKangaroo baby && baby.isBaby()) {
                renderPouchBaby(baby, index++);
            }
        }
    }

    private void renderPouchBaby(EntityKangaroo baby, int index) {
        float partialTick = 1.0f;
        var base = new Matrix4f(this.bodyMatrix);
        // LayerKangarooBaby translates from the adult's body to the pouch mouth.
        base.translate(0.0f, 1.12f, -0.3f);
        base.rotateZ((float) Math.PI);
        base.rotateY((float) Math.toRadians(baby.getYRot() + 180.0f));
        var stack = new Matrix4fStack(16);
        stack.mul(base);
        EntityModelTransforms.livingEntityTransform(baby, stack, matrix -> {
        });
        // RenderKangaroo scales and lifts the baby model before ModelKangaroo draws the head.
        stack.scale(0.5f, 0.5f, 0.5f);
        stack.translate(0.0f, 1.5f, 0.0f);

        float headRot = baby.yHeadRot;
        float netHeadYaw = Mth.wrapDegrees(headRot - baby.yBodyRot);
        this.pouchBabyModel.setupAnim(baby, baby.walkAnimation.position(partialTick),
                baby.walkAnimation.speed(partialTick), baby.tickCount + partialTick,
                netHeadYaw, baby.getXRot(partialTick));
        this.pouchBabyModel.head.setScale(1.65f, 1.65f, 1.65f);
        this.pouchBabyModel.head.setShouldScaleChildren(true);
        this.pouchBabyModel.neck.x = 0.0f;
        this.pouchBabyModel.neck.y = 0.0f;
        this.pouchBabyModel.neck.z = 0.0f;
        this.pouchBabyModel.render(stack, (part, parent, matrix) -> {
            if (part.geometry == null) {
                return;
            }
            switch (part.geometry) {
                case "neck", "head", "ear_left", "ear_right", "snout" -> showExtraModel(
                        "pouch_baby_" + index + "_" + part.geometry, matrix,
                        EntityVisuals.mobPartModel("kangaroo", "", part.geometry), false, false);
                default -> {
                }
            }
        });
        this.pouchBabyModel.head.setScale(1.0f, 1.0f, 1.0f);
        this.pouchBabyModel.head.setShouldScaleChildren(false);
    }

    /** {@code LayerKangarooItem}: the main hand item held out from the arm. */
    @Override
    protected void onPartRendered(EntityKangaroo entity, String part, Matrix4f matrix) {
        if ("body".equals(part)) {
            this.bodyMatrix.set(matrix);
        }
        if ("chest".equals(part)) {
            this.chestMatrix.set(matrix);
            if (!entity.isBaby()) {
                renderChestArmor(entity);
            }
        }
        if ("head".equals(part) && !entity.isBaby()) {
            if (entity.isRoger()) {
                float bob = 0.1f * Mth.sin((entity.tickCount + 1.0f) * 0.1f);
                var halo = new Matrix4f(matrix);
                halo.translate(0.0f, -0.75f - bob, -0.2f);
                halo.rotateX((float) Math.toRadians(90.0f));
                halo.scale(1.3f, 1.3f, 1.3f);
                showExtraItem("halo", groundMatrix(halo),
                        new ItemStack(AMItemRegistry.HALO.get()));
            }
            ItemStack helmet = entity.getItemBySlot(EquipmentSlot.HEAD);
            var equippable = helmet.get(DataComponents.EQUIPPABLE);
            boolean armor = equippable != null && equippable.slot() == EquipmentSlot.HEAD
                    && equippable.assetId().isPresent();
            if (!helmet.isEmpty()) {
                var m = new Matrix4f(matrix);
                if (armor) {
                    // LayerKangarooArmor seats the head armour slightly down and scales it to 0.7.
                    m.translate(0.0f, 0.015f, -0.05f);
                    if (helmet.is(AMItemRegistry.FEDORA.get())) {
                        m.translate(0.0f, 0.05f, 0.0f);
                    }
                    m.scale(0.7f, 0.7f, 0.7f);
                    m.translate(0.0f, 1.0f / 16.0f, 0.0f);
                    var display = armorDisplayStack(helmet, EquipmentSlot.HEAD);
                    if (display != null) {
                        showExtraItem("head_armor", m, display, false, false, null,
                                net.minecraft.world.item.ItemDisplayContext.FIXED);
                    } else {
                        showExtraItem("head_armor", extraItemMatrix(m), helmet);
                    }
                } else {
                    m.translate(0.0f, -0.2f, -0.1f);
                    m.rotateX((float) Math.PI);
                    m.rotateY((float) Math.PI);
                    showExtraItem("head_item", extraItemMatrix(m), helmet);
                }
            }
        }
        boolean leftHanded = entity.isLeftHanded();
        String arm = leftHanded ? "arm_left" : "arm_right";
        if (!arm.equals(part)) {
            return;
        }
        ItemStack stack = entity.getItemBySlot(EquipmentSlot.MAINHAND);
        if (stack.isEmpty()) {
            return;
        }
        var m = new Matrix4f(matrix);
        m.translate(0.0f, 0.75f, -0.125f);
        m.rotateX((float) Math.toRadians(-110.0f));
        m.rotateY((float) Math.toRadians(180.0f));
        m.scale(0.8f, 0.8f, 0.8f);
        showExtraItem("held", extraItemMatrix(m), stack, false, false, null,
                leftHanded ? net.minecraft.world.item.ItemDisplayContext.THIRD_PERSON_LEFT_HAND
                        : net.minecraft.world.item.ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
    }

    /**
     * {@code LayerKangarooArmor}'s chest passes. The base mod draws the humanoid arms under the
     * chest transform and the torso mesh under the same transform stretched over the barrel.
     */
    private void renderChestArmor(EntityKangaroo entity) {
        ItemStack chest = entity.getItemBySlot(EquipmentSlot.CHEST);
        var equippable = chest.get(DataComponents.EQUIPPABLE);
        if (chest.isEmpty() || equippable == null || equippable.slot() != EquipmentSlot.CHEST
                || equippable.assetId().isEmpty()) {
            return;
        }
        float sit = entity.prevSitProgress + (entity.sitProgress - entity.prevSitProgress);
        var base = new Matrix4f(this.chestMatrix);
        base.translate(0.0f, 0.25f, 0.0f);
        boolean armsShown = false;
        for (boolean left : new boolean[]{false, true}) {
            var arm = left ? model.arm_left : model.arm_right;
            var display = armorArmDisplayStack(chest, left);
            if (display == null) {
                continue;
            }
            armsShown = true;
            var m = new Matrix4f(base);
            m.translate(arm.x / 16.0f, (arm.y - 4.0f + sit * 0.25f) / 16.0f,
                    (arm.z - 0.5f) / 16.0f);
            m.rotate(new Quaternionf().rotationZYX(arm.zRot, arm.yRot, arm.xRot));
            showExtraItem(left ? "left_arm_armor" : "right_arm_armor", m, display, false, false,
                    null, net.minecraft.world.item.ItemDisplayContext.FIXED);
        }
        var bodyDisplay = armorDisplayStack(chest, EquipmentSlot.CHEST);
        var body = new Matrix4f(base);
        body.scale(1.1f, 1.65f, 1.1f);
        if (bodyDisplay != null) {
            body.translate(0.0f, 0.25f / 16.0f, -7.6f / 16.0f);
            body.rotateX((float) Math.toRadians(90.0f));
            showExtraItem("chest_armor", body, bodyDisplay, false, false, null,
                    net.minecraft.world.item.ItemDisplayContext.FIXED);
        } else if (!armsShown) {
            showExtraItem("chest_armor", extraItemMatrix(body), chest);
        }
    }

    @Override
    protected void applyBabyPose(KangarooModel model) {
        model.head.setScale(1.65f, 1.65f, 1.65f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(KangarooModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
