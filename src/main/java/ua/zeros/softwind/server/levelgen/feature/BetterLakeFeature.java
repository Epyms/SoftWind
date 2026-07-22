package ua.zeros.softwind.server.levelgen.feature;

import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.LakeDecorator;
import ua.zeros.softwind.tags.SwTags;

import java.util.Set;
import java.util.function.BiConsumer;

public class BetterLakeFeature extends Feature<BetterLakeConfiguration> {
    private static final BlockState AIR = Blocks.CAVE_AIR.defaultBlockState();

    public BetterLakeFeature(Codec<BetterLakeConfiguration> lakeConfig) {
        super(lakeConfig);
    }

    @SuppressWarnings("deprecation")
    public boolean place(FeaturePlaceContext<BetterLakeConfiguration> placeContext) {
        BlockPos originPos = placeContext.origin();
        WorldGenLevel worldgenlevel = placeContext.level();
        RandomSource randomsource = placeContext.random();
        BetterLakeConfiguration lakeConfig = placeContext.config();
        boolean singleBorder = lakeConfig.barrierRadius() <= 1.0F;

        BlockPos.MutableBlockPos mPos = originPos.mutable();

        if (originPos.getY() <= worldgenlevel.getMinBuildHeight() + 4) return false;

        originPos = originPos.below(4);
        int i = randomsource.nextInt(4) + 4;
        boolean[] lakeMask = new boolean[2048]; // 3D маска озера
        boolean[] lakeGroundMask = new boolean[3200]; // 3D маска поверхні озера зі збільшеною місткістю (20 * 20 * 8)

        // генерація еліпсоїда (витягнута сфера), як чаша озера
        for (int j = 0; j < i; ++j) {
            double radiusX = randomsource.nextDouble() * 6.0D + 3.0D; // ширина озера по X
            double radiusY = randomsource.nextDouble() * 4.0D + lakeConfig.depth(); // висота/глибина озера по Y
            double radiusZ = randomsource.nextDouble() * 6.0D + 3.0D; // довжина озера по Z

            // розрахунок центру озера
            double centerX = randomsource.nextDouble() * (16.0D - radiusX - 2.0D) + 1.0D + radiusX / 2.0D;
            double centerY = randomsource.nextDouble() * (8.0D - radiusY - 4.0D) + 2.0D + radiusY / 2.0D;
            double centerZ = randomsource.nextDouble() * (16.0D - radiusZ - 2.0D) + 1.0D + radiusZ / 2.0D;

            for (int x = 1; x < 15; ++x) {
                for (int z = 1; z < 15; ++z) {
                    for (int y = 1; y < 7; ++y) {
                        // розрахунок нормалізованої відстані від поточного (x, y, z) до центру
                        double dx = ((double) x - centerX) / (radiusX / 2.0D);
                        double dy = ((double) y - centerY) / (radiusY / 2.0D);
                        double dz = ((double) z - centerZ) / (radiusZ / 2.0D);

                        // Рівняння еліпсоїда: сума квадратів відносних відстаней
                        double distanceSq = dx * dx + dy * dy + dz * dz;
                        if (distanceSq < 1.0D) {
                            int index = (x * 16 + z) * 8 + y; // Перетворення 3D координат у лінійний індекс масиву маски
                            lakeMask[index] = true;
                        }
                    }
                }
            }

            // отримання позицій поверхні за межами води основного озера
            // радіус і розмір lakeGroundMask трішки збільшений, щоб можливо було навколо ставити блоки бар'єра
            for (int x = 1; x < 19; ++x) {
                for (int z = 1; z < 19; ++z) {
                    for (int y = 1; y < 7; ++y) {
                        // розрахунок нормалізованої відстані від поточного (x, y, z) до центру
                        double dx = ((double) x - (centerX + 2)) / (radiusX / 2.0D);
                        double dy = ((double) y -  centerY)      / (radiusY / 2.0D);
                        double dz = ((double) z - (centerZ + 2)) / (radiusZ / 2.0D);

                        // Рівняння еліпсоїда: сума квадратів відносних відстаней
                        double distanceSq = dx * dx + dy * dy + dz * dz;
                        // отримання псевдорандома, 0x7FFFFFFFFFFFFFFFL маска яка відсікає знаковий біт, щоб значення завжди були додатковими від 0 до 1
                        long noise = Mth.getSeed(mPos.set(originPos.getX() + x, originPos.getY() + y, originPos.getZ() + z));
                        // Агресивне перемішування бітів
                        noise ^= noise >>> 33;
                        noise *= 0xff51afd7ed558ccdL;
                        noise ^= noise >>> 33;
                        noise *= 0xc4ceb9fe1a85ec53L;
                        noise ^= noise >>> 33;
                        double value = (double) (noise & 0x7FFFFFFFFFFFFFFFL) / Long.MAX_VALUE;

                        double dist = value * lakeConfig.barrierRadius() + Math.max(lakeConfig.barrierRadius() / 2, 1.0F);
                        if (distanceSq >= 1.0D && distanceSq < dist) {
                            int index = (x * 20 + z) * 8 + y; // Перетворення 3D координат у лінійний індекс масиву маски
                            lakeGroundMask[index] = true;
                        }
                    }
                }
            }
        }

        ///  Перевіряє чи створювати озеро  ////////////////////////////////////////////////////////////////////////////
        Set<BlockPos> water = Sets.newHashSet();
        Set<BlockPos> waterSurface = Sets.newHashSet();
        BlockState fluidState = lakeConfig.fluid().getState(randomsource, originPos);
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                for (int y = 0; y < 8; ++y) {
                    boolean flag = !lakeMask[(x * 16 + z) * 8 + y] && (x < 15 && lakeMask[((x + 1) * 16 + z) * 8 + y] || x > 0 && lakeMask[((x - 1) * 16 + z) * 8 + y] || z < 15 && lakeMask[(x * 16 + z + 1) * 8 + y] || z > 0 && lakeMask[(x * 16 + (z - 1)) * 8 + y] || y < 7 && lakeMask[(x * 16 + z) * 8 + y + 1] || y > 0 && lakeMask[(x * 16 + z) * 8 + (y - 1)]);
                    if (flag) {
                        BlockPos offsetPos = originPos.offset(x, y, z);
                        BlockState blockState = worldgenlevel.getBlockState(offsetPos);
                        if (y >= 4 && blockState.liquid()) {
                            return false;
                        }

                        if (y < 4 && !blockState.isSolid() && worldgenlevel.getBlockState(offsetPos) != fluidState) {
                            return false;
                        }

                        // Скасовує генерацію посеред заморожених водойм
                        if (blockState.is(Blocks.ICE)) {
                            return false;
                        }
                    }
                }
            }
        }

        ///  Заливає озеро водою та заміняє блоки з верху поверхні води на повітря  ///////////////////////////////////
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                for (int y = 0; y < 8; ++y) {
                    if (lakeMask[(x * 16 + z) * 8 + y]) {
                        BlockPos offsetPos = originPos.offset(x, y, z);
                        if (this.canReplaceBlock(worldgenlevel.getBlockState(offsetPos))) {
                            boolean isAir = y >= 4;
                            worldgenlevel.setBlock(offsetPos, isAir ? AIR : fluidState, 2);

                            BlockPos abovePos = offsetPos.above();
                            if (isAir && worldgenlevel.getBlockState(abovePos).is(Blocks.SNOW)) {
                                worldgenlevel.setBlock(abovePos, AIR, 2);
                            } else {
                                water.add(offsetPos);
                                // перевірка чи це поверхня озера
                                // АБО блок води, над яким у масці стоїть повітря (y >= 4)
                                if (y == 3 || !lakeMask[(x * 16 + z) * 8 + (y + 1)]) {
                                    waterSurface.add(offsetPos);
                                }
                            }
                        }
                    }
                }
            }
        }

        ///  Встановлення блоків бар'єра озера  ////////////////////////////////////////////////////////////////////////
        Set<BlockPos> ground = Sets.newHashSet();
        BlockState barrierState = lakeConfig.barrier().getState(randomsource, originPos);
        BlockState surfaceState = lakeConfig.surface().getState(randomsource, originPos);


        // встановлення блоків бар'єра озера
        // створення бар'єра в один блок за модифікованим ванільним алгоритмом
        // TODO об'єднати з наступним циклом, забагато циклів для одної й тієї ж дії
        if (singleBorder && !barrierState.isAir() && !surfaceState.isAir()) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    for (int y = 0; y < 8; ++y) {
                        boolean isEdge = !lakeMask[(x * 16 + z) * 8 + y] && (
                                x < 15 && lakeMask[((x + 1) * 16 + z) * 8 + y] ||
                                x > 0  && lakeMask[((x - 1) * 16 + z) * 8 + y] ||
                                z < 15 && lakeMask[(x * 16 + z + 1) * 8 + y]   ||
                                z > 0  && lakeMask[(x * 16 + (z - 1)) * 8 + y] ||
                                y < 7  && lakeMask[(x * 16 + z) * 8 + y + 1]   ||
                                y > 0  && lakeMask[(x * 16 + z) * 8 + (y - 1)]
                        );

                        // 2. Блок є дном (знаходиться під водою): у цій точці НЕМАЄ води, але прямо НАД нею (y + 1) у масці Є вода
                        boolean isBottom = !lakeMask[(x * 16 + z) * 8 + y] && (y < 3 && lakeMask[(x * 16 + z) * 8 + (y + 1)]);

                        if ((isEdge || isBottom) && (y < 4 || randomsource.nextInt(2) != 0)) {
                            BlockPos offsetPos = originPos.offset(x, y, z);

                            BlockState blockState = worldgenlevel.getBlockState(offsetPos);
                            if (blockState.isSolid() && !blockState.is(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE) && !blockState.is(Blocks.ICE)) {
                                // визначення чи знаходиться зверху повітря, якщо ні, то використовувати блок поверхні дна озера

                                BlockPos abovePos = offsetPos.above();
                                BlockState aboveState = worldgenlevel.getBlockState(abovePos);
                                boolean hasBlockAbove = aboveState.liquid() || aboveState.isSolid();
                                worldgenlevel.setBlock(offsetPos, hasBlockAbove ? surfaceState : barrierState, 2);
                                if (aboveState.is(Blocks.SNOW) && barrierState.is(SwTags.STOP_FREEZING)) {
                                    worldgenlevel.setBlock(abovePos, Blocks.AIR.defaultBlockState(), 2);
                                }
//                                this.markAboveForPostProcessing(worldgenlevel, offsetPos);
                            }
                        }
                    }
                }
            }
        }

        // модифікований алгоритм з розширеною (більше за 1.0) зоною бар'єрів та ширшою зоною циклу 20x20x8
        if (!barrierState.isAir() && !surfaceState.isAir()) {
            for (int x = 0; x < 20; ++x) {
                for (int z = 0; z < 20; ++z) {
                    for (int y = 0; y < 8; ++y) {

                        // TODO початок об'єднання з попереднім циклом
//                        if (x < 16 && z < 16) {
//                            boolean flag2 = !lakeMask[(x * 16 + z) * 8 + y] && (x < 15 && lakeMask[((x + 1) * 16 + z) * 8 + y] || x > 0 && lakeMask[((x - 1) * 16 + z) * 8 + y] || z < 15 && lakeMask[(x * 16 + z + 1) * 8 + y] || z > 0 && lakeMask[(x * 16 + (z - 1)) * 8 + y] || y < 7 && lakeMask[(x * 16 + z) * 8 + y + 1] || y > 0 && lakeMask[(x * 16 + z) * 8 + (y - 1)]);
//                            if (flag2 && (y < 4 || randomsource.nextInt(2) != 0)) {
//
//                            }
//
//                        }

                        if (lakeGroundMask[(x * 20 + z) * 8 + y]) {
                            BlockPos offsetPos = originPos.offset(x - 2, y, z - 2);

                            BlockState blockState = worldgenlevel.getBlockState(offsetPos);
                            if (worldgenlevel.hasChunkAt(offsetPos) && blockState.isSolid() && !blockState.is(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE) && !blockState.is(Blocks.ICE)) {
                                // визначення чи знаходиться зверху повітря, якщо ні, то використовувати блок поверхні дна озера

                                BlockPos abovePos = offsetPos.above();
                                BlockState aboveState = worldgenlevel.getBlockState(abovePos);
                                boolean hasBlockAbove = aboveState.liquid() || aboveState.isSolid();
                                if (!hasBlockAbove) ground.add(abovePos);

                                worldgenlevel.setBlock(offsetPos, hasBlockAbove ? surfaceState : barrierState, 2);
                                if (aboveState.is(Blocks.SNOW) && barrierState.is(SwTags.STOP_FREEZING)) {
                                    worldgenlevel.setBlock(abovePos, Blocks.AIR.defaultBlockState(), 2);
                                }

//                                this.markAboveForPostProcessing(worldgenlevel, offsetPos);
                            }
                        }
                    }
                }
            }
        }

        waterSurface.forEach(blockPos -> {
            for (int y = 0; y < 8; ++y) {
                if (worldgenlevel.getBlockState(blockPos).is(Blocks.WATER) && worldgenlevel.getBlockState(blockPos.below(y)).isSolid()) {
                    worldgenlevel.setBlock(blockPos.below(y), surfaceState, 2);
                    break;
                }
            }
        });

        ///  Декоратори  ///////////////////////////////////////////////////////////////////////////////////////////////
        BiConsumer<BlockPos, BlockState> decoratorSetter = (blockPos, blockState) -> worldgenlevel.setBlock(blockPos, blockState, 2);
        LakeDecorator.Context decoratorContext = new LakeDecorator.Context(worldgenlevel, decoratorSetter, randomsource, water, waterSurface, ground);
        lakeConfig.decorators().forEach(lakeDecorator -> lakeDecorator.place(decoratorContext));

        ///  Заморожує воду на поверхні у холодних біомах  /////////////////////////////////////////////////////////////
        if (lakeConfig.freezeSurface() && fluidState.getFluidState().is(FluidTags.WATER)) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    BlockPos offsetPos = originPos.offset(x, 4, z);
                    if (worldgenlevel.getBiome(offsetPos).value().shouldFreeze(worldgenlevel, offsetPos, false) && this.canReplaceBlock(worldgenlevel.getBlockState(offsetPos))) {
                        worldgenlevel.setBlock(offsetPos, Blocks.ICE.defaultBlockState(), 2);
                    }
                }
            }
        }
        return true;
    }

    private boolean canReplaceBlock (BlockState blockState) {
        return !blockState.is(BlockTags.FEATURES_CANNOT_REPLACE);
    }
}