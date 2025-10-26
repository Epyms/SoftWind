package ua.zeros.softwind.data;

import net.minecraft.data.DataGenerator;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.provider.*;

@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        System.out.println("DataGen");
        DataGenerator generator = event.getGenerator();
        generator.addProvider(true, new ModRecipeProvider(generator.getPackOutput()));
        generator.addProvider(true, new ModLootTableSubProvider(generator.getPackOutput()));

        ModBLockTagsProvider modBLockTagsProvider = new ModBLockTagsProvider(generator.getPackOutput(), event.getLookupProvider(), event.getExistingFileHelper());
        generator.addProvider(true, modBLockTagsProvider);
        generator.addProvider(true, new ModItemTagsProvider(generator.getPackOutput(), event.getLookupProvider(), modBLockTagsProvider.contentsGetter(), event.getExistingFileHelper()));


        generator.addProvider(true, new ModEntityTagsProvider(generator.getPackOutput(), event.getLookupProvider(), event.getExistingFileHelper()));
        generator.addProvider(true, new VanillaConfiguredFeatureProvider(generator.getPackOutput(), event.getLookupProvider()));
    }

}
