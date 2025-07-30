package ua.zeros.softwind.entity.projectile;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

@SuppressWarnings("NullableProblems")
public class ThrownBrick extends ThrowableItemProjectile {

    public ThrownBrick(Level level, LivingEntity livingEntity) {
        super(EntityType.EGG, livingEntity, level);
    }

    @Override
    public void handleEntityEvent(byte p_37484_) {
        if (p_37484_ == 3) {
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D);
            }
        }
    }

    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        if (entityHitResult.getEntity() instanceof LivingEntity livingEntity) {
            livingEntity.hurt(this.damageSources().thrown(this, this.getOwner()), 5);
        }
    }

    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            if (hitResult instanceof BlockHitResult blockHitResult) {
                Block block = this.level().getBlockState(blockHitResult.getBlockPos()).getBlock();
                if (block.equals(Blocks.GLASS) || block.equals(Blocks.GLASS_PANE)) {
                    this.level().destroyBlock(blockHitResult.getBlockPos(), true);
                }
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.STONE_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);
            }
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    protected Item getDefaultItem() {
        return Items.AIR;
    }
}
