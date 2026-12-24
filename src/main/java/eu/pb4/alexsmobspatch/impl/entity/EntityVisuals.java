package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityCachalotEcho;
import com.github.alexthe666.alexsmobs.entity.EntitySquidGrapple;
import com.github.alexthe666.alexsmobs.entity.EntityTendonSegment;
import com.github.alexthe666.alexsmobs.entity.EntityVoidPortal;
import com.google.gson.JsonParser;
import eu.pb4.polymer.resourcepack.api.ResourcePackBuilder;
import eu.pb4.polymer.resourcepack.extras.api.format.atlas.AtlasAsset;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Client presentation for Alex's Mobs entities that have no vanilla counterpart: projectiles and
 * effects are shown as an item display carrying a model the pack generates from the mod's own
 * geometry, so the mod keeps owning movement, aiming and damage while the client finally sees
 * something shaped like the mod draws it.
 *
 * <p>The pack builds those models from the mod's model classes (see {@link VisualModels}), which is
 * why the mosquito spit is vanilla's llama spit blob and the grappling squok a tentacle. The stink
 * ray is the exception: its cloud grows and fades, which a display cannot, so it is particles (see
 * {@link StinkCloudVisuals}). Where the mod draws a rope back to the owner - the grapple,
 * the lasso and the tendon whip - {@link RopeVisuals} draws it as a stretched strip, and the vine a
 * caught mob is held by is drawn by {@link LassoVisuals} from the mod's own lasso tick.
 *
 * <p>Two types are not drawn this way. The shark tooth arrow is a vanilla {@code Arrow} with a
 * different texture, so sending it as one gives a proper three-dimensional arrow with the right
 * flight orientation. The straddleboard has to be clickable and rideable, which a display can never
 * be, so its carrier is a vanilla {@code interaction} entity and the board itself is a display
 * entity spawned next to it, see {@link BoardVisuals}.
 */
public final class EntityVisuals {
    private static final String NAMESPACE = "alexsmobs";
    private static final String MODEL_FOLDER = "item/alexsmobs_patch/";
    // The wire value is the constant's id, which is its declaration order: fixed, vertical,
    // horizontal, center.
    static final byte CENTER = (byte) Display.BillboardConstraints.CENTER.ordinal();
    static final byte FIXED = (byte) Display.BillboardConstraints.FIXED.ordinal();

    /**
     * One visual recipe.
     *
     * @param model      returns the model name to show, or null to show nothing at all
     * @param scale      display scale, so a model can be a small pellet or a block-sized portal
     * @param billboard  which way the model faces; {@link #FIXED} follows the entity's own rotation
     * @param trail      particle spawned at the entity every tick, mimicking the mod's trail
     * @param fullBright draw at full light, for the glowy effects
     * @param clientType the vanilla entity type to send instead of an item display, or null
     * @param rope       the rope model drawn from the owner to the entity, or null
     * @param ropeStart  where that rope starts, usually the owner's hand
     */
    public record Visual(Function<Entity, String> model, float scale, byte billboard, boolean fullBright,
                         @Nullable net.minecraft.core.particles.ParticleOptions trail,
                         @Nullable EntityType<?> clientType, @Nullable String rope,
                         @Nullable Function<Entity, Vec3> ropeStart) {
    }

    private static final Map<String, Visual> BY_PATH = new LinkedHashMap<>();

    static {
        // EntityMosquitoSpit and EntitySandShot both render vanilla's LlamaSpitModel, which is the
        // seven-cube blob VisualModels rebuilds. The pocket sand is tinted per guster variant, so
        // its display stack carries that colour as a dye.
        BY_PATH.put("mosquito_spit", new Visual(constant("mosquito_spit"), 1.0f, FIXED, false,
                null, null, null, null));
        BY_PATH.put("sand_shot", new Visual(constant("sand_shot"), 1.2f, FIXED, false,
                null, null, null, null));
        // RenderHemolymph draws a cross of four fins along the flight.
        BY_PATH.put("hemolymph", new Visual(constant("hemolymph"), 0.9f, FIXED, false,
                null, null, null, null));
        // EntityFart is the stink ray's cloud. The mod draws it as a model it grows and fades out,
        // which a display can neither do nor draw with a surface on every side, so it carries no
        // item at all: the cloud is particles, see StinkCloudVisuals.
        BY_PATH.put("fart", new Visual(entity -> null, 1.0f, FIXED, false,
                null, null, null, null));
        // EntityGust is the Gustmaker's travelling tornado: the mod renders ModelGuster scaled 0.5
        // and with its eyes hidden. The pack bakes its spinning sand wind into an animated strip.
        BY_PATH.put("gust", new Visual(constant("gust"), 2.0f, CENTER, false,
                null, null, null, null));

        // The echoes are arcs of sound; the mod stacks several quads of the same arc.
        BY_PATH.put("cachalot_echo", new Visual(
                entity -> entity instanceof EntityCachalotEcho echo && echo.isGreen() ? "echo_green" : "echo",
                1.6f, CENTER, true, net.minecraft.core.particles.ParticleTypes.END_ROD, null, null, null));

        // EntityVoidPortal draws a flat quad, turns it onto the carved face and shifts it half a
        // block along that face's axes. VisualPolymerEntity sends the mod's own rotation and shift,
        // and the model follows the grow, idle and shattered frames of RenderVoidPortal.
        BY_PATH.put("void_portal", new Visual(EntityVisuals::voidPortalModel,
                4.0f, FIXED, true, null, null, null, null));

        // The squok is a tentacle thrown from the player's hand, and the mod draws a tentacle rope
        // from the hand to it.
        BY_PATH.put("squid_grapple", new Visual(constant("squid_grapple"), 1.0f, FIXED, false,
                null, null, "tentacle_rope", EntityVisuals::ownerHand));
        // The lasso is the mod's flat ring quad, and the mod draws its woven vine from the hand.
        BY_PATH.put("vine_lasso", new Visual(constant("vine_lasso"), 0.9f, CENTER, false,
                null, null, "vine_rope", EntityVisuals::ownerHand));
        // The whip is a chain of segments that each draw a curved neck and a claw. TendonVisuals
        // owns those displays, so the carrier only keeps the mod entity alive.
        BY_PATH.put("tendon_segment", new Visual(constant(null),
                1.0f, CENTER, false, null, null, null, null));

        // EntityEnderiophageRocket is a firework, which the client would draw as a flat rocket; the
        // icon is the same rocket and reads better than the vanilla one at this size.
        BY_PATH.put("enderiophage_rocket", new Visual(constant("enderiophage_rocket"), 0.5f, CENTER, false,
                net.minecraft.core.particles.ParticleTypes.END_ROD, null, null, null));

        // EntitySharkToothArrow extends Arrow and renders vanilla's arrow model with a recoloured
        // sheet, so presenting it as a vanilla arrow gives a real arrow that points along its
        // flight instead of a flat sprite. The shape is identical; only the texture differs.
        BY_PATH.put("shark_tooth_arrow", new Visual(constant("shark_tooth_arrow"), 0.0f, CENTER, false,
                null, EntityType.ARROW, null, null));

        // A display is never clickable, so the board's carrier is presented as an interaction
        // entity: the client then sends its attack and interact packets for the board's own id and
        // vanilla hands them to the mod's entity. The board is drawn by a display spawned beside it.
        BY_PATH.put("straddleboard", new Visual(constant("straddleboard"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));

        // The grizzly bear is the first mob: its carrier is an interaction entity so the client
        // attacks and interacts with the real bear, while BearVisuals draws the mod's own animated
        // model part by part on displays. The coat picks between the sheets the mod's renderer
        // composes: the plain sheet, the snowy layer, the Freddy costume and Freddy in the snow.
        BY_PATH.put("grizzly_bear", new Visual(EntityVisuals::grizzlyBear, 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));

        // The first mobs after the bear use the shared per-part holder: ported mod model, one
        // display per part, and the mod's own interaction carrier. See MobVisuals.
        BY_PATH.put("gazelle", new Visual(constant("gazelle"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("roadrunner", new Visual(constant("roadrunner"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("fly", new Visual(constant("fly"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("hummingbird", new Visual(constant("hummingbird"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("rain_frog", new Visual(constant("rain_frog"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("jerboa", new Visual(constant("jerboa"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("potoo", new Visual(constant("potoo"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("shoebill", new Visual(constant("shoebill"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("stradpole", new Visual(constant("stradpole"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("devils_hole_pupfish", new Visual(constant("devils_hole_pupfish"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("skunk", new Visual(constant("skunk"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("triops", new Visual(constant("triops"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("lobster", new Visual(constant("lobster"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("mudskipper", new Visual(constant("mudskipper"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("hammerhead_shark", new Visual(constant("hammerhead_shark"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("flying_fish", new Visual(constant("flying_fish"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("rattlesnake", new Visual(constant("rattlesnake"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("maned_wolf", new Visual(constant("maned_wolf"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("orca", new Visual(constant("orca"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("sea_bear", new Visual(constant("sea_bear"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("tasmanian_devil", new Visual(constant("tasmanian_devil"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("caiman", new Visual(constant("caiman"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("froststalker", new Visual(constant("froststalker"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("rocky_roller", new Visual(constant("rocky_roller"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("snow_leopard", new Visual(constant("snow_leopard"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("emu", new Visual(constant("emu"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("gelada_monkey", new Visual(constant("gelada_monkey"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("cockroach", new Visual(constant("cockroach"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("skelewag", new Visual(constant("skelewag"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("blue_jay", new Visual(constant("blue_jay"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("toucan", new Visual(constant("toucan"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("crow", new Visual(constant("crow"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("seagull", new Visual(constant("seagull"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("gorilla", new Visual(constant("gorilla"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("rhinoceros", new Visual(constant("rhinoceros"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("crocodile", new Visual(constant("crocodile"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("komodo_dragon", new Visual(constant("komodo_dragon"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("dropbear", new Visual(constant("dropbear"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("alligator_snapping_turtle", new Visual(
                constant("alligator_snapping_turtle"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("capuchin_monkey", new Visual(constant("capuchin_monkey"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("platypus", new Visual(constant("platypus"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("tusklin", new Visual(constant("tusklin"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("endergrade", new Visual(constant("endergrade"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("mungus", new Visual(constant("mungus"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("cosmic_cod", new Visual(constant("cosmic_cod"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("soul_vulture", new Visual(constant("soul_vulture"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("sunbird", new Visual(constant("sunbird"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("warped_toad", new Visual(constant("warped_toad"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("seal", new Visual(constant("seal"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("moose", new Visual(constant("moose"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("guster", new Visual(constant("guster"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("skreecher", new Visual(constant("skreecher"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("mantis_shrimp", new Visual(constant("mantis_shrimp"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("anteater", new Visual(constant("anteater"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("banana_slug", new Visual(constant("banana_slug"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("comb_jelly", new Visual(constant("comb_jelly"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("frilled_shark", new Visual(constant("frilled_shark"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("bald_eagle", new Visual(constant("bald_eagle"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("raccoon", new Visual(constant("raccoon"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("terrapin", new Visual(constant("terrapin"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("bunfungus", new Visual(constant("bunfungus"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("sugar_glider", new Visual(constant("sugar_glider"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("crimson_mosquito", new Visual(constant("crimson_mosquito"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("enderiophage", new Visual(constant("enderiophage"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("cosmaw", new Visual(constant("cosmaw"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("tiger", new Visual(constant("tiger"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("warped_mosco", new Visual(constant("warped_mosco"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("elephant", new Visual(constant("elephant"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("giant_squid", new Visual(constant("giant_squid"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("bison", new Visual(constant("bison"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("blobfish", new Visual(constant("blobfish"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("catfish", new Visual(constant("catfish"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("tarantula_hawk", new Visual(constant("tarantula_hawk"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("cachalot_whale", new Visual(constant("cachalot_whale"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("flutter", new Visual(constant("flutter"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("spectre", new Visual(constant("spectre"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("straddler", new Visual(constant("straddler"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("mimicube", new Visual(constant("mimicube"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("leafcutter_ant", new Visual(constant("leafcutter_ant"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("kangaroo", new Visual(constant("kangaroo"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("farseer", new Visual(constant("farseer"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("anaconda", new Visual(constant("anaconda"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("anaconda_part", new Visual(constant("anaconda_part"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("mimic_octopus", new Visual(constant("mimic_octopus"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("laviathan", new Visual(constant("laviathan"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("underminer", new Visual(constant("underminer"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("bone_serpent", new Visual(constant("bone_serpent"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("bone_serpent_part", new Visual(constant("bone_serpent_part"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("centipede_head", new Visual(constant("centipede_head"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("centipede_body", new Visual(constant("centipede_body"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("centipede_tail", new Visual(constant("centipede_tail"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("murmur", new Visual(constant("murmur"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("murmur_head", new Visual(constant("murmur_head"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("void_worm", new Visual(constant("void_worm"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("void_worm_part", new Visual(constant("void_worm_part"), 1.0f, FIXED, false,
                null, EntityType.INTERACTION, null, null));
        BY_PATH.put("void_worm_shot", new Visual(constant("void_worm_shot"), 1.0f, FIXED, true,
                null, EntityType.INTERACTION, null, null));
    }

    /** Which of the bear's coats to draw: the Freddy costume, its snowy layer, or both. */
    static String grizzlyBear(Entity entity) {
        if (!(entity instanceof com.github.alexthe666.alexsmobs.entity.EntityGrizzlyBear bear)) {
            return "grizzly_bear";
        }
        if (bear.isFreddy()) {
            return bear.isSnowy() ? "grizzly_bear_freddy_snowy" : "grizzly_bear_freddy";
        }
        return bear.isSnowy() ? "grizzly_bear_snowy" : "grizzly_bear";
    }

    /** The item model id of one part of a bear coat, see {@link BearVisuals}. */
    static Identifier bearPartModel(String coat, String part) {
        return modelId(coat + "_" + part);
    }

    /** The honey layer only covers the snout on its sheet, so one part carries it. */
    static Identifier bearHoneyModel() {
        return modelId("grizzly_bear_honey_snout");
    }

    /** One part of Freddy's flashing eyes overlay, see BearVisuals. */
    static Identifier bearFreddyEyesModel(String part) {
        return modelId("grizzly_bear_freddy_eyes_" + part);
    }

    /** An item model that draws nothing, so one display can carry the bear's shadow at its feet. */
    static Identifier bearShadowModel() {
        return modelId("bear_shadow");
    }

    /** The item model id of one part of a ported mob, for one texture variant. */
    static Identifier mobPartModel(String modelKey, String variant, String part) {
        String prefix = variant.isEmpty() ? modelKey : modelKey + "_" + variant;
        return modelId(prefix + "_" + part.toLowerCase(java.util.Locale.ROOT));
    }

    /** The item model id of one part of an extra render layer, such as a saddle or eyes. */
    static Identifier mobOverlayModel(String modelKey, String layerKey, String part) {
        return modelId(modelKey + "_" + layerKey + "_"
                + part.toLowerCase(java.util.Locale.ROOT));
    }

    /** One extra layer: its geometry, which may be grown, and the sheet it samples. */
    private record OverlayAsset(String key, MobGeometry geometry, String texture) {
    }

    /** A texture sheet after any alpha variant has been baked into the pack. */
    private record Sheet(BufferedImage image, String textureId) {
    }

    /**
     * Loads the sheet a model samples. A texture written as {@code alpha:<out>:<id>} is a copy of
     * that id with its alpha scaled to {@code out} of 255, which is how a display draws a model
     * at partial opacity (a display cannot set vertex alpha on its own).
     */
    private static Sheet loadSheet(ResourcePackBuilder builder, AtlasAsset.Builder atlas,
                                   String prefix, String spec) {
        var sourceId = spec;
        int alphaOut = -1;
        if (spec.startsWith("alpha:")) {
            String[] parts = spec.split(":", 3);
            alphaOut = Integer.parseInt(parts[1]);
            sourceId = parts[2];
        }
        var textureId = Identifier.parse(sourceId);
        var sheet = image(builder, "assets/" + textureId.getNamespace() + "/textures/"
                + textureId.getPath() + ".png");
        if (alphaOut < 0) {
            atlas.single(textureId);
            return new Sheet(sheet, spec);
        }
        var copy = alphaScaled(sheet, alphaOut);
        String derivedId = NAMESPACE + ":" + MODEL_FOLDER + prefix + "_tex";
        atlas.single(Identifier.parse(derivedId));
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + prefix + "_tex.png",
                encode(copy));
        return new Sheet(copy, derivedId);
    }

    /** One ported mob's part models and the texture sheets its variants sample. */
    private record MobAsset(String key, MobGeometry geometry, Map<String, String> textures,
                            List<OverlayAsset> overlays) {
        MobAsset(String key, MobGeometry geometry, Map<String, String> textures) {
            this(key, geometry, textures, List.of());
        }
    }

    private static final List<MobAsset> MOB_ASSETS = List.of(
            new MobAsset("gazelle", GazelleModel.GEOMETRY, GazelleVisuals.TEXTURES),
            new MobAsset("roadrunner", RoadrunnerModel.GEOMETRY, RoadrunnerVisuals.TEXTURES),
            new MobAsset("fly", FlyModel.GEOMETRY, FlyVisuals.TEXTURES),
            new MobAsset("hummingbird", HummingbirdModel.GEOMETRY, HummingbirdVisuals.TEXTURES),
            new MobAsset("rain_frog", RainFrogModel.GEOMETRY, RainFrogVisuals.TEXTURES),
            new MobAsset("jerboa", JerboaModel.GEOMETRY, JerboaVisuals.TEXTURES),
            new MobAsset("potoo", PotooModel.GEOMETRY, PotooVisuals.TEXTURES),
            new MobAsset("shoebill", ShoebillModel.GEOMETRY, ShoebillVisuals.TEXTURES),
            new MobAsset("stradpole", StradpoleModel.GEOMETRY, StradpoleVisuals.TEXTURES),
            new MobAsset("devils_hole_pupfish", DevilsHolePupfishModel.GEOMETRY,
                    DevilsHolePupfishVisuals.TEXTURES),
            new MobAsset("skunk", SkunkModel.GEOMETRY, SkunkVisuals.TEXTURES),
            new MobAsset("triops", TriopsModel.GEOMETRY, TriopsVisuals.TEXTURES),
            new MobAsset("lobster", LobsterModel.GEOMETRY, LobsterVisuals.TEXTURES),
            new MobAsset("mudskipper", MudskipperModel.GEOMETRY, MudskipperVisuals.TEXTURES),
            new MobAsset("hammerhead_shark", HammerheadSharkModel.GEOMETRY,
                    HammerheadSharkVisuals.TEXTURES),
            new MobAsset("flying_fish", FlyingFishModel.GEOMETRY, FlyingFishVisuals.TEXTURES),
            new MobAsset("rattlesnake", RattlesnakeModel.GEOMETRY, RattlesnakeVisuals.TEXTURES),
            new MobAsset("maned_wolf", ManedWolfModel.GEOMETRY, ManedWolfVisuals.TEXTURES),
            new MobAsset("orca", OrcaModel.GEOMETRY, OrcaVisuals.TEXTURES),
            new MobAsset("sea_bear", SeaBearModel.GEOMETRY, SeaBearVisuals.TEXTURES),
            new MobAsset("tasmanian_devil", TasmanianDevilModel.GEOMETRY,
                    TasmanianDevilVisuals.TEXTURES),
            new MobAsset("caiman", CaimanModel.GEOMETRY, CaimanVisuals.TEXTURES),
            new MobAsset("froststalker", FroststalkerModel.GEOMETRY, FroststalkerVisuals.TEXTURES),
            new MobAsset("rocky_roller", RockyRollerModel.GEOMETRY, RockyRollerVisuals.TEXTURES),
            new MobAsset("snow_leopard", SnowLeopardModel.GEOMETRY, SnowLeopardVisuals.TEXTURES),
            new MobAsset("emu", EmuModel.GEOMETRY, EmuVisuals.TEXTURES),
            new MobAsset("gelada_monkey", GeladaMonkeyModel.GEOMETRY,
                    GeladaMonkeyVisuals.TEXTURES),
            new MobAsset("cockroach", CockroachModel.GEOMETRY, CockroachVisuals.TEXTURES,
                    List.of(new OverlayAsset("sombrero", CockroachVisuals.SOMBRERO_GEOMETRY,
                            "alexsmobs:armor/sombrero"))),
            new MobAsset("skelewag", SkelewagModel.GEOMETRY, SkelewagVisuals.TEXTURES),
            new MobAsset("blue_jay", BlueJayModel.GEOMETRY, BlueJayVisuals.TEXTURES,
                    List.of(new OverlayAsset("shiny", BlueJayModel.GEOMETRY,
                            "alexsmobs:entity/blue_jay_shiny"))),
            new MobAsset("toucan", ToucanModel.GEOMETRY, ToucanVisuals.TEXTURES),
            new MobAsset("crow", CrowModel.GEOMETRY, CrowVisuals.TEXTURES),
            new MobAsset("seagull", SeagullModel.GEOMETRY, SeagullVisuals.TEXTURES),
            new MobAsset("gorilla", GorillaModel.GEOMETRY, GorillaVisuals.TEXTURES),
            new MobAsset("rhinoceros", RhinocerosModel.GEOMETRY, RhinocerosVisuals.TEXTURES,
                    List.of(new OverlayAsset("potion", RhinocerosModel.GEOMETRY,
                            "alexsmobs:entity/rhinoceros_potion"))),
            new MobAsset("crocodile", CrocodileModel.GEOMETRY, CrocodileVisuals.TEXTURES,
                    List.of(new OverlayAsset("crown", CrocodileModel.GEOMETRY,
                            "alexsmobs:entity/crocodile_crown"))),
            new MobAsset("komodo_dragon", KomodoDragonModel.GEOMETRY, KomodoDragonVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("saddle", KomodoDragonVisuals.SADDLE_GEOMETRY,
                                    "alexsmobs:entity/komodo_dragon_saddle"),
                            new OverlayAsset("maid", KomodoDragonVisuals.MAID_GEOMETRY,
                                    "alexsmobs:entity/komodo_dragon_maid"))),
            new MobAsset("dropbear", DropBearModel.GEOMETRY, DropBearVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", DropBearModel.GEOMETRY,
                            "alexsmobs:entity/dropbear_eyes"))),
            new MobAsset("alligator_snapping_turtle", AlligatorSnappingTurtleModel.GEOMETRY,
                    AlligatorSnappingTurtleVisuals.TEXTURES,
                    List.of(new OverlayAsset("moss", AlligatorSnappingTurtleModel.GEOMETRY,
                            "alexsmobs:entity/alligator_snapping_turtle_moss"))),
            new MobAsset("capuchin_monkey", CapuchinMonkeyModel.GEOMETRY,
                    CapuchinMonkeyVisuals.TEXTURES),
            new MobAsset("platypus", PlatypusModel.GEOMETRY, PlatypusVisuals.TEXTURES,
                    List.of(new OverlayAsset("fedora", PlatypusModel.GEOMETRY,
                            "alexsmobs:entity/platypus_fedora"))),
            new MobAsset("tusklin", TusklinModel.GEOMETRY, TusklinVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("saddle", TusklinModel.GEOMETRY,
                                    "alexsmobs:entity/tusklin_saddle"),
                            new OverlayAsset("hooves", TusklinModel.GEOMETRY,
                                    "alexsmobs:entity/tusklin_hooves"))),
            new MobAsset("endergrade", EndergradeModel.GEOMETRY, EndergradeVisuals.TEXTURES,
                    List.of(new OverlayAsset("saddle", EndergradeModel.GEOMETRY,
                            "alexsmobs:entity/endergrade_saddle"))),
            new MobAsset("mungus", MungusModel.GEOMETRY, MungusVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("sack", MungusModel.GEOMETRY,
                                    "alexsmobs:entity/mungus_sack"),
                            new OverlayAsset("beam", MungusModel.GEOMETRY,
                                    "alexsmobs:entity/mungus_beam_overlay"),
                            new OverlayAsset("shoes", MungusModel.GEOMETRY,
                                    "alexsmobs:entity/mungus_shoes"))),
            new MobAsset("cosmic_cod", CosmicCodModel.GEOMETRY, CosmicCodVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", CosmicCodModel.GEOMETRY,
                            "alexsmobs:entity/cosmic_cod_eyes"))),
            new MobAsset("soul_vulture", SoulVultureModel.GEOMETRY, SoulVultureVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", SoulVultureModel.GEOMETRY,
                                    "alexsmobs:entity/soul_vulture/soul_vulture_glow"),
                            new OverlayAsset("flames0", SoulVultureModel.GEOMETRY,
                                    "alexsmobs:entity/soul_vulture/soul_vulture_flames_0"),
                            new OverlayAsset("flames1", SoulVultureModel.GEOMETRY,
                                    "alexsmobs:entity/soul_vulture/soul_vulture_flames_1"),
                            new OverlayAsset("flames2", SoulVultureModel.GEOMETRY,
                                    "alexsmobs:entity/soul_vulture/soul_vulture_flames_2"))),
            new MobAsset("sunbird", SunbirdModel.GEOMETRY, SunbirdVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", SunbirdModel.GEOMETRY,
                            "alexsmobs:entity/sunbird_glow"))),
            new MobAsset("warped_toad", WarpedToadModel.GEOMETRY, WarpedToadVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", WarpedToadModel.GEOMETRY,
                                    "alexsmobs:entity/warped_toad_glow"),
                            new OverlayAsset("glow_blink", WarpedToadModel.GEOMETRY,
                                    "alexsmobs:entity/warped_toad_glow_blink"))),
            new MobAsset("seal", SealModel.GEOMETRY, SealVisuals.TEXTURES,
                    List.of(new OverlayAsset("tears", SealModel.GEOMETRY,
                            "alexsmobs:entity/seal/seal_crying"))),
            new MobAsset("moose", MooseModel.GEOMETRY, MooseVisuals.TEXTURES,
                    List.of(new OverlayAsset("snowy", MooseModel.GEOMETRY,
                                    "alexsmobs:entity/moose_snowy"),
                            new OverlayAsset("snowy_antlered", MooseModel.GEOMETRY,
                                    "alexsmobs:entity/moose_snowy_antlered"))),
            new MobAsset("guster", GusterModel.GEOMETRY, GusterVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", GusterModel.GEOMETRY,
                                    "alexsmobs:entity/guster_eye"),
                            new OverlayAsset("eyes_soul", GusterModel.GEOMETRY,
                                    "alexsmobs:entity/guster_eye_soul"))),
            new MobAsset("skreecher", SkreecherModel.GEOMETRY, SkreecherVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", SkreecherModel.GEOMETRY,
                            "alexsmobs:entity/skreecher_glow"))),
            new MobAsset("mantis_shrimp", MantisShrimpModel.GEOMETRY,
                    MantisShrimpVisuals.TEXTURES),
            new MobAsset("anteater", AnteaterModel.GEOMETRY, AnteaterVisuals.TEXTURES),
            new MobAsset("banana_slug", BananaSlugModel.GEOMETRY,
                    BananaSlugVisuals.TEXTURES,
                    List.of(new OverlayAsset("slime", BananaSlugModel.GEOMETRY,
                            "alexsmobs:entity/banana_slug/banana_slug_slime"))),
            new MobAsset("comb_jelly", CombJellyModel.GEOMETRY, CombJellyVisuals.TEXTURES,
                    List.of(new OverlayAsset("rainbow", CombJellyModel.GEOMETRY.grown(0.05f),
                            "alexsmobs:entity/comb_jelly_overlay"))),
            new MobAsset("frilled_shark", FrilledSharkModel.GEOMETRY,
                    FrilledSharkVisuals.TEXTURES,
                    List.of(new OverlayAsset("teeth", FrilledSharkModel.GEOMETRY,
                            "alexsmobs:entity/frilled_shark_teeth"))),
            new MobAsset("bald_eagle", BaldEagleModel.GEOMETRY, BaldEagleVisuals.TEXTURES,
                    List.of(new OverlayAsset("hood", BaldEagleModel.GEOMETRY,
                            "alexsmobs:entity/bald_eagle_hood"))),
            new MobAsset("raccoon", RaccoonModel.GEOMETRY, RaccoonVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", RaccoonModel.GEOMETRY,
                                    "alexsmobs:entity/raccoon_eyes"),
                            new OverlayAsset("bandana", RaccoonModel.GEOMETRY,
                                    "alexsmobs:entity/raccoon_bandana"))),
            new MobAsset("terrapin", TerrapinModel.GEOMETRY, TerrapinVisuals.TEXTURES,
                    List.of(new OverlayAsset("tint", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_with_overlays"),
                            new OverlayAsset("shell0", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_0"),
                            new OverlayAsset("shell1", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_1"),
                            new OverlayAsset("shell2", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_2"),
                            new OverlayAsset("shell3", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_3"),
                            new OverlayAsset("shell4", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_4"),
                            new OverlayAsset("shell5", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_shell_pattern_5"),
                            new OverlayAsset("skin0", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_skin_pattern_0"),
                            new OverlayAsset("skin1", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_skin_pattern_1"),
                            new OverlayAsset("skin2", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_skin_pattern_2"),
                            new OverlayAsset("skin3", TerrapinModel.GEOMETRY,
                                    "alexsmobs:entity/terrapin/overlay/terrapin_skin_pattern_3"))),
            new MobAsset("bunfungus", BunfungusModel.GEOMETRY, BunfungusVisuals.TEXTURES),
            new MobAsset("sugar_glider", SugarGliderModel.GEOMETRY, SugarGliderVisuals.TEXTURES),
            new MobAsset("crimson_mosquito", CrimsonMosquitoModel.GEOMETRY,
                    CrimsonMosquitoVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("blood", CrimsonMosquitoModel.GEOMETRY,
                                    "alexsmobs:entity/crimson_mosquito_blood"),
                            new OverlayAsset("blood_blue", CrimsonMosquitoModel.GEOMETRY,
                                    "alexsmobs:entity/crimson_mosquito_blood_blue"))),
            new MobAsset("enderiophage", EnderiophageModel.GEOMETRY, EnderiophageVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("glow", EnderiophageModel.GEOMETRY,
                                    "alexsmobs:entity/enderiophage_glow"),
                            new OverlayAsset("glow_overworld", EnderiophageModel.GEOMETRY,
                                    "alexsmobs:entity/enderiophage_overworld_glow"),
                            new OverlayAsset("glow_nether", EnderiophageModel.GEOMETRY,
                                    "alexsmobs:entity/enderiophage_nether_glow"))),
            new MobAsset("cosmaw", CosmawModel.GEOMETRY, CosmawVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", CosmawModel.GEOMETRY,
                            "alexsmobs:entity/cosmaw_glow"))),
            new MobAsset("tiger", TigerModel.GEOMETRY, TigerVisuals.TEXTURES,
                    List.of(
                            new OverlayAsset("eyes", TigerModel.GEOMETRY,
                                    "alexsmobs:entity/tiger/tiger_eyes"),
                            new OverlayAsset("anger_eyes", TigerModel.GEOMETRY,
                                    "alexsmobs:entity/tiger/tiger_angry_eyes"),
                            new OverlayAsset("white_eyes", TigerModel.GEOMETRY,
                                    "alexsmobs:entity/tiger/tiger_white_eyes"))),
            new MobAsset("warped_mosco", WarpedMoscoModel.GEOMETRY, WarpedMoscoVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", WarpedMoscoModel.GEOMETRY,
                            "alexsmobs:entity/warped_mosco_glow"))),
            new MobAsset("elephant", ElephantModel.GEOMETRY, ElephantVisuals.TEXTURES,
                    elephantOverlays()),
            new MobAsset("giant_squid", GiantSquidModel.GEOMETRY, GiantSquidVisuals.TEXTURES,
                    List.of(new OverlayAsset("depressurized", GiantSquidModel.GEOMETRY,
                            "alexsmobs:entity/giant_squid_depressurized"))),
            new MobAsset("bison", BisonModel.GEOMETRY, BisonVisuals.TEXTURES,
                    List.of(new OverlayAsset("snowy", BisonModel.GEOMETRY,
                            "alexsmobs:entity/bison_snowy"))),
            new MobAsset("bison_baby", BisonBabyModel.GEOMETRY, BisonVisuals.BABY_TEXTURES,
                    List.of(new OverlayAsset("snowy", BisonBabyModel.GEOMETRY,
                            "alexsmobs:entity/bison_baby_snowy"))),
            new MobAsset("blobfish", BlobfishModel.GEOMETRY, BlobfishVisuals.TEXTURES),
            new MobAsset("blobfish_depressurized", BlobfishDepressurizedModel.GEOMETRY,
                    BlobfishVisuals.DEPRESSURIZED_TEXTURES),
            new MobAsset("catfish_small", CatfishSmallModel.GEOMETRY, CatfishVisuals.SMALL_TEXTURES),
            new MobAsset("catfish_medium", CatfishMediumModel.GEOMETRY, CatfishVisuals.MEDIUM_TEXTURES),
            new MobAsset("catfish_large", CatfishLargeModel.GEOMETRY, CatfishVisuals.LARGE_TEXTURES),
            new MobAsset("tarantula_hawk", TarantulaHawkModel.GEOMETRY,
                    TarantulaHawkVisuals.TEXTURES),
            new MobAsset("tarantula_hawk_baby", TarantulaHawkBabyModel.GEOMETRY,
                    TarantulaHawkVisuals.BABY_TEXTURES),
            new MobAsset("cachalot_whale", CachalotWhaleModel.GEOMETRY,
                    CachalotWhaleVisuals.TEXTURES),
            new MobAsset("flutter", FlutterModel.GEOMETRY, FlutterVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", FlutterModel.GEOMETRY,
                            "alexsmobs:entity/flutter_eyes"))),
            new MobAsset("flutter_potted", FlutterPottedModel.GEOMETRY, FlutterVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", FlutterPottedModel.GEOMETRY,
                            "alexsmobs:entity/flutter_eyes"))),
            new MobAsset("spectre", SpectreModel.GEOMETRY, SpectreVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", SpectreModel.GEOMETRY,
                                    "alexsmobs:entity/spectre_glow"),
                            new OverlayAsset("membrane", SpectreModel.GEOMETRY,
                                    "alexsmobs:entity/spectre"),
                            new OverlayAsset("lead", SpectreModel.GEOMETRY,
                                    "alexsmobs:entity/spectre_lead"))),
            new MobAsset("straddler", StraddlerModel.GEOMETRY, StraddlerVisuals.TEXTURES),
            new MobAsset("mimicube", MimicubeModel.GEOMETRY, MimicubeVisuals.TEXTURES,
                    List.of(new OverlayAsset("outer", MimicubeModel.GEOMETRY,
                            "alexsmobs:entity/mimicube_outer"))),
            new MobAsset("leafcutter_ant", LeafcutterAntModel.GEOMETRY,
                    LeafcutterAntVisuals.TEXTURES,
                    List.of(new OverlayAsset("leaf0", LeafcutterAntModel.GEOMETRY,
                                    "alexsmobs:entity/leafcutter_ant_leaf_0"),
                            new OverlayAsset("leaf1", LeafcutterAntModel.GEOMETRY,
                                    "alexsmobs:entity/leafcutter_ant_leaf_1"),
                            new OverlayAsset("leaf2", LeafcutterAntModel.GEOMETRY,
                                    "alexsmobs:entity/leafcutter_ant_leaf_2"))),
            new MobAsset("leafcutter_ant_queen", LeafcutterAntQueenModel.GEOMETRY,
                    LeafcutterAntVisuals.QUEEN_TEXTURES),
            new MobAsset("kangaroo", KangarooModel.GEOMETRY, KangarooVisuals.TEXTURES),
            new MobAsset("farseer", FarseerModel.GEOMETRY, FarseerVisuals.TEXTURES,
                    List.of(new OverlayAsset("claws", FarseerModel.GEOMETRY,
                                    "alexsmobs:entity/farseer/farseer_claws"),
                            new OverlayAsset("eye", FarseerModel.GEOMETRY.grown(0.1f),
                                    "alexsmobs:entity/farseer/farseer_eye_static_0"),
                            new OverlayAsset("scars", FarseerModel.GEOMETRY.grown(0.05f),
                                    "alexsmobs:entity/farseer/farseer_scars_static_0"),
                            new OverlayAsset("after_base_1", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:13:alexsmobs:entity/farseer/farseer"),
                            new OverlayAsset("after_base_2", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:26:alexsmobs:entity/farseer/farseer"),
                            new OverlayAsset("after_base_3", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:38:alexsmobs:entity/farseer/farseer"),
                            new OverlayAsset("after_base_4", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:51:alexsmobs:entity/farseer/farseer"),
                            new OverlayAsset("after_angry_1", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:13:alexsmobs:entity/farseer/farseer_angry"),
                            new OverlayAsset("after_angry_2", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:26:alexsmobs:entity/farseer/farseer_angry"),
                            new OverlayAsset("after_angry_3", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:38:alexsmobs:entity/farseer/farseer_angry"),
                            new OverlayAsset("after_angry_4", FarseerVisuals.AFTERIMAGE_GEOMETRY,
                                    "alpha:51:alexsmobs:entity/farseer/farseer_angry"))),
            new MobAsset("anaconda", AnacondaModel.HEAD_GEOMETRY, AnacondaVisuals.TEXTURES),
            new MobAsset("anaconda_part", AnacondaModel.NECK_GEOMETRY,
                    AnacondaVisuals.TEXTURES),
            new MobAsset("anaconda_part_body", AnacondaModel.BODY_GEOMETRY,
                    AnacondaVisuals.TEXTURES),
            new MobAsset("anaconda_part_tail", AnacondaModel.TAIL_GEOMETRY,
                    AnacondaVisuals.TEXTURES),
            new MobAsset("mimic_octopus", MimicOctopusModel.GEOMETRY,
                    MimicOctopusVisuals.TEXTURES,
                    List.of(new OverlayAsset("creeper", MimicOctopusModel.GEOMETRY,
                                    "alpha-steps:20:alexsmobs:entity/mimic_octopus_creeper"),
                            new OverlayAsset("guardian", MimicOctopusModel.GEOMETRY,
                                    "alpha-steps:20:alexsmobs:entity/mimic_octopus_guardian"),
                            new OverlayAsset("pufferfish", MimicOctopusModel.GEOMETRY,
                                    "alpha-steps:20:alexsmobs:entity/mimic_octopus_pufferfish"),
                            new OverlayAsset("mimicube", MimicOctopusModel.GEOMETRY,
                                    "alpha-steps:20:alexsmobs:entity/mimic_octopus_mimicube"),
                            new OverlayAsset("overlay", MimicOctopusModel.GEOMETRY,
                                    "alpha-steps:20:alexsmobs:entity/mimic_octopus_overlay"),
                            new OverlayAsset("eyes", MimicOctopusModel.GEOMETRY,
                                    "alexsmobs:entity/mimic_octopus_eyes"))),
            new MobAsset("laviathan", LaviathanModel.GEOMETRY, LaviathanVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", LaviathanModel.GEOMETRY,
                                    "alexsmobs:entity/laviathan_glow"),
                            new OverlayAsset("gear", LaviathanModel.GEOMETRY,
                                    "alexsmobs:entity/laviathan_gear"),
                            new OverlayAsset("helmet", LaviathanModel.GEOMETRY,
                                    "alexsmobs:entity/laviathan_helmet"))),
            new MobAsset("underminer_dwarf", UnderminerDwarfModel.GEOMETRY,
                    UnderminerVisuals.DWARF_TEXTURES),
            new MobAsset("underminer_humanoid", UnderminerHumanoidModel.GEOMETRY,
                    UnderminerVisuals.HUMANOID_TEXTURES),
            new MobAsset("bone_serpent", BoneSerpentModel.HEAD_GEOMETRY,
                    BoneSerpentVisuals.TEXTURES),
            new MobAsset("bone_serpent_part", BoneSerpentModel.BODY_GEOMETRY,
                    BoneSerpentPartVisuals.BODY_TEXTURES),
            new MobAsset("bone_serpent_part_tail", BoneSerpentModel.TAIL_GEOMETRY,
                    BoneSerpentPartVisuals.TAIL_TEXTURES),
            new MobAsset("cave_centipede_head", CaveCentipedeModel.HEAD_GEOMETRY,
                    CentipedeHeadVisuals.TEXTURES,
                    List.of(new OverlayAsset("eyes", CaveCentipedeModel.HEAD_GEOMETRY,
                            "alexsmobs:entity/cave_centipede_eyes"))),
            new MobAsset("cave_centipede_body", CaveCentipedeModel.BODY_GEOMETRY,
                    CentipedeBodyVisuals.TEXTURES),
            new MobAsset("cave_centipede_tail", CaveCentipedeModel.TAIL_GEOMETRY,
                    CentipedeBodyVisuals.TEXTURES),
            new MobAsset("murmur_body", MurmurBodyModel.GEOMETRY, MurmurBodyVisuals.TEXTURES),
            new MobAsset("murmur_head", MurmurHeadModel.GEOMETRY, MurmurBodyVisuals.TEXTURES),
            new MobAsset("murmur_neck", MurmurHeadVisuals.NECK_GEOMETRY,
                    MurmurBodyVisuals.TEXTURES),
            new MobAsset("void_worm_head", VoidWormHeadModel.GEOMETRY,
                    VoidWormHeadVisuals.TEXTURES,
                    List.of(new OverlayAsset("glow", VoidWormHeadModel.GEOMETRY.grown(1.001f),
                            "alexsmobs:entity/void_worm/void_worm_head_glow"))),
            new MobAsset("void_worm_part", VoidWormPartModel.BODY_GEOMETRY,
                    VoidWormPartVisuals.BODY_TEXTURES,
                    List.of(new OverlayAsset("glow", VoidWormPartModel.BODY_GEOMETRY,
                            "alexsmobs:entity/void_worm/void_worm_body_glow"))),
            new MobAsset("void_worm_part_tail", VoidWormPartModel.TAIL_GEOMETRY,
                    VoidWormPartVisuals.TAIL_TEXTURES,
                    List.of(new OverlayAsset("glow", VoidWormPartModel.TAIL_GEOMETRY,
                            "alexsmobs:entity/void_worm/void_worm_tail_glow"))));

    private static List<OverlayAsset> elephantOverlays() {
        var overlays = new java.util.ArrayList<OverlayAsset>();
        overlays.add(new OverlayAsset("chest", ElephantModel.GEOMETRY,
                "alexsmobs:entity/elephant/elephant_chest"));
        var grown = ElephantModel.GEOMETRY.grown(0.5f);
        for (String color : ElephantVisuals.DECOR_COLORS) {
            overlays.add(new OverlayAsset("decor_" + color, grown,
                    "alexsmobs:entity/elephant/decor/" + color));
        }
        overlays.add(new OverlayAsset("decor_trader", grown,
                "alexsmobs:entity/elephant/decor/trader"));
        return List.copyOf(overlays);
    }

    /** Sprites shipped in this jar, since the mod keeps theirs inside model sheets or frames. */
    private record Strip(String name, int frames, int frameTime) {
    }

    private static final List<Strip> SHIPPED = List.of(
            // The echo grows through four arcs.
            new Strip("echo", 4, 4),
            new Strip("echo_green", 4, 4));

    /** The mod's own portal frames, copied out of its assets while the pack is being built. */
    private static final String PORTAL_TEXTURES = "assets/alexsmobs/textures/entity/void_worm/portal/";

    /**
     * A woven rope, generated rather than shipped: the mod draws its ropes as a flat leash strip
     * with alternating colours, so a two-tone band is what the display should sample.
     */
    private record Rope(String name, int dark, int light) {
    }

    private static final List<Rope> ROPES = List.of(
            // RenderVineLasso's two vine colours.
            new Rope("vine_rope", 0x608F3E, 0xA6BF61),
            // RenderSquidGrapple's two tentacle colours.
            new Rope("tentacle_rope", 0xB55755, 0xBF6259),
            // The murmur neck the tendon whip is drawn with.
            new Rope("tendon_rope", 0xE7D9C9, 0xD6C3B2),
            // The laviathan's reins, the vanilla leash colours.
            new Rope("lead_rope", 0x3A2E22, 0x5E4A35));

    /** Model name to texture: the shipped ones, then the mod's own sheets used as they are. */
    private static final Map<String, String> TEXTURES = new LinkedHashMap<>();

    /** The models a plain camera-facing sprite has to be built for, everything else is 3D. */
    private static final java.util.Set<String> SPRITES = java.util.Set.of("echo", "echo_green", "vine_lasso", "sunbird_shine");

    static {
        for (var strip : SHIPPED) {
            TEXTURES.put(strip.name(), NAMESPACE + ":" + MODEL_FOLDER + strip.name());
        }
        TEXTURES.put("squid_grapple", NAMESPACE + ":entity/giant_squid");
        TEXTURES.put("vine_lasso", NAMESPACE + ":entity/vine_lasso");
        TEXTURES.put("tendon_claw", NAMESPACE + ":entity/tendon_whip_claw");
        TEXTURES.put("enderiophage_rocket", NAMESPACE + ":item/enderiophage_rocket");
        // The full sheets, because these models are the mod's own geometry and UVs.
        TEXTURES.put("mosquito_spit", NAMESPACE + ":entity/mosquito_spit");
        TEXTURES.put("sand_shot", NAMESPACE + ":entity/sand_shot");
        TEXTURES.put("void_worm_shot", NAMESPACE + ":entity/void_worm/void_worm_shot");
        TEXTURES.put("void_worm_shot_inner", NAMESPACE + ":entity/void_worm/void_worm_shot");
        TEXTURES.put("hemolymph", NAMESPACE + ":entity/hemolymph");
        TEXTURES.put("gust", NAMESPACE + ":item/alexsmobs_patch/gust_animated");
        TEXTURES.put("sunbird_shine", NAMESPACE + ":" + MODEL_FOLDER + "sunbird_shine");
        TEXTURES.put("mungus_beam", NAMESPACE + ":entity/mungus_beam");
        TEXTURES.put("guardian_beam", "minecraft:entity/guardian_beam");
        TEXTURES.put("farseer_beam", NAMESPACE + ":" + MODEL_FOLDER + "farseer_beam");
        for (int frame = 0; frame < 4; frame++) {
            for (int variant = 0; variant < 4; variant++) {
                TEXTURES.put("farseer_portal_" + frame + "_" + variant,
                        NAMESPACE + ":entity/farseer/portal_static_" + frame + "_" + variant);
            }
        }
        for (int i = 0; i < 3; i++) {
            TEXTURES.put("portal_idle_" + i,
                    NAMESPACE + ":entity/void_worm/portal/portal_idle_" + i);
        }
        for (int i = 0; i < 10; i++) {
            TEXTURES.put("portal_grow_" + i,
                    NAMESPACE + ":entity/void_worm/portal/portal_grow_" + i);
        }
        for (int variant = 0; variant < 4; variant++) {
            for (int i = 0; i < 3; i++) {
                String name = "portal_shattered_idle_" + i + "_" + variant;
                TEXTURES.put(name, NAMESPACE + ":" + MODEL_FOLDER + name);
            }
            for (int i = 0; i < 10; i++) {
                String name = "portal_shattered_grow_" + i + "_" + variant;
                TEXTURES.put(name, NAMESPACE + ":" + MODEL_FOLDER + name);
            }
        }
        for (var rope : ROPES) {
            TEXTURES.put(rope.name(), NAMESPACE + ":" + MODEL_FOLDER + rope.name());
        }
    }

    /**
     * The bear's coats: the mod's own sheets, and the ones baked here from its layers. The snowy
     * layer is drawn over the base sheet with an alpha cutout, so the pack bakes the two together.
     */
    private static final Map<String, String> BEAR_COATS = new LinkedHashMap<>();

    static {
        BEAR_COATS.put("grizzly_bear", NAMESPACE + ":entity/grizzly_bear");
        BEAR_COATS.put("grizzly_bear_snowy", NAMESPACE + ":" + MODEL_FOLDER + "grizzly_bear_snowy");
        BEAR_COATS.put("grizzly_bear_freddy", NAMESPACE + ":entity/grizzly_bear_freddy");
        BEAR_COATS.put("grizzly_bear_freddy_snowy",
                NAMESPACE + ":" + MODEL_FOLDER + "grizzly_bear_freddy_snowy");
    }

    private static final String BEAR_HONEY_TEXTURE = NAMESPACE + ":entity/grizzly_bear_honey";

    /** The straddleboard is not a sprite: its model is the mod's board geometry, see below. */
    private static final String BOARD_MODEL = "straddleboard";
    private static final String BOARD_TEXTURE = NAMESPACE + ":" + MODEL_FOLDER + BOARD_MODEL;

    private EntityVisuals() {
    }

    /** The visual for an entity type, or null when it should stay an invisible marker. */
    public static @Nullable Visual visual(EntityType<?> type) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (id == null || !NAMESPACE.equals(id.getNamespace())) {
            return null;
        }
        return BY_PATH.get(id.getPath());
    }

    /**
     * True when the client is shown this entity as vanilla's interaction carrier instead of the
     * mod's own entity. The client interacts with the carrier with vanilla's interaction rules, so
     * the mod's main-hand logic has to be completed on the server (see the interact mixin).
     */
    public static boolean isInteractionCarrier(EntityType<?> type) {
        var visual = visual(type);
        return visual != null && visual.clientType() == EntityType.INTERACTION;
    }

    public static Identifier modelId(String name) {
        return Identifier.fromNamespaceAndPath(NAMESPACE, MODEL_FOLDER + name);
    }

    /** Writes the item models, the sprites and the textures they sample into the pack. */
    public static void addAssets(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        addAnimatedTexture(builder, "gust_animated");
        TEXTURES.forEach((name, texture) -> {
            atlas.single(Identifier.parse(texture));
            builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                    modelJson(name, texture));
            builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                    itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + name,
                            name.equals("sand_shot") || name.equals("void_worm_shot")
                                    || name.equals("void_worm_shot_inner")
                                    ? VisualModels.DYE_TINTS : ""));
        });

        // The bear: one item model per part of its model and coat, all sampling that coat's sheet.
        for (var coat : BEAR_COATS.entrySet()) {
            atlas.single(Identifier.parse(coat.getValue()));
            for (var part : VisualModels.bearParts()) {
                addBearPart(builder, coat.getKey() + "_" + part,
                        VisualModels.bearPart(coat.getValue(), part), VisualModels.DYE_TINTS);
            }
        }
        atlas.single(Identifier.parse(BEAR_HONEY_TEXTURE));
        addBearPart(builder, "grizzly_bear_honey_snout",
                VisualModels.bearPart(BEAR_HONEY_TEXTURE, "snout"), "");
        // LayerFreddyEyes redraws the eyes and mouth at 0.1 alpha in fullbright while the
        // music-box flag flashes. A display item cannot blend alpha that low (cutout drops it),
        // so the sheet paints the same flash opaque, blended by hand over the Freddy coat.
        var eyesImage = image(builder,
                "assets/alexsmobs/textures/entity/grizzly_bear_freddy_eyes.png");
        var freddyImage = image(builder,
                "assets/alexsmobs/textures/entity/grizzly_bear_freddy.png");
        String eyesTexture = NAMESPACE + ":" + MODEL_FOLDER + "grizzly_bear_freddy_eyes";
        atlas.single(Identifier.parse(eyesTexture));
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER
                + "grizzly_bear_freddy_eyes.png", encode(bakeFreddyEyes(eyesImage, freddyImage)));
        for (var part : VisualModels.bearParts()) {
            addBearPart(builder, "grizzly_bear_freddy_eyes_" + part,
                    VisualModels.bearPart(eyesTexture, part), "");
        }
        addBearPart(builder, "bear_shadow",
                VisualModels.emptyModel(NAMESPACE + ":entity/grizzly_bear"), "");

        // The other mobs: one item model per part of each model and each texture variant.
        for (var asset : MOB_ASSETS) {
            // Several texture maps use Map.of, whose iteration order changes each JVM run.
            // Sort the entries so the atlas and generated files keep a stable order.
            for (var texture : new java.util.TreeMap<>(asset.textures()).entrySet()) {
                String variant = texture.getKey();
                String prefix = variant.isEmpty() ? asset.key() : asset.key() + "_" + variant;
                var loaded = loadSheet(builder, atlas, prefix, texture.getValue());
                var sheet = loaded.image();
                var size = VisualModels.mobSheetSize(asset.geometry(), sheet.getWidth(),
                        sheet.getHeight());
                String partTexture = loaded.textureId();
                var partSheet = sheet;
                if (size[0] != sheet.getWidth() || size[1] != sheet.getHeight()) {
                    // A box unwrap that runs past the sheet edge samples it again, as the mod's
                    // repeat wrapping does; tile the sheet so the item model samples the same.
                    String tiledId = NAMESPACE + ":" + MODEL_FOLDER + prefix + "_sheet";
                    atlas.single(Identifier.parse(tiledId));
                    partSheet = tiled(sheet, size[0], size[1]);
                    builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER
                            + prefix + "_sheet.png", encode(partSheet));
                    partTexture = tiledId;
                }
                for (var part : asset.geometry().parts.keySet()) {
                    String partName = part.toLowerCase(java.util.Locale.ROOT);
                    builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER
                                    + prefix + "_" + partName + ".json",
                            VisualModels.mobPart(asset.geometry(), size[0], size[1], partTexture,
                                    part, partSheet));
                    builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER
                                    + prefix + "_" + partName + ".json",
                            itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + prefix + "_" + partName,
                                    VisualModels.DYE_TINTS));
                }
            }
            for (var overlay : asset.overlays()) {
                if (overlay.texture().startsWith("alpha-steps:")) {
                    String[] steps = overlay.texture().split(":", 3);
                    int count = Integer.parseInt(steps[1]);
                    for (int step = 0; step <= count; step++) {
                        int alphaOut = (int) Math.round(step * 255.0 / count);
                        addOverlayModels(builder, atlas, asset.key(), overlay.key() + "_" + step,
                                overlay.geometry(), "alpha:" + alphaOut + ":" + steps[2]);
                    }
                } else {
                    addOverlayModels(builder, atlas, asset.key(), overlay.key(),
                            overlay.geometry(), overlay.texture());
                }
            }
        }

        for (var strip : SHIPPED) {
            var path = "assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + strip.name() + ".png";
            builder.addData(path, readResource(strip.name()));
            if (strip.frames() > 1) {
                builder.addStringData(path + ".mcmeta",
                        "{\"animation\":{\"frametime\":" + strip.frameTime() + "}}");
            }
        }

        // The mod bakes its shattered portal from the normal portal frame and one of four static
        // noise images. The client draws the normal frame and two static layers; one baked image
        // per pair gives the same look in the single quad the display can draw.
        for (int variant = 0; variant < 4; variant++) {
            for (int i = 0; i < 3; i++) {
                String name = "portal_shattered_idle_" + i + "_" + variant;
                builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + name + ".png",
                        encode(over(image(builder, PORTAL_TEXTURES + "portal_idle_" + i + ".png"),
                                image(builder, PORTAL_TEXTURES + "shattered/portal_idle_" + i
                                        + "_static_" + variant + ".png"))));
            }
            for (int i = 0; i < 10; i++) {
                String name = "portal_shattered_grow_" + i + "_" + variant;
                builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + name + ".png",
                        encode(over(image(builder, PORTAL_TEXTURES + "portal_grow_" + i + ".png"),
                                image(builder, PORTAL_TEXTURES + "shattered/portal_grow_" + i
                                        + "_static_" + variant + ".png"))));
            }
        }

        for (var rope : ROPES) {
            builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + rope.name() + ".png",
                    ropeTexture(rope.dark(), rope.light()));
        }

        // The sunbird's shine quad: the mod draws it at partial opacity, so bake that alpha into
        // the sprite the display samples.
        var shine = image(builder, "assets/alexsmobs/textures/entity/sunbird_shine.png");
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + "sunbird_shine.png",
                encode(alphaScaled(shine, 100)));

        // The farseer beam texture: four frames of the mod's static noise, tapered to a point at
        // the eye and faded out with distance, as the mod's beam shader does.
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + "farseer_beam.png",
                encode(farseerBeamStrip(builder)));
        builder.addStringData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER
                + "farseer_beam.png.mcmeta", "{\"animation\":{\"interpolate\":true}}");

        // The snowy bear: the mod draws its snow layer over the base sheet with an alpha cutout, so
        // the pack bakes the two into the one sheet the display samples.
        var snow = image(builder, "assets/alexsmobs/textures/entity/grizzly_bear_snowy.png");
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + "grizzly_bear_snowy.png",
                encode(over(image(builder, "assets/alexsmobs/textures/entity/grizzly_bear.png"),
                        snow)));
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + "grizzly_bear_freddy_snowy.png",
                encode(over(image(builder, "assets/alexsmobs/textures/entity/grizzly_bear_freddy.png"),
                        snow)));

        // The placed board: the mod's own cuboids and both of its texture layers, so it has its
        // real shape and its panel colours instead of a flat icon.
        atlas.single(Identifier.parse(BOARD_TEXTURE));
        builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + BOARD_MODEL + ".png",
                boardTexture(builder));
        builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + BOARD_MODEL + ".json",
                boardModel());
        builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + BOARD_MODEL + ".json",
                itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + BOARD_MODEL, ""));
        addArmorModels(builder, atlas);
        addUnderminerBreaking(builder, atlas);
        addTransmutationTableAssets(builder, atlas);
    }

    private static void addAnimatedTexture(ResourcePackBuilder builder, String name) {
        String path = "assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + name + ".png";
        builder.addData(path, readResource(name));
        builder.addStringData(path + ".mcmeta", "{\"animation\":{\"frametime\":1}}");
    }

    /**
     * RenderUnderminer's block-breaking overlay: ten copies of the mod's ghostly destroy stages,
     * with their semi-transparent crack pixels made opaque so the item cutout shows the crack
     * pattern over the block face.
     */
    private static void addUnderminerBreaking(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        for (int stage = 0; stage < 10; stage++) {
            var source = image(builder,
                    "assets/alexsmobs/textures/block/ghostly_pickaxe/destroy_stage_" + stage + ".png");
            var solid = new BufferedImage(source.getWidth(), source.getHeight(),
                    BufferedImage.TYPE_INT_ARGB);
            for (int y = 0; y < source.getHeight(); y++) {
                for (int x = 0; x < source.getWidth(); x++) {
                    int argb = source.getRGB(x, y);
                    int a = argb >>> 24;
                    solid.setRGB(x, y, a == 0 ? 0 : 0xFF000000 | (argb & 0xFFFFFF));
                }
            }
            String name = "underminer_break_" + stage;
            String textureId = NAMESPACE + ":" + MODEL_FOLDER + name;
            atlas.single(Identifier.parse(textureId));
            builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + name + ".png",
                    encode(solid));
            builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                    VisualModels.blockCube(textureId));
            builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                    itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + name, ""));
        }
    }

    /**
     * The transmutation table's animated parts. The block's display holder draws the base, the
     * bobbing and turning star, its pulsing glow, the portal and the six arm segments as separate
     * item displays; each part model is the mod's box with its texture offset, already in the
     * format the mob part models use so the holder can set a part matrix directly.
     */
    private static void addTransmutationTableAssets(ResourcePackBuilder builder,
                                                     AtlasAsset.Builder atlas) {
        var mainId = Identifier.parse("alexsmobs:entity/farseer/transmutation_table");
        var overlayId = Identifier.parse("alexsmobs:entity/farseer/transmutation_table_overlay");
        var glowId = Identifier.parse("alexsmobs:entity/farseer/transmutation_table_glow");
        var main = image(builder, "assets/alexsmobs/textures/" + mainId.getPath() + ".png");
        var overlay = image(builder, "assets/alexsmobs/textures/" + overlayId.getPath() + ".png");
        var glow = image(builder, "assets/alexsmobs/textures/" + glowId.getPath() + ".png");
        atlas.single(overlayId);
        atlas.single(glowId);

        var base = tableGeometry(MobGeometry.box(-7.0f, -5.0f, -7.0f, 14.0f, 5.0f, 14.0f, 0, 0));
        var baseOverlay = tableGeometry(
                MobGeometry.box(-7.0f, -5.0f, -7.0f, 14.0f, 5.0f, 14.0f, 0.01f, 0, 0, false));
        var star = tableGeometry(MobGeometry.box(-2.5f, -2.5f, -2.5f, 5.0f, 5.0f, 5.0f, 0, 20));
        var portal = tableGeometry(
                MobGeometry.box(-4.1f, -4.5f, 0.0f, 9.0f, 9.0f, 0.0f, 0.01f, 21, 20, false));
        var leftArm = tableGeometry(
                MobGeometry.box(-1.0f, -6.0f, -1.0f, 2.0f, 7.0f, 2.0f, 13, 39));
        var leftElbow = tableGeometry(
                MobGeometry.box(-3.0f, -2.0f, -1.0f, 5.0f, 2.0f, 2.0f, 0, 36));
        var leftHand = tableGeometry(
                MobGeometry.box(-1.0f, -3.0f, -1.0f, 2.0f, 6.0f, 2.0f, 31, 39),
                MobGeometry.box(-1.0f, -1.0f, -3.0f, 2.0f, 2.0f, 6.0f, 32, 30));
        var rightArm = tableGeometry(
                MobGeometry.box(-1.0f, -6.0f, -1.0f, 2.0f, 7.0f, 2.0f, 13, 39, true));
        var rightElbow = tableGeometry(
                MobGeometry.box(-2.0f, -2.0f, -1.0f, 5.0f, 2.0f, 2.0f, 0, 36, true));
        var rightHand = tableGeometry(
                MobGeometry.box(-1.0f, -3.0f, -1.0f, 2.0f, 6.0f, 2.0f, 31, 39, true),
                MobGeometry.box(-1.0f, -1.0f, -3.0f, 2.0f, 2.0f, 6.0f, 32, 30, true));

        addTablePart(builder, "table_base", base, mainId.toString(), main);
        addTablePart(builder, "table_base_overlay", baseOverlay, overlayId.toString(), overlay);
        addTablePart(builder, "table_star", star, mainId.toString(), main);
        addTablePart(builder, "table_portal", portal, overlayId.toString(), overlay);
        addTablePart(builder, "table_left_arm", leftArm, mainId.toString(), main);
        addTablePart(builder, "table_left_elbow", leftElbow, mainId.toString(), main);
        addTablePart(builder, "table_left_hand", leftHand, mainId.toString(), main);
        addTablePart(builder, "table_right_arm", rightArm, mainId.toString(), main);
        addTablePart(builder, "table_right_elbow", rightElbow, mainId.toString(), main);
        addTablePart(builder, "table_right_hand", rightHand, mainId.toString(), main);

        int[] glowAlphas = {64, 96, 128, 159, 191};
        for (int i = 0; i < glowAlphas.length; i++) {
            String name = "transmutation_table_glow_" + i;
            String textureId = NAMESPACE + ":" + MODEL_FOLDER + name;
            atlas.single(Identifier.parse(textureId));
            var scaled = alphaScaled(glow, glowAlphas[i]);
            builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER + name + ".png",
                    encode(scaled));
            addTablePart(builder, "table_star_glow_" + i, star, textureId, scaled);
        }
    }

    private static MobGeometry tableGeometry(MobGeometry.Box... boxes) {
        return new MobGeometry(64, 64, MobGeometry.map("part", List.of(boxes)));
    }

    private static void addTablePart(ResourcePackBuilder builder, String name, MobGeometry geometry,
                                     String textureId, BufferedImage sheet) {
        String model = VisualModels.mobPart(geometry, 64, 64, textureId, "part", sheet);
        builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                model);
        builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + name, ""));
    }

    private static void addOverlayModels(ResourcePackBuilder builder, AtlasAsset.Builder atlas,
                                         String assetKey, String layerKey, MobGeometry geometry,
                                         String textureSpec) {
        String layerPrefix = assetKey + "_" + layerKey;
        var loaded = loadSheet(builder, atlas, layerPrefix, textureSpec);
        var sheet = loaded.image();
        var size = VisualModels.mobSheetSize(geometry, sheet.getWidth(), sheet.getHeight());
        String partTexture = loaded.textureId();
        var partSheet = sheet;
        if (size[0] != sheet.getWidth() || size[1] != sheet.getHeight()) {
            String tiledId = NAMESPACE + ":" + MODEL_FOLDER + layerPrefix + "_sheet";
            atlas.single(Identifier.parse(tiledId));
            partSheet = tiled(sheet, size[0], size[1]);
            builder.addData("assets/" + NAMESPACE + "/textures/" + MODEL_FOLDER
                    + layerPrefix + "_sheet.png", encode(partSheet));
            partTexture = tiledId;
        }
        for (var part : geometry.parts.keySet()) {
            String partName = part.toLowerCase(java.util.Locale.ROOT);
            builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER
                            + layerPrefix + "_" + partName + ".json",
                    VisualModels.mobOverlayPart(geometry, size[0], size[1], partTexture, part,
                            partSheet));
            builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER
                            + layerPrefix + "_" + partName + ".json",
                    itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + layerPrefix + "_" + partName,
                            VisualModels.DYE_TINTS));
        }
    }

    /** The item model for one visual, from the mod's geometry. */
    private static String modelJson(String name, String texture) {
        if (name.startsWith("portal_")) {
            return flatModel(texture);
        }
        if (SPRITES.contains(name)) {
            return spriteModel(texture);
        }
        if (name.startsWith("farseer_portal_")) {
            return VisualModels.farseerPortal(texture);
        }
        return switch (name) {
            case "mosquito_spit" -> VisualModels.llamaSpit(texture, false);
            case "sand_shot" -> VisualModels.sandShot(texture);
            case "hemolymph" -> VisualModels.hemolymph(texture);
            case "squid_grapple" -> VisualModels.squidGrapple(texture);
            case "tendon_claw" -> VisualModels.tendonClaw(texture);
            case "vine_rope", "tentacle_rope", "tendon_rope", "lead_rope" -> VisualModels.rope(texture);
            case "enderiophage_rocket", "gust" -> spriteModel(texture);
            case "void_worm_shot" -> VisualModels.mobPart(VoidWormPartVisuals.SHOT_GEOMETRY,
                    texture, "shot", null);
            case "void_worm_shot_inner" -> VisualModels.mobPart(
                    VoidWormPartVisuals.SHOT_INNER_GEOMETRY, texture, "shot", null);
            case "mungus_beam" -> VisualModels.mungusBeam(texture);
            case "guardian_beam" -> VisualModels.guardianBeam(texture);
            case "farseer_beam" -> VisualModels.farseerBeam(texture);
            default -> throw new IllegalStateException("No model for visual " + name);
        };
    }

    /** Names of the generated humanoid armour models, filled when the pack is built. */
    private static final java.util.Set<String> ARMOR_MODELS =
            java.util.concurrent.ConcurrentHashMap.newKeySet();

    /** The item model id for the armour on this stack in this slot, or null when none was built. */
    static @Nullable Identifier armorModelId(ItemStack stack, EquipmentSlot slot) {
        var equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null || equippable.slot() != slot || equippable.assetId().isEmpty()) {
            return null;
        }
        String name = armorModelName(slot, equippable.assetId().get().identifier());
        if (!ARMOR_MODELS.contains(name)) {
            return null;
        }
        return Identifier.parse(NAMESPACE + ":" + MODEL_FOLDER + name);
    }

    private static String armorModelName(EquipmentSlot slot, Identifier asset) {
        return "armor_" + slot.getName() + "_" + asset.getNamespace() + "_"
                + asset.getPath().replaceAll("[^a-z0-9_]", "_");
    }

    /** The item model id for the arm pass of a chest armour on this stack, or null. */
    static @Nullable Identifier armorArmModelId(ItemStack stack, boolean left) {
        var equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null || equippable.slot() != EquipmentSlot.CHEST
                || equippable.assetId().isEmpty()) {
            return null;
        }
        String name = armorArmModelName(left, equippable.assetId().get().identifier());
        if (!ARMOR_MODELS.contains(name)) {
            return null;
        }
        return Identifier.parse(NAMESPACE + ":" + MODEL_FOLDER + name);
    }

    private static String armorArmModelName(boolean left, Identifier asset) {
        return "armor_arm_" + (left ? "left" : "right") + "_" + asset.getNamespace() + "_"
                + asset.getPath().replaceAll("[^a-z0-9_]", "_");
    }

    /**
     * Builds a humanoid armour item model for every equipment asset that has a humanoid layer
     * and is worn on the head or chest by some item. The models let the mimicube helmet and the
     * kangaroo armour use the same humanoid mesh and equipment layers as the mod, instead of the
     * flat inventory icon.
     */
    private static void addArmorModels(ResourcePackBuilder builder, AtlasAsset.Builder atlas) {
        var assets = new java.util.LinkedHashMap<Identifier, List<ArmorLayer>>();
        // Vanilla humanoid assets are not pack resources at this point, so list them here.
        assets.put(Identifier.parse("minecraft:leather"), List.of(
                new ArmorLayer("minecraft:entity/equipment/humanoid/leather", true),
                new ArmorLayer("minecraft:entity/equipment/humanoid/leather_overlay", false)));
        for (var name : List.of("chainmail", "copper", "diamond", "gold", "iron", "netherite",
                "turtle_scute")) {
            assets.put(Identifier.parse("minecraft:" + name), List.of(new ArmorLayer(
                    "minecraft:entity/equipment/humanoid/" + name, false)));
        }
        // Equipment definitions with a humanoid layer, including the mod's own. These models let
        // the mimicube helmet and kangaroo armour wear mod and vanilla pieces; WornArmorModels
        // later replaces the player-facing layers with transparent overrides where needed.
        var paths = new java.util.ArrayList<String>();
        builder.forEachResource((name, resource) -> {
            var matcher = java.util.regex.Pattern.compile("^/?assets/([^/]+)/equipment/([^/]+)\\.json$")
                    .matcher(name);
            if (matcher.matches() && !"minecraft".equals(matcher.group(1))) {
                paths.add(name);
            }
        });
        // forEachResource order is not fixed, so sort the equipment paths before building models.
        java.util.Collections.sort(paths);
        for (var path : paths) {
            var matcher = java.util.regex.Pattern.compile("^/?assets/([^/]+)/equipment/([^/]+)\\.json$")
                    .matcher(path);
            if (!matcher.matches()) {
                continue;
            }
            var asset = Identifier.fromNamespaceAndPath(matcher.group(1), matcher.group(2));
            var layers = armorLayers(builder, path);
            if (!layers.isEmpty()) {
                assets.put(asset, layers);
            }
        }
        for (var entry : assets.entrySet()) {
            var asset = entry.getKey();
            var layers = entry.getValue();
            var sprites = new ArrayList<String>();
            var tinted = new ArrayList<Boolean>();
            boolean anyTinted = false;
            for (var layer : layers) {
                atlas.single(Identifier.parse(layer.sprite()));
                sprites.add(layer.sprite());
                tinted.add(layer.tinted());
                anyTinted |= layer.tinted();
            }
            for (var slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST)) {
                String name = armorModelName(slot, asset);
                String modelId = NAMESPACE + ":" + MODEL_FOLDER + name;
                builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                        VisualModels.armorModel(slot.getName(), sprites, tinted));
                builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                        itemDefinition(modelId, anyTinted
                                ? ",\"tints\":[{\"type\":\"minecraft:dye\",\"default\":-6265536}]"
                                : ""));
                ARMOR_MODELS.add(name);
            }
            for (boolean left : new boolean[]{false, true}) {
                String name = armorArmModelName(left, asset);
                String modelId = NAMESPACE + ":" + MODEL_FOLDER + name;
                builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                        VisualModels.armorArmModel(left, sprites, tinted));
                builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                        itemDefinition(modelId, anyTinted
                                ? ",\"tints\":[{\"type\":\"minecraft:dye\",\"default\":-6265536}]"
                                : ""));
                ARMOR_MODELS.add(name);
            }
        }
    }

    private record ArmorLayer(String sprite, boolean tinted) {
    }

    private static List<ArmorLayer> armorLayers(ResourcePackBuilder builder, String path) {
        byte[] data = builder.getData(path);
        var result = new ArrayList<ArmorLayer>();
        if (data == null) {
            return result;
        }
        try {
            var root = JsonParser.parseString(new String(data, java.nio.charset.StandardCharsets.UTF_8))
                    .getAsJsonObject();
            var layers = root.getAsJsonObject("layers");
            if (layers == null || !layers.has("humanoid")) {
                return result;
            }
            for (var element : layers.getAsJsonArray("humanoid")) {
                var object = element.getAsJsonObject();
                var texture = Identifier.parse(object.get("texture").getAsString());
                String sprite = texture.getNamespace() + ":entity/equipment/humanoid/"
                        + texture.getPath();
                result.add(new ArmorLayer(sprite, object.has("dyeable")));
            }
        } catch (RuntimeException e) {
            return result;
        }
        return result;
    }

    private static void addBearPart(ResourcePackBuilder builder, String name, String model,
                                    String extra) {
        builder.addStringData("assets/" + NAMESPACE + "/models/" + MODEL_FOLDER + name + ".json",
                model);
        builder.addStringData("assets/" + NAMESPACE + "/items/" + MODEL_FOLDER + name + ".json",
                itemDefinition(NAMESPACE + ":" + MODEL_FOLDER + name, extra));
    }

    /**
     * A two-tone woven band: 24 alternating bands along the rope, matching the 24 segments the
     * mod colours along its own ribbon. The strip's UVs cover the whole sheet, so the texture's
     * height is up to the band count rather than a square.
     */
    private static byte[] ropeTexture(int dark, int light) {
        int width = 16;
        int bands = 24;
        int bandHeight = 2;
        int height = bands * bandHeight;
        var image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < height; y++) {
            int color = 0xFF000000 | ((y / bandHeight) % 2 == 0 ? light : dark);
            for (int x = 0; x < width; x++) {
                image.setRGB(x, y, color);
            }
        }
        // The outermost columns are left transparent so the band gets a soft edge instead of
        // reading as a square ribbon.
        for (int y = 0; y < height; y++) {
            image.setRGB(0, y, 0);
            image.setRGB(width - 1, y, 0);
        }
        return encode(image);
    }

    /**
     * RenderVoidPortal's frame choice: growing while the portal opens and closes, otherwise one of
     * three idle frames, with the static noise variant picked every two ticks.
     */
    private static String voidPortalModel(Entity entity) {
        if (!(entity instanceof EntityVoidPortal portal)) {
            return null;
        }
        int variant = Math.floorMod(portal.tickCount / 2, 4);
        if (portal.getLifespan() < 20) {
            int frame = Mth.clamp((int) ((portal.getLifespan() * 0.5f) % 10), 0, 9);
            return portal.isShattered()
                    ? "portal_shattered_grow_" + frame + "_" + variant
                    : "portal_grow_" + frame;
        }
        if (portal.tickCount < 20) {
            int frame = Mth.clamp((int) ((portal.tickCount * 0.5f) % 10), 0, 9);
            return portal.isShattered()
                    ? "portal_shattered_grow_" + frame + "_" + variant
                    : "portal_grow_" + frame;
        }
        int age = portal.tickCount % 9;
        int idle = age < 3 ? 0 : age < 6 ? 1 : 2;
        return portal.isShattered()
                ? "portal_shattered_idle_" + idle + "_" + variant
                : "portal_idle_" + idle;
    }

    /**
     * The board as the mod renders it: the tinted overlay layer, with the base layer over it. The
     * tint is the mod's default panel colour; a board dyed another colour keeps the default.
     */
    private static byte[] boardTexture(ResourcePackBuilder builder) {
        var base = image(builder, "assets/alexsmobs/textures/entity/straddleboard.png");
        var overlay = image(builder, "assets/alexsmobs/textures/entity/straddleboard_overlay.png");
        var tint = 0xADC3D7;
        int tintR = tint >> 16 & 0xFF;
        int tintG = tint >> 8 & 0xFF;
        int tintB = tint & 0xFF;

        var result = new BufferedImage(base.getWidth(), base.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < base.getHeight(); y++) {
            for (int x = 0; x < base.getWidth(); x++) {
                int top = base.getRGB(x, y);
                int under = overlay.getRGB(x, y);
                int out;
                if (alpha(top) > 26) {
                    out = top;
                } else if (alpha(under) > 26) {
                    int rgb = ((under >> 16 & 0xFF) * tintR / 255) << 16
                            | ((under >> 8 & 0xFF) * tintG / 255) << 8
                            | ((under & 0xFF) * tintB / 255);
                    out = 0xFF000000 | rgb;
                } else {
                    out = 0;
                }
                result.setRGB(x, y, out);
            }
        }
        return encode(result);
    }

    /** Draws the top image over the bottom one, as the mod's two translucent portal layers are. */
    private static BufferedImage over(BufferedImage bottom, BufferedImage top) {
        var result = new BufferedImage(bottom.getWidth(), bottom.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < bottom.getHeight(); y++) {
            for (int x = 0; x < bottom.getWidth(); x++) {
                int under = bottom.getRGB(x, y);
                int over = top.getRGB(x, y);
                int overAlpha = alpha(over);
                int underAlpha = alpha(under);
                int outAlpha = overAlpha + underAlpha * (255 - overAlpha) / 255;
                if (outAlpha == 0) {
                    result.setRGB(x, y, 0);
                    continue;
                }
                int outR = channel(over, 16) * overAlpha / 255 + channel(under, 16) * underAlpha * (255 - overAlpha) / 255 / 255;
                int outG = channel(over, 8) * overAlpha / 255 + channel(under, 8) * underAlpha * (255 - overAlpha) / 255 / 255;
                int outB = channel(over, 0) * overAlpha / 255 + channel(under, 0) * underAlpha * (255 - overAlpha) / 255 / 255;
                result.setRGB(x, y, outAlpha << 24 | outR << 16 | outG << 8 | outB);
            }
        }
        return result;
    }

    private static int alpha(int argb) {
        return argb >>> 24;
    }

    private static int channel(int argb, int shift) {
        return argb >> shift & 0xFF;
    }

    private static BufferedImage image(ResourcePackBuilder builder, String path) {
        var data = builder.getData(path);
        if (data == null) {
            throw new IllegalStateException("Missing " + path + " in the generated resource pack");
        }
        try {
            var image = ImageIO.read(new ByteArrayInputStream(data));
            if (image == null) {
                throw new IllegalStateException("Unreadable image " + path);
            }
            return image;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Repeats an image to fill a larger sheet, matching a model's wrap-around sampling. */
    private static BufferedImage tiled(BufferedImage image, int width, int height) {
        var result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                result.setRGB(x, y, image.getRGB(x % image.getWidth(), y % image.getHeight()));
            }
        }
        return result;
    }

    /**
     * Bakes the Freddy eyes sheet into an opaque overlay: where the eyes sheet has pixels, the
     * result is the Freddy coat blended toward the eyes colour at the 0.1 the mod's render layer
     * uses; everywhere else remains transparent.
     */
    private static BufferedImage bakeFreddyEyes(BufferedImage eyes, BufferedImage coat) {
        var out = new BufferedImage(eyes.getWidth(), eyes.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < eyes.getHeight(); y++) {
            for (int x = 0; x < eyes.getWidth(); x++) {
                int eye = eyes.getRGB(x, y);
                int eyeAlpha = (eye >>> 24) & 0xFF;
                if (eyeAlpha == 0) {
                    continue;
                }
                int base = x < coat.getWidth() && y < coat.getHeight()
                        ? coat.getRGB(x, y) : 0xFF000000;
                double a = 0.1 * (eyeAlpha / 255.0);
                int r = (int) Math.round(((base >> 16) & 0xFF) * (1.0 - a) + ((eye >> 16) & 0xFF) * a);
                int g = (int) Math.round(((base >> 8) & 0xFF) * (1.0 - a) + ((eye >> 8) & 0xFF) * a);
                int b = (int) Math.round((base & 0xFF) * (1.0 - a) + (eye & 0xFF) * a);
                out.setRGB(x, y, 0xFF000000 | (r << 16) | (g << 8) | b);
            }
        }
        return out;
    }

    private static BufferedImage alphaScaled(BufferedImage image, int alphaOutOf255) {
        var result = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int argb = image.getRGB(x, y);
                int a = (argb >>> 24) * alphaOutOf255 / 255;
                result.setRGB(x, y, a << 24 | (argb & 0xFFFFFF));
            }
        }
        return result;
    }

    /** Four animated frames of the farseer beam: static noise inside a triangle that fades out. */
    private static BufferedImage farseerBeamStrip(ResourcePackBuilder builder) {
        var noise = image(builder, "assets/alexsmobs/textures/static.png");
        int size = 64;
        int frames = 4;
        var strip = new BufferedImage(size, size * frames, BufferedImage.TYPE_INT_ARGB);
        for (int frame = 0; frame < frames; frame++) {
            for (int y = 0; y < size; y++) {
                // Row 0 is the far end (texture top maps to max Y); row 63 is the origin.
                float along = y / (float) (size - 1);
                float halfWidth = (size / 2.0f) * (1.0f - along);
                for (int x = 0; x < size; x++) {
                    float dx = Math.abs(x - (size - 1) / 2.0f);
                    if (dx > halfWidth) {
                        continue;
                    }
                    int sx = (x + frame * 11) % noise.getWidth();
                    int sy = (y * 3 + frame * 47) % noise.getHeight();
                    int value = noise.getRGB(sx, sy) & 0xFF;
                    int alpha = Math.round(along * 255.0f);
                    strip.setRGB(x, frame * size + y,
                            alpha << 24 | value << 16 | value << 8 | value);
                }
            }
        }
        return strip;
    }

    private static byte[] encode(BufferedImage image) {
        try (var out = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", out);
            return out.toByteArray();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String itemDefinition(String model, String extra) {
        return "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"" + model + "\"" + extra + "}}";
    }

    /**
     * The point item models are measured from.
     *
     * <p>A vanilla item model is authored in block space {@code 0..16} and every item display
     * transform ends with a half-block shift, {@code translate(-0.5, -0.5, -0.5)}, so an element at
     * {@code 8} is the point that lands on the display's own origin. Elements written around
     * {@code 0} are therefore drawn half a block low and off to the sides, which is exactly how a
     * sprite, the portal and the board were sitting. Every coordinate below is the model point plus
     * {@code 8}, as {@code PolyModelInstance} does for the worn armor.
     */
    private static final float ITEM_CENTER = 8.0f;

    /**
     * A quad one block across, centered on the display: the sprite's middle lands on the entity.
     * Both faces are emitted so the sprite is visible from either side.
     */
    private static String spriteModel(String texture) {
        return "{\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[{\"from\":[0,0,8],\"to\":[16,16,8],\"faces\":{\""
                + "north\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"},"
                + "\"south\":{\"uv\":[0,0,16,16],\"texture\":\"#tex\"}}}]}";
    }

    /**
     * A quad lying in the horizontal plane and facing up, one block across and centered on the
     * display, so a quarter turn onto any face is a rotation of a flat square rather than of a
     * wall. Both faces are emitted so the portal is visible from either side, as the mod draws it
     * without culling.
     */
    private static String flatModel(String texture) {
        // The mod draws a 3x3-block quad on the top-left 48x48 of its 64x64 sheet. The display is
        // scaled by 4, so a 12-unit element gives 3 blocks and UV 12 gives 48 pixels. The lower face
        // is turned over so both sides show the portal the same way round.
        return "{\"textures\":{\"particle\":\"" + texture + "\",\"tex\":\"" + texture + "\"},"
                + "\"elements\":[{\"from\":[2,8,2],\"to\":[14,8,14],\"faces\":{\""
                + "up\":{\"uv\":[0,0,12,12],\"texture\":\"#tex\"},\""
                + "down\":{\"uv\":[0,12,12,0],\"texture\":\"#tex\"}}}]}";
    }

    /**
     * The straddleboard as an item model, read from the mod's {@code ModelStraddleboard}.
     *
     * <p>The mod renders the model with a half turn around Y and then a half turn around X, and
     * lifts it by a block and a half, which together put the model's X and Z straight into world
     * axes while its Y is flipped. Item displays add one more half turn around Y of their own, so
     * the boxes below are converted with both turns taken out: X is mirrored, Y is measured down
     * from the model's root at 24, and Z is kept as the mod writes it. That leaves the nose pointing
     * along the board's own facing. The boxes are the ridden positions: the mod draws a placed board
     * a quarter block higher, which {@link BoardVisuals} applies as an entity offset.
     *
     * <p>Every coordinate has to stay inside the model bounds of -16 to 32, and the board is 34
     * pixels long, so the nose cannot be drawn where the mod's own model puts it. All boxes are
     * moved two pixels towards the back instead, which keeps the board's shape and leaves it a
     * tenth of a block off its own origin. The item model's own centre, {@link #ITEM_CENTER}, is
     * added to every box so the board's root, not its corner, sits on the entity.
     */
    private static String boardModel() {
        var elements = new ArrayList<String>();
        // body: addBox(-6, -2, -10, 12, 2, 26) at texOffs(0, 0)
        elements.add(boardBox(-6, 0, -8, 6, 2, 18, 0, 0));
        // front: addBox(-5, -2, -8, 10, 2, 8) at texOffs(48, 40), offset to z -10
        elements.add(boardBox(-5, 0, -16, 5, 2, -8, 48, 40));
        // spikes: addBox(-4, -5.5, -3.5, 8, 11, 7) at texOffs(25, 29), offset to z 13.5
        elements.add(boardBox(-4, -4, 12, 4, 7, 19, 25, 29));
        // spikes_front: addBox(-2, -2, -2.5, 4, 4, 5) at texOffs(0, 0) on the tilted front part
        elements.add(boardBox(-2, 2, -14, 2, 6, -9, 0, 0));
        // hair_left and hair_right: zero-width flaps splayed off the sides, at 50 degrees. A model
        // element cannot be zero thick, so they are one pixel thick and lean at the nearest angle
        // vanilla allows.
        elements.add(hair(6, -45));
        elements.add(hair(-6, 45));

        return "{\"texture_size\":[128,128],"
                + "\"textures\":{\"particle\":\"" + BOARD_TEXTURE + "\",\"board\":\"" + BOARD_TEXTURE + "\"},"
                + "\"elements\":[" + String.join(",", elements) + "]}";
    }

    /**
     * One hair flap: the mod's 0x10x24 box at {@code x}, rotated about its attachment point. The
     * visible sides are the 24x10 strips at texture offset (0, 29); the ends are left out because
     * they are a pixel wide.
     */
    private static String hair(int x, int angle) {
        // Only the east strip of the zero-width box's unwrap is painted; the mod draws the box
        // with culling off, so the same strip is the fin's other side too (mirrored on the back).
        String faces = "\"west\":{\"uv\":[" + 48 / 8.0f + "," + 53 / 8.0f + "," + 24 / 8.0f + "," + 63 / 8.0f + "],\"texture\":\"#board\"},"
                + "\"east\":{\"uv\":[" + 24 / 8.0f + "," + 53 / 8.0f + "," + 48 / 8.0f + "," + 63 / 8.0f + "],\"texture\":\"#board\"}";
        float cx = x + ITEM_CENTER;
        return "{\"from\":[" + (cx - 0.5f) + "," + (2 + ITEM_CENTER) + "," + ITEM_CENTER + "],"
                + "\"to\":[" + (cx + 0.5f) + "," + (12 + ITEM_CENTER) + "," + (24 + ITEM_CENTER) + "],"
                + "\"faces\":{" + faces + "},"
                + "\"rotation\":{\"origin\":[" + cx + "," + (2 + ITEM_CENTER) + "," + (2 + ITEM_CENTER) + "],"
                + "\"axis\":\"z\",\"angle\":" + angle + ",\"rescale\":false}}";
    }

    /**
     * One box of the board with the vanilla cube unwrap, in 128x128 texture pixels. Item model UVs
     * are in sixteenths of the texture, so every pixel is divided by eight.
     */
    private static String boardBox(float x1, float y1, float z1, float x2, float y2, float z2, int u, int v) {
        int w = Math.round(x2 - x1);
        int h = Math.round(y2 - y1);
        int d = Math.round(z2 - z1);
        var faces = String.join(",",
                face("up", u + d, v, w, d),
                face("down", u + d + w, v, w, d),
                face("west", u, v + d, d, h),
                face("north", u + d, v + d, w, h),
                face("east", u + d + w, v + d, d, h),
                face("south", u + d + w + d, v + d, w, h));
        return "{\"from\":[" + (x1 + ITEM_CENTER) + "," + (y1 + ITEM_CENTER) + "," + (z1 + ITEM_CENTER) + "],\"to\":["
                + (x2 + ITEM_CENTER) + "," + (y2 + ITEM_CENTER) + "," + (z2 + ITEM_CENTER) + "],\"faces\":{"
                + faces + "}}";
    }

    private static String face(String name, int u, int v, int width, int height) {
        return "\"" + name + "\":{\"uv\":[" + u / 8.0f + "," + v / 8.0f + ","
                + (u + width) / 8.0f + "," + (v + height) / 8.0f + "],\"texture\":\"#board\"}";
    }

    private static byte[] readResource(String name) {
        try (var stream = EntityVisuals.class.getResourceAsStream("/alexsmobs-patch/visual/" + name + ".png")) {
            if (stream == null) {
                throw new IllegalStateException("Missing visual texture " + name + " on the classpath");
            }
            return stream.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Function<Entity, String> constant(String model) {
        return entity -> model;
    }

    /** The hand position the mod starts its rope from. */
    private static @Nullable Vec3 ownerHand(Entity entity) {
        var owner = entity instanceof EntitySquidGrapple grapple ? grapple.getOwner()
                : entity instanceof com.github.alexthe666.alexsmobs.entity.EntityVineLasso lasso ? lasso.getOwner()
                : null;
        return owner instanceof LivingEntity living ? living.getRopeHoldPosition(1.0f) : null;
    }

    /** The tendon before this segment, which the mod draws the neck back to. */
    static @Nullable Vec3 tendonStart(Entity entity) {
        if (!(entity instanceof EntityTendonSegment segment)) {
            return null;
        }
        var from = segment.getFromEntity();
        if (from == null) {
            return null;
        }
        if (from instanceof net.minecraft.world.entity.player.Player player && segment.isCreator(player)) {
            // The mod's first segment starts at a point beside the thrower's body: shoulder height,
            // 0.35 to the main-arm side and 0.2 forward, set by the body rotation.
            float rot = player.yBodyRot * net.minecraft.util.Mth.DEG_TO_RAD;
            double sin = Math.sin(rot);
            double cos = Math.cos(rot);
            double side = player.getMainArm() == net.minecraft.world.entity.HumanoidArm.RIGHT ? 0.35 : -0.35;
            double eye = player.getEyeHeight();
            double x = player.getX() - cos * side - sin * 0.2;
            double y = player.getY() + eye - 1.0
                    + ((player.isCrouching() ? -0.1875f : 0.0f) - eye * 0.3f);
            double z = player.getZ() - sin * side + cos * 0.2;
            return new Vec3(x, y, z);
        }
        // Later segments hang from the segment before them exactly.
        return from.getPosition(1.0f);
    }

    static @Nullable String modelName(Visual visual, Entity entity) {
        return visual.model().apply(entity);
    }
}
