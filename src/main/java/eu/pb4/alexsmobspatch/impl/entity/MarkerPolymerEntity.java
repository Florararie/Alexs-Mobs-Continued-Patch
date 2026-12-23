package eu.pb4.alexsmobspatch.impl.entity;

import eu.pb4.polymer.core.api.entity.PolymerEntity;
import eu.pb4.polymer.virtualentity.api.data.DisplayEntityData;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;

import java.util.List;
import java.util.function.Consumer;

/**
 * Protocol-safe carrier for entities without a custom model yet. The display has no item, so it is
 * invisible; server-side AI and interactions remain intact. Custom models replace this per type.
 */
public final class MarkerPolymerEntity implements PolymerEntity {
    @Override
    public EntityType<?> getPolymerEntityType(PacketContext context) {
        return EntityType.ITEM_DISPLAY;
    }

    @Override
    public void modifyRawTrackedData(List<SynchedEntityData.DataValue<?>> data, ServerPlayer player, boolean initial) {
        data.add(SynchedEntityData.DataValue.create(DisplayEntityData.TELEPORTATION_DURATION, 3));
        data.add(SynchedEntityData.DataValue.create(DisplayEntityData.SHADOW_RADIUS, 0.0f));
    }

    @Override
    public void onEntityPacketSent(Consumer<Packet<?>> consumer, Packet<?> packet) {
        if (!(packet instanceof ClientboundAnimatePacket)) {
            consumer.accept(packet);
        }
    }
}
