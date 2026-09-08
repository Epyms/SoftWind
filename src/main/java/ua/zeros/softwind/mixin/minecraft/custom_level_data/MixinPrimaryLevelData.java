package ua.zeros.softwind.mixin.minecraft.custom_level_data;

import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.storage.LevelVersion;
import net.minecraft.world.level.storage.PrimaryLevelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;
import ua.zeros.softwind.server.ServerUtils;

/// Додано поле з початком Далеких Земель
@Mixin(PrimaryLevelData.class)
public class MixinPrimaryLevelData implements CustomPrimaryLevelData {
    @Unique private int sw$farlandsStart = ServerUtils.FARLANDS_START;
    @Unique private int sw$thunderWanderingTraderSpawnDelay;

    @Inject(method = "parse", at = @At("RETURN"))
    private static <T> void parse(Dynamic<T> tDynamic, DataFixer dataFixer, int p_78533_, CompoundTag p_78534_, LevelSettings p_78535_, LevelVersion p_78536_, PrimaryLevelData.SpecialWorldProperty p_250651_, WorldOptions p_251864_, Lifecycle p_78538_, CallbackInfoReturnable<PrimaryLevelData> cir) {
        CustomPrimaryLevelData data = (CustomPrimaryLevelData) cir.getReturnValue();
        data.sw$setFarlandsStart(tDynamic.get("farlands_start").asInt(ServerUtils.FARLANDS_START)); // отримати або стандартне значення 12550821
        data.sw$setThunderWanderingTraderSpawnDelay(tDynamic.get("thunder_wanderind_trader_spawn_delay").asInt(0));
    }

    @Inject(method = "setTagData", at = @At("TAIL"))
    private void setTagData(RegistryAccess registryAccess, CompoundTag worldNbt, CompoundTag p_78548_, CallbackInfo ci) {
        worldNbt.putInt("farlands_start", this.sw$farlandsStart);
        worldNbt.putInt("thunder_wanderind_trader_spawn_delay", this.sw$thunderWanderingTraderSpawnDelay);

    }

    @Unique
    public int sw$getFarlandsStart() {
        return this.sw$farlandsStart;
    }

    @Unique
    public void sw$setFarlandsStart(int farlandsStart) {
        this.sw$farlandsStart = farlandsStart;
    }

    @Unique
    public void sw$setThunderWanderingTraderSpawnDelay(int delay) {
        this.sw$thunderWanderingTraderSpawnDelay = delay;
    }

    @Unique
    public int sw$getThunderWanderingTraderSpawnDelay() {
        return this.sw$thunderWanderingTraderSpawnDelay;
    }
}
