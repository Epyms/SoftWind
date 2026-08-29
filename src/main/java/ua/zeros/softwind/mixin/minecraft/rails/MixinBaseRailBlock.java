package ua.zeros.softwind.mixin.minecraft.rails;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.MinecartFurnace;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.extensions.IForgeBaseRailBlock;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.Config;

/// Збільшує максимальну швидкість вагонетки на рейках
@Mixin(BaseRailBlock.class)
public abstract class MixinBaseRailBlock implements IForgeBaseRailBlock {
    @Override
    public float getRailMaxSpeed(BlockState state, Level level, BlockPos pos, AbstractMinecart cart) {
        if (cart instanceof MinecartFurnace) return cart.isInWater() ? 0.15f : Config.MINECART_MAX_SPEED.get().floatValue();
        else return cart.isInWater() ? 0.2f : Config.MINECART_MAX_SPEED.get().floatValue();
    }
}
