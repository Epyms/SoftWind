package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.interfaces.minecraft.IFireBlock;
import ua.zeros.softwind.item.ModItems;

@SuppressWarnings({"unused", "SameParameterValue"})
public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SoftWind.MODID);

    //public static final RegistryObject<Block> BILLBOARD_BLOCK = BLOCKS.register("billboard_block", () -> new BillboardBlock(BlockBehaviour.Properties.of()));
    public static final RegistryObject<Block> CLOTH = BLOCKS.register("cloth", () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));

    public static final RegistryObject<Block> ANDESITE_ORE = BLOCKS.register("andesite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.ANDESITE)));
    public static final RegistryObject<Block> DIORITE_ORE = BLOCKS.register("diorite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIORITE)));
    public static final RegistryObject<Block> GRANITE_ORE = BLOCKS.register("granite_ore", () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE)));

    public static final RegistryObject<Block> CARVED_MELON = BLOCKS.register("carved_melon", () -> new CarvedMelonBlock(BlockBehaviour.Properties.copy(Blocks.CARVED_PUMPKIN)));
    public static final RegistryObject<Block> TRUE_MELON = BLOCKS.register("true_melon", () -> new TrueMelonBlock(BlockBehaviour.Properties.copy(Blocks.MELON)));
    public static final RegistryObject<Block> CARVED_TRUE_MELON = BLOCKS.register("carved_true_melon", () -> new CarvedTrueMelonBlock(BlockBehaviour.Properties.copy(Blocks.CARVED_PUMPKIN)));

    public static final RegistryObject<Block> ATTACHED_TRUE_MELON_STEM = BLOCKS.register("attached_true_melon_stem", () -> new AttachedStemBlock((StemGrownBlock)TRUE_MELON.get(), ModItems.TRUE_MELON_SEEDS, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> TRUE_MELON_STEM = BLOCKS.register("true_melon_stem", () -> new StemBlock((StemGrownBlock)TRUE_MELON.get(), ModItems.TRUE_MELON_SEEDS, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.HARD_CROP).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> WINDOW = BLOCKS.register("window", () -> new GlassBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion().isValidSpawn(ModBlocks::never).isRedstoneConductor(ModBlocks::never).isSuffocating(ModBlocks::never).isViewBlocking(ModBlocks::never)));
    public static final RegistryObject<Block> WINDOW_PANE = BLOCKS.register("window_pane", () -> new IronBarsBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.HAT).strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> GLASS_DOOR = BLOCKS.register("glass_door", () -> new DoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().pushReaction(PushReaction.DESTROY), ModBlockSetType.GLASS));
    public static final RegistryObject<Block> GLASS_TRAPDOOR = BLOCKS.register("glass_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASS).strength(0.3F).noOcclusion().isValidSpawn(ModBlocks::never), ModBlockSetType.GLASS));

    public static final RegistryObject<Block> REED = BLOCKS.register("reed", () -> new ReedBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> SWEET_BERRY_BUSH = BLOCKS.register("sweet_berry_bush", () -> new SweetBerryBush(BlockBehaviour.Properties.copy(Blocks.SWEET_BERRY_BUSH).strength(0.5F)));

    ///  Для встановлення блоку горючості  /////////////////////////////////////////////////////////////////////////////
    public static void registerFlammable() {
        IFireBlock fire = (IFireBlock) Blocks.FIRE;
        fire.softwind$setFlammable(ModBlocks.CLOTH.get(), 30, 60);
        fire.softwind$setFlammable(ModBlocks.REED.get(), 60, 100);
        fire.softwind$setFlammable(ModBlocks.SWEET_BERRY_BUSH.get(), 60, 100);
        //fire.softwind$setFlammable(Blocks.AIR, 4000, 4000);
    }

    ///  Методи правил /////////////////////////////////////////////////////////////////////////////////////////////////
    public static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos, EntityType<?> entity) {return false;}
    public static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {return false;}
}
