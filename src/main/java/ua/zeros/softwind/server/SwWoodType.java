package ua.zeros.softwind.server;

import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Set;
import java.util.stream.Stream;

public class SwWoodType {
    public static final WoodType JACARANDA = WoodType.register(new WoodType("jacaranda", BlockSetType.OAK));
    public static final WoodType WILLOW = WoodType.register(new WoodType("willow", BlockSetType.OAK));
    public static final WoodType MAPLE = WoodType.register(new WoodType("maple", BlockSetType.OAK));
    public static final WoodType FARLANDS = WoodType.register(new WoodType("farlands", BlockSetType.OAK));

    private static final Set<WoodType> VALUES = new ObjectArraySet<>();
    static {
        VALUES.add(JACARANDA);
        VALUES.add(WILLOW);
        VALUES.add(MAPLE);
        VALUES.add(FARLANDS);
    }
    public static Stream<WoodType> values() {
        return VALUES.stream();
    }
}
