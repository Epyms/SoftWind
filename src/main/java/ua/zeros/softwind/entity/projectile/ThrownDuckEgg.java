package ua.zeros.softwind.entity.projectile;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.animal.Duck;
import ua.zeros.softwind.item.ModItems;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class ThrownDuckEgg extends ThrowableItemProjectile {

    public ThrownDuckEgg(Level level, LivingEntity livingEntity) {
        super(ModEntityType.DUCK_EGG.get(), livingEntity, level);
    }

    public ThrownDuckEgg(EntityType<ThrownDuckEgg> thrownEggEntityType, Level level) {
        super(thrownEggEntityType, level);
    }

    public void handleEntityEvent(byte event) {
        if (event == 3) {
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D);
            }
        }
    }

    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        entityHitResult.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 0.0F);
    }

    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            if (this.random.nextInt(8) == 0) {
                int i = 1;
                if (this.random.nextInt(32) == 0) {
                    i = 4;
                }

                for(int j = 0; j < i; ++j) {
                    Duck duck = ModEntityType.DUCK.get().create(this.level());
                    if (duck != null) {
                        duck.setAge(-24000);
                        duck.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                        this.level().addFreshEntity(duck);
                    }
                }
            }

            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }

    }

//    protected Item getDefaultItem() {
//        return Items.AIR;
//    }
    protected Item getDefaultItem() {
        return ModItems.DUCK_EGG.get();
    }
}
