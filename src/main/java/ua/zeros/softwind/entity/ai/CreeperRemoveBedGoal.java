package ua.zeros.softwind.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import ua.zeros.softwind.interfaces.ICreeperBedTarget;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.EnumSet;
import java.util.Optional;

@ParametersAreNonnullByDefault
public class CreeperRemoveBedGoal extends MoveToBlockGoal {
    protected final Creeper creeper;
    private final int searchRange;
    private final boolean needLineOfSight;

    public CreeperRemoveBedGoal(Creeper creeper, double speedModifier, int range, boolean needLineOfSight) {
        super(creeper, speedModifier, range);
        this.needLineOfSight = needLineOfSight;
        this.searchRange = range;
        this.creeper = creeper;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (!net.minecraftforge.event.ForgeEventFactory.getMobGriefingEvent(this.creeper.level(), this.creeper)) return false;
        return this.creeper.getTarget() == null && super.canUse();
    }

    @Override
    public void start() {
        super.start();
        if (this.creeper instanceof ICreeperBedTarget ICreeper) {
            ICreeper.sw$setHaveBedTarget(true);
        }
    }

    @Override
    public void stop() {
        super.stop();
        if (this.creeper instanceof ICreeperBedTarget ICreeper) {
            ICreeper.sw$setHaveBedTarget(false);
        }
    }

    @Override
    public boolean canContinueToUse() {
        return this.creeper.getTarget() == null && super.canContinueToUse();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isReachedTarget() && this.isValidTarget(this.creeper.level(), this.blockPos)) this.creeper.setSwellDir(1);
    }

    @Override
    public double acceptedDistance() {
        return 2.0D;
    }

    @Override
    protected boolean findNearestBlock() {
        Optional<PoiRecord> optionalPoiRecord = Optional.empty();
        if (this.creeper.level() instanceof ServerLevel serverLevel) {
            optionalPoiRecord = serverLevel.getPoiManager().getInRange((poiTypeHolder) -> poiTypeHolder.is(PoiTypes.HOME), this.creeper.getOnPos(), searchRange, PoiManager.Occupancy.ANY)
                    .filter((poiRecord) -> this.hasLineOfSight(poiRecord.getPos())).findAny();
            optionalPoiRecord.ifPresent(poiRecord -> this.blockPos = poiRecord.getPos());
        }
        return optionalPoiRecord.isPresent();
    }

    @Override
    protected boolean isValidTarget(LevelReader levelReader, BlockPos blockPos) {
        return levelReader.getBlockState(blockPos).is(BlockTags.BEDS);
    }

    public boolean hasLineOfSight(BlockPos blockPos) {
        if (!this.needLineOfSight) return true;

        Vec3 from = new Vec3(this.creeper.getX(), this.creeper.getEyeY(), this.creeper.getZ());
        Vec3 to = Vec3.atCenterOf(blockPos);
        if (to.distanceTo(from) > 128.0D) {
            return false;
        } else {
            // to.add(from.subtract(to).normalize().scale(0.5)) виконує зміщення в сторону початкової позиції, щоб промінь не знаходився в середині блока й не потрапляв сам у себе
            return this.creeper.level().clip(new ClipContext(from, to.add(from.subtract(to).normalize().scale(0.5)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.creeper)).getType() == HitResult.Type.MISS;
        }
    }
}
