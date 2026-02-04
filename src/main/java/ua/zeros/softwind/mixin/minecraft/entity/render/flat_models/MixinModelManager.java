package ua.zeros.softwind.mixin.minecraft.entity.render.flat_models;

import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.resources.model.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.entity.renderer.model.FlatItemModel;
import ua.zeros.softwind.interfaces.IModelManager;

import java.util.IdentityHashMap;
import java.util.Map;

// Створює кеш FlatItemModel моделей для предметів з generated чи handheld моделлю
@SuppressWarnings("deprecation")
@Mixin(ModelManager.class)
public class MixinModelManager implements IModelManager {

    @Unique private final ResourceLocation sw$parentLocationGenerated = ResourceLocation.parse("minecraft:item/generated");
    @Unique private final ResourceLocation sw$parentLocationHandheld = ResourceLocation.parse("minecraft:item/handheld");
    @Unique private Map<Item, FlatItemModel> sw$backedFlatModelsCache = new IdentityHashMap<>();

    @Inject(method = "loadModels", at = @At("TAIL"))
    private void loadModels(ProfilerFiller profilerFiller, Map<ResourceLocation, AtlasSet.StitchResult> locationStitchResultMap, ModelBakery modelBakery, CallbackInfoReturnable<Object> cir) {
        Map<ResourceLocation, BlockModel> modelResources = ((ModelBakeryAccessor)modelBakery).getModelResources();
        Map<ResourceLocation, BakedModel> backedModels = modelBakery.getBakedTopLevelModels();
        Map<Item, FlatItemModel> backedCache =  new IdentityHashMap<>();

        modelResources.forEach((key, blockModel) -> {
            ResourceLocation parentResourceLocation = blockModel.getParentLocation();
            if (parentResourceLocation == null) return;

            boolean isGenerated = parentResourceLocation.getPath().equals(this.sw$parentLocationGenerated.getPath()) || parentResourceLocation.getPath().equals(this.sw$parentLocationHandheld.getPath());
            if (isGenerated) {
                ResourceLocation itemResourceLocation = this.sw$getItemLocation(blockModel.name);
                BakedModel bakedModel = backedModels.get(new ModelResourceLocation(itemResourceLocation, "inventory"));

                if (bakedModel != null) {
                    Item item = BuiltInRegistries.ITEM.get(itemResourceLocation);
                    backedCache.put(item, new FlatItemModel(bakedModel));
                }
            }
        });

        this.sw$backedFlatModelsCache.clear();
        this.sw$backedFlatModelsCache = backedCache;
    }

    @Unique // отримання чистого id моделі предмета без "item/"
    private ResourceLocation sw$getItemLocation(String name) {
        ResourceLocation itemModelLocation = ResourceLocation.parse(name);
        if (itemModelLocation.getPath().startsWith("item/")) {
            itemModelLocation = ResourceLocation.fromNamespaceAndPath(itemModelLocation.getNamespace(), itemModelLocation.getPath().substring("item/".length()));
        }
        return itemModelLocation;
    }

    public FlatItemModel sw$getFlatItemModel(Item item) {
        return this.sw$backedFlatModelsCache.get(item);
    }
}
