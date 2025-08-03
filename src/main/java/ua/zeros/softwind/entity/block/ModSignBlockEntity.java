package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;

public class ModSignBlockEntity extends SignBlockEntity {
    public ModSignBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.SIGN.get(), blockPos, blockState);
    }
}
