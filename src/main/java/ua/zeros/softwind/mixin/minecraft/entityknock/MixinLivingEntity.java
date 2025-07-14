package ua.zeros.softwind.mixin.minecraft.entityknock;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.server.ModGameRules;

@SuppressWarnings("ConstantValue")
@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity extends Entity {
    public MixinLivingEntity(EntityType<?> p_19870_, Level p_19871_) { super(p_19870_, p_19871_); }

    @Unique double billboard$sin_multiplier = 0.5;
    @Unique double billboard$forward = 0.0;
    @Unique double billboard$upward = 0.3;

    @Unique int billboard$hitTimer = 0;

    @Unique
    private boolean billboard$simulationRule() {
        return this.getLastHurtByMob() instanceof IronGolem || (LivingEntity)(Object)this instanceof Player;
    }

    // цей метод при увімкненому бета відкиданню не враховує подію відкидання forge
    @Inject(method = "knockback", at = @At("HEAD"), cancellable = true)
    public void knockback(double p_147241_, double p_147242_, double p_147243_, CallbackInfo ci) {
        double strength = p_147241_;
        double sMul = 0.5867D;  // глобальний множник сили відкидання

        this.hasImpulse = true;
        Vec3 vec3d = this.getDeltaMovement();
        strength *= (1.0 - this.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)) * sMul;

        if ( !(this.level().getGameRules().getRule(ModGameRules.BETA_KNOCKBACK).get() || billboard$simulationRule()) ) {
            // стандартне відкидання без змін
            LivingKnockBackEvent event = ForgeHooks.onLivingKnockBack((LivingEntity) (Object)this, (float)p_147241_, p_147242_, p_147243_);
            if (!event.isCanceled()) {
                p_147241_ = event.getStrength();
                p_147242_ = event.getRatioX();
                p_147243_ = event.getRatioZ();
                p_147241_ *= (double)1.0F - this.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
                if (!(p_147241_ <= (double)0.0F)) {
                    this.hasImpulse = true;
                    Vec3 vec3 = this.getDeltaMovement();
                    Vec3 vec31 = (new Vec3(p_147242_, 0.0F, p_147243_)).normalize().scale(p_147241_);
                    this.setDeltaMovement(vec3.x / (double)2.0F - vec31.x, this.onGround() ? Math.min(0.4, vec3.y / (double)2.0F + p_147241_) : vec3.y, vec3.z / (double)2.0F - vec31.z);
                }

            }
        } else {
            if (!(strength <= (double)0.0F)) {
                double fMul = 0.85D;
                Vec3 vec3d2 = (new Vec3(p_147242_, 0.0D, p_147243_)).normalize().scale(strength * fMul + billboard$forward);
                this.setDeltaMovement(vec3d.x / 2.0D - vec3d2.x, (this.onGround() || this.isInWater()) && !this.isInLava() ? Math.min(0.2D, vec3d.y / 2.0D + strength)  + billboard$upward : vec3d.y, vec3d.z / 2.0D - vec3d2.z);
                this.billboard$hitTimer = 3;
                this.tick();
            }
        }
        ci.cancel();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {
        if (this.billboard$hitTimer > 0) {
            Vec3 v = this.getDeltaMovement();

            if (this.billboard$hitTimer == 1) {
                this.setDeltaMovement(v.x, v.y / 100, v.z);
            }else{
                double y = Math.sin(v.y * billboard$sin_multiplier);
                this.setDeltaMovement(v.x, y, v.z);
            }

            this.move(MoverType.SELF, v);
            this.billboard$hitTimer--;
        }
    }

    @Shadow
    public double getAttributeValue(Attribute genericKnockbackResistance) { return 0;}

    @Shadow @Nullable
    public abstract LivingEntity getLastHurtByMob();
}
