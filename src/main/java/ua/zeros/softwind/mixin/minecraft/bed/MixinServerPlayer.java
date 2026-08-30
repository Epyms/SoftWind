package ua.zeros.softwind.mixin.minecraft.bed;

import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Either;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.interfaces.SWLevelData;

@Mixin(ServerPlayer.class)
public abstract class MixinServerPlayer extends Player {
    public MixinServerPlayer(Level level, BlockPos blockPos, float p_251702_, GameProfile gameProfile)  {super(level, blockPos, p_251702_, gameProfile); }

    @Shadow public abstract void setRespawnPosition(ResourceKey<Level> p_9159_, @Nullable BlockPos p_9160_, float p_9161_, boolean p_9162_, boolean p_9163_);
    @Unique private BlockPos sw$futureBedPos;
    @Unique private boolean sw$isSleepingInBedSpawn = false; // для позначення чи точка відродження встановлюється для ліжка

    // Скасовує можливість лягти на ліжко під час Кривавого Місяця
    @Inject(method = "startSleepInBed", at = @At("HEAD"), cancellable = true)
    public void bloodMoonStatement(BlockPos bedPos, CallbackInfoReturnable<Either<BedSleepingProblem, Unit>> cir) {
        if (!this.isSleeping() && this.isAlive()) {
            if (this.softwind$isBloodMoon()) {
                cir.setReturnValue(Either.left(Player.BedSleepingProblem.NOT_POSSIBLE_HERE));
            }
        }
    }

    // Відміняє встановлення точки респавну
    @Inject(method = "startSleepInBed", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;setRespawnPosition(Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/core/BlockPos;FZZ)V"))
    public void cancelSetRespawnPoint(BlockPos blockPos, CallbackInfoReturnable<Either<BedSleepingProblem, Unit>> cir) {
        this.sw$isSleepingInBedSpawn = true;
    }

    @Inject(method = "setRespawnPosition", at = @At("HEAD"), cancellable = true)
    public void setRespawnPosition(ResourceKey<Level> levelResourceKey, BlockPos blockPos, float p_9161_, boolean p_9162_, boolean p_9163_, CallbackInfo ci) {
        if (this.sw$isSleepingInBedSpawn) {
            this.sw$isSleepingInBedSpawn = false;
            if (!Config.CAN_SET_RESPAWN_POINT_WITHOUT_SLEEPING.get()) {
                this.sw$futureBedPos = blockPos;
                ci.cancel();
            }
        }

    }

//    @Inject(method = "tick", at = @At("HEAD"))
//    public void tick(CallbackInfo ci) {
//        if (this.isSleeping() && !this.checkBedExists()) {
//            this.stopSleeping();
//        }
//    }

    // встановлення точки респавну, якщо гравець успішно проспав ніч
    @Inject(method = "stopSleepInBed", at = @At("HEAD"))
    public void stopSleepInBed(boolean wakeImmediately, boolean updateLevel, CallbackInfo ci) {
        if (!Config.CAN_SET_RESPAWN_POINT_WITHOUT_SLEEPING.get()) {
            if (!wakeImmediately && !updateLevel && this.sw$futureBedPos != null) {
                this.setRespawnPosition(this.level().dimension(), this.sw$futureBedPos, this.getYRot(), false, true);
            }
            this.sw$futureBedPos = null;
        }
    }

    @Unique
    protected boolean softwind$isBloodMoon() {
        return this.level() instanceof SWLevelData iBloodMoon && iBloodMoon.sw$isBloodMoon();
    }
}
