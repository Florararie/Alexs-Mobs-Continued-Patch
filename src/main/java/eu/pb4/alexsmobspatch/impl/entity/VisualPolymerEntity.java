package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCrimsonMosquito;
import com.github.alexthe666.alexsmobs.entity.EntityEnderiophageRocket;
import com.github.alexthe666.alexsmobs.entity.EntityFart;
import com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear;
import com.github.alexthe666.alexsmobs.entity.EntityGuster;
import com.github.alexthe666.alexsmobs.entity.EntityHemolymph;
import com.github.alexthe666.alexsmobs.entity.EntityMosquitoSpit;
import com.github.alexthe666.alexsmobs.entity.EntitySandShot;
import com.github.alexthe666.alexsmobs.entity.EntitySquidGrapple;
import com.github.alexthe666.alexsmobs.entity.EntityStraddleboard;
import com.github.alexthe666.alexsmobs.entity.EntityVoidPortal;
import eu.pb4.alexsmobspatch.impl.tick.PlayerMotion;
import eu.pb4.polymer.core.api.entity.PolymerEntity;
import eu.pb4.polymer.virtualentity.api.data.DisplayEntityData;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.util.Brightness;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Shows one mod entity as a single item display.
 *
 * <p>The mod entity is only the carrier: taking over its packets replaces it with an item display,
 * so everything the mod does with it (movement, damage, despawn rules) is untouched. The sprite is
 * an item model the pack generates, which is why the display needs no virtual entity holder.
 */
public final class VisualPolymerEntity implements PolymerEntity {
    private final Entity entity;
    private final EntityVisuals.Visual visual;
    /** Players whose interaction carrier was last moved to the rider offset. */
    private final Set<UUID> shiftedRiders = new HashSet<>();

    public VisualPolymerEntity(Entity entity, EntityVisuals.Visual visual) {
        this.entity = entity;
        this.visual = visual;
        if (entity instanceof EntityGrizzlyBear bear) {
            // The bear's animated model is a holder of per-part displays attached to the entity.
            new BearVisuals(bear);
        } else if (entity instanceof com.github.alexthe666.alexsmobs.entity.EntityVoidWormShot shot) {
            new VoidWormShotVisuals(shot);
        } else if (entity instanceof com.github.alexthe666.alexsmobs.entity.EntityTendonSegment segment) {
            new TendonVisuals(segment);
        } else {
            // Other ported mobs use the shared holder and their own model and pose code.
            MobVisuals.create(entity);
        }
    }

    @Override
    public EntityType<?> getPolymerEntityType(PacketContext context) {
        var type = this.visual.clientType();
        return type != null ? type : EntityType.ITEM_DISPLAY;
    }

    @Override
    public void modifyRawTrackedData(List<SynchedEntityData.DataValue<?>> data, ServerPlayer player, boolean initial) {
        // Entities sent as a real vanilla type keep that type's own fields; only the display carrier
        // needs display fields, and adding them to a vanilla arrow would corrupt its layout.
        if (this.visual.clientType() != null) {
            // The client's interaction carrier starts as a one-block cube, and it is what the
            // client clicks. It gets the entity's own dimensions so the box a vanilla client
            // targets, stands on or rides is the one the mod's entity really has. The board keeps
            // its own constants because its entity box is smaller than the board that is drawn.
            if (this.entity instanceof EntityStraddleboard) {
                addRaw(data, 8, EntityDataSerializers.FLOAT, 1.5f);
                addRaw(data, 9, EntityDataSerializers.FLOAT, 0.35f);
            } else if (this.entity instanceof EntityGrizzlyBear) {
                // BearVisuals sends new sizes whenever the mod switches between its standing and
                // resting boxes, since the mod's tracked data does not change with them.
                addRaw(data, 8, EntityDataSerializers.FLOAT, this.entity.getBbWidth());
                addRaw(data, 9, EntityDataSerializers.FLOAT, this.entity.getBbHeight());
            } else if (this.entity instanceof EntityCrimsonMosquito) {
                // Always use the base mod's flying box (FLIGHT_SIZE); its walking box is smaller
                // and made the client struggle to hit the mosquito before it took off.
                addRaw(data, 8, EntityDataSerializers.FLOAT, CrimsonMosquitoVisuals.INTERACTION_WIDTH);
                addRaw(data, 9, EntityDataSerializers.FLOAT, CrimsonMosquitoVisuals.INTERACTION_HEIGHT);
            } else if (this.entity instanceof LivingEntity) {
                // MobVisuals keeps the interaction's saved size in step when a mob changes pose.
                addRaw(data, 8, EntityDataSerializers.FLOAT, this.entity.getBbWidth());
                addRaw(data, 9, EntityDataSerializers.FLOAT, this.entity.getBbHeight());
            }
            return;
        }

        var name = EntityVisuals.modelName(this.visual, this.entity);
        var stack = ItemStack.EMPTY;
        if (name != null) {
            stack = new ItemStack(Items.PAPER);
            stack.set(DataComponents.ITEM_MODEL, EntityVisuals.modelId(name));
            if (this.entity instanceof EntitySandShot sand) {
                // The mod colours the sand by the guster it came from, so the model carries a tint
                // hook and the colour travels as the stack's dye.
                stack.set(DataComponents.DYED_COLOR,
                        new DyedItemColor(EntityGuster.getColorForVariant(sand.getVariant())));
            }
        }

        var scale = this.visual.scale();
        add(data, DisplayEntityData.Item.ITEM, stack);
        add(data, DisplayEntityData.SCALE, new Vector3f(scale, scale, scale));
        add(data, DisplayEntityData.BILLBOARD, this.visual.billboard());
        // The client moves the display through the positions it receives. The mod's projectiles
        // are tracked at vanilla's three-tick interval, and a display slides between updates over
        // this many ticks; at one it would arrive in a single jump and read as twenty steps a
        // second, because a display only interpolates for its own duration and has no other
        // smoothing of its own.
        add(data, DisplayEntityData.TELEPORTATION_DURATION, 3);
        // A mob's model stands on the ground at the entity's own feet, so it gets the shadow its
        // own renderer would have cast; a projectile is centred on the entity and gets none.
        add(data, DisplayEntityData.SHADOW_RADIUS, this.entity instanceof LivingEntity living
                ? Math.min(1.0f, living.getBbWidth() * 0.5f) : 0.0f);
        // The client culls a display by this box, which starts at the entity and grows upwards and
        // outwards. The sprite is centered on the entity, so the box has to reach past its top half.
        add(data, DisplayEntityData.WIDTH, scale);
        add(data, DisplayEntityData.HEIGHT, scale);
        if (this.visual.fullBright()) {
            add(data, DisplayEntityData.BRIGHTNESS, Brightness.FULL_BRIGHT.pack());
        }
        // RenderCachalotEcho lifts its arcs a quarter block above the entity, which is also
        // where the echo trail particle is sent; the display sprite is centred on the entity,
        // so without this lift the particle floats above the visible arc.
        if (this.entity instanceof com.github.alexthe666.alexsmobs.entity.EntityCachalotEcho) {
            add(data, DisplayEntityData.TRANSLATION, new Vector3f(0.0f, 0.25f, 0.0f));
        }
        if (this.visual.billboard() == EntityVisuals.FIXED
                && (this.entity instanceof EntityHemolymph || this.entity instanceof EntityMosquitoSpit
                || this.entity instanceof EntitySandShot)) {
            // The mod's projectiles aim themselves with yRot = atan2(dx, dz) and
            // xRot = atan2(dy, horizontal), the negative of the yaw and pitch a display applies.
            // Their display orientation therefore mirrors the shot around Z. Cancel it and turn
            // the model, whose nose is its -Z end, onto the actual travel direction so the dart
            // and its fins point where it is going instead of looking sideways or frozen.
            float yaw = this.entity.getYRot() * Mth.DEG_TO_RAD;
            float pitch = this.entity.getXRot() * Mth.DEG_TO_RAD;
            float cosPitch = Mth.cos(pitch);
            var direction = new Vector3f(Mth.sin(yaw) * cosPitch, Mth.sin(pitch),
                    Mth.cos(yaw) * cosPitch);
            var displayRotation = new Quaternionf().rotationYXZ(-yaw, pitch, 0.0f);
            var aim = new Quaternionf().rotationTo(0.0f, 0.0f, 1.0f,
                    direction.x, direction.y, direction.z);
            add(data, DisplayEntityData.LEFT_ROTATION,
                    new Quaternionf(displayRotation).invert().mul(aim));
        }
        if (this.entity instanceof EntityVoidPortal portal) {
            // The mod's renderer turns a flat quad onto the carved face with this rotation, and then
            // shifts the quad half a block along the face's own axes. That shift is what made the
            // portal look displaced: it is not the same for every face. A floor portal is pushed
            // north-east, while a wall portal is pushed half a block sideways and half a block up
            // or down depending on which wall it was carved into, so a portal and its sister (which
            // the mod carves on the opposite face) end up on opposite sides of the position they
            // share. The quad is centred on the entity here instead, which is where the mod's own
            // particles are and reads the same from every direction.
            // A display applies its own yaw and pitch before the rotation it is given, so those are
            // taken back out for the quad to keep the mod's orientation.
            var rotation = new Quaternionf(portal.getAttachmentFacing().getOpposite().getRotation());
            var inverseBillboard = new Quaternionf().rotationYXZ(
                    -this.entity.getYRot() * Mth.DEG_TO_RAD,
                    this.entity.getXRot() * Mth.DEG_TO_RAD, 0.0f).invert();
            var leftRotation = new Quaternionf(inverseBillboard).mul(rotation)
                    .mul(new Quaternionf().rotationY((float) Math.PI));
            add(data, DisplayEntityData.LEFT_ROTATION, leftRotation);
            // The quad is centred on the portal itself; any local translation is rotated by the
            // billboard frame and shifts the portal up or down as the viewer moves around it.
            add(data, DisplayEntityData.TRANSLATION, new Vector3f());
        }
    }

    @Override
    public void beforeEntityTrackerTick(Set<ServerPlayerConnection> connections) {
        if (!(this.entity.level() instanceof ServerLevel level)) {
            return;
        }

        if (this.entity instanceof EntityStraddleboard board) {
            BoardVisuals.tick(board);
            return;
        }

        if (this.entity instanceof EntityFart fart) {
            StinkCloudVisuals.tick(level, fart);
            return;
        }

        if (this.visual.clientType() != null) {
            return;
        }

        if (this.entity instanceof EntityVoidPortal portal) {
            var random = portal.getRandom();
            if (random.nextFloat() < 0.5f && Math.min(portal.tickCount, portal.getLifespan()) >= 20) {
                double px = portal.getX() + random.nextDouble() * 3.0 - 1.5;
                double py = portal.getY() + random.nextDouble() * 3.0 - 1.5;
                double pz = portal.getZ() + random.nextDouble() * 3.0 - 1.5;
                level.sendParticles(ParticleTypes.PORTAL, px, py, pz, 0,
                        random.nextGaussian() * 0.1, random.nextGaussian() * 0.1,
                        random.nextGaussian() * 0.1, 1.0);
            }
        }

        if (this.entity instanceof EntityEnderiophageRocket rocket) {
            var random = rocket.getRandom();
            level.sendParticles(ParticleTypes.END_ROD, rocket.getX(), rocket.getY() - 0.3,
                    rocket.getZ(), 0, random.nextGaussian() * 0.05,
                    -rocket.getDeltaMovement().y * 0.5, random.nextGaussian() * 0.05, 1.0);
            return;
        }

        var trail = this.visual.trail();
        if (trail != null) {
            level.sendParticles(trail, this.entity.getX(),
                    this.entity.getY() + this.entity.getBbHeight() * 0.5, this.entity.getZ(),
                    1, 0.06, 0.06, 0.06, 0.0);
        }

        this.pullGrappleOwner();
        this.updateRope();
    }

    /**
     * Keeps the client-side interaction carrier under its rider where the mod's own
     * {@code positionRider} put the rider.
     *
     * <p>The carrier is a vanilla interaction entity, so the client positions a player riding it
     * with the default top-of-the-box attachment, not the mod's saddle or grab position. The
     * server already placed the player at the mod's position, so moving the invisible carrier to
     * the spot that makes the client's own vanilla placement land on the server position keeps
     * the local player exactly where the mod expects. A shoulder pet is handled the other way:
     * its passenger link is hidden from clients and its real position is teleported every tick.
     */
    @Override
    public void onEntityTrackerTick(Set<ServerPlayerConnection> connections) {
        if (this.visual.clientType() == null || !(this.entity.level() instanceof ServerLevel)) {
            return;
        }

        Map<UUID, ServerPlayerConnection> online = new HashMap<>();
        for (var connection : connections) {
            online.put(connection.getPlayer().getUUID(), connection);
        }

        boolean onPlayer = this.entity.isPassenger() && this.entity.getVehicle() instanceof Player;
        Set<UUID> stillShifted = new HashSet<>();
        for (var entry : online.entrySet()) {
            var connection = entry.getValue();
            var player = connection.getPlayer();
            if (player.getVehicle() == this.entity) {
                float carrierHeight = this.entity instanceof EntityStraddleboard
                        ? 0.35f : this.entity.getBbHeight();
                var carrierPosition = player.position()
                        .subtract(0.0, carrierHeight, 0.0)
                        .add(player.getVehicleAttachmentPoint(this.entity));
                connection.send(new ClientboundTeleportEntityPacket(this.entity.getId(),
                        new PositionMoveRotation(carrierPosition, Vec3.ZERO,
                                this.entity.getYRot(), this.entity.getXRot()),
                        Set.of(), this.entity.onGround()));
                stillShifted.add(entry.getKey());
            } else if (onPlayer) {
                this.sendPosition(connection);
            }
        }

        for (var old : this.shiftedRiders) {
            if (!stillShifted.contains(old)) {
                var connection = online.get(old);
                if (connection != null) {
                    this.sendPosition(connection);
                }
            }
        }
        this.shiftedRiders.clear();
        this.shiftedRiders.addAll(stillShifted);
    }

    private void sendPosition(ServerPlayerConnection connection) {
        connection.send(new ClientboundTeleportEntityPacket(this.entity.getId(),
                new PositionMoveRotation(this.entity.position(), Vec3.ZERO,
                        this.entity.getYRot(), this.entity.getXRot()),
                Set.of(), this.entity.onGround()));
    }

    /**
     * Keeps the rope the mod would draw from the thrower to this thing. The rope is its own set of
     * displays, because one item display cannot be two models at once and because it has to point
     * at the owner rather than follow this entity's own rotation.
     */
    private void updateRope() {
        var rope = this.visual.rope();
        var start = this.visual.ropeStart();
        if (rope == null || start == null) {
            return;
        }

        var from = start.apply(this.entity);
        if (from == null) {
            RopeVisuals.remove(this.entity);
            return;
        }
        RopeVisuals.update(this.entity, rope, from, this.entity.position(), () -> true);
    }

    /**
     * The mod pulls the grappler by adding to the owner's movement every tick, which only works on
     * a client that runs its own physics. A server player has no local physics, so the movement is
     * rebuilt here and pushed to the player's own client.
     */
    private void pullGrappleOwner() {
        if (!(this.entity instanceof EntitySquidGrapple grapple) || grapple.getStuckToPos() == null) {
            return;
        }

        if (!(grapple.getOwner() instanceof ServerPlayer owner) || owner.distanceTo(grapple) <= 2.0f) {
            return;
        }

        var move = new Vec3(grapple.getX() - owner.getX(),
                grapple.getY() - owner.getEyeHeight() / 2.0 - owner.getY(),
                grapple.getZ() - owner.getZ());
        owner.setDeltaMovement(move.normalize().scale(0.2));
        if (!owner.onGround()) {
            owner.fallDistance = 0.0f;
        }
        PlayerMotion.push(owner);
    }

    private static <T> void add(List<SynchedEntityData.DataValue<?>> data, EntityDataAccessor<T> accessor, T value) {
        data.add(SynchedEntityData.DataValue.create(accessor, value));
    }

    /** For the fields of a vanilla type whose accessors are private to it. */
    private static <T> void addRaw(List<SynchedEntityData.DataValue<?>> data, int id,
                                   EntityDataSerializer<T> serializer, T value) {
        data.add(new SynchedEntityData.DataValue<>(id, serializer, value));
    }
}
