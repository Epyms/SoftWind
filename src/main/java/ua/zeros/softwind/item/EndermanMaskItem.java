package ua.zeros.softwind.item;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class EndermanMaskItem extends BlockItem {

    public EndermanMaskItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public boolean isEnderMask(ItemStack stack, Player player, EnderMan enderMan) {
        // Можна додати додаткову перевірку, наприклад, чи предмет надітий у слот голови
        ItemStack headStack = player.getItemBySlot(EquipmentSlot.HEAD);
        return headStack.is(this);
    }
}
