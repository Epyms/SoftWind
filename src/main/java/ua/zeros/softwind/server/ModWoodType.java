package ua.zeros.softwind.server;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ModWoodType {
    public static final WoodType JACARANDA = WoodType.register(new WoodType("jacaranda", BlockSetType.OAK));
    public static final WoodType WILLOW = WoodType.register(new WoodType("willow", BlockSetType.OAK));
    public static final WoodType MAPLE = WoodType.register(new WoodType("maple", BlockSetType.OAK));
    public static final WoodType FARLANDS = WoodType.register(new WoodType("farlands", BlockSetType.OAK));
}
