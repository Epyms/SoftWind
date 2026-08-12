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
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.tags.SwTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, providerCompletableFuture, SoftWind.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ANDESITE_ORE.get())
                .add(ModBlocks.DIORITE_ORE.get())
                .add(ModBlocks.GRANITE_ORE.get())
                .add(ModBlocks.ENDER_LENS.get())
                .add(ModBlocks.GOLDEN_BARS.get())
                .add(ModBlocks.LAPIS_BRICKS.get())
                .add(ModBlocks.LAPIS_BRICKS_STAIRS.get())
                .add(ModBlocks.LAPIS_BRICKS_SLAB.get())
                .add(ModBlocks.LAPIS_BRICKS_WALL.get())
                .add(ModBlocks.STONE_BRICK_LAMP.get())
                .add(ModBlocks.SULFUR.get())
                .add(ModBlocks.POTENT_SULFUR.get())
                .add(ModBlocks.OBSIDIAN_PRESSURE_PLATE.get())
                .add(ModBlocks.PIPE.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.FAN_BLOCK.get())
                .add(ModBlocks.WILLOW_VINE.get())

                .add(ModBlocks.CHERRY_LEAF_CARPET.get())
                .add(ModBlocks.JACARANDA_LEAF_CARPET.get())

                .add(ModBlocks.TRUE_MELON_STEM.get())
                .add(ModBlocks.CARVED_MELON.get())
                .add(ModBlocks.JACK_MELON_LANTERN.get())
                .add(ModBlocks.TRUE_MELON.get())
                .add(ModBlocks.CARVED_TRUE_MELON.get())
                .add(ModBlocks.JACK_TRUE_MELON_LANTERN.get())

                .add(ModBlocks.FLOWERING_OAK_SAPLING.get())
                .add(ModBlocks.PALM_SAPLING.get())
                .add(ModBlocks.JACARANDA_SAPLING.get())
                .add(ModBlocks.MAPLE_SAPLING.get())
                .add(ModBlocks.WILLOW_SAPLING.get())
                .add(ModBlocks.ALPHA_SAPLING.get())

                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get())

                .add(ModBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(ModBlocks.STRIPPED_WILLOW_LOG.get())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.get())
                .add(ModBlocks.STRIPPED_FARLANDS_LOG.get())

                .add(ModBlocks.JACARANDA_PLANKS.get())
                .add(ModBlocks.WILLOW_PLANKS.get())
                .add(ModBlocks.MAPLE_PLANKS.get())
                .add(ModBlocks.FARLANDS_PLANKS.get())

                .add(ModBlocks.JACARANDA_SLAB.get())
                .add(ModBlocks.WILLOW_SLAB.get())
                .add(ModBlocks.MAPLE_SLAB.get())
                .add(ModBlocks.FARLANDS_SLAB.get())

                .add(ModBlocks.JACARANDA_STAIRS.get())
                .add(ModBlocks.WILLOW_STAIRS.get())
                .add(ModBlocks.MAPLE_STAIRS.get())
                .add(ModBlocks.FARLANDS_STAIRS.get())

                .add(ModBlocks.JACARANDA_FENCE.get())
                .add(ModBlocks.WILLOW_FENCE.get())
                .add(ModBlocks.MAPLE_FENCE.get())
                .add(ModBlocks.FARLANDS_FENCE.get())

                .add(ModBlocks.JACARANDA_GATE.get())
                .add(ModBlocks.WILLOW_GATE.get())
                .add(ModBlocks.MAPLE_GATE.get())
                .add(ModBlocks.FARLANDS_GATE.get())

                .add(ModBlocks.JACARANDA_DOOR.get())
                .add(ModBlocks.WILLOW_DOOR.get())
                .add(ModBlocks.MAPLE_DOOR.get())
                .add(ModBlocks.FARLANDS_DOOR.get())

                .add(ModBlocks.JACARANDA_TRAPDOOR.get())
                .add(ModBlocks.WILLOW_TRAPDOOR.get())
                .add(ModBlocks.MAPLE_TRAPDOOR.get())
                .add(ModBlocks.FARLANDS_TRAPDOOR.get())

                .add(ModBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(ModBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(ModBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(ModBlocks.FARLANDS_PRESSURE_PLATE.get())

                .add(ModBlocks.JACARANDA_BUTTON.get())
                .add(ModBlocks.WILLOW_BUTTON.get())
                .add(ModBlocks.MAPLE_BUTTON.get())
                .add(ModBlocks.FARLANDS_BUTTON.get())

                .add(ModBlocks.JACARANDA_SIGN.get())
                .add(ModBlocks.WILLOW_SIGN.get())
                .add(ModBlocks.MAPLE_SIGN.get())
                .add(ModBlocks.FARLANDS_SIGN.get())

                .add(ModBlocks.JACARANDA_WALL_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_SIGN.get())

                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get())

                .add(ModBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_HANGING_SIGN.get())

                .add(ModBlocks.BLACK_STOOL.get())
                .add(ModBlocks.BLUE_STOOL.get())
                .add(ModBlocks.BROWN_STOOL.get())
                .add(ModBlocks.CYAN_STOOL.get())
                .add(ModBlocks.GRAY_STOOL.get())
                .add(ModBlocks.GREEN_STOOL.get())
                .add(ModBlocks.LIGHT_BLUE_STOOL.get())
                .add(ModBlocks.LIGHT_GRAY_STOOL.get())
                .add(ModBlocks.LIME_STOOL.get())
                .add(ModBlocks.MAGENTA_STOOL.get())
                .add(ModBlocks.ORANGE_STOOL.get())
                .add(ModBlocks.PINK_STOOL.get())
                .add(ModBlocks.PURPLE_STOOL.get())
                .add(ModBlocks.RED_STOOL.get())
                .add(ModBlocks.WHITE_STOOL.get())
                .add(ModBlocks.YELLOW_STOOL.get());

        tag(SwTags.SHEARS_MINEABLE)
                .add(ModBlocks.FEATHER_BLOCK.get());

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
                .add(ModBlocks.WINDOW.get())
                .add(ModBlocks.WINDOW_PANE.get())
                .add(ModBlocks.GLASS_DOOR.get())
                .add(ModBlocks.GLASS_TRAPDOOR.get());

        tag(SwTags.STOP_FREEZING)
                .add(ModBlocks.SULFUR.get())
                .add(ModBlocks.POTENT_SULFUR.get());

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
                .add(ModBlocks.PIPE.get())
                .replace();

        tag(BlockTags.SWORD_EFFICIENT)
                .add(ModBlocks.CHERRY_LEAF_CARPET.get())
                .add(ModBlocks.JACARANDA_LEAF_CARPET.get())
                .add(ModBlocks.LEAF_LITTER.get())
                .add(ModBlocks.BIG_DANDELION.get())
                .add(ModBlocks.WATER_GRASS.get())
                .add(ModBlocks.REED.get())

                .add(ModBlocks.WILLOW_VINE.get())
                .add(ModBlocks.FLOWERING_OAK_SAPLING.get())
                .add(ModBlocks.PALM_SAPLING.get())
                .add(ModBlocks.JACARANDA_SAPLING.get())
                .add(ModBlocks.MAPLE_SAPLING.get())
                .add(ModBlocks.WILLOW_SAPLING.get())
                .add(ModBlocks.ALPHA_SAPLING.get())

                .add(ModBlocks.TRUE_MELON_STEM.get())
                .add(ModBlocks.CARVED_MELON.get())
                .add(ModBlocks.JACK_MELON_LANTERN.get())
                .add(ModBlocks.TRUE_MELON.get())
                .add(ModBlocks.CARVED_TRUE_MELON.get())
                .add(ModBlocks.JACK_TRUE_MELON_LANTERN.get());

        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.POTTED_PALM_SAPLING.get())
                .add(ModBlocks.POTTED_JACARANDA_SAPLING.get())
                .add(ModBlocks.POTTED_WILLOW_SAPLING.get())
                .add(ModBlocks.POTTED_MAPLE_SAPLING.get())
                .add(ModBlocks.POTTED_FLOWERING_OAK_SAPLING.get())
                .add(ModBlocks.POTTED_ALPHA_SAPLING.get());

        ///  Гейзери  //////////////////////////////////////////////////////////////////////////////////////////////////
        tag(SwTags.CAUSES_PERIODIC_GEYSER_ERUPTIONS)
                .add(Blocks.MAGMA_BLOCK);

        tag(SwTags.CAUSES_CONTINUOUS_GEYSER_ERUPTIONS)
                .add(Blocks.LAVA);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        tag(BlockTags.CROPS)
                .add(ModBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.BEE_GROWABLES)
                .add(ModBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(ModBlocks.TRUE_MELON_STEM.get());

        tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.STRIPPED_WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get())
                .add(ModBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.GUARDED_BY_PIGLINS)
                .add(ModBlocks.PIPE.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get());

        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.STRIPPED_WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get())
                .add(ModBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.SNAPS_GOAT_HORN)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.STRIPPED_WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get())
                .add(ModBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.LOGS)
                .add(ModBlocks.JACARANDA_LOG.get())
                .add(ModBlocks.STRIPPED_JACARANDA_LOG.get())
                .add(ModBlocks.WILLOW_LOG.get())
                .add(ModBlocks.STRIPPED_WILLOW_LOG.get())
                .add(ModBlocks.MAPLE_LOG.get())
                .add(ModBlocks.STRIPPED_MAPLE_LOG.get())
                .add(ModBlocks.FARLANDS_LOG.get())
                .add(ModBlocks.STRIPPED_FARLANDS_LOG.get());

        tag(BlockTags.PLANKS)
                .add(ModBlocks.JACARANDA_PLANKS.get())
                .add(ModBlocks.WILLOW_PLANKS.get())
                .add(ModBlocks.MAPLE_PLANKS.get())
                .add(ModBlocks.FARLANDS_PLANKS.get());

        tag(BlockTags.UNSTABLE_BOTTOM_CENTER)
                .add(ModBlocks.JACARANDA_GATE.get())
                .add(ModBlocks.WILLOW_GATE.get())
                .add(ModBlocks.MAPLE_GATE.get())
                .add(ModBlocks.FARLANDS_GATE.get());

        tag(BlockTags.WALL_POST_OVERRIDE)
                .add(ModBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(ModBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(ModBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(ModBlocks.FARLANDS_PRESSURE_PLATE.get());

        tag(BlockTags.SAPLINGS)
                .add(ModBlocks.FLOWERING_OAK_SAPLING.get())
                .add(ModBlocks.PALM_SAPLING.get())
                .add(ModBlocks.JACARANDA_SAPLING.get())
                .add(ModBlocks.MAPLE_SAPLING.get())
                .add(ModBlocks.WILLOW_SAPLING.get())
                .add(ModBlocks.ALPHA_SAPLING.get());

        tag(BlockTags.FLOWERS)
                .add(ModBlocks.FLOWERING_OAK_SAPLING.get())
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get());

        tag(BlockTags.LEAVES)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.REPLACEABLE_BY_TREES)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.WILLOW_VINE.get())
                .add(ModBlocks.LEAF_LITTER.get())
                .add(ModBlocks.ALPHA_LEAVES.get())
                .add(ModBlocks.BIG_DANDELION.get())
                .add(ModBlocks.WATER_GRASS.get());

        tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)
                .add(ModBlocks.WILLOW_VINE.get())
                .add(ModBlocks.WATER_GRASS.get())
                .add(ModBlocks.REED.get());

        tag(BlockTags.FALL_DAMAGE_RESETTING)
                .add(ModBlocks.WILLOW_VINE.get());

        tag(BlockTags.CLIMBABLE)
                .add(ModBlocks.WILLOW_VINE.get());

        tag(BlockTags.REPLACEABLE)
                .add(ModBlocks.WILLOW_VINE.get())
                .add(ModBlocks.WATER_GRASS.get())
                .add(ModBlocks.LEAF_LITTER.get());

        tag(BlockTags.PARROTS_SPAWNABLE_ON)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.COMPLETES_FIND_TREE_TUTORIAL)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.ALPHA_LEAVES.get());

        tag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE)
                .add(ModBlocks.FLOWERING_OAK_LEAVES.get())
                .add(ModBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(ModBlocks.JACARANDA_LEAVES.get())
                .add(ModBlocks.FALLING_LEAVES.get())
                .add(ModBlocks.WILLOW_LEAVES.get())
                .add(ModBlocks.MAPLE_LEAVES.get())
                .add(ModBlocks.PALM_LEAVES.get())
                .add(ModBlocks.ALPHA_LEAVES.get());

        /// FENCE
        tag(BlockTags.FENCES)
                .add(ModBlocks.JACARANDA_FENCE.get())
                .add(ModBlocks.WILLOW_FENCE.get())
                .add(ModBlocks.MAPLE_FENCE.get())
                .add(ModBlocks.FARLANDS_FENCE.get());

        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.JACARANDA_FENCE.get())
                .add(ModBlocks.WILLOW_FENCE.get())
                .add(ModBlocks.MAPLE_FENCE.get())
                .add(ModBlocks.FARLANDS_FENCE.get());

        /// SLAB
        tag(BlockTags.SLABS)
                .add(ModBlocks.JACARANDA_SLAB.get())
                .add(ModBlocks.WILLOW_SLAB.get())
                .add(ModBlocks.MAPLE_SLAB.get())
                .add(ModBlocks.FARLANDS_SLAB.get())
                .add(ModBlocks.LAPIS_BRICKS_SLAB.get());

        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.JACARANDA_SLAB.get())
                .add(ModBlocks.WILLOW_SLAB.get())
                .add(ModBlocks.MAPLE_SLAB.get())
                .add(ModBlocks.FARLANDS_SLAB.get());

        /// STAIRS
        tag(BlockTags.STAIRS)
                .add(ModBlocks.JACARANDA_STAIRS.get())
                .add(ModBlocks.WILLOW_STAIRS.get())
                .add(ModBlocks.MAPLE_STAIRS.get())
                .add(ModBlocks.FARLANDS_STAIRS.get())
                .add(ModBlocks.LAPIS_BRICKS_STAIRS.get());

        /// GATES
        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.JACARANDA_GATE.get())
                .add(ModBlocks.WILLOW_GATE.get())
                .add(ModBlocks.MAPLE_GATE.get())
                .add(ModBlocks.FARLANDS_GATE.get());

        /// DOORS
        tag(BlockTags.DOORS)
                .add(ModBlocks.JACARANDA_DOOR.get())
                .add(ModBlocks.WILLOW_DOOR.get())
                .add(ModBlocks.MAPLE_DOOR.get())
                .add(ModBlocks.FARLANDS_DOOR.get());

        tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.JACARANDA_DOOR.get())
                .add(ModBlocks.WILLOW_DOOR.get())
                .add(ModBlocks.MAPLE_DOOR.get())
                .add(ModBlocks.FARLANDS_DOOR.get());

        /// TRAPDOORS
        tag(BlockTags.TRAPDOORS)
                .add(ModBlocks.JACARANDA_TRAPDOOR.get())
                .add(ModBlocks.WILLOW_TRAPDOOR.get())
                .add(ModBlocks.MAPLE_TRAPDOOR.get())
                .add(ModBlocks.FARLANDS_TRAPDOOR.get());

        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.JACARANDA_TRAPDOOR.get())
                .add(ModBlocks.WILLOW_TRAPDOOR.get())
                .add(ModBlocks.MAPLE_TRAPDOOR.get())
                .add(ModBlocks.FARLANDS_TRAPDOOR.get());

        /// PRESSURE PLATE
        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(ModBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(ModBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(ModBlocks.FARLANDS_PRESSURE_PLATE.get());

        tag(BlockTags.PRESSURE_PLATES)
                .add(ModBlocks.JACARANDA_PRESSURE_PLATE.get())
                .add(ModBlocks.WILLOW_PRESSURE_PLATE.get())
                .add(ModBlocks.MAPLE_PRESSURE_PLATE.get())
                .add(ModBlocks.FARLANDS_PRESSURE_PLATE.get());

        /// BUTTONS
        tag(BlockTags.BUTTONS)
                .add(ModBlocks.JACARANDA_BUTTON.get())
                .add(ModBlocks.WILLOW_BUTTON.get())
                .add(ModBlocks.MAPLE_BUTTON.get())
                .add(ModBlocks.FARLANDS_BUTTON.get());

        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.JACARANDA_BUTTON.get())
                .add(ModBlocks.WILLOW_BUTTON.get())
                .add(ModBlocks.MAPLE_BUTTON.get())
                .add(ModBlocks.FARLANDS_BUTTON.get());

        ///  WALLS
        tag(BlockTags.WALLS)
                .add(ModBlocks.LAPIS_BRICKS_WALL.get());

        /// SIGNS
        tag(BlockTags.SIGNS)
                .add(ModBlocks.JACARANDA_SIGN.get())
                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get());

        tag(BlockTags.ALL_SIGNS)
                .add(ModBlocks.JACARANDA_SIGN.get())
                .add(ModBlocks.JACARANDA_WALL_SIGN.get())
                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.WALL_SIGNS)
                .add(ModBlocks.JACARANDA_SIGN.get())
                .add(ModBlocks.JACARANDA_WALL_SIGN.get())
                .add(ModBlocks.WILLOW_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_SIGN.get())
                .add(ModBlocks.MAPLE_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_SIGN.get())
                .add(ModBlocks.FARLANDS_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_SIGN.get());

        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.ALL_HANGING_SIGNS)
                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.JACARANDA_WALL_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_WALL_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_WALL_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_WALL_HANGING_SIGN.get());

        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get());

        tag(BlockTags.WALL_POST_OVERRIDE)
                .add(ModBlocks.JACARANDA_HANGING_SIGN.get())
                .add(ModBlocks.JACARANDA_SIGN.get())
                .add(ModBlocks.WILLOW_HANGING_SIGN.get())
                .add(ModBlocks.WILLOW_SIGN.get())
                .add(ModBlocks.MAPLE_HANGING_SIGN.get())
                .add(ModBlocks.MAPLE_SIGN.get())
                .add(ModBlocks.FARLANDS_HANGING_SIGN.get())
                .add(ModBlocks.FARLANDS_SIGN.get());

        tag(BlockTags.VALID_SPAWN)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SCULK_REPLACEABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.GOATS_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SCULK_REPLACEABLE_WORLD_GEN)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.BAMBOO_PLANTABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.FROGS_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.AZALEA_GROWS_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.LUSH_GROUND_REPLACEABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.NETHER_CARVER_REPLACEABLES)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.DIRT)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.ENDERMAN_HOLDABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get())
                .add(ModBlocks.TRUE_MELON.get());

        tag(BlockTags.AZALEA_ROOT_REPLACEABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.DEAD_BUSH_MAY_PLACE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.PARROTS_SPAWNABLE_ON)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.BIG_DRIPLEAF_PLACEABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());

        tag(BlockTags.MOSS_REPLACEABLE)
                .add(ModBlocks.ALPHA_GRASS_BLOCK.get());
    }
}
