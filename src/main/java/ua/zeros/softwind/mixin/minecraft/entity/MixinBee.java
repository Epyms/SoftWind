package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.enums.BeePrideVariant;
import ua.zeros.softwind.interfaces.IBeePride;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

import java.time.LocalDate;

///  Додавання прайд варіанту розфарбування бджоли під час дати Місяця Гордості
@Mixin(Bee.class)
public abstract class MixinBee extends Animal implements IBeePride {
    @Unique @SuppressWarnings("WrongEntityDataParameterClass")
    private static final EntityDataAccessor<BeePrideVariant> PRIDE_VARIANT = SynchedEntityData.defineId(Bee.class, ModEntityDataSerializers.BEE_PRIDE_VARIANT);

    protected MixinBee(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    public void constructor(EntityType<? extends Bee> entityType, Level level, CallbackInfo ci) {
        if (!level.isClientSide()) this.sw$setRandomPrideVariant();
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(PRIDE_VARIANT, BeePrideVariant.EMPTY);
    }

    @Unique
    public void sw$setRandomPrideVariant() {
        LocalDate today = LocalDate.now();
        this.entityData.set(PRIDE_VARIANT, today.getMonthValue() == 6 ? BeePrideVariant.getRandomVariant(this.random) : BeePrideVariant.EMPTY);
    }

    ///  NBT теги  /////////////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putString("pride_variant", this.getEntityData().get(PRIDE_VARIANT).toString());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("pride_variant")) this.getEntityData().set(PRIDE_VARIANT, BeePrideVariant.byName(compoundTag.getString("pride_variant")));
    }

    ///  IBeePride  ////////////////////////////////////////////////////////////////////////////////////////////////////
    @Unique@Override
    public BeePrideVariant sw$getVariant() {
        return this.entityData.get(PRIDE_VARIANT);
    }
}
