package ua.zeros.softwind.mixin.minecraft.spawner;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.ISpawner;
import ua.zeros.softwind.server.ModBlockStateProperties;

@SuppressWarnings({"NullableProblems", "deprecation"})
@Mixin(SpawnerBlock.class)
public class MixinSpawnerBlock extends Block {

    public MixinSpawnerBlock(Properties properties) { super(properties);}

    @Inject(method = "<init>", at = @At("TAIL"))
    public void init(BlockBehaviour.Properties properties, CallbackInfo ci) {
        BlockState state = this.defaultBlockState();
        this.registerDefaultState(state.setValue(ModBlockStateProperties.INFINITY_SPAWNER, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ModBlockStateProperties.INFINITY_SPAWNER);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack main = player.getItemInHand(InteractionHand.MAIN_HAND);
        if (main.is(Items.NETHER_STAR) && !level.getBlockState(pos).getValue(ModBlockStateProperties.INFINITY_SPAWNER)) {
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(ModBlockStateProperties.INFINITY_SPAWNER, true), 3);
                BlockEntity blockEntity = level.getBlockEntity(pos);
                if (blockEntity instanceof SpawnerBlockEntity spawnerBlockEntity) {
                    if (spawnerBlockEntity.getSpawner() instanceof ISpawner iSpawner) {
                        iSpawner.softwind$setInfinity((ServerLevel) level, pos);
                    }
                }
                if (!player.isCreative()) main.grow(-1);
                level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
//            level.playSound(player, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        }
        return super.use(state, level, pos, player, hand, hit);
    }
}
