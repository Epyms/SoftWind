package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.tags.SwTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, providerCompletableFuture, SoftWind.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(SwBlocks.ANDESITE_ORE.get())
                .add(SwBlocks.DIORITE_ORE.get())
                .add(SwBlocks.GRANITE_ORE.get())
                .add(SwBlocks.ENDER_LENS.get())
                .add(SwBlocks.GOLDEN_BARS.get())
                .add(SwBlocks.LAPIS_BRICKS.get())
                .add(SwBlocks.LAPIS_BRICKS_STAIRS.get())
                .add(SwBlocks.LAPIS_BRICKS_SLAB.get())
                .add(SwBlocks.LAPIS_BRICKS_WALL.get())
                .add(SwBlocks.STONE_BRICK_LAMP.get())
                .add(SwBlocks.SULFUR.get())
                .add(SwBlocks.POTENT_SULFUR.get())
                .add(SwBlocks.OBSIDIAN_PRESSURE_PLATE.get())
                .add(SwBlocks.PIPE.get())
                .add(SwBlocks.PEDESTAL.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(SwBlocks.FAN_BLOCK.get())
                .add(SwBlocks.WILLOW_VINE.get())

                .add(SwBlocks.CHERRY_LEAF_CARPET.get())
                .add(SwBlocks.JACARANDA_LEAF_CARPET.get())

                .add(SwBlocks.TRUE_MELON_STEM.get())
                .add(SwBlocks.CARVED_MELON.get())
                .add(SwBlocks.JACK_MELON_LANTERN.get())
                .add(SwBlocks.TRUE_MELON.get())
                .add(SwBlocks.CARVED_TRUE_MELON.get())
                .add(SwBlocks.JACK_TRUE_MELON_LANTERN.get())

                .add(SwBlocks.FLOWERING_OAK_SAPLING.get())
                .add(SwBlocks.PALM_SAPLING.get())
                .add(SwBlocks.JACARANDA_SAPLING.get())
                .add(SwBlocks.MAPLE_SAPLING.get())
                .add(SwBlocks.WILLOW_SAPLING.get())
                .add(SwBlocks.ALPHA_SAPLING.get())

                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get())

                .add(SwBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(SwBlocks.STRIPPED_WILLOW_LOG.get())
                .add(SwBlocks.STRIPPED_MAPLE_LOG.get())
                .add(SwBlocks.STRIPPED_FARLANDS_LOG.get())

                .add(SwBlocks.JACARANDA_PLANKS.get())
                .add(SwBlocks.WILLOW_PLANKS.get())
                .add(SwBlocks.MAPLE_PLANKS.get())
                .add(SwBlocks.FARLANDS_PLANKS.get())

                .add(SwBlocks.JACARANDA_SLAB.get())
                .add(SwBlocks.WILLOW_SLAB.get())
                .add(SwBlocks.MAPLE_SLAB.get())
                .add(SwBlocks.FARLANDS_SLAB.get())

                .add(SwBlocks.JACARANDA_STAIRS.get())
                .add(SwBlocks.WILLOW_STAIRS.get())
                .add(SwBlocks.MAPLE_STAIRS.get())
                .add(SwBlocks.FARLANDS_STAIRS.get())

                .add(SwBlocks.JACARANDA_FENCE.get())
                .add(SwBlocks.WILLOW_FENCE.get())
                .add(SwBlocks.MAPLE_FENCE.get())
                .add(SwBlocks.FARLANDS_FENCE.get())

                .add(SwBlocks.JACARANDA_GATE.get())
                .add(SwBlocks.WILLOW_GATE.get())
                .add(SwBlocks.MAPLE_GATE.get())
                .add(SwBlocks.FARLANDS_GATE.get())

                .add(SwBlocks.JACARANDA_DOOR.get())
                .add(SwBlocks.WILLOW_DOOR.get())
                .add(SwBlocks.MAPLE_DOOR.get())
                .add(SwBlocks.FARLANDS_DOOR.get())

                .add(SwBlocks.JACARANDA_TRAPDOOR.get())
                .add(SwBlocks.WILLOW_TRAPDOOR.get())
                .add(SwBlocks.MAPLE_TRAPDOOR.get())
                .add(SwBlocks.FARLANDS_TRAPDOOR.get())

                .add(SwBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(SwBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(SwBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(SwBlocks.FARLANDS_PRESSURE_PLATE.get())

                .add(SwBlocks.JACARANDA_BUTTON.get())
                .add(SwBlocks.WILLOW_BUTTON.get())
                .add(SwBlocks.MAPLE_BUTTON.get())
                .add(SwBlocks.FARLANDS_BUTTON.get())

                .add(SwBlocks.JACARANDA_SIGN.get())
                .add(SwBlocks.WILLOW_SIGN.get())
                .add(SwBlocks.MAPLE_SIGN.get())
                .add(SwBlocks.FARLANDS_SIGN.get())

                .add(SwBlocks.JACARANDA_WALL_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_SIGN.get())

                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get())

                .add(SwBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_HANGING_SIGN.get())

                .add(SwBlocks.BLACK_STOOL.get())
                .add(SwBlocks.BLUE_STOOL.get())
                .add(SwBlocks.BROWN_STOOL.get())
                .add(SwBlocks.CYAN_STOOL.get())
                .add(SwBlocks.GRAY_STOOL.get())
                .add(SwBlocks.GREEN_STOOL.get())
                .add(SwBlocks.LIGHT_BLUE_STOOL.get())
                .add(SwBlocks.LIGHT_GRAY_STOOL.get())
                .add(SwBlocks.LIME_STOOL.get())
                .add(SwBlocks.MAGENTA_STOOL.get())
                .add(SwBlocks.ORANGE_STOOL.get())
                .add(SwBlocks.PINK_STOOL.get())
                .add(SwBlocks.PURPLE_STOOL.get())
                .add(SwBlocks.RED_STOOL.get())
                .add(SwBlocks.WHITE_STOOL.get())
                .add(SwBlocks.YELLOW_STOOL.get());

        tag(SwTags.SHEARS_MINEABLE)
                .add(SwBlocks.FEATHER_BLOCK.get());

        tag(SwTags.BRICK_BREAKABLE)
                .add(Blocks.GLASS)
                .add(Blocks.TINTED_GLASS)
                .add(Blocks.WHITE_STAINED_GLASS)
                .add(Blocks.LIGHT_GRAY_STAINED_GLASS)
                .add(Blocks.GRAY_STAINED_GLASS)
                .add(Blocks.BLACK_STAINED_GLASS)
                .add(Blocks.BROWN_STAINED_GLASS)
                .add(Blocks.RED_STAINED_GLASS)
                .add(Blocks.ORANGE_STAINED_GLASS)
                .add(Blocks.YELLOW_STAINED_GLASS)
                .add(Blocks.LIME_STAINED_GLASS)
                .add(Blocks.GREEN_STAINED_GLASS)
                .add(Blocks.CYAN_STAINED_GLASS)
                .add(Blocks.LIGHT_BLUE_STAINED_GLASS)
                .add(Blocks.BLUE_STAINED_GLASS)
                .add(Blocks.PURPLE_STAINED_GLASS)
                .add(Blocks.MAGENTA_STAINED_GLASS)
                .add(Blocks.PINK_STAINED_GLASS)
                .add(Blocks.GLASS_PANE)
                .add(Blocks.WHITE_STAINED_GLASS_PANE)
                .add(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE)
                .add(Blocks.GRAY_STAINED_GLASS_PANE)
                .add(Blocks.BLACK_STAINED_GLASS_PANE)
                .add(Blocks.BROWN_STAINED_GLASS_PANE)
                .add(Blocks.RED_STAINED_GLASS_PANE)
                .add(Blocks.ORANGE_STAINED_GLASS_PANE)
                .add(Blocks.YELLOW_STAINED_GLASS_PANE)
                .add(Blocks.LIME_STAINED_GLASS_PANE)
                .add(Blocks.GREEN_STAINED_GLASS_PANE)
                .add(Blocks.CYAN_STAINED_GLASS_PANE)
                .add(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE)
                .add(Blocks.BLUE_STAINED_GLASS_PANE)
                .add(Blocks.PURPLE_STAINED_GLASS_PANE)
                .add(Blocks.MAGENTA_STAINED_GLASS_PANE)
                .add(Blocks.PINK_STAINED_GLASS_PANE)
                .add(SwBlocks.WINDOW.get())
                .add(SwBlocks.WINDOW_PANE.get())
                .add(SwBlocks.GLASS_DOOR.get())
                .add(SwBlocks.GLASS_TRAPDOOR.get());

        tag(SwTags.STOP_FREEZING)
                .add(SwBlocks.SULFUR.get())
                .add(SwBlocks.POTENT_SULFUR.get());

        tag(SwTags.DISABLE_WATERLOGGING)
                .add(Blocks.CHEST)
                .add(Blocks.ENDER_CHEST);

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(Blocks.DEEPSLATE)
                .add(Blocks.DEEPSLATE_COAL_ORE)
                .add(Blocks.DEEPSLATE_IRON_ORE)
                .add(Blocks.DEEPSLATE_GOLD_ORE)
                .add(Blocks.DEEPSLATE_REDSTONE_ORE)
                .add(Blocks.DEEPSLATE_EMERALD_ORE)
                .add(Blocks.DEEPSLATE_LAPIS_ORE)
                .add(Blocks.DEEPSLATE_DIAMOND_ORE).replace();

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(Blocks.DIAMOND_BLOCK)
                .add(Blocks.DIAMOND_ORE)
                .add(Blocks.EMERALD_BLOCK)
                .add(Blocks.EMERALD_BLOCK)
                .add(Blocks.GOLD_BLOCK)
                .add(Blocks.RAW_GOLD_BLOCK)
                .add(Blocks.GOLD_ORE)
                .add(Blocks.REDSTONE_ORE)
                .replace();

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(Blocks.IRON_BLOCK)
                .add(Blocks.RAW_IRON_BLOCK)
                .add(Blocks.IRON_ORE)
                .add(Blocks.LAPIS_BLOCK)
                .add(Blocks.LAPIS_ORE)
                .add(Blocks.LIGHTNING_ROD)
                .add(SwBlocks.PIPE.get())
                .replace();

        tag(BlockTags.SWORD_EFFICIENT)
                .add(SwBlocks.CHERRY_LEAF_CARPET.get())
                .add(SwBlocks.JACARANDA_LEAF_CARPET.get())
                .add(SwBlocks.LEAF_LITTER.get())
                .add(SwBlocks.BIG_DANDELION.get())
                .add(SwBlocks.WATER_GRASS.get())
                .add(SwBlocks.REED.get())

                .add(SwBlocks.WILLOW_VINE.get())
                .add(SwBlocks.FLOWERING_OAK_SAPLING.get())
                .add(SwBlocks.PALM_SAPLING.get())
                .add(SwBlocks.JACARANDA_SAPLING.get())
                .add(SwBlocks.MAPLE_SAPLING.get())
                .add(SwBlocks.WILLOW_SAPLING.get())
                .add(SwBlocks.ALPHA_SAPLING.get())

                .add(SwBlocks.TRUE_MELON_STEM.get())
                .add(SwBlocks.CARVED_MELON.get())
                .add(SwBlocks.JACK_MELON_LANTERN.get())
                .add(SwBlocks.TRUE_MELON.get())
                .add(SwBlocks.CARVED_TRUE_MELON.get())
                .add(SwBlocks.JACK_TRUE_MELON_LANTERN.get());

        tag(BlockTags.FLOWER_POTS)
                .add(SwBlocks.POTTED_PALM_SAPLING.get())
                .add(SwBlocks.POTTED_JACARANDA_SAPLING.get())
                .add(SwBlocks.POTTED_WILLOW_SAPLING.get())
                .add(SwBlocks.POTTED_MAPLE_SAPLING.get())
                .add(SwBlocks.POTTED_FLOWERING_OAK_SAPLING.get())
                .add(SwBlocks.POTTED_ALPHA_SAPLING.get());

        ///  Гейзери  //////////////////////////////////////////////////////////////////////////////////////////////////
        tag(SwTags.CAUSES_PERIODIC_GEYSER_ERUPTIONS)
                .add(Blocks.MAGMA_BLOCK);

        tag(SwTags.CAUSES_CONTINUOUS_GEYSER_ERUPTIONS)
                .add(Blocks.LAVA);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        tag(BlockTags.CROPS)
                .add(SwBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.BEE_GROWABLES)
                .add(SwBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(SwBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.STRIPPED_WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.STRIPPED_MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get())
                .add(SwBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.GUARDED_BY_PIGLINS)
                .add(SwBlocks.PIPE.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get());

        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.STRIPPED_WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.STRIPPED_MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get())
                .add(SwBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.SNAPS_GOAT_HORN)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.STRIPPED_WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.STRIPPED_MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get())
                .add(SwBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.LOGS)
                .add(SwBlocks.JACARANDA_LOG.get())
                .add(SwBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(SwBlocks.WILLOW_LOG.get())
                .add(SwBlocks.STRIPPED_WILLOW_LOG.get())
                .add(SwBlocks.MAPLE_LOG.get())
                .add(SwBlocks.STRIPPED_MAPLE_LOG.get())
                .add(SwBlocks.FARLANDS_LOG.get())
                .add(SwBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.PLANKS)
                .add(SwBlocks.JACARANDA_PLANKS.get())
                .add(SwBlocks.WILLOW_PLANKS.get())
                .add(SwBlocks.MAPLE_PLANKS.get())
                .add(SwBlocks.FARLANDS_PLANKS.get());

        tag(BlockTags.UNSTABLE_BOTTOM_CENTER)
                .add(SwBlocks.JACARANDA_GATE.get())
                .add(SwBlocks.WILLOW_GATE.get())
                .add(SwBlocks.MAPLE_GATE.get())
                .add(SwBlocks.FARLANDS_GATE.get());

        tag(BlockTags.WALL_POST_OVERRIDE)
                .add(SwBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(SwBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(SwBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(SwBlocks.FARLANDS_PRESSURE_PLATE.get());

        tag(BlockTags.SAPLINGS)
                .add(SwBlocks.FLOWERING_OAK_SAPLING.get())
                .add(SwBlocks.PALM_SAPLING.get())
                .add(SwBlocks.JACARANDA_SAPLING.get())
                .add(SwBlocks.MAPLE_SAPLING.get())
                .add(SwBlocks.WILLOW_SAPLING.get())
                .add(SwBlocks.ALPHA_SAPLING.get());

        tag(BlockTags.FLOWERS)
                .add(SwBlocks.FLOWERING_OAK_SAPLING.get())
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get());

        tag(BlockTags.LEAVES)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.REPLACEABLE_BY_TREES)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.WILLOW_VINE.get())
                .add(SwBlocks.LEAF_LITTER.get())
                .add(SwBlocks.ALPHA_LEAVES.get())
                .add(SwBlocks.BIG_DANDELION.get())
                .add(SwBlocks.WATER_GRASS.get());

        tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)
                .add(SwBlocks.WILLOW_VINE.get())
                .add(SwBlocks.WATER_GRASS.get())
                .add(SwBlocks.REED.get());

        tag(BlockTags.FALL_DAMAGE_RESETTING)
                .add(SwBlocks.WILLOW_VINE.get());

        tag(BlockTags.CLIMBABLE)
                .add(SwBlocks.WILLOW_VINE.get());

        tag(BlockTags.REPLACEABLE)
                .add(SwBlocks.WILLOW_VINE.get())
                .add(SwBlocks.WATER_GRASS.get())
                .add(SwBlocks.LEAF_LITTER.get());

        tag(BlockTags.PARROTS_SPAWNABLE_ON)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)
                .add(SwBlocks.FLOWERING_OAK_LEAVES.get())
                .add(SwBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(SwBlocks.JACARANDA_LEAVES.get())
                .add(SwBlocks.FALLING_LEAVES.get())
                .add(SwBlocks.WILLOW_LEAVES.get())
                .add(SwBlocks.MAPLE_LEAVES.get())
                .add(SwBlocks.PALM_LEAVES.get())
                .add(SwBlocks.ALPHA_LEAVES.get());

        /// FENCE
        tag(BlockTags.FENCES)
                .add(SwBlocks.JACARANDA_FENCE.get())
                .add(SwBlocks.WILLOW_FENCE.get())
                .add(SwBlocks.MAPLE_FENCE.get())
                .add(SwBlocks.FARLANDS_FENCE.get());

        tag(BlockTags.WOODEN_FENCES)
                .add(SwBlocks.JACARANDA_FENCE.get())
                .add(SwBlocks.WILLOW_FENCE.get())
                .add(SwBlocks.MAPLE_FENCE.get())
                .add(SwBlocks.FARLANDS_FENCE.get());

        /// SLAB
        tag(BlockTags.SLABS)
                .add(SwBlocks.JACARANDA_SLAB.get())
                .add(SwBlocks.WILLOW_SLAB.get())
                .add(SwBlocks.MAPLE_SLAB.get())
                .add(SwBlocks.FARLANDS_SLAB.get())
                .add(SwBlocks.LAPIS_BRICKS_SLAB.get());

        tag(BlockTags.WOODEN_SLABS)
                .add(SwBlocks.JACARANDA_SLAB.get())
                .add(SwBlocks.WILLOW_SLAB.get())
                .add(SwBlocks.MAPLE_SLAB.get())
                .add(SwBlocks.FARLANDS_SLAB.get());

        /// STAIRS
        tag(BlockTags.STAIRS)
                .add(SwBlocks.JACARANDA_STAIRS.get())
                .add(SwBlocks.WILLOW_STAIRS.get())
                .add(SwBlocks.MAPLE_STAIRS.get())
                .add(SwBlocks.FARLANDS_STAIRS.get())
                .add(SwBlocks.LAPIS_BRICKS_STAIRS.get());

        /// GATES
        tag(BlockTags.FENCE_GATES)
                .add(SwBlocks.JACARANDA_GATE.get())
                .add(SwBlocks.WILLOW_GATE.get())
                .add(SwBlocks.MAPLE_GATE.get())
                .add(SwBlocks.FARLANDS_GATE.get());

        /// DOORS
        tag(BlockTags.DOORS)
                .add(SwBlocks.JACARANDA_DOOR.get())
                .add(SwBlocks.WILLOW_DOOR.get())
                .add(SwBlocks.MAPLE_DOOR.get())
                .add(SwBlocks.FARLANDS_DOOR.get());

        tag(BlockTags.WOODEN_DOORS)
                .add(SwBlocks.JACARANDA_DOOR.get())
                .add(SwBlocks.WILLOW_DOOR.get())
                .add(SwBlocks.MAPLE_DOOR.get())
                .add(SwBlocks.FARLANDS_DOOR.get());

        /// TRAPDOORS
        tag(BlockTags.TRAPDOORS)
                .add(SwBlocks.JACARANDA_TRAPDOOR.get())
                .add(SwBlocks.WILLOW_TRAPDOOR.get())
                .add(SwBlocks.MAPLE_TRAPDOOR.get())
                .add(SwBlocks.FARLANDS_TRAPDOOR.get());

        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(SwBlocks.JACARANDA_TRAPDOOR.get())
                .add(SwBlocks.WILLOW_TRAPDOOR.get())
                .add(SwBlocks.MAPLE_TRAPDOOR.get())
                .add(SwBlocks.FARLANDS_TRAPDOOR.get());

        /// PRESSURE PLATE
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(SwBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(SwBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(SwBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(SwBlocks.FARLANDS_PRESSURE_PLATE.get());

        tag(BlockTags.PRESSURE_PLATES)
                .add(SwBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(SwBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(SwBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(SwBlocks.FARLANDS_PRESSURE_PLATE.get());

        /// BUTTONS
        tag(BlockTags.BUTTONS)
                .add(SwBlocks.JACARANDA_BUTTON.get())
                .add(SwBlocks.WILLOW_BUTTON.get())
                .add(SwBlocks.MAPLE_BUTTON.get())
                .add(SwBlocks.FARLANDS_BUTTON.get());

        tag(BlockTags.WOODEN_BUTTONS)
                .add(SwBlocks.JACARANDA_BUTTON.get())
                .add(SwBlocks.WILLOW_BUTTON.get())
                .add(SwBlocks.MAPLE_BUTTON.get())
                .add(SwBlocks.FARLANDS_BUTTON.get());

        ///  WALLS
        tag(BlockTags.WALLS)
                .add(SwBlocks.LAPIS_BRICKS_WALL.get());

        /// SIGNS
        tag(BlockTags.SIGNS)
                .add(SwBlocks.JACARANDA_SIGN.get())
                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get());

        tag(BlockTags.ALL_SIGNS)
                .add(SwBlocks.JACARANDA_SIGN.get())
                .add(SwBlocks.JACARANDA_WALL_SIGN.get())
                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.WALL_SIGNS)
                .add(SwBlocks.JACARANDA_SIGN.get())
                .add(SwBlocks.JACARANDA_WALL_SIGN.get())
                .add(SwBlocks.WILLOW_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_SIGN.get())
                .add(SwBlocks.MAPLE_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_SIGN.get())
                .add(SwBlocks.FARLANDS_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_SIGN.get());

        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(SwBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.ALL_HANGING_SIGNS)
                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get());

        tag(BlockTags.WALL_POST_OVERRIDE)
                .add(SwBlocks.JACARANDA_HANGING_SIGN.get())
                .add(SwBlocks.JACARANDA_SIGN.get())
                .add(SwBlocks.WILLOW_HANGING_SIGN.get())
                .add(SwBlocks.WILLOW_SIGN.get())
                .add(SwBlocks.MAPLE_HANGING_SIGN.get())
                .add(SwBlocks.MAPLE_SIGN.get())
                .add(SwBlocks.FARLANDS_HANGING_SIGN.get())
                .add(SwBlocks.FARLANDS_SIGN.get());

        tag(BlockTags.VALID_SPAWN)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SCULK_REPLACEABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.GOATS_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SCULK_REPLACEABLE_WORLD_GEN)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.BAMBOO_PLANTABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.FROGS_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.AZALEA_GROWS_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.NETHER_CARVER_REPLACEABLES)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.DIRT)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.ENDERMAN_HOLDABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get())
                .add(SwBlocks.TRUE_MELON.get());

        tag(BlockTags.AZALEA_ROOT_REPLACEABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.DEAD_BUSH_MAY_PLACE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.PARROTS_SPAWNABLE_ON)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.BIG_DRIPLEAF_PLACEABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.MOSS_REPLACEABLE)
                .add(SwBlocks.ALPHA_GRASS_BLOCK.get());
    }
}
