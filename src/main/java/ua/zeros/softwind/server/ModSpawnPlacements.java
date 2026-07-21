package ua.zeros.softwind.server;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;

import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.animal.Duck;
import ua.zeros.softwind.entity.monster.NightmareChicken;
import ua.zeros.softwind.entity.monster.NightmareDuck;


@SuppressWarnings("deprecation")
public class ModSpawnPlacements {

    public static void onSpawnPlacementRegisterEvent(SpawnPlacementRegisterEvent event) {
        event.register(EntityType.SQUID, ModSpawnPlacements::checkSquidSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(EntityType.GIANT, ModSpawnPlacements::checkGiantSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntityType.DUCK.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModSpawnPlacements::checkDuckSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntityType.GRIZZLY_BEAR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);
        event.register(ModEntityType.PANDA_BEAR.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.OR);

        event.register(ModEntityType.NIGHTMARE_DUCK.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModSpawnPlacements::checkNightmareDuckSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(ModEntityType.NIGHTMARE_CHICKEN.get(), SpawnPlacements.Type.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModSpawnPlacements::checkNightmareChickenSpawnRules, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    public static boolean checkNightmareChickenSpawnRules(EntityType<NightmareChicken> entityType, ServerLevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        //        System.out.println("CAN CHICKEN SPAWN: " + canSpawn + " pos: " + blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ());
        return levelAccessor.getDifficulty() != Difficulty.PEACEFUL &&
                Monster.isDarkEnoughToSpawn(levelAccessor, blockPos, randomSource) &&
                !levelAccessor.canSeeSky(blockPos) && // щоб не бачила небо
                levelAccessor.getBlockState(blockPos).isAir() &&
                levelAccessor.getBlockState(blockPos.below()).isSolid() &&
                blockPos.getY() < 60 &&  // тільки не рівні печер
                randomSource.nextInt(50) == 0; // Зменшений шанс на спавн
    }

    public static boolean checkNightmareDuckSpawnRules(EntityType<NightmareDuck> entityType, ServerLevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        return levelAccessor.getDifficulty() != Difficulty.PEACEFUL &&
                Monster.isDarkEnoughToSpawn(levelAccessor, blockPos, randomSource) &&
                levelAccessor.canSeeSky(blockPos) &&
                levelAccessor.getFluidState(blockPos.below()).is(Fluids.WATER);
    }

    public static boolean checkDuckSpawnRules(EntityType<Duck> entityType, ServerLevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
//        System.out.println("checkDuckSpawnRules: " + levelAccessor.getFluidState(blockPos.below()).is(Fluids.WATER) + " pos: " + blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ());
        return levelAccessor.getFluidState(blockPos.below()).is(Fluids.WATER);
    }


    public static boolean checkGiantSpawnRules(EntityType<? extends Monster> entityType, ServerLevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        return Monster.checkMonsterSpawnRules(entityType, levelAccessor, mobSpawnType, blockPos, randomSource) && levelAccessor.canSeeSky(blockPos);
    }

    public static boolean checkSquidSpawnRules(EntityType<? extends WaterAnimal> entityType, LevelAccessor levelAccessor, MobSpawnType mobSpawnType, BlockPos blockPos, RandomSource randomSource) {
        int seaLevel = levelAccessor.getSeaLevel();
        int seaLevelOffset = seaLevel - 13;
        return blockPos.getY() >= seaLevelOffset && blockPos.getY() <= seaLevel && levelAccessor.getFluidState(blockPos.below()).is(FluidTags.WATER) && levelAccessor.getBlockState(blockPos.above()).is(Blocks.WATER);
//        System.out.printf("SQUID SPAWN TEST %s: minHeight: %s, maxHeight: %s, belowWater: %s, aboveWater: %s, pos: %s %s %s  \n", flag, minHeight, maxHeight, belowWater, aboveWater, blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }
}
