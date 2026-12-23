package eu.pb4.alexsmobspatch.impl.entity;

import com.github.alexthe666.alexsmobs.entity.EntityLeafcutterAnt;
import eu.pb4.factorytools.api.virtualentity.emuvanilla.EntityValueExtraction;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4fStack;

import java.util.List;
import java.util.Map;

/**
 * Draws the leafcutter ant with its worker and queen models, its angry sheets, the tinted leaf
 * sheet and its wall and ceiling attachment transform; see {@link MobVisuals}.
 */
final class LeafcutterAntVisuals extends MobVisuals<EntityLeafcutterAnt, MobModel<EntityLeafcutterAnt>> {
    static final Map<String, String> TEXTURES = Map.of(
            "", "alexsmobs:entity/leafcutter_ant",
            "angry", "alexsmobs:entity/leafcutter_ant_angry");
    static final Map<String, String> QUEEN_TEXTURES = Map.of(
            "", "alexsmobs:entity/leafcutter_ant_queen",
            "angry", "alexsmobs:entity/leafcutter_ant_queen_angry");
    static final List<Overlay> LEAF_OVERLAYS = List.of(
            new Overlay("leaf0", LeafcutterAntModel.GEOMETRY, false),
            new Overlay("leaf1", LeafcutterAntModel.GEOMETRY, false),
            new Overlay("leaf2", LeafcutterAntModel.GEOMETRY, false));

    /** The default foliage tint the mod samples for an unharvested jungle leaf. */
    private static final int JUNGLE_LEAF_COLOR = FoliageColor.FOLIAGE_DEFAULT;

    private final LeafcutterAntModel ant;
    private final LeafcutterAntQueenModel queen;
    private boolean activeQueen;

    LeafcutterAntVisuals(EntityLeafcutterAnt entity) {
        this(entity, new LeafcutterAntModel(), new LeafcutterAntQueenModel());
    }

    private LeafcutterAntVisuals(EntityLeafcutterAnt entity, LeafcutterAntModel ant,
                                 LeafcutterAntQueenModel queen) {
        super(entity, entity.isQueen() ? queen : ant,
                entity.isQueen() ? LeafcutterAntQueenModel.GEOMETRY : LeafcutterAntModel.GEOMETRY,
                entity.isQueen() ? QUEEN_TEXTURES : TEXTURES,
                entity.isQueen() ? "leafcutter_ant_queen" : "leafcutter_ant",
                1.0f, 0.5f, 1.5f, 0.125f, 0.25f,
                entity.isQueen() ? List.of() : LEAF_OVERLAYS);
        this.ant = ant;
        this.queen = queen;
        this.activeQueen = entity.isQueen();
    }

    @Override
    protected void setupAnim(MobModel<EntityLeafcutterAnt> model, EntityLeafcutterAnt entity,
                             float limbSwing, float limbSwingAmount, float ageInTicks,
                             float netHeadYaw, float headPitch) {
        model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    protected void updateModel(EntityLeafcutterAnt entity) {
        boolean isQueen = entity.isQueen();
        if (isQueen == this.activeQueen) {
            return;
        }
        this.activeQueen = isQueen;
        if (isQueen) {
            switchModel(this.queen, "leafcutter_ant_queen", LeafcutterAntQueenModel.GEOMETRY,
                    QUEEN_TEXTURES, List.of());
        } else {
            switchModel(this.ant, "leafcutter_ant", LeafcutterAntModel.GEOMETRY, TEXTURES,
                    LEAF_OVERLAYS);
        }
    }

    @Override
    protected String variantOf(EntityLeafcutterAnt entity) {
        return entity.getRemainingPersistentAngerTime() > 0 ? "angry" : "";
    }

    @Override
    protected boolean overlayVisible(String key, EntityLeafcutterAnt entity) {
        if (!key.startsWith("leaf")) {
            return false;
        }
        return !entity.isQueen() && entity.hasLeaf()
                && entity.getId() % 3 == key.charAt(4) - '0';
    }

    @Override
    protected int overlayColor(String key, EntityLeafcutterAnt entity) {
        if (!key.startsWith("leaf")) {
            return -1;
        }
        // LayerLeafcutterAntLeaf tints the leaf by the harvested block state, or by the default
        // jungle leaves colour when the ant has no harvested block yet. The client tint source
        // tree is not available on the server, so reproduce its constants and fall back to the
        // block's map colour for untinted blocks.
        var pos = entity.getHarvestedPos();
        BlockState state = pos != null ? entity.getHarvestedState() : null;
        if (state == null) {
            return JUNGLE_LEAF_COLOR;
        }
        var block = state.getBlock();
        if (block == Blocks.SPRUCE_LEAVES) {
            return FoliageColor.FOLIAGE_EVERGREEN;
        }
        if (block == Blocks.BIRCH_LEAVES) {
            return FoliageColor.FOLIAGE_BIRCH;
        }
        if (block == Blocks.JUNGLE_LEAVES || block == Blocks.OAK_LEAVES
                || block == Blocks.ACACIA_LEAVES || block == Blocks.DARK_OAK_LEAVES
                || block == Blocks.MANGROVE_LEAVES || block == Blocks.VINE) {
            return FoliageColor.FOLIAGE_DEFAULT;
        }
        if (block == Blocks.GRASS_BLOCK || block == Blocks.SHORT_GRASS
                || block == Blocks.TALL_GRASS || block == Blocks.FERN
                || block == Blocks.LARGE_FERN) {
            return GrassColor.getDefaultColor();
        }
        var mapColor = state.getMapColor(entity.level(), pos);
        return mapColor == null ? 0xFFFFFF : mapColor.col & 0xFFFFFF;
    }

    @Override
    protected void applyBabyPose(MobModel<EntityLeafcutterAnt> model) {
        var head = headPart(model);
        if (head != null) {
            head.setScale(1.5f, 1.5f, 1.5f);
            head.setShouldScaleChildren(true);
        }
    }

    @Override
    protected void clearBabyPose(MobModel<EntityLeafcutterAnt> model) {
        var head = headPart(model);
        if (head != null) {
            head.setScale(1.0f, 1.0f, 1.0f);
            head.setShouldScaleChildren(false);
        }
    }

    private static MobModel.Part headPart(MobModel<EntityLeafcutterAnt> model) {
        if (model instanceof LeafcutterAntModel worker) {
            return worker.head;
        }
        if (model instanceof LeafcutterAntQueenModel queenModel) {
            return queenModel.head;
        }
        return null;
    }

    /** {@code RenderLeafcutterAnt.setupRotations}: the mod replaces the whole living rotation. */
    @Override
    protected void applyEntityTransform(Matrix4fStack stack) {
        stack.scale(this.entity.getScale());
        this.setupRotations(this.entity, stack, EntityValueExtraction.getBodyYaw(this.entity),
                1.0f);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(this.scaleOf(this.entity));
        stack.translate(0.0f, -1.501f, 0.0f);
    }

    private void setupRotations(EntityLeafcutterAnt entity, Matrix4fStack stack,
                                float rotationYaw, float partialTicks) {
        if (entity.isFullyFrozen()) {
            rotationYaw += (float) (Math.cos(entity.tickCount * 3.25) * Math.PI * 0.4f);
        }
        float trans = entity.isBaby() ? 0.25f : 0.5f;
        if (entity.getPose() != Pose.SLEEPING) {
            float progresso = 1.0f - entity.attachChangeProgress;
            Direction facing = entity.getAttachmentFacing();
            if (facing == Direction.DOWN) {
                stack.rotateY((float) Math.toRadians(180.0f - rotationYaw));
                stack.translate(0.0f, trans, 0.0f);
                if (entity.yo < entity.getY()) {
                    stack.rotateX((float) Math.toRadians(90.0f * (1.0f - progresso)));
                } else {
                    stack.rotateX((float) Math.toRadians(-90.0f * (1.0f - progresso)));
                }
                stack.translate(0.0f, -trans, 0.0f);
            } else if (facing == Direction.UP) {
                stack.rotateY((float) Math.toRadians(180.0f - rotationYaw));
                stack.rotateX((float) Math.toRadians(180.0f));
                stack.rotateY((float) Math.toRadians(180.0f));
                stack.translate(0.0f, -trans, 0.0f);
            } else {
                stack.translate(0.0f, trans, 0.0f);
                switch (facing) {
                    case NORTH -> stack.rotateX((float) Math.toRadians(90.0f * progresso));
                    case SOUTH -> {
                        stack.rotateY((float) Math.toRadians(180.0f));
                        stack.rotateX((float) Math.toRadians(90.0f * progresso));
                    }
                    case WEST -> {
                        stack.rotateX((float) Math.toRadians(90.0f));
                        stack.rotateY((float) Math.toRadians(90.0f - 90.0f * progresso));
                        stack.rotateZ((float) Math.toRadians(-90.0f));
                    }
                    case EAST -> {
                        stack.rotateX((float) Math.toRadians(90.0f));
                        stack.rotateY((float) Math.toRadians(90.0f * progresso - 90.0f));
                        stack.rotateZ((float) Math.toRadians(90.0f));
                    }
                    default -> {
                    }
                }
                if (entity.getDeltaMovement().y <= -0.001) {
                    stack.rotateY((float) Math.toRadians(-180.0f));
                }
                stack.translate(0.0f, -trans, 0.0f);
            }
        }
        if (entity.deathTime > 0) {
            float f = (entity.deathTime + partialTicks - 1.0f) / 20.0f * 1.6f;
            f = Mth.sqrt(f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            stack.rotateZ((float) Math.toRadians(f * 90.0f));
        } else if (entity.isAutoSpinAttack()) {
            stack.rotateX((float) Math.toRadians(-90.0f - entity.getXRot()));
            stack.rotateY((float) Math.toRadians((entity.tickCount + partialTicks) * -75.0f));
        } else if (entity.getPose() == Pose.SLEEPING) {
            // No rotation while sleeping, as the mod's renderer does.
        } else if (entity.hasCustomName()) {
            String name = ChatFormatting.stripFormatting(entity.getName().getString());
            if ("Dinnerbone".equals(name) || "Grumm".equals(name)) {
                stack.translate(0.0f, entity.getBbHeight() + 0.1f, 0.0f);
                stack.rotateZ((float) Math.toRadians(180.0f));
            }
        }
    }
}
