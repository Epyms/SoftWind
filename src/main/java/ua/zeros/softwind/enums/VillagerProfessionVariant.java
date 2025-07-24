package ua.zeros.softwind.enums;

import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum VillagerProfessionVariant implements StringRepresentable {

    VARIANT_1("variant_1"),
    VARIANT_2("variant_2"),
    VARIANT_3("variant_3"),
    VARIANT_4("variant_4"),
    VARIANT_5("variant_5"),
    VARIANT_6("variant_6"),
    VARIANT_7("variant_7");


    private final String name;

    VillagerProfessionVariant(String name) { this.name = name; }

    @Override
    public @NotNull String getSerializedName() { return this.name; }

    public String toString() {
        return this.name;
    }

    public static VillagerProfessionVariant byName(String name) {
        return VillagerProfessionVariant.valueOf(name.toUpperCase());
    }

    public static VillagerProfessionVariant getRandomVariant() {
        RandomSource random = RandomSource.create();
        return switch (random.nextInt(1, 8)) {
            case 2 -> VARIANT_2;
            case 3 -> VARIANT_3;
            case 4 -> VARIANT_4;
            case 5 -> VARIANT_5;
            case 6 -> VARIANT_6;
            case 7 -> VARIANT_7;
            default -> VARIANT_1;
        };
    }
}
