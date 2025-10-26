package ua.zeros.softwind.mixin.minecraft.entity.player;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MixinPlayer extends LivingEntity {
    protected MixinPlayer(EntityType<? extends LivingEntity> entityType, Level level) { super(entityType, level); }

    @Shadow public abstract boolean isCreative();
    @Shadow public abstract boolean isSpectator();

    // Вимикає затримку при зміні інструментів в руці, інструменти битимуть на повну силу одразу після зміни
    @Inject(method = "getAttackStrengthScale", at = @At("HEAD"), cancellable = true)
    public void getAttackStrengthScale(float p_36404_, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(1.0F);
    }

    // Вимикає біг
    @Override
    public void setSprinting(boolean sprinting) {
        if (!sprinting || (isCreative() || isSpectator() || this.isUnderWater())) super.setSprinting(sprinting);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        if (this.isSprinting() && !this.isUnderWater() && !(this.isCreative() || isSpectator())) this.setSprinting(false);
    }
}
