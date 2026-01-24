package ua.zeros.softwind.client.screen.inventory;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ShulkerBoxSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.item.BackpackItem;
import ua.zeros.softwind.server.ModMenuType;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.UUID;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class BackpackMenu extends AbstractContainerMenu {

    private final int inventoryLabelXOffset;
    private final String backpackTypeId;
    private final Container container;

    private BackpackMenu(RegistryObject<MenuType<BackpackMenu>> menuType, int containerId, Inventory inventory, int rowsCount, int rowsLength) {
        this(menuType, containerId, inventory, new SimpleContainer(rowsCount * rowsLength), rowsCount, rowsLength, BackpackItem.lockedBaclpackUUID);
    }

    public static BackpackMenu create6x15(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_6X15, containerId, inventory, 6, 15);
    }

    public static BackpackMenu create6x11(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_6X11, containerId, inventory, 6, 11);
    }

    public static BackpackMenu create5x9(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_5X9, containerId, inventory, 5, 9);
    }

    public static BackpackMenu create3x9(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_3X9, containerId, inventory, 3, 9);
    }

    public static BackpackMenu create2x9(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_2X9, containerId, inventory, 2, 9);
    }

    public static BackpackMenu create1x9(int containerId, Inventory inventory) {
        return new BackpackMenu(ModMenuType.BACKPACK_1X9, containerId, inventory, 1, 9);
    }

    public static BackpackMenu create(int containerId, Inventory inventory, Container container, BackpackItem backpackItem, UUID backpackUUID) {
        return new BackpackMenu(backpackItem.getMenuType(), containerId, inventory, container, backpackItem.rowsCount, backpackItem.rowsLength, backpackUUID);
    }

    public int getInventoryLabelXOffset() { return this.inventoryLabelXOffset; }
    public String getBackpackTypeId() { return this.backpackTypeId; }

    @SuppressWarnings("DataFlowIssue")
    public BackpackMenu(RegistryObject<MenuType<BackpackMenu>> menuType, int containerId, Inventory inventory, Container container, int rowsCount, int rowsLength, UUID backpackUUID) {
        super(menuType.get(), containerId);
        this.backpackTypeId = menuType.getId().getPath();
        checkContainerSize(container, rowsCount *  rowsLength);
        this.container = container;
        container.startOpen(inventory.player);

        int i = (rowsCount - 4) * 18;

        for(int k = 0; k < rowsCount; ++k) {
            for(int l = 0; l < rowsLength; ++l) {
                this.addSlot(new ShulkerBoxSlot(container, l + k * rowsLength, 8 + l * 18, 18 + k * 18));
            }
        }

        int c = Math.max(0, (rowsLength - 9) / 2) * 18; // зміщення основного інвентарю гравця, якщо слотів у ріду більше за 9
        this.inventoryLabelXOffset = c + 8;
        for(int i1 = 0; i1 < 3; ++i1) {
            for(int k1 = 0; k1 < 9; ++k1) {
                this.addSlot(new LockedSlot(inventory, k1 + i1 * 9 + 9, 8 + c + k1 * 18, 104 + i1 * 18 + i, backpackUUID));
            }
        }

        for(int j1 = 0; j1 < 9; ++j1) {
            this.addSlot(new LockedSlot(inventory, j1, 8 + c + j1 * 18, 162 + i, backpackUUID));
        }

    }

    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    public ItemStack quickMoveStack(Player player, int slotId) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotId);
        if (slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (slotId < this.container.getContainerSize()) {
                if (!this.moveItemStackTo(itemstack1, this.container.getContainerSize(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack1, 0, this.container.getContainerSize(), false)) {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }
}
