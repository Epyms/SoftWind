package ua.zeros.softwind.server.container;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.item.BackpackItem;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class BackpackContainer implements Container {

    private final NonNullList<ItemStack> itemStacks;
    private final ItemStack backpackItemStack;
    private boolean isDirty;

    public BackpackContainer(ItemStack backpackItemStack) {
        this.itemStacks = BackpackItem.loadInventory(backpackItemStack);
        this.backpackItemStack = backpackItemStack;
    }

    @Override
    public int getContainerSize() {
        return this.itemStacks.size();
    }

    @Override
    public boolean isEmpty() {
        return this.itemStacks.isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.itemStacks.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        ItemStack itemstack = ContainerHelper.removeItem(this.itemStacks, slot, count);
        if (!itemstack.isEmpty()) {
            this.setChanged();
        }
        return itemstack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(this.itemStacks, slot);
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {
        this.itemStacks.set(slot, itemStack);
        if (itemStack.getCount() > this.getMaxStackSize()) {
            itemStack.setCount(this.getMaxStackSize());
        }

        this.setChanged();
    }

    public void onChangeItem(ItemStack itemStack) {
        for (ItemStack stack : this.itemStacks) {
            if (stack == itemStack) {
                BackpackItem.saveInventory(this.backpackItemStack,  this.itemStacks);
                this.setChanged();
            }
        }
    }

    @Override
    public void setChanged() { this.isDirty = true; }

    @Override
    public void stopOpen(Player player) {
        this.save();
    }

    public void save() {
        if (this.isDirty) BackpackItem.saveInventory(this.backpackItemStack,  this.itemStacks);
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {
        this.itemStacks.clear();
        this.setChanged();
    }
}
