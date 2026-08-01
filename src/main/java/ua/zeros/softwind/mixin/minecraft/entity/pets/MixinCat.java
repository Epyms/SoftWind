package ua.zeros.softwind.mixin.minecraft.entity.pets;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Гладити приручених котів
@Mixin(Cat.class)
public abstract class MixinCat extends TamableAnimal {
    @Unique private float softwind$soundTime = 0;

    protected MixinCat(EntityType<? extends TamableAnimal> entityType, Level level) {super(entityType, level); }

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if (this.softwind$soundTime > 0) {
            this.softwind$soundTime--;
        }
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    public void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        if (!player.level().isClientSide && player.isShiftKeyDown() && this.isTame()) {

            if (!softwind$isPlaySound()) {
                float f = 0.6F + 0.4F * (this.random.nextFloat() - this.random.nextFloat());
                this.playSound(SoundEvents.CAT_PURR, f, this.getVoicePitch());
                this.softwind$soundTime = SoundEvents.CAT_PURR.getRange(f);
            }

            player.level().broadcastEntityEvent(this, (byte)18);
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }

    @Unique
    private boolean softwind$isPlaySound() {
        return this.softwind$soundTime > 0;
    }
}
