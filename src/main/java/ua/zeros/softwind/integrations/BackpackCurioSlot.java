package ua.zeros.softwind.integrations;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;
import top.theillusivec4.curios.common.inventory.CurioSlot;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;
import ua.zeros.softwind.item.BackpackItem;

// слот з підтримкою наплічника
public class BackpackCurioSlot extends CurioSlot {
    private final Player player;

    public BackpackCurioSlot(Player player, IDynamicStackHandler handler, int index, String identifier, int xPosition, int yPosition, NonNullList<Boolean> renders, boolean canToggleRender) {
        super(player, handler, index, identifier, xPosition, yPosition, renders, canToggleRender);
        this.player = player;
    }

    @Override
    public void setByPlayer(@NotNull ItemStack newItemStack) {
        super.setByPlayer(newItemStack);

        if (!this.player.level().isClientSide && this.player instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            if (this.getItem().isEmpty() && iPlayerBackpackInventory.sw$getBackpackContainer() != null) {
                iPlayerBackpackInventory.sw$onEquipBackpack();
            } else if (newItemStack.getItem() instanceof BackpackItem) {
                iPlayerBackpackInventory.sw$onEquipBackpack();
            }
        }
    }

    public @NotNull ItemStack remove(int slot) {
        ItemStack itemStack = super.remove(slot);
        if (itemStack.getItem() instanceof BackpackItem && this.player instanceof IPlayerBackpackInventory iPlayerBackpackInventory) {
            iPlayerBackpackInventory.sw$onEquipBackpack();
        }
        return itemStack;
    }
}
