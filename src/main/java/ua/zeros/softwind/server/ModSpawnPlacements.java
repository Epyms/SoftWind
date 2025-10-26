package ua.zeros.softwind.server;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.WaterAnimal;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;


// TODO дописати спавн для спрутів
@SuppressWarnings("deprecation")
public class ModSpawnPlacements {

    public static void onSpawnPlacementRegisterEvent(SpawnPlacementRegisterEvent event) {
        event.register(EntityType.SQUID, ModSpawnPlacements::checkSquidSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    public static boolean checkSquidSpawnRules(EntityType<? extends WaterAnimal> entityType, LevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        int i = levelAccessor.getSeaLevel();
        int j = i - 13;

        boolean minHeight = blockPos.getY() >= j;
        boolean maxHeight = blockPos.getY() <= i;
        boolean belowWater = levelAccessor.getFluidState(blockPos.below()).is(FluidTags.WATER);
        boolean aboveWater = levelAccessor.getBlockState(blockPos.above()).is(Blocks.WATER);

        System.out.printf("SQUID SPAWN TEST: minHeight: %s, maxHeight: %s, belowWater: %s, aboveWater: %s \n", minHeight, maxHeight, belowWater, aboveWater);

        return blockPos.getY() >= j && blockPos.getY() <= i && levelAccessor.getFluidState(blockPos.below()).is(FluidTags.WATER) && levelAccessor.getBlockState(blockPos.above()).is(Blocks.WATER);
    }
}
