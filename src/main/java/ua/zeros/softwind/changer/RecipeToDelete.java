package ua.zeros.softwind.changer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressWarnings("SameParameterValue")
public class RecipeToDelete {

    private static final List<ResourceLocation> RECIPE_TO_DELETE = new ArrayList<>();
    private static final List<String> RECIPE_TO_DELETE_ST = new ArrayList<>();

    public static boolean contains(ResourceLocation resourceLocation) {
        return RECIPE_TO_DELETE.contains(resourceLocation);
    }

    public static boolean contains(String id) {
        return RECIPE_TO_DELETE_ST.contains(id);
    }

    private static void addToDelete(String namespace, String path) {
        RECIPE_TO_DELETE.add(ResourceLocation.fromNamespaceAndPath(namespace, path));
        RECIPE_TO_DELETE_ST.add(namespace + ":" + path);
    }

    private static void addAllDisabledItem() {
        for (Iterator<ItemLike> it = DisableItem.getInstance().getIterator(); it.hasNext(); ) {
            ResourceLocation resourceLocation = ForgeRegistries.ITEMS.getKey((Item) it.next());
            if (resourceLocation != null) {
                RECIPE_TO_DELETE.add(resourceLocation);
                RECIPE_TO_DELETE_ST.add(resourceLocation.toString());
            }
        }
    }

    // Список для видалення тільки рецептів, не чіпаючи предмети
    static {
        addToDelete("minecraft", "bow");
        addToDelete("minecraft", "oak_boat");
        addToDelete("minecraft", "spyglass");
        addToDelete("minecraft", "iron_door");
        addToDelete("minecraft", "lightning_rod");
        addToDelete("minecraft", "lodestone");

        addToDelete("minecraft", "pink_dye_from_peony"); // тому що замінений колір квітки й відповідно барвник з неї

        addToDelete("minecraft", "leather_helmet");
        addToDelete("minecraft", "leather_chestplate");
        addToDelete("minecraft", "leather_leggings");

        addToDelete("minecraft", "iron_helmet");
        addToDelete("minecraft", "iron_chestplate");
        addToDelete("minecraft", "iron_leggings");
        addToDelete("minecraft", "iron_boots");

        addToDelete("minecraft", "golden_helmet");
        addToDelete("minecraft", "golden_chestplate");
        addToDelete("minecraft", "golden_leggings");
        addToDelete("minecraft", "golden_boots");

        addToDelete("minecraft", "diamond_helmet");
        addToDelete("minecraft", "diamond_chestplate");
        addToDelete("minecraft", "diamond_leggings");
        addToDelete("minecraft", "diamond_boots");

        addToDelete("minecraft", "white_bed");
        addToDelete("minecraft", "light_gray_bed");
        addToDelete("minecraft", "gray_bed");
        addToDelete("minecraft", "black_bed");
        addToDelete("minecraft", "brown_bed");
        addToDelete("minecraft", "red_bed");
        addToDelete("minecraft", "orange_bed");
        addToDelete("minecraft", "yellow_bed");
        addToDelete("minecraft", "lime_bed");
        addToDelete("minecraft", "green_bed");
        addToDelete("minecraft", "cyan_bed");
        addToDelete("minecraft", "light_blue_bed");
        addToDelete("minecraft", "blue_bed");
        addToDelete("minecraft", "purple_bed");
        addToDelete("minecraft", "magenta_bed");
        addToDelete("minecraft", "pink_bed");

        addAllDisabledItem();

        if (SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION) {
            AetherCommon.deleteSelfRecipe(RecipeToDelete::addToDelete);
        }
    }
}
