package ua.zeros.softwind.data;

import net.minecraft.data.DataGenerator;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.provider.*;
import ua.zeros.softwind.data.worldgen.biome.SwBiomeData;
import ua.zeros.softwind.data.worldgen.features.SwFeatures;
import ua.zeros.softwind.data.worldgen.structure.SwProcessorLists;
import ua.zeros.softwind.data.worldgen.structure.SwStructures;


@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        System.out.println("start generating data...");
        DataGenerator generator = event.getGenerator();

        // WorldGen
        generator.addProvider(true, new SwStructures(generator.getPackOutput(), event.getLookupProvider()));
        generator.addProvider(true, new SwProcessorLists(generator.getPackOutput(), event.getLookupProvider()));
        generator.addProvider(true, new SwFeatures(generator.getPackOutput(), event.getLookupProvider()));
        SwBiomeData swBiomeData = new SwBiomeData(generator.getPackOutput(), event.getLookupProvider());
        generator.addProvider(true, swBiomeData);

        // Tags
        ModBlockTagsProvider modBLockTagsProvider = new ModBlockTagsProvider(generator.getPackOutput(), event.getLookupProvider(), event.getExistingFileHelper());
        generator.addProvider(true, modBLockTagsProvider);
        generator.addProvider(true, new ModItemTagsProvider(generator.getPackOutput(), event.getLookupProvider(), modBLockTagsProvider.contentsGetter(), event.getExistingFileHelper()));

        generator.addProvider(true, new ModEntityTagsProvider(generator.getPackOutput(), event.getLookupProvider(), event.getExistingFileHelper()));
        generator.addProvider(true, new VanillaConfiguredFeatureProvider(generator.getPackOutput(), event.getLookupProvider()));
        generator.addProvider(true, new ModBiomeTagsProvider(generator.getPackOutput(), swBiomeData.getRegistryProvider(), event.getExistingFileHelper()));

        /// DAMAGE TYPES GENERATOR
        SwDamageTypeData dynamicLookup = new SwDamageTypeData(generator.getPackOutput(), event.getLookupProvider());
        generator.addProvider(true, dynamicLookup);
        generator.addProvider(true, new SwDamageTypeTagsProvider(generator.getPackOutput(), dynamicLookup.getRegistryProvider(), event.getExistingFileHelper()));


        generator.addProvider(true, new ModRecipeProvider(generator.getPackOutput()));
        generator.addProvider(true, new ModLootTableSubProvider(generator.getPackOutput()));
    }

}
