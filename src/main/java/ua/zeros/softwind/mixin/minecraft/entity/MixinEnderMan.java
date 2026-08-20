package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.ai.EndermanLeaveLivingEntityGoal;
import ua.zeros.softwind.entity.ai.EndermanTakeLivingEntityGoal;
import ua.zeros.softwind.interfaces.IEnderMan;
import ua.zeros.softwind.interfaces.IMob;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.sync.CarriedEntity;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;
import ua.zeros.softwind.utils.CompoundTagUtil;

import java.util.Optional;

@SuppressWarnings({"WrongEntityDataParameterClass", "DataFlowIssue", "deprecation"})
@Mixin(EnderMan.class)
public class MixinEnderMan extends Monster implements IEnderMan {
    @Unique private static final EntityDataAccessor<Optional<CarriedEntity>> SW$DATA_CARRY_ENTITY = SynchedEntityData.defineId(EnderMan.class, ModEntityDataSerializers.OPTIONAL_ENTITY_TYPE);
    @Unique private SoundEvent softwind$carryEntitySound = null;
    @Unique private float softwind$carryEntityVolume = 0.0F;
    @Unique private float softwind$carryEntityPitch = 0.0F;
    @Unique private int softwind$carryEntitySoundTime = 0;

    protected MixinEnderMan(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "registerGoals", at = @At("TAIL"))
    protected void registerGoals(CallbackInfo ci) {
        this.goalSelector.addGoal(10, new EndermanLeaveLivingEntityGoal((EnderMan) (Object)this));
        this.goalSelector.addGoal(11, new EndermanTakeLivingEntityGoal((EnderMan) (Object)this));
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SW$DATA_CARRY_ENTITY, Optional.empty());
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (this.entityData.get(SW$DATA_CARRY_ENTITY).isPresent() && this.softwind$carryEntitySound != null && this.random.nextInt(1000) < this.softwind$carryEntitySoundTime++) {
            this.level().playSound(null, this.getOnPos(), this.softwind$carryEntitySound, SoundSource.NEUTRAL, this.softwind$carryEntityVolume, this.softwind$carryEntityPitch);
            this.softwind$carryEntitySoundTime = -80;
        }
    }

    protected void dropCustomDeathLoot(@NotNull DamageSource damageSource, int p_34292_, boolean p_34293_) {
        super.dropCustomDeathLoot(damageSource, p_34292_, p_34293_);
        Entity entity = damageSource.getEntity();
        if (entity instanceof Creeper creeper) {
            if (creeper.canDropMobsSkull()) {
                creeper.increaseDroppedSkulls();
                this.spawnAtLocation(new ItemStack(ModItems.ENDERMAN_HEAD.get()));
            }
        }
    }

    ///  NBT  //////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        this.softwind$getCarriedEntity().ifPresent((carriedEntity -> {
            CompoundTag carriedEntityNbt = new CompoundTag();
            carriedEntityNbt.putInt("entityTypeId", BuiltInRegistries.ENTITY_TYPE.getId(carriedEntity.entityType()));
            carriedEntityNbt.put("entityNbtData", carriedEntity.entityNbt());
            carriedEntityNbt.putUUID("uuid", carriedEntity.entityUUID());

            CompoundTag soundTag = CompoundTagUtil.createNbtFromSoundEvent(this.softwind$carryEntitySound);
            soundTag.putFloat("volume", this.softwind$carryEntityVolume);
            soundTag.putFloat("pitch", this.softwind$carryEntityPitch);
            carriedEntityNbt.put("ambientSound", soundTag);

            compoundTag.put("carriedEntity", carriedEntityNbt);
        }));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("carriedEntity")) {
            CompoundTag carriedEntityNbt = compoundTag.getCompound("carriedEntity");
            CarriedEntity carriedEntity = CarriedEntity.create(
                    BuiltInRegistries.ENTITY_TYPE.byId(carriedEntityNbt.getInt("entityTypeId")),
                    carriedEntityNbt.getCompound("nbt"),
                    carriedEntityNbt.getUUID("uuid"));

            CompoundTag soundTag = carriedEntityNbt.getCompound("ambientSound");
            this.softwind$carryEntitySound = CompoundTagUtil.readSoundEventFromNbt(soundTag);
            this.softwind$carryEntityVolume = soundTag.getFloat("volume");
            this.softwind$carryEntityPitch = soundTag.getFloat("pitch");
            this.entityData.set(SW$DATA_CARRY_ENTITY, Optional.of(carriedEntity));
        }
    }

    @Override
    public void die(@NotNull DamageSource damageSource) {
        if (!this.level().isClientSide()) {
            this.softwind$getCarriedEntity().ifPresent(carriedEntity -> {
                Entity entity = carriedEntity.entityType().create((ServerLevel) this.level(), carriedEntity.entityNbt(), (entity1) -> {
                    entity1.deserializeNBT(carriedEntity.entityNbt());
                    entity1.moveTo(this.position().x(), this.position().y(), this.position().z(), this.getYRot(), this.getXRot());  // повторне встановлення позиції, тому що десереалізація встановлює позицію де підбирався моб
                }, this.getOnPos(), MobSpawnType.TRIGGERED, true, true);

                this.level().addFreshEntity(entity);
            });
        }
        super.die(damageSource);
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override @Unique
    public Optional<CarriedEntity> softwind$getCarriedEntity() {
        return this.entityData.get(SW$DATA_CARRY_ENTITY);
    }

    @Override @Unique
    public void softwind$setCarriedEntity(LivingEntity livingEntity) {
        Optional<CarriedEntity> optional = Optional.empty();
        if (livingEntity != null) {
            optional = Optional.of(new CarriedEntity(livingEntity.getType(), CompoundTagUtil.clearCompoundFromPosAndRot(livingEntity.serializeNBT()), livingEntity.getUUID()));
            if (livingEntity instanceof IMob iMob) {
                this.softwind$carryEntitySound = iMob.softwind$getAmbientSound();
                this.softwind$carryEntityVolume = iMob.softwind$getSoundVolume();
                this.softwind$carryEntityPitch = iMob.softwind$getVoicePitch();
            }
        }
        this.entityData.set(SW$DATA_CARRY_ENTITY, optional);
    }
}
