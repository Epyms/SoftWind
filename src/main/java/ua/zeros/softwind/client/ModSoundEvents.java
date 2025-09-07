package ua.zeros.softwind.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

@SuppressWarnings({"SameParameterValue"})
public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SoftWind.MODID);

    public static final RegistryObject<SoundEvent> ENDERMAN_TELEPORT = SOUND_EVENTS.register("block.ender_lens.use", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "block.ender_lens.use")));
}
