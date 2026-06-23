package ua.zeros.softwind.server;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodData {
    public static final FoodProperties BOWL_OF_GLASS = new FoodProperties.Builder().nutrition(4).effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 160, 0), 1.0F).effect(() -> new MobEffectInstance(MobEffects.HARM, 1, 0), 1.0F).alwaysEat().build();
    public static final FoodProperties CHOCOLATE_BAR = new FoodProperties.Builder().nutrition(3).build();
    public static final FoodProperties COOKED_EGG = new FoodProperties.Builder().nutrition(3).meat().build();
    public static final FoodProperties ICECREAM = new FoodProperties.Builder().nutrition(12).alwaysEat().build();
    public static final FoodProperties MEAT_SANDWICH = new FoodProperties.Builder().nutrition(12).meat().build();
    public static final FoodProperties FISH_SANDWICH = new FoodProperties.Builder().nutrition(10).meat().build();
    public static final FoodProperties EGG_SANDWICH = new FoodProperties.Builder().nutrition(7).meat().build();
    public static final FoodProperties HONEY_SANDWICH = new FoodProperties.Builder().nutrition(10).build();
    public static final FoodProperties CHOCOLATE_SANDWICH = new FoodProperties.Builder().nutrition(7).build();
}
