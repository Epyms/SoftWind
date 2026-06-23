package ua.zeros.softwind.item.capability;

import com.mojang.logging.LogUtils;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.registries.ProfessionVisualsType;

public class HatItemCapabilityProvider implements ICapabilitySerializable<CompoundTag> {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final Capability<HatItemCapability> HAT_DATA = CapabilityManager.get(new CapabilityToken<>(){});
    public static final ResourceLocation HAT_CAPABILITY_ID = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "hat_data");

    private final HatItemCapability instance = new HatItemCapability();
    private final LazyOptional<HatItemCapability> optional = LazyOptional.of(() -> this.instance);

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction side) {
        return HAT_DATA.orEmpty(capability, this.optional);
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        ResourceLocation id = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getKey(this.instance.getVisualsType());
        if (id != null) tag.putString("hatType", id.toString());
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        deserializeToData(this.instance, nbt);
    }

    /// Зчитування даних з nbt в інстанс Capabilit
    public static void deserializeToData(HatItemCapability data, CompoundTag nbt) {
        ProfessionVisualsType visualsType = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getValue(ResourceLocation.parse(nbt.getString("hatType")));
        if (visualsType != null)  {
            data.setVisualsType(visualsType);
        } else {
            LOGGER.warn("failed to deserialize HatItemCapabilityProvider: hatType=null");
        }
    }
}
