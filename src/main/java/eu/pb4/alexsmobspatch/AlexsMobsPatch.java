package eu.pb4.alexsmobspatch;

import eu.pb4.alexsmobspatch.impl.worn.WornArmorDisplays;
import eu.pb4.alexsmobspatch.impl.block.BlockOverlays;
import eu.pb4.alexsmobspatch.impl.entity.EntityVisuals;
import eu.pb4.alexsmobspatch.impl.tick.UtilityTicks;
import eu.pb4.alexsmobspatch.impl.ui.TransmutationTableAssets;
import eu.pb4.alexsmobspatch.impl.ui.TransmutationTableUi;
import eu.pb4.alexsmobspatch.impl.worn.WornArmorModels;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import eu.pb4.polymer.resourcepack.api.ResourcePackBuilder;
import eu.pb4.polymer.resourcepack.extras.api.ResourcePackExtras;
import eu.pb4.polymer.resourcepack.extras.api.format.atlas.AtlasAsset;
import eu.pb4.polymer.resourcepack.extras.api.format.item.ItemAsset;
import eu.pb4.polymer.resourcepack.extras.api.format.item.model.BasicItemModel;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/** Server-side compatibility layer for Alex's Mobs Continued. */
public final class AlexsMobsPatch implements ModInitializer {
    public static final String MOD_ID = "alexsmobs-polymer-patch";
    public static final String TARGET_MOD_ID = "alexsmobs";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /**
     * Item definitions only a client with Alex's Mobs installed can parse: their model type is the
     * mod's {@code alexsmobs:icon} or their tints are {@code alexsmobs:straddleboard_*}. A vanilla
     * client drops the whole definition and draws nothing, so these point at models the mod already
     * ships. Entry value is the model id the vanilla definition should use.
     */
    private static final Map<String, String> VANILLA_ITEM_MODELS = Map.of(
            // Plain item model with its own layers, only the client-side tints are lost.
            "straddleboard", "alexsmobs:item/straddleboard",
            // Rendered from the block model, so the table keeps the look it has in the world.
            "transmutation_table", "alexsmobs:block/transmutation_table"
    );

    /** Same problem as {@link #VANILLA_ITEM_MODELS}, but only the sprite is needed. */
    private static final Map<String, String> FLAT_ITEM_ICONS = Map.of(
            "mysterious_worm", "alexsmobs:item/alexsmobs_patch/mysterious_worm_animated",
            "shattered_dimensional_carver", "alexsmobs:item/shattered_dimensional_carver_animated",
            // The tab icon has no texture of its own; the guide book is the mod's own symbol.
            "tab_icon", "alexsmobs:item/animal_dictionary"
    );

    private static volatile MinecraftServer server;

    /** Current server instance, used to resolve entities for packets that carry no attachment. */
    public static MinecraftServer server() {
        return server;
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Alex's Mobs Polymer compatibility layer");
        ServerLifecycleEvents.SERVER_STARTED.register(started -> server = started);
        ServerLifecycleEvents.SERVER_STOPPED.register(stopped -> server = null);

        // Fixes the parts of the mod that only ever worked on a client that runs the mod itself.
        // This runs before the wearable holders so roll invisibility is set and cleared before
        // the holders pick their models on the same tick.
        UtilityTicks.register();
        // Custom wearables are drawn as displays on the player; the holder must exist before a
        // piece is equipped, so it is attached to everyone who is online.
        WornArmorDisplays.setup();
        // Freddy's music-box tune and jumpscare are client-only in the mod; play stand-ins.
        eu.pb4.alexsmobspatch.impl.entity.FreddyStandIns.register();
        eu.pb4.alexsmobspatch.impl.entity.CockroachMusic.register();
        // The table's menu is one of them: a vanilla client has no screen to open it in.
        TransmutationTableUi.register();
        if (!PolymerResourcePackUtils.addModAssets(TARGET_MOD_ID)) {
            throw new IllegalStateException("Alex's Mobs assets are missing from the classpath");
        }

        // Items keep their own item definition (assets/alexsmobs/items/<path>.json), which the
        // mod ships for every item, so only the block and entity model folders need bridging.
        ResourcePackExtras.forDefault().addBridgedModelsFolder(target("block"));
        ResourcePackExtras.forDefault().addBridgedModelsFolder(target("entity"),
                (id, builder) -> new ItemAsset(new BasicItemModel(id), new ItemAsset.Properties(true, true)));

        // Runs after the mod's own assets are copied, so these definitions replace the originals.
        PolymerResourcePackUtils.getInstance().afterInitialCreationEvent.register(AlexsMobsPatch::addVanillaItemModels);

        var packOutput = System.getProperty("alexsmobs.patch.packOutput");
        if (packOutput != null) {
            try {
                var result = PolymerResourcePackUtils.getInstance().build(java.nio.file.Path.of(packOutput));
                if (result.hadIssues()) {
                    throw new IllegalStateException("Resource pack generation reported asset issues; see the log");
                }
                LOGGER.info("Generated validation resource pack at {}", packOutput);
            } catch (Exception e) {
                throw new IllegalStateException("Could not generate the validation resource pack", e);
            }
        }
    }

    private static void addVanillaItemModels(eu.pb4.polymer.resourcepack.api.ResourcePackBuilder builder) {
        // The wearable part models are bridged through the alexsmobs:entity folder, and their
        // sprites have to join the item atlas for the displays to resolve them. The entity visuals
        // add their own sprites to the same file, so it is written once after both.
        var atlas = AtlasAsset.builder();
        WornArmorModels.addAssets(builder, atlas);
        EntityVisuals.addAssets(builder, atlas);
        // Runs after EntityVisuals so its mimicube and kangaroo armor models still read the
        // original equipment definitions, then hides the hand-built layers that look wrong.
        WornArmorModels.addHiddenEquipment(builder);
        // The table's model is an item the display entity draws, so its texture joins this atlas.
        atlas.single(target("entity/farseer/transmutation_table"));
        addShatteredCarverIcon(builder, atlas);
        addMysteriousWormIcon(builder, atlas);
        builder.addData("assets/minecraft/atlases/items.json", atlas.build());

        // The table's screen art, its font and the model the placed table is drawn from.
        TransmutationTableAssets.addAssets(builder);
        TransmutationTableAssets.addBlockModel(builder);

        // Block states that rotate their model with uvlock ask for model ids the mod never ships.
        BlockOverlays.addUVLockedModels(builder);
        addStateItemModels(builder);

        VANILLA_ITEM_MODELS.forEach((path, model) -> builder.addData(
                "assets/" + TARGET_MOD_ID + "/items/" + path + ".json",
                ("{\"model\":{\"type\":\"minecraft:model\",\"model\":\"" + model + "\"}}")
                        .getBytes(StandardCharsets.UTF_8)));

        FLAT_ITEM_ICONS.forEach((path, texture) -> {
            var icon = "item/" + path + "_icon";
            builder.addData("assets/" + TARGET_MOD_ID + "/models/" + icon + ".json",
                    ("{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"" + texture + "\"}}")
                            .getBytes(StandardCharsets.UTF_8));
            builder.addData("assets/" + TARGET_MOD_ID + "/items/" + path + ".json",
                    ("{\"model\":{\"type\":\"minecraft:model\",\"model\":\"" + TARGET_MOD_ID + ":" + icon + "\"}}")
                            .getBytes(StandardCharsets.UTF_8));
        });
    }

    /**
     * The mod's item renderer swaps the sprayers and the stink ray to empty models once the stack
     * is on its last point of durability. A vanilla client knows the same stack damage, so the
     * item definitions ask for the empty model with the built-in broken condition.
     */
    private static void addStateItemModels(ResourcePackBuilder builder) {
        for (var name : new String[]{"blood_sprayer", "hemolymph_blaster"}) {
            String json = "{\"model\":{\"type\":\"minecraft:condition\","
                    + "\"property\":\"minecraft:broken\","
                    + "\"on_true\":{\"type\":\"minecraft:model\",\"model\":\"alexsmobs:item/"
                    + name + "_empty\"},"
                    + "\"on_false\":{\"type\":\"minecraft:model\",\"model\":\"alexsmobs:item/"
                    + name + "\"}}}";
            builder.addStringData("assets/" + TARGET_MOD_ID + "/items/" + name + ".json", json);
        }
        String stinkHand = "{\"type\":\"minecraft:select\",\"property\":\"minecraft:display_context\","
                + "\"cases\":[{\"when\":[\"thirdperson_lefthand\",\"thirdperson_righthand\","
                + "\"firstperson_lefthand\",\"firstperson_righthand\"],\"model\":{\"type\":"
                + "\"minecraft:model\",\"model\":\"alexsmobs:item/stink_ray_hand\"}}],"
                + "\"fallback\":{\"type\":\"minecraft:model\",\"model\":"
                + "\"alexsmobs:item/stink_ray_inventory\"}}";
        String stinkEmpty = stinkHand.replace("stink_ray_hand", "stink_ray_empty_hand")
                .replace("stink_ray_inventory", "stink_ray_empty_inventory");
        String stink = "{\"model\":{\"type\":\"minecraft:condition\","
                + "\"property\":\"minecraft:broken\",\"on_true\":" + stinkEmpty
                + ",\"on_false\":" + stinkHand + "}}";
        builder.addStringData("assets/" + TARGET_MOD_ID + "/items/stink_ray.json", stink);
    }

    /**
     * AMItemstackRenderer draws the shattered carver as eleven shard items orbiting one point.
     * A vanilla item model cannot move separate quads, so the orbit is baked into an animated
     * texture: one frame per tick, with the same 0.15 radian step the mod uses.
     */
    private static void addShatteredCarverIcon(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        int frames = 42;
        int scale = 4;
        int size = 16 * scale;
        List<BufferedImage> shards = new ArrayList<>();
        for (int i = 0; i < 11; i++) {
            var data = builder.getData(
                    "assets/alexsmobs/textures/item/dimensional_carver_shards/" + i + ".png");
            if (data == null) {
                throw new IllegalStateException("Missing dimensional carver shard " + i);
            }
            try {
                shards.add(ImageIO.read(new ByteArrayInputStream(data)));
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        BufferedImage strip = new BufferedImage(size, size * frames, BufferedImage.TYPE_INT_ARGB);
        for (int frame = 0; frame < frames; frame++) {
            BufferedImage canvas = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = canvas.createGraphics();
            try {
                graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                double angle = frame * (Math.PI * 2.0 / frames);
                for (int i = 0; i < shards.size(); i++) {
                    double dx = Math.sin(angle + i) * 0.035 * size;
                    double dy = Math.cos(angle + i) * 0.035 * size;
                    graphics.drawImage(shards.get(i), (int) Math.round(dx), (int) Math.round(dy),
                            size, size, null);
                }
            } finally {
                graphics.dispose();
            }
            int[] pixels = canvas.getRGB(0, 0, size, size, null, 0, size);
            strip.setRGB(0, frame * size, size, size, pixels, 0, size);
        }

        try (var out = new ByteArrayOutputStream()) {
            ImageIO.write(strip, "png", out);
            String path = "assets/alexsmobs/textures/item/shattered_dimensional_carver_animated.png";
            builder.addData(path, out.toByteArray());
            builder.addStringData(path + ".mcmeta", "{\"animation\":{\"frametime\":1}}");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        atlas.single(target("item/shattered_dimensional_carver_animated"));
    }

    /**
     * AMItemstackRenderer draws the mysterious worm as an animated 3D model whose head and three
     * body segments swing in a chain. A flat item model cannot move separate boxes, so the pack
     * ships a pre-rendered 36-frame orthographic strip of that same model and chain motion, baked
     * from the mod's own textures by the patch's build tooling.
     */
    private static void addMysteriousWormIcon(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        byte[] strip;
        try (var stream = AlexsMobsPatch.class.getResourceAsStream(
                "/alexsmobs-patch/mysterious_worm_animated.png")) {
            if (stream == null) {
                throw new IllegalStateException("Missing mysterious_worm_animated.png resource");
            }
            strip = stream.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        String path = "assets/alexsmobs/textures/item/alexsmobs_patch/mysterious_worm_animated.png";
        builder.addData(path, strip);
        builder.addStringData(path + ".mcmeta", "{\"animation\":{\"frametime\":1}}");
        atlas.single(target("item/alexsmobs_patch/mysterious_worm_animated"));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static Identifier target(String path) {
        return Identifier.fromNamespaceAndPath(TARGET_MOD_ID, path);
    }
}
