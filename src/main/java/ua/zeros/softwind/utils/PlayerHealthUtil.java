package ua.zeros.softwind.utils;

import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

public class PlayerHealthUtil {
    public static final int MAX_EXPERIENCE_LEVEL_FOR_HEART = 45;

    public static boolean calculateAndSetPlayerMaxHealth(Player player, boolean heal) {
        int expLevel = player.experienceLevel;
        float maxHealth = 10.0F + (float) (Math.min(expLevel, 30) / 6) * 2; // до базового здоров'я 10, додається додаткове здоров'я, кожні 6 рівнів до 30-го

        // додаткове здоров'я вище базового рівня 20 (10 сердець), від 30-го рівня і до 45-го
        if (expLevel >= 33) {
            int exp = Math.min(expLevel - 30, 15); // обмежено 15 рівнями
            maxHealth += (float) (exp / 3) * 2;
        }

        AttributeInstance attributeInstance = player.getAttribute(Attributes.MAX_HEALTH);
        if (attributeInstance != null) {
            // обмеження зменшення рівня здоров'я нижче 20 (10 сердець), якщо уже здобуто їх за досвід, зникають тільки додаткові 5 сердець що вище 10 коли рівень витрачається
            float currentHealth = (float) attributeInstance.getBaseValue();
            if (!heal && currentHealth <= 20 && maxHealth < currentHealth) maxHealth = currentHealth;

            attributeInstance.setBaseValue(maxHealth);
            player.setHealth(heal ? maxHealth : player.getHealth()); // вилікувати гравця до максимального здоров'я
            return true;
        }

        return false;
    }

    // повертає кількість рівнів досвіду необхідних для отримання додаткового серця, повертає -1 якщо досягнуто максимальної кількості сердець (45 рівень і вище)
    public static int getLevelsToNextHeart(Player player) {
        int expLevel = player.experienceLevel;
        if (expLevel >= MAX_EXPERIENCE_LEVEL_FOR_HEART) return -1;
        if (expLevel >= 30) {
            return 3 - (expLevel - 30) % 3;
        } else {
            return 6 - expLevel % 6;
        }
    }
}
