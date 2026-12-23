package eu.pb4.alexsmobspatch.mixin.mod;

import com.github.alexthe666.alexsmobs.fabric.AlexsMobsFabric;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModelManager;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Loads FactoryTools' model lookup after all mod registration is complete. */
@Mixin(AlexsMobsFabric.class)
public abstract class AlexsMobsFabricMixin {
    @Inject(method = "onInitialize", at = @At("TAIL"))
    private void alexsmobsPatch$loadBlockModels(CallbackInfo ci) {
        eu.pb4.alexsmobspatch.impl.RegistryOverlays.logSummary();
        BuiltInRegistries.BLOCK.stream()
                .filter(block -> BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals("alexsmobs"))
                .forEach(block -> BlockStateModelManager.addBlock(BuiltInRegistries.BLOCK.getKey(block), block));
    }
}
