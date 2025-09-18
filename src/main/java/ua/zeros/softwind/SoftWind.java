package ua.zeros.softwind;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.client.Client;
import ua.zeros.softwind.client.ModSoundEvents;
import ua.zeros.softwind.entity.ModBlockEntityType;
import ua.zeros.softwind.data.DataGen;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.item.ModCreativeTab;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.ModDataSerializers;
import ua.zeros.softwind.server.ModGameRules;
import ua.zeros.softwind.server.ServerEvents;
import ua.zeros.softwind.server.network.ModNetwork;

import java.util.Locale;

@Mod(SoftWind.MODID)
public class SoftWind {

    public static final String MODID = "softwind";
    public static final String MOD_VERSION = ModList.get().getModContainerById(MODID).map(modContainer -> modContainer.getModInfo().getVersion().toString()).orElse("unknown");

    public SoftWind(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(ServerEvents.class);

        ModDataSerializers.register();
        ModGameRules.register();
        ModNetwork.register();

        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModSoundEvents.SOUND_EVENTS.register(modEventBus);
        ModCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        ModEntityType.ENTITY_TYPE.register(modEventBus);
        ModBlockEntityType.BLOCK_ENTITY_TYPE.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(DataGen.class);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC, String.format(Locale.ROOT, "%s.toml", MODID));
        DistExecutor.unsafeRunWhenOn( Dist.CLIENT, () -> () -> Client.onCreateClient(modEventBus, forgeEventBus));
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        ModBlocks.registerFlammable();
        ModBlocks.registerCompostables();
        ModBlocks.registerAxeStrippables();
    }

}
