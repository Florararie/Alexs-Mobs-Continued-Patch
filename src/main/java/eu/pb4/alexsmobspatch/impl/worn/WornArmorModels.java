package eu.pb4.alexsmobspatch.impl.worn;

import com.github.alexthe666.alexsmobs.entity.util.RockyChestplateUtil;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.PolyModelInstance;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.CubeDeformation;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.CubeListBuilder;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.LayerDefinition;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.MeshDefinition;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.PartDefinition;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.model.PartPose;
import eu.pb4.polymer.resourcepack.api.ResourcePackBuilder;
import eu.pb4.polymer.resourcepack.extras.api.format.atlas.AtlasAsset;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The mod's hand-built wearable models, drawn as display entities attached to the wearer.
 *
 * <p>The mod's own equipment definitions and sheets are copied into the pack for the pieces that
 * look right in the vanilla humanoid layer: roadrunner boots, crocodile chestplate, centipede
 * leggings, emu leggings and the tarantula hawk elytra wings. For the hand-built hats the base
 * mod replaces the whole humanoid model, so the vanilla outer armor layer is hidden with a
 * transparent equipment sheet and the display draws the base shell and extra cubes with the same
 * deformation the mod uses. Hats, the roadrunner boot feathers and the rolling rock shell are
 * the only models drawn here.
 *
 * <p>The other hand-built chest and boot pieces (rocky chestplate when not rolling, kimono,
 * flying fish boots) stay invisible: they have too little shell texture for the vanilla layer and
 * only showed stray pixels. The tarantula hawk elytra is left to vanilla's own {@code wings}
 * layer, see {@link #addElytraWings}.
 */
public final class WornArmorModels {
    private static final String NAMESPACE = "alexsmobs";

    /**
     * One entry per wearable. The asset name is the id the item's {@code equippable} component
     * points at, and the texture is the sheet the mod's model uses; they differ for a few pieces.
     */
    private static final List<Piece> ALL = List.of(
            // ModelFedora: crown + wide brim.
            piece("fedora", "fedora", EquipmentSlot.HEAD, 64, 64, 0.5F, 0F,
                    part("head", "fedora", 0F, -8F, 0F, 0F, 0F, 0F,
                            cube(0, 44, -3F, -3.55F, -3F, 6F, 4F, 6F, 0.5F, false)),
                    part("head", "fedora_shade", 0F, -8.05F, 0F, 0F, 0F, 0F,
                            cube(0, 32, -5F, -0.5F, -5F, 10F, 1F, 10F, 0.5F, false))),

            // ModelSombrero: tall crown + huge brim.
            piece("sombrero", "sombrero", EquipmentSlot.HEAD, 128, 128, 0.5F, 0F,
                    part("head", "sombrero", 0F, 0F, 0F, 0F, 0F, 0F,
                            cube(0, 64, -4F, -11F, -4F, 8F, 6F, 8F, 0.5F, false)),
                    part("head", "sombrero2", 0F, 0F, 0F, 0F, 0F, 0F,
                            cube(22, 73, -11F, -8F, -11F, 22F, 3F, 22F, 0.5F, false))),

            // ModelNoveltyHat: replaces the hat child with a drum, side plates, flat brim and pipes.
            piece("novelty_hat", "novelty_hat", EquipmentSlot.HEAD, 64, 64, 0.5F, 0F,
                    part("head", "hat", 0F, -6F, 0F, 0F, 0F, 0F,
                            cube(0, 30, -4.5F, -5F, -4.5F, 9F, 6F, 9F, 0F, false),
                            cube(31, 55, 4.5F, -2F, -2.5F, 4F, 5F, 4F, 0F, false),
                            cube(31, 55, -8.5F, -2F, -2.5F, 4F, 5F, 4F, 0F, true),
                            cube(0, 46, -5.5F, 1F, -9.5F, 11F, 0F, 8F, 0F, false)),
                    part("hat", "pipes", 0F, 2F, -0.5F, -0.6545F, 0F, 0F,
                            cube(0, 55, -7.5F, 0F, 0F, 15F, 9F, 0F, 0F, false))),

            // ModelMooseHeadgear: one antler on each side of the head.
            piece("moose", "moose_headgear", EquipmentSlot.HEAD, 64, 32, 0.5F, 0F,
                    part("head", "hornL", 5F, -8F, 1F, 0F, 0F, 0F,
                            cube(3, 17, 0F, -5.5F, -4F, 10F, 6F, 8F, 0.5F, false)),
                    part("head", "hornR", -5F, -8F, 1F, 0F, 0F, 0F,
                            cube(3, 17, -10F, -5.5F, -4F, 10F, 6F, 8F, 0.5F, true))),

            // ModelFrontierCap: cap plus the tail hanging down the back of the head.
            piece("raccoon", "frontier_cap", EquipmentSlot.HEAD, 64, 64, 0.5F, 0F,
                    part("head", "frontierhat", 0F, 0F, 0F, 0F, 0F, 0F,
                            cube(32, 32, -4F, -10.5F, -4F, 8F, 4F, 8F, 0.5F, false)),
                    part("frontierhat", "tail", 4.4F, -7.5F, 4.5F, 0.195651F, -0.0390954F, -0.117286F,
                            cube(36, 46, -1.5F, -0.3F, -1.5F, 3F, 13F, 3F, 0.5F, false))),

            // ModelFroststalkerHelmet: frozen skull cap and a forward-tilted horn.
            piece("froststalker", "froststalker_helmet", EquipmentSlot.HEAD, 64, 64, 0.5F, 0F,
                    part("head", "frost", 0F, 0F, 0F, 0F, 0F, 0F,
                            cube(0, 17, -3F, -10.2F, -2.8F, 6F, 4F, 9F, 0.5F, false)),
                    part("head", "horn", 0F, -6F, -3F, 1.0472F, 0F, 0F,
                            cube(29, 29, -1F, -7F, 2F, 2F, 8F, 2F, 0.2F, false))),

            // ModelSpikedTurtleShell: two low spikes on the head shell.
            piece("spiked_turtle_shell", "spiked_turtle_shell", EquipmentSlot.HEAD, 64, 32, 0.5F, 0F,
                    part("head", "spikes1", 0F, 24F, 0F, 0F, 0F, 0F,
                            cube(34, 15, 0F, -33F, -4.5F, 4F, 1F, 9F, 0.5F, false)),
                    part("head", "spikes2", 0F, 24F, 0F, 0F, 0F, 0F,
                            cube(34, 15, -4F, -33F, -4.5F, 4F, 1F, 9F, 0.5F, false))),

            // ModelRoadrunnerBoots: one feather per leg.
            piece("roadrunner", "roadrunner_boots", EquipmentSlot.FEET, 64, 32, 0.5F, 1F,
                    part("right_leg", "featherr", -1.5F, 9.5F, 0.4F, 0F, 0.9773844F, -0.312763F,
                            cube(20, 22, -3F, -7.5F, 0F, 3F, 8F, 0F, 0F, false)),
                    part("left_leg", "featherl", 1.5F, 9.5F, -0.4F, 0F, -0.9773844F, 0.312763F,
                            cube(20, 22, 0F, -7.4F, 0F, 3F, 8F, 0F, 0F, true)))
    );

    /**
     * Equipment assets whose vanilla humanoid layer is replaced by a transparent texture. The hats
     * draw their own base shell, and the three chest/boot pieces stay invisible.
     */
    private static final List<String> HIDDEN_EQUIPMENT = List.of(
            "fedora", "sombrero", "novelty_hat", "raccoon", "froststalker",
            "spiked_turtle_shell", "moose", "rocky_roller", "kimono", "flying_fish");

    /**
     * The rolling boulder: the rocky chestplate's full humanoid body and arms plus its extra rock
     * cubes, shown only while its wearer rolls. Other wearables draw their extras over the base
     * equipment shell; while rolling the vanilla layer is hidden by {@code UtilityTicks}, so this
     * model carries the shell itself.
     */
    private static final Piece ROCKY_ROLLING = rollingRocky();

    private WornArmorModels() {
    }

    /** The display models to draw for this player right now; empty when nothing listed is worn. */
    public static List<Worn> wornBy(Player player) {
        // A rolling wearer is a boulder in the mod, which cancels the player render and draws the
        // rocky shell model in its place. The patch hides the player body with a real invisibility
        // effect and hides the armour layers client-side while rolling (see {@code UtilityTicks}),
        // and this dedicated model, carrying the shell and extras, shows the boulder for the
        // wearer as well as others.
        if (RockyChestplateUtil.isRockyRolling(player)) {
            if (isWearing(player.getItemBySlot(EquipmentSlot.CHEST), "rocky_roller")) {
                return List.of(new Worn(ROCKY_ROLLING.model(), true));
            }
            return List.of();
        }

        if (player.isInvisible()) {
            return List.of();
        }

        List<Worn> models = null;
        for (var piece : ALL) {
            if (!isWearing(player.getItemBySlot(piece.slot()), piece.asset())) {
                continue;
            }
            if (models == null) {
                models = new ArrayList<>(2);
            }
            models.add(new Worn(piece.model(), piece.slot() == EquipmentSlot.HEAD));
        }
        return models == null ? List.of() : models;
    }

    /**
     * A piece and whether its wearer is shown it. Body pieces are drawn for everybody else only.
     *
     * <p>In first person the camera sits at the eyes, right over the torso, so a robe or a shell ends
     * up in front of it. Nothing drawn there can know which camera the client is using, so the
     * wearer simply never gets those copies; other players still do, and the head is far enough from
     * the camera to be drawn for everyone.
     */
    public record Worn(PolyModelInstance<WornArmorModel> model, boolean visibleToWearer) {
    }

    /**
     * The item's own equipment asset id is the only reliable link: several of these items share a
     * material name that does not match the item id.
     */
    private static boolean isWearing(ItemStack stack, String asset) {
        if (stack.isEmpty()) {
            return false;
        }
        var equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null) {
            return false;
        }
        Identifier id = equippable.assetId().map(ResourceKey::identifier).orElse(null);
        return id != null && id.getNamespace().equals(NAMESPACE) && id.getPath().equals(asset);
    }

    /** Writes the part models the display elements name, and the sprite they sample. */
    public static void addAssets(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        for (var piece : ALL) {
            piece.model().generateAssets(builder::addData, atlas);
        }
        ROCKY_ROLLING.model().generateAssets(builder::addData, atlas);
        addElytraWings(builder);
    }

    /**
     * Replaces the equipment definition of every hand-built hat and the chest/boot pieces that
     * must stay invisible with a transparent sheet.
     *
     * <p>Vanilla's humanoid armor layer always uses the outer deformation (1.0), while the mod's
     * models bake the shell at 0.5 (hats) or 0.25 (chest), so their shell pixels came out inflated
     * and the textures that only have extra-cube pixels showed stray fragments. Hiding the layer
     * here leaves the pack's own display models as the only source of those pieces. This runs
     * after {@code EntityVisuals.addAssets} because that pass reads the original equipment
     * definitions to build the mimicube and kangaroo armor models.
     */
    public static void addHiddenEquipment(ResourcePackBuilder builder) {
        try (var texture = WornArmorModels.class.getResourceAsStream("/alexsmobs-patch/patch_hidden.png")) {
            if (texture == null) {
                throw new IllegalStateException("The transparent wearable texture is missing from the classpath");
            }
            builder.addData("assets/" + NAMESPACE + "/textures/entity/equipment/humanoid/patch_hidden.png",
                    texture.readAllBytes());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        for (var asset : HIDDEN_EQUIPMENT) {
            builder.addStringData("assets/" + NAMESPACE + "/equipment/" + asset + ".json",
                    "{\"layers\":{\"humanoid\":[{\"texture\":\"" + NAMESPACE + ":patch_hidden\"}]}}");
        }
    }

    /**
     * Gives the tarantula hawk elytra vanilla's own wings.
     *
     * <p>The client draws wings for any chest item whose equipment asset has a {@code wings} layer,
     * so replacing the mod's humanoid entry with one is enough: the wings then follow the body, open
     * when gliding, stay out of first person and need no display entities at all.
     *
     * <p>The mod's wings are the vanilla elytra boxes, but its texture keeps them in the second half
     * of a 64x64 sheet at {@code texOffs(32, 32)}, while vanilla samples a 64x32 sheet at
     * {@code texOffs(22, 0)}. Both are the same 24x22 unwrap of a 10x20x2 cube, so the patch below
     * is the mod's wing pixels moved by that offset; the file ships pre-cut, see the resources.
     */
    private static void addElytraWings(ResourcePackBuilder builder) {
        builder.addStringData("assets/" + NAMESPACE + "/equipment/tarantula_hawk_elytra.json",
                "{\"layers\":{\"wings\":[{\"texture\":\"" + NAMESPACE + ":tarantula_hawk_elytra\"}]}}");
        try (var wings = WornArmorModels.class.getResourceAsStream("/alexsmobs-patch/tarantula_hawk_elytra_wings.png")) {
            if (wings == null) {
                throw new IllegalStateException("The tarantula hawk wing texture is missing from the classpath");
            }
            builder.addData("assets/" + NAMESPACE + "/textures/entity/equipment/wings/tarantula_hawk_elytra.png",
                    wings.readAllBytes());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Piece piece(String asset, String texture, EquipmentSlot slot, int textureWidth,
                               int textureHeight, float shellDeformation, float zOffset, Part... parts) {
        // Hats draw the mod's own head/hat shell cubes at its 0.5 deformation. Boots keep the
        // vanilla equipment layer (roadrunner boots have a proper leg shell texture).
        var layer = buildLayer(asset, slot, textureWidth, textureHeight, shellDeformation, zOffset,
                slot == EquipmentSlot.HEAD, parts);
        var id = Identifier.fromNamespaceAndPath(NAMESPACE, "entity/equipment/humanoid/" + texture);
        var model = PolyModelInstance.create(WornArmorModel::new, layer, id);
        return new Piece(asset, slot, model);
    }

    /** The rocky chestplate's full model, with the humanoid shell cubes included. */
    private static Piece rollingRocky() {
        var layer = buildLayer("rocky_roller", EquipmentSlot.CHEST, 64, 64, 0.25F, 0F, true,
                part("body", "BodyRocky", 0F, 0F, 0F, 0F, 0F, 0F,
                        cube(0, 0, -5F, -0.5F, -2F, 10F, 13F, 9F, 0.7F, false),
                        cube(0, 23, -4F, 0.5F, 6F, 8F, 11F, 4F, 0.7F, false),
                        cube(25, 34, -2F, -0.5F, 6F, 4F, 13F, 4F, 0.7F, false)),
                part("left_arm", "LeftArmRocky", -1F, 2F, 0F, 0F, 0F, 0F,
                        cube(25, 23, -1F, -5F, -2.1F, 6F, 4F, 6F, 0.7F, false),
                        cube(0, 39, 0F, -7.1F, -1.1F, 7F, 6F, 4F, 0.7F, false)),
                part("right_arm", "RightArmRocky", 1F, 2F, 0F, 0F, 0F, 0F,
                        cube(25, 23, -5F, -5F, -2.1F, 6F, 4F, 6F, 0.7F, true),
                        cube(0, 39, -7F, -7.1F, -1.1F, 7F, 6F, 4F, 0.7F, true)));
        var id = Identifier.fromNamespaceAndPath(NAMESPACE, "entity/equipment/humanoid/rocky_chestplate");
        var model = PolyModelInstance.create(WornArmorModel::new, layer, id);
        return new Piece("rocky_roller", EquipmentSlot.CHEST, model);
    }

    /**
     * Rebuilds the vanilla humanoid bones with the shell cubes for the slot the mod shows, then
     * attaches the extra parts. Empty bones carry no display, so they only supply pivots.
     */
    private static LayerDefinition buildLayer(String asset, EquipmentSlot slot, int textureWidth,
                                              int textureHeight, float shellDeformation, float zOffset,
                                              boolean includeShell, Part... parts) {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var shell = new CubeDeformation(shellDeformation);

        CubeListBuilder headCubes = CubeListBuilder.create();
        if (includeShell && slot == EquipmentSlot.HEAD) {
            headCubes.texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F, shell);
        }
        var head = root.addOrReplaceChild("head", headCubes, PartPose.offset(0F, 0F, zOffset));
        if (includeShell && slot == EquipmentSlot.HEAD && !asset.equals("novelty_hat")) {
            head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(32, 0)
                    .addBox(-4F, -8F, -4F, 8F, 8F, 8F, shell.extend(0.5F)), PartPose.ZERO);
        }

        CubeListBuilder bodyCubes = CubeListBuilder.create();
        if (includeShell && slot == EquipmentSlot.CHEST) {
            bodyCubes.texOffs(16, 16).addBox(-4F, 0F, -2F, 8F, 12F, 4F, shell);
        }
        var body = root.addOrReplaceChild("body", bodyCubes, PartPose.offset(0F, 0F, zOffset));

        CubeListBuilder leftArmCubes = CubeListBuilder.create();
        CubeListBuilder rightArmCubes = CubeListBuilder.create();
        if (includeShell && slot == EquipmentSlot.CHEST) {
            rightArmCubes.texOffs(40, 16).addBox(-3F, -2F, -2F, 4F, 12F, 4F, shell);
            leftArmCubes.texOffs(40, 16).mirror().addBox(-1F, -2F, -2F, 4F, 12F, 4F, shell);
        }
        var leftArm = root.addOrReplaceChild("left_arm", leftArmCubes, PartPose.offset(5F, 2F, zOffset));
        var rightArm = root.addOrReplaceChild("right_arm", rightArmCubes, PartPose.offset(-5F, 2F, zOffset));

        CubeListBuilder leftLegCubes = CubeListBuilder.create();
        CubeListBuilder rightLegCubes = CubeListBuilder.create();
        if (includeShell && slot == EquipmentSlot.FEET) {
            rightLegCubes.texOffs(0, 16).addBox(-2F, 0F, -2F, 4F, 12F, 4F, shell);
            leftLegCubes.texOffs(0, 16).mirror().addBox(-2F, 0F, -2F, 4F, 12F, 4F, shell);
        }
        var leftLeg = root.addOrReplaceChild("left_leg", leftLegCubes, PartPose.offset(1.9F, 12F, zOffset));
        var rightLeg = root.addOrReplaceChild("right_leg", rightLegCubes, PartPose.offset(-1.9F, 12F, zOffset));

        Map<String, PartDefinition> bones = new LinkedHashMap<>();
        bones.put("head", head);
        bones.put("body", body);
        bones.put("left_arm", leftArm);
        bones.put("right_arm", rightArm);
        bones.put("left_leg", leftLeg);
        bones.put("right_leg", rightLeg);

        Map<String, PartDefinition> extraParts = new LinkedHashMap<>();
        for (var part : parts) {
            var cubes = CubeListBuilder.create();
            for (var cube : part.cubes()) {
                // CubeListBuilder keeps its mirror flag, and the mod's models reset it after each
                // mirrored box. Set it explicitly for every cube so a plain cube after a mirrored
                // one is not mirrored by accident (the novelty hat brim was).
                cubes = cubes.texOffs(cube.u(), cube.v()).mirror(cube.mirror());
                cubes = cubes.addBox(cube.x(), cube.y(), cube.z(), cube.width(), cube.height(),
                        cube.depth(), new CubeDeformation(cube.inflate()));
            }

            // An extra may hang off a bone or off another extra. Kimono names its sleeves after
            // the bones they hang off, so the bone map stays untouched by extra names.
            var parent = extraParts.get(part.parent());
            if (parent == null) {
                parent = bones.get(part.parent());
            }
            if (parent == null) {
                throw new IllegalStateException("Wearable part " + part.name() + " has no parent");
            }
            var pose = PartPose.offsetAndRotation(part.offsetX(), part.offsetY(), part.offsetZ(),
                    part.rotationX(), part.rotationY(), part.rotationZ());
            extraParts.put(part.name(), parent.addOrReplaceChild(part.name(), cubes, pose));
        }

        return LayerDefinition.create(mesh, textureWidth, textureHeight);
    }

    private static Part part(String parent, String name, float offsetX, float offsetY, float offsetZ,
                             float rotationX, float rotationY, float rotationZ, Cube... cubes) {
        return new Part(parent, name, offsetX, offsetY, offsetZ, rotationX, rotationY, rotationZ, cubes);
    }

    private static Cube cube(int u, int v, float x, float y, float z, float width, float height,
                             float depth, float inflate, boolean mirror) {
        return new Cube(u, v, x, y, z, width, height, depth, inflate, mirror);
    }

    private record Cube(int u, int v, float x, float y, float z, float width, float height, float depth,
                        float inflate, boolean mirror) {
    }

    private record Part(String parent, String name, float offsetX, float offsetY, float offsetZ,
                        float rotationX, float rotationY, float rotationZ, Cube[] cubes) {
    }

    private record Piece(String asset, EquipmentSlot slot, PolyModelInstance<WornArmorModel> model) {
    }
}
