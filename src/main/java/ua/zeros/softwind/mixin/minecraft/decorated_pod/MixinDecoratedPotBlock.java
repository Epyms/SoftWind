package ua.zeros.softwind.mixin.minecraft.decorated_pod;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DecoratedPotBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

// Прибирає вспливаючий текст "Tooltip" коли наводиться мишка на предмет в інвентарі
@ParametersAreNonnullByDefault
@Mixin(DecoratedPotBlock.class)
public class MixinDecoratedPotBlock extends Block {

    public MixinDecoratedPotBlock(Properties properties) { super(properties); }

//    @Override
//    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
//        FluidState fluidstate = blockPlaceContext.getLevel().getFluidState(blockPlaceContext.getClickedPos());
//        return this.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, blockPlaceContext.getHorizontalDirection()).setValue(BlockStateProperties.WATERLOGGED, fluidstate.getType() == Fluids.WATER).setValue(BlockStateProperties.CRACKED, true);
//    }

    @Override
    public void playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
        super.playerWillDestroy(level, blockPos, blockState, player);
    }

    // Прибирає вспливаючий текст "Tooltip" коли наводиться мишка на предмет в інвентарі
    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable BlockGetter blockGetter, List<Component> componentList, TooltipFlag tooltipFlag) {}
}
