package ua.zeros.softwind.enchantments;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, SoftWind.MODID);

    public static final RegistryObject<Enchantment> SOUL_FIRE = ENCHANTMENTS.register("soul_fire", () -> new SoulFireEnchantment(Enchantment.Rarity.VERY_RARE, EquipmentSlot.MAINHAND));
}
