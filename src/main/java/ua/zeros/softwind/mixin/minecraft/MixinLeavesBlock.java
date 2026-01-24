package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.Config;

// Регулює затінення блоків листя
@SuppressWarnings({"deprecation", "NullableProblems"})
@Mixin(LeavesBlock.class)
public class MixinLeavesBlock extends Block {
    public MixinLeavesBlock(Properties properties) { super(properties); }

    @Override
    public float getShadeBrightness(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return Config.LEAVES_AMBIENT_OCCLUSION.get().floatValue();
    }
}
