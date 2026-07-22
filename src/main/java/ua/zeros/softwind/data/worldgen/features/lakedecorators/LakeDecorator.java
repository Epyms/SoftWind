package ua.zeros.softwind.data.worldgen.features.lakedecorators;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import ua.zeros.softwind.registries.LakeDecoratorType;

import java.util.Comparator;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public abstract class LakeDecorator {
    public static final Supplier<Codec<LakeDecorator>> CODEC = () -> LakeDecoratorType.DECORATOR_TYPE_REGISTRY.get().getCodec().dispatch(LakeDecorator::type, LakeDecoratorType::codec);

    protected abstract LakeDecoratorType<?> type();

    public abstract void place(LakeDecorator.Context context);

    public static final class Context {
        private final WorldGenLevel level;
        private final BiConsumer<BlockPos, BlockState> decorationSetter;
        private final RandomSource random;
        private final ObjectArrayList<BlockPos> ground;
        private final ObjectArrayList<BlockPos> water;
        private final ObjectArrayList<BlockPos> waterSurface;

        public Context(WorldGenLevel levelReader, BiConsumer<BlockPos, BlockState> decorationSetter, RandomSource randomSource, Set<BlockPos> water, Set<BlockPos> waterSurface, Set<BlockPos> ground) {
            this.level = levelReader;
            this.decorationSetter = decorationSetter;
            this.random = randomSource;
            this.ground = new ObjectArrayList<>(ground);
            this.water = new ObjectArrayList<>(water);
            this.waterSurface = new ObjectArrayList<>(waterSurface);
            this.ground.sort(Comparator.comparingInt(Vec3i::getY));
            this.water.sort(Comparator.comparingInt(Vec3i::getY));
        }

        public void setBlock(BlockPos blockPos, BlockState blockState) {
            this.decorationSetter.accept(blockPos, blockState);
        }

        public boolean isAir(BlockPos blockPos) {
            return this.level.isStateAtPosition(blockPos, BlockBehaviour.BlockStateBase::isAir);
        }

        public WorldGenLevel level() {
            return this.level;
        }
        public RandomSource random() {
            return this.random;
        }
        public ObjectArrayList<BlockPos> ground() { return this.ground; }
        public ObjectArrayList<BlockPos> water() { return this.water; }
        public ObjectArrayList<BlockPos> waterSurface() { return this.waterSurface; }
    }
}
