package eu.pb4.alexsmobspatch.impl.block;

import com.github.alexthe666.alexsmobs.tileentity.TileEntityCapsid;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModel;
import eu.pb4.factorytools.api.virtualentity.ItemDisplayElementUtil;
import eu.pb4.polymer.virtualentity.api.attachment.BlockAwareAttachment;
import eu.pb4.polymer.virtualentity.api.elements.ItemDisplayElement;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The capsid block model with whatever is inside it drawn on top.
 *
 * <p>The mod renders the stored stack in a block entity renderer, which a vanilla client has
 * nothing to draw with, so the contents were invisible and there was no way to tell a capped
 * capsid from one that had just been converted. Here the contents are a second item display on the
 * block's own display holder, positioned and scaled the way the mod's renderer places them, so the
 * mosquito larva is visible as it goes in and the mysterious worm as it comes out.
 *
 * <p>The block entity lives on the server, which is where this holder runs too, so the stack is
 * read straight from it every tick; the element is only sent to clients as an item, which they
 * already know how to draw.
 */
final class CapsidDisplayModel extends BlockStateModel {
    /** The mod's renderer seats the stack a tenth of a block below the block's centre. */
    private static final float CONTENTS_DROP = -0.1f;
    /** And draws it larger than a dropped item, to fill the shell. */
    private static final float CONTENTS_SCALE = 1.3f;

    private final ItemDisplayElement contents = ItemDisplayElementUtil.createSimple();
    private Item lastItem;

    CapsidDisplayModel(BlockState state, BlockPos pos) {
        super(state, pos, 100);
        // The mod draws the contents as a dropped item, lying in the shell.
        this.contents.setItemDisplayContext(ItemDisplayContext.GROUND);
        this.contents.setViewRange(100);
        this.contents.setScale(new Vector3f(CONTENTS_SCALE));
        this.addElement(this.contents);
    }

    @Override
    public void tick() {
        super.tick();
        this.refresh();
    }

    private void refresh() {
        if (!(this.getAttachment() instanceof BlockAwareAttachment attachment)) {
            return;
        }
        if (!(attachment.getWorld().getBlockEntity(attachment.getBlockPos()) instanceof TileEntityCapsid capsid)) {
            return;
        }

        var stored = capsid.getItem(0);
        var item = stored.isEmpty() ? null : stored.getItem();
        if (item != this.lastItem) {
            // Only the item itself is shown: the mod repeats the stack a few times for larger
            // counts, which says nothing about what it is, and a display carries one item.
            this.contents.setItem(item == null ? ItemStack.EMPTY : new ItemStack(item));
            this.lastItem = item;
        }
        if (item == null) {
            return;
        }

        // Lifted as the capsid passes its contents to the block above, and turned to whatever
        // direction the capsid itself faces, both of which the mod animates.
        this.contents.setTranslation(new Vector3f(0.0f, capsid.floatUpProgress + CONTENTS_DROP, 0.0f));
        this.contents.setLeftRotation(new Quaternionf()
                .rotateY((capsid.getBlockAngle() + capsid.yawSwitchProgress) * Mth.DEG_TO_RAD));
    }
}
