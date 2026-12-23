package eu.pb4.alexsmobspatch.impl.block;

import com.github.alexthe666.alexsmobs.block.BlockTransmutationTable;
import com.github.alexthe666.alexsmobs.tileentity.TileEntityTransmutationTable;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModel;
import eu.pb4.polymer.virtualentity.api.attachment.BlockAwareAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Brightness;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The transmutation table block model, with the mod's animated block entity renderer rebuilt as
 * item displays. {@code RenderTransmutationTable} draws the mod's model with the base, the star
 * that bobs and turns, a pulsing glow star, a portal quad and both three-segment arms swaying;
 * the pack's static table model could only show one frozen pose, so the placed block now holds
 * one display per animated part and updates its matrix every tick from the block entity's tick
 * counter, the same way the mod's {@code ModelTransmutationTable.animate} does.
 *
 * <p>The block entity lives on the server, which is where this holder runs, so the animation
 * clock and facing are read straight from it. The block's own display model is replaced by our
 * base part, because the mod's base cube needs the same texture sheet as the rest of the table.
 */
final class TransmutationTableDisplayModel extends BlockStateModel {
    private static final float[] GLOW_ALPHAS = {64, 96, 128, 159, 191};

    private final Map<String, ItemDisplayElement> parts = new LinkedHashMap<>();
    private ItemDisplayElement glow;
    private int glowLevel = -1;

    TransmutationTableDisplayModel(BlockState state, BlockPos pos) {
        super(state, pos, 100.0f);
        // The generic block model would draw the whole frozen model; drop its elements and draw
        // every part ourselves so the animated pieces can move independently.
        for (var element : List.copyOf(getElements())) {
            removeElement(element);
        }
        addPart("base", "table_base");
        addPart("base_overlay", "table_base_overlay");
        addPart("star", "table_star");
        this.glow = addPart("star_glow", "table_star_glow_0");
        this.glow.setBrightness(Brightness.FULL_BRIGHT);
        addPart("portal", "table_portal");
        addPart("left_arm", "table_left_arm");
        addPart("left_elbow", "table_left_elbow");
        addPart("left_hand", "table_left_hand");
        addPart("right_arm", "table_right_arm");
        addPart("right_elbow", "table_right_elbow");
        addPart("right_hand", "table_right_hand");
    }

    private ItemDisplayElement addPart(String key, String model) {
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL, EntityVisuals.modelId(model));
        var element = new ItemDisplayElement(stack);
        element.setItemDisplayContext(ItemDisplayContext.FIXED);
        element.setInvisible(true);
        element.setViewRange(100.0f);
        element.setInterpolationDuration(1);
        element.setTeleportDuration(0);
        this.parts.put(key, element);
        addElement(element);
        return element;
    }

    @Override
    public void tick() {
        super.tick();
        refresh();
    }

    private void refresh() {
        if (!(this.getAttachment() instanceof BlockAwareAttachment attachment)) {
            return;
        }
        if (!(attachment.getWorld().getBlockEntity(attachment.getBlockPos())
                instanceof TileEntityTransmutationTable table)) {
            return;
        }
        float age = table.ticksExisted + 1.0f;
        Direction facing = table.getBlockState().getValue(BlockTransmutationTable.FACING);
        float rotation = switch (facing) {
            case EAST -> 90.0f;
            case SOUTH -> 180.0f;
            case WEST -> 270.0f;
            default -> 0.0f;
        };
        var face = new Matrix4f().rotateY(-(float) Math.toRadians(rotation));

        var base = new Matrix4f().translate(0.0f, 24.0f, 0.0f);
        var baseDisplay = display(base);
        apply("base", face, baseDisplay);
        apply("base_overlay", face, baseDisplay);

        float bob = (float) Math.sin(age * 0.25f) - 1.0f;
        var star = new Matrix4f(base).translate(0.0f, -12.5f + bob, 0.0f)
                .rotateY(age * 0.1f);
        var starDisplay = display(star);
        apply("star", face, starDisplay);
        apply("star_glow", face, starDisplay);
        updateGlow(age);

        float portalRz = flap(0.5f, -0.1f, true, -3.0f, 0.0f, age);
        float scaleX = 0.35f * (float) Math.sin(age * 0.5f + 1.0f) + 1.35f;
        float scaleY = 0.1f * (float) Math.cos(age * 0.5f + 1.0f) + 1.1f;
        var portal = new Matrix4f(base).translate(0.0f, -12.5f + bob, 0.0f)
                .rotateZ(portalRz).scale(scaleX, scaleY, 1.0f);
        apply("portal", face, display(portal));

        var leftArm = new Matrix4f(base).translate(6.6f, -3.3f, 0.0f)
                .rotateZ(0.3054f + flap(0.5f, 0.2f, false, 0.0f, 0.1f, age));
        var leftElbow = new Matrix4f(leftArm).translate(-1.0f, -6.0f, 0.0f)
                .rotateZ(0.4363f + flap(0.5f, 0.1f, true, 1.0f, 0.0f, age));
        var leftHand = new Matrix4f(leftElbow).translate(-3.8f, -0.8f, 0.0f)
                .rotateZ(-0.7418f + flap(0.5f, 0.1f, true, -1.0f, 0.0f, age));
        apply("left_arm", face, display(leftArm));
        apply("left_elbow", face, display(leftElbow));
        apply("left_hand", face, display(leftHand));

        var rightArm = new Matrix4f(base).translate(-6.6f, -3.3f, 0.0f)
                .rotateZ(-0.3054f + flap(0.5f, -0.2f, false, 0.0f, -0.1f, age));
        var rightElbow = new Matrix4f(rightArm).translate(1.0f, -6.0f, 0.0f)
                .rotateZ(-0.4363f + flap(0.5f, -0.1f, true, 1.0f, 0.0f, age));
        var rightHand = new Matrix4f(rightElbow).translate(3.8f, -0.8f, 0.0f)
                .rotateZ(0.7418f + flap(0.5f, -0.1f, true, -1.0f, 0.0f, age));
        apply("right_arm", face, display(rightArm));
        apply("right_elbow", face, display(rightElbow));
        apply("right_hand", face, display(rightHand));
    }

    private void apply(String key, Matrix4f face, Matrix4f local) {
        var element = this.parts.get(key);
        if (element == null) {
            return;
        }
        var matrix = new Matrix4f(face).mul(local);
        element.setTransformation(matrix);
        element.startInterpolationIfDirty();
    }

    private void updateGlow(float age) {
        float pulse = 0.5f + (float) Math.sin(age * 0.05f) * 0.25f;
        int level = Mth.clamp(Math.round((pulse - 0.25f) / 0.125f), 0, GLOW_ALPHAS.length - 1);
        if (level == this.glowLevel) {
            return;
        }
        this.glowLevel = level;
        var stack = new ItemStack(Items.PAPER);
        stack.set(DataComponents.ITEM_MODEL,
                EntityVisuals.modelId("table_star_glow_" + level));
        this.glow.setItem(stack);
    }

    private static float flap(float speed, float degree, boolean invert, float offset,
                              float weight, float age) {
        float value = Mth.cos(age * speed + offset) * degree + weight;
        return invert ? -value : value;
    }

    /**
     * Turns a model-pixel matrix into the display matrix for the part models, which are authored
     * as mob parts: the item model stores the model point at one quarter scale around the item
     * centre and its fixed display transform scales it back up by four with a half turn around Y.
     */
    private static Matrix4f display(Matrix4f modelPixels) {
        var flip = new Matrix4f().scale(1.0f, -1.0f, 1.0f);
        var m = new Matrix4f(flip).mul(modelPixels).mul(flip);
        var result = new Matrix4f().scale(-1.0f).mul(m);
        var translation = new Vector3f(m.m30(), m.m31(), m.m32()).add(0.0f, 16.0f, 0.0f)
                .div(16.0f);
        result.setTranslation(translation);
        return result;
    }
}
