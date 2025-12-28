package ua.zeros.softwind.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.FanBlock;
import ua.zeros.softwind.client.ModParticleType;
import ua.zeros.softwind.entity.ModBlockEntityType;

import java.util.List;

public class FanBlockEntity extends BlockEntity {
    private static final Logger LOGGER = LoggerFactory.getLogger(SoftWind.MODID + "/FanBlockEntity");

    private final RandomSource randomSource = RandomSource.create();
    public final float MAX_POWER = 0.13F;
    private int power;

    public FanBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityType.FAN_BLOCK.get(), blockPos, blockState);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (this.power == 0) return;

        Direction direction = blockState.getValue(FanBlock.FACING);
        Vec3i normal = direction.getNormal();
        BlockPos relativeEnd = blockPos.relative(direction, this.power);
        Vec3 clipStart = this.getClipStartPos(blockPos, normal, direction);

        BlockHitResult blockHitResult = level.clip(new ClipContext(clipStart, relativeEnd.getCenter(), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, null));
        BlockPos hitRelativePos = blockHitResult.getBlockPos().relative(direction, -1);
        BlockPos end = blockHitResult.getType() == BlockHitResult.Type.BLOCK ? this.getAABBEndPos(hitRelativePos, normal) : this.getAABBEndPos(relativeEnd, normal);

        List<Entity> entities = level.getEntities(null, new AABB(blockPos, end));
        entities.forEach(entity -> {
            if (entity.isPassenger()) return;
            float currentPower = MAX_POWER / 15 * this.power;
            float fanPower = currentPower * Mth.sin((float) Math.toRadians(90 - Mth.lerp(Mth.clamp(this.distanceTo(entity.position()), 0, this.power) / this.power, 0F, 90F)));
            float randomForceMult = entity instanceof ItemEntity ? 1.0F : this.randomSource.nextFloat(); // прибирає рандом на предметах, через розсинхронізацію з клієнтом
            Vec3 force = new Vec3(normal.getX(), normal.getY(), normal.getZ()).scale(fanPower + randomForceMult * ( currentPower / 2));
            entity.addDeltaMovement(force);
        });

        // рендер партиклів якщо позиція результату рейкаста не дорівнює позиції блока, якщо дорівнює, то вентилятор заблокований блоком
        if (level.isClientSide && !blockPos.equals(hitRelativePos)) this.windParticle(blockState, level, blockPos, direction);
    }

    public void setPower(int power) {
        this.power = power;
        this.markUpdated();
    }

    public static void staticTick(Level level, BlockPos blockPos, BlockState blockState, FanBlockEntity fanBlockEntity) {
        fanBlockEntity.tick(level, blockPos, blockState);
    }

    public float distanceTo(Vec3 to) {
        float f = (float)(this.worldPosition.getX() + 0.5 - to.x());
        float f1 = (float)(this.worldPosition.getY() + 0.5 - to.y());
        float f2 = (float)(this.worldPosition.getZ() + 0.5 - to.z());
        return Mth.sqrt(f * f + f1 * f1 + f2 * f2);
    }

    private void windParticle(BlockState blockState, Level level, BlockPos blockPos, Direction direction) {
        if (!(blockState.getBlock() instanceof FanBlock)) return;

        float velocity = this.power / 15F;
        if (this.power == 0) return;
        if (this.power <= 4 && this.randomSource.nextInt(0, 100) > 25) return; // зменшення кількості частинок, коли слабкий потік повітря

        Vec3i normal = direction.getNormal();
        BlockPos relativePos = blockPos.relative(direction);

        double x, y, z, xd, yd, zd;
        for(int i = 0; i < this.randomSource.nextInt(0, this.power <= 4 ? 2 : 4); ++i) {
            x = relativePos.getX() + this.randomSource.nextDouble();
            y = relativePos.getY() + this.randomSource.nextDouble();
            z = relativePos.getZ() + this.randomSource.nextDouble();

            xd = normal.getX() * velocity * 0.5F;
            yd = normal.getY() * velocity * 0.5F;
            zd = normal.getZ() * velocity * 0.5F;

            level.addParticle(ModParticleType.FAN_WIND.get(), x, y, z, xd, yd, zd);
        }
    }

    ///   UTIL  ////////////////////////////////////////////////////////////////////////////////////////////////////////
    // розраховує позицію яка завжди знаходиться на передній площині в центрі вентилятора максимально близько до нього
    private Vec3 getClipStartPos(BlockPos blockPos, Vec3i normal, Direction direction) {
        float xO = normal.getX() == 0 ? 0.5F : normal.getX() == -1 ? 1.0F : 0.0F;
        float yO = normal.getY() == 0 ? 0.5F : normal.getY() == -1 ? 1.0F : 0.0F;
        float zO = normal.getZ() == 0 ? 0.5F : normal.getZ() == -1 ? 1.0F : 0.0F;
        return Vec3.atLowerCornerWithOffset(blockPos.relative(direction), xO, yO, zO);
    }

    // отримання позиції зі зміщенням для утворення правильного AABB прямокутника, розміром в один блок на всю довжину
    private BlockPos getAABBEndPos(BlockPos pos, Vec3i normal) {
        return new BlockPos(pos.getX() + (normal.getX() == 0 ? 1 : 0), pos.getY() + (normal.getY() == 0 ? 1 : 0), pos.getZ() + (normal.getZ() == 0 ? 1 : 0));
    }

    ///   NBT  /////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("power")) this.power = compoundTag.getInt("power");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.power != 0) compoundTag.putInt("power", this.power);
    }

    ///  Встановлює nbt теги для синхронізації BlockEntity у клієнта з сервером  ///////////////////////////////////////
    @Override
    public @NotNull CompoundTag getUpdateTag() {
        CompoundTag nbt = new CompoundTag();
        nbt.putInt("power", this.power);
        return nbt;
    }

    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    private void markUpdated() {
        this.setChanged();
        if (this.level == null) {
            LOGGER.error("Не вдалося відправити оновлення блока, level == null");
            return;
        }
        this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
    }
}
