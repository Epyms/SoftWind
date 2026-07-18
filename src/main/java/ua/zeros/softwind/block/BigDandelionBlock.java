package ua.zeros.softwind.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import ua.zeros.softwind.client.ModParticleType;
import ua.zeros.softwind.server.ModBlockStateProperties;

@SuppressWarnings({"NullableProblems", "deprecation"})
public class BigDandelionBlock extends TallFlowerBlock {
    public static final BooleanProperty HAS_SEEDS = ModBlockStateProperties.HAS_SEEDS;
    private static final VoxelShape SHAPE_LOWER = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 16.0D, 12.0D);
    private static final VoxelShape SHAPE_TOP   = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 11.0D, 12.0D);

    public BigDandelionBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(HAS_SEEDS, true));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockBlockStateBuilder) {
        super.createBlockStateDefinition(blockBlockStateBuilder);
        blockBlockStateBuilder.add(HAS_SEEDS);
    }

    public VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        Vec3 vec3 = blockState.getOffset(blockGetter, blockPos);
        return blockState.getValue(HALF) == DoubleBlockHalf.LOWER ? SHAPE_LOWER.move(vec3.x, vec3.y, vec3.z) : SHAPE_TOP.move(vec3.x, vec3.y, vec3.z);
    }

    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        if (blockState.getValue(HALF) == DoubleBlockHalf.UPPER && blockState.getValue(HAS_SEEDS) && entity instanceof Projectile) {
            if (level.isClientSide()) {
                Vec3 offset = blockState.getOffset(level, blockPos); // візуальне зміщення на блоці

                double centerX = blockPos.getX() + 0.5 + offset.x();
                double centerY = blockPos.getY() + 0.5 + offset.y();
                double centerZ = blockPos.getZ() + 0.5 + offset.z();

                int particleCount = 40; // Кількість насіння, що вилітає

                for (int i = 0; i < particleCount; i++) {
                    // Генерація рівномірного розліту в усі сторони (сферичні координати)
                    double u = level.random.nextDouble();
                    double v = level.random.nextDouble();

                    double theta = u * 2.0 * Math.PI;
                    double phi = Math.acos(2.0 * v - 1.0);

                    // Отримуємо чистий вектор напрямку (довжина = 1.0)
                    double dirX = Math.sin(phi) * Math.cos(theta);
                    double dirY = Math.sin(phi) * Math.sin(theta);
                    double dirZ = Math.cos(phi);

                    // Додаємо частинку у світ через твій фабричний тип (заміни на свій RegistryObject)
                    level.addParticle(ModParticleType.DANDELION_SEED.get(), centerX, centerY, centerZ, dirX, dirY, dirZ);
                }
            } else {
                level.setBlock(blockPos, blockState.setValue(HAS_SEEDS, false), 2);
            }
        }
    }
}
