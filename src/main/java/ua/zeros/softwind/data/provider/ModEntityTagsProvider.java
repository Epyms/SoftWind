package ua.zeros.softwind.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.tags.SwTags;

import java.util.concurrent.CompletableFuture;

public class ModEntityTagsProvider extends EntityTypeTagsProvider {

    public ModEntityTagsProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, providerCompletableFuture, SoftWind.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        tag(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(ModEntityType.DUCK.get())
                .add(ModEntityType.NIGHTMARE_DUCK.get());

        tag(SwTags.ENDERMAN_CAN_TAKE)
                .add(EntityType.CHICKEN)
                .add(EntityType.PIG)
                .add(EntityType.SHEEP)
                .add(EntityType.COW)
                .add(ModEntityType.DUCK.get());
    }
}
