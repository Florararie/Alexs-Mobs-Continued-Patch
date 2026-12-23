package eu.pb4.alexsmobspatch.impl.block;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import eu.pb4.factorytools.api.block.FactoryBlock;
import eu.pb4.factorytools.api.resourcepack.ModelModifiers;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModel;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModelManager;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.blocks.api.PolymerBlockModel;
import eu.pb4.polymer.blocks.api.PolymerBlockResourceUtils;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import eu.pb4.polymer.resourcepack.api.AssetPaths;
import eu.pb4.polymer.resourcepack.api.ResourcePackBuilder;
import eu.pb4.polymer.resourcepack.extras.api.format.model.ModelAsset;
import eu.pb4.polymer.resourcepack.extras.api.format.blockstate.BlockStateAsset;
import eu.pb4.polymer.resourcepack.extras.api.format.blockstate.StateModelVariant;
import eu.pb4.polymer.virtualentity.api.BlockWithElementHolder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/** Registers the initial, texture-only Polymer layer for Alex's Mobs blocks. */
public final class BlockOverlays {
    private static final Logger LOGGER = LoggerFactory.getLogger("alexsmobs-polymer-patch/blocks");
    private static final String TARGET_MOD_ID = "alexsmobs";

    private BlockOverlays() {
    }

    /**
     * Writes the rotated twins of every {@code uvlock} model the block states ask for.
     *
     * <p>A variant with {@code uvlock} is requested by the client as a different model id, and the
     * model then has to bake the rotation into its own elements while keeping the UVs unrotated. The
     * mod ships only the unrotated original, so a block using it renders as the missing model -
     * which is what skunk spray did. The manifests are read back from the pack because they were
     * copied there from the mod just before this runs.
     */
    public static void addUVLockedModels(ResourcePackBuilder builder) {
        var models = BlockStateModelManager.UV_LOCKED_MODELS.get(TARGET_MOD_ID);
        if (models == null) {
            return;
        }

        models.forEach((path, variants) -> {
            var source = Identifier.fromNamespaceAndPath(TARGET_MOD_ID, path);
            var data = builder.getData(AssetPaths.model(source) + ".json");
            if (data == null) {
                LOGGER.warn("Cannot generate the uvlock variants of {}; its model is not in the pack", source);
                return;
            }

            var asset = ModelAsset.fromJson(new String(data, StandardCharsets.UTF_8));
            for (var variant : variants) {
                var rotated = source.withSuffix("_uvlock_" + variant.x() + "_" + variant.y());
                builder.addData(AssetPaths.model(rotated) + ".json",
                        ModelModifiers.expandModelAndRotateUVLocked(asset, Vec3.ZERO, variant.x(), variant.y()));
            }
        });
    }

    /** Must be called immediately after each Alex's Mobs block is registered. */
    public static void register(Block block) {
        var id = BuiltInRegistries.BLOCK.getKey(block);
        if (!id.getNamespace().equals(TARGET_MOD_ID)) {
            throw new IllegalArgumentException("Not an Alex's Mobs block: " + id);
        }

        try {
            var overlay = createOverlay(block, id.getPath());
            PolymerBlock.registerOverlay(block, overlay);
            if (overlay instanceof BlockWithElementHolder holder) {
                BlockWithElementHolder.registerOverlay(block, holder);
            }

            // Supplies the display-entity model and original-model breaking particles. Both the
            // textured states and the barrier stand-ins read the block's real model from here.
            if (overlay instanceof StatePolymerBlock || overlay instanceof BaseFactoryBlock) {
                BlockStateModelManager.addBlock(id, block);
            }
        } catch (Throwable throwable) {
            // A damaged/unexpected asset must not prevent the remaining mod blocks from registering.
            // No partial overlay is installed when parsing fails.
            var fallback = collisionFallback(block);
            PolymerBlock.registerOverlay(block, fallback);
            BlockWithElementHolder.registerOverlay(block, fallback);
            LOGGER.error("Could not create a textured Polymer overlay for {}; using a display fallback", id, throwable);
        }
    }

    private static FactoryBlock createOverlay(Block block, String path) throws java.io.IOException {
        var fallback = collisionFallback(block);
        var modelType = switch (path) {
            // Full-cube and solid directional blocks.
            case "straddlite_block", "gustmaker", "leafcutter_anthill", "leafcutter_ant_chamber",
                    "bison_fur_block", "sand_circle", "red_sand_circle",
                    "sculk_boomer" -> BlockModelType.FULL_BLOCK;

            case "bison_carpet" -> BlockModelType.TRIPWIRE_FLAT;
            case "banana_peel", "triops_eggs" -> BlockModelType.PLANT;
            default -> null;
        };

        if (modelType == null) {
            // Everything that is not a full cube, or that is transparent, is drawn by a display
            // entity instead: the client paints the block's real model while the block itself is an
            // invisible barrier. A textured state cannot carry these models without either sharing
            // a state with another block (the old leaves pool) or losing the block's own shape.
            if (DISPLAY_DRAWN.contains(path)) {
                return display(block);
            }

            // Unknown blocks retain their collision class only: their model would need a state of
            // its own, which the shared pools cannot give them.
            return fallback;
        }

        return textured(block, modelType, fallback.getPolymerBlockState(block.defaultBlockState(), null));
    }

    /**
     * Blocks whose real model a display entity draws over an invisible stand-in. These are the ones
     * that are not full cubes or that are see-through: eggs, residue, the feeder, the table and the
     * animated glass. Barriers are invisible without occluding, so neighbouring cubes keep their
     * faces, and blocks without collision keep the empty plant state so they stay walkable.
     */
    private static final java.util.Set<String> DISPLAY_DRAWN = java.util.Set.of(
            "capsid",
            "ender_residue",
            "banana_slug_slime_block",
            "crystalized_banana_slug_mucus",
            "rainbow_glass",
            "void_worm_effigy",
            "hummingbird_feeder",
            "transmutation_table",
            "crocodile_egg",
            "platypus_egg",
            "caiman_egg",
            "terrapin_egg",
            "void_worm_beak",
            // A flat, translucent smear rather than a cube; it is also small enough that the short
            // display range would hide it while standing on it.
            "skunk_spray"
    );

    /** Invisible stand-in plus a display entity that draws the block's own model, animation included. */
    private static FactoryBlock display(Block block) {
        var collision = collisionFallback(block);
        // The capsid also draws the item stored in its block entity, which is the only way to see
        // what is inside it and when it has become a mysterious worm. Reading the block entity
        // needs a holder Polymer ticks, which the plain block model does not ask for.
        String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
        if (path.equals("capsid")) {
            return new BaseFactoryBlock(collision.clientState(), CapsidDisplayModel::new, true);
        }
        // The table's star, glow, portal and arms are animated from the block entity's tick
        // counter, so its holder must tick and can no longer use the frozen block model.
        if (path.equals("transmutation_table")) {
            return new BaseFactoryBlock(collision.clientState(),
                    TransmutationTableDisplayModel::new, true);
        }
        return new BaseFactoryBlock(collision.clientState(), BlockStateModel::longRange);
    }

    private static BaseFactoryBlock collisionFallback(Block block) {
        try {
            var level = eu.pb4.polymer.common.api.PolymerCommonUtils.getFakeWorld();
            var state = block.defaultBlockState();
            return state.getCollisionShape(level, BlockPos.ZERO).isEmpty()
                    ? BaseFactoryBlock.PLANT : BaseFactoryBlock.BARRIER;
        } catch (Throwable throwable) {
            // All currently supported colliding defaults are safe as barriers. This branch also
            // avoids turning a shape implementation problem into a mod-registration failure.
            LOGGER.warn("Could not inspect collision for {}; using a solid fallback",
                    BuiltInRegistries.BLOCK.getKey(block), throwable);
            return BaseFactoryBlock.BARRIER;
        }
    }

    private static StatePolymerBlock textured(Block block, BlockModelType type, BlockState fallbackState) throws java.io.IOException {
        var id = BuiltInRegistries.BLOCK.getKey(block);
        var container = FabricLoader.getInstance().getModContainer(id.getNamespace()).orElseThrow();
        var assetPath = container.findPath(
                "assets/" + id.getNamespace() + "/blockstates/" + id.getPath() + ".json"
        ).orElseThrow();
        var asset = BlockStateAsset.CODEC.decode(
                JsonOps.INSTANCE, JsonParser.parseString(Files.readString(assetPath))
        ).getOrThrow().getFirst();
        var definitions = asset.variants().orElseThrow();

        record VariantRule(BlockStatePredicate predicate, List<StateModelVariant> variants) {
        }
        var rules = new ArrayList<VariantRule>();
        BlockStateModelManager.parseVariants(block, definitions,
                (predicate, variants) -> rules.add(new VariantRule(predicate, variants)));

        var cache = new HashMap<List<StateModelVariant>, BlockState>();
        var map = new IdentityHashMap<BlockState, BlockState>();
        var reportedExhaustion = new boolean[1];
        for (var state : block.getStateDefinition().getPossibleStates()) {
            var clientState = fallbackState;
            for (var rule : rules) {
                if (!rule.predicate().test(state)) {
                    continue;
                }

                clientState = cache.computeIfAbsent(rule.variants(), variants -> {
                    var models = variants.stream()
                            .map(variant -> new PolymerBlockModel(variant.model(), variant.x(), variant.y(),
                                    variant.uvlock(), variant.weigth()))
                            .toArray(PolymerBlockModel[]::new);
                    // Only reachable for the full-block pool; it is reported rather than hidden.
                    var allocated = PolymerBlockResourceUtils.requestBlock(type, models);
                    if (allocated == null && !reportedExhaustion[0]) {
                        reportedExhaustion[0] = true;
                        LOGGER.warn("No model state left for {} ({}); using the collision fallback", id, type);
                    }
                    return allocated;
                });
                break;
            }

            // Preserve every server state even if JSON is incomplete or the state pool is full.
            map.put(state, clientState != null ? clientState : fallbackState);
        }

        return new StatePolymerBlock(map, fallbackState);
    }

}
