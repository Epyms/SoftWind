package ua.zeros.softwind.mixin.minecraft.changer.item_changer;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.ItemStackPropertyChanger;

// Дозволяє змінювати розмір стаку предмет та чи можна цей предмет їсти (isEdible)
@Mixin(Item.class)
public class MixinItem implements ItemStackPropertyChanger {

    @Shadow @Final public static int MAX_STACK_SIZE = 64;
    @Unique private static final int MAX_DURABILITY = 64000;

    @Shadow @Final private int maxStackSize;
    @Unique private int softwind$maxStackSize = -1;

    @Shadow @Final private int maxDamage;
    @Unique private int softwind$maxDamage = -1;

    @Shadow @Final private  FoodProperties foodProperties;
    @Unique private boolean softwind$edible = true;

    @Inject(method = "getMaxStackSize", at = @At("HEAD"), cancellable = true)
    public final void getMaxStackSize(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(softwind$maxStackSize != -1 ? softwind$maxStackSize : maxStackSize);
    }

    @Inject(method = "isEdible", at = @At("HEAD"), cancellable = true)
    public void isEdible(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(this.foodProperties != null && softwind$edible);
    }

    @Override
    public void softwind$setMaxItemStack(int newStackSize) {
        if (newStackSize > 0 && newStackSize <= MAX_STACK_SIZE) softwind$maxStackSize = newStackSize;
    }

    @Override
    public void softwind$disableEdible() {
        softwind$edible = false;
    }

    @Inject(method = "getMaxDamage", at = @At("HEAD"), cancellable = true)
    public final void getMaxDamage(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(softwind$maxDamage != -1 ? softwind$maxDamage : maxDamage);
    }

    @Override
    public void softwind$setMaxDurability(int durability) {
        if (durability > 0 && durability <= MAX_DURABILITY) softwind$maxDamage = durability;
    }
}
