package ua.zeros.softwind.entity.renderer.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ItemPropertyFunction;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.mixin.minecraft.entity.render.flat_models.BakedOverrideAccessor;
import ua.zeros.softwind.mixin.minecraft.entity.render.flat_models.ItemOverridesAccessor;

import javax.annotation.Nullable;

// Створює пласкі моделі для предметів на основі простих ванільних з overrides
@SuppressWarnings("deprecation")
public class FlatItemOverrides extends ItemOverrides {

    private final ItemOverrides.BakedOverride[] overrides;
    private final ResourceLocation[] properties;

    public FlatItemOverrides(ItemOverrides itemOverrides) {
        ItemOverridesAccessor itemOverridesAccessor = (ItemOverridesAccessor) itemOverrides;
        this.properties = itemOverridesAccessor.getProperties();

        ItemOverrides.BakedOverride[] overridesTmp = new ItemOverrides.BakedOverride[itemOverrides.getOverrides().size()];

        for (int i = 0; i < itemOverrides.getOverrides().size(); i++) {
            BakedOverrideAccessor bakedOverrideAccessor = (BakedOverrideAccessor) itemOverrides.getOverrides().get(i);
            if (bakedOverrideAccessor.getModel() != null) {
                overridesTmp[i] = BakedOverrideAccessor.create(bakedOverrideAccessor.getMatchers(), new FlatItemModel(bakedOverrideAccessor.getModel()));
            }
        }

        this.overrides = overridesTmp;
    }

    @Nullable
    public BakedModel resolve(@NotNull BakedModel bakedModel, @NotNull ItemStack itemStack, @Nullable ClientLevel clientLevel, @Nullable LivingEntity livingEntity, int p_173469_) {
        if (this.overrides.length != 0) {
            Item item = itemStack.getItem();
            int i = this.properties.length;
            float[] afloat = new float[i];

            for(int j = 0; j < i; ++j) {
                ResourceLocation resourcelocation = this.properties[j];
                ItemPropertyFunction itempropertyfunction = ItemProperties.getProperty(item, resourcelocation);
                if (itempropertyfunction != null) {
                    afloat[j] = itempropertyfunction.call(itemStack, clientLevel, livingEntity, p_173469_);
                } else {
                    afloat[j] = Float.NEGATIVE_INFINITY;
                }
            }

            for(ItemOverrides.BakedOverride bakedoverride : this.overrides) {
                if (bakedoverride instanceof BakedOverrideAccessor accessor && accessor.test2(afloat)) {
                    BakedModel bakedModel2 = accessor.getModel();
                    return bakedModel2 == null ? bakedModel : bakedModel2;
                }
            }
        }

        return bakedModel;
    }

    public @NotNull ImmutableList<BakedOverride> getOverrides() {
        return ImmutableList.copyOf(this.overrides);
    }
}
