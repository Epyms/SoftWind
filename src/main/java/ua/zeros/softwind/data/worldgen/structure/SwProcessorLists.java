package ua.zeros.softwind.data.worldgen.structure;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import ua.zeros.softwind.SoftWind;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SwProcessorLists extends DatapackBuiltinEntriesProvider {
    public static final ResourceKey<StructureProcessorList> VILLAGE_STREET = createKey("village_street");

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.PROCESSOR_LIST, SwProcessorLists::bootstrap);

    public SwProcessorLists(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Collections.singleton(SoftWind.MODID));
    }

    private static ResourceKey<StructureProcessorList> createKey(String id) {
        return ResourceKey.create(Registries.PROCESSOR_LIST, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, id));
    }

    private static void register(BootstapContext<StructureProcessorList> context, ResourceKey<StructureProcessorList> listResourceKey, List<StructureProcessor> processorList) {
        context.register(listResourceKey, new StructureProcessorList(processorList));
    }

    public static void bootstrap(BootstapContext<StructureProcessorList> context) {

        ProcessorRule planksRule = new ProcessorRule(
                new BlockMatchTest(Blocks.GRAVEL),
                new BlockMatchTest(Blocks.WATER),
                Blocks.OAK_PLANKS.defaultBlockState()
        );

        ProcessorRule desertRule = new ProcessorRule(
                new BlockMatchTest(Blocks.GRAVEL),
                new BlockMatchTest(Blocks.SAND),
                Blocks.RED_WOOL.defaultBlockState()
        );

        register(context, VILLAGE_STREET, ImmutableList.of(new RuleProcessor(ImmutableList.of(planksRule, desertRule))));
    }

}
