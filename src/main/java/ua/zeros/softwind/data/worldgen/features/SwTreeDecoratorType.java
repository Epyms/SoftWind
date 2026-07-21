package ua.zeros.softwind.data.worldgen.features;

import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.treedecorators.CustomLeaveVineDecorator;
import ua.zeros.softwind.data.worldgen.features.treedecorators.LeafLitterDecorator;

public class SwTreeDecoratorType {
    public static final DeferredRegister<TreeDecoratorType<?>> TREE_DECORATORS = DeferredRegister.create(ForgeRegistries.TREE_DECORATOR_TYPES, SoftWind.MODID);

    public static final RegistryObject<TreeDecoratorType<?>> CUSTOM_VINE_DECORATOR = TREE_DECORATORS.register("custom_vine_decorator", () -> new TreeDecoratorType<>(CustomLeaveVineDecorator.CODEC));
    public static final RegistryObject<TreeDecoratorType<?>> LEAF_LITTER_DECORATOR = TREE_DECORATORS.register("leaf_litter_decorator", () -> new TreeDecoratorType<>(LeafLitterDecorator.CODEC));
}
