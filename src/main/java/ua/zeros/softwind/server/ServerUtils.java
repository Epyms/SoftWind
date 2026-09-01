package ua.zeros.softwind.server;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.server.ServerLifecycleHooks;
import ua.zeros.softwind.interfaces.minecraft.CustomPrimaryLevelData;

public class ServerUtils {
    public static final int FARLANDS_START = 12550821;

    public static int getFarlandsStart() {
        MinecraftServer minecraftServer = ServerLifecycleHooks.getCurrentServer();
        if (minecraftServer != null && minecraftServer.getWorldData() instanceof CustomPrimaryLevelData customPrimaryLevelData) {
            return customPrimaryLevelData.sw$getFarlandsStart();
        }
        return FARLANDS_START;
    }

    /// Повертає кількість здоров'я яке може відновити їжа
    public static float getHealthRecoveryValueByFood(LivingEntity livingEntity, ItemStack itemStack) {
        FoodProperties foodProperties = itemStack.getFoodProperties(livingEntity);
        float multiplier = Items.ROTTEN_FLESH.equals(itemStack.getItem()) ? 0.03F : Items.COOKIE.equals(itemStack.getItem()) ? 0.5F : 1.0F;
        return foodProperties == null ? 0.0F : foodProperties.getNutrition() * multiplier;
    }
}
