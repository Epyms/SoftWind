package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.ai.CreeperNearestAttackableTargetGoal;
import ua.zeros.softwind.entity.ai.CreeperRemoveBedGoal;
import ua.zeros.softwind.entity.ai.CreeperSwellAndJumpGoal;
import ua.zeros.softwind.interfaces.ICreeperBedTarget;
import ua.zeros.softwind.interfaces.SWBloodMoon;

// Кріпери тепер відчувають гравців крізь стіни, змінено радіус пошуку гравця
@SuppressWarnings({"DataFlowIssue"})
@Mixin(Creeper.class)
public class MixinCreeper extends Monster implements ICreeperBedTarget {
    protected MixinCreeper(EntityType<? extends Monster> entityType, Level level) { super(entityType, level); }

    ///   DATA   ///////////////////////////////////////////////////////////////////////////////////////////////////////
    // чи є додаткова ціль (ліжко), а не тільки LiveEntity цілі, потрібно для правильного вибору та активації CreeperSwellAndJumpGoal та CreeperRemoveBedGoal
    @Unique private boolean sw$additionalTarget = false;

    @Override
    public boolean sw$haveBedTarget() {
        return this.sw$additionalTarget;
    }

    @Override
    public void sw$setHaveBedTarget(boolean have) {
        this.sw$additionalTarget = have;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Заміна поведінки пошуку гравців та поведінку вибуху поруч
    @Override
    public void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
//        this.goalSelector.addGoal(2, new SwellGoal((Creeper)(Object)this));
        this.goalSelector.addGoal(2, new CreeperSwellAndJumpGoal((Creeper)(Object)this));
        this.goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Ocelot.class, 12.0F, 1.0D, 1.2D));
        this.goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Cat.class, 12.0F, 1.0D, 1.2D));
        this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.0D, false));

        this.goalSelector.addGoal(4, new CreeperRemoveBedGoal((Creeper)(Object)this, 1.0D, 16, false));

        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
        this.targetSelector.addGoal(1, new CreeperNearestAttackableTargetGoal<>(this, Player.class, false));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
//        this.targetSelector.addGoal(3, new CreeperRemoveBedGoal((Creeper)(Object)this, 1.0D, 16));
    }

    // кешування відстані, щоб не звертатися до атрибутів кожного тіка
    @Unique private float softwind$cashedFollowRange = 0;
    // Змінює відстань на якій кріпер відчуває та слідує до гравця під час Кривавого Місяця
    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {

//        StringBuilder stringBuilder = new StringBuilder();
//        this.goalSelector.getRunningGoals().forEach((wrappedGoal) -> {
//            stringBuilder.append(wrappedGoal.getGoal()).append(" | ");
//        });
//        if (!stringBuilder.isEmpty()) System.out.println("Goals: " + stringBuilder);

//        ModGoalUtil.printRunningGoals(this.goalSelector);


        if (this.level() instanceof SWBloodMoon iBloodMoon) {
            if (iBloodMoon.softwind$isBloodMoon()) {
                if (softwind$cashedFollowRange != 64.0F) {
                    softwind$changeFollowDistance(64.0F);
                    softwind$cashedFollowRange = 64.0F;
                }
            } else {
                if (softwind$cashedFollowRange != 32.0F) {
                    softwind$changeFollowDistance(32.0F);
                    softwind$cashedFollowRange = 32.0F;
                }
            }
        }
    }

    @Unique
    private void softwind$changeFollowDistance(float distance) {
        AttributeInstance followAttribute = this.getAttribute(Attributes.FOLLOW_RANGE);
        if (followAttribute != null) {
            followAttribute.setBaseValue(distance);
        }
    }
}
