package ua.zeros.softwind.mixin.minecraft.food;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MixinPlayer extends LivingEntity {

    protected MixinPlayer(EntityType<? extends LivingEntity> entityType, Level level) { super(entityType, level); }

    @Shadow @Final private Abilities abilities;

    @Inject(method = "eat", at = @At("HEAD"), cancellable = true)
    public void eat(Level level, ItemStack itemStack, CallbackInfoReturnable<ItemStack> cir) {
        this.getFoodData().eat(itemStack.getItem(), itemStack, this);
        this.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.PLAYER_BURP, SoundSource.PLAYERS, 0.5F, this.level().random.nextFloat() * 0.1F + 0.9F);
        if ((Object)this instanceof ServerPlayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger((ServerPlayer)(Object)this, itemStack);
        }

        cir.setReturnValue(super.eat(this.level(), itemStack));
        cir.cancel();
    }

    @Inject(method = "canEat", at = @At("HEAD"), cancellable = true)
    public void canEat(boolean canAlwaysEat, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(this.abilities.invulnerable || canAlwaysEat || this.getHealth() != this.getMaxHealth());
    }

    @Shadow public abstract FoodData getFoodData();
    @Shadow public abstract void awardStat(Stat<?> p_36247_);
}
