package ua.zeros.softwind.server;

import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.client.screen.inventory.BackpackMenu;

public class ModMenuType {
    public static final DeferredRegister<MenuType<?>> MENU_TYPE = DeferredRegister.create(ForgeRegistries.MENU_TYPES, SoftWind.MODID);

//    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK = MENU_TYPE.register("backpack", () -> new MenuType<>(BackpackMenu::new,  FeatureFlags.VANILLA_SET));

    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_6X15 = MENU_TYPE.register("backpack_6x15", () -> new MenuType<>(BackpackMenu::create6x15, FeatureFlags.VANILLA_SET));
    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_6X11 = MENU_TYPE.register("backpack_6x11", () -> new MenuType<>(BackpackMenu::create6x11, FeatureFlags.VANILLA_SET));
    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_5X9 = MENU_TYPE.register("backpack_5x9", () -> new MenuType<>(BackpackMenu::create5x9, FeatureFlags.VANILLA_SET));
    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_3X9 = MENU_TYPE.register("backpack_3x9", () -> new MenuType<>(BackpackMenu::create3x9, FeatureFlags.VANILLA_SET));
    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_2X9 = MENU_TYPE.register("backpack_2x9", () -> new MenuType<>(BackpackMenu::create2x9, FeatureFlags.VANILLA_SET));
    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_1X9 = MENU_TYPE.register("backpack_1x9", () -> new MenuType<>(BackpackMenu::create1x9, FeatureFlags.VANILLA_SET));
}
