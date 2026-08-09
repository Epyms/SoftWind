package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Можливість їздити на свині без вудки з морквою
@Mixin(Pig.class)
public abstract class MixinPig extends Animal  {
    protected MixinPig(EntityType<? extends Animal> animal, Level leve) { super(animal, leve); }

    @SuppressWarnings("ConstantValue")
    @Inject(method = "getControllingPassenger", at = @At("HEAD"), cancellable = true)
    public void getControllingPassenger(CallbackInfoReturnable<LivingEntity> cir) {
        if ((Object)this instanceof Pig pig && pig.isSaddled()) {
            if (this.getFirstPassenger() instanceof Player player) {
                cir.setReturnValue(player);
                return;
            }
        }
        cir.setReturnValue(null);
    }

    @Inject(method = "tickRidden", at = @At("HEAD"), cancellable = true)
    protected void tickRidden(Player player, Vec3 p_275693_, CallbackInfo ci) {
        super.tickRidden(player, p_275693_);
        Vec2 vec2 = this.sw$getRiddenRotation(player);
//        this.setRot(vec2.y, this.getXRot()); розкоментувати, щоб голова свині не піднімалася/опускалася за головою пасажира
        this.setRot(vec2.y, vec2.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        ci.cancel();
    }

    @Unique
    protected Vec2 sw$getRiddenRotation(LivingEntity livingEntity) {
        return new Vec2(livingEntity.getXRot(), livingEntity.getYRot());
    }

    @Inject(method = "getRiddenInput", at = @At("HEAD"), cancellable = true)
    protected void getRiddenInput(Player player, Vec3 p_275479_, CallbackInfoReturnable<Vec3> cir) {
        float x = player.xxa * 0.5F;
        float z = player.zza;
        if (z <= 0.0F) {
            z *= 0.25F;
        }
        cir.setReturnValue(new Vec3(x, 0.0D, z));
    }

    @Inject(method = "getRiddenSpeed", at = @At("HEAD"), cancellable = true)
    protected void getRiddenSpeed(Player player, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue((float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.5F);
    }
}
