package ua.zeros.softwind.data;

import net.minecraft.resources.ResourceLocation;
import ua.zeros.softwind.SoftWind;

public class ModBuiltInLootTables {
    public static final ResourceLocation DECORATED_POD = register("chests/decorated_pods");

    @SuppressWarnings("SameParameterValue")
    private static ResourceLocation register(String name) {
        return ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, name);
    }
}
