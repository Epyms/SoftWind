package ua.zeros.softwind.mixin.minecraft;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.npc.WanderingTraderSpawner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.storage.ServerLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;

import javax.annotation.Nullable;
import java.util.Optional;

/// Механіка спавну мандрівного крамаря на зомбі коню під час грози
@Mixin(WanderingTraderSpawner.class)
public abstract class MixinWanderingTraderSpawner {
    @Shadow @Final private ServerLevelData serverLevelData;
    @Shadow @Final private RandomSource random;
    @Shadow @Nullable protected abstract BlockPos findSpawnPositionNear(LevelReader p_35929_, BlockPos p_35930_, int p_35931_);
    @Shadow protected abstract boolean hasEnoughSpace(BlockGetter p_35926_, BlockPos p_35927_);

    @Unique private int sw$thunderSpawnDelay;

    @Inject(method = "<init>", at = @At("RETURN"))
    public void init(ServerLevelData serverLevelData, CallbackInfo ci) {
        CustomPrimaryLevelData primaryLevelData = (CustomPrimaryLevelData) this.serverLevelData;
        this.sw$thunderSpawnDelay = primaryLevelData.sw$getThunderWanderingTraderSpawnDelay();
    }

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    public void tick(ServerLevel serverLevel, boolean p_35923_, boolean p_35924_, CallbackInfoReturnable<Integer> cir) {
        if (serverLevel.getGameRules().getBoolean(GameRules.RULE_DO_TRADER_SPAWNING)) {
            CustomPrimaryLevelData primaryLevelData = (CustomPrimaryLevelData) this.serverLevelData;

            if (serverLevel.thunderLevel == 1.0F) {
                if (--this.sw$thunderSpawnDelay <= 0) {
                    this.sw$spawn(serverLevel, true);
                    this.sw$thunderSpawnDelay = 24000; // впродовж доби не буде з'являтися під час грози, але після її закінчення скинеться
                    primaryLevelData.sw$setThunderWanderingTraderSpawnDelay(this.sw$thunderSpawnDelay);
                    cir.setReturnValue(1);
                }
            } else if (this.sw$thunderSpawnDelay > 0) {
                // якщо дощ закінчився, але затримка ще залишилася встановити на нуль для наступної грози
                primaryLevelData.sw$setThunderWanderingTraderSpawnDelay(0);
                this.sw$thunderSpawnDelay = 0;
            }
        }
    }

    @Unique
    private void sw$spawn(ServerLevel serverLevel, boolean rideHorse) {
        Player player = serverLevel.getRandomPlayer();
        if (player == null) return;
        // ймовірність спавну 50%
        if (this.random.nextInt(10) % 2 == 0) return;

        BlockPos blockPos = player.blockPosition();
        PoiManager poimanager = serverLevel.getPoiManager();
        Optional<BlockPos> optional = poimanager.find((poiHolder) -> poiHolder.is(PoiTypes.MEETING), (pos) -> true, blockPos, 48, PoiManager.Occupancy.ANY);
        BlockPos playerPos = optional.orElse(blockPos);
        BlockPos spawnPos = this.findSpawnPositionNear(serverLevel, playerPos, 48);
        if (spawnPos != null && this.hasEnoughSpace(serverLevel, spawnPos)) {
            if (serverLevel.getBiome(spawnPos).is(BiomeTags.WITHOUT_WANDERING_TRADER_SPAWNS)) return;

            WanderingTrader wanderingtrader = EntityType.WANDERING_TRADER.spawn(serverLevel, spawnPos, MobSpawnType.EVENT);
            if (wanderingtrader != null) {
//                for(int j = 0; j < 2; ++j) {
//                    this.tryToSpawnLlamaFor(serverLevel, wanderingtrader, 4);
//                }

                if (rideHorse) {
                    ZombieHorse zombieHorse = EntityType.ZOMBIE_HORSE.spawn(serverLevel, spawnPos, MobSpawnType.EVENT);
                    if (zombieHorse != null) {
                        zombieHorse.setTamed(true);
                        wanderingtrader.startRiding(zombieHorse);
                    }
                }

                this.serverLevelData.setWanderingTraderId(wanderingtrader.getUUID());
                wanderingtrader.setDespawnDelay(48000);
                wanderingtrader.setWanderTarget(playerPos);
                wanderingtrader.restrictTo(playerPos, 16);
            }
        }
    }
}
