package ua.zeros.softwind.enums;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

public enum FluidLoggedType implements StringRepresentable {

    EMPTY("empty", Fluids.EMPTY, 0),
    WATER("water", Fluids.WATER, 0),
    LAVA("lava", Fluids.LAVA, 15);

    private final String name;
    private final Fluid fluid;
    private final int light;

    FluidLoggedType(String name, Fluid fluid, int light) {
        this.light = light;
        this.fluid = fluid;
        this.name = name;
    }

    @Override
    public @NotNull String getSerializedName() { return this.name; }

    public Fluid getFluid() { return fluid; }
    public String toString() {
        return this.name;
    }
    public boolean isEmpty() { return this == EMPTY; }
    public int getLightLevel() { return this.light; }

    public ItemStack getFilledBucked() {
        return this.fluid.getBucket().getDefaultInstance();
    }

    public static FluidLoggedType getTypeFromFluid(Fluid fluid) {
        if (fluid == Fluids.WATER) return FluidLoggedType.WATER;
        if (fluid == Fluids.LAVA) return FluidLoggedType.LAVA;
        return FluidLoggedType.EMPTY;
    }

    public static boolean isSupportFluidType(Fluid fluid) {
        return fluid == Fluids.WATER || fluid == Fluids.LAVA;
    }
}
