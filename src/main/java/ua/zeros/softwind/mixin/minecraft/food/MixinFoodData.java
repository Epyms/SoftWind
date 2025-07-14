package ua.zeros.softwind.mixin.minecraft.food;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodData.class)
public class MixinFoodData {

    @Shadow private int foodLevel = 20;
    @Shadow private float saturationLevel;
    @Shadow private float exhaustionLevel;
    @Shadow private int tickTimer;

    // вимикає зміну голоду та негативні ефекти від голоду
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    public void tick(Player player, CallbackInfo ci) {
        Difficulty difficulty = player.level().getDifficulty();

        // лікування гравця якщо увімкнено мирний режим
        if (difficulty == Difficulty.PEACEFUL) {
            ++this.tickTimer;
            if (this.tickTimer >= 40) {
                player.heal(1.0F);
                this.tickTimer = 0;
            }
        }

        ci.cancel();
    }

    @Inject(method = "eat(Lnet/minecraft/world/item/Item;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/LivingEntity;)V", at = @At("HEAD"), cancellable = true, remap = false)
    public void eat(Item item, ItemStack itemStack, LivingEntity livingEntity, CallbackInfo ci) {
        if (item.isEdible()) {
            FoodProperties foodproperties = itemStack.getFoodProperties(livingEntity);
            // зменшення поживної цінності для деяких предметів
            float multiplier = Items.ROTTEN_FLESH.equals(item) ? 0.03F : Items.COOKIE.equals(item) ? 0.5F : 1.0F;
            if (foodproperties != null) livingEntity.heal(Math.min(livingEntity.getMaxHealth(), foodproperties.getNutrition() * multiplier));
        }
        ci.cancel();
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"), cancellable = true)
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        this.foodLevel = 20;
        this.tickTimer = 0;
        this.saturationLevel = 20;
        this.exhaustionLevel = 20;
        ci.cancel();
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"), cancellable = true)
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        this.foodLevel = 20;
        this.tickTimer = 0;
        this.saturationLevel = 20;
        this.exhaustionLevel = 20;
        ci.cancel();
    }
}
