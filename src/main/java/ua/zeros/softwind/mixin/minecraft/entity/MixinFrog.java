package ua.zeros.softwind.mixin.minecraft.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

///  Додає випадковий варіант при створенні жаби
@Mixin(Frog.class)
public abstract class MixinFrog {
    @Unique
    private static final SimpleWeightedRandomList<FrogVariant> SW$VARIANTS = SimpleWeightedRandomList.<FrogVariant>builder()
            .add(FrogVariant.TEMPERATE, 1)
            .add(FrogVariant.COLD, 1)
            .add(FrogVariant.WARM, 1)
            .build();

    @Redirect(method = "finalizeSpawn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/frog/Frog;setVariant(Lnet/minecraft/world/entity/animal/FrogVariant;)V"))
    public void finalizeSpawn(Frog instance, FrogVariant frogVariant, @Local(argsOnly = true) ServerLevelAccessor serverLevelAccessor) {
        instance.setVariant(SW$VARIANTS.getRandomValue(serverLevelAccessor.getRandom()).orElse(frogVariant));
    }
}
