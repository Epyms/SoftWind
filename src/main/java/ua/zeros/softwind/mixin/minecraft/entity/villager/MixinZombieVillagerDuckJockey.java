package ua.zeros.softwind.mixin.minecraft.entity.villager;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import ua.zeros.softwind.entity.ai.DuckJockeyTridentAttackGoal;

// реалізує інтерфейс для дальніх атак, працює коли зомбі селянин дитина duckJockey з тризубом у руках
@Mixin(ZombieVillager.class)
public abstract class MixinZombieVillagerDuckJockey extends Zombie implements RangedAttackMob {

    public MixinZombieVillagerDuckJockey(EntityType<? extends Zombie> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void addBehaviourGoals() {
        super.addBehaviourGoals();
        this.goalSelector.addGoal(1, new DuckJockeyTridentAttackGoal(this, 1.0D, 40, 60, 10.0F));
    }

    @Override
    public void performRangedAttack(@NotNull LivingEntity livingEntity, float p_33318_) {
        ThrownTrident throwntrident = new ThrownTrident(this.level(), (ZombieVillager)(Object)this, new ItemStack(Items.TRIDENT));
        double d0 = livingEntity.getX() - this.getX();
        double d1 = livingEntity.getY(0.3333333333333333D) - throwntrident.getY();
        double d2 = livingEntity.getZ() - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        throwntrident.shoot(d0, d1 + d3 * (double)0.2F, d2, 1.6F, (float)(14 - this.level().getDifficulty().getId() * 4));
        this.playSound(SoundEvents.DROWNED_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity(throwntrident);
    }
}
