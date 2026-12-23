package eu.pb4.alexsmobspatch.impl.item;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Uses one harmless vanilla carrier and leaves the model id alone, so the client resolves the
 * mod's own {@code items/<path>.json} definition. That keeps tints, overlays and any other
 * properties of the original definition that a synthesised model would drop.
 */
public record AlexsMobsPolymerItem(Item item) implements PolymerItem {
    /**
     * Items the mod charges by holding the use button, all of them with
     * {@code ItemUseAnimation.BOW}: the vine lasso, the grappling squok, the blood sprayer, the
     * stink ray and the hemolymph blaster.
     *
     * <p>Which item the client thinks it is holding decides everything about using it: the client
     * asks its own copy for the use animation and the use duration, starts using it locally and
     * only sends the release packet when it believes it was using something, and the server turns
     * that release into the shot (or into nothing, when the stink ray was not held long enough).
     *
     * <p>A bow cannot be that carrier. A vanilla bow refuses to start charging unless the player
     * has an arrow, so on an unarmed client the server would start a charge the client never
     * mirrors: the client sends no release, the charge survives across clicks and the next release
     * fires it at full power. A consumable with the bow animation starts every time and lasts as
     * long as the mod's own 72000-tick use duration, so a tap stays a tap, exactly as with the
     * mod's item.
     */
    private static final Set<String> BOW_HELD = Set.of(
            "vine_lasso", "squid_grapple", "blood_sprayer", "stink_ray", "hemolymph_blaster");

    /**
     * The carvers are held for their two hundred ticks too, but the mod draws them being swung
     * rather than pulled back, so they use the plain hold animation.
     */
    private static final Set<String> SWING_HELD = Set.of(
            "dimensional_carver", "shattered_dimensional_carver");

    @Override
    public Item getPolymerItem(ItemStack stack, PacketContext context) {
        if (this.item instanceof SpawnEggItem) {
            return Items.CHICKEN_SPAWN_EGG;
        }
        if (isBannerPatternItem(this.item)) {
            // The client loom only accepts a stack whose item is in minecraft:loom_patterns and
            // that has the PROVIDES_BANNER_PATTERNS component. A vanilla pattern item supplies the
            // tag, and modifyBasePolymerItemStack adds the component for the mod's own pattern.
            return Items.FLOWER_BANNER_PATTERN;
        }
        return isHeld(this.item) ? Items.PAPER : Items.TRIAL_KEY;
    }

    @Override
    public void modifyBasePolymerItemStack(ItemStack out, ItemStack stack, PacketContext context,
                                            HolderLookup.Provider lookup) {
        var patternKey = bannerPatternKey(this.item);
        if (patternKey != null) {
            var registry = lookup.lookup(Registries.BANNER_PATTERN);
            if (registry.isPresent()) {
                var holder = registry.get().get(patternKey);
                if (holder.isPresent()) {
                    out.set(DataComponents.PROVIDES_BANNER_PATTERNS, HolderSet.direct(holder.get()));
                }
            }
            return;
        }
        if (isGhostlyPickaxe(this.item)) {
            out.set(DataComponents.TOOL, ghostlyTool(stack));
            return;
        }
        if (!isHeld(this.item)) {
            return;
        }
        // The client only starts using a held item, and therefore only sends the release the mod
        // turns into a shot or a cancelled carve, when the item it thinks it holds can be used.
        // The sound is never reached, because the use takes an hour; it only has to exist.
        out.set(DataComponents.CONSUMABLE, new Consumable(3600.0f, heldAnimation(this.item),
                SoundEvents.GENERIC_DRINK, false, List.of()));
    }

    @Override
    public boolean isPolymerBlockInteraction(BlockState state, ServerPlayer player, InteractionHand hand,
                                              ItemStack stack, ServerLevel world, BlockHitResult hit,
                                              InteractionResult result) {
        return result.consumesAction();
    }

    @Override
    public boolean isIgnoringBlockInteractionPlaySoundExceptedEntity(BlockState state, ServerPlayer player,
                                                                       InteractionHand hand, ItemStack stack,
                                                                       ServerLevel world, BlockHitResult hit) {
        return this.item instanceof BlockItem;
    }

    /** The speed the mod's own {@code getDestroySpeed} gives every pickaxe block. */
    private static final float GHOSTLY_SPEED = 20.0f;

    /**
     * The ghostly pickaxe's tool rules, for the client's prediction.
     *
     * <p>The client works out how long a block takes from the item it thinks it is holding, and
     * the server refuses the break while its own progress is short of the whole block: the client
     * then gets the block put back and breaks it again a moment later. The mod's item mines at
     * twenty - it overrides {@code getDestroySpeed} - but it is an iron pickaxe, so its rules
     * refuse drops on the blocks only a diamond tool can harvest, and those are also the blocks
     * the server makes it mine at a third of the speed. Both halves of that have to reach the
     * client, so the real stack's rules are kept as they are and only the speed is raised.
     */
    private static Tool ghostlyTool(ItemStack stack) {
        var real = stack.get(DataComponents.TOOL);
        if (real == null) {
            return new Tool(List.of(Tool.Rule.minesAndDrops(
                    BuiltInRegistries.BLOCK.getOrThrow(BlockTags.MINEABLE_WITH_PICKAXE), GHOSTLY_SPEED)),
                    1.0f, 1, false);
        }

        var rules = new ArrayList<Tool.Rule>();
        for (var rule : real.rules()) {
            rules.add(new Tool.Rule(rule.blocks(),
                    rule.speed().isPresent() ? Optional.of(GHOSTLY_SPEED) : rule.speed(),
                    rule.correctForDrops()));
        }
        return new Tool(rules, real.defaultMiningSpeed(), real.damagePerBlock(),
                real.canDestroyBlocksInCreative());
    }

    private static boolean isGhostlyPickaxe(Item item) {
        return "ghostly_pickaxe".equals(path(item));
    }

    /** True for the mod's {@code alexsmobs:banner_pattern_<name>} items. */
    public static boolean isBannerPatternItem(Item item) {
        return bannerPatternKey(item) != null;
    }

    /** The banner pattern registry key a mod pattern item selects, or null for other items. */
    public static @org.jetbrains.annotations.Nullable ResourceKey<BannerPattern> bannerPatternKey(Item item) {
        String path = path(item);
        if (path == null || !path.startsWith("banner_pattern_")) {
            return null;
        }
        return ResourceKey.create(Registries.BANNER_PATTERN,
                Identifier.fromNamespaceAndPath("alexsmobs", path.substring("banner_pattern_".length())));
    }

    private static boolean isHeld(Item item) {
        String path = path(item);
        return path != null && (BOW_HELD.contains(path) || SWING_HELD.contains(path));
    }

    private static ItemUseAnimation heldAnimation(Item item) {
        return SWING_HELD.contains(path(item)) ? ItemUseAnimation.NONE : ItemUseAnimation.BOW;
    }

    private static @org.jetbrains.annotations.Nullable String path(Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        return id != null && id.getNamespace().equals("alexsmobs") ? id.getPath() : null;
    }
}
