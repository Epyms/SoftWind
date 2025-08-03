package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;

public class ModHangingSignBlockEntity extends SignBlockEntity {
    public ModHangingSignBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.HANGING_SIGN.get(), blockPos, blockState);
    }

    @Override
    public int getTextLineHeight() { return 9; }

    @Override
    public int getMaxTextLineWidth() {
        return 60;
    }
}
