package ua.zeros.softwind.changer;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.Set;

public class DisabledEnchantments {

    private static final Set<Enchantment> DISABLED_ENCHANTMENTS = Set.of(
            Enchantments.INFINITY_ARROWS,
            Enchantments.SWEEPING_EDGE,
            Enchantments.MENDING
    );

    public static boolean isDisabled(Enchantment enchantment) { return (DISABLED_ENCHANTMENTS.contains(enchantment)); }
}
