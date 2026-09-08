package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.entity.ai.*;
import ua.zeros.softwind.interfaces.IWanderTarget;
import ua.zeros.softwind.interfaces.minecraft.IronGolemShears;

import java.util.UUID;

///  Додає бойовий мод для крамаря, то нормальну можливість їздити верхи на коні
///  Також додає механіку зрізання гарбуза з голови
@SuppressWarnings({"DataFlowIssue", "WrongEntityDataParameterClass"})
@Mixin(WanderingTrader.class)
public abstract class MixinWanderingTrader extends AbstractVillager implements NeutralMob, IWanderTarget, IronGolemShears {
    @Shadow private BlockPos wanderTarget;
    @Unique private static final UniformInt SW$PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    @Unique private UUID sw$persistentAngerTarget;
    @Unique private int sw$drinkCooldown;

    @Unique private static final EntityDataAccessor<Integer> SW$DATA_REMAINING_ANGER_TIME = SynchedEntityData.defineId(WanderingTrader.class, EntityDataSerializers.INT);
    @Unique private static final EntityDataAccessor<Boolean> SW$DATA_PUMPKIN = SynchedEntityData.defineId(WanderingTrader.class, EntityDataSerializers.BOOLEAN);

    protected MixinWanderingTrader(EntityType<? extends AbstractVillager> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SW$DATA_REMAINING_ANGER_TIME, 0);
        this.entityData.define(SW$DATA_PUMPKIN, true);
    }

    @Inject(method = "registerGoals", at = @At("HEAD"), cancellable = true)
    protected void registerGoals(CallbackInfo ci) {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new UseItemGoal<>(this, PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.INVISIBILITY), SoundEvents.WANDERING_TRADER_DISAPPEARED, (wanderingTrader) -> {
            boolean canUse = this.level().isNight() && !(this.level().getThunderLevel(1) > 0) && !wanderingTrader.isInvisible() && this.sw$drinkCooldown <= 0 && !wanderingTrader.isAngry();
            if (canUse) this.sw$drinkCooldown = 60;
            return canUse;
        }));
        this.goalSelector.addGoal(0, new UseItemGoal<>(this, new ItemStack(Items.MILK_BUCKET), SoundEvents.WANDERING_TRADER_REAPPEARED, (wanderingTrader) -> {
            boolean canUse = this.level().isDay() && wanderingTrader.isInvisible() && this.sw$drinkCooldown <= 0;
            if (canUse) this.sw$drinkCooldown = 60;
            return canUse;
        }));

//        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1.33D, false));
        this.goalSelector.addGoal(0, new MeleeAttackWithVehicleGoal(this, 1.33D, 2.0F, true));

        this.goalSelector.addGoal(1, new TradeWithPlayerGoal((WanderingTrader)(Object)this));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Zombie.class, 8.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Evoker.class, 12.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Vindicator.class, 8.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Vex.class, 8.0F, 0.5D, 0.5D, 2.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Pillager.class, 15.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Illusioner.class, 12.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new AvoidEntityWithVehicleGoal<>(this, Zoglin.class, 10.0F, 0.5D, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new PanicWithVehicleGoal(this, 0.5D, 3.0D));
        this.goalSelector.addGoal(1, new LookAtTradingPlayerGoal((WanderingTrader)(Object)this));
        this.goalSelector.addGoal(2, new WanderToPositionWithVehicleGoal((WanderingTrader)(Object)this, 2.0D, 0.35D, 3.0D));
        this.goalSelector.addGoal(4, new MoveTowardsRestrictionGoal(this, 0.35D));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollWithVehicleGoal(this, 0.35D, 3.0D));
        this.goalSelector.addGoal(9, new InteractGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));

        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)));
        ci.cancel();
    }

    @Unique
    public @Nullable BlockPos softwind$getWanderTarget() {
        return this.wanderTarget;
    }

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void aiTick(CallbackInfo ci) {
        if (!this.level().isClientSide) this.updatePersistentAnger((ServerLevel)this.level(), true);
        if (this.isAngry() || this.getTarget() != null) {
            if (this.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) this.setItemSlot(EquipmentSlot.MAINHAND, Items.NETHERITE_HOE.getDefaultInstance());
        }
        if (this.sw$drinkCooldown > 0) this.sw$drinkCooldown--;
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    public void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack handStack = player.getItemInHand(interactionHand);
        if (!player.getAbilities().instabuild && handStack.getItem() == Items.SHEARS && this.sw$readyForShearing()) {
            this.sw$shear(SoundSource.PLAYERS);
            this.gameEvent(GameEvent.SHEAR, player);
            if (!this.level().isClientSide) {
                handStack.hurtAndBreak(1, player, (player1) -> player1.broadcastBreakEvent(interactionHand));
            }
            this.setTarget(player);
            cir.setReturnValue(InteractionResult.sidedSuccess(this.level().isClientSide));
        }
    }

    ///  Допоміжні методи зрізання гарбуза з голови  ///////////////////////////////////////////////////////////////////
    @Unique
    public boolean sw$readyForShearing() {
        return this.isAlive() && this.sw$havePumpkin();
    }

    @Unique
    public void sw$shear(SoundSource soundSource) {
        this.level().playSound(null, this, SoundEvents.SNOW_GOLEM_SHEAR, soundSource, 1.0F, 1.0F);
//        if (!this.level().isClientSide()) {
//            this.sw$setPumpkin(false);
//            this.spawnAtLocation(new ItemStack(Items.CARVED_PUMPKIN), 1.7F);
//        }
    }


    ///  Збереження NBT  ///////////////////////////////////////////////////////////////////////////////////////////////
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putBoolean("Pumpkin", this.sw$havePumpkin());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("Pumpkin")) {
            this.sw$setPumpkin(compoundTag.getBoolean("Pumpkin"));
        }
    }

    /// Змінює зміщення по вертикалі коли верхи на коні
    @Override
    public double getMyRidingOffset() { return -0.45D; }

    @Override
    public float getVoicePitch() {
        return this.isAngry() ? super.getVoicePitch() * 0.1F : super.getVoicePitch();
    }

    ///  NeutralMob  implementation  ///////////////////////////////////////////////////////////////////////////////////
    @Override
    public int getRemainingPersistentAngerTime() {
        return this.entityData.get(SW$DATA_REMAINING_ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int angerTime) {
        this.entityData.set(SW$DATA_REMAINING_ANGER_TIME, angerTime);
    }

    @Override
    public @Nullable UUID getPersistentAngerTarget() {
        return this.sw$persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID angerTarget) {
        this.sw$persistentAngerTarget = angerTarget;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(SW$PERSISTENT_ANGER_TIME.sample(this.random));
    }

    /// IronGolemShears  ///////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public boolean sw$havePumpkin() {
        return this.entityData.get(SW$DATA_PUMPKIN);
    }

    @Override
    public void sw$setPumpkin(boolean havePumpkin) {
        this.entityData.set(SW$DATA_PUMPKIN, havePumpkin);
    }
}
