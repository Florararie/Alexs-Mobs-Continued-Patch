package eu.pb4.alexsmobspatch.mixin;

import eu.pb4.alexsmobspatch.impl.item.AlexsMobsPolymerItem;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * Lets the server loom accept Alex's Mobs banner pattern items.
 *
 * <p>Since 1.21.5 a banner pattern is a plain item with a {@code PROVIDES_BANNER_PATTERNS}
 * component, and the loom requires both that component and membership in
 * {@code minecraft:loom_patterns}. The base mod registers its five pattern items as plain
 * {@code Item}s with neither, so a vanilla client sees the Polymer carrier as a pattern but the
 * server's own menu still rejected the real stack on manual placement and shift-click. The
 * client-side carrier and component are set in {@link AlexsMobsPolymerItem}; these two hooks make
 * the server-side menu agree and return the matching pattern holder for the real item.
 */
@Mixin(LoomMenu.class)
public abstract class LoomMenuMixin {
    @Shadow
    @Final
    private HolderGetter<BannerPattern> patternGetter;

    @Inject(method = "isPatternItem", at = @At("HEAD"), cancellable = true)
    private static void alexsmobsPatch$acceptModPatternItem(ItemStack stack,
                                                            CallbackInfoReturnable<Boolean> cir) {
        if (AlexsMobsPolymerItem.isBannerPatternItem(stack.getItem())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getSelectablePatterns", at = @At("HEAD"), cancellable = true)
    private void alexsmobsPatch$modPatternHolder(ItemStack stack,
                                                  CallbackInfoReturnable<List<Holder<BannerPattern>>> cir) {
        var key = AlexsMobsPolymerItem.bannerPatternKey(stack.getItem());
        if (key == null) {
            return;
        }
        var holder = this.patternGetter.get(key);
        cir.setReturnValue(holder.isPresent()
                ? List.<Holder<BannerPattern>>of(holder.get())
                : List.of());
    }
}
