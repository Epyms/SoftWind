package ua.zeros.softwind.mixin.minecraft.sweet_berry_bush;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

// Вимикає саджання ванільного куща солодких ягід
@SuppressWarnings("NullableProblems")
@Mixin(SweetBerryBushBlock.class)
public class MixinSweetBerryBushBlock extends BushBlock {

    public MixinSweetBerryBushBlock(Properties properties) { super(properties);}

    @Override
    public boolean canSurvive(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        return false;
    }
}
