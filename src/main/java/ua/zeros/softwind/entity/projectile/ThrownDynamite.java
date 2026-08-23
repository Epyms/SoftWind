package ua.zeros.softwind.entity.projectile;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.item.ModItems;

public class ThrownDynamite extends CollisionThrowableItemProjectile {
    private int timer;

    public ThrownDynamite(Level level, LivingEntity livingEntity) {
        super(ModEntityType.DYNAMITE.get(), livingEntity, level);
        this.timer = 40;
    }

    public ThrownDynamite(EntityType<ThrownDynamite> thrownDynamiteEntityType, Level level) {
        super(thrownDynamiteEntityType, level);
    }

//    @Override
//    public void handleEntityEvent(byte event) {
//        if (event == 3) {
//            for(int i = 0; i < 8; ++i) {
//                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D);
//            }
//        }
//    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide() && this.timer-- <= 0) {
            this.explode();
        }

        // тертя
        if ( this.verticalCollisionBelow) {
            Vec3 motion = this.getDeltaMovement();
            this.setDeltaMovement(motion.x * 0.9D, motion.y, motion.z * 0.9D);
        }

        if (this.level().isClientSide) {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.5D, this.getZ(), 0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public boolean hurt(@NotNull DamageSource damageSource, float amount) {
        if (this.level().isClientSide() || this.isRemoved()) return false;

        if (damageSource.getEntity() != this && damageSource.is(DamageTypeTags.IS_EXPLOSION)) {
            this.explode();
            return true;
        }

        return super.hurt(damageSource, amount);
    }

    public void explode() {
        if (!this.level().isClientSide()) {
            this.discard();
            this.level().explode(null, this.getX(), this.getY(), this.getZ(), 3, Level.ExplosionInteraction.NONE);
        }
    }

    protected @NotNull Item getDefaultItem() {
        return ModItems.DYNAMITE.get();
    }
}
