package eu.pb4.alexsmobspatch.impl.entity;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The item models the effect displays show, built from the mod's own model classes.
 *
 * <p>The mod draws these as small 3D models. A display cannot run the mod's model code, so the
 * boxes below are the mod's {@code addBox} calls written as item model elements. Every coordinate
 * is the mod's model coordinate with the two conventions of an item display taken out: the item is
 * drawn with {@code -0.5} on every axis, so {@link #CENTER} is added to each coordinate to put the
 * model point back on the display, and the model's own Y axis points down while an item model's
 * points up, so Y is negated. Rotations are given in item space for the same reason; a rotation
 * about X or Z changes sign under that Y flip.
 */
final class VisualModels {
    /** The point of an item model that lands on the display's origin; see {@code EntityVisuals}. */
    private static final float CENTER = 8.0f;

    private VisualModels() {
    }

    /**
     * An item model from a list of elements, with the texture sheet's own size so the mod's pixel
     * UVs stay on the right part of it.
     */
    static String model(int textureWidth, int textureHeight, String texture, List<String> elements) {
        return "{\"texture_size\":[" + textureWidth + "," + textureHeight + "],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    /**
     * A full block cube centered on the display origin, for the underminer's crack overlay: the
     * texture is the mod's destroy stage with its semi-transparent pixels made opaque so the item
     * cutout draws the crack pattern over the block face.
     */
    static String blockCube(String texture) {
        float lo = -0.05f;
        float hi = 16.05f;
        String face = "{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}";
        String faces = "{\"down\":" + face + ",\"up\":" + face + ",\"west\":" + face
                + ",\"north\":" + face + ",\"east\":" + face + ",\"south\":" + face + "}";
        String element = "{\"from\":[" + lo + "," + lo + "," + lo + "],\"to\":[" + hi
                + "," + hi + "," + hi + "],\"faces\":" + faces + "}";
        return model(16, 16, texture, List.of(element));
    }

    /**
     * The item definition's tint hook for the pocket sand and the bear, which carry their colour
     * as the display stack's dye component (the guster variant, and the red hurt flash).
     */
    static final String DYE_TINTS = ",\"tints\":[{\"type\":\"minecraft:dye\",\"default\":-1}]";

    /**
     * The mosquito spit and the pocket sand: vanilla's llama spit model, which the mod's renderers
     * both use. Seven 2x2x2 cubes in a plus, every face sampling the same 8x4 corner of the sheet.
     */
    static String llamaSpit(String texture, boolean tint) {
        var elements = new ArrayList<String>();
        float[][] cubes = {
                {-4, 0, 0}, {0, -4, 0}, {0, 0, -4}, {0, 0, 0}, {2, 0, 0}, {0, 2, 0}, {0, 0, 2},
        };
        for (var corner : cubes) {
            elements.add(cube(corner[0], corner[1], corner[2], 2, 2, 2, 0, 0, 64, 32, tint, null));
        }
        return model(64, 32, texture, elements);
    }

    /** The pocket sand, the same llama spit shape in its dye-tinted sheet. */
    static String sandShot(String texture) {
        var elements = new ArrayList<String>();
        float[][] cubes = {
                {-4, 0, 0}, {0, -4, 0}, {0, 0, -4}, {0, 0, 0}, {2, 0, 0}, {0, 2, 0}, {0, 0, 2},
        };
        for (var corner : cubes) {
            elements.add(cube(corner[0], corner[1], corner[2], 2, 2, 2, 0, 0, 64, 32, true, null));
        }
        return model(64, 32, texture, elements);
    }

    /**
     * The hemolymph: {@code RenderHemolymph} draws four 16x4 fins around the dart's long axis and a
     * cap at its tail. The fins are four thin plates turned in 45 degree steps around that axis.
     */
    static String hemolymph(String texture) {
        var elements = new ArrayList<String>();
        for (int i = 0; i < 4; i++) {
            elements.add(plate(-2, -0.5f, -8, 4, 1, 16, 0, 0, 8, 2,
                    new Rotation("z", i * 45.0f, 0, 0, 0)));
        }
        // The cap the renderer draws at the tail, a quarter of the way in from the back.
        elements.add(plate(-2, -2, 6.6f, 4, 4, 0.8f, 0, 0, 8, 8, null));
        return model(32, 32, texture, elements);
    }

    /**
     * The giant squid tentacle the grappling squok is: one 6x14x3 box lying along the thrown axis.
     * {@code ModelSquidGrapple} hangs it off a root a block and a half up and turns it a quarter
     * back, and {@code RenderSquidGrapple} lifts it half a block and back a quarter; all of that
     * only positions it under the entity, so the box is centred here instead.
     */
    static String squidGrapple(String texture) {
        return model(128, 128, texture,
                List.of(cube(-3, -7, -1.3f, 6, 14, 3, 54, 60, 128, 128, false,
                        new Rotation("x", 90.0f, 0, 0, 0))));
    }

    /**
     * The tendon whip's claw: three 3x8x2 talons splayed around the tip. The mod's model leans them
     * back a little and its renderer opens them with the whip's progress; an item model turns an
     * element about one axis only, so the talons keep the splay that reads as a claw and lose the
     * lean.
     */
    static String tendonClaw(String texture) {
        var elements = new ArrayList<String>();
        for (float splay : new float[]{0.0f, 125.0f, -125.0f}) {
            elements.add(cube(-1.5f, -8, -2, 3, 8, 2, 0, 0, 16, 16, false,
                    new Rotation("z", -splay, 0, 0, -1)));
        }
        return model(16, 16, texture, elements);
    }

    /**
     * The farseer beam: a flat quad along +Y, one block wide and one block long, with its origin
     * at the element's lower edge (model point 8). The texture holds the tapered alpha fade.
     */
    static String farseerBeam(String texture) {
        String facesXY = "{\"north\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"},"
                + "\"south\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}}";
        String facesZY = "{\"west\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"},"
                + "\"east\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}}";
        return "{\"texture_size\":[64,64],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[{\"from\":[0,8,7.99],\"to\":[16,24,8.01],\"faces\":" + facesXY + "},"
                + "{\"from\":[7.99,8,0],\"to\":[8.01,24,16],\"faces\":" + facesZY + "}]}";
    }

    /**
     * One rope segment: a unit-long strip along the model's own Y axis, so a display can aim it at
     * anything with nothing but its yaw and pitch (the item's half turn is about Y, which leaves
     * that axis alone) and stretch it to the segment's length with the display's scale.
     */
    static String rope(String texture) {
        var elements = new ArrayList<String>();
        elements.add(strip(7, 0, 7.6f, 2, 16, 0.8f, "north", "south"));
        elements.add(strip(7.6f, 0, 7, 0.8f, 16, 2, "west", "east"));
        return model(16, 16, texture, elements);
    }

    /**
     * The mungus beam: two crossed ribbons running one block along +Y plus the cap quad at the
     * far end, matching RenderMungus's two strip quads and flickering cap.
     */
    static String mungusBeam(String texture) {
        var elements = new ArrayList<String>();
        String uvStrip = "[0,0,16,32]";
        String uvCap = "[16,0,32,16]";
        String facesXY = "{\"north\":{\"uv\":" + uvStrip + ",\"texture\":\"#tex\"},"
                + "\"south\":{\"uv\":" + uvStrip + ",\"texture\":\"#tex\"}}";
        String facesZY = "{\"west\":{\"uv\":" + uvStrip + ",\"texture\":\"#tex\"},"
                + "\"east\":{\"uv\":" + uvStrip + ",\"texture\":\"#tex\"}}";
        String facesCap = "{\"up\":{\"uv\":" + uvCap + ",\"texture\":\"#tex\"},"
                + "\"down\":{\"uv\":" + uvCap + ",\"texture\":\"#tex\"}}";
        elements.add("{\"from\":[1.6,8,7.99],\"to\":[14.4,24,8.01],\"faces\":" + facesXY + "}");
        elements.add("{\"from\":[7.99,8,1.6],\"to\":[8.01,24,14.4],\"faces\":" + facesZY + "}");
        elements.add("{\"from\":[2.4,23.99,2.4],\"to\":[13.6,24.01,13.6],\"faces\":" + facesCap + "}");
        return "{\"texture_size\":[32,32],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    /**
     * A four-sided beam tube one block long along +Y, for the mimic octopus's guardian beam.
     */
    static String guardianBeam(String texture) {
        var elements = new ArrayList<String>();
        String face = "{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}";
        elements.add("{\"from\":[4.8,8,4.8],\"to\":[11.2,24,11.2],\"faces\":{"
                + "\"north\":" + face + ",\"south\":" + face + ",\"east\":" + face
                + ",\"west\":" + face + ",\"up\":" + face + ",\"down\":" + face + "}}");
        return "{\"texture_size\":[16,16],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    /**
     * The farseer's portal: one 1x1 quad matching RenderFarseer's portal vertex range, drawn
     * camera-facing.
     */
    static String farseerPortal(String texture) {
        String face = "{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}";
        return "{\"texture_size\":[64,64],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[{\"from\":[0,4,7.99],\"to\":[16,20,8.01],\"faces\":{"
                + "\"north\":" + face + ",\"south\":" + face + "}}]}";
    }

    /**
     * A flat plate with only its two large sides, for the fins and the rope strips.
     */
    private static String strip(float x1, float y1, float z1, float width, float height, float depth,
                                String first, String second) {
        float x2 = x1 + width;
        float y2 = y1 + height;
        float z2 = z1 + depth;
        String uv = "[0,0,16,16]";
        return "{\"from\":[" + fmt(x1) + "," + fmt(y1) + "," + fmt(z1) + "],"
                + "\"to\":[" + fmt(x2) + "," + fmt(y2) + "," + fmt(z2) + "],"
                + "\"faces\":{\"" + first + "\":{\"uv\":" + uv + ",\"texture\":\"#tex\"},"
                + "\"" + second + "\":{\"uv\":" + uv + ",\"texture\":\"#tex\"}}}";
    }

    /** A plate with its own UV rectangle, in sixteenths of the texture. */
    private static String plate(float x, float y, float z, float width, float height, float depth,
                                float u, float v, float uvWidth, float uvHeight, Rotation rotation) {
        float x1 = x + CENTER;
        float x2 = x1 + width;
        float y1 = -y + CENTER;
        float y2 = y1 - height;
        float z1 = z + CENTER;
        float z2 = z1 + depth;
        String uv = "[" + fmt(u) + "," + fmt(v) + "," + fmt(u + uvWidth) + ","
                + fmt(v + uvHeight) + "]";
        String body = "{\"from\":[" + fmt(x1) + "," + fmt(Math.min(y1, y2)) + "," + fmt(z1) + "],"
                + "\"to\":[" + fmt(x2) + "," + fmt(Math.max(y1, y2)) + "," + fmt(z2) + "],"
                + "\"faces\":{\"up\":{\"uv\":" + uv + ",\"texture\":\"#tex\",\"rotation\":90},"
                + "\"down\":{\"uv\":" + uv + ",\"texture\":\"#tex\",\"rotation\":270}}}";
        return rotate(body, rotation);
    }

    /**
     * One box of a mod model, with vanilla's cube unwrap.
     *
     * @param x       the model's own corner, in its 1/16-block units
     * @param u       the texture offset, in pixels
     * @param tint    whether the faces take the stack's dye colour
     * @param rotation a turn about the box's own space, in item space, or null
     */
    private static String cube(float x, float y, float z, float width, float height, float depth,
                               int u, int v, int textureWidth, int textureHeight, boolean tint,
                               Rotation rotation) {
        float x1 = x + CENTER;
        float x2 = x1 + width;
        // The model's Y points down; an item model's points up. The box's top corner is the one
        // with the larger model coordinate, so the two swap places.
        float y1 = -(y + height) + CENTER;
        float y2 = -y + CENTER;
        float z1 = z + CENTER;
        float z2 = z1 + depth;
        // The unwrap works in whole texture pixels, which every box the mod builds is on.
        int w = Math.round(width);
        int h = Math.round(height);
        int d = Math.round(depth);

        String body = "{\"from\":[" + fmt(x1) + "," + fmt(y1) + "," + fmt(z1) + "],"
                + "\"to\":[" + fmt(x2) + "," + fmt(y2) + "," + fmt(z2) + "],"
                + "\"faces\":{" + String.join(",", List.of(
                face("down", u + d, v, w, d, textureWidth, textureHeight, tint),
                face("up", u + d + w, v, w, d, textureWidth, textureHeight, tint),
                face("west", u, v + d, d, h, textureWidth, textureHeight, tint),
                face("north", u + d, v + d, w, h, textureWidth, textureHeight, tint),
                face("east", u + d + w, v + d, d, h, textureWidth, textureHeight, tint),
                face("south", u + d + w + d, v + d, w, h, textureWidth, textureHeight, tint)
        )) + "}}";
        return rotate(body, rotation);
    }

    /**
     * The grizzly bear's parts and the boxes the mod's {@code ModelGrizzlyBear} puts in each of
     * them, in the part's own model coordinates (the box's corner as the mod writes it, with the
     * box grow). The items are the model names the pack generates, one per part that has geometry.
     *
     * <p>Each part is one display, and the holder sets its transformation to that part's matrix,
     * so the bear animates the way the mod's model does. The boxes are left in the mod's own
     * coordinates (no negation) because the holder's matrix already carries the entity's render
     * transform, which flips X and Y exactly as the vanilla renderer does. What is left to match
     * is each face's texture: the mod's unwrap is repeated in {@link #modBox} and matched face by
     * face in {@link #faceOf}.
     *
     * <p>The model's item space is the model's own space scaled by a quarter and moved to the
     * item model's centre (8), with the display's {@code fixed} transform scaling it back up by
     * four; the holder's matrix then puts every vertex at the mod's model pixel.
     */
    private record PartBox(float x, float y, float z, float width, float height, float depth,
                           float grow, int u, int v, boolean mirror) {
    }

    private static final Map<String, List<PartBox>> BEAR_PARTS = new LinkedHashMap<>();

    static {
        BEAR_PARTS.put("body", List.of(
                new PartBox(-7, -7, -19, 14, 15, 28, 0.0f, 0, 0, false),
                new PartBox(-6, 8, -19, 12, 3, 28, 0.0f, 0, 44, false)));
        BEAR_PARTS.put("midbody", List.of(
                new PartBox(-8, -8.5f, -6, 16, 17, 12, 0.1f, 27, 99, false)));
        BEAR_PARTS.put("head", List.of(
                new PartBox(-5, -5, -6, 10, 10, 8, 0.0f, 57, 0, false)));
        BEAR_PARTS.put("snout", List.of(
                new PartBox(-2, 0, -5, 4, 5, 5, 0.0f, 0, 17, false)));
        BEAR_PARTS.put("left_ear", List.of(
                new PartBox(-1.5f, -2, -1, 3, 2, 2, 0.0f, 14, 17, false)));
        BEAR_PARTS.put("right_ear", List.of(
                new PartBox(-1.5f, -2, -1, 3, 2, 2, 0.0f, 14, 17, true)));
        BEAR_PARTS.put("left_leg", List.of(
                new PartBox(-3, 0, -3, 6, 11, 8, 0.0f, 0, 76, false)));
        BEAR_PARTS.put("right_leg", List.of(
                new PartBox(-3, 0, -3, 6, 11, 8, 0.0f, 0, 76, true)));
        BEAR_PARTS.put("left_arm", List.of(
                new PartBox(-3, -3, -3, 6, 18, 7, 0.0f, 74, 78, false)));
        BEAR_PARTS.put("right_arm", List.of(
                new PartBox(-3, -3, -3, 6, 18, 7, 0.0f, 74, 78, true)));
        BEAR_PARTS.put("hat", List.of(
                new PartBox(-3, -1, -1, 6, 1, 6, 0.0f, 0, 57, false),
                new PartBox(-2, -5, 0, 4, 4, 4, 0.0f, 0, 48, false)));
        BEAR_PARTS.put("microphone", List.of(
                new PartBox(-1, -1, -4, 2, 2, 5, 0.0f, 0, 0, false),
                new PartBox(-1.5f, -1.5f, -6, 3, 3, 3, 0.0f, 15, 0, false)));
    }

    /** The bear model names, one for every part that has boxes. */
    static Iterable<String> bearParts() {
        return BEAR_PARTS.keySet();
    }

    /**
     * One bear part as an item model, on the given 128x128 sheet.
     *
     * <p>The pack draws the part at a quarter of model size around the item centre, so the
     * fixed display transform scales it back up four times, and its half turn cancels the one an
     * item display adds before drawing any item (see {@link BearVisuals}).
     */
    static String bearPart(String texture, String part) {
        return partModel(128, 128, texture, BEAR_PARTS.get(part));
    }

    /**
     * One part of any ported mob model as an item model, sampling the given texture sheet. The
     * boxes are in the model's own pixels and used exactly as {@link #bearPart} uses its boxes.
     */
    static String mobPart(MobGeometry geometry, String texture, String part, BufferedImage sheet) {
        return mobPart(geometry, geometry.textureWidth, geometry.textureHeight, texture, part, sheet);
    }

    static String mobPart(MobGeometry geometry, int textureWidth, int textureHeight, String texture,
                          String part, BufferedImage sheet) {
        return mobPart(geometry, textureWidth, textureHeight, texture, part, sheet, 0.0f);
    }

    /**
     * One part of an overlay layer: the same boxes and UVs as the base part, grown slightly in the
     * item model's own units so the layer sits just outside the part it paints over instead of
     * fighting it for the same depth.
     */
    static String mobOverlayPart(MobGeometry geometry, int textureWidth, int textureHeight,
                                 String texture, String part, BufferedImage sheet) {
        return mobPart(geometry, textureWidth, textureHeight, texture, part, sheet, 0.03f);
    }

    private static String mobPart(MobGeometry geometry, int textureWidth, int textureHeight,
                                  String texture, String part, BufferedImage sheet, float inflate) {
        var boxes = new ArrayList<PartBox>();
        for (var box : geometry.parts.get(part)) {
            boxes.add(new PartBox(box.x(), box.y(), box.z(), box.width(), box.height(),
                    box.depth(), box.grow(), box.u(), box.v(), box.mirror()));
        }
        return partModel(textureWidth, textureHeight, texture, boxes, sheet, inflate);
    }

    /**
     * The sheet size a mob's boxes need so every face stays inside it. The mod draws with
     * repeat wrapping, so a box whose unwrap runs past the sheet's edge samples the sheet again
     * from its far side; a tiled copy of the sheet makes an item model sample the same pixels.
     */
    static int[] mobSheetSize(MobGeometry geometry, int sheetWidth, int sheetHeight) {
        int needWidth = sheetWidth;
        int needHeight = sheetHeight;
        for (var boxes : geometry.parts.values()) {
            for (var box : boxes) {
                float x1 = box.x() - box.grow();
                float y1 = box.y() - box.grow();
                float z1 = box.z() - box.grow();
                float x2 = box.x() + box.width() + box.grow();
                float y2 = box.y() + box.height() + box.grow();
                float z2 = box.z() + box.depth() + box.grow();
                int w = Math.round(box.width());
                int h = Math.round(box.height());
                int d = Math.round(box.depth());
                needWidth = Math.max(needWidth, box.u() + 2 * (w + d));
                needHeight = Math.max(needHeight, box.v() + d + h);
            }
        }
        int width = sheetWidth;
        while (width < needWidth) {
            width *= 2;
        }
        int height = sheetHeight;
        while (height < needHeight) {
            height *= 2;
        }
        return new int[]{width, height};
    }

    /**
     * Builds a humanoid armour item model for one equipment asset. Each layer is the standard
     * outer-layer humanoid mesh (head plus hat for the head slot, body plus arms for the chest
     * slot); a second layer is grown a hair so its overlay sits above the base. The head slot
     * uses the mod's model-origin convention so the display aligns with the mob part matrices.
     */
    static String armorModel(String slot, List<String> sprites, List<Boolean> tinted) {
        List<PartBox> boxes = "head".equals(slot)
                ? List.of(new PartBox(-4, -8, -4, 8, 8, 8, 1.0f, 0, 0, false),
                        new PartBox(-4, -8, -4, 8, 8, 8, 1.5f, 32, 0, false))
                : List.of(new PartBox(-4, 0, -2, 8, 12, 4, 1.0f, 16, 16, false));
        return armorPartModel(boxes, sprites, tinted);
    }

    static String armorArmModel(boolean left, List<String> sprites, List<Boolean> tinted) {
        List<PartBox> boxes = left
                ? List.of(new PartBox(-1, -2, -2, 4, 12, 4, 1.0f, 40, 16, true))
                : List.of(new PartBox(-3, -2, -2, 4, 12, 4, 1.0f, 40, 16, false));
        return armorPartModel(boxes, sprites, tinted);
    }

    private static String armorPartModel(List<PartBox> boxes, List<String> sprites,
                                         List<Boolean> tinted) {
        var elements = new ArrayList<String>();
        for (int layer = 0; layer < sprites.size(); layer++) {
            String key = "l" + layer;
            boolean tint = tinted.get(layer);
            for (var box : boxes) {
                elements.add(partElement(box, 64, 32, null, layer * 0.01f, false, "#" + key, tint));
                elements.add(partElement(box, 64, 32, null, layer * 0.01f, true, "#" + key, tint));
            }
        }
        var textures = new StringBuilder();
        for (int layer = 0; layer < sprites.size(); layer++) {
            if (layer > 0) {
                textures.append(',');
            }
            textures.append("\"l").append(layer).append("\":\"").append(sprites.get(layer))
                    .append("\"");
        }
        return "{\"texture_size\":[64,32],"
                + "\"textures\":{\"particle\":\"" + sprites.get(0) + "\"," + textures + "},"
                + "\"display\":{\"fixed\":{\"rotation\":[0,180,0],\"translation\":[0,0,0],\"scale\":[4,4,4]}},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    private static String partModel(int textureWidth, int textureHeight, String texture,
                                    List<PartBox> boxes) {
        return partModel(textureWidth, textureHeight, texture, boxes, null, 0.0f);
    }

    private static String partModel(int textureWidth, int textureHeight, String texture,
                                    List<PartBox> boxes, BufferedImage sheet, float inflate) {
        var elements = new ArrayList<String>();
        for (var box : boxes) {
            // The mod draws every model with entityCutoutNoCull, so both sides of each face are
            // visible. An item model draws a face from one side only, so each box is joined by a
            // second copy with its corners swapped, which puts a reversed face on the same plane
            // for every face of the box. That is what lets the moose's painted antler face be
            // read from below and the open top of the mungus' shoe show its sole, without copying
            // one face's texture onto the box's opposite side.
            elements.add(partElement(box, textureWidth, textureHeight, sheet, inflate, false));
            elements.add(partElement(box, textureWidth, textureHeight, sheet, inflate, true));
        }
        return "{\"texture_size\":[" + textureWidth + "," + textureHeight + "],"
                + "\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"display\":{\"fixed\":{\"rotation\":[0,180,0],\"translation\":[0,0,0],\"scale\":[4,4,4]}},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    /**
     * A model with no elements: the item is drawn as nothing, but an item display still casts the
     * shadow its own data asks for, which is how the bear keeps its shadow at ground level.
     */
    static String emptyModel(String texture) {
        return "{\"texture_size\":[16,16],"
                + "\"textures\":{\"particle\":\"" + texture + "\"},\"elements\":[]}";
    }

    /**
     * One box of a mob part, in the mod's own coordinates, grown by its box grow as the mod's
     * {@code BasicModelPart.ModelBox} grows it.
     *
     * <p>An item face is named after the side of the item model's box it lies on, which has Y up
     * while a mob model has Y down and the holder flips it. The face therefore samples the mod's
     * quad at the same model coordinate: the item's {@code up} is the box's larger Y, its
     * {@code down} the smaller Y, {@code north} the smaller Z and {@code west} the smaller X.
     */
    private static String partElement(PartBox part, int textureWidth, int textureHeight,
                                      BufferedImage sheet, float inflate, boolean reverse) {
        return partElement(part, textureWidth, textureHeight, sheet, inflate, reverse, "#tex", true);
    }

    private static String partElement(PartBox part, int textureWidth, int textureHeight,
                                      BufferedImage sheet, float inflate, boolean reverse,
                                      String textureKey, boolean tint) {
        float x1 = part.x() - part.grow();
        float y1 = part.y() - part.grow();
        float z1 = part.z() - part.grow();
        float x2 = part.x() + part.width() + part.grow();
        float y2 = part.y() + part.height() + part.grow();
        float z2 = part.z() + part.depth() + part.grow();
        var box = modBox(x1, y1, z1, x2, y2, z2, Math.round(part.width()),
                Math.round(part.height()), Math.round(part.depth()), part.u(), part.v(),
                part.mirror());
        var faces = new ArrayList<String>();
        float sizeX = part.width();
        float sizeY = part.height();
        float sizeZ = part.depth();
        for (int face = 0; face < FACE_NAMES.length; face++) {
            // A face whose two in-plane axes are zero would be a line or a point. Drawing it on
            // an item model can smear its UV across a whole sheet pixel, which showed up as stray
            // coloured pixels beside the leafcutter ant's head.
            boolean degenerate = switch (face) {
                case 0, 1 -> sizeX == 0.0f || sizeZ == 0.0f;
                case 2, 3 -> sizeX == 0.0f || sizeY == 0.0f;
                default -> sizeY == 0.0f || sizeZ == 0.0f;
            };
            if (degenerate) {
                continue;
            }
            faces.add(faceOf(box, face, part.mirror(), reverse, textureWidth, textureHeight,
                    sheet, textureKey, tint));
        }
        float minX = CENTER + x1 * 0.25f - inflate;
        float minY = CENTER + y1 * 0.25f - inflate;
        float minZ = CENTER + z1 * 0.25f - inflate;
        float maxX = CENTER + x2 * 0.25f + inflate;
        float maxY = CENTER + y2 * 0.25f + inflate;
        float maxZ = CENTER + z2 * 0.25f + inflate;
        // A model can have a flat wing or tail. An item element needs a little thickness to cast
        // its two faces, so a zero-size axis gets a hair of depth without moving its UVs.
        if (maxX - minX < 0.005f) {
            float mid = (minX + maxX) / 2.0f;
            minX = mid - 0.01f;
            maxX = mid + 0.01f;
        }
        if (maxY - minY < 0.005f) {
            float mid = (minY + maxY) / 2.0f;
            minY = mid - 0.01f;
            maxY = mid + 0.01f;
        }
        if (maxZ - minZ < 0.005f) {
            float mid = (minZ + maxZ) / 2.0f;
            minZ = mid - 0.01f;
            maxZ = mid + 0.01f;
        }
        // A reversed copy writes the larger corner first, so each named face lies on the same
        // plane as the original's opposite face but faces the other way.
        float fromX = reverse ? maxX : minX;
        float fromY = reverse ? maxY : minY;
        float fromZ = reverse ? maxZ : minZ;
        float toX = reverse ? minX : maxX;
        float toY = reverse ? minY : maxY;
        float toZ = reverse ? minZ : maxZ;
        return "{\"from\":[" + fmt(fromX) + "," + fmt(fromY) + "," + fmt(fromZ)
                + "],\"to\":[" + fmt(toX) + "," + fmt(toY) + "," + fmt(toZ) + "],"
                + "\"faces\":{" + String.join(",", faces) + "}}";
    }

    /**
     * An item model's six faces, with the corners the game builds each one from written as the
     * corner of the mob's box they come from.
     *
     * <p>Bit 0 of a corner is the box's larger X, bit 1 its larger Y, bit 2 its larger Z, and the
     * item model's box is written in the same (unnegated) coordinates, so each item face's
     * vertices are the game's {@code FaceInfo} corners for that face: for {@code up}, for example,
     * {@code {minX, maxY, minZ}} first. The axis and side each face samples is the plane of the
     * mob box it lies on.
     */
    private static final String[] FACE_NAMES = {"up", "down", "north", "south", "west", "east"};
    private static final int[][] FACE_CORNERS = {
            {0b010, 0b110, 0b111, 0b011}, // up
            {0b100, 0b000, 0b001, 0b101}, // down
            {0b011, 0b001, 0b000, 0b010}, // north
            {0b110, 0b100, 0b101, 0b111}, // south
            {0b010, 0b000, 0b100, 0b110}, // west
            {0b111, 0b101, 0b001, 0b011}, // east
    };
    private static final char[] FACE_AXIS = {'y', 'y', 'z', 'z', 'x', 'x'};

    /**
     * One item face of a mob box: the quad of the mod's unwrap it comes from, and the rectangle of
     * the sheet and turn that put that quad's pixels where the game's face expects them.
     */
    private static String faceOf(ModBox box, int face, boolean mirror, boolean reverse,
                                 int textureWidth, int textureHeight, BufferedImage sheet) {
        return faceOf(box, face, mirror, reverse, textureWidth, textureHeight, sheet, "#tex", true);
    }

    private static String faceOf(ModBox box, int face, boolean mirror, boolean reverse,
                                 int textureWidth, int textureHeight, BufferedImage sheet,
                                 String textureKey, boolean tint) {
        // modBox writes its six quads in this order: down, up, west (mirrored swaps it to the
        // other plane), north, east (likewise), south. Picking the quad by its role instead of
        // searching by coordinate keeps mirrored and flat boxes (wings, tails, feet) on the right
        // face. A reversed element's face lies on the plane of the opposite face, so it samples
        // that face's quad.
        int quadIndex = quadIndexFor(reverse ? face ^ 1 : face, mirror);
        int flat = flatQuad(box, face, sheet);
        if (flat >= 0) {
            quadIndex = flat;
        }
        Quad quad = box.quads()[quadIndex];
        // Which pixel of the sheet each of the game's four corners samples. A reversed element
        // has its corners swapped, so each vertex lies at the opposite corner of the box.
        var wanted = new int[4][];
        for (int i = 0; i < 4; i++) {
            int bits = FACE_CORNERS[face][i];
            if (reverse) {
                bits ^= 0b111;
            }
            float x = (bits & 1) != 0 ? box.x2() : box.x1();
            float y = (bits & 2) != 0 ? box.y2() : box.y1();
            float z = (bits & 4) != 0 ? box.z2() : box.z1();
            int found = 0;
            for (int j = 0; j < 4; j++) {
                var corner = quad.corners()[j];
                if (near(corner.x(), x) && near(corner.y(), y) && near(corner.z(), z)) {
                    found = j;
                    break;
                }
            }
            wanted[i] = quad.pixels()[found];
        }
        int uMin = Integer.MAX_VALUE;
        int uMax = Integer.MIN_VALUE;
        int vMin = Integer.MAX_VALUE;
        int vMax = Integer.MIN_VALUE;
        for (var pixel : wanted) {
            uMin = Math.min(uMin, pixel[0]);
            uMax = Math.max(uMax, pixel[0]);
            vMin = Math.min(vMin, pixel[1]);
            vMax = Math.max(vMax, pixel[1]);
        }
        // A quad that the turn cannot line up is one the mod's box mirrors, so try the sheet's own
        // rectangle turned over as well: which side of it comes first is all a mirrored box changes.
        float uvScaleU = 16.0f / textureWidth;
        float uvScaleV = 16.0f / textureHeight;
        for (int flips = 0; flips < 4; flips++) {
            boolean flipU = (flips & 1) != 0;
            boolean flipV = (flips & 2) != 0;
            int a = flipU ? uMax : uMin;
            int c = flipU ? uMin : uMax;
            int b = flipV ? vMax : vMin;
            int d = flipV ? vMin : vMax;
            int[][] corners = {{a, b}, {a, d}, {c, d}, {c, b}};
            for (int turn = 0; turn < 4; turn++) {
                var matches = true;
                for (int i = 0; i < 4 && matches; i++) {
                    var corner = corners[(i + turn) % 4];
                    matches = wanted[i][0] == corner[0] && wanted[i][1] == corner[1];
                }
                if (matches) {
                    // A mod box may start at a negative texture offset (the eagle's hood tie uses
                    // v = -4) for zero-area side quads; item models only accept UVs in 0..16, so
                    // keep those degenerate sides at the sheet's edge.
                    a = Math.max(0, a);
                    b = Math.max(0, b);
                    c = Math.max(0, c);
                    d = Math.max(0, d);
                    String uv = "[" + fmt(a * uvScaleU) + "," + fmt(b * uvScaleV) + ","
                            + fmt(c * uvScaleU) + "," + fmt(d * uvScaleV) + "]";
                    // Every face takes the stack's dye colour, which is the red hurt flash.
                    return "\"" + FACE_NAMES[face] + "\":{\"uv\":" + uv
                            + ",\"texture\":\"" + textureKey + "\""
                            + (tint ? ",\"tintindex\":0" : "")
                            + (turn == 0 ? "" : ",\"rotation\":" + turn * 90) + "}";
                }
            }
        }
        throw new IllegalStateException("The mod's box has a face the game cannot turn");
    }

    /** The quad of a box face, in {@link #modBox}'s order. */
    private static int quadIndexFor(int face, boolean mirror) {
        return switch (face) {
            case 0 -> 1; // up
            case 1 -> 0; // down
            case 2 -> 3; // north
            case 3 -> 5; // south
            case 4 -> mirror ? 4 : 2; // west
            default -> mirror ? 2 : 4; // east
        };
    }

    private static boolean near(float a, float b) {
        return Math.abs(a - b) < 1.0e-4f;
    }

    /**
     * The quad a flat box's two large faces should both sample, or -1 for an ordinary box.
     *
     * <p>A zero-thickness box in the mod's unwrap has two strips for the two sides of its flat
     * axis, and the texture art paints only one of them: the other is left transparent. The mod
     * draws those boxes with culling off, so the painted strip shows from both sides. An item
     * display draws the two faces separately, so the blank side would vanish when viewed from
     * behind. The painted strip is found from the sheet itself, because which of the pair is
     * painted depends on how the model author unwrapped the box.
     */
    private static int flatQuad(ModBox box, int face, BufferedImage sheet) {
        if (sheet == null) {
            return -1;
        }
        int width = box.width();
        int height = box.height();
        int depth = box.depth();
        return switch (FACE_AXIS[face]) {
            case 'x' -> width == 0 ? paintedQuad(box, 2, 4, sheet) : -1;
            case 'y' -> height == 0 ? paintedQuad(box, 1, 0, sheet) : -1;
            default -> depth == 0 ? paintedQuad(box, 3, 5, sheet) : -1;
        };
    }

    private static int paintedQuad(ModBox box, int first, int second, BufferedImage sheet) {
        return coverage(box.quads()[second], sheet) > coverage(box.quads()[first], sheet)
                ? second : first;
    }

    /** How many non-transparent pixels a quad's UV rectangle holds. */
    private static int coverage(Quad quad, BufferedImage sheet) {
        int uMin = Integer.MAX_VALUE;
        int uMax = Integer.MIN_VALUE;
        int vMin = Integer.MAX_VALUE;
        int vMax = Integer.MIN_VALUE;
        for (var pixel : quad.pixels()) {
            uMin = Math.min(uMin, pixel[0]);
            uMax = Math.max(uMax, pixel[0]);
            vMin = Math.min(vMin, pixel[1]);
            vMax = Math.max(vMax, pixel[1]);
        }
        int count = 0;
        for (int y = Math.max(0, vMin); y < Math.min(sheet.getHeight(), vMax); y++) {
            for (int x = Math.max(0, uMin); x < Math.min(sheet.getWidth(), uMax); x++) {
                if ((sheet.getRGB(x, y) >>> 24) > 26) {
                    count++;
                }
            }
        }
        return count;
    }

    /** A corner of a mob's box, in the mod's own model space. */
    private record Point(float x, float y, float z) {
    }

    /** One quad of the mod's unwrap: its four corners, and the sheet pixel each of them samples. */
    private record Quad(Point[] corners, int[][] pixels) {
    }

    /** A box of a mob model, as the mod's {@code BasicModelPart.ModelBox} builds it. */
    private record ModBox(float x1, float y1, float z1, float x2, float y2, float z2,
                          int width, int height, int depth, Quad[] quads) {
    }

    /**
     * The quad faces of a mob box, in the mod's own {@code BasicModelPart.ModelBox} unwrap: the six
     * strips around the texture offset, each with the corners it hangs on.
     *
     * <p>A mirrored box is built with its two X sides swapped, which moves the strips to the box's
     * other side while each corner keeps the pixel it sampled. That is the whole of the mod's
     * mirroring, and why a mirrored limb looks like the one it was drawn from.
     */
    private static ModBox modBox(float x1, float y1, float z1, float x2, float y2, float z2,
                                 int w, int h, int d, int u, int v, boolean mirror) {
        float x = mirror ? x2 : x1;
        float f = mirror ? x1 : x2;
        var v7 = new Point(x, y1, z1);
        var v0 = new Point(f, y1, z1);
        var v1 = new Point(f, y2, z1);
        var v2 = new Point(x, y2, z1);
        var v3 = new Point(x, y1, z2);
        var v4 = new Point(f, y1, z2);
        var v5 = new Point(f, y2, z2);
        var v6 = new Point(x, y2, z2);
        int f4 = u;
        int f5 = u + d;
        int f6 = u + d + w;
        int f7 = u + d + w + w;
        int f8 = u + d + w + d;
        int f9 = u + d + w + d + w;
        int f10 = v;
        int f11 = v + d;
        int f12 = v + d + h;
        return new ModBox(x1, y1, z1, x2, y2, z2, w, h, d, new Quad[]{
                quad(new Point[]{v4, v3, v7, v0}, f5, f10, f6, f11),
                quad(new Point[]{v1, v2, v6, v5}, f6, f11, f7, f10),
                quad(new Point[]{v7, v3, v6, v2}, f4, f11, f5, f12),
                quad(new Point[]{v0, v7, v2, v1}, f5, f11, f6, f12),
                quad(new Point[]{v4, v0, v1, v5}, f6, f11, f8, f12),
                quad(new Point[]{v3, v4, v5, v6}, f8, f11, f9, f12),
        });
    }

    /** A quad whose corners sample the rectangle given by its four arguments, corners and all. */
    private static Quad quad(Point[] corners, int u1, int v1, int u2, int v2) {
        return new Quad(corners, new int[][]{{u2, v1}, {u1, v1}, {u1, v2}, {u2, v2}});
    }

    private static String face(String name, String uv) {
        return "\"" + name + "\":{\"uv\":" + uv + ",\"texture\":\"#tex\"}";
    }

    private static String face(String name, int u, int v, int width, int height, int textureWidth,
                               int textureHeight, boolean tint) {
        // Item model UVs are in sixteenths of the texture, so a pixel is 16 / size.
        float u1 = u * 16.0f / textureWidth;
        float v1 = v * 16.0f / textureHeight;
        float u2 = (u + width) * 16.0f / textureWidth;
        float v2 = (v + height) * 16.0f / textureHeight;
        return "\"" + name + "\":{\"uv\":[" + fmt(u1) + "," + fmt(v1) + "," + fmt(u2) + ","
                + fmt(v2) + "],\"texture\":\"#tex\"" + (tint ? ",\"tintindex\":0" : "") + "}";
    }

    private static String rotate(String element, Rotation rotation) {
        if (rotation == null) {
            return element;
        }
        return element.substring(0, element.length() - 1)
                + ",\"rotation\":{\"origin\":[" + fmt(rotation.originX() + CENTER) + ","
                + fmt(-rotation.originY() + CENTER) + ","
                + fmt(rotation.originZ() + CENTER) + "],\"axis\":\"" + rotation.axis()
                + "\",\"angle\":" + fmt(rotation.angle()) + "}}";
    }

    private static String fmt(float value) {
        if (value == Math.round(value)) {
            return Integer.toString((int) value);
        }
        return Float.toString(value);
    }

    /** A turn about one axis, with an origin in the mod's model space. */
    record Rotation(String axis, float angle, float originX, float originY, float originZ) {
    }
}
