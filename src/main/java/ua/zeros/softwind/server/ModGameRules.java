package ua.zeros.softwind.server;

import net.minecraft.world.level.GameRules;

public class ModGameRules {

    public static final GameRules.Key<GameRules.BooleanValue> BETA_KNOCKBACK = GameRules.register("beta_knockback", GameRules.Category.MOBS, GameRules.BooleanValue.create(true));

    public static void register(){}
}
