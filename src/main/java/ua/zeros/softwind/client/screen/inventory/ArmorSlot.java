package ua.zeros.softwind.client.screen.inventory;

import com.mojang.datafixers.util.Pair;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.interfaces.IPlayerBackpackInventory;
import ua.zeros.softwind.item.BackpackItem;

public class ArmorSlot extends Slot {
    private final ResourceLocation[] textureEmptySlots;
    private final EquipmentSlot equipmentSlot;
    private final Player player;

    public ArmorSlot(Container container, int slot, int x, int y, EquipmentSlot equipmentSlot, Player player, ResourceLocation[] textureEmptySlots) {
        super(container, slot, x, y);
        this.textureEmptySlots = textureEmptySlots;
        this.equipmentSlot = equipmentSlot;
        this.player = player;
    }

    public void setByPlayer(@NotNull ItemStack newItemStack) {
        ArmorSlot.onEquipItem(this.player, this.equipmentSlot, newItemStack, this.getItem());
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

    public int getMaxStackSize() {
        return 1;
    }

    public boolean mayPlace(@NotNull ItemStack itemStack) {
        return itemStack.canEquip(this.equipmentSlot, player);
    }

    public boolean mayPickup(@NotNull Player player1) {
        ItemStack itemstack = this.getItem();
        return (itemstack.isEmpty() || player1.isCreative() || !EnchantmentHelper.hasBindingCurse(itemstack)) && super.mayPickup(player1);
    }

    public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
        return Pair.of(InventoryMenu.BLOCK_ATLAS, this.textureEmptySlots[this.equipmentSlot.getIndex()]);
    }

    static void onEquipItem(Player player, EquipmentSlot equipmentSlot, ItemStack newItemStack, ItemStack oldItemStack) {
        Equipable equipable = Equipable.get(newItemStack);
        if (equipable != null) {
            player.onEquipItem(equipmentSlot, oldItemStack, newItemStack);
        }
    }
}
