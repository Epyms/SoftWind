package ua.zeros.softwind.mixin.minecraft.rough_bed;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.item.ModItems;

import static net.minecraft.world.level.block.BedBlock.getConnectedDirection;


@SuppressWarnings("ShadowModifiers")
@Mixin(BedBlock.class)
public class MixinBedBlock extends Block {
    @Unique private static final VoxelShape BASE = Block.box(0.0D, 5.0D, 0.0D, 16.0D, 9.0D, 16.0D);
    @Unique private static final VoxelShape VILLAGER_SHAPE_NORTH = Shapes.or(BASE, Block.box(1.0D, 0.0D, 1.0D, 15.0D, 5.0D, 16.0D));
    @Unique private static final VoxelShape VILLAGER_SHAPE_SOUTH = Shapes.or(BASE, Block.box(1.0D, 0.0D, 0.0D, 15.0D, 5.0D, 15.0D));
    @Unique private static final VoxelShape VILLAGER_SHAPE_WEST = Shapes.or(BASE, Block.box(1.0D, 0.0D, 1.0D, 16.0D, 5.0D, 15.0D));
    @Unique private static final VoxelShape VILLAGER_SHAPE_EAST = Shapes.or(BASE, Block.box(0.0D, 0.0D, 1.0D, 15.0D, 5.0D, 15.0D));


    @Shadow private final DyeColor color;

    public MixinBedBlock(Properties properties) {
        super(properties);
        this.color = DyeColor.BLACK;
    }

    // Setup default block state
    @Inject(method = "<init>", at = @At("TAIL"))
    private void init(DyeColor color, Properties properties, CallbackInfo ci) {
        BlockState state = this.defaultBlockState();
        this.registerDefaultState(state.setValue(ModBlockStateProperties.VILLAGER, false));
    }

    // Change beds interact result
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    public void onUse(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (!level.isClientSide() && state.getValue(ModBlockStateProperties.VILLAGER)) {
            player.displayClientMessage(Component.translatable("block." + SoftWind.MODID + ".rough_bed_interact"), true);
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }

    // Add new properties "Properties.VILLAGER" to BedBlock
    @Inject(method = "createBlockStateDefinition", at = @At("HEAD"), cancellable = true)
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(BedBlock.FACING, BedBlock.PART, BedBlock.OCCUPIED, ModBlockStateProperties.VILLAGER);
        ci.cancel();
    }

    // Pick item on creative mode when pressed middle mouse button to block in world
    @SuppressWarnings("deprecation")
    @Override
    public @NotNull ItemStack getCloneItemStack(@NotNull BlockGetter blockGetter, @NotNull BlockPos pos, BlockState state) {
        if (state.getValue(ModBlockStateProperties.VILLAGER)) {
            return new ItemStack(ModItems.ROUGH_BED.get());
        } else {
            if (this.color == DyeColor.YELLOW) {
                return new ItemStack(Items.YELLOW_BED);
            } else {
                return new ItemStack(this);
            }
        }
    }

    @Inject(method = "getShape", at = @At("HEAD"), cancellable = true)
    public void getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext, CallbackInfoReturnable<VoxelShape> cir) {
        if (blockState.getValue(ModBlockStateProperties.VILLAGER)) {
            Direction direction = getConnectedDirection(blockState).getOpposite();
            cir.setReturnValue(switch (direction) {
                case NORTH -> VILLAGER_SHAPE_NORTH;
                case SOUTH -> VILLAGER_SHAPE_SOUTH;
                case WEST -> VILLAGER_SHAPE_WEST;
                default -> VILLAGER_SHAPE_EAST;
            });
        }
    }

    /// Змінює звук ламання блока
    @Override @SuppressWarnings("deprecation")
    public @NotNull SoundType getSoundType(@NotNull BlockState blockState) {
        if (blockState.getValue(ModBlockStateProperties.VILLAGER))
            return SoundType.GRASS;
        return super.getSoundType(blockState);
    }
}
