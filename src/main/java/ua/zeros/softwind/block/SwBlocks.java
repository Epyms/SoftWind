package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.sign.ModCeilingHangingSignBlock;
import ua.zeros.softwind.block.sign.ModStandingSignBlock;
import ua.zeros.softwind.block.sign.ModWallHangingSignBlock;
import ua.zeros.softwind.block.sign.ModWallSignBlock;
import ua.zeros.softwind.data.worldgen.tree.*;
import ua.zeros.softwind.interfaces.minecraft.IFireBlock;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.mixin.minecraft.axe_strippables.AxeItemAccessor;
import ua.zeros.softwind.server.SwWoodType;

import java.util.function.BiFunction;

@SuppressWarnings({"unused", "SameParameterValue", "deprecation"})
public class SwBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SoftWind.MODID);

    //public static final RegistryObject<Block> BILLBOARD_BLOCK = BLOCKS.register("billboard_block", () -> new BillboardBlock(BlockBehaviour.Properties.of()));
    public static final RegistryObject<Block> CLOTH = BLOCKS.register("cloth", () -> new Block(BlockBehaviour.Properties.copy(Blocks.CYAN_WOOL)));
    public static final RegistryObject<Block> FEATHER_BLOCK = BLOCKS.register("feather_block", () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));
    public static final RegistryObject<Block> GOLDEN_BARS = BLOCKS.register("golden_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(SoundType.METAL).mapColor(MapColor.GOLD).noOcclusion()));
    public static final RegistryObject<Block> MARIO_BRICKS = BLOCKS.register("mario_bricks", () -> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MARIO_BRICKS_STAIRS = BLOCKS.register("mario_bricks_stairs", () -> new StairBlock(MARIO_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BRICKS)));

    public static final RegistryObject<Block> ANDESITE_ORE = BLOCKS.register("andesite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.ANDESITE)));
    public static final RegistryObject<Block> DIORITE_ORE = BLOCKS.register("diorite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIORITE)));
    public static final RegistryObject<Block> GRANITE_ORE = BLOCKS.register("granite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE)));

    public static final RegistryObject<Block> PIPE = BLOCKS.register("pipe", () -> new PipeBlock(BlockBehaviour.Properties.copy(Blocks.GOLD_BLOCK).noOcclusion()));
    public static final RegistryObject<Block> PEDESTAL = BLOCKS.register("pedestal", () -> new PedestalBlock(BlockBehaviour.Properties.copy(Blocks.COBBLESTONE).noOcclusion()));
    public static final RegistryObject<Block> ENDERMAN_HEAD = BLOCKS.register("enderman_head", () -> new EndermanHeadBlock(BlockBehaviour.Properties.copy(Blocks.ZOMBIE_HEAD)));
    public static final RegistryObject<Block> ENDERMAN_WALL_HEAD = BLOCKS.register("enderman_wall_head", () -> new EndermaWallHeadBlock(BlockBehaviour.Properties.copy(Blocks.ZOMBIE_HEAD)));
    public static final RegistryObject<Block> ENDER_EYE_JAR = BLOCKS.register("ender_eye_jar", () -> new JarBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)));

    public static final RegistryObject<Block> CARVED_MELON = BLOCKS.register("carved_melon", () -> new EquipableCarvedMelonBlock(BlockBehaviour.Properties.copy(Blocks.CARVED_PUMPKIN).mapColor(MapColor.COLOR_GREEN)));
    public static final RegistryObject<Block> JACK_MELON_LANTERN = BLOCKS.register("jack_melon_lantern", () -> new CarvedMelonBlock(BlockBehaviour.Properties.copy(Blocks.JACK_O_LANTERN).mapColor(MapColor.COLOR_GREEN)));
    public static final RegistryObject<Block> TRUE_MELON = BLOCKS.register("true_melon", () -> new TrueMelonBlock(BlockBehaviour.Properties.copy(Blocks.MELON).mapColor(MapColor.COLOR_YELLOW)));
    public static final RegistryObject<Block> CARVED_TRUE_MELON = BLOCKS.register("carved_true_melon", () -> new EquipableCarvedMelonBlock(BlockBehaviour.Properties.copy(Blocks.CARVED_PUMPKIN).mapColor(MapColor.COLOR_YELLOW)));
    public static final RegistryObject<Block> JACK_TRUE_MELON_LANTERN = BLOCKS.register("jack_true_melon_lantern", () -> new CarvedMelonBlock(BlockBehaviour.Properties.copy(Blocks.JACK_O_LANTERN).mapColor(MapColor.COLOR_YELLOW)));

    public static final RegistryObject<Block> ATTACHED_TRUE_MELON_STEM = BLOCKS.register("attached_true_melon_stem", () -> new AttachedStemBlock((StemGrownBlock)TRUE_MELON.get(), ModItems.TRUE_MELON_SEEDS, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> TRUE_MELON_STEM = BLOCKS.register("true_melon_stem", () -> new StemBlock((StemGrownBlock)TRUE_MELON.get(), ModItems.TRUE_MELON_SEEDS, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.HARD_CROP).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> WINDOW = BLOCKS.register("window", () -> new GlassBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion().isValidSpawn(SwBlocks::never).isRedstoneConductor(SwBlocks::never).isSuffocating(SwBlocks::never).isViewBlocking(SwBlocks::never)));
    public static final RegistryObject<Block> WINDOW_PANE = BLOCKS.register("window_pane", () -> new IronBarsBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> GLASS_DOOR = BLOCKS.register("glass_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY), ModBlockSetType.GLASS));
    public static final RegistryObject<Block> GLASS_TRAPDOOR = BLOCKS.register("glass_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(SwBlocks::never), ModBlockSetType.GLASS));

    public static final RegistryObject<Block> CHERRY_LEAF_CARPET = BLOCKS.register("cherry_leaf_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).replaceable()));
    public static final RegistryObject<Block> JACARANDA_LEAF_CARPET = BLOCKS.register("jacaranda_leaf_carpet", () -> new CarpetBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).replaceable()));
    public static final RegistryObject<Block> LEAF_LITTER = BLOCKS.register("leaf_litter", () -> new LeafLitterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY).replaceable()));
    public static final RegistryObject<Block> BIG_DANDELION = BLOCKS.register("big_dandelion", () -> new BigDandelionBlock(BlockBehaviour.Properties.copy(Blocks.SUNFLOWER)));
    public static final  RegistryObject<Block> OBSIDIAN_PRESSURE_PLATE = BLOCKS.register("obsidian_pressure_plate", () -> new PlayerPressurePlateBlock(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).pushReaction(PushReaction.DESTROY), BlockSetType.STONE));

    ///  Гейзер  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Block> SULFUR = BLOCKS.register("sulfur", () -> new Block(BlockBehaviour.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));
    public static final RegistryObject<Block> POTENT_SULFUR = BLOCKS.register("potent_sulfur", () -> new PotentSulfurBlock(BlockBehaviour.Properties.of().sound(SoundType.STONE).mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F)));

    ///  Альфа блоки  //////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Block> ALPHA_GRASS_BLOCK = BLOCKS.register("alpha_grass_block", () ->  new GrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).randomTicks().strength(0.6F).sound(SoundType.GRASS)));
    public static final RegistryObject<Block> ALPHA_SAPLING = registerSapling("alpha_sapling", new AlphaOakTreeGrower());
    public static final RegistryObject<Block> ALPHA_LEAVES = BLOCKS.register("alpha_leaves", () -> leaves(SoundType.GRASS));

    ///  Дерева  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Block> YELLOW_BIRCH_LEAVES = BLOCKS.register("yellow_birch_leaves", () -> new FallingLeaves(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(SwBlocks::ocelotOrParrot).isSuffocating(SwBlocks::never).isViewBlocking(SwBlocks::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(SwBlocks::never)));
    public static final RegistryObject<Block> FALLING_LEAVES = BLOCKS.register("falling_leaves", () -> new FallingLeaves(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(SwBlocks::ocelotOrParrot).isSuffocating(SwBlocks::never).isViewBlocking(SwBlocks::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(SwBlocks::never)));

    public static final RegistryObject<Block> PALM_LEAVES = BLOCKS.register("palm_leaves", () -> leaves(SoundType.GRASS));
    public static final RegistryObject<Block> FLOWERING_OAK_LEAVES = BLOCKS.register("flowering_oak_leaves", () -> leaves(SoundType.GRASS));

    public static final RegistryObject<Block> JACARANDA_LEAVES = BLOCKS.register("jacaranda_leaves", () -> leaves(SoundType.GRASS));
    public static final RegistryObject<Block> JACARANDA_LOG = BLOCKS.register("jacaranda_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> STRIPPED_JACARANDA_LOG = BLOCKS.register("stripped_jacaranda_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> JACARANDA_PLANKS = BLOCKS.register("jacaranda_planks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> JACARANDA_SLAB = BLOCKS.register("jacaranda_slab", () ->  new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> JACARANDA_STAIRS = BLOCKS.register("jacaranda_stairs", () -> new StairBlock(() -> JACARANDA_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(JACARANDA_PLANKS.get())));
    public static final RegistryObject<Block> JACARANDA_FENCE = BLOCKS.register("jacaranda_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(JACARANDA_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> JACARANDA_GATE = BLOCKS.register("jacaranda_fence_gate", () -> new FenceGateBlock(BlockBehaviour.Properties.of().mapColor(JACARANDA_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava(), SwWoodType.JACARANDA));
    public static final RegistryObject<Block> JACARANDA_DOOR = BLOCKS.register("jacaranda_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> JACARANDA_TRAPDOOR = BLOCKS.register("jacaranda_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(SwBlocks::never).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> JACARANDA_PRESSURE_PLATE = BLOCKS.register("jacaranda_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.of().mapColor(JACARANDA_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));
    public static final RegistryObject<Block> JACARANDA_BUTTON = BLOCKS.register("jacaranda_button", () -> new ButtonBlock(BlockBehaviour.Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> JACARANDA_SIGN = BLOCKS.register("jacaranda_sign", () -> new ModStandingSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.JACARANDA));
    public static final RegistryObject<Block> JACARANDA_WALL_SIGN = BLOCKS.register("jacaranda_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).dropsLike(JACARANDA_SIGN.get()).ignitedByLava(), SwWoodType.JACARANDA));
    public static final RegistryObject<Block> JACARANDA_HANGING_SIGN = BLOCKS.register("jacaranda_hanging_sign", () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.of().mapColor(JACARANDA_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.JACARANDA));
    public static final RegistryObject<Block> JACARANDA_WALL_HANGING_SIGN = BLOCKS.register("jacaranda_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.of().mapColor(JACARANDA_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava().dropsLike(JACARANDA_HANGING_SIGN.get()), SwWoodType.JACARANDA));

    public static final RegistryObject<Block> WILLOW_LEAVES = BLOCKS.register("willow_leaves", () -> leaves(SoundType.GRASS));
    public static final RegistryObject<Block> WILLOW_VINE = BLOCKS.register("willow_vine", () -> new VineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).replaceable().noCollission().randomTicks().strength(0.2F).sound(SoundType.VINE).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> WILLOW_LOG = BLOCKS.register("willow_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> STRIPPED_WILLOW_LOG = BLOCKS.register("stripped_willow_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> WILLOW_PLANKS = BLOCKS.register("willow_planks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> WILLOW_SLAB = BLOCKS.register("willow_slab", () ->  new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> WILLOW_STAIRS = BLOCKS.register("willow_stairs", () -> new StairBlock(() -> WILLOW_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(WILLOW_PLANKS.get())));
    public static final RegistryObject<Block> WILLOW_FENCE = BLOCKS.register("willow_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(WILLOW_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> WILLOW_GATE = BLOCKS.register("willow_fence_gate", () -> new FenceGateBlock(BlockBehaviour.Properties.of().mapColor(WILLOW_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava(), SwWoodType.WILLOW));
    public static final RegistryObject<Block> WILLOW_DOOR = BLOCKS.register("willow_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> WILLOW_TRAPDOOR = BLOCKS.register("willow_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(SwBlocks::never).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> WILLOW_PRESSURE_PLATE = BLOCKS.register("willow_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.of().mapColor(WILLOW_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));
    public static final RegistryObject<Block> WILLOW_BUTTON = BLOCKS.register("willow_button", () -> new ButtonBlock(BlockBehaviour.Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> WILLOW_SIGN = BLOCKS.register("willow_sign", () -> new ModStandingSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.WILLOW));
    public static final RegistryObject<Block> WILLOW_WALL_SIGN = BLOCKS.register("willow_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).dropsLike(WILLOW_SIGN.get()).ignitedByLava(), SwWoodType.WILLOW));
    public static final RegistryObject<Block> WILLOW_HANGING_SIGN = BLOCKS.register("willow_hanging_sign", () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.of().mapColor(WILLOW_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.WILLOW));
    public static final RegistryObject<Block> WILLOW_WALL_HANGING_SIGN = BLOCKS.register("willow_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.of().mapColor(WILLOW_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava().dropsLike(WILLOW_HANGING_SIGN.get()), SwWoodType.WILLOW));

    public static final RegistryObject<Block> MAPLE_LEAVES = BLOCKS.register("maple_leaves", () -> leaves(SoundType.GRASS));
    public static final RegistryObject<Block> MAPLE_LOG = BLOCKS.register("maple_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> STRIPPED_MAPLE_LOG = BLOCKS.register("stripped_maple_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> MAPLE_PLANKS = BLOCKS.register("maple_planks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> MAPLE_SLAB = BLOCKS.register("maple_slab", () ->  new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> MAPLE_STAIRS = BLOCKS.register("maple_stairs", () -> new StairBlock(() -> MAPLE_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(MAPLE_PLANKS.get())));
    public static final RegistryObject<Block> MAPLE_FENCE = BLOCKS.register("maple_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(MAPLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> MAPLE_GATE = BLOCKS.register("maple_fence_gate", () -> new FenceGateBlock(BlockBehaviour.Properties.of().mapColor(MAPLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava(), SwWoodType.MAPLE));
    public static final RegistryObject<Block> MAPLE_DOOR = BLOCKS.register("maple_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> MAPLE_TRAPDOOR = BLOCKS.register("maple_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(SwBlocks::never).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> MAPLE_PRESSURE_PLATE = BLOCKS.register("maple_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.of().mapColor(MAPLE_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));
    public static final RegistryObject<Block> MAPLE_BUTTON = BLOCKS.register("maple_button", () -> new ButtonBlock(BlockBehaviour.Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> MAPLE_SIGN = BLOCKS.register("maple_sign", () -> new ModStandingSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.MAPLE));
    public static final RegistryObject<Block> MAPLE_WALL_SIGN = BLOCKS.register("maple_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).dropsLike(MAPLE_SIGN.get()).ignitedByLava(), SwWoodType.MAPLE));
    public static final RegistryObject<Block> MAPLE_HANGING_SIGN = BLOCKS.register("maple_hanging_sign", () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.of().mapColor(MAPLE_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.MAPLE));
    public static final RegistryObject<Block> MAPLE_WALL_HANGING_SIGN = BLOCKS.register("maple_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.of().mapColor(MAPLE_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava().dropsLike(MAPLE_HANGING_SIGN.get()), SwWoodType.MAPLE));

    public static final RegistryObject<Block> FARLANDS_LOG = BLOCKS.register("farlands_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> STRIPPED_FARLANDS_LOG = BLOCKS.register("stripped_farlands_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PODZOL).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> FARLANDS_PLANKS = BLOCKS.register("farlands_planks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> FARLANDS_SLAB = BLOCKS.register("farlands_slab", () ->  new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> FARLANDS_STAIRS = BLOCKS.register("farlands_stairs", () -> new StairBlock(() -> FARLANDS_PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(FARLANDS_PLANKS.get())));
    public static final RegistryObject<Block> FARLANDS_FENCE = BLOCKS.register("farlands_fence", () -> new FenceBlock(BlockBehaviour.Properties.of().mapColor(FARLANDS_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()));
    public static final RegistryObject<Block> FARLANDS_GATE = BLOCKS.register("farlands_fence_gate", () -> new FenceGateBlock(BlockBehaviour.Properties.of().mapColor(FARLANDS_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).ignitedByLava(), SwWoodType.FARLANDS));
    public static final RegistryObject<Block> FARLANDS_DOOR = BLOCKS.register("farlands_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> FARLANDS_TRAPDOOR = BLOCKS.register("farlands_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(SwBlocks::never).ignitedByLava(), BlockSetType.OAK));
    public static final RegistryObject<Block> FARLANDS_PRESSURE_PLATE = BLOCKS.register("farlands_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.of().mapColor(FARLANDS_PLANKS.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(0.5F).ignitedByLava().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));
    public static final RegistryObject<Block> FARLANDS_BUTTON = BLOCKS.register("farlands_button", () -> new ButtonBlock(BlockBehaviour.Properties.of().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY), BlockSetType.OAK, 30, true));
    public static final RegistryObject<Block> FARLANDS_SIGN = BLOCKS.register("farlands_sign", () -> new ModStandingSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.FARLANDS));
    public static final RegistryObject<Block> FARLANDS_WALL_SIGN = BLOCKS.register("farlands_wall_sign", () -> new ModWallSignBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).dropsLike(FARLANDS_SIGN.get()).ignitedByLava(), SwWoodType.FARLANDS));
    public static final RegistryObject<Block> FARLANDS_HANGING_SIGN = BLOCKS.register("farlands_hanging_sign", () -> new ModCeilingHangingSignBlock(BlockBehaviour.Properties.of().mapColor(FARLANDS_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava(), SwWoodType.FARLANDS));
    public static final RegistryObject<Block> FARLANDS_WALL_HANGING_SIGN = BLOCKS.register("farlands_wall_hanging_sign", () -> new ModWallHangingSignBlock(BlockBehaviour.Properties.of().mapColor(FARLANDS_LOG.get().defaultMapColor()).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollission().strength(1.0F).ignitedByLava().dropsLike(FARLANDS_HANGING_SIGN.get()), SwWoodType.FARLANDS));

    ///  Саджанці  /////////////////////////////////////////////////////////////////////////////////////////////////////
    public static final RegistryObject<Block> FLOWERING_OAK_SAPLING = registerSapling("flowering_oak_sapling", new FloweringOakTreeGrower());
    public static final RegistryObject<Block> JACARANDA_SAPLING = registerSapling("jacaranda_sapling", new JacarandaTreeGrower());
    public static final RegistryObject<Block> WILLOW_SAPLING = registerSapling("willow_sapling", new WillowTreeGrower());
    public static final RegistryObject<Block> MAPLE_SAPLING = registerSapling("maple_sapling", new MapleTreeGrower());
    public static final RegistryObject<Block> PALM_SAPLING = registerSapling("palm_sapling", PalmSaplingBlock::new, new PalmTreeGrower());

    public static final RegistryObject<Block> LAPIS_BRICKS = BLOCKS.register("lapis_bricks", () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).mapColor(MapColor.LAPIS)));
    public static final RegistryObject<Block> LAPIS_BRICKS_STAIRS = BLOCKS.register("lapis_bricks_stairs", () -> new StairBlock(() -> LAPIS_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE).mapColor(MapColor.LAPIS)));
    public static final RegistryObject<Block> LAPIS_BRICKS_SLAB = BLOCKS.register("lapis_bricks_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).mapColor(MapColor.LAPIS)));
    public static final RegistryObject<Block> LAPIS_BRICKS_WALL = BLOCKS.register("lapis_bricks_wall", () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.STONE).mapColor(MapColor.LAPIS).forceSolidOn()));

    public static final RegistryObject<Block> STONE_BRICK_LAMP = BLOCKS.register("stone_brick_lamp", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5F, 6.0F).sound(SoundType.STONE).requiresCorrectToolForDrops().lightLevel((blockState) -> 15).isRedstoneConductor(SwBlocks::never)));

    public static final RegistryObject<Block> BLACK_STOOL = registerStool("black_stool", DyeColor.BLACK);
    public static final RegistryObject<Block> BLUE_STOOL = registerStool("blue_stool", DyeColor.BLUE);
    public static final RegistryObject<Block> BROWN_STOOL = registerStool("brown_stool", DyeColor.BROWN);
    public static final RegistryObject<Block> CYAN_STOOL = registerStool("cyan_stool", DyeColor.CYAN);
    public static final RegistryObject<Block> GRAY_STOOL = registerStool("gray_stool", DyeColor.GRAY);
    public static final RegistryObject<Block> GREEN_STOOL = registerStool("green_stool", DyeColor.GREEN);
    public static final RegistryObject<Block> LIGHT_BLUE_STOOL = registerStool("light_blue_stool", DyeColor.LIGHT_BLUE);
    public static final RegistryObject<Block> LIGHT_GRAY_STOOL = registerStool("light_gray_stool", DyeColor.LIGHT_GRAY);
    public static final RegistryObject<Block> LIME_STOOL = registerStool("lime_stool", DyeColor.LIME);
    public static final RegistryObject<Block> MAGENTA_STOOL = registerStool("magenta_stool", DyeColor.MAGENTA);
    public static final RegistryObject<Block> ORANGE_STOOL = registerStool("orange_stool", DyeColor.ORANGE);
    public static final RegistryObject<Block> PINK_STOOL = registerStool("pink_stool", DyeColor.PINK);
    public static final RegistryObject<Block> PURPLE_STOOL = registerStool("purple_stool", DyeColor.PURPLE);
    public static final RegistryObject<Block> RED_STOOL = registerStool("red_stool", DyeColor.RED);
    public static final RegistryObject<Block> WHITE_STOOL = registerStool("white_stool", DyeColor.WHITE);
    public static final RegistryObject<Block> YELLOW_STOOL = registerStool("yellow_stool", DyeColor.YELLOW);

    public static final RegistryObject<Block> POTTED_PALM_SAPLING = BLOCKS.register("potted_palm_sapling", () -> flowerPot(PALM_SAPLING.get()));
    public static final RegistryObject<Block> POTTED_JACARANDA_SAPLING = BLOCKS.register("potted_jacaranda_sapling", () -> flowerPot(JACARANDA_SAPLING.get()));
    public static final RegistryObject<Block> POTTED_WILLOW_SAPLING = BLOCKS.register("potted_willow_sapling", () -> flowerPot(WILLOW_SAPLING.get()));
    public static final RegistryObject<Block> POTTED_MAPLE_SAPLING = BLOCKS.register("potted_maple_sapling", () -> flowerPot(MAPLE_SAPLING.get()));
    public static final RegistryObject<Block> POTTED_FLOWERING_OAK_SAPLING = BLOCKS.register("potted_flowering_oak_sapling", () -> flowerPot(FLOWERING_OAK_SAPLING.get()));
    public static final RegistryObject<Block> POTTED_ALPHA_SAPLING = BLOCKS.register("potted_alpha_sapling", () -> flowerPot(ALPHA_SAPLING.get()));

    public static final RegistryObject<Block> ENDER_LENS = BLOCKS.register("ender_lens", () -> new EnderLensBlock(BlockBehaviour.Properties.copy(Blocks.STONE).isValidSpawn(SwBlocks::never).isSuffocating(SwBlocks::never).isViewBlocking(SwBlocks::never).noOcclusion()));
    public static final RegistryObject<Block> CAGE_BOX = BLOCKS.register("cage_box", () -> new CageBoxBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).randomTicks()));

    public static final RegistryObject<Block> WATER_GRASS = BLOCKS.register("water_grass", () -> new WaterGrassBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> REED = BLOCKS.register("reed", () -> new ReedBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> SWEET_BERRY_BUSH = BLOCKS.register("sweet_berry_bush", () -> new SweetBerryBush(BlockBehaviour.Properties.copy(Blocks.SWEET_BERRY_BUSH).strength(0.5F)));

    public static final RegistryObject<Block> FAN_BLOCK = BLOCKS.register("fan_block", () -> new FanBlock(BlockBehaviour.Properties.copy(Blocks.JUKEBOX)));

    /// ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    private static LeavesBlock leaves(SoundType soundType) {
        return new LeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(soundType).noOcclusion().isValidSpawn(SwBlocks::ocelotOrParrot).isSuffocating(SwBlocks::never).isViewBlocking(SwBlocks::never).ignitedByLava().pushReaction(PushReaction.DESTROY).isRedstoneConductor(SwBlocks::never));
    }

    private static RegistryObject<Block> registerStool(String name, DyeColor mapColor) {
        return BLOCKS.register(name, () -> new StoolBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).mapColor(mapColor).sound(SoundType.WOOL).noOcclusion().isViewBlocking(SwBlocks::never)));
    }

    private static RegistryObject<Block> registerSapling(String id, AbstractTreeGrower treeGrower) {
        return BLOCKS.register(id, () -> new SaplingBlock(treeGrower, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    }

    private static RegistryObject<Block> registerSapling(String id, BiFunction<AbstractTreeGrower, BlockBehaviour.Properties, Block> consumer, AbstractTreeGrower treeGrower) {
        return BLOCKS.register(id, () -> consumer.apply(treeGrower, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    }

    private static FlowerPotBlock flowerPot(Block block, FeatureFlag... featureFlags) {
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY);
        if (featureFlags.length > 0) {
            properties = properties.requiredFeatures(featureFlags);
        }

        return new FlowerPotBlock(block, properties);
    }

    ///  Для встановлення блоку горючості  /////////////////////////////////////////////////////////////////////////////
    public static void registerFlammable() {
        IFireBlock fire = (IFireBlock) Blocks.FIRE;
        fire.softwind$setFlammable(SwBlocks.CLOTH.get(), 30, 60);
        fire.softwind$setFlammable(SwBlocks.REED.get(), 60, 100);
        fire.softwind$setFlammable(SwBlocks.SWEET_BERRY_BUSH.get(), 60, 100);
        fire.softwind$setFlammable(SwBlocks.FEATHER_BLOCK.get(), 60, 120);

        fire.softwind$setFlammable(YELLOW_BIRCH_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(FALLING_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(FLOWERING_OAK_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(PALM_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(JACARANDA_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(JACARANDA_LOG.get(), 5, 5);
        fire.softwind$setFlammable(STRIPPED_JACARANDA_LOG.get(), 5, 5);
        fire.softwind$setFlammable(JACARANDA_PLANKS.get(), 5, 20);
        fire.softwind$setFlammable(JACARANDA_SLAB.get(), 5, 20);
        fire.softwind$setFlammable(JACARANDA_STAIRS.get(), 5, 20);
        fire.softwind$setFlammable(JACARANDA_FENCE.get(), 5, 20);
        fire.softwind$setFlammable(JACARANDA_GATE.get(), 5, 20);
        fire.softwind$setFlammable(ALPHA_LEAVES.get(), 30, 60);

        fire.softwind$setFlammable(WILLOW_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(WILLOW_LOG.get(), 5, 5);
        fire.softwind$setFlammable(STRIPPED_WILLOW_LOG.get(), 5, 5);
        fire.softwind$setFlammable(WILLOW_PLANKS.get(), 5, 20);
        fire.softwind$setFlammable(WILLOW_SLAB.get(), 5, 20);
        fire.softwind$setFlammable(WILLOW_STAIRS.get(), 5, 20);
        fire.softwind$setFlammable(WILLOW_FENCE.get(), 5, 20);
        fire.softwind$setFlammable(WILLOW_GATE.get(), 5, 20);

        fire.softwind$setFlammable(MAPLE_LEAVES.get(), 30, 60);
        fire.softwind$setFlammable(MAPLE_LOG.get(), 5, 5);
        fire.softwind$setFlammable(STRIPPED_MAPLE_LOG.get(), 5, 5);
        fire.softwind$setFlammable(MAPLE_PLANKS.get(), 5, 20);
        fire.softwind$setFlammable(MAPLE_SLAB.get(), 5, 20);
        fire.softwind$setFlammable(MAPLE_STAIRS.get(), 5, 20);
        fire.softwind$setFlammable(MAPLE_FENCE.get(), 5, 20);
        fire.softwind$setFlammable(MAPLE_GATE.get(), 5, 20);

        fire.softwind$setFlammable(FARLANDS_LOG.get(), 5, 5);
        fire.softwind$setFlammable(STRIPPED_FARLANDS_LOG.get(), 5, 5);
        fire.softwind$setFlammable(FARLANDS_PLANKS.get(), 5, 20);
        fire.softwind$setFlammable(FARLANDS_SLAB.get(), 5, 20);
        fire.softwind$setFlammable(FARLANDS_STAIRS.get(), 5, 20);
        fire.softwind$setFlammable(FARLANDS_FENCE.get(), 5, 20);
        fire.softwind$setFlammable(FARLANDS_GATE.get(), 5, 20);

        //fire.softwind$setFlammable(Blocks.AIR, 4000, 4000);
    }

    ///  Для обтесування колоди сокирою  ///////////////////////////////////////////////////////////////////////////////
    public static void registerAxeStrippables() {
        AxeItemAccessor.getStrippables().put(JACARANDA_LOG.get(), STRIPPED_JACARANDA_LOG.get());
        AxeItemAccessor.getStrippables().put(WILLOW_LOG.get(), STRIPPED_WILLOW_LOG.get());
        AxeItemAccessor.getStrippables().put(MAPLE_LOG.get(), STRIPPED_MAPLE_LOG.get());
        AxeItemAccessor.getStrippables().put(FARLANDS_LOG.get(), STRIPPED_FARLANDS_LOG.get());
    }

    ///  Методи правил /////////////////////////////////////////////////////////////////////////////////////////////////
    public static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos, EntityType<?> entity) {return false;}
    public static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {return false;}

    private static Boolean ocelotOrParrot(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, EntityType<?> entityType) {
        return (entityType == EntityType.OCELOT || entityType == EntityType.PARROT);
    }
}
