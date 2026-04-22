package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.item.DyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

// Додає можливість їздити вверхи на ламі
@Mixin(Llama.class)
public abstract class MixinLlama extends AbstractHorse {
    @SuppressWarnings("DataFlowIssue") protected MixinLlama() { super(null, null); }
    @Shadow @Nullable public abstract DyeColor getSwag();

    @Inject(method = "getControllingPassenger", at = @At("HEAD"), cancellable = true)
    public void getControllingPassenger(CallbackInfoReturnable<LivingEntity> cir) {
        cir.setReturnValue(super.getControllingPassenger());
    }

    @Override
    public boolean isSaddled() {
        return this.getSwag() != null;
    }
}
