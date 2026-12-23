package eu.pb4.alexsmobspatch.impl.entity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The boxes of one mod mob model, in the mod's own model pixels, grouped by the part that owns
 * them. Used both by the pack builder to write one item model per part and by the holder to know
 * which displays belong to a model.
 */
final class MobGeometry {
    /** One {@code addBox} call: corner, size, grow, texture offset and mirror flag. */
    record Box(float x, float y, float z, float width, float height, float depth, float grow,
               int u, int v, boolean mirror) {
    }

    final int textureWidth;
    final int textureHeight;
    final Map<String, List<Box>> parts;

    MobGeometry(int textureWidth, int textureHeight, Map<String, List<Box>> parts) {
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.parts = new LinkedHashMap<>();
        for (var entry : parts.entrySet()) {
            this.parts.put(entry.getKey(), List.copyOf(entry.getValue()));
        }
    }

    /** The same model with every box grown by the given number of model pixels. */
    MobGeometry grown(float extraGrow) {
        var result = new LinkedHashMap<String, List<Box>>();
        for (var entry : this.parts.entrySet()) {
            var boxes = new ArrayList<Box>();
            for (var box : entry.getValue()) {
                boxes.add(new Box(box.x(), box.y(), box.z(), box.width(), box.height(), box.depth(),
                        box.grow() + extraGrow, box.u(), box.v(), box.mirror()));
            }
            result.put(entry.getKey(), boxes);
        }
        return new MobGeometry(this.textureWidth, this.textureHeight, result);
    }

    /** The same model without the named parts, e.g. an afterimage that leaves out the eye. */
    MobGeometry without(String... names) {
        var excluded = java.util.Set.of(names);
        var result = new LinkedHashMap<String, List<Box>>();
        for (var entry : this.parts.entrySet()) {
            if (!excluded.contains(entry.getKey())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return new MobGeometry(this.textureWidth, this.textureHeight, result);
    }

    /** Builds a map of part name to boxes from alternating part names and box lists. */
    static Map<String, List<Box>> map(Object... entries) {
        var result = new LinkedHashMap<String, List<Box>>();
        for (int i = 0; i < entries.length; i += 2) {
            var name = (String) entries[i];
            var boxes = new ArrayList<Box>();
            for (var box : (List<?>) entries[i + 1]) {
                boxes.add((Box) box);
            }
            result.put(name, boxes);
        }
        return result;
    }

    static Box box(float x, float y, float z, float width, float height, float depth, int u, int v) {
        return new Box(x, y, z, width, height, depth, 0.0f, u, v, false);
    }

    static Box box(float x, float y, float z, float width, float height, float depth, int u, int v,
                   boolean mirror) {
        return new Box(x, y, z, width, height, depth, 0.0f, u, v, mirror);
    }

    static Box box(float x, float y, float z, float width, float height, float depth, float grow,
                   int u, int v, boolean mirror) {
        return new Box(x, y, z, width, height, depth, grow, u, v, mirror);
    }
}
