package ua.zeros.softwind.changer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;
import ua.zeros.softwind.changer.data_config.DataLoader;
import ua.zeros.softwind.client.ModSoundEvents;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.interfaces.IAttackDamageChanger;
import ua.zeros.softwind.interfaces.ItemStackPropertyChanger;
import ua.zeros.softwind.item.BrickItem;
import ua.zeros.softwind.item.DoorItem;
import ua.zeros.softwind.mixin.SoftwindPlugin;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ItemChanger {

    // Повна підміна
    @SubscribeEvent
    public static void onRegisterItems(RegisterEvent event) {
//        if (event.getRegistryKey().location().toString().equals("minecraft:item")) {
        if (event.getRegistryKey() == Registries.ITEM) {
            replaceItem(event, "brick", new BrickItem(new Item.Properties().stacksTo(64)));
            replaceItem(event, "nether_brick", new BrickItem(new Item.Properties().stacksTo(64)));

            ///  Зміна дверей, для механіки щита у зомбі  //////////////////////////////////////////////////////////////
            replaceBlockItem(event, new DoorItem(Blocks.IRON_DOOR, 6, 1, ModSoundEvents.IRON_DOOR_SHIELD_BLOCK.get(), new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.OAK_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.SPRUCE_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.BIRCH_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.JUNGLE_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.ACACIA_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.CHERRY_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.DARK_OAK_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.MANGROVE_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.BAMBOO_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.CRIMSON_DOOR, 4, 0.75F, new Item.Properties()));
            replaceBlockItem(event, new DoorItem(Blocks.WARPED_DOOR, 4, 0.75F, new Item.Properties()));

        }
    }

    public static void onChange() {
        changeItemStack(Items.APPLE, 4);
        changeItemStack(Items.MUSHROOM_STEW, 1);
        changeItemStack(Items.BREAD, 1);
        changeItemStack(Items.PORKCHOP, 1);
        changeItemStack(Items.COOKED_PORKCHOP, 1);
        changeItemStack(Items.GOLDEN_APPLE, 1);
        changeItemStack(Items.ENCHANTED_GOLDEN_APPLE, 1);
        changeItemStack(Items.COD, 1);
        changeItemStack(Items.SALMON, 1);
        changeItemStack(Items.TROPICAL_FISH, 1);
        changeItemStack(Items.PUFFERFISH, 1);
        changeItemStack(Items.COOKED_COD, 1);
        changeItemStack(Items.COOKED_SALMON, 1);
        changeItemStack(Items.COOKIE, 8);
        changeItemStack(Items.MELON_SLICE, 4);
        changeItemStack(Items.DRIED_KELP, 1);
        changeItemStack(Items.BEEF, 1);
        changeItemStack(Items.COOKED_BEEF, 1);
        changeItemStack(Items.CHICKEN, 1);
        changeItemStack(Items.COOKED_CHICKEN, 1);
        changeItemStack(Items.ROTTEN_FLESH, 64);
        changeItemStackAndDisableFoodEdible(Items.SPIDER_EYE, 64);
        changeItemStack(Items.CARROT, 4);
        changeItemStack(Items.POTATO, 4);
        changeItemStack(Items.BAKED_POTATO, 1);
        changeItemStackAndDisableFoodEdible(Items.POISONOUS_POTATO, 12);
        changeItemStack(Items.GOLDEN_CARROT, 1);
        changeItemStack(Items.PUMPKIN_PIE, 1);
        changeItemStack(Items.RABBIT, 1);
        changeItemStack(Items.COOKED_RABBIT, 1);
        changeItemStack(Items.RABBIT_STEW, 1);
        changeItemStack(Items.MUTTON, 1);
        changeItemStack(Items.COOKED_MUTTON, 1);
        changeItemStack(Items.CHORUS_FRUIT, 4);
        changeItemStack(Items.BEETROOT, 4);
        changeItemStack(Items.BEETROOT_SOUP, 1);
        changeItemStack(Items.SUSPICIOUS_STEW, 1);
        changeItemStack(Items.SWEET_BERRIES, 8);
        changeItemStack(Items.GLOW_BERRIES, 8);
        changeItemStack(Items.HONEY_BOTTLE, 16);
        changeItemStack(Items.POTION, 3);

        ///  Зміна шкоди від інструментів  /////////////////////////////////////////////////////////////////////////////
        changeToolsAttackDamage(Items.WOODEN_AXE, 3);
        changeToolsAttackDamage(Items.WOODEN_HOE, 0);
        changeToolsAttackDamage(Items.WOODEN_PICKAXE, 2);
        changeToolsAttackDamage(Items.WOODEN_SHOVEL, 1);
        changeToolsAttackDamage(Items.WOODEN_SWORD, 4);

        changeToolsAttackDamage(Items.STONE_AXE, 3);
        changeToolsAttackDamage(Items.STONE_HOE, 0);
        changeToolsAttackDamage(Items.STONE_PICKAXE, 2);
        changeToolsAttackDamage(Items.STONE_SHOVEL, 1);
        changeToolsAttackDamage(Items.STONE_SWORD, 4);

        changeToolsAttackDamage(Items.IRON_AXE, 3);
        changeToolsAttackDamage(Items.IRON_HOE, 0);
        changeToolsAttackDamage(Items.IRON_PICKAXE, 2);
        changeToolsAttackDamage(Items.IRON_SHOVEL, 1);
        changeToolsAttackDamage(Items.IRON_SWORD, 4);

        changeToolsAttackDamage(Items.GOLDEN_AXE, 3);
        changeToolsAttackDamage(Items.GOLDEN_HOE, 0);
        changeToolsAttackDamage(Items.GOLDEN_PICKAXE, 2);
        changeToolsAttackDamage(Items.GOLDEN_SHOVEL, 1);
        changeToolsAttackDamage(Items.GOLDEN_SWORD, 4);

        changeToolsAttackDamage(Items.DIAMOND_AXE, 3);
        changeToolsAttackDamage(Items.DIAMOND_HOE, 0);
        changeToolsAttackDamage(Items.DIAMOND_PICKAXE, 2);
        changeToolsAttackDamage(Items.DIAMOND_SHOVEL, 1);
        changeToolsAttackDamage(Items.DIAMOND_SWORD, 4);

        changeTools(Items.NETHERITE_AXE, 3, 12666);
        changeTools(Items.NETHERITE_HOE, 0, 12666);
        changeTools(Items.NETHERITE_PICKAXE, 2, 12666);
        changeTools(Items.NETHERITE_SHOVEL, 1, 12666);
        changeTools(Items.NETHERITE_SWORD, 4, 12666);

        ///  Зміна захисту у броні  ////////////////////////////////////////////////////////////////////////////////////
        changeToolsDurability(Items.NETHERITE_HELMET, 6666);
        changeToolsDurability(Items.NETHERITE_CHESTPLATE, 6666);
        changeToolsDurability(Items.NETHERITE_LEGGINGS, 6666);
        changeToolsDurability(Items.NETHERITE_BOOTS, 6666);

        /// Для предметів з інших модів  ///////////////////////////////////////////////////////////////////////////////
        if (SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION) {
            AetherCommon.changeStacksSize(ItemChanger::changeItemStack);
            AetherCommon.changeToolsDurability(ItemChanger::changeToolsDurability);
        }

        DataLoader.onChange(ItemChanger::changeToolsDurability, ItemChanger::changeToolsAttackDamage, ItemChanger::changeItemStack);
    }

    private static void replaceItem(RegisterEvent event, String id, Item item) {
        replaceItem(event, ResourceLocation.withDefaultNamespace(id), item);
    }

    @SuppressWarnings("deprecation")
    private static void replaceBlockItem(RegisterEvent event, BlockItem blockItem) {
        replaceItem(event, BuiltInRegistries.BLOCK.getKey(blockItem.getBlock()), blockItem);
    }

    private static void replaceItem(RegisterEvent event, ResourceLocation resourceLocation, Item item) {
        event.register(Registries.ITEM, resourceLocation, () -> item);
    }

    private static void changeItemStack(Item item, int newStackSize) {
        if (item instanceof ItemStackPropertyChanger itemStackPropertyChanger) itemStackPropertyChanger.softwind$setMaxItemStack(newStackSize);
//        ((ItemStackPropertyChanger)item).softwind$setMaxItemStack(newStackSize);
    }

    private static void changeItemStackAndDisableFoodEdible(Item item, int newStackSize) {
        if (item instanceof ItemStackPropertyChanger itemStackPropertyChanger) itemStackPropertyChanger.softwind$disableEdible();
//        ((ItemStackPropertyChanger)item).softwind$disableEdible();
        changeItemStack(item, newStackSize);
    }

    // Змінює шкоду від інструментів та їх міцність
    @SuppressWarnings("SameParameterValue")
    private static void changeTools(Item item, float damage, int durability) {
        changeToolsAttackDamage(item, damage);
        changeToolsDurability(item, durability);
    }

    private static void changeToolsDurability(Item item, int durability) {
        if (item instanceof ItemStackPropertyChanger itemStackPropertyChanger) itemStackPropertyChanger.softwind$setMaxDurability(durability);
//        ((ItemStackPropertyChanger)item).softwind$setMaxDurability(durability);
    }

    private static void changeToolsAttackDamage(Item item, float damage) {
        if (item instanceof IAttackDamageChanger iAttackDamageChanger) iAttackDamageChanger.softwind$setMaxAttackDamage(damage);
//        ((IAttackDamageChanger)item).softwind$setMaxAttackDamage(damage);
    }
}
