package ua.zeros.softwind.server;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.level.effects.FreezingEffect;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, SoftWind.MODID);

    public static final RegistryObject<MobEffect> FREEZING = MOB_EFFECTS.register("freezing", () -> new FreezingEffect(MobEffectCategory.NEUTRAL, 0x33FF55));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
