package ua.zeros.softwind.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.SwDamageTypes;

import java.util.concurrent.CompletableFuture;

public class SwDamageTypeTagsProvider extends DamageTypeTagsProvider {

    public SwDamageTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SoftWind.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        this.tag(DamageTypeTags.BYPASSES_ARMOR)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_SHIELD)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_INVULNERABILITY)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_COOLDOWN)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_EFFECTS)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_RESISTANCE)
                .add(SwDamageTypes.MAGICAL_DEPLETION);

        this.tag(DamageTypeTags.BYPASSES_ENCHANTMENTS)
                .add(SwDamageTypes.MAGICAL_DEPLETION);
    }
}
