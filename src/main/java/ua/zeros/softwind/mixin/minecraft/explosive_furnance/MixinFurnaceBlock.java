package ua.zeros.softwind.mixin.minecraft.explosive_furnance;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.interfaces.IFurnace;

/// Пічка додатково вибухатиме коли зруйнована вибухом, якщо у ній є потрібне паливо
@Mixin(FurnaceBlock.class)
public class MixinFurnaceBlock extends Block {

    public MixinFurnaceBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void onBlockExploded(BlockState state, Level level, BlockPos pos, Explosion explosion) {
        if (!level.isClientSide) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof IFurnace furnace) {
                furnace.sw$explode();
            }
        }
        super.onBlockExploded(state, level, pos, null);
    }
}
