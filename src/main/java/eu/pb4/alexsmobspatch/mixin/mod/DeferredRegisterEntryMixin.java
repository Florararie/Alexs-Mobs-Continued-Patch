package eu.pb4.alexsmobspatch.mixin.mod;

import eu.pb4.alexsmobspatch.impl.RegistryOverlays;
import eu.pb4.polymer.core.api.item.PolymerCreativeModeTabUtils;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.Shadow;

/** The single Fabric registration seam shared by all Alex's Mobs registries. */
@Mixin(targets = "com.github.alexthe666.alexsmobs.fabric.registries.DeferredRegister$Entry")
public abstract class DeferredRegisterEntryMixin {
    @Shadow
    private String name;
    @Shadow
    private Object value;
    @Redirect(method = "resolve", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/core/Registry;register(Lnet/minecraft/core/Registry;Lnet/minecraft/resources/Identifier;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object alexsmobsPatch$register(Registry<?> registry, Identifier id, Object value) {
        if (value instanceof CreativeModeTab tab) {
            PolymerCreativeModeTabUtils.registerPolymerCreativeModeTab(id, tab);
            return value;
        }
        return Registry.register((Registry) registry, id, value);
    }

    @Inject(method = "resolve", at = @At("TAIL"))
    private void alexsmobsPatch$overlay(Registry<?> registry, String modid, CallbackInfo ci) {
        if (!modid.equals("alexsmobs") || !RegistryOverlays.isTargetRegistry(registry)) {
            return;
        }
        RegistryOverlays.register(Identifier.fromNamespaceAndPath(modid, this.name), this.value);
    }
}
