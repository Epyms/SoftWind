package ua.zeros.softwind.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SoftWind.MODID);

    public static final RegistryObject<SoundEvent> USE_ENDER_LENS = SOUND_EVENTS.register("block.ender_lens.use", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "block.ender_lens.use")));

    public static final RegistryObject<SoundEvent> CAGE_BOX_PACK = SOUND_EVENTS.register("block.cage_box.pack", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "block.cage_box.pack")));
    public static final RegistryObject<SoundEvent> CAGE_BOX_UNPACK = SOUND_EVENTS.register("block.cage_box.unpack", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "block.cage_box.unpack")));
}
