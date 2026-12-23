package eu.pb4.alexsmobspatch.impl.tick;

import com.github.alexthe666.alexsmobs.entity.util.RockyChestplateUtil;
import com.github.alexthe666.alexsmobs.item.AMItemRegistry;
import com.github.alexthe666.alexsmobs.item.ItemBloodSprayer;
import com.github.alexthe666.alexsmobs.item.ItemDimensionalCarver;
import com.github.alexthe666.alexsmobs.item.ItemHemolymphBlaster;
import com.github.alexthe666.alexsmobs.item.ItemPocketSand;
import com.github.alexthe666.alexsmobs.item.ItemStinkRay;
import com.github.alexthe666.alexsmobs.misc.AMCompat;
import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import com.mojang.datafixers.util.Pair;
import eu.pb4.alexsmobspatch.impl.entity.BoardVisuals;
import eu.pb4.alexsmobspatch.impl.entity.RopeVisuals;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;


/**
 * Per-tick fixes for the parts of the mod that assume a client with the mod installed.
 *
 * <p>These fixes cover movement and effects that only a client-side player has: leggings wall
 * climb, rocky chestplate rolling, dimensional carver progress, held-item sounds, sprayer
 * reloads and pocket sand. The server half of each is repeated here and translated into something
 * a vanilla client reacts to.
 */
public final class UtilityTicks {
    private UtilityTicks() {
    }

    /** Armour slots hidden on clients during a roll. Hands are never touched. */
    private static final EquipmentSlot[] ROLL_ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };
    /** Players whose armour layers are hidden on nearby clients during a roll. */
    private static final Set<UUID> ROLL_HIDDEN = new HashSet<>();
    /** Players given the temporary roll invisibility effect because they had none. */
    private static final Set<UUID> ROLL_EFFECT = new HashSet<>();
    /** The carve each player is holding, from the click that started it to the release. */
    private static final Map<UUID, Carve> CARVING = new HashMap<>();
    /** The item each player is holding in use and when that use started. */
    private static final Map<UUID, Use> USING = new HashMap<>();

    private record Use(ItemStack stack, int startTick) {
    }

    /** The dust a rolling wearer kicks up around the rolling rock model. */
    private static final ParticleOptions ROLL_DUST = new DustParticleOptions(0xD8C49A, 1.4f);

    /** One live carve, at the carve point the mod stored where the portal will open. */
    private record Carve(double x, double y, double z) {
    }

    public static void register() {
        // The mod reads the jumping flag for the flying fish boots, which a server player only
        // has through the last input packet. Set it before the world ticks the players so the
        // mod's living tick sees the key held this tick.
        ServerTickEvents.START_SERVER_TICK.register(server -> {
            for (var player : server.getPlayerList().getPlayers()) {
                player.setJumping(player.getLastClientInput().jump());
            }
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (var player : server.getPlayerList().getPlayers()) {
                climb(player);
                roll(player);
                carve(player);
                useSounds(player);
                reloadBlasters(player);
            }
            CARVING.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            USING.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            ROLL_HIDDEN.removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            ROLL_EFFECT.removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            ChargeTiming.removeIf(id -> server.getPlayerList().getPlayer(id) == null);
            RopeVisuals.purge(server);
            BoardVisuals.purge();
        });
        // A rope is made of saved display entities; a display whose anchor is gone would otherwise
        // be written into the world and come back after a restart pointing at nothing.
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> RopeVisuals.discardAll());
        pocketSandHint();
    }

    /**
     * Tells a survival player why the pocket sand did nothing.
     *
     * <p>The mod takes its sand out of the inventory and only makes a stack out of thin air in
     * creative, so on the beach with an empty inventory the shot is simply skipped. The mod gives no
     * sign of that; a click that does nothing is what made it look like a patch bug.
     */
    private static void pocketSandHint() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.PASS;
            }
            var stack = serverPlayer.getItemInHand(hand);
            if (!(stack.getItem() instanceof ItemPocketSand)
                    || serverPlayer.isCreative()
                    || serverPlayer.getCooldowns().isOnCooldown(stack)
                    // A pocket sand that is down to its last point is refused by the
                    // unbreakable-tools rule, which has a message of its own.
                    || stack.getDamageValue() >= stack.getMaxDamage() - 1
                    || hasSand(serverPlayer)) {
                return InteractionResult.PASS;
            }
            serverPlayer.sendOverlayMessage(Component.literal("Pocket sand needs sand in your inventory")
                    .withStyle(ChatFormatting.GRAY));
            return InteractionResult.PASS;
        });
    }

    private static boolean hasSand(ServerPlayer player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (ItemPocketSand.IS_SAND.test(player.getInventory().getItem(i))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Reloads the sprays at the last point of durability instead of after it.
     *
     * <p>The mod reloads a spray from the ammo in the inventory once it is no longer usable, and
     * {@code isUsable} stops a point short of breaking so the item never gets destroyed. That last
     * point is also the point at which the unbreakable-tools mod refuses to use anything, so the
     * click that should reload never reaches the mod and the spray is stuck. Reloading as soon as
     * the last point is reached keeps the item away from that rule while behaving the same way.
     */
    private static void reloadBlasters(ServerPlayer player) {
        for (var hand : InteractionHand.values()) {
            var stack = player.getItemInHand(hand);
            var item = stack.getItem();
            if (item != AMItemRegistry.BLOOD_SPRAYER.get() && item != AMItemRegistry.HEMOLYMPH_BLASTER.get()) {
                continue;
            }
            if (stack.getDamageValue() < stack.getMaxDamage() - 1) {
                continue;
            }

            var ammo = findAmmo(player, item);
            if (ammo.isEmpty() && !player.isCreative()) {
                continue;
            }
            if (!ammo.isEmpty()) {
                ammo.shrink(1);
            }
            AMCompat.addCooldown(player.getCooldowns(), item, 20);
            stack.setDamageValue(0);
            return;
        }
    }

    private static ItemStack findAmmo(ServerPlayer player, Item item) {
        var predicate = item == AMItemRegistry.BLOOD_SPRAYER.get()
                ? ItemBloodSprayer.IS_BLOOD : ItemHemolymphBlaster.HEMOLYMPH;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            var stack = player.getInventory().getItem(i);
            if (predicate.test(stack)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    /**
     * Centipede leggings, as in {@code ServerEvents}: while pressed against a wall the player is
     * held to it and lifted, or held still while sneaking. The mod keys this off
     * {@code horizontalCollision}, which is only ever set where the entity moves itself, so the wall
     * is probed in front of the player instead.
     */
    private static void climb(ServerPlayer player) {
        if (player.getItemBySlot(EquipmentSlot.LEGS).getItem() != AMItemRegistry.CENTIPEDE_LEGGINGS.get()
                || player.isInWater()) {
            return;
        }

        Input input = player.getLastClientInput();
        if (!input.forward() || input.backward()) {
            return;
        }

        Vec3 look = player.getLookAngle();
        Vec3 direction = new Vec3(look.x, 0.0, look.z);
        if (direction.lengthSqr() < 1.0e-4) {
            return;
        }
        direction = direction.normalize();

        AABB probe = player.getBoundingBox()
                .move(direction.x * 0.3, 0.0, direction.z * 0.3)
                .contract(0.0, 0.02, 0.0);
        if (!player.level().getBlockCollisions(player, probe).iterator().hasNext()) {
            return;
        }

        Vec3 motion = player.getDeltaMovement();
        double up = player.isShiftKeyDown() ? 0.0 : 0.1;
        player.setDeltaMovement(Mth.clamp(motion.x, -0.15, 0.15), up, Mth.clamp(motion.z, -0.15, 0.15));
        player.fallDistance = 0.0f;
        PlayerMotion.push(player);
    }

    /**
     * Rocky chestplate: the roll damages mobs server-side, but the movement and the boulder the
     * wearer becomes only exist client-side.
     *
     * <p>The mod cancels the living entity render and draws its rock model in its place. A real
     * hidden invisibility effect hides the player body through the normal entity tracker, so it
     * also works for the wearer and for clients that start tracking mid-roll. Vanilla invisibility
     * still draws armour layers and held items, so only the four armour slots are emptied in the
     * equipment packet sent to nearby clients; the main hand and off hand are never touched, which
     * keeps held items in sync and stops slot switching from hiding them. The dedicated rolling
     * model (see {@code WornArmorModels}) is a separate display entity and shows the boulder for
     * the wearer as well as others, with beige dust at the feet.
     */
    private static void roll(ServerPlayer player) {
        boolean rolling = player.getItemBySlot(EquipmentSlot.CHEST).getItem() == AMItemRegistry.ROCKY_CHESTPLATE.get()
                && RockyChestplateUtil.getRollingTicksLeft(player) > 0;

        if (rolling) {
            PlayerMotion.push(player);
            updateRollInvisibility(player);
            if (ROLL_HIDDEN.add(player.getUUID()) || player.tickCount % 5 == 0) {
                // Resend while rolling so a client that starts tracking the roller mid-roll also
                // gets the hidden armour layers.
                setRollArmorHidden(player, true);
            }
            if (player.tickCount % 2 == 0) {
                player.level().sendParticles(ROLL_DUST, player.getX(), player.getY() + 0.45, player.getZ(),
                        4, 0.35, 0.35, 0.35, 0.0);
            }
        } else {
            if (ROLL_HIDDEN.remove(player.getUUID())) {
                setRollArmorHidden(player, false);
            }
            removeRollInvisibility(player);
        }
    }

    /**
     * Gives a rolling player the real invisibility effect without particles or an icon.
     *
     * <p>An invisibility effect the player already had is left alone. Only an effect added by the
     * roll is refreshed and later removed.
     */
    private static void updateRollInvisibility(ServerPlayer player) {
        UUID id = player.getUUID();
        var effect = player.getEffect(MobEffects.INVISIBILITY);
        if (ROLL_EFFECT.contains(id)) {
            if (effect == null || effect.getDuration() <= 2) {
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 10, 0, true, false, false));
            }
        } else if (effect == null) {
            ROLL_EFFECT.add(id);
            player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 10, 0, true, false, false));
        }
    }

    /** Removes an invisibility effect added by the roll, but leaves a longer potion effect alone. */
    private static void removeRollInvisibility(ServerPlayer player) {
        if (!ROLL_EFFECT.remove(player.getUUID())) {
            return;
        }
        var effect = player.getEffect(MobEffects.INVISIBILITY);
        if (effect != null && effect.getDuration() <= 10) {
            player.removeEffect(MobEffects.INVISIBILITY);
        }
    }

    /**
     * Hides or restores only the wearer's armour layers on the wearer and nearby clients.
     *
     * <p>The hands are not included, so held items keep their normal updates while rolling and
     * when switching slots. Every armour slot is included so slots that are empty on restore clear
     * the hidden copies as well.
     */
    private static void setRollArmorHidden(ServerPlayer wearer, boolean hidden) {
        var slots = new ArrayList<Pair<EquipmentSlot, ItemStack>>(ROLL_ARMOR_SLOTS.length);
        for (var slot : ROLL_ARMOR_SLOTS) {
            slots.add(Pair.of(slot, hidden ? ItemStack.EMPTY : wearer.getItemBySlot(slot)));
        }

        var equipment = new ClientboundSetEquipmentPacket(wearer.getId(), slots);
        wearer.connection.send(equipment);
        for (var other : wearer.level().getPlayers(player -> player != wearer
                && player.distanceToSqr(wearer) < 96.0 * 96.0)) {
            other.connection.send(equipment);
        }
    }

    /**
     * The sounds the mod's chargeable items play from the player themself.
     *
     * <p>{@code Entity.playSound} excludes the entity that made the sound when it is a player: a
     * vanilla client plays its own item sounds locally instead, so the server deliberately does not
     * send them back. Here the client holds a bow, which plays nothing, so the player hears none of
     * the mod's sounds while everybody around them does. The same sound is therefore sent to the
     * player on the tick the mod would have played it.
     */
    private static void useSounds(ServerPlayer player) {
        UUID id = player.getUUID();
        var previous = USING.get(id);
        if (!player.isUsingItem()) {
            USING.remove(id);
            if (previous != null) {
                released(player, previous);
            }
            return;
        }

        var stack = player.getUseItem();
        if (previous == null || previous.stack().getItem() != stack.getItem()) {
            // A copy, because the item that is being fired is damaged on the same tick it fires and
            // the release still has to see the state the use started in.
            previous = new Use(stack.copy(), player.tickCount);
            USING.put(id, previous);
        }
        usingTick(player, stack);
    }

    /** The sounds the mod repeats while the button is held. */
    private static void usingTick(ServerPlayer player, ItemStack stack) {
        var random = player.getRandom();
        var item = stack.getItem();
        if (item == AMItemRegistry.VINE_LASSO.get()) {
            if (player.tickCount % 7 == 0) {
                playLocally(player, AMSoundRegistry.VINE_LASSO.get(), 1.0f, 1.0f + spread(random, 0.2f));
            }
        } else if (item == AMItemRegistry.BLOOD_SPRAYER.get()) {
            if (ItemBloodSprayer.isUsable(stack) && player.tickCount % 2 == 0) {
                playLocally(player, SoundEvents.LAVA_POP, 1.0f, 1.2f + spread(random, 0.2f));
            }
        } else if (item == AMItemRegistry.HEMOLYMPH_BLASTER.get()) {
            if (ItemHemolymphBlaster.isUsable(stack) && player.tickCount % 2 == 0) {
                playLocally(player, SoundEvents.LAVA_POP, 1.0f, 0.5f + spread(random, 0.2f));
            }
        }
    }

    /** The sounds the mod plays once when the button is released. */
    private static void released(ServerPlayer player, Use use) {
        var random = player.getRandom();
        var item = use.stack().getItem();
        if (item == AMItemRegistry.SQUID_GRAPPLE.get() && !player.isFallFlying()) {
            playLocally(player, AMSoundRegistry.GIANT_SQUID_TENTACLE.get(), 1.0f, 1.0f + spread(random, 0.2f));
        } else if (item == AMItemRegistry.STINK_RAY.get() && ItemStinkRay.isUsable(use.stack())
                && player.tickCount - use.startTick() >= 10) {
            // The stink ray only fires after ten ticks of holding, and only then does it sound.
            // Its four variants are picked by the client from the pack's sounds.json.
            playLocally(player, AMSoundRegistry.STINK_RAY.get(), 1.0f, 0.9f + spread(random, 0.2f));
        }
    }

    private static float spread(RandomSource random, float amount) {
        return (random.nextFloat() - random.nextFloat()) * amount;
    }

    /** Sends one sound to one player, which is what {@code Entity.playSound} refuses to do. */
    private static void playLocally(ServerPlayer player, SoundEvent sound, float volume, float pitch) {
        player.connection.send(new ClientboundSoundPacket(Holder.direct(sound), SoundSource.PLAYERS,
                player.getX(), player.getY(), player.getZ(), volume, pitch,
                player.getRandom().nextLong()));
    }

    /**
     * Starts the carve whose use the mod has just opened.
     *
     * <p>The mod's own carve lives on the stack tag and on its use: {@code onUseTick} swings, makes
     * the dust and opens the portal at the end of the 200 ticks, and stops all of it with
     * {@code stopUsingItem} when the player is more than three blocks from the point. Everything the
     * patch draws therefore follows that use, from its first tick to however it ends - release, the
     * distance rule, or the portal itself - which is exactly the span the base client draws for too.
     * A click that does not open a use (the portal cooldown, or a carver with no durability left)
     * starts nothing here, because the client goes on sending use packets while the button is held.
     *
     * <p>The point comes from the mod's tag, because that is where the mod will open the portal, and
     * is traced the same way the mod traces it if the tag has none yet.
     */
    public static void beginCarve(ServerPlayer player, ItemStack stack) {
        if (!(stack.getItem() instanceof ItemDimensionalCarver)) {
            return;
        }
        if (CARVING.containsKey(player.getUUID())) {
            // The same hold, seen again through the use packets the client keeps sending.
            return;
        }

        double x;
        double y;
        double z;
        var tag = AMCompat.getOrCreateTag(stack);
        if (AMCompat.getBoolean(tag, "HASBLOCK")) {
            x = AMCompat.getDouble(tag, "BLOCKX");
            y = AMCompat.getDouble(tag, "BLOCKY");
            z = AMCompat.getDouble(tag, "BLOCKZ");
        } else {
            // `ItemDimensionalCarver.rayTracePortal`: 1.5 blocks along the look vector, stopping at
            // blocks and fluids. The nearest facing is the face the ray hit, so the stored point
            // sits a tenth of a block in front of that face.
            var eye = player.getEyePosition(1.0f);
            var hit = player.level().clip(new ClipContext(eye,
                    eye.add(player.getLookAngle().scale(1.5)),
                    ClipContext.Block.OUTLINE, ClipContext.Fluid.ANY, player));
            var dir = Direction.orderedByNearest(player)[0];
            x = hit.getLocation().x - dir.getStepX() * 0.1;
            y = hit.getLocation().y - dir.getStepY() * 0.1;
            z = hit.getLocation().z - dir.getStepZ() * 0.1;
        }

        CARVING.put(player.getUUID(), new Carve(x, y, z));
    }

    /** Ends the held carve, which the release packet does. */
    public static void endCarve(ServerPlayer player) {
        CARVING.remove(player.getUUID());
    }

    /**
     * Dimensional carver: the mod shows progress by spawning its own digging and wormhole particles
     * into the block it is carving, from the client. Nothing arrives here, so the same point is
     * streamed as vanilla portal particles instead, the progress the mod's digging particle carries
     * as the vanilla block breaking overlay, and the arm swing the mod animates on its own client as
     * a swing packet, which the server only sends to the players around the carver.
     *
     * <p>The use is the authority for all of it. The mod ticks its carve from its own use counter, so
     * the progress is read from that counter too, and the swing stops the tick the use does. A
     * vanilla client cannot show a swing on the arm while it is holding an item in use - the
     * first-person renderer draws the use pose instead of the swing - so this is what the base mod
     * looks like there as well; the swing is for the carver's own third-person model and for the
     * players around them.
     */
    private static void carve(ServerPlayer player) {
        var carve = CARVING.get(player.getUUID());
        if (carve == null) {
            return;
        }
        if (!player.isUsingItem() || !(player.getUseItem().getItem() instanceof ItemDimensionalCarver)) {
            endCarve(player);
            return;
        }

        int elapsed = ItemDimensionalCarver.MAX_TIME - player.getUseItemRemainingTicks();
        if (elapsed < 0 || elapsed >= ItemDimensionalCarver.MAX_TIME) {
            endCarve(player);
            return;
        }

        var hand = player.getUsedItemHand();
        player.connection.send(new ClientboundAnimatePacket(player,
                hand == InteractionHand.MAIN_HAND
                        ? ClientboundAnimatePacket.SWING_MAIN_HAND
                        : ClientboundAnimatePacket.SWING_OFF_HAND));

        double x = carve.x();
        double y = carve.y();
        double z = carve.z();
        var level = player.level();
        var random = player.getRandom();

        if (elapsed % 5 == 0) {
            playLocally(player, SoundEvents.NETHERITE_BLOCK_HIT, 1.0f, 0.5f + random.nextFloat());
        }

        if (random.nextFloat() < 0.2f) {
            level.sendParticles(ParticleTypes.PORTAL,
                    x + random.nextGaussian() * 0.1, y + random.nextGaussian() * 0.1,
                    z + random.nextGaussian() * 0.1, 0, random.nextGaussian() * 0.1,
                    -0.1, random.nextGaussian() * 0.1, 1.0);
        }

        // The mod's own digging particle grows in place for the whole carve; vanilla reverse
        // portal dust at the carve point is the closest particle a vanilla client can draw.
        level.sendParticles(ParticleTypes.REVERSE_PORTAL, x, y, z, 0, 0.0, 0.0, 0.0, 1.0);
    }
}
