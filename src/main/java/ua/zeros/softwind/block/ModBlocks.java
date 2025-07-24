package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.interfaces.minecraft.IFireBlock;

@SuppressWarnings({"unused", "SameParameterValue"})
public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SoftWind.MODID);

    //public static final RegistryObject<Block> BILLBOARD_BLOCK = BLOCKS.register("billboard_block", () -> new BillboardBlock(BlockBehaviour.Properties.of()));
    public static final RegistryObject<Block> CLOTH = BLOCKS.register("cloth", () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL)));

    public static final RegistryObject<Block> SWEET_BERRY_BUSH = BLOCKS.register("sweet_berry_bush", () -> new SweetBerryBush(BlockBehaviour.Properties.copy(Blocks.SWEET_BERRY_BUSH).strength(0.5F)));


    ///  Для встановлення блоку горючості  /////////////////////////////////////////////////////////////////////////////
    public static void registerFlammable() {
        IFireBlock fire = (IFireBlock) Blocks.FIRE;
        fire.softwind$setFlammable(ModBlocks.CLOTH.get(), 100, 1);
        fire.softwind$setFlammable(ModBlocks.SWEET_BERRY_BUSH.get(), 100, 1);
        //fire.softwind$setFlammable(Blocks.AIR, 4000, 4000);
    }

    ///  Методи правил /////////////////////////////////////////////////////////////////////////////////////////////////
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos, EntityType<?> entity) {return false;}
    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {return false;}
}
