package ua.zeros.softwind.registries;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.LakeDecorator;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.SulfurGaserDecorator;
import ua.zeros.softwind.data.worldgen.features.lakedecorators.TreeLakeDecorator;

import java.util.function.Supplier;

public record LakeDecoratorType<P extends LakeDecorator>(Codec<P> codec) {
    public static final DeferredRegister<LakeDecoratorType<?>> DECORATOR_TYPE = DeferredRegister.create(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "lake_decorator_type"), SoftWind.MODID);

    // Створення реєстру через Builder
    public static final Supplier<IForgeRegistry<LakeDecoratorType<?>>> DECORATOR_TYPE_REGISTRY = LakeDecoratorType.DECORATOR_TYPE.makeRegistry(RegistryBuilder::new);

    public static final RegistryObject<LakeDecoratorType<TreeLakeDecorator>> TREES_ON_LAKE = register("trees_on_lake", TreeLakeDecorator.CODEC);
    public static final RegistryObject<LakeDecoratorType<SulfurGaserDecorator>> SULFUR_GASER_LAKE = register("sulfur_gaser_lake", SulfurGaserDecorator.CODEC);

    private static <P extends LakeDecorator> RegistryObject<LakeDecoratorType<P>> register(String id, Codec<P> codec) {
        return DECORATOR_TYPE.register(id, () -> new LakeDecoratorType<>(codec));
    }
}
