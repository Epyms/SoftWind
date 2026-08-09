package ua.zeros.softwind.mixin.minecraft.crossbow;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BlockItem.class)
public interface BlockItemPlaceStateAccessor {
    @Invoker("getPlacementState")
    BlockState getStateForPlacement(BlockPlaceContext placeContext);

    @Invoker("getPlaceSound")
    SoundEvent getSoundPlace(BlockState blockState);
}
