package ua.zeros.softwind.mixin.aether;

import com.aetherteam.aether.data.resources.registries.AetherDimensions;
import com.aetherteam.aether.entity.passive.Moa;
import com.aetherteam.aether.entity.passive.MountableAnimal;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Моа буде висушуватися в інших вимірах крім виміру Aether
@Mixin(Moa.class)
public abstract class MixinMoa extends MountableAnimal  {
    protected MixinMoa(EntityType<? extends Animal> type, Level level) { super(type, level); }

    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {
        if (!this.level().isClientSide() && !this.level().dimensionTypeId().equals(AetherDimensions.AETHER_DIMENSION_TYPE) && this.random.nextInt(40) == 0) {
            this.addEffect(new MobEffectInstance(MobEffects.WITHER, 20, 1, false, false));
        }
    }
}
