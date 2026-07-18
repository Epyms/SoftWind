package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.server.ModBlockStateProperties;

// Додає механіку зупинки росту для ліан обрізаючи їх ножицями
@SuppressWarnings({"NullableProblems", "deprecation"})
@Mixin(VineBlock.class)
public class MixinVineBlock extends Block {
    public MixinVineBlock(Properties properties) {super(properties);}

    @Unique
    private static final BooleanProperty SW$CAN_SPREAD = ModBlockStateProperties.DO_VINES_SPREAD;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init (Properties properties, CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(SW$CAN_SPREAD, true));
    }

    @Inject(method = "createBlockStateDefinition", at = @At("RETURN"))
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockBlockStateBuilder, CallbackInfo ci) {
        blockBlockStateBuilder.add(SW$CAN_SPREAD);
    }

    @Inject(method = "randomTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"), cancellable = true)
    public void randomTick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource, CallbackInfo ci) {
        if (blockState.hasProperty(SW$CAN_SPREAD) && !blockState.getValue(SW$CAN_SPREAD)) {
            ci.cancel();
        }
    }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        ItemStack itemStack = interactionHand == InteractionHand.MAIN_HAND ? player.getMainHandItem() : player.getOffhandItem();
        if (itemStack.getItem() instanceof ShearsItem) {
            if (blockState.hasProperty(SW$CAN_SPREAD) && blockState.getValue(SW$CAN_SPREAD)) {
                if (!level.isClientSide) {
                    itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(interactionHand));
                    level.setBlock(blockPos, blockState.setValue(SW$CAN_SPREAD, false), 3);
                    level.playSound(null, blockPos, SoundEvents.SHEEP_SHEAR, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return InteractionResult.CONSUME;
    }
}
