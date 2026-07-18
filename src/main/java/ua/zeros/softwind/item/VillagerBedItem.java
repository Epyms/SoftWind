package ua.zeros.softwind.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.SoftWind;

public class VillagerBedItem extends BlockItem {

    public VillagerBedItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected boolean placeBlock(BlockPlaceContext context, BlockState state) {
        return context.getLevel().setBlock(context.getClickedPos(), state.setValue(ModBlockStateProperties.VILLAGER, true), 26);
    }

    @Override
    public @NotNull String getDescriptionId() {
        return "item." + SoftWind.MODID + ".rough_bed";
    }
}
