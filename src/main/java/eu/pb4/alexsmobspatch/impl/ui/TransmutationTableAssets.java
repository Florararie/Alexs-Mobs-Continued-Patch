package eu.pb4.alexsmobspatch.impl.ui;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import eu.pb4.alexsmobspatch.AlexsMobsPatch;
import eu.pb4.factorytools.api.util.ResourceUtils;
import eu.pb4.polymer.resourcepack.api.ResourcePackBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * The transmutation table screen's background and font.
 *
 * <p>The mod's screen is 176x201 and has no player inventory of its own: it is opened as a custom
 * menu, which a vanilla client has nothing to draw with. Here the same art is cut into the
 * 176x222 of a six row chest menu instead, so the client's own chest screen draws it and the
 * client only ever sees a screen type it already knows.
 *
 * <p>Two things have to give: a chest is 21 pixels taller than the mod's screen, and its slot grid
 * is packed differently. The extra height goes into the dark table surface just above the
 * inventory panel, and the three result rows are redrawn eighteen pixels apart instead of nineteen
 * so the items land in the chest's slot cells. The art itself is the mod's texture, cut up and
 * moved around rather than redrawn, so it stays exactly as the mod drew it.
 *
 * <p>The background is a font glyph: the menu's title is drawn before any of its slots, so a
 * single character whose glyph is the whole background paints it behind everything else. A space
 * before and after the glyph moves the pen so that the title lands where the mod centres it.
 *
 * <p>The block's own model is written from here too, since it is the other half of what the mod
 * only ever draws with its own renderers.
 */
public final class TransmutationTableAssets {
    private static final int WIDTH = 176;
    private static final int HEIGHT = 222;

    /** The mod's own screen, used as the source for every part of the background. */
    private static final Identifier SOURCE = Identifier.fromNamespaceAndPath(AlexsMobsPatch.TARGET_MOD_ID,
            "gui/transmutation_table");
    private static final String TITLE_KEY = "alexsmobs.container.transmutation_table";
    /** The mod's title colour, {@code 0xFF4EFF21}. */
    private static final int TITLE_COLOR = 0x4EFF21;
    /** The mod's table surface, which the stretched rows and cleared cells are filled with. */
    private static final int SURFACE = 0xFF100C1C;

    private static final FontDescription GUI_FONT = new FontDescription.Resource(AlexsMobsPatch.id("gui"));
    private static final Style GLYPH_STYLE = Style.EMPTY.withFont(GUI_FONT).withColor(0xFFFFFF);
    /** Moves the pen from the title's left edge back to the display's, eight pixels to the left. */
    private static final char LEAD_IN = '\uE000';
    private static final char BACKGROUND = '\uE001';
    /** Moves the pen past the background to where the mod centres the title. */
    private static final char TITLE_OFFSET = '\uE002';
    /** The background's advance: its 176 pixels plus the one every bitmap glyph adds. */
    private static final int GLYPH_ADVANCE = WIDTH + 1;
    /**
     * A chest screen draws its title at y=6 with a seven pixel drop to the baseline, so an ascent of
     * thirteen puts the top of the background on the top of the screen.
     */
    private static final int ASCENT = 13;

    private TransmutationTableAssets() {
    }

    /** The title above the background, so the menu's only text is the glyph and the real title. */
    public static Component title() {
        var title = Component.translatable(TITLE_KEY);
        return Component.empty()
                .append(Component.literal("" + LEAD_IN + BACKGROUND + TITLE_OFFSET).setStyle(GLYPH_STYLE))
                .append(title.setStyle(Style.EMPTY.withColor(TITLE_COLOR)));
    }

    public static void addAssets(ResourcePackBuilder builder) {
        builder.addData(asset("textures/sgui/transmutation_table.png"), background());
        builder.addStringData(asset("font/gui.json"), font());
    }

    /**
     * The table's block model, which the mod only ever draws from its own renderer.
     *
     * <p>The mod ships a plain obsidian cube under this name and paints the real table with a
     * block entity renderer, so a vanilla client shows an obsidian block. This replaces the model
     * with the same table built out of block model elements: the base, the star, the two arms and
     * the hand, with the mod's geometry and UVs, so the display entity that stands in for the
     * block draws the table itself. Its {@code display} block is the mod's item transforms, so the
     * item looks the same way it does from the mod.
     */
    public static void addBlockModel(ResourcePackBuilder builder) {
        builder.addData("assets/" + AlexsMobsPatch.TARGET_MOD_ID + "/models/block/transmutation_table.json",
                resource("block/transmutation_table.json"));
    }

    private static byte[] resource(String path) {
        try (var stream = TransmutationTableAssets.class.getResourceAsStream("/alexsmobs-patch/" + path)) {
            if (stream == null) {
                throw new IllegalStateException("Missing " + path + " on the classpath");
            }
            return stream.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + path, e);
        }
    }

    private static String asset(String path) {
        return "assets/" + AlexsMobsPatch.MOD_ID + "/" + path;
    }

    private static byte[] background() {
        var source = ResourceUtils.getTexture(SOURCE);
        var image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
        var graphics = image.createGraphics();
        try {
            // The title strip, the three result rows and everything around them, as the mod has it.
            copy(graphics, source, 0, 0, WIDTH, 105, 0, 0);

            // A chest has twenty more pixels between that strip and the panel below it. The mod's
            // table surface ends in a row that repeats cleanly, so it is stretched instead of the
            // frame being redrawn.
            for (var y = 105; y < 125; y++) {
                copy(graphics, source, 0, 104, WIDTH, 1, 0, y);
            }

            // The inventory panel, twenty pixels lower, and its bottom edge at the very bottom.
            copy(graphics, source, 0, 105, WIDTH, 96, 0, 125);
            copy(graphics, source, 0, 200, WIDTH, 1, 0, HEIGHT - 1);

            // The result rows are one pixel higher than the chest's slot grid and their labels have
            // no room here, so each row is cleared and put back a row lower and five to the left,
            // with its bar stretched to the frame's edge.
            fill(image, 25, 16, 147, 57, SURFACE);
            for (var row = 0; row < 3; row++) {
                var from = 16 + row * 19;
                var to = 17 + row * 18;
                // The icon cell, its 19 pixel border and fill.
                copy(graphics, source, 30, from, 19, 19, 25, to);
                // The bar: one pixel edges around a face that is repeated across the whole width.
                copy(graphics, source, 49, from, 1, 19, 44, to);
                stretch(graphics, source, 60, from, 1, 19, 45, to, 101, 19);
                copy(graphics, source, 146, from, 1, 19, 146, to);
            }

            // The input slot: the mod's green socket, moved onto the chest's slot at column four.
            fill(image, 79, 80, 103, 104, SURFACE);
            copy(graphics, source, 82, 82, 18, 18, 79, 89);
        } finally {
            graphics.dispose();
        }

        var out = new ByteArrayOutputStream();
        try {
            ImageIO.write(image, "png", out);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not encode the transmutation table background", e);
        }
        return out.toByteArray();
    }

    private static String font() {
        var advances = new JsonObject();
        // Eight to the left undoes the chest screen's title inset.
        advances.addProperty(Character.toString(LEAD_IN), -8);
        advances.addProperty(Character.toString(TITLE_OFFSET), titleOffset());

        var spaces = new JsonObject();
        spaces.addProperty("type", "space");
        spaces.add("advances", advances);

        var bitmap = new JsonObject();
        bitmap.addProperty("type", "bitmap");
        bitmap.addProperty("file", AlexsMobsPatch.MOD_ID + ":sgui/transmutation_table.png");
        bitmap.addProperty("ascent", ASCENT);
        bitmap.addProperty("height", HEIGHT);
        var chars = new JsonArray();
        chars.add(Character.toString(BACKGROUND));
        bitmap.add("chars", chars);

        var providers = new JsonArray();
        providers.add(spaces);
        providers.add(bitmap);

        var font = new JsonObject();
        font.add("providers", providers);
        return font.toString();
    }

    /** How far the pen has to move back from the end of the background to centre the title. */
    private static int titleOffset() {
        var text = Component.translatable(TITLE_KEY).getString();
        var left = Math.max(8, (WIDTH - textWidth(text)) / 2);
        return left - GLYPH_ADVANCE;
    }

    /**
     * The width of a line in the client's default font.
     *
     * <p>The server has no font to measure with, so this is the default font's advance table: a
     * pixel per glyph plus the gap the glyph carries. Only the title is ever measured, and being a
     * pixel out just moves the title a pixel, so the few glyphs whose width is unusual are worth
     * naming and the rest are six.
     */
    private static int textWidth(String text) {
        var width = 0;
        for (var i = 0; i < text.length(); i++) {
            width += switch (text.charAt(i)) {
                case ' ' -> 4;
                case '!', ',', '.', ':', ';', 'i' -> 2;
                case '\'', '`', 'l', 'I' -> 3;
                case '(', ')', '*', '[', ']', 't' -> 4;
                case 'f', 'k' -> 5;
                case '@' -> 7;
                default -> 6;
            };
        }
        return width;
    }

    private static void copy(Graphics2D graphics, BufferedImage source, int fromX, int fromY,
                             int width, int height, int x, int y) {
        stretch(graphics, source, fromX, fromY, width, height, x, y, width, height);
    }

    /** Draws a region of the source, scaled to the destination, as the icon and bar rows need. */
    private static void stretch(Graphics2D graphics, BufferedImage source, int fromX, int fromY,
                                int fromWidth, int fromHeight, int x, int y, int width, int height) {
        graphics.drawImage(source, x, y, x + width, y + height,
                fromX, fromY, fromX + fromWidth, fromY + fromHeight, null);
    }

    private static void fill(BufferedImage image, int x0, int y0, int x1, int y1, int argb) {
        for (var y = y0; y < y1; y++) {
            for (var x = x0; x < x1; x++) {
                image.setRGB(x, y, argb);
            }
        }
    }
}
