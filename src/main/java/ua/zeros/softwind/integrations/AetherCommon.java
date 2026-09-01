package ua.zeros.softwind.integrations;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.AetherConfig;
import com.aetherteam.aether.item.AetherItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.ForgeRegistries;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;
import top.theillusivec4.curios.common.inventory.CurioSlot;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

@SuppressWarnings("DataFlowIssue")
public class AetherCommon {
    public static void setup () {
        if (!SoftwindPlugin.IS_AETHER_LOADED || !SoftwindPlugin.AETHER_INTEGRATION) return;

        if (FMLEnvironment.dist == Dist.CLIENT) {
            AetherConfig.CLIENT.legacy_models.set(true);
            AetherConfig.CLIENT.colder_lightmap.set(true);
            AetherConfig.CLIENT.enable_aether_menu_button.set(false);
            AetherConfig.CLIENT.enable_world_preview_button.set(false);
            AetherConfig.CLIENT.enable_world_preview.set(false);
            AetherConfig.CLIENT.enable_quick_load_button.set(false);

            AetherConfig.CLIENT.default_aether_menu.set("cumulus_menus:minecraft");
            AetherConfig.CLIENT.enable_trivia.set(false);
            AetherConfig.CLIENT.enable_silver_hearts.set(false);
            AetherConfig.CLIENT.disable_accessory_button.set(true);
            AetherConfig.CLIENT.enable_hammer_cooldown_overlay.set(false);
        }
//        else if (FMLEnvironment.dist == Dist.DEDICATED_SERVER) {
//        }

        // Common
        AetherConfig.COMMON.enable_startup_loot.set(false);
        AetherConfig.COMMON.show_patreon_message.set(false);
    }

    public static void setupDisabledItems(Set<ItemLike> items) {
        items.addAll(Set.of(
                AetherItems.INVISIBILITY_CLOAK.get(),
                AetherItems.REGENERATION_STONE.get(),
//                AetherItems.IRON_BUBBLE.get(),
                AetherItems.LIFE_SHARD.get(),

                AetherItems.IRON_RING.get(),
                AetherItems.IRON_PENDANT.get(),
                AetherItems.GOLDEN_RING.get(),
                AetherItems.GOLDEN_PENDANT.get(),
                AetherItems.ZANITE_RING.get(),
                AetherItems.ZANITE_PENDANT.get(),
                AetherItems.ICE_RING.get(),
                AetherItems.ICE_PENDANT.get(),

                AetherItems.SKYROOT_CHEST_BOAT.get(),
                AetherItems.SKYROOT_BOAT.get(),

                AetherItems.SKYROOT_SALMON_BUCKET.get(),
                AetherItems.SKYROOT_TROPICAL_FISH_BUCKET.get(),

                // Отримання предмету через реєстр, тому що блок реєструється по якомусь дебільному методу
                ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath(Aether.MODID, "skyroot_wood")),
                ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath(Aether.MODID, "stripped_skyroot_wood")),
                ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath(Aether.MODID, "golden_oak_wood")),
                ForgeRegistries.ITEMS.getValue(ResourceLocation.fromNamespaceAndPath(Aether.MODID, "skyroot_bed")),

                AetherItems.SKYROOT_STICK.get()
        ));
    }



    public static void changeStacksSize(BiConsumer<Item, Integer> biConsumer) {
        biConsumer.accept(AetherItems.BLUE_GUMMY_SWET.get(), 1);
        biConsumer.accept(AetherItems.GOLDEN_GUMMY_SWET.get(), 1);
//        biConsumer.accept(AetherItems.WHITE_APPLE.get(), 1);
        biConsumer.accept(AetherItems.ENCHANTED_BERRY.get(), 1);
        biConsumer.accept(AetherItems.BLUE_BERRY.get(), 2);
        biConsumer.accept(AetherItems.CANDY_CANE.get(), 2);
    }

    public static void changeToolsDurability(BiConsumer<Item, Integer> biConsumer) {
        biConsumer.accept(AetherItems.NETHERITE_GLOVES.get(), 6666);
    }

    public static void deleteSelfRecipe(BiConsumer<String, String> biConsumer) {
        biConsumer.accept(Aether.MODID, "iron_gloves");
        biConsumer.accept(Aether.MODID, "golden_gloves");
        biConsumer.accept(Aether.MODID, "diamond_gloves");
        biConsumer.accept(Aether.MODID, "zanite_gloves");
        biConsumer.accept(Aether.MODID, "gravitite_gloves");

        biConsumer.accept(Aether.MODID, "zanite_helmet");
        biConsumer.accept(Aether.MODID, "zanite_chestplate");
        biConsumer.accept(Aether.MODID, "zanite_leggings");
        biConsumer.accept(Aether.MODID, "zanite_boots");

        biConsumer.accept(Aether.MODID, "gravitite_helmet");
        biConsumer.accept(Aether.MODID, "gravitite_chestplate");
        biConsumer.accept(Aether.MODID, "gravitite_leggings");
        biConsumer.accept(Aether.MODID, "gravitite_boots");

        biConsumer.accept(Aether.MODID, "skyroot_axe");
        biConsumer.accept(Aether.MODID, "skyroot_shovel");
        biConsumer.accept(Aether.MODID, "skyroot_pickaxe");
        biConsumer.accept(Aether.MODID, "skyroot_sword");
        biConsumer.accept(Aether.MODID, "skyroot_axe");
        biConsumer.accept(Aether.MODID, "skyroot_hoe");

        biConsumer.accept(Aether.MODID, "holystone_axe");
        biConsumer.accept(Aether.MODID, "holystone_shovel");
        biConsumer.accept(Aether.MODID, "holystone_pickaxe");
        biConsumer.accept(Aether.MODID, "holystone_sword");
        biConsumer.accept(Aether.MODID, "holystone_axe");
        biConsumer.accept(Aether.MODID, "holystone_hoe");

        biConsumer.accept(Aether.MODID, "zanite_axe");
        biConsumer.accept(Aether.MODID, "zanite_shovel");
        biConsumer.accept(Aether.MODID, "zanite_pickaxe");
        biConsumer.accept(Aether.MODID, "zanite_sword");
        biConsumer.accept(Aether.MODID, "zanite_axe");
        biConsumer.accept(Aether.MODID, "zanite_hoe");

        biConsumer.accept(Aether.MODID, "gravitite_axe");
        biConsumer.accept(Aether.MODID, "gravitite_shovel");
        biConsumer.accept(Aether.MODID, "gravitite_pickaxe");
        biConsumer.accept(Aether.MODID, "gravitite_sword");
        biConsumer.accept(Aether.MODID, "gravitite_axe");
        biConsumer.accept(Aether.MODID, "gravitite_hoe");

        biConsumer.accept(Aether.MODID, "golden_dart");
        biConsumer.accept(Aether.MODID, "skyroot_fence");
        biConsumer.accept(Aether.MODID, "skyroot_fence_gate");
        biConsumer.accept(Aether.MODID, "ambrosium_torch");

        biConsumer.accept(Aether.MODID, "nature_staff");
    }

    public static void createAetherSlots(Player owner, Consumer<CurioSlot> slot) {
        LazyOptional<ICuriosItemHandler> curiosHandler = CuriosApi.getCuriosInventory(owner);

        String[] AETHER_IDENTIFIERS = new String[]{
                "aether_cape",
                "aether_gloves"
        };

        int xOffset = 77;
        int yOffset = 8;

        if (curiosHandler.isPresent()) {
            Map<String, ICurioStacksHandler> curioMap = curiosHandler.resolve().get().getCurios();
            for (String identifier : AETHER_IDENTIFIERS) {
                ICurioStacksHandler stacksHandler = curioMap.get(identifier);
                IDynamicStackHandler stackHandler = stacksHandler.getStacks();
                slot.accept(new BackpackCurioSlot(owner, stackHandler, 0, identifier, xOffset, yOffset, stacksHandler.getRenders(), stacksHandler.canToggleRendering()));
                yOffset += 18;
            }
        }
    }

    public static ItemStack getBackpackFromCape(Player player) {
        LazyOptional<ICuriosItemHandler> curiosHandler = CuriosApi.getCuriosInventory(player);
        Optional<SlotResult> optionalSlotResult = Optional.empty();

        if (curiosHandler.isPresent()) {
            optionalSlotResult = curiosHandler.resolve().get().findCurio("aether_cape", 0);
        }

        return optionalSlotResult.isPresent() ? optionalSlotResult.get().stack() : ItemStack.EMPTY;
    }
}
