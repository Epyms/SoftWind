package ua.zeros.softwind.item;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.client.screen.inventory.BackpackMenu;

public class DyeableBackpackItem extends BackpackItem implements DyeableLeatherItem {
    public DyeableBackpackItem(Properties properties, RegistryObject<MenuType<BackpackMenu>> menuType, int rowsCount, int rowsLength) {
        super(properties, menuType, rowsCount, rowsLength);
    }
}
