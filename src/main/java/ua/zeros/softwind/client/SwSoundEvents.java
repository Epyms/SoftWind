package ua.zeros.softwind.client;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;

public class SwSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SoftWind.MODID);

    public static final RegistryObject<SoundEvent> DUCK_AMBIENT = register("entity.duck.ambient");
    public static final RegistryObject<SoundEvent> DUCK_DEATH = register("entity.duck.death");
    public static final RegistryObject<SoundEvent> DUCK_HURT = register("entity.duck.hurt");
    public static final RegistryObject<SoundEvent> DUCK_STEP = register("entity.duck.step");

    public static final RegistryObject<SoundEvent> USE_ENDER_LENS = register("block.ender_lens.use");

    public static final RegistryObject<SoundEvent> IRON_DOOR_SHIELD_BLOCK = register("item.iron_door_shield.block");

    public static final RegistryObject<SoundEvent> CAGE_BOX_PACK = register("block.cage_box.pack");
    public static final RegistryObject<SoundEvent> CAGE_BOX_UNPACK = register("block.cage_box.unpack");

    public static final RegistryObject<SoundEvent> BUBBLE_GUN_SHOOT = register("item.bubble_gun.shoot");
    public static final RegistryObject<SoundEvent> SOAP_BUBBLE = register("particle.soap_bubble.pop");

    public static final RegistryObject<SoundEvent> GEYSER_ERUPTION_START = register("block.potent_sulfur.geyser_eruption");
    public static final RegistryObject<SoundEvent> GEYSER_ERUPTION_ACTIVE = register("block.potent_sulfur.geyser_eruption_active");
    public static final RegistryObject<SoundEvent> GEYSER_CONTINUOUS_START = register("block.potent_sulfur.geyser_continuous_eruption");
    public static final RegistryObject<SoundEvent> GEYSER_CONTINUOUS_ACTIVE = register("block.potent_sulfur.geyser_continuous_eruption_active");
    public static final RegistryObject<SoundEvent> NOXIOUS_GAS = register("block.potent_sulfur.noxious_gas");

    private static RegistryObject<SoundEvent> register(String id) {
        return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id)));
    }
}
