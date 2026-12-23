package eu.pb4.alexsmobspatch.impl;

import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.alexsmobspatch.impl.block.BlockOverlays;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import eu.pb4.alexsmobspatch.impl.entity.MarkerPolymerEntity;
import eu.pb4.alexsmobspatch.impl.entity.VisualPolymerEntity;
import eu.pb4.alexsmobspatch.impl.item.AlexsMobsPolymerItem;
import eu.pb4.polymer.core.api.block.PolymerBlockUtils;
import eu.pb4.polymer.core.api.entity.PolymerEntityUtils;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.other.PolymerMenuUtils;
import eu.pb4.polymer.core.api.other.PolymerMobEffect;
import eu.pb4.polymer.core.api.other.PolymerParticleType;
import eu.pb4.polymer.core.api.other.PolymerPotion;
import eu.pb4.polymer.core.api.other.PolymerSoundEvent;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.Block;

/** Applies overlays only after the corresponding vanilla registry entry exists. */
public final class RegistryOverlays {
    private static int blocks;
    private static int items;
    private static int entities;
    private static int sounds;

    private RegistryOverlays() {
    }

    public static void register(Identifier id, Object value) {
        if (value instanceof Block block) {
            BlockOverlays.register(block);
            blocks++;
        } else if (value instanceof Item item) {
            PolymerItem.registerOverlay(item, new AlexsMobsPolymerItem(item));
            items++;
        } else if (value instanceof EntityType<?> type) {
            registerEntity(type);
            entities++;
        } else if (value instanceof SoundEvent sound) {
            registerSound(id, sound);
            sounds++;
        } else if (value instanceof MobEffect effect) {
            if (id.getNamespace().equals(AlexsMobsPatch.TARGET_MOD_ID) && id.getPath().equals("power_down")) {
                // Freddy's power-down leaves the screen almost black while the bear stays visible.
                // Vanilla Darkness is the closest a vanilla client can show: a smooth fade to
                // black fog that only sets in past eleven blocks. Blindness would close the fog
                // to five blocks, and the bear stops six blocks away, so he would vanish in it.
                PolymerMobEffect.registerOverlay(effect, (original, context) -> MobEffects.DARKNESS.value());
            } else {
                PolymerMobEffect.registerOverlay(effect);
            }
        } else if (value instanceof Potion potion) {
            PolymerPotion.registerOverlay(potion, new PolymerPotion() {
                @Override
                public Potion getPolymerReplacement(Potion original, net.fabricmc.fabric.api.networking.v1.context.PacketContext context) {
                    return Potions.WATER.value();
                }
            });
        } else if (value instanceof ParticleType<?> particle) {
            registerParticle(particle);
        } else if (value instanceof MenuType<?> menu) {
            PolymerMenuUtils.registerType(menu);
        } else if (value instanceof BlockEntityType<?> blockEntity) {
            PolymerBlockUtils.registerBlockEntity(blockEntity);
        }


    }

    /**
     * A sound event is sent to the client as a direct value carrying its own identifier, and the
     * server resource pack ships the mod's {@code sounds.json} and audio files. A client therefore
     * plays the mod's own audio under its own id, which a vanilla client could not look up as a
     * registry entry; this overlay is what makes the event a direct value.
     */
    private static void registerSound(Identifier id, SoundEvent sound) {
        PolymerSoundEvent.registerOverlay(sound);
    }

    private static <T extends net.minecraft.world.entity.Entity> void registerEntity(EntityType<T> type) {
        var visual = EntityVisuals.visual(type);
        if (visual != null) {
            // Polymer offers this overload for both its own and fastutil's Function, so the lambda
            // needs a typed target to resolve to the entity type rather than Object.
            java.util.function.Function<T, eu.pb4.polymer.core.api.entity.PolymerEntity> constructor =
                    entity -> new VisualPolymerEntity(entity, visual);
            PolymerEntityUtils.registerOverlay(type, constructor);
        } else {
            PolymerEntityUtils.registerOverlay(type, entity -> new MarkerPolymerEntity());
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void registerParticle(ParticleType<?> particle) {
        PolymerParticleType.setOverlay((ParticleType) particle, (options, context) -> ParticleTypes.POOF);
    }

    public static void logSummary() {
        AlexsMobsPatch.LOGGER.info("Registered Polymer overlays: {} blocks, {} items, {} entities, {} sounds",
                blocks, items, entities, sounds);
    }

    public static boolean isTargetRegistry(Registry<?> registry) {
        return registry == BuiltInRegistries.BLOCK || registry == BuiltInRegistries.ITEM
                || registry == BuiltInRegistries.ENTITY_TYPE || registry == BuiltInRegistries.SOUND_EVENT
                || registry == BuiltInRegistries.MOB_EFFECT || registry == BuiltInRegistries.POTION
                || registry == BuiltInRegistries.PARTICLE_TYPE || registry == BuiltInRegistries.MENU
                || registry == BuiltInRegistries.BLOCK_ENTITY_TYPE;
    }
}
