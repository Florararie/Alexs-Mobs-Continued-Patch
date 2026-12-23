package eu.pb4.alexsmobspatch.impl.block;

import eu.pb4.factorytools.api.block.FactoryBlock;
import eu.pb4.factorytools.api.block.model.generic.BSMMParticleBlock;
import eu.pb4.polymer.blocks.api.PolymerTexturedBlock;
import eu.pb4.polymer.virtualentity.api.ElementHolder;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * A complete server-state to vanilla-state map. States without a usable model deliberately use the
 * supplied collision-safe fallback instead of being returned unchanged to a vanilla client.
 */
public record StatePolymerBlock(
        Map<BlockState, BlockState> stateMap,
        BlockState fallbackState
) implements FactoryBlock, PolymerTexturedBlock, BSMMParticleBlock {
    public StatePolymerBlock {
        stateMap = Collections.unmodifiableMap(new IdentityHashMap<>(stateMap));
        if (fallbackState == null) {
            throw new NullPointerException("fallbackState");
        }
    }

    @Override
    public BlockState getPolymerBlockState(BlockState state, PacketContext context) {
        return this.stateMap.getOrDefault(state, this.fallbackState);
    }

    @Override
    public @Nullable ElementHolder createElementHolder(ServerLevel world, BlockPos pos, BlockState initialBlockState) {
        return null;
    }

    @Override
    public boolean isIgnoringBlockInteractionPlaySoundExceptedEntity(BlockState state, ServerPlayer player,
            InteractionHand hand, ItemStack stack, ServerLevel world, BlockHitResult blockHitResult) {
        return true;
    }
}
