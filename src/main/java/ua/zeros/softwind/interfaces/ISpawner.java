package ua.zeros.softwind.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

public interface ISpawner {
    void softwind$setInfinity(ServerLevel serverLevel, BlockPos blockPos);
}
