package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import ua.zeros.softwind.block.JarBlock;
import ua.zeros.softwind.entity.SwBlockEntityType;

public class EnderEyeJarEntity extends BlockEntity {
    public static BlockEntityTicker<EnderEyeJarEntity> TICKER_CLIENT = (level, pos, state, entity) -> {
        if (level.getGameTime() % 5 == 0L && entity.getBlockState().getValue(JarBlock.POWERED)) {
            // Випадкова швидкість
            double speedX = (level.random.nextDouble() - 0.5F);
            double speedY = (level.random.nextDouble() - 0.5F);
            double speedZ = (level.random.nextDouble() - 0.5F);

            assert entity.getLevel() != null;
            entity.getLevel().addParticle(ParticleTypes.PORTAL,
                    entity.getBlockPos().getX() + 0.25F + level.random.nextDouble() / 2,
                    entity.getBlockPos().getY(),
                    entity.getBlockPos().getZ() + 0.25F + level.random.nextDouble() / 2,
                    speedX, speedY, speedZ
            );
        }
    };

    public static BlockEntityTicker<EnderEyeJarEntity> TICKER_SERVER = (level, pos, state, entity) -> {
        if (level.getGameTime() % 5 == 0L && level instanceof ServerLevel serverLevel) {
            AABB searchBox = new AABB(pos).inflate(5.0);
            if (!serverLevel.getEntitiesOfClass(LivingEntity.class, searchBox).isEmpty()) {
                if (!entity.getBlockState().getValue(JarBlock.POWERED)) JarBlock.powerSwitch(level, state, pos, true);
            } else {
                if (entity.getBlockState().getValue(JarBlock.POWERED)) JarBlock.powerSwitch(level, state, pos, false);
            }
        }
    };

    public EnderEyeJarEntity(BlockPos blockPos, BlockState blockState) {
        super(SwBlockEntityType.ENDER_EYE_JAR.get(), blockPos, blockState);
    }
}
