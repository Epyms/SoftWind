package ua.zeros.softwind.mixin.minecraft.explosive_furnance;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractFurnaceBlockEntity.class)
public interface AbstractFurnaceBlockEntityAccessor {

    @Accessor("litTime") int getBurnTime();
    @Accessor("litTime") void setBurnTime(int burnTime);

    @Accessor("litDuration") void setFuelTime(int fuelTime);

    @Accessor("cookingProgress") int getCookTime();
    @Accessor("cookingProgress") void setCookTime(int cookTime);

    @Accessor("cookingTotalTime") int getCookTimeTotal();
    @Accessor("cookingTotalTime") void setCookTimeTotal(int cookTimeTotal);

    @Accessor("items") NonNullList<ItemStack> getInventory();

    @Accessor("quickCheck") RecipeManager.CachedCheck<Container, ? extends AbstractCookingRecipe> getMatchGetter();

    @Invoker("isLit") boolean isBurning();
    @Invoker("getTotalCookTime") int _getTotalCookTime(Level level, AbstractFurnaceBlockEntity furnace);
    @Invoker("burn") boolean craftRecipe(RegistryAccess registryManager, @Nullable Recipe<?> recipe, NonNullList<ItemStack> slots, int count);
    @Invoker("getBurnDuration") int getFuelTime(ItemStack fuel);
    @Invoker("canBurn") boolean canAcceptRecipeOutput(RegistryAccess registryManager, @Nullable Recipe<?> recipe, NonNullList<ItemStack> slots, int count);
}
