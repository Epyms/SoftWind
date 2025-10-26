package ua.zeros.softwind.utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public class CompoundTagUtil {
    public static SoundEvent readSoundEventFromNbt(CompoundTag compoundTag) {
        if (compoundTag.contains("location")) {
            ResourceLocation resourceLocation = ResourceLocation.parse(compoundTag.getString("location"));
            return SoundEvent.createFixedRangeEvent(resourceLocation, compoundTag.getFloat("range"));
        }
        return SoundEvents.EMPTY;
    }

    public static CompoundTag createNbtFromSoundEvent(SoundEvent soundEvent) {
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putString("location", soundEvent.getLocation().toString());
        compoundTag.putFloat("range", soundEvent.getRange(0));
        return compoundTag;
    }


    public static CompoundTag clearCompoundFromPosAndRot(CompoundTag compoundTag) {
        if (compoundTag.contains("Rotation")) compoundTag.remove("Rotation");
        if (compoundTag.contains("Pos")) compoundTag.remove("Pos");
        return compoundTag;
    }
}
