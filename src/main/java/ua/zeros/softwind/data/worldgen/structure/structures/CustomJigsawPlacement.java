package ua.zeros.softwind.data.worldgen.structure.structures;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.Util;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.JigsawBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pools.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.apache.commons.lang3.mutable.MutableObject;
import org.slf4j.Logger;
import ua.zeros.softwind.mixin.minecraft.StructureTemplatePoolAccessor;
import ua.zeros.softwind.server.levelgen.pools.LimitedPoolElement;

import java.util.*;

@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class CustomJigsawPlacement {
    static final Logger LOGGER = LogUtils.getLogger();

    public static Optional<Structure.GenerationStub> addPieces(Structure.GenerationContext context, Holder<StructureTemplatePool> poolHolder, Optional<ResourceLocation> resourceLocation, int generationDepth, BlockPos blockPos, boolean useExpansionHack, Optional<Heightmap.Types> optionalHeightMapTypes, int maxDistanceFromCenter) {
        RegistryAccess registryaccess = context.registryAccess();
        ChunkGenerator chunkgenerator = context.chunkGenerator();
        StructureTemplateManager structuretemplatemanager = context.structureTemplateManager();
        LevelHeightAccessor levelheightaccessor = context.heightAccessor();
        WorldgenRandom worldgenrandom = context.random();
        Registry<StructureTemplatePool> registry = registryaccess.registryOrThrow(Registries.TEMPLATE_POOL);
        Rotation rotation = Rotation.getRandom(worldgenrandom);
        StructureTemplatePool structuretemplatepool = poolHolder.value();
        StructurePoolElement structurepoolelement = structuretemplatepool.getRandomTemplate(worldgenrandom);
        if (structurepoolelement == EmptyPoolElement.INSTANCE) {
            return Optional.empty();
        } else {
            BlockPos blockpos;
            if (resourceLocation.isPresent()) {
                ResourceLocation resourcelocation = resourceLocation.get();
                Optional<BlockPos> optional = getRandomNamedJigsaw(structurepoolelement, resourcelocation, blockPos, rotation, structuretemplatemanager, worldgenrandom);
                if (optional.isEmpty()) {
                    LOGGER.error("No starting jigsaw {} found in start pool {}", resourcelocation, poolHolder.unwrapKey().map((poolResourceKey) -> poolResourceKey.location().toString()).orElse("<unregistered>"));
                    return Optional.empty();
                }

                blockpos = optional.get();
            } else {
                blockpos = blockPos;
            }

            Vec3i vec3i = blockpos.subtract(blockPos);
            BlockPos piecePos = blockPos.subtract(vec3i);
            PoolElementStructurePiece poolElementStructurePiece = new PoolElementStructurePiece(structuretemplatemanager, structurepoolelement, piecePos, structurepoolelement.getGroundLevelDelta(), rotation, structurepoolelement.getBoundingBox(structuretemplatemanager, piecePos, rotation));
            BoundingBox boundingbox = poolElementStructurePiece.getBoundingBox();
            int x = (boundingbox.maxX() + boundingbox.minX()) / 2;
            int z = (boundingbox.maxZ() + boundingbox.minZ()) / 2;
            int y = optionalHeightMapTypes.map(types -> blockPos.getY() + chunkgenerator.getFirstFreeHeight(x, z, types, levelheightaccessor, context.randomState())).orElseGet(piecePos::getY);

            int l = boundingbox.minY() + poolElementStructurePiece.getGroundLevelDelta();
            poolElementStructurePiece.move(0, y - l, 0);
            int y2 = y + vec3i.getY();

            // TODO розкоментувати у майбутньому
            // генерувати структуру тільки на потрібній відстані від центру світу
//            if (x < 11000000 || z < 11000000) {
//                return Optional.empty();
//            }

            return Optional.of(new Structure.GenerationStub(new BlockPos(x, y2, z), (piecesBuilder) -> {
                List<PoolElementStructurePiece> list = Lists.newArrayList();
                list.add(poolElementStructurePiece);
                if (generationDepth > 0) {
                    AABB aabb = new AABB(x - maxDistanceFromCenter, y2 - maxDistanceFromCenter, z - maxDistanceFromCenter, x + maxDistanceFromCenter + 1, y2 + maxDistanceFromCenter + 1, z + maxDistanceFromCenter + 1);
                    VoxelShape voxelshape = Shapes.join(Shapes.create(aabb), Shapes.create(AABB.of(boundingbox)), BooleanOp.ONLY_FIRST);
                    addPieces(context.randomState(), generationDepth, useExpansionHack, chunkgenerator, structuretemplatemanager, levelheightaccessor, worldgenrandom, registry, poolElementStructurePiece, list, voxelshape);
                    list.forEach(piecesBuilder::addPiece);
                }
            }));
        }
    }

    private static Optional<BlockPos> getRandomNamedJigsaw(StructurePoolElement poolElement, ResourceLocation resourceLocation, BlockPos blockPos, Rotation rotation, StructureTemplateManager templateManager, WorldgenRandom random) {
        List<StructureTemplate.StructureBlockInfo> list = poolElement.getShuffledJigsawBlocks(templateManager, blockPos, rotation, random);
        Optional<BlockPos> optional = Optional.empty();

        for(StructureTemplate.StructureBlockInfo structuretemplate$structureblockinfo : list) {
            ResourceLocation resourcelocation = ResourceLocation.tryParse(structuretemplate$structureblockinfo.nbt().getString("name"));
            if (resourceLocation.equals(resourcelocation)) {
                optional = Optional.of(structuretemplate$structureblockinfo.pos());
                break;
            }
        }

        return optional;
    }

    private static void addPieces(RandomState randomState, int maxDepth, boolean p_227213_, ChunkGenerator chunkGenerator, StructureTemplateManager templateManager, LevelHeightAccessor levelHeightAccessor, RandomSource randomSource, Registry<StructureTemplatePool> structureTemplatePools, PoolElementStructurePiece structurePiece, List<PoolElementStructurePiece> structurePieces, VoxelShape shape) {
        StructureLimiter structureLimiter = new StructureLimiter();

        CustomJigsawPlacement.Placer placer = new CustomJigsawPlacement.Placer(structureTemplatePools, structureLimiter, maxDepth, chunkGenerator, templateManager, structurePieces, randomSource);
        placer.placing.addLast(new CustomJigsawPlacement.PieceState(structurePiece, new MutableObject<>(shape), 0));

        while(!placer.placing.isEmpty()) {
            CustomJigsawPlacement.PieceState pieceState = placer.placing.removeFirst();
            placer.tryPlacingChildren(pieceState.piece, pieceState.free, pieceState.depth, p_227213_, levelHeightAccessor, randomState);
        }

//        structureLimiter.print();
//        System.out.println("position: " + shape.bounds());
    }

//    public static boolean generateJigsaw(ServerLevel p_227204_, Holder<StructureTemplatePool> p_227205_, ResourceLocation p_227206_, int p_227207_, BlockPos p_227208_, boolean p_227209_) {
//        ChunkGenerator chunkgenerator = p_227204_.getChunkSource().getGenerator();
//        StructureTemplateManager structuretemplatemanager = p_227204_.getStructureManager();
//        StructureManager structuremanager = p_227204_.structureManager();
//        RandomSource randomsource = p_227204_.getRandom();
//        Structure.GenerationContext structure$generationcontext = new Structure.GenerationContext(p_227204_.registryAccess(), chunkgenerator, chunkgenerator.getBiomeSource(), p_227204_.getChunkSource().randomState(), structuretemplatemanager, p_227204_.getSeed(), new ChunkPos(p_227208_), p_227204_, (p_227255_) -> {
//            return true;
//        });
//        Optional<Structure.GenerationStub> optional = addPieces(structure$generationcontext, p_227205_, Optional.of(p_227206_), p_227207_, p_227208_, false, Optional.empty(), 128);
//        if (optional.isPresent()) {
//            StructurePiecesBuilder structurepiecesbuilder = optional.get().getPiecesBuilder();
//
//            for(StructurePiece structurepiece : structurepiecesbuilder.build().pieces()) {
//                if (structurepiece instanceof PoolElementStructurePiece poolElementStructurePiece) {
//                    poolElementStructurePiece.place(p_227204_, structuremanager, chunkgenerator, randomsource, BoundingBox.infinite(), p_227208_, p_227209_);
//                }
//            }
//
//            return true;
//        } else {
//            return false;
//        }
//    }

    public static final class StructureLimiter {
        private final Map<ResourceLocation, Integer> structureCount = new HashMap<>();

        public int getCount(ResourceLocation resourceLocation) {
            return structureCount.getOrDefault(resourceLocation, -1);
        }

        public void increment(ResourceLocation resourceLocation) {
            structureCount.put(resourceLocation, structureCount.getOrDefault(resourceLocation, 0) + 1);
        }

        public List<StructurePoolElement> getShuffledTemplates(Holder<StructureTemplatePool> poolHolder, RandomSource randomSource, int maxDepth) {
            if (!structureCount.isEmpty() && poolHolder.value() instanceof StructureTemplatePoolAccessor poolAccessor) {
                List<StructurePoolElement> templates =  poolAccessor.getTemplates().stream().filter((poolElement) -> {
                    if (poolElement instanceof LimitedPoolElement limitedPoolElement) {
//                        return getCount(limitedPoolElement.getLocation()) < limitedPoolElement.getPlaceLimit() + maxDepth * limitedPoolElement.getPlaceDepthLimitMultiplier();
                        return getCount(limitedPoolElement.getLocation()) < limitedPoolElement.getPlaceLimit();
                    }
                    return true;
                }).toList();

                return Util.shuffledCopy(new ObjectArrayList<>(templates), randomSource);
            } else {
                return poolHolder.value().getShuffledTemplates(randomSource);
            }
        }

//        public void print() {
//            this.structureCount.forEach((key, value) -> {
//               System.out.println(key + " count: " + value);
//            });
//        }
    }

    record PieceState(PoolElementStructurePiece piece, MutableObject<VoxelShape> free, int depth) {}

    public static final class Placer {
        private final Registry<StructureTemplatePool> pools;
        private final int maxDepth;
        private final ChunkGenerator chunkGenerator;
        private final StructureTemplateManager structureTemplateManager;
        private final List<? super PoolElementStructurePiece> pieces;
        private final RandomSource random;
        final Deque<CustomJigsawPlacement.PieceState> placing = Queues.newArrayDeque();

        private final StructureLimiter structureLimiter;

        Placer(Registry<StructureTemplatePool> pools, StructureLimiter structureLimiter, int maxDepth, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, List<? super PoolElementStructurePiece> pieces, RandomSource random) {
            this.pools = pools;
            this.maxDepth = maxDepth;
            this.chunkGenerator = chunkGenerator;
            this.structureTemplateManager = structureTemplateManager;
            this.pieces = pieces;
            this.random = random;

            this.structureLimiter = structureLimiter;
        }

        void tryPlacingChildren(PoolElementStructurePiece structurePiece, MutableObject<VoxelShape> mutableVoxelShape, int depth, boolean p_227268_, LevelHeightAccessor heightAccessor, RandomState randomState) {
            StructurePoolElement structurepoolelement = structurePiece.getElement();
            BlockPos blockpos = structurePiece.getPosition();
            Rotation rotation = structurePiece.getRotation();
            StructureTemplatePool.Projection structureProjection = structurepoolelement.getProjection();
            boolean flag = structureProjection == StructureTemplatePool.Projection.RIGID;
            MutableObject<VoxelShape> mutableobject = new MutableObject<>();
            BoundingBox boundingbox = structurePiece.getBoundingBox();
            int i = boundingbox.minY();

            label129:
            for(StructureTemplate.StructureBlockInfo structureBlockInfo : structurepoolelement.getShuffledJigsawBlocks(this.structureTemplateManager, blockpos, rotation, this.random)) {
                Direction direction = JigsawBlock.getFrontFacing(structureBlockInfo.state());
                BlockPos structurePos = structureBlockInfo.pos();
                BlockPos structurePosRelative = structurePos.relative(direction);
                int y = structurePos.getY() - i;
                int k = -1;
                ResourceKey<StructureTemplatePool> poolName = readPoolName(structureBlockInfo);
                Optional<? extends Holder<StructureTemplatePool>> poolsHolder = this.pools.getHolder(poolName);
                if (poolsHolder.isEmpty()) {
                    CustomJigsawPlacement.LOGGER.warn("Empty or non-existent pool: {}", poolName.location());
                } else {
                    Holder<StructureTemplatePool> poolHolder = poolsHolder.get();
                    if (poolHolder.value().size() == 0 && !poolHolder.is(Pools.EMPTY)) {
                        CustomJigsawPlacement.LOGGER.warn("Empty or non-existent pool: {}", poolName.location());
                    } else {
                        Holder<StructureTemplatePool> poolHolderFallback = poolHolder.value().getFallback();
                        if (poolHolderFallback.value().size() == 0 && !poolHolderFallback.is(Pools.EMPTY)) {
                            CustomJigsawPlacement.LOGGER.warn("Empty or non-existent fallback pool: {}", poolHolderFallback.unwrapKey().map((poolResourceKey) -> poolResourceKey.location().toString()).orElse("<unregistered>"));
                        } else {
                            boolean flag1 = boundingbox.isInside(structurePosRelative);
                            MutableObject<VoxelShape> mutableObject;
                            if (flag1) {
                                mutableObject = mutableobject;
                                if (mutableobject.getValue() == null) {
                                    mutableobject.setValue(Shapes.create(AABB.of(boundingbox)));
                                }
                            } else {
                                mutableObject = mutableVoxelShape;
                            }

                            List<StructurePoolElement> list = Lists.newArrayList();
                            if (depth != this.maxDepth) {
//                                list.addAll(poolHolder.value().getShuffledTemplates(this.random));
                                list.addAll(this.structureLimiter.getShuffledTemplates(poolHolder, this.random, maxDepth));
                            }

                            list.addAll(poolHolderFallback.value().getShuffledTemplates(this.random));

                            for(StructurePoolElement structurePoolElement : list) {
                                if (structurePoolElement == EmptyPoolElement.INSTANCE) {
                                    break;
                                }

                                for(Rotation rotation1 : Rotation.getShuffled(this.random)) {
                                    List<StructureTemplate.StructureBlockInfo> list1 = structurePoolElement.getShuffledJigsawBlocks(this.structureTemplateManager, BlockPos.ZERO, rotation1, this.random);
                                    BoundingBox boundingbox1 = structurePoolElement.getBoundingBox(this.structureTemplateManager, BlockPos.ZERO, rotation1);
                                    int l;
                                    if (p_227268_ && boundingbox1.getYSpan() <= 16) {
                                        l = list1.stream().mapToInt((blockInfo) -> {
                                            if (!boundingbox1.isInside(blockInfo.pos().relative(JigsawBlock.getFrontFacing(blockInfo.state())))) {
                                                return 0;
                                            } else {
                                                ResourceKey<StructureTemplatePool> resourcekey1 = readPoolName(blockInfo);
                                                Optional<? extends Holder<StructureTemplatePool>> optional1 = this.pools.getHolder(resourcekey1);
                                                Optional<Holder<StructureTemplatePool>> optional2 = optional1.map((p_255600_) -> {
                                                    return p_255600_.value().getFallback();
                                                });
                                                int j3 = optional1.map((p_255596_) -> {
                                                    return p_255596_.value().getMaxSize(this.structureTemplateManager);
                                                }).orElse(0);
                                                int k3 = optional2.map((p_255601_) -> {
                                                    return p_255601_.value().getMaxSize(this.structureTemplateManager);
                                                }).orElse(0);
                                                return Math.max(j3, k3);
                                            }
                                        }).max().orElse(0);
                                    } else {
                                        l = 0;
                                    }

                                    for(StructureTemplate.StructureBlockInfo structureBlockInfo1 : list1) {
                                        if (JigsawBlock.canAttach(structureBlockInfo, structureBlockInfo1)) {
                                            BlockPos blockpos3 = structureBlockInfo1.pos();
                                            BlockPos blockpos4 = structurePosRelative.subtract(blockpos3);
                                            BoundingBox boundingbox2 = structurePoolElement.getBoundingBox(this.structureTemplateManager, blockpos4, rotation1);
                                            int i1 = boundingbox2.minY();
                                            StructureTemplatePool.Projection projection = structurePoolElement.getProjection();
                                            boolean flag2 = projection == StructureTemplatePool.Projection.RIGID;
                                            int j1 = blockpos3.getY();
                                            int k1 = y - j1 + JigsawBlock.getFrontFacing(structureBlockInfo.state()).getStepY();
                                            int l1;
                                            if (flag && flag2) {
                                                l1 = i + k1;
                                            } else {
                                                if (k == -1) {
                                                    k = this.chunkGenerator.getFirstFreeHeight(structurePos.getX(), structurePos.getZ(), Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState);
                                                }

                                                l1 = k - j1;
                                            }

                                            int i2 = l1 - i1;
                                            BoundingBox boundingbox3 = boundingbox2.moved(0, i2, 0);
                                            BlockPos blockpos5 = blockpos4.offset(0, i2, 0);
                                            if (l > 0) {
                                                int j2 = Math.max(l + 1, boundingbox3.maxY() - boundingbox3.minY());
                                                boundingbox3.encapsulate(new BlockPos(boundingbox3.minX(), boundingbox3.minY() + j2, boundingbox3.minZ()));
                                            }


                                            // зменшує розмір AABB будинків (зараз будь-якого елемента) на 1.01 блока у напрямку з'єднання
                                            // щоб будинки могли перетинатися спереду з доріжками
                                            AABB houseAABB = AABB.of(boundingbox3);
                                            Direction jigsawDirection = JigsawBlock.getFrontFacing(structureBlockInfo.state());
                                            switch (jigsawDirection) {
                                                case NORTH -> houseAABB = houseAABB.deflate(0, 0, 1.01D);
                                                case SOUTH -> houseAABB = houseAABB.deflate(0, 0, 1.01D);
                                                case WEST  -> houseAABB = houseAABB.deflate(1.01D, 0, 0);
                                                case EAST  -> houseAABB = houseAABB.deflate(1.01D, 0, 0);
                                                default -> houseAABB = houseAABB.deflate(0.25D);
                                            }

//                                            if (!Shapes.joinIsNotEmpty(mutableObject.getValue(), Shapes.create(AABB.of(boundingbox3).deflate(0.25D)), BooleanOp.ONLY_SECOND)) {
                                            if (!Shapes.joinIsNotEmpty(mutableObject.getValue(), Shapes.create(houseAABB), BooleanOp.ONLY_SECOND)) {
                                                mutableObject.setValue(Shapes.joinUnoptimized(mutableObject.getValue(), Shapes.create(AABB.of(boundingbox3)), BooleanOp.ONLY_FIRST));
                                                int i3 = structurePiece.getGroundLevelDelta();
                                                int k2;
                                                if (flag2) {
                                                    k2 = i3 - k1;
                                                } else {
                                                    k2 = structurePoolElement.getGroundLevelDelta();
                                                }

                                                PoolElementStructurePiece poolElementStructurePiece = new PoolElementStructurePiece(this.structureTemplateManager, structurePoolElement, blockpos5, k2, rotation1, boundingbox3);
                                                int l2;
                                                if (flag) {
                                                    l2 = i + y;
                                                } else if (flag2) {
                                                    l2 = l1 + j1;
                                                } else {
                                                    if (k == -1) {
                                                        k = this.chunkGenerator.getFirstFreeHeight(structurePos.getX(), structurePos.getZ(), Heightmap.Types.WORLD_SURFACE_WG, heightAccessor, randomState);
                                                    }

                                                    l2 = k + k1 / 2;
                                                }

                                                structurePiece.addJunction(new JigsawJunction(structurePosRelative.getX(), l2 - y + i3, structurePosRelative.getZ(), k1, projection));
                                                poolElementStructurePiece.addJunction(new JigsawJunction(structurePos.getX(), l2 - j1 + k2, structurePos.getZ(), -k1, structureProjection));
                                                this.pieces.add(poolElementStructurePiece);
                                                if (depth + 1 <= this.maxDepth) {
                                                    this.placing.addLast(new CustomJigsawPlacement.PieceState(poolElementStructurePiece, mutableObject, depth + 1));
                                                }

                                                if (structurePoolElement instanceof LimitedPoolElement limitedPoolElement) {
                                                    this.structureLimiter.increment(limitedPoolElement.getLocation());
                                                }

                                                continue label129;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }

        private static ResourceKey<StructureTemplatePool> readPoolName(StructureTemplate.StructureBlockInfo structureBlockInfo) {
            return ResourceKey.create(Registries.TEMPLATE_POOL, ResourceLocation.parse(structureBlockInfo.nbt().getString("pool")));
        }
    }
}
