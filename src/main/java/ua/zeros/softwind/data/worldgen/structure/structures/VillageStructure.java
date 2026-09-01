package ua.zeros.softwind.data.worldgen.structure.structures;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.*;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.*;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.data.worldgen.structure.SwStructureType;
import ua.zeros.softwind.server.ServerUtils;
import ua.zeros.softwind.server.levelgen.pools.LimitedPoolElement;

import java.util.Optional;

@SuppressWarnings("NullableProblems")
public class VillageStructure extends Structure {
    public static final Codec<VillageStructure> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            settingsCodec(instance),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.townCentersPool)
    ).apply(instance, VillageStructure::new));

    private final Holder<StructureTemplatePool> townCentersPool;

    public VillageStructure(StructureSettings structureSettings, Holder<StructureTemplatePool> townCentersPool) {
//        super(new StructureSettings(structureSettings.biomes(), structureSettings.spawnOverrides(), structureSettings.step(), TerrainAdjustment.BEARD_BOX));
        super(new StructureSettings(structureSettings.biomes(), structureSettings.spawnOverrides(), structureSettings.step(), TerrainAdjustment.NONE));

        this.townCentersPool = townCentersPool;
    }

    @Override
    protected @NotNull Optional<GenerationStub> findGenerationPoint(@NotNull GenerationContext context) {
        Rotation rotation = Rotation.getRandom(context.random());
        BlockPos blockpos = this.getLowestYIn5by5BoxOffset7Blocks(context, rotation);


//      генерувати структуру тільки на потрібній відстані від центру світу
        int farlandsStart = ServerUtils.getFarlandsStart();
        boolean validDistance = Mth.abs(blockpos.getX()) > farlandsStart && Mth.abs(blockpos.getZ()) > farlandsStart;
        return blockpos.getY() < 60 || !validDistance ? Optional.empty() :
                CustomJigsawPlacement.addPieces(
                context,
                this.townCentersPool,            // Стартовий пул (наш town_centers)
                Optional.empty(),                // Ім'я стартового пазла (якщо empty, шукає перший ліпший)
                context.random().nextInt(2, 6),  // Глибина генерації (скільки кроків розгалуження робити від центру)
                blockpos,                        // Початкова позиція блоку
                true,                            // Чи занурювати в землю для підлаштування під ландшафт (useExpansionHack)
                Optional.empty(),                // Опціонально: фіксована висота
                80                               // Радіус генерації (max_distance_from_center)
        );
    }


    public void afterPlace(WorldGenLevel worldGenLevel, StructureManager structureManager, ChunkGenerator chunkGenerator, RandomSource randomSource, BoundingBox chunkBox, ChunkPos chunkPos, PiecesContainer piecesContainer) {
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int minBuildHeight = worldGenLevel.getMinBuildHeight();

        for (StructurePiece piece : piecesContainer.pieces()) {
            BoundingBox pieceBox = piece.getBoundingBox();

            // Якщо це не Лімітований елемент скіп
            if (!(piece instanceof PoolElementStructurePiece poolElementStructurePiece)) continue;
            if (!(poolElementStructurePiece.getElement() instanceof LimitedPoolElement)) continue;

            // перевірка чи знаходиться в межах чанку, який зараз обробляється
            if (!pieceBox.intersects(chunkBox)) continue;

            // зона перетину між цим будинком і поточним чанком
            int minX = Math.max(chunkBox.minX(), pieceBox.minX());
            int maxX = Math.min(chunkBox.maxX(), pieceBox.maxX());
            int minZ = Math.max(chunkBox.minZ(), pieceBox.minZ());
            int maxZ = Math.min(chunkBox.maxZ(), pieceBox.maxZ());

            int startY = pieceBox.minY();

            for (int x = minX; x <= maxX; ++x) {
                for (int z = minZ; z <= maxZ; ++z) {
                    mutableBlockPos.set(x, startY, z);
                    if (!worldGenLevel.isEmptyBlock(mutableBlockPos)) {
                        for (int y = startY - 1; y > minBuildHeight; --y) {
                            mutableBlockPos.setY(y);
                            if (!worldGenLevel.isEmptyBlock(mutableBlockPos) && !worldGenLevel.getBlockState(mutableBlockPos).liquid()) {
                                break;
                            }
                            worldGenLevel.setBlock(mutableBlockPos, Blocks.COBBLESTONE.defaultBlockState(), 2);
                        }
                    }
                }
            }
        }
    }

    @Override
    public @NotNull StructureType<?> type() {
        return SwStructureType.VILLAGE;
    }
}
