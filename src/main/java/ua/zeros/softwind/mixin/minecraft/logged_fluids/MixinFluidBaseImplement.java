package ua.zeros.softwind.mixin.minecraft.logged_fluids;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.enums.FluidLoggedType;
import ua.zeros.softwind.interfaces.ISimpleFluidloggedBlock;
import ua.zeros.softwind.server.ModBlockStateProperties;


@Mixin({
        SlabBlock.class,
        StairBlock.class,
        WallBlock.class
})
public class MixinFluidBaseImplement extends Block implements ISimpleFluidloggedBlock {
    @SuppressWarnings("DataFlowIssue") public MixinFluidBaseImplement() { super(null); }

    @Inject(method = "<init>*", at = @At("RETURN"))
    public void init(CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(ModBlockStateProperties.FLUIDLOGGED, FluidLoggedType.EMPTY));
    }

    @ModifyArg(method = "<init>*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static Properties modifyProperties(BlockBehaviour.Properties properties) {
        return properties.lightLevel((blockState) -> blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getLightLevel());
    }

    @Inject(method = "createBlockStateDefinition", at = @At("RETURN"))
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateBuilder, CallbackInfo ci) {
        stateBuilder.add(ModBlockStateProperties.FLUIDLOGGED);
    }

    @SuppressWarnings("deprecation")
    @Inject(method = "getFluidState", at = @At("HEAD"), cancellable = true)
    public void getFluidState(BlockState blockState, CallbackInfoReturnable<FluidState> cir) {
        Fluid fluid = blockState.getValue(ModBlockStateProperties.FLUIDLOGGED).getFluid();
        cir.setReturnValue(fluid != Fluids.EMPTY ? ((FlowingFluid)fluid).getSource(false) : super.getFluidState(blockState));
    }
}
