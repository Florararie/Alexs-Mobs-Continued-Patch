package eu.pb4.alexsmobspatch.impl.entity;

import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.joml.Matrix4fStack;

import com.github.alexthe666.alexsmobs.entity.EntityAnteater;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;

import java.util.Map;

/** Draws the anteater with its Peter coat, tongue-held item, pouch baby and big-headed baby; see {@link MobVisuals}. */
final class AnteaterVisuals extends MobVisuals<EntityAnteater, AnteaterModel> {
    private final AnteaterModel pouchBabyModel = new AnteaterModel();
    private final Matrix4f bodyMatrix = new Matrix4f();
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/anteater",
            "peter", "alexsmobs:entity/anteater_peter");

    private final LeafcutterAntModel tongueAnt = new LeafcutterAntModel();

    AnteaterVisuals(EntityAnteater entity) {
        super(entity, new AnteaterModel(), AnteaterModel.GEOMETRY, TEXTURES, "anteater",
                1.0f, 0.5f, 1.5f, 0.0f, 0.45f);
    }

    @Override
    protected void setupAnim(AnteaterModel model, EntityAnteater entity, float limbSwing,
                             float limbSwingAmount, float ageInTicks, float netHeadYaw,
                             float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected String variantOf(EntityAnteater entity) {
        return entity.isPeter() ? "peter" : "";
    }

    /** {@code LayerAnteaterTongueItem}: the item (or ant) carried at the tip of the tongue. */
    @Override
    protected void onPartRendered(EntityAnteater entity, String part, Matrix4f matrix) {
        if ("body".equals(part)) {
            this.bodyMatrix.set(matrix);
        }
        if (!"tongue2".equals(part)) {
            return;
        }
        float partialTick = 1.0f;
        float ageInTicks = entity.tickCount + partialTick;
        double tongueM = Math.min(Math.sin(ageInTicks * 0.15f), 0);
        float feedProgress = entity.prevTongueProgress
                + (entity.tongueProgress - entity.prevTongueProgress) * partialTick;
        float scaleItem = -0.2f * (float) tongueM * (feedProgress * 0.2f);
        if (scaleItem <= 0.001f) {
            return;
        }
        if (entity.hasAntOnTongue()) {
            var antMatrix = new Matrix4f(matrix);
            if (entity.isBaby()) {
                antMatrix.translate(0.0f, 0.2f, -0.22f);
            }
            antMatrix.translate(0.0f, 0.0f, -0.35f);
            antMatrix.scale(scaleItem, scaleItem, scaleItem);
            antMatrix.translate(0.0f, -1.35f, -0.01f);
            this.tongueAnt.animateAnteater(entity, partialTick);
            var antStack = new Matrix4fStack(16);
            antStack.mul(antMatrix);
            this.tongueAnt.render(antStack, (antPart, parent, antPartMatrix) -> {
                if (antPart.geometry != null) {
                    showExtraModel("ant_" + antPart.geometry, antPartMatrix,
                            EntityVisuals.mobPartModel("leafcutter_ant", "", antPart.geometry),
                            false, false);
                }
            });
            return;
        }
        var stack = entity.getMainHandItem();
        if (stack.isEmpty()) {
            return;
        }
        var m = new Matrix4f(matrix);
        if (entity.isBaby()) {
            m.translate(0.0f, 0.2f, -0.22f);
        }
        m.translate(0.0f, 0.0f, -0.35f);
        m.scale(scaleItem, scaleItem, scaleItem);
        m.rotateX((float) Math.toRadians(90.0f));
        showExtraItem("held", groundMatrix(m), stack);
    }

    /** RenderAnteater hides a baby anteater while it rides in an adult's pouch. */
    @Override
    protected boolean visible(EntityAnteater entity) {
        return super.visible(entity)
                && !(entity.isBaby() && entity.getVehicle() instanceof EntityAnteater);
    }

    /** {@code LayerAnteaterBaby}: the whole baby anteater is drawn inside the adult's pouch. */
    @Override
    protected void renderExtras(EntityAnteater entity) {
        if (entity.isBaby() || !entity.isVehicle()) {
            return;
        }
        int index = 0;
        for (Entity passenger : entity.getPassengers()) {
            if (passenger instanceof EntityAnteater baby && baby.isBaby()) {
                renderPouchBaby(baby, index++);
            }
        }
    }

    private void renderPouchBaby(EntityAnteater baby, int index) {
        float partialTick = 1.0f;
        var base = new Matrix4f(this.bodyMatrix);
        // LayerAnteaterBaby translates from the adult's body to the pouch mouth.
        base.translate(0.0f, -0.12f, 0.1f);
        base.rotateZ((float) Math.PI);
        base.rotateY((float) Math.toRadians(baby.getYRot() + 180.0f));
        var stack = new Matrix4fStack(16);
        stack.mul(base);
        EntityModelTransforms.livingEntityTransform(baby, stack, matrix -> {
        });
        // ModelAnteater.renderToBuffer scales and lifts a young anteater.
        stack.scale(0.5f, 0.5f, 0.5f);
        stack.translate(0.0f, 1.5f, 0.0f);
        float netHeadYaw = Mth.wrapDegrees(baby.yHeadRot - baby.yBodyRot);
        this.pouchBabyModel.setupAnim(baby, baby.walkAnimation.position(partialTick),
                baby.walkAnimation.speed(partialTick), baby.tickCount + partialTick,
                netHeadYaw, baby.getXRot(partialTick));
        this.pouchBabyModel.head.setScale(1.35f, 1.35f, 1.35f);
        this.pouchBabyModel.head.setShouldScaleChildren(true);
        String variant = baby.isPeter() ? "peter" : "";
        this.pouchBabyModel.render(stack, (part, parent, matrix) -> {
            if (part.geometry != null) {
                showExtraModel("pouch_baby_" + index + "_" + part.geometry, matrix,
                        EntityVisuals.mobPartModel("anteater", variant, part.geometry), false,
                        false);
            }
        });
        this.pouchBabyModel.head.setScale(1.0f, 1.0f, 1.0f);
        this.pouchBabyModel.head.setShouldScaleChildren(false);
    }

    @Override
    protected void applyBabyPose(AnteaterModel model) {
        float f = 1.35f;
        model.head.setScale(f, f, f);
        model.head.setShouldScaleChildren(true);
    }

    @Override
    protected void clearBabyPose(AnteaterModel model) {
        model.head.setScale(1.0f, 1.0f, 1.0f);
        model.head.setShouldScaleChildren(false);
    }
}
