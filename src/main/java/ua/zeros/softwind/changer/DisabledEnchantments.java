package ua.zeros.softwind.changer;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import ua.zeros.softwind.changer.data_config.DataLoader;

import java.util.HashSet;
import java.util.Set;

public class DisabledEnchantments {

    private static final Set<Enchantment> DISABLED_ENCHANTMENTS = new HashSet<>();

    private static void addAll() {
        Set<Enchantment> enchantments = Set.of(
                Enchantments.INFINITY_ARROWS,
                Enchantments.SWEEPING_EDGE,
                Enchantments.MENDING
        );

        DISABLED_ENCHANTMENTS.addAll(enchantments);
        DataLoader.addAllDisabledEnchantments(DISABLED_ENCHANTMENTS);
    }

    static {
        addAll();
    }

    public static boolean isDisabled(Enchantment enchantment) { return (DISABLED_ENCHANTMENTS.contains(enchantment)); }
}
