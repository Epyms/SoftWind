package ua.zeros.softwind.mixin.minecraft.disable_waterlogging;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.interfaces.ISimpleFluidloggedBlock;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.tags.SwTags;

import javax.annotation.Nullable;

/// Вимикає розміщення види в блоці якщо є тег DISABLE_WATERLOGGING
@Mixin(BlockItem.class)
public abstract class MixinBlockItem {
    @Shadow @Nullable protected abstract BlockState getPlacementState(BlockPlaceContext placeContext);

    @Redirect(method = "place", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;getPlacementState(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/level/block/state/BlockState;"))
    public BlockState place(BlockItem instance, BlockPlaceContext placeContext) {
        BlockState placeState = this.getPlacementState(placeContext);
        if (placeState == null) return placeState;

        if (placeState.is(SwTags.DISABLE_WATERLOGGING)) {
            if (placeState.getBlock() instanceof SimpleWaterloggedBlock) {
                placeState = placeState.setValue(BlockStateProperties.WATERLOGGED, false);
            }
            if (placeState.getBlock() instanceof ISimpleFluidloggedBlock) {
                placeState = placeState.setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY);
            }
        }

        return placeState;
    }
}
