package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import ua.zeros.softwind.interfaces.IMob;

import javax.annotation.Nullable;

// поки що просто для отримання SoundEvent моба
@Mixin(Mob.class)
public abstract class MixinMob extends LivingEntity implements IMob {
    protected MixinMob(EntityType<? extends LivingEntity> entityType, Level level) { super(entityType, level); }
    @Shadow @Nullable protected abstract SoundEvent getAmbientSound();

    @Override @Unique
    public SoundEvent softwind$getAmbientSound() {
        return this.getAmbientSound();
    }

    @Override @Unique
    public float softwind$getSoundVolume() {
        return this.getSoundVolume();
    }

    @Override @Unique
    public float softwind$getVoicePitch() {
        return this.getVoicePitch();
    }

}
