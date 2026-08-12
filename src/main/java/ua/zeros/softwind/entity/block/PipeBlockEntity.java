package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.entity.ModBlockEntityType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PipeBlockEntity extends BlockEntity {
    private final List<ItemStack> items = new ArrayList<>();
    private UUID networkId;

    public PipeBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.PIPE.get(), blockPos, blockState);
    }
}
