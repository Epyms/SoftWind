package ua.zeros.softwind.enums;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.SoftWind;

public enum WolfVariant implements StringRepresentable {

    GRAY("gray"),
    BROWN("brown"),
    BLACK("black"),
    LIGHT("light");

    private final String name;
    private final ResourceLocation textureLocation;
    private final ResourceLocation textureLocationTame;
    private final ResourceLocation textureLocationAngry;


    WolfVariant(String name) {
        this.textureLocation = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/wolf/wolf_" + name + ".png");
        this.textureLocationTame = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/wolf/wolf_" + name + "_tame.png");
        this.textureLocationAngry = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/entity/wolf/wolf_" + name + "_angry.png");
        this.name = name;
    }

    @Override
    public @NotNull String getSerializedName() { return this.name; }

    public String toString() {
        return this.name;
    }

    public ResourceLocation getTextureLocation() { return this.textureLocation; }
    public ResourceLocation getTextureLocationTame() { return this.textureLocationTame; }
    public ResourceLocation getTextureLocationAngry() { return this.textureLocationAngry; }

    public static WolfVariant byName(String name) {
        return WolfVariant.valueOf(name.toUpperCase());
    }

    public static WolfVariant getRandomVariant() {
        RandomSource random = RandomSource.create();
        return switch (random.nextInt(1, 5)) {
            case 2 -> BROWN;
            case 3 -> BLACK;
            case 4 -> LIGHT;
            default -> GRAY;
        };
    }

}
