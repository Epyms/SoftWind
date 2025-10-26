package ua.zeros.softwind.mixin.minecraft.entity.render;

import net.minecraft.client.model.AbstractZombieModel;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.utils.ModAnimationUtils;

import javax.annotation.ParametersAreNonnullByDefault;

// Налаштовує анімацію коли перед зомбі щит із дверей
@ParametersAreNonnullByDefault
@Mixin(AbstractZombieModel.class)
public abstract class MixinAbstractZombieModel<T extends Monster> extends HumanoidModel<T> {
    @Shadow public abstract boolean isAggressive(T p_101999_);

    public MixinAbstractZombieModel(ModelPart modelPart) { super(modelPart); }

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/monster/Monster;FFFFF)V", at = @At("HEAD"), cancellable = true)
    public void setupAnim(T entity, float p_102002_, float p_102003_, float p_102004_, float p_102005_, float p_102006_, CallbackInfo ci) {
        super.setupAnim(entity, p_102002_, p_102003_, p_102004_, p_102005_, p_102006_);
        if (entity.getMainHandItem().is(ItemTags.DOORS)) {
            ModAnimationUtils.animateZombieArmsWithDoorShield(this.leftArm, this.rightArm, false, this.attackTime, p_102004_);
        } else {
            AnimationUtils.animateZombieArms(this.leftArm, this.rightArm, this.isAggressive(entity), this.attackTime, p_102004_);
        }
        ci.cancel();
    }
}
