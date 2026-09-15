package ua.zeros.softwind.item.capability;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.item.BubblesGunItem;

public class BubbleGunCapabilityProvider implements ICapabilitySerializable<CompoundTag> {
    public static final Capability<BubbleGunCapability> DATA = CapabilityManager.get(new CapabilityToken<>(){});
    public static final ResourceLocation CAPABILITY_ID = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "bubble_gun");

    private final BubbleGunCapability instance = new BubbleGunCapability();
    private final LazyOptional<BubbleGunCapability> optional = LazyOptional.of(() -> this.instance);

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction side) {
        return DATA.orEmpty(capability, this.optional);
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("bubble_fuel", Mth.clamp(this.instance.getFuel(), 0, BubblesGunItem.MAX_FUEL));
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        deserializeToData(this.instance, nbt);
    }

    /// Зчитування даних з nbt в інстанс Capabilit
    public static void serializeFromData(BubbleGunCapability data, CompoundTag nbt) {
        nbt.putInt("bubble_fuel", Mth.clamp(data.getFuel(), 0, BubblesGunItem.MAX_FUEL));
    }

    /// Зчитування даних з nbt в інстанс Capabilit
    public static void deserializeToData(BubbleGunCapability data, CompoundTag nbt) {
        if (nbt.contains("bubble_fuel")) data.setFuel(nbt.getInt("bubble_fuel"));
    }
}
