package ua.zeros.softwind.mixin.minecraft.fog;

import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = "net/minecraft/client/renderer/FogRenderer$BlindnessFogFunction")
public class MixinBlindnessFogFunction {
    // TODO спробувати модифікувати значення start та end для ефектів через модифікацію аргументів і доступу до полів start та end через Accessor

//    @ModifyArgs(method = "setupFog", at = @At("RETURN"))
//    public void setupFog(Args args) {
//        args.get()
//    }
//
//
//    @Inject(method = "setupFog", at = @At("HEAD"), cancellable = true)
//    public void setupFog(FogRenderer.FogData p_234181_, LivingEntity p_234182_, MobEffectInstance p_234183_, float p_234184_, float p_234185_, CallbackInfo ci) {
//        float f = p_234183_.isInfiniteDuration() ? 5.0F : Mth.lerp(Math.min(1.0F, (float) p_234183_.getDuration() / 20.0F), p_234184_, 5.0F);
//        if (p_234181_.mode == FogRenderer.FogMode.FOG_SKY) {
//            p_234181_.start = 0.0F;
//            p_234181_.end = f * 0.8F;
//        } else {
//            p_234181_.start = f * 0.25F;
//            p_234181_.end = f;
//        }
//    }


}
