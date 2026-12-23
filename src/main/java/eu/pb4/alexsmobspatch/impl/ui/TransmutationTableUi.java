package eu.pb4.alexsmobspatch.impl.ui;

import com.github.alexthe666.alexsmobs.block.AMBlockRegistry;
import com.github.alexthe666.alexsmobs.config.AMConfig;
import com.github.alexthe666.alexsmobs.inventory.MenuTransmutationTable;
import com.github.alexthe666.alexsmobs.tileentity.TileEntityTransmutationTable;
import eu.pb4.sgui.api.elements.GuiElement;
import eu.pb4.sgui.api.elements.GuiElementBuilder;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * The transmutation table's screen, drawn inside a plain chest menu.
 *
 * <p>The mod opens a menu of its own, which only a client running the mod can draw. A vanilla
 * client needs a screen it already knows, so this is a six row chest whose art is the mod's screen
 * laid out for the chest's slot grid (see {@link TransmutationTableAssets}). The menu the mod
 * itself would open is still the thing doing the work: its container, its slot rules and its
 * transmute call are used as they are, so the table behaves exactly as the mod defines it.
 *
 * <p>The three results are chest slots holding the table's rolled possibilities, drawn as items so
 * they can be clicked. The mod's rows also print what each one costs; a chest cannot draw text in
 * its slots, so the cost goes on the item's tooltip instead, green when it is affordable and red
 * when it is not. Clicking a result spends the level and replaces whatever is in the input slot
 * with the result, which is what the mod's own buttons do.
 */
public final class TransmutationTableUi extends SimpleGui {
    /** Column four, row four of the chest: the mod's input socket. */
    private static final int INPUT_SLOT = 40;
    /** Column one of rows one, two and three: one result per row, where the mod draws them. */
    private static final int[] RESULT_SLOTS = {1, 10, 19};
    /** The mod's cost text sits in its result bars; here it is a tooltip line. */
    private static final String COST_KEY = "alexsmobs.container.transmutation_table.cost";
    private static final int AFFORDABLE_COLOR = 0x55FF55;
    private static final int TOO_EXPENSIVE_COLOR = 0xFF5555;

    private final MenuTransmutationTable menu;
    private final TileEntityTransmutationTable table;
    private final BlockPos pos;
    private final Slot input;
    private final ItemStack[] shown = {ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
    private boolean shownAffordable;

    private TransmutationTableUi(ServerPlayer player, BlockPos pos, TileEntityTransmutationTable table) {
        super(MenuType.GENERIC_9x6, player, false);
        this.table = table;
        this.pos = pos;
        // The mod's own menu: it holds the input container and the transmute rules, and rolls the
        // table on open when it has nothing to show yet.
        this.menu = new MenuTransmutationTable(0, player.getInventory(),
                ContainerLevelAccess.create(player.level(), pos), player, table);
        this.input = this.menu.slots.getFirst();
        this.setTitle(TransmutationTableAssets.title());
        this.setSlot(INPUT_SLOT, this.input);
        this.refresh();
    }

    /** Takes over from the mod's menu, which a vanilla client cannot open. */
    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (!level.getBlockState(hit.getBlockPos()).is(AMBlockRegistry.TRANSMUTATION_TABLE.get())) {
                return InteractionResult.PASS;
            }

            // Sneaking with something in hand is how the client asks to place that block against
            // the table instead of using it; vanilla skips the block's own use then, and so does
            // this.
            if (player.isSecondaryUseActive()
                    && (!player.getMainHandItem().isEmpty() || !player.getOffhandItem().isEmpty())) {
                return InteractionResult.PASS;
            }

            // This callback is the only way in: the mod's own handler opens its menu, which the
            // client cannot draw. Consuming the click on both sides keeps it from running; the
            // hand is whichever one the client decided to use, and it sends only one packet.
            if (level.isClientSide() || player.isSpectator()) {
                return InteractionResult.SUCCESS;
            }

            if (player instanceof ServerPlayer serverPlayer
                    && level.getBlockEntity(hit.getBlockPos()) instanceof TileEntityTransmutationTable table) {
                new TransmutationTableUi(serverPlayer, hit.getBlockPos(), table).open();
            }
            return InteractionResult.SUCCESS;
        });
    }

    @Override
    public void onTick() {
        super.onTick();
        // Breaking the table closes the screen the way it closes the mod's: what was in the input
        // goes back to the player.
        if (!this.player.level().getBlockState(this.pos).is(AMBlockRegistry.TRANSMUTATION_TABLE.get())) {
            this.close();
            return;
        }
        this.refresh();
    }

    @Override
    public void onRemoved() {
        super.onRemoved();
        // The mod's menu drops the input when it is closed; a chest menu has no other way to.
        this.menu.removed(this.player);
    }

    /** Shows the table's current possibilities, and the result of having nothing in the input. */
    private void refresh() {
        var affordable = this.canAfford();
        var hasInput = !this.input.getItem().isEmpty();
        for (var i = 0; i < RESULT_SLOTS.length; i++) {
            var result = hasInput ? this.table.getPossibility(i) : ItemStack.EMPTY;
            if (affordable == this.shownAffordable && ItemStack.matches(result, this.shown[i])) {
                continue;
            }

            this.shown[i] = result.copy();
            if (result.isEmpty()) {
                this.clearSlot(RESULT_SLOTS[i]);
            } else {
                this.setSlot(RESULT_SLOTS[i], this.result(i, result, affordable));
            }
        }
        this.shownAffordable = affordable;
    }

    private GuiElement result(int row, ItemStack stack, boolean affordable) {
        return GuiElementBuilder.from(stack)
                .addLoreLine(Component.translatable(COST_KEY)
                        .append(" " + AMConfig.transmutingExperienceCost)
                        .withStyle(Style.EMPTY.withColor(affordable ? AFFORDABLE_COLOR : TOO_EXPENSIVE_COLOR)))
                .setCallback(() -> this.menu.transmute(this.player, row))
                .build();
    }

    private boolean canAfford() {
        return this.player.experienceLevel >= AMConfig.transmutingExperienceCost
                || this.player.getAbilities().instabuild;
    }
}
