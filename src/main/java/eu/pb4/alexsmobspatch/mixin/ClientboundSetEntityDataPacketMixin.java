package eu.pb4.alexsmobspatch.mixin;

import com.github.alexthe666.alexsmobs.misc.AMCompat;
import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.polymer.common.impl.entity.InternalEntityHelpers;
import eu.pb4.polymer.core.api.entity.PolymerEntity;
import eu.pb4.polymer.core.impl.interfaces.EntityAttachedPacket;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.List;

import net.minecraft.network.syncher.EntityDataSerializer;

/**
 * Removes Alex's Mobs-only tracked fields and closes the resulting field-id gaps.
 *
 * <p>The priority matters: Polymer rewrites the same argument ({@code polymer$createEntries}) at the
 * default priority 1000 and a PolymerEntity may add fields of its own there, so this has to run
 * after it (the higher priority runs last for this injection). Illager Expansion's player-emulated
 * mobs, for example, drop everything from the client's avatar fields upwards and then add the
 * skin-parts byte back at the server's field id; shifting before that would leave the byte at the
 * client's absorption slot.
 */
@Mixin(value = ClientboundSetEntityDataPacket.class, priority = 1500)
public abstract class ClientboundSetEntityDataPacketMixin {
    /**
     * Id of {@code ALEXSMOBS_CITADEL_DATA}, the CompoundTag field Alex's Mobs adds to every
     * LivingEntity. It is injected at the tail of {@code LivingEntity.defineSynchedData}, so it is
     * the first id after the vanilla entity and living fields: 8 + 7 = 15. Every later field,
     * including the ones Avatar and Player add, is therefore one higher than on an unmodded client.
     */
    private static final int CITADEL_FIELD_ID = 15;

    @Shadow @Final private int id;

    @ModifyArg(method = "write(Lnet/minecraft/network/RegistryFriendlyByteBuf;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundSetEntityDataPacket;pack(Ljava/util/List;Lnet/minecraft/network/RegistryFriendlyByteBuf;)V"))
    private List<SynchedEntityData.DataValue<?>> alexsmobsPatch$removeCustomFields(
            List<SynchedEntityData.DataValue<?>> values) {
        if (values == null) {
            return null;
        }

        var entity = alexsmobsPatch$resolveEntity();
        var polymerEntity = entity == null ? null : PolymerEntity.get(entity);
        // Any entity the client receives as a living entity has the client's living layout, so
        // its tracked data needs the same renumbering as a real player's. This covers Illager
        // Expansion's player-emulated illagers (which otherwise put their skin-parts byte on the
        // player's absorption float) and its Stray-emulated SurrenderedEntity (whose Skeleton
        // field would otherwise be out of range on the client).
        boolean livingClientLayout = entity instanceof LivingEntity
                && (polymerEntity == null || alexsmobsPatch$visibleAsLiving(polymerEntity));

        var result = values.stream().map(value -> {
            if (value.serializer() == AMCompat.OPTIONAL_UUID || value.serializer() == AMCompat.COMPOUND_TAG) {
                return null;
            }
            // An unmodded client has no slot for the Citadel field, so every field after it needs
            // its original one-back id. This applies to players as well: the ids that follow the
            // gap are Avatar's main hand and skin parts and then Player's absorption, score and
            // shoulder parrots, and sending any of them unshifted makes the client reject the
            // packet with "Invalid entity data item type".
            if (livingClientLayout && value.id() > CITADEL_FIELD_ID) {
                return shifted(value);
            }
            return value;
        }).filter(java.util.Objects::nonNull).toList();

        return result;
    }

    /** True when the entity reaches the client with a living entity's tracked data layout. */
    @Unique
    private static boolean alexsmobsPatch$visibleAsLiving(PolymerEntity polymerEntity) {
        try {
            // PacketContext is only used by mods that pick a type per viewer; it is null for
            // packets built outside Polymer's own synchronizer.
            var type = polymerEntity.getPolymerEntityType(PacketContext.get());
            // EntityType.getBaseClass() only reports Entity, so ask Polymer's cached example
            // entity instead; it gives the real client class for PLAYER, STRAY, INTERACTION, etc.
            return type != null && InternalEntityHelpers.isLivingEntity(type);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * Polymer attaches the entity to metadata packets it hands to its own synchronizer, but packets
     * produced by other paths carry no attachment, so fall back to the server's entity lookup.
     */
    @Unique
    private Entity alexsmobsPatch$resolveEntity() {
        var attached = EntityAttachedPacket.get(this, id);
        if (attached != null) {
            return attached;
        }

        try {
            MinecraftServer server = AlexsMobsPatch.server();
            if (server == null) {
                return null;
            }

            for (var level : server.getAllLevels()) {
                var entity = level.getEntity(id);
                if (entity != null) {
                    return entity;
                }
            }
        } catch (Throwable ignored) {
            // Off the server thread or no context: leave the packet untouched.
        }

        return null;
    }

    private static <T> SynchedEntityData.DataValue<T> shifted(SynchedEntityData.DataValue<T> value) {
        EntityDataSerializer<T> serializer = value.serializer();
        return new SynchedEntityData.DataValue<>(value.id() - 1, serializer, value.value());
    }
}
