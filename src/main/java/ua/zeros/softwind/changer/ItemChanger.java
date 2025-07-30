package ua.zeros.softwind.changer;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;
import ua.zeros.softwind.interfaces.ItemStackPropertyChanger;
import ua.zeros.softwind.item.BrickItem;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ItemChanger {

    @SubscribeEvent
    public static void onRegisterItems(RegisterEvent event) {
        if (event.getRegistryKey().location().toString().equals("minecraft:item")) {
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

            replaceItem(event, "brick", new BrickItem(new Item.Properties().stacksTo(16)));
            replaceItem(event, "nether_brick", new BrickItem(new Item.Properties().stacksTo(16)));
        }
    }

    private static void replaceItem(RegisterEvent event, String id, Item item) {
        event.register(Registries.ITEM, ResourceLocation.withDefaultNamespace(id), () -> item);
    }

    private static void changeItemStack(Item item, int newStackSize) {
        ((ItemStackPropertyChanger)item).softwind$setMaxItemStack(newStackSize);
    }

    private static void changeItemStackAndDisableFoodEdible(Item item, int newStackSize) {
        ((ItemStackPropertyChanger)item).softwind$disableEdible();
        changeItemStack(item, newStackSize);
    }
}
