package ua.zeros.softwind.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.item.capability.HatItemCapability;
import ua.zeros.softwind.item.capability.HatItemCapabilityProvider;
import ua.zeros.softwind.registries.ProfessionVisualsType;

import java.util.Optional;

public class HatItem extends Item implements Equipable {

    public HatItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }

//    @Override
//    public SoundEvent getEquipSound() {
//        return Equipable.super.getEquipSound();
//    }

    public static ItemStack getHatStack(ProfessionVisualsType visuals) {
        ItemStack hatStack = ModItems.VILLAGER_HAT.get().getDefaultInstance();
        CompoundTag tag = hatStack.getOrCreateTag();

        ResourceLocation id = ProfessionVisualsType.VISUAL_TYPE_REGISTRY.get().getKey(visuals);
        if (id != null) tag.putString("hatType", id.toString());

        hatStack.setTag(tag);
        hatStack.getCapability(HatItemCapabilityProvider.HAT_DATA).ifPresent(hatData -> hatData.setVisualsType(visuals));

        return hatStack;
    }

    public static ResourceLocation getHatTexture(ItemStack hatStack) {
        Optional<HatItemCapability> data = hatStack.getCapability(HatItemCapabilityProvider.HAT_DATA).resolve();
        return data.isEmpty() ? ProfessionVisualsType.EMPTY.get().texture : data.get().getTexture();
    }

    // для синхронізації Capabilit з клієнтом
    @Override
    public void readShareTag(ItemStack hatStack, @Nullable CompoundTag nbt) {
        super.readShareTag(hatStack, nbt);
        if  (nbt == null) return;

        Optional<HatItemCapability> data = hatStack.getCapability(HatItemCapabilityProvider.HAT_DATA).resolve();
        data.ifPresent(hatItemCapability -> HatItemCapabilityProvider.deserializeToData(hatItemCapability, nbt));
    }
}
