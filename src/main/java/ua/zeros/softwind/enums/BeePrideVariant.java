package ua.zeros.softwind.enums;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;

public enum BeePrideVariant implements StringRepresentable {
    EMPTY("empty"),
    PRIDE1("pride1"),
    PRIDE2("pride2"),
    PRIDE3("pride3"),
    PRIDE4("pride4"),
    PRIDE5("pride5"),
    PRIDE6("pride6");

    private final ResourceLocation textureLocation;
    private final String name;

    BeePrideVariant(String name) {
        this.textureLocation = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/bee/" + name + ".png");
        this.name = name;
    }

    @Override
    public @NotNull String getSerializedName() { return this.name; }

    public ResourceLocation getTexture() { return this.textureLocation; }
    public boolean isEmpty() { return this == EMPTY; }

    public static BeePrideVariant byName(String name) {
        return BeePrideVariant.valueOf(name.toUpperCase());
    }

    // /summon minecraft:bee ~ ~ ~ {pride_variant:"PRIDE5"}
    public static BeePrideVariant getRandomVariant(RandomSource randomSource) {
        return switch (randomSource.nextInt(1, 7)) { // на 1 більше щоб від 1 до 3 це будуть результати 1 та 2
            case 1 -> PRIDE1;
            case 2 -> PRIDE2;
            case 3 -> PRIDE3;
            case 4 -> PRIDE4;
            case 5 -> PRIDE5;
            case 6 -> PRIDE6;
            default -> EMPTY;
        };
    }
}
