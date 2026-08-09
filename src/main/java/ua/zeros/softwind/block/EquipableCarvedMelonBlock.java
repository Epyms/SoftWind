package ua.zeros.softwind.block;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import org.jetbrains.annotations.NotNull;

public class EquipableCarvedMelonBlock extends CarvedMelonBlock implements Equipable {
    protected EquipableCarvedMelonBlock(Properties properties) {
        super(properties);
    }

    @Override public @NotNull EquipmentSlot getEquipmentSlot() { return EquipmentSlot.HEAD; }
}
