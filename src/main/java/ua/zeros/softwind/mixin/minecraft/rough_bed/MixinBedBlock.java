package ua.zeros.softwind.mixin.minecraft.rough_bed;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.ModProperties;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.item.ModItems;


@SuppressWarnings("ShadowModifiers")
@Mixin(BedBlock.class)
public class MixinBedBlock extends Block {

    @Shadow private final DyeColor color;

    public MixinBedBlock(Properties properties) {
        super(properties);
        this.color = DyeColor.BLACK;
    }

    // Setup default block state
    @Inject(method = "<init>", at = @At("TAIL"))
    private void init(DyeColor color, Properties properties, CallbackInfo ci) {
        BlockState state = this.defaultBlockState();
        this.registerDefaultState(state.setValue(ModProperties.VILLAGER, false));
    }

    // Change beds interact result
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    public void onUse(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (state.getValue(ModProperties.VILLAGER)) {
            if (level.isClientSide()) {
                player.displayClientMessage(Component.translatable("block." + SoftWind.MODID + ".rough_bed_interact"), true);
                cir.setReturnValue(InteractionResult.CONSUME);
            }
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }

    // Add new properties "Properties.VILLAGER" to BedBlock
    @Inject(method = "createBlockStateDefinition", at = @At("HEAD"), cancellable = true)
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(BedBlock.FACING, BedBlock.PART, BedBlock.OCCUPIED, ModProperties.VILLAGER);
        ci.cancel();
    }

    // Pick item on creative mode when pressed middle mouse button to block in world
    @SuppressWarnings("deprecation")
    @Override
    public @NotNull ItemStack getCloneItemStack(@NotNull BlockGetter blockGetter, @NotNull BlockPos pos, BlockState state) {
        if (state.getValue(ModProperties.VILLAGER)) {
            return new ItemStack(ModItems.ROUGH_BED.get());
        } else {
            if (this.color == DyeColor.RED) {
                return new ItemStack(Items.RED_BED);
            } else {
                return new ItemStack(this);
            }
        }
    }
}
