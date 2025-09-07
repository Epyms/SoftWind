package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.client.ClientHooks;
import ua.zeros.softwind.client.ModSoundEvents;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class EnderLensBlock extends Block {
    public EnderLensBlock(Properties properties) { super(properties); }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (level.isClientSide) {
            ClientHooks.openEnderLensScreen(blockPos);
        } else {
            Vec3 pos = blockPos.getCenter();
            level.playSound(null, pos.x(), pos.y(), pos.z(), ModSoundEvents.ENDERMAN_TELEPORT.get(), SoundSource.BLOCKS, 0.5F, level.random.nextFloat() * 0.1F + 0.9F);
        }
        return InteractionResult.SUCCESS;
    }
}
