package ua.zeros.softwind.interfaces;

import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.server.container.BackpackContainer;

public interface IPlayerBackpackInventory {
    BackpackContainer sw$getBackpackContainer();
    void sw$onChangeItem(ItemStack itemStack);
    void sw$onEquipBackpack();
}
