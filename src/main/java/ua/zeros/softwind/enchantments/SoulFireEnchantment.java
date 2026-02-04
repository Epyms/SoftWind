package ua.zeros.softwind.enchantments;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.NotNull;

public class SoulFireEnchantment extends Enchantment {

    protected SoulFireEnchantment(Enchantment.Rarity rarity, EquipmentSlot... equipmentSlots) {
        super(rarity, EnchantmentCategory.WEAPON, equipmentSlots);
    }

    public int getMinCost(int cost) {
        return 10 + 20 * (cost - 1);
    }

    public int getMaxCost(int cost) {
        return super.getMinCost(cost) + 50;
    }

    public boolean isTreasureOnly() {
        return true;
    }

    public boolean checkCompatibility(@NotNull Enchantment enchantment) {
        return super.checkCompatibility(enchantment) && enchantment != Enchantments.FIRE_ASPECT;
    }

//    public int getMaxLevel() {
//        return 3;
//    }

}
