package ua.zeros.softwind.enums;

import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum VillagerSkinColorVariant implements StringRepresentable {

    WHITE("white"),
    BROWN("brown"),
    GREY("grey");

    private final String name;

    VillagerSkinColorVariant(String name) { this.name = name; }

    @Override
    public @NotNull String getSerializedName() { return this.name; }

    public String toString() {
        return this.name;
    }


    public static VillagerSkinColorVariant byName(String name) {
        return VillagerSkinColorVariant.valueOf(name.toUpperCase());
    }

    public static VillagerSkinColorVariant getRandomVariant() {
        RandomSource random = RandomSource.create();
        return switch (random.nextInt(1, 4)) {
            case 2 -> BROWN;
            case 3 -> GREY;
            default -> WHITE;
        };
    }
}
