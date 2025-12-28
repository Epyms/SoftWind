package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.ai.WanderToPositionGoal;
import ua.zeros.softwind.interfaces.IWanderTarget;

import java.util.UUID;

// Додає бойовий мод для крамаря
@SuppressWarnings("DataFlowIssue")
@Mixin(WanderingTrader.class)
public class MixinWanderingTrader extends PathfinderMob implements NeutralMob, IWanderTarget {
    @Shadow private BlockPos wanderTarget;
    @Unique private static final UniformInt SW$PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    @Unique private int softwind$remainingPersistentAngerTime;
    @Unique private UUID softwind$persistentAngerTarget;

    protected MixinWanderingTrader(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @SuppressWarnings("CodeBlock2Expr")
    @Inject(method = "registerGoals", at = @At("HEAD"), cancellable = true)
    protected void registerGoals(CallbackInfo ci) {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new UseItemGoal<>(this, PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.INVISIBILITY), SoundEvents.WANDERING_TRADER_DISAPPEARED, (p_289486_) -> {
            return this.level().isNight() && !p_289486_.isInvisible();
        }));
        this.goalSelector.addGoal(0, new UseItemGoal<>(this, new ItemStack(Items.MILK_BUCKET), SoundEvents.WANDERING_TRADER_REAPPEARED, (p_289487_) -> {
            return this.level().isDay() && p_289487_.isInvisible();
        }));

        this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1.33D, false));

        this.goalSelector.addGoal(1, new TradeWithPlayerGoal((WanderingTrader)(Object)this));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Zombie.class, 8.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Evoker.class, 12.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Vindicator.class, 8.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Vex.class, 8.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Pillager.class, 15.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Illusioner.class, 12.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Zoglin.class, 10.0F, 0.5D, 0.5D));
        this.goalSelector.addGoal(1, new PanicGoal(this, 0.5D));
        this.goalSelector.addGoal(1, new LookAtTradingPlayerGoal((WanderingTrader)(Object)this));
        this.goalSelector.addGoal(2, new WanderToPositionGoal((WanderingTrader)(Object)this, 2.0D, 0.35D));
        this.goalSelector.addGoal(4, new MoveTowardsRestrictionGoal(this, 0.35D));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 0.35D));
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
    }

    ///  NeutralMob  implementation  ///////////////////////////////////////////////////////////////////////////////////
    @Override
    public int getRemainingPersistentAngerTime() {
        return this.softwind$remainingPersistentAngerTime;
    }

    @Override
    public void setRemainingPersistentAngerTime(int angerTime) {
        this.softwind$remainingPersistentAngerTime = angerTime;
    }

    @Override
    public @Nullable UUID getPersistentAngerTarget() {
        return this.softwind$persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID angerTarget) {
        this.softwind$persistentAngerTarget = angerTarget;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(SW$PERSISTENT_ANGER_TIME.sample(this.random));
    }
}
