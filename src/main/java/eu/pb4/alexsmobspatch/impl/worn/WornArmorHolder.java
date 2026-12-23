package eu.pb4.alexsmobspatch.impl.worn;

import com.github.alexthe666.alexsmobs.entity.util.RainbowUtil;
import com.github.alexthe666.alexsmobs.entity.util.RockyChestplateUtil;
import eu.pb4.factorytools.api.virtualentity.ItemDisplayElementUtil;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityModelTransforms;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.PolyModelInstance;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.ModelPart;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Draws a player's Alex's Mobs wearables as display entities riding on the player.
 *
 * <p>Each extra cube of a worn piece becomes its own item display, so they follow the wearer without
 * the client knowing anything about the mod's models. The displays are placed with the same transform
 * vanilla's living entity renderer uses, so a hat sits on the head and a chestplate on the body.
 */
public class WornArmorHolder extends ElementHolder {
    private static final Matrix4fStack STACK = new Matrix4fStack(64);
    /**
     * The smoothing other clients apply to a player's body, so a display seen by somebody else has
     * to be smoothed the same way to stay glued to it.
     */
    private static final int OTHER_TELEPORT_DURATION = 3;
    /**
     * A display smooths every position packet over its teleport duration. The wearer's copy uses
     * one tick: zero snaps on every server position update and visibly stutters while moving,
     * while a longer duration trails behind the locally drawn camera. Other players get the same
     * three-tick interpolation their own living body uses.
     */
    private static final int WEARER_TELEPORT_DURATION = 1;

    private final Player player;
    private final Map<PolyModelInstance<WornArmorModel>, Map<ModelPart, PartDisplays>> elements =
            new IdentityHashMap<>();
    private final List<WornArmorModels.Worn> worn = new ArrayList<>();
    private final WalkAnimationState walk = new WalkAnimationState();
    private double lastX;
    private double lastZ;
    private double tickDistance;
    /** Degrees the rock shell has rolled since the current roll started. */
    private float roll;
    private boolean rolling;

    public WornArmorHolder(Player player) {
        this.player = player;
        this.lastX = player.getX();
        this.lastZ = player.getZ();
    }

    @Override
    protected void onTick() {
        this.updateWalkAnimation();
        this.updateRoll();

        var current = WornArmorModels.wornBy(this.player);
        if (!current.equals(this.worn)) {
            this.rebuild(current);
        }

        this.render();
        super.onTick();
    }

    /**
     * Minecraft only advances the walk animation on the client, so the swing is driven from the
     * server's own view of how far the player moved this tick.
     */
    private void updateWalkAnimation() {
        double dx = this.player.getX() - this.lastX;
        double dz = this.player.getZ() - this.lastZ;
        this.lastX = this.player.getX();
        this.lastZ = this.player.getZ();

        this.tickDistance = Mth.sqrt((float) (dx * dx + dz * dz));
        this.walk.update(Math.min((float) this.tickDistance * 4.0F, 1.0F), 0.4F, 1.0F);
    }

    /**
     * The mod's rolling render turns the boulder by 100 degrees per unit of {@code moveDist},
     * which grows by 0.6 per block travelled. The server has no {@code moveDist} update for
     * players, so the same amount is accumulated from the distance the server sees per tick.
     */
    private void updateRoll() {
        this.rolling = RockyChestplateUtil.isRockyRolling(this.player);
        if (this.rolling) {
            this.roll += (float) (this.tickDistance * 100.0 * 0.6);
        } else {
            this.roll = 0.0F;
        }
    }

    private void render() {
        EntityDimensions dimensions = this.player.getDimensions(this.player.getPose());
        // The mod's rolling direction is the camera yaw, and the server's body yaw lags behind it
        // or follows movement instead, so the rolling shell faces the camera yaw directly.
        float cameraYaw = this.player.getYRot();

        STACK.pushMatrix();
        if (this.rolling) {
            // A rolling wearer is the shell itself in the mod, so the whole model is turned around
            // the axis it travels over. The displays are anchored at the player's centre, which is
            // also the point the mod rolls around, so the turn goes before the step down to the
            // feet. The axis is the wearer's own left-right one, not the world's.
            float yaw = cameraYaw * Mth.DEG_TO_RAD;
            STACK.rotate(new Quaternionf().rotationAxis(this.roll * Mth.DEG_TO_RAD,
                    Mth.cos(yaw), 0.0F, Mth.sin(yaw)));
        }
        // The displays are anchored at the player's centre, so the model starts from the feet.
        STACK.translate(0.0F, -dimensions.height() / 2, 0.0F);
        if (this.rolling) {
            EntityModelTransforms.livingEntityTransform(this.player, STACK, cameraYaw, matrix -> {
                matrix.scale(0.9375f);
            });
        } else {
            EntityModelTransforms.livingEntityTransform(this.player, STACK, matrix -> {
                // AvatarRenderer.scale shrinks the player model and its worn layers by this factor,
                // which brings the model-space head top down to the vanilla head height. Without it
                // hats and other wearables ride about a tenth of a block too high.
                matrix.scale(0.9375f);
            });
        }

        for (var worn : this.worn) {
            var model = worn.model().model();
            if (this.rolling) {
                model.setupRolling();
            } else {
                model.setWalk(this.walk.position(), this.walk.speed());
                model.setupAnim(this.player);
            }
            model.render(STACK, (part, matrix, hidden) ->
                    this.updateElement(worn.model(), part, matrix, hidden));
        }

        STACK.popMatrix();
    }

    /** Replaces every display, used when the worn set changes or the player turns invisible. */
    private void rebuild(List<WornArmorModels.Worn> models) {
        for (var map : this.elements.values()) {
            for (var displays : map.values()) {
                this.removeElement(displays.others());
                if (displays.wearer() != null) {
                    this.removeElement(displays.wearer());
                }
            }
        }
        this.elements.clear();
        this.worn.clear();
        this.worn.addAll(models);

        for (var worn : this.worn) {
            Map<ModelPart, PartDisplays> map = new IdentityHashMap<>();
            for (var part : worn.model().model().allParts()) {
                var stack = worn.model().modelParts().apply(part);
                if (stack == null) {
                    continue;
                }
                var item = stack.get();
                // The wearer gets a copy that snaps into place, everybody else gets one that is
                // smoothed like their view of the wearer's body. Body pieces skip the wearer's copy.
                var displays = new PartDisplays(
                        worn.visibleToWearer()
                                ? this.createDisplay(item, WEARER_TELEPORT_DURATION, p -> p == this.player)
                                : null,
                        this.createDisplay(item, OTHER_TELEPORT_DURATION, p -> p != this.player));
                map.put(part, displays);
            }
            this.elements.put(worn.model(), map);
        }
    }

    private ItemDisplayElement createDisplay(ItemStack stack, int teleportDuration,
                                             Predicate<ServerPlayer> visibleTo) {
        var element = ItemDisplayElementUtil.createSimple(stack);
        element.setInterpolationDuration(1);
        element.setTeleportDuration(teleportDuration);
        element.setViewRange(2);
        element.setVisibilityPredicate(visibleTo);
        this.updateDisplayElement(element);
        this.addElement(element);
        return element;
    }

    private void updateElement(PolyModelInstance<WornArmorModel> model, ModelPart part, Matrix4f matrix,
                               boolean hidden) {
        var displays = this.elements.get(model).get(part);
        if (displays == null || hidden) {
            return;
        }

        if (displays.wearer() != null) {
            this.updateElement(displays.wearer(), matrix);
        }
        this.updateElement(displays.others(), matrix);
    }

    private void updateElement(ItemDisplayElement element, Matrix4f matrix) {
        this.updateDisplayElement(element);
        this.updateRainbowGlint(element);
        element.setTransformation(matrix);
        element.startInterpolationIfDirty();
    }

    /**
     * LayerRainbow draws the whole wearer again with a rainbow glint shader when the base
     * RainbowUtil type is set. A vanilla client cannot run the mod's glint shader and the wearer's
     * skin is not a display this holder can redraw, so the patch approximates the effect on the
     * wearer's Alex's Mobs wearable displays with the vanilla enchantment glint. The player's own
     * skin and vanilla armour pieces are unaffected.
     */
    private void updateRainbowGlint(ItemDisplayElement element) {
        boolean rainbow = RainbowUtil.getRainbowType(this.player) > 0;
        var stack = element.getItem();
        boolean glinted = Boolean.TRUE.equals(stack.get(DataComponents.ENCHANTMENT_GLINT_OVERRIDE));
        if (rainbow == glinted) {
            return;
        }
        var copy = stack.copy();
        if (rainbow) {
            copy.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, Boolean.TRUE);
        } else {
            copy.remove(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
        }
        element.setItem(copy);
    }

    /**
     * The same cube drawn once per kind of viewer, with the smoothing each of them needs. The wearer
     * copy is absent for pieces that would only get in the way of their own camera.
     */
    private record PartDisplays(ItemDisplayElement wearer, ItemDisplayElement others) {
    }

    private void updateDisplayElement(ItemDisplayElement element) {
        EntityDimensions dimensions = this.player.getDimensions(this.player.getPose());
        element.setDisplaySize(dimensions.width() * 2, dimensions.height() * 2);
        element.setOffset(new Vec3(0, dimensions.height() / 2, 0));
    }
}
