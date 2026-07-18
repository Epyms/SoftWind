package ua.zeros.softwind.mixin.minecraft.stool;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.block.StoolBlock;
import ua.zeros.softwind.entity.block.StoolBlockEntity;
import ua.zeros.softwind.interfaces.ISitting;

import java.util.Optional;

@SuppressWarnings({"WrongEntityDataParameterClass", "NullableProblems"})
@Mixin(Player.class)
public abstract class MixinPlayer extends LivingEntity implements ISitting {
    @Shadow public abstract Component getName();

    /// SyncData  //////////////////////////////////////////////////////////////////////////////////////////////////////
    @Unique
    private static final EntityDataAccessor<Optional<BlockPos>> SITTING_POS_ID = SynchedEntityData.defineId(Player.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);

    @Inject(method = "defineSynchedData", at = @At("RETURN"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SITTING_POS_ID, Optional.empty());
    }

    protected MixinPlayer(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    /// Sitting Unique  /////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void softwind$startSitting(BlockPos blockPos) {
        BlockState blockState = this.level().getBlockState(blockPos);

        if (!this.softwind$isValidForSit(blockState, blockPos)) return;
        if (Config.ENABLE_INFINITY_STOOL_RESIT.get()) {
            if (this.softwind$isSitting()) this.softwind$stopSitting();
        } else {
            if (this.softwind$isSitting()) return;
        }
        if (this.isPassenger()) this.stopRiding();

        StoolBlock.setOccupied((ServerLevel) this.level(), blockState, blockPos, this, true);

        this.softwind$setSitting(blockPos);
        this.setDeltaMovement(Vec3.ZERO);
        this.hasImpulse = true;
    }

    @Unique
    public boolean softwind$isValidForSit(BlockPos blockPos) {
        BlockState blockState = this.level().getBlockState(blockPos);
        return this.softwind$isValidForSit(blockState, blockPos);
    }

    @Unique
    public boolean softwind$isValidForSit(BlockState blockState, BlockPos blockPos) {
        BlockEntity blockEntity = this.level().getBlockEntity(blockPos);
        if (blockState.getBlock() instanceof StoolBlock && blockEntity instanceof StoolBlockEntity stoolBlockEntity) {
            boolean flag = true;
            if (blockState.getValue(StoolBlock.OCCUPIED)) {
                flag = blockState.getValue(StoolBlock.OCCUPIED) && stoolBlockEntity.isOwner(this) && !this.softwind$isSitting();
            }

            return flag && !this.level().getBlockState(blockPos.above()).isSuffocating(this.level(), blockPos.above());

        }
        return false;
    }

    @Unique
    public Optional<BlockPos> softwind$getSittingPos() {
        return this.entityData.get(SITTING_POS_ID);
    }

    @Unique
    public boolean softwind$isSitting() {
        return this.entityData.get(SITTING_POS_ID).isPresent();
    }

    @Unique
    public void softwind$setSitting(BlockPos blockPos) {
        this.entityData.set(SITTING_POS_ID, Optional.of(blockPos));
        this.setPose(Pose.SITTING);
        Vec3 pos = blockPos.getCenter();
        this.setPos(pos.x, blockPos.getY(), pos.z);
    }

    @Unique
    public void softwind$stopSitting() {
        if (this.entityData.get(SITTING_POS_ID).isPresent()) {

            Optional<Vec3> standUpPosition = StoolBlock.findStandUpPosition(this.getType(), this.level(), this.entityData.get(SITTING_POS_ID).get(), this.getDirection());
            if (standUpPosition.isPresent()) {
                Vec3 pos = standUpPosition.get().add(0, 0.1F, 0);
                this.setPos(pos);
                this.teleportTo(pos.x, pos.y, pos.z);
            }

            if (this.level() instanceof ServerLevel) {
                StoolBlock.setOccupied((ServerLevel) this.level(), this.entityData.get(SITTING_POS_ID).get(), this, false);
            }

            this.entityData.set(SITTING_POS_ID, Optional.empty());
            this.setPose(Pose.STANDING);
        }
    }

    /// Sitting Logics  ////////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "tick", at = @At("RETURN"))
    public void tick(CallbackInfo ci) {
        if (softwind$isSitting()) {
            Optional<BlockPos> optionalBlockPos = this.entityData.get(SITTING_POS_ID);

            if (optionalBlockPos.isPresent()) {
                BlockPos blockPos = optionalBlockPos.get();
                BlockState blockState = this.level().getBlockState(blockPos);
                if (blockState.getBlock() instanceof StoolBlock) {

                    if (this.isShiftKeyDown()) {
                        this.setShiftKeyDown(false);
                        this.softwind$stopSitting();
                    } else {
                        Vec3 sittingPos = blockPos.getCenter();
                        float offsetY = blockState.getValue(StoolBlock.TOP) ? 0.45F : 0.0F;
                        if (this.getX() != sittingPos.x() || this.getY() != sittingPos.y() + offsetY || this.getZ() != sittingPos.z()) {
                            if (this.level().isClientSide()) {
                                this.setPos(sittingPos.x(), blockPos.getY() + offsetY, sittingPos.z());
                            } else {
                                this.teleportTo(sittingPos.x(), blockPos.getY() + offsetY, sittingPos.z());
                            }
                        }
                    }


                } else {
                    this.softwind$stopSitting();
                }
            }
        }
    }

    @Inject(method = "updatePlayerPose", at = @At("HEAD"), cancellable = true)
    protected void updatePlayerPose(CallbackInfo ci) {
        if (softwind$isSitting()) {
            this.setPose(Pose.SITTING);
            ci.cancel();
        }
    }

    ///  NBT  //////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("SittingX", 99) && compoundTag.contains("SittingY", 99) && compoundTag.contains("SittingZ", 99)) {
            BlockPos blockpos = new BlockPos(compoundTag.getInt("SittingX"), compoundTag.getInt("SittingY"), compoundTag.getInt("SittingZ"));
            if (this.softwind$isValidForSit(blockpos)) this.softwind$setSitting(blockpos);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        this.softwind$getSittingPos().ifPresent((blockPos) -> {
            compoundTag.putInt("SittingX", blockPos.getX());
            compoundTag.putInt("SittingY", blockPos.getY());
            compoundTag.putInt("SittingZ", blockPos.getZ());
        });
    }
}
