package ua.zeros.softwind.mixin.minecraft.explosive_furnance;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.IFurnace;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.level.EndStarExplosion;

import java.util.Map;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class MixinAbstractFurnaceBlockEntity extends BaseContainerBlockEntity implements IFurnace {

    @Unique private boolean sw$infinityFuel = false;
    @Unique private boolean sw$isExploding = false;

    protected MixinAbstractFurnaceBlockEntity(BlockEntityType<?> p_155076_, BlockPos p_155077_, BlockState p_155078_) {
        super(p_155076_, p_155077_, p_155078_);
    }

    @Unique public boolean sw$isInfinityFuel() {
        return this.sw$infinityFuel;
    }
    @Unique public void sw$setInfinityFuel(boolean state) {
        this.sw$infinityFuel = state;
    }

    @SuppressWarnings("deprecation")
    @Inject(method = "serverTick", at = @At("HEAD"), cancellable = true)
    private static void serverTick(Level level, BlockPos pos, BlockState blockState, AbstractFurnaceBlockEntity blockEntity, CallbackInfo ci) {
        AbstractFurnaceBlockEntityAccessor furnaceEntity = (AbstractFurnaceBlockEntityAccessor)blockEntity;
        IFurnace iFurnace = (IFurnace)blockEntity;

        boolean flag = furnaceEntity.isBurning();
        boolean flag1 = false;
        if (furnaceEntity.isBurning()) {
            furnaceEntity.setBurnTime(furnaceEntity.getBurnTime() - 1);
        }

        ItemStack itemStack = furnaceEntity.getInventory().get(1);
        boolean flag2 = !furnaceEntity.getInventory().get(0).isEmpty();
        boolean flag3 = !itemStack.isEmpty();
        if (furnaceEntity.isBurning() || flag3 && flag2) {
            Recipe<?> recipe;
            if (flag2) {
                recipe = furnaceEntity.getMatchGetter().getRecipeFor(blockEntity, level).orElse(null);
            } else {
                recipe = null;
            }

            int i = blockEntity.getMaxStackSize();
            if (!furnaceEntity.isBurning() && furnaceEntity.canAcceptRecipeOutput(level.registryAccess(), recipe, furnaceEntity.getInventory(), i)) {
                furnaceEntity.setBurnTime(furnaceEntity.getFuelTime(itemStack));
                furnaceEntity.setFuelTime(furnaceEntity.getBurnTime());

                /// ////////////////////////////////////////////////////////////////////////////////////////////////////
                if (itemStack.getItem().equals(ModItems.STAR_FUEL.get().asItem())) {
                    iFurnace.sw$setInfinityFuel(true);
                }
                /// ////////////////////////////////////////////////////////////////////////////////////////////////////

                if (furnaceEntity.isBurning() && !iFurnace.sw$isInfinityFuel()) {
                    flag1 = true;
                    if (flag3) {
                        Item item = itemStack.getItem();
                        itemStack.shrink(1);
                        if (itemStack.isEmpty()) {
                            Item item2 = item.getCraftingRemainingItem();
                            furnaceEntity.getInventory().set(1, item2 == null ? ItemStack.EMPTY : new ItemStack(item2));
                        }
                    }
                }
            }

            if (furnaceEntity.isBurning() && furnaceEntity.canAcceptRecipeOutput(level.registryAccess(), recipe, furnaceEntity.getInventory(), i)) {
                furnaceEntity.setCookTime(furnaceEntity.getCookTime() + 1);
                if (furnaceEntity.getCookTime() == furnaceEntity.getCookTimeTotal()) {
                    furnaceEntity.setCookTime(0);
                    furnaceEntity.setCookTimeTotal(furnaceEntity._getTotalCookTime(level, blockEntity));

                    /// Пічка вибухає після завершення плавки TNT  /////////////////////////////////////////////////////
                    if (furnaceEntity.getInventory().get(0).is(Items.TNT)) {
                        iFurnace.sw$explode();
                    } else {
                        if (furnaceEntity.craftRecipe(level.registryAccess(), recipe, furnaceEntity.getInventory(), i)) blockEntity.setRecipeUsed(recipe);
                    }
                    /// ////////////////////////////////////////////////////////////////////////////////////////////////

                    flag1 = true;
                }
            } else {
                furnaceEntity.setCookTime(0);
            }
        } else if (!furnaceEntity.isBurning() && furnaceEntity.getCookTime() > 0) {
            furnaceEntity.setCookTime(Mth.clamp(furnaceEntity.getCookTime() - 2, 0, furnaceEntity.getCookTimeTotal()));
        }

        if (flag != furnaceEntity.isBurning()) {
            flag1 = true;
            blockState = blockState.setValue(AbstractFurnaceBlock.LIT, furnaceEntity.isBurning());
            level.setBlock(pos, blockState, 3);
        }

        if (flag1) {
            sw$markDirty(level, pos, blockState);
        }

        ci.cancel();
    }

    @Unique
    public void sw$explode() {
        if (this.level != null && !this.level.isClientSide && !this.sw$isExploding) {
            AbstractFurnaceBlockEntityAccessor furnace = (AbstractFurnaceBlockEntityAccessor)this;

            boolean haveStarFuel     = furnace.getInventory().get(1).getItem().equals(ModItems.STAR_FUEL.get().asItem());
            boolean haveStarFuelItem = furnace.getInventory().get(0).getItem().equals(ModItems.STAR_FUEL.get().asItem());
            boolean haveTNT          = furnace.getInventory().get(0).getItem().equals(Items.TNT);

            if (haveStarFuel || haveStarFuelItem || haveTNT) {
                float explosiveStrength = 0.0F;
                explosiveStrength += haveTNT ? 4.0F : 0.0F;
                explosiveStrength += haveStarFuel || haveStarFuelItem ? 16.0F : 0.0F;
                explosiveStrength = Mth.clamp(explosiveStrength, 0.0F, 20.0F);

                furnace.getInventory().set(0, ItemStack.EMPTY);
                furnace.getInventory().set(1, ItemStack.EMPTY);
                furnace.getInventory().set(2, ItemStack.EMPTY);

                BlockPos pos = this.getBlockPos();
                EndStarExplosion.createAndExplode(level, pos.getX(), pos.getY(), pos.getZ(), explosiveStrength, haveStarFuel || haveStarFuelItem,  Level.ExplosionInteraction.TNT);
                this.sw$isExploding = true;
            }
        }
    }

    @Unique
    private static void sw$markDirty(Level level, BlockPos pos, BlockState state) {
        level.blockEntityChanged(pos);
        if (!state.isAir()) {
            level.updateNeighbourForOutputSignal(pos, state.getBlock());
        }
    }

    @ModifyReturnValue(method = "getFuel", at = @At("RETURN"))
    private static Map<Item, Integer> createFuelTimeMap(Map<Item, Integer> original) {
        original.put(ModItems.STAR_FUEL.get().asItem(), 1);
        return original;
    }
}
