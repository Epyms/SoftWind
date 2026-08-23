package ua.zeros.softwind.mixin.minecraft.head_block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.PiglinWallSkullBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.WallSkullBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@Mixin(PiglinWallSkullBlock.class)
public class MixinPiglinWallSkullBlock  extends WallSkullBlock  {
    public MixinPiglinWallSkullBlock(SkullBlock.Type p_58101_, Properties p_58102_) {
        super(p_58101_, p_58102_);
    }

    public @NotNull VoxelShape getShape(BlockState p_261765_, BlockGetter p_261604_, BlockPos p_261948_, CollisionContext p_261889_) {
        return super.getShape(p_261765_, p_261604_, p_261948_, p_261889_);
    }
}
