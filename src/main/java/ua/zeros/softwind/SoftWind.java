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
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.changer.ItemChanger;
import ua.zeros.softwind.client.Client;
import ua.zeros.softwind.client.ModParticleType;
import ua.zeros.softwind.client.ModSoundEvents;
import ua.zeros.softwind.data.custom.ModRecipeSerializers;
import ua.zeros.softwind.data.worldgen.features.SwFoliagePlacerType;
import ua.zeros.softwind.data.worldgen.features.SwTreeDecoratorType;
import ua.zeros.softwind.data.worldgen.features.SwTrunkPlacerType;
import ua.zeros.softwind.enchantments.ModEnchantments;
import ua.zeros.softwind.entity.SwBlockEntityType;
import ua.zeros.softwind.data.DataGen;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.integrations.AetherCommon;
import ua.zeros.softwind.item.ModCreativeTab;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.mixin.SoftwindPlugin;
import ua.zeros.softwind.registries.LakeDecoratorType;
import ua.zeros.softwind.registries.ProfessionVisualsType;
import ua.zeros.softwind.server.ModMobEffects;
import ua.zeros.softwind.server.ModGameRules;
import ua.zeros.softwind.server.ModMenuType;
import ua.zeros.softwind.server.ServerEvents;
import ua.zeros.softwind.server.levelgen.feature.SwGenFeatures;
import ua.zeros.softwind.server.network.ModNetwork;
import ua.zeros.softwind.server.sync.ModEntityDataSerializers;

import java.util.Locale;

@Mod(SoftWind.MODID)
public class SoftWind {

    public static final boolean DEV_BUILD = true;
    public static final String MODID = "softwind";
    public static final String MOD_VERSION = ModList.get().getModContainerById(MODID).map(modContainer -> modContainer.getModInfo().getVersion().toString()).orElse("unknown");

    public SoftWind(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;

        modEventBus.addListener(this::commonSetup);
//        modEventBus.addListener(this::onEntityAttributeCreation);
        MinecraftForge.EVENT_BUS.register(ServerEvents.class);

        ModGameRules.register();
        ModNetwork.register();

//        ModEntityDataSerializers.ENTITY_DATA_SERIALIZERS.register(modEventBus);

        SwGenFeatures.GEN_FEATURES.register(modEventBus);

        // data gen
        SwTrunkPlacerType.TRUNK_PLACER_TYPE.register(modEventBus);
        SwTreeDecoratorType.TREE_DECORATORS.register(modEventBus);
        SwFoliagePlacerType.FOLIAGE_PLACER_TYPE.register(modEventBus);

        ModItems.ITEMS.register(modEventBus);
        SwBlocks.BLOCKS.register(modEventBus);
        ModMenuType.MENU_TYPE.register(modEventBus);
        ModSoundEvents.SOUND_EVENTS.register(modEventBus);
        ModEnchantments.ENCHANTMENTS.register(modEventBus);
        ModCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        ModEntityType.ENTITY_TYPE.register(modEventBus);
        SwBlockEntityType.BLOCK_ENTITY_TYPE.register(modEventBus);
        ModParticleType.PARTICLES.register(modEventBus);
        ModRecipeSerializers.RECIPE_SERIALIZERS.register(modEventBus);
        ModMobEffects.MOB_EFFECTS.register(modEventBus);

        ProfessionVisualsType.VISUAL_TYPES.register(modEventBus);
        LakeDecoratorType.DECORATOR_TYPE.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(DataGen.class);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC, String.format(Locale.ROOT, "%s/%s.toml", MODID, MODID));
        DistExecutor.unsafeRunWhenOn( Dist.CLIENT, () -> () -> Client.onCreateClient(modEventBus, forgeEventBus));
        ServerEvents.onCreateServer(modEventBus, forgeEventBus);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        SwBlocks.registerFlammable();
        ModItems.registerCompostables();
        SwBlocks.registerAxeStrippables();

        ProfessionVisualsType.debug();
        ModEntityDataSerializers.register();

        AetherCommon.setup();
        ItemChanger.onChange();

        if (!SoftwindPlugin.LOADED_CORE_MIXINS.isEmpty()) {
            throw new RuntimeException("Unable to apply the mixin: the mod file was corrupted or the mixin class did not exist!");
        }
    }
}
