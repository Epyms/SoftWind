package ua.zeros.softwind.server;

import net.minecraft.world.level.GameRules;

public class ModGameRules {

    public static final GameRules.Key<GameRules.BooleanValue> BETA_KNOCKBACK = GameRules.register("betaKnockback", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));
    public static final GameRules.Key<GameRules.BooleanValue> BLOOD_MOON_CYCLE = GameRules.register("doBloodMoon", GameRules.Category.MISC, GameRules.BooleanValue.create(true));

    public static void register(){}
}
