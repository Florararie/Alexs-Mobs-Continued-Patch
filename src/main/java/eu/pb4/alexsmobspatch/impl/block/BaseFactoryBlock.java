package eu.pb4.alexsmobspatch.impl.block;

import eu.pb4.factorytools.api.block.FactoryBlock;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModel;
import eu.pb4.factorytools.api.virtualentity.BlockModel;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiFunction;

/**
 * A vanilla collision stand-in with an optional display-entity model.
 *
 * <p>{@code ticking} asks Polymer to tick the holder every tick. A model that only draws the block
 * does not need that, but one that reads the world (the capsid's stored item) does.
 */
public record BaseFactoryBlock(
        BlockState clientState,
        BiFunction<BlockState, BlockPos, BlockModel> modelFunction,
        boolean ticking
) implements FactoryBlock, PolymerTexturedBlock {
    public BaseFactoryBlock(BlockState clientState, BiFunction<BlockState, BlockPos, BlockModel> modelFunction) {
        this(clientState, modelFunction, false);
    }

    public static final BaseFactoryBlock BARRIER = new BaseFactoryBlock(
            Blocks.BARRIER.defaultBlockState(), BlockStateModel::longRange
    );
    public static final BaseFactoryBlock PLANT = new BaseFactoryBlock(
            PolymerBlockResourceUtils.requestEmpty(BlockModelType.PLANT), BlockStateModel::midRange
    );

    @Override
    public boolean tickElementHolder(ServerLevel world, BlockPos pos, BlockState initialBlockState) {
        return this.ticking;
    }

    @Override
    public BlockState getPolymerBlockState(BlockState state, PacketContext context) {
        return this.clientState;
    }

    @Override
    public @Nullable ElementHolder createElementHolder(ServerLevel world, BlockPos pos, BlockState initialBlockState) {
        return this.modelFunction.apply(initialBlockState, pos);
    }

    @Override
    public boolean isIgnoringBlockInteractionPlaySoundExceptedEntity(BlockState state, ServerPlayer player,
            InteractionHand hand, ItemStack stack, ServerLevel world, BlockHitResult blockHitResult) {
        return true;
    }
}
