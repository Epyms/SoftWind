package ua.zeros.softwind.client.screen.inventory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class LockedSlot extends Slot {
    private final boolean isLocked;

    public LockedSlot(Container container, int slot, int x, int y, UUID lockedItemUUID) {
        super(container, slot, x, y);
        CompoundTag tag = this.getItem().getTag();
        this.isLocked = tag != null && tag.contains("backpack_uuid") && tag.getUUID("backpack_uuid").equals(lockedItemUUID);
    }

    @Override
    public boolean mayPickup(@NotNull Player player) {
        return !this.isLocked && super.mayPickup(player);
    }
}
