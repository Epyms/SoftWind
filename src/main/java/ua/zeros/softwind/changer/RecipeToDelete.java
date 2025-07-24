package ua.zeros.softwind.changer;

import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("SameParameterValue")
public class RecipeToDelete {

    private static final List<ResourceLocation> RECIPE_TO_DELETE = new ArrayList<>();

    public static boolean contains(ResourceLocation resourceLocation) {
        return RECIPE_TO_DELETE.contains(resourceLocation);
    }

    private static void addToDelete(String namespace, String path) {
        RECIPE_TO_DELETE.add(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    static {
        addToDelete("minecraft", "bow");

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
    }
}
