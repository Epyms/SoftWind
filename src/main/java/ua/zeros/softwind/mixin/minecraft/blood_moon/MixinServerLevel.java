package ua.zeros.softwind.mixin.minecraft.blood_moon;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.RandomSequences;
import net.minecraft.world.level.CustomSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.level.storage.WritableLevelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.SWLevelData;
import ua.zeros.softwind.server.data.BloodMoonData;
import ua.zeros.softwind.server.data.PipeManagerData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

// Додавання даних Кривавого Місяця до рівня, їх збереження та підвантаження + виклик tick для даних
@Mixin(ServerLevel.class)
public abstract class MixinServerLevel extends Level implements SWLevelData {
    protected MixinServerLevel(WritableLevelData writableLevelData, ResourceKey<Level> dimension, RegistryAccess registryAccess, Holder<DimensionType> dimensionTypeHolder, Supplier<ProfilerFiller> fillerSupplier, boolean p_270904_, boolean p_270470_, long p_270248_, int p_270466_) {
        super(writableLevelData, dimension, registryAccess, dimensionTypeHolder, fillerSupplier, p_270904_, p_270470_, p_270248_, p_270466_);
    }

    @Shadow
    public abstract DimensionDataStorage getDataStorage();

    @Unique private BloodMoonData sw$bloodMoonData;
    @Unique private PipeManagerData sw$pipeManagerData;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(MinecraftServer p_214999_, Executor p_215000_, LevelStorageSource.LevelStorageAccess p_215001_, ServerLevelData p_215002_, ResourceKey<Level> p_215003_, LevelStem p_215004_, ChunkProgressListener p_215005_, boolean p_215006_, long p_215007_, List<CustomSpawner>  p_215008_, boolean p_215009_, RandomSequences p_288977_, CallbackInfo ci) {
        ServerLevel serverLevel = (ServerLevel)(Object)this;
        this.sw$bloodMoonData = this.getDataStorage().computeIfAbsent(compoundTag -> BloodMoonData.load(serverLevel, compoundTag), () -> new BloodMoonData(serverLevel), BloodMoonData.getFileId(this.dimensionTypeRegistration()));
        this.sw$pipeManagerData = this.getDataStorage().computeIfAbsent(compoundTag -> PipeManagerData.load(serverLevel, compoundTag), () -> new PipeManagerData(serverLevel), PipeManagerData.getFileId(this.dimensionTypeRegistration()));
    }

    @Inject(method = "tick", at = @At("RETURN"))
    public void tick(BooleanSupplier booleanSupplier, CallbackInfo ci) {
        this.sw$bloodMoonData.tick();
        this.sw$pipeManagerData.tick();
    }

    @Override @Unique
    public void sw$setBloodMoon(boolean enable) {
        this.sw$bloodMoonData.setBloodMoon(enable);
    }

    @Override @Unique
    public boolean sw$isBloodMoon() { return this.sw$bloodMoonData.isBloodMoon(); }

    @Override @Unique
    public BloodMoonData sw$getBloodMoonData() { return this.sw$bloodMoonData; }

    @Override @Unique
    public PipeManagerData sw$getPipeManagerData() { return this.sw$pipeManagerData; }
}
