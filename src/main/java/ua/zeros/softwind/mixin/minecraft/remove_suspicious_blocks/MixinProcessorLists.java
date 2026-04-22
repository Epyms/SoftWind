package ua.zeros.softwind.mixin.minecraft.remove_suspicious_blocks;

import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.structure.templatesystem.CappedProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

// скасовує розміщення підозрілого гравію
@Mixin(ProcessorLists.class)
public class MixinProcessorLists {
    @Inject(method = "trailsArchyLootProcessor", at = @At("HEAD"), cancellable = true)
    private static void trailsArchyLootProcessor(ResourceLocation id, int p_281868_, CallbackInfoReturnable<CappedProcessor> cir) {
        cir.setReturnValue(new CappedProcessor(new RuleProcessor(List.of()), ConstantInt.of(0)));
    }
}
