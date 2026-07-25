package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PlayerPressurePlateBlock extends PressurePlateBlock {
    public PlayerPressurePlateBlock(Properties properties, BlockSetType blockSetType) {
        super(Sensitivity.MOBS, properties, blockSetType);
    }

    protected int getSignalStrength(Level level, BlockPos blockPos) {
        return getEntityCount(level, TOUCH_AABB.move(blockPos), Player.class) > 0 ? 15 : 0;
    }
}