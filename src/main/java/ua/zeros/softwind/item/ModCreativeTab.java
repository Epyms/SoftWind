package ua.zeros.softwind.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

@SuppressWarnings("unused")
public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoftWind.MODID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MODE_TABS.register(SoftWind.MODID, () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(ModItems.CLOTH_BLOCK.get()::getDefaultInstance)
            .title(Component.translatable("tab." + SoftWind.MODID + ".main"))
            .displayItems((parameters, output) -> addToModCreativeTab(output)).build());

    private static void addToModCreativeTab(CreativeModeTab.Output output) {

        output.accept(ModItems.CLOTH_BLOCK.get());

        output.accept(ModItems.BEER_HIDE.get());
        output.accept(ModItems.CLOTH.get());

        output.accept(ModItems.SWEET_BERRY_BUSH.get());

        output.accept(ModItems.ROUGH_BED.get());

        output.accept(getMagickStick());
        output.accept(Items.DEBUG_STICK);
    }

    private static ItemStack getMagickStick() {
        ItemStack stack = new ItemStack(ModItems.MAGIC_STICK.get());
        stack.enchant(Enchantments.BLOCK_EFFICIENCY, 5);
        stack.enchant(Enchantments.SMITE, 5);
        stack.enchant(Enchantments.MOB_LOOTING, 3);
        stack.enchant(Enchantments.BLOCK_FORTUNE, 3);
        stack.enchant(Enchantments.KNOCKBACK, 1);

        String[] lore = {
                "",
                "ПКМ по рослині миттєво вирощує її",
        };

        ListTag loreList = new ListTag();
        for (String line : lore) {
            loreList.add(net.minecraft.nbt.StringTag.valueOf(Component.Serializer.toJson(Component.literal(line))));
        }

        CompoundTag nbt = stack.getOrCreateTag();
        CompoundTag display = nbt.getCompound("display");
        display.put("Lore", loreList);
        nbt.put("display", display);

        return stack;
    }
}
