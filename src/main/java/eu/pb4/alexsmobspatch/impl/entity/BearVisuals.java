package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear;
import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.attachment.IdentifiedUniqueEntityAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Draws the grizzly bear as the mod does: one item display per model part, moved by the mod's own
 * pose code ({@link BearModel}) every tick.
 *
 * <p>The bear's carrier entity is presented as a vanilla interaction entity (see
 * {@link VisualPolymerEntity}), so the client's attack and interact packets already name the
 * mod's entity and reach {@code EntityGrizzlyBear} itself. This holder only draws: it attaches to
 * the entity, ticks with its tracker entry and lays out the displays around the entity's feet.
 *
 * <p>Each display's item model is one part of the mod's model in the mod's own model pixels
 * elsewhere in the pack; the matrix handed to a display is the full chain the vanilla renderer
 * would build for that part (entity transform, baby scaling, then the part's pivot, rotation and
 * scale), so the bear walks, sits, stands, sniffs, swipes and falls over like the mod's.
 */
public final class BearVisuals extends ElementHolder {
    private static final Matrix4fStack STACK = new Matrix4fStack(64);
    /** The red the mod's hurt overlay and friends-and-foes' damaged models tint with. */
    private static final int HURT_TINT = 0xFF7E7E;

    private final EntityGrizzlyBear bear;
    private final BearModel model = new BearModel();
    private final Map<BearModel.Part, ItemDisplayElement> elements = new IdentityHashMap<>();
    private final Map<BearModel.Part, ItemDisplayElement> eyes = new IdentityHashMap<>();
    private boolean eyesShown;
    private final ItemDisplayElement honeySnout;
    private final ItemDisplayElement heldItem;
    /** Draws nothing, and sits at the bear's feet so the display's own shadow lands there. */
    private final ItemDisplayElement shadow;
    private static final Matrix4f NO_TRANSFORM = new Matrix4f();
    private final Matrix4f snoutMatrix = new Matrix4f();

    private String coat = "";
    private boolean hurt;
    private boolean visible = true;
    private boolean honeyShown;
    private boolean heldShown;
    private boolean noTick = true;
    private float width = -1.0f;
    private float height = -1.0f;
    private ItemStack heldStack = ItemStack.EMPTY;
    /**
     * The walk cycle the client would keep: vanilla moves {@code entity.walkAnimation} only on the
     * client, so on the server it stays still and the legs never swing.
     */
    private final WalkAnimationState walkAnimation = new WalkAnimationState();
    private double lastX;
    private double lastZ;
    private boolean hasLastPosition;

    public BearVisuals(EntityGrizzlyBear bear) {
        this.bear = bear;
        IdentifiedUniqueEntityAttachment.ofTicking(AlexsMobsPatch.id("grizzly_bear_model"), this, bear);

        for (var part : this.model.geometryParts()) {
            this.elements.put(part, createElement(EntityVisuals.bearPartModel(
                    EntityVisuals.grizzlyBear(bear), part.geometry)));
        }
        this.honeySnout = createElement(EntityVisuals.bearHoneyModel());
        for (var part : this.model.geometryParts()) {
            var eye = createElement(EntityVisuals.bearFreddyEyesModel(part.geometry));
            // LayerFreddyEyes renders on the fullbright eyes pipeline, not at the bear's light.
            eye.setBrightness(net.minecraft.util.Brightness.FULL_BRIGHT);
            this.eyes.put(part, eye);
        }
        this.heldItem = createElement(Items.PAPER.getDefaultInstance());
        this.heldItem.setItemDisplayContext(ItemDisplayContext.GROUND);
        // The mod's renderer casts a shadow of radius 0.8 scaled with the bear; the displays that
        // draw the model hover at its centre, so a separate invisible one at the feet casts it.
        this.shadow = createElement(EntityVisuals.bearShadowModel());
        this.shadow.setShadowRadius(0.8f * bear.getScale());
    }

    private static ItemDisplayElement createElement(net.minecraft.resources.Identifier modelId) {
        return createElement(stackFor(modelId, false));
    }

    private static ItemDisplayElement createElement(ItemStack stack) {
        var element = new ItemDisplayElement(stack);
        element.setItemDisplayContext(ItemDisplayContext.FIXED);
        element.setInvisible(true);
        element.setViewRange(2.0f);
        element.setInterpolationDuration(1);
        element.setTeleportDuration(3);
        return element;
    }

    private static ItemStack stackFor(net.minecraft.resources.Identifier modelId, boolean hurt) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL, modelId);
        if (hurt) {
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(HURT_TINT));
        }
        return stack;
    }

    @Override
    public boolean startWatching(ServerGamePacketListenerImpl player) {
        if (this.noTick) {
            onTick();
        }
        return super.startWatching(player);
    }

    @Override
    protected void onTick() {
        this.noTick = false;
        this.updateWalkAnimation();

        var dimensions = this.bear.getDimensions(this.bear.getPose());
        if (dimensions.width() != this.width || dimensions.height() != this.height) {
            boolean first = this.width < 0.0f;
            this.width = dimensions.width();
            this.height = dimensions.height();
            // The virtual displays sit at the entity's centre so their own culling boxes and
            // interpolation work around the middle of the mob; the model matrix takes that shift
            // back out below.
            var offset = new Vec3(0.0, this.height / 2.0, 0.0);
            for (var element : this.elements.values()) {
                element.setOffset(offset);
                element.setDisplaySize(this.width * 2.0f, this.height * 2.0f);
            }
            this.honeySnout.setOffset(offset);
            this.honeySnout.setDisplaySize(this.width * 2.0f, this.height * 2.0f);
            for (var element : this.eyes.values()) {
                element.setOffset(offset);
                element.setDisplaySize(this.width * 2.0f, this.height * 2.0f);
            }
            this.heldItem.setOffset(offset);
            this.heldItem.setDisplaySize(this.width * 2.0f, this.height * 2.0f);
            this.shadow.setDisplaySize(this.width, this.height);
            this.shadow.setShadowRadius(0.8f * this.bear.getScale());
            if (!first && dimensions.height() > 0.0f) {
                updateInteractionSize();
            }
        }

        var currentCoat = EntityVisuals.grizzlyBear(this.bear);
        if (!currentCoat.equals(this.coat)) {
            this.coat = currentCoat;
            for (var entry : this.elements.entrySet()) {
                entry.getValue().setItem(stackFor(
                        EntityVisuals.bearPartModel(currentCoat, entry.getKey().geometry),
                        this.hurt));
            }
        }

        boolean hurt = this.bear.hurtTime > 0 || this.bear.deathTime > 0;
        if (hurt != this.hurt) {
            this.hurt = hurt;
            for (var entry : this.elements.entrySet()) {
                entry.getValue().setItem(stackFor(
                        EntityVisuals.bearPartModel(this.coat, entry.getKey().geometry), hurt));
            }
        }

        // RenderGrizzlyBear.shouldRender hides the model while Freddy attacks (flag 5).
        boolean visible = !this.bear.isInvisible() && this.bear.getAprilFoolsFlag() != 5;
        if (!visible) {
            for (var element : this.elements.values()) {
                hide(element);
            }
            hide(this.honeySnout);
            for (var element : this.eyes.values()) {
                hide(element);
            }
            this.eyesShown = false;
            hide(this.heldItem);
            hide(this.shadow);
            this.visible = false;
            this.honeyShown = false;
            this.heldShown = false;
            super.onTick();
            return;
        }
        this.visible = true;

        float partialTick = 1.0f;
        float headRot = Mth.rotLerp(partialTick, this.bear.yHeadRotO, this.bear.yHeadRot);
        float bodyRot = EntityValueExtraction.getBodyYaw(this.bear);
        float netHeadYaw = Mth.wrapDegrees(headRot - bodyRot);
        float headPitch = this.bear.getXRot(partialTick);
        if (isUpsideDown()) {
            netHeadYaw = -netHeadYaw;
            headPitch = -headPitch;
        }
        float limbSwing = this.walkAnimation.position(partialTick);
        float limbSwingAmount = this.walkAnimation.speed(partialTick);
        float ageInTicks = this.bear.tickCount + partialTick;
        float sitProgress = Mth.lerp(partialTick, this.bear.prevSitProgress, this.bear.sitProgress);
        float standProgress = Mth.lerp(partialTick, this.bear.prevStandProgress,
                this.bear.standProgress);

        STACK.pushMatrix();
        STACK.translate(0.0f, -this.height / 2.0f, 0.0f);
        EntityModelTransforms.livingEntityTransform(this.bear, STACK, matrix -> {
        });
        if (this.bear.isBaby()) {
            // ModelGrizzlyBear.renderToBuffer draws young bears at 0.35, lifted into place.
            STACK.scale(0.35f, 0.35f, 0.35f);
            STACK.translate(0.0f, 2.75f, 0.125f);
        }

        this.model.setupAnim(this.bear, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw,
                headPitch, sitProgress, standProgress);
        boolean freddyEyes = this.bear.getAprilFoolsFlag() == 4
                && this.bear.tickCount % 6 <= 2;
        this.model.render(STACK, (part, matrix) -> {
            var element = this.elements.get(part);
            if (element != null) {
                updateElement(element, matrix);
            }
            if (freddyEyes) {
                var eye = this.eyes.get(part);
                if (eye != null) {
                    updateElement(eye, new Matrix4f(matrix).scaleLocal(1.01f));
                }
            }
            if (part == this.model.snout) {
                this.snoutMatrix.set(matrix);
            }
        });
        if (freddyEyes) {
            this.eyesShown = true;
        } else if (this.eyesShown) {
            for (var element : this.eyes.values()) {
                hide(element);
            }
            this.eyesShown = false;
        }

        if (this.bear.isHoneyed()) {
            // LayerGrizzlyHoney draws the whole model again on the honey sheet, which only has
            // pixels on the snout; a hair of scale keeps the two from z-fighting.
            updateElement(this.honeySnout, new Matrix4f(this.snoutMatrix).scale(1.02f));
            this.honeyShown = true;
        } else if (this.honeyShown) {
            hide(this.honeySnout);
            this.honeyShown = false;
        }
        placeHeldItem();
        updateElement(this.shadow, NO_TRANSFORM);

        STACK.popMatrix();
        super.onTick();
    }

    private void updateElement(ItemDisplayElement element, Matrix4f matrix) {
        if (!getElements().contains(element)) {
            addElement(element);
            element.setTeleportDuration(0);
        } else {
            element.setTeleportDuration(3);
        }
        element.setTransformation(matrix);
        element.startInterpolationIfDirty();
    }

    private void hide(ItemDisplayElement element) {
        if (getElements().contains(element)) {
            removeElement(element);
        }
    }

    private void placeHeldItem() {
        var stack = this.bear.getMainHandItem();
        if (stack.isEmpty()) {
            if (this.heldShown) {
                hide(this.heldItem);
                this.heldShown = false;
            }
            return;
        }
        if (!ItemStack.matches(stack, this.heldStack)) {
            this.heldStack = stack.copy();
            this.heldItem.setItem(stack);
        }
        STACK.pushMatrix();
        this.model.applyToHand(STACK);
        STACK.translate(0.2f, 0.7f, -0.4f);
        if (this.bear.isBaby()) {
            STACK.scale(2.8f, 2.8f, 2.8f);
        }
        STACK.rotate(new Quaternionf().rotateY(10.0f * Mth.DEG_TO_RAD));
        STACK.rotate(new Quaternionf().rotateX(100.0f * Mth.DEG_TO_RAD));
        // Item displays add a half turn of their own around Y, which the mod's layer does not.
        STACK.rotate(new Quaternionf().rotateY((float) Math.PI));
        updateElement(this.heldItem, new Matrix4f(STACK));
        this.heldShown = true;
        STACK.popMatrix();
    }

    /**
     * Runs the same walk cycle {@code LivingEntity.calculateEntityAnimation} runs on the client:
     * the distance the bear moved this tick, clamped and smoothed, fed into a walk state.
     */
    private void updateWalkAnimation() {
        double x = this.bear.getX();
        double z = this.bear.getZ();
        if (this.hasLastPosition) {
            if (this.bear.isPassenger() || !this.bear.isAlive()) {
                this.walkAnimation.stop();
            } else {
                double dx = x - this.lastX;
                double dz = z - this.lastZ;
                float distance = (float) Math.sqrt(dx * dx + dz * dz);
                this.walkAnimation.update(Math.min(distance * 4.0f, 1.0f), 0.4f,
                        this.bear.isBaby() ? 3.0f : 1.0f);
            }
        }
        this.lastX = x;
        this.lastZ = z;
        this.hasLastPosition = true;
    }

    /** The vanilla renderer turns a Dinnerbone or Grumm named mob's head upside down. */
    private boolean isUpsideDown() {
        var name = this.bear.getCustomName();
        if (name == null) {
            return false;
        }
        var text = name.getString();
        return "Dinnerbone".equals(text) || "Grumm".equals(text);
    }

    /**
     * Tells the watching clients the bear's new box, since the interaction carrier's own tracked
     * data does not change when the mod switches between the sitting and standing sizes.
     */
    private void updateInteractionSize() {
        sendPacket(new ClientboundSetEntityDataPacket(this.bear.getId(), List.of(
                new SynchedEntityData.DataValue<>(8, EntityDataSerializers.FLOAT, this.width),
                new SynchedEntityData.DataValue<>(9, EntityDataSerializers.FLOAT, this.height))));
    }
}
