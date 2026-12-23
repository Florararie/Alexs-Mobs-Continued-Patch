package eu.pb4.alexsmobspatch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

/**
 * Keeps mod mobs that ride a player out of the client's passenger list.
 *
 * <p>The client places a passenger with the carrier's vanilla {@code positionRider}, which for a
 * shoulder pet means the top of the player's head. Their real shoulder position is computed by
 * the mod and sent as ordinary entity position updates by {@link
 * eu.pb4.alexsmobspatch.impl.entity.VisualPolymerEntity} instead. Player-ridden mobs are not
 * affected: their passenger packet names the mob, not the player.
 */
@Mixin(ClientboundSetPassengersPacket.class)
public abstract class ClientboundSetPassengersPacketMixin {
    @ModifyExpressionValue(method = "<init>(Lnet/minecraft/world/entity/Entity;)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;getPassengers()Ljava/util/List;"))
    private List<Entity> alexsmobsPatch$hideShoulderCarriers(List<Entity> original,
                                                              @Local(argsOnly = true) Entity vehicle) {
        if (!(vehicle instanceof Player)) {
            return original;
        }
        List<Entity> filtered = null;
        for (int i = 0; i < original.size(); i++) {
            Entity passenger = original.get(i);
            if (EntityVisuals.isInteractionCarrier(passenger.getType())) {
                if (filtered == null) {
                    filtered = new ArrayList<>(original.size());
                    filtered.addAll(original.subList(0, i));
                }
            } else if (filtered != null) {
                filtered.add(passenger);
            }
        }
        return filtered != null ? filtered : original;
    }
}
