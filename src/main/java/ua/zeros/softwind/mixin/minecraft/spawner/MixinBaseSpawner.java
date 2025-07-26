package ua.zeros.softwind.mixin.minecraft.spawner;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import ua.zeros.softwind.interfaces.ISpawner;

import javax.annotation.Nullable;

@SuppressWarnings({"FieldCanBeLocal", "BooleanMethodIsAlwaysInverted"})
@Mixin(BaseSpawner.class)
public abstract class MixinBaseSpawner implements ISpawner {

    @Shadow protected abstract void delay(Level level, BlockPos blockPos);
    @Shadow protected abstract boolean isNearPlayer(Level p_151344_, BlockPos p_151345_);
    @Shadow private double oSpin;
    @Shadow private double spin;
    @Shadow @Nullable private Entity displayEntity;
    @Shadow private int spawnDelay;

    @Unique private static final int SF$MAX_SPAWNED_MOBS = 50;
    @Unique private short softwind$mobSpawned;
    @Unique private boolean softwind$isInfinity = false;

    // рахує успішно заспавнених мобів в кінці циклу
    @Inject(method = "serverTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;levelEvent(ILnet/minecraft/core/BlockPos;I)V"))
    public void spawnedCounter(ServerLevel serverLevel, BlockPos blockPos, CallbackInfo ci) {
        this.softwind$increaseMobSpawned(serverLevel, blockPos);
    }

    // Вимикає партікли та зменшує обертання коли спавнер не активний
    @Inject(method = "clientTick", at = @At(value = "HEAD"), cancellable = true)
    public void clientTick(Level p_151320_, BlockPos p_151321_, CallbackInfo ci) {
        if (!this.isNearPlayer(p_151320_, p_151321_)) {
            this.oSpin = this.spin;
        } else if (this.displayEntity != null) {
            RandomSource randomsource = p_151320_.getRandom();
            double d0 = (double)p_151321_.getX() + randomsource.nextDouble();
            double d1 = (double)p_151321_.getY() + randomsource.nextDouble();
            double d2 = (double)p_151321_.getZ() + randomsource.nextDouble();
            if (this.softwind$canSpawn()) {
                p_151320_.addParticle(ParticleTypes.SMOKE, d0, d1, d2, 0.0D, 0.0D, 0.0D);
                p_151320_.addParticle(ParticleTypes.FLAME, d0, d1, d2, 0.0D, 0.0D, 0.0D);
            }
            if (this.spawnDelay > 0) {
                --this.spawnDelay;
            }

            this.oSpin = this.spin;
            if (this.softwind$canSpawn()) {
                this.spin = (this.spin + (double)(1000.0F / ((float)this.spawnDelay + 200.0F))) % 360.0D;
            } else {
                this.spin = (this.spin + 1.0D) % 360.0D;
            }
        }
        ci.cancel();
    }

    // скасовує цикл спавну мобів
    @Inject(method = "serverTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/SpawnData;getEntityToSpawn()Lnet/minecraft/nbt/CompoundTag;"), locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
    public void cancelLoopSpawn(ServerLevel serverLevel, BlockPos blockPos, CallbackInfo ci, boolean flag, RandomSource randomsource, SpawnData spawndata, int i) {
        if (!this.softwind$canSpawn()) {
            if (flag) this.delay(serverLevel, blockPos);
            ci.cancel();
        }
    }

    @Inject(method = "serverTick", at = @At(value = "HEAD"), cancellable = true)
    public void cancelSpawn(ServerLevel serverLevel, BlockPos blockPos, CallbackInfo ci) {
        if (!this.softwind$canSpawn()) {
            ci.cancel();
            return;
        }
        System.out.println(this.softwind$mobSpawned  + " inf: " + this.softwind$isInfinity);
    }

    @Unique
    private boolean softwind$canSpawn() {
        return this.softwind$mobSpawned < SF$MAX_SPAWNED_MOBS || this.softwind$isInfinity;
    }

    @Unique
    private void softwind$increaseMobSpawned(ServerLevel serverLevel, BlockPos blockPos) {
        if (!this.softwind$isInfinity) {
            this.softwind$mobSpawned++;
            this.softwind$markUpdated(serverLevel, blockPos);
        }
    }

    @Override
    public void softwind$setInfinity(ServerLevel serverLevel, BlockPos blockPos) {
        this.softwind$isInfinity = true;
        this.softwind$markUpdated(serverLevel, blockPos);
    }

    ///  Data  /////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "load", at = @At(value = "HEAD"))
    public void load(Level level, BlockPos blockPos, CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("MobSpawned")) this.softwind$mobSpawned = compoundTag.getShort("MobSpawned");
        if (compoundTag.contains("Infinity")) this.softwind$isInfinity = compoundTag.getBoolean("Infinity");
    }

    @Inject(method = "save", at = @At(value = "HEAD"))
    public void save(CompoundTag compoundTag, CallbackInfoReturnable<CompoundTag> cir) {
        compoundTag.putShort("MobSpawned", this.softwind$mobSpawned);
        compoundTag.putBoolean("Infinity", this.softwind$isInfinity);
    }

    // Позначає blockEntity як оновлений, потрібно для виклику сервером збереження nbt даних блока
    @Unique
    private void softwind$markUpdated(ServerLevel serverLevel, BlockPos pos) {
        if (serverLevel != null) {
            serverLevel.blockEntityChanged(pos);
            BlockState state = serverLevel.getBlockState(pos);
            serverLevel.sendBlockUpdated(pos, state, state, 3);
        }
    }
}
