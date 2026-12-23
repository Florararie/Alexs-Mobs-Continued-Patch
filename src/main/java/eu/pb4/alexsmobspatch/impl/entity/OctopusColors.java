package eu.pb4.alexsmobspatch.impl.entity;

import com.google.gson.JsonParser;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * The mod's {@code OctopusColorRegistry} average block colours, precomputed for every vanilla
 * and Alex's Mobs block. The mod samples the block's particle texture on the client and averages
 * every pixel whose alpha is not zero, then uses the block's tint colour instead when it has one.
 * A server has neither textures nor the client block colour map, so the table is built from the
 * game jars into {@code octopus_colors.json}; blocks outside the table fall back to their map
 * colour. Redstone wire and the growing stems depend on the block state, so they are computed
 * from the state here the same way vanilla's tint sources do.
 */
final class OctopusColors {
    private static volatile Map<String, Integer> table;

    private OctopusColors() {
    }

    static int color(BlockState state, Entity entity) {
        String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
        if ("minecraft:redstone_wire".equals(id)) {
            int power = state.hasProperty(RedStoneWireBlock.POWER)
                    ? state.getValue(RedStoneWireBlock.POWER) : 0;
            return RedStoneWireBlock.getColorForPower(power) & 0xFFFFFF;
        }
        if ("minecraft:melon_stem".equals(id) || "minecraft:pumpkin_stem".equals(id)) {
            int age = state.hasProperty(StemBlock.AGE) ? state.getValue(StemBlock.AGE) : 0;
            return age * 32 << 16 | (255 - age * 8) << 8 | age * 4;
        }
        Integer color = table().get(id);
        if (color != null) {
            return color;
        }
        return state.getMapColor(entity.level(), entity.blockPosition()).col & 0xFFFFFF;
    }

    private static Map<String, Integer> table() {
        Map<String, Integer> loaded = table;
        if (loaded != null) {
            return loaded;
        }
        synchronized (OctopusColors.class) {
            if (table != null) {
                return table;
            }
            var result = new HashMap<String, Integer>();
            try (var stream = OctopusColors.class.getResourceAsStream(
                    "/alexsmobs-patch/octopus_colors.json")) {
                if (stream == null) {
                    throw new IllegalStateException("Missing octopus_colors.json on the classpath");
                }
                var root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8))
                        .getAsJsonObject();
                for (var entry : root.entrySet()) {
                    result.put(entry.getKey(), entry.getValue().getAsInt());
                }
            } catch (IOException e) {
                throw new IllegalStateException("Could not read octopus_colors.json", e);
            }
            table = Map.copyOf(result);
            return table;
        }
    }
}
