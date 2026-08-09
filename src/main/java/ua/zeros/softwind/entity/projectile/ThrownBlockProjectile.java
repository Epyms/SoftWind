package ua.zeros.softwind.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.mixin.minecraft.crossbow.BlockItemPlaceStateAccessor;
import ua.zeros.softwind.server.SimpleBlockPlaceContext;

public class ThrownBlockProjectile extends ThrowableItemProjectile {

    private BlockState stateForRender;

    public ThrownBlockProjectile(Level level, LivingEntity livingEntity, ItemStack projectileStack) {
        super(ModEntityType.THROWN_BLOCK.get(), livingEntity, level);
        this.setItem(projectileStack);
    }

    public ThrownBlockProjectile(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 3) {
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D);
            }
        }
    }

    public void tick() {
        super.tick();
        Vec3 velocity = this.getDeltaMovement();
        if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
            double d0 = velocity.horizontalDistance();
            this.setYRot((float)(Mth.atan2(velocity.x, velocity.z) * (double)(180F / (float)Math.PI)));
            this.setXRot((float)(Mth.atan2(velocity.y, d0) * (double)(180F / (float)Math.PI)));
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        }

        velocity = this.getDeltaMovement();
        double d5 = velocity.x;
        double d6 = velocity.y;
        double d1 = velocity.z;

        for(int i = 0; i < 4; ++i) {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX() + d5 * (double)i / 4.0D, this.getY() + d6 * (double)i / 4.0D, this.getZ() + d1 * (double)i / 4.0D, -d5, -d6 + 0.2D, -d1);
        }

        double d4 = velocity.horizontalDistance();
        this.setYRot((float)(Mth.atan2(d5, d1) * (double)(180F / (float)Math.PI)));
        this.setXRot((float)(Mth.atan2(d6, d4) * (double)(180F / (float)Math.PI)));
        this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
        this.setYRot(lerpRotation(this.yRotO, this.getYRot()));
    }

    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        if (entityHitResult.getEntity() instanceof LivingEntity livingEntity) {
            livingEntity.hurt(this.damageSources().thrown(this, this.getOwner()), 1);
            livingEntity.setSecondsOnFire(3);
            this.discard();
            return;
        }
        this.dropItem();
        this.discard();
    }

    protected void onHit(@NotNull HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            if (hitResult instanceof BlockHitResult blockHitResult) {
                if (this.getItem().getItem() instanceof BlockItemPlaceStateAccessor blockItemPlaceStateAccessor) {
                    BlockPos placePos = blockHitResult.getBlockPos().relative(blockHitResult.getDirection(), 1);
                    BlockPlaceContext placeContext = new SimpleBlockPlaceContext(this.level(), this, InteractionHand.MAIN_HAND, this.getItem(), blockHitResult);
                    BlockState placeState = blockItemPlaceStateAccessor.getStateForPlacement(placeContext);

                    if (placeState != null && this.level().setBlock(placePos, placeState, 3)) {
                        this.playSound(blockItemPlaceStateAccessor.getSoundPlace(placeState));
                        this.discard();
                        return;
                    }
                }

                this.level().broadcastEntityEvent(this, (byte)3);
                this.dropItem();
                this.discard();
            }
        }
    }

    public BlockState getBlockStateToRender() {
        if (this.stateForRender != null) return this.stateForRender;

        if (this.getItem().getItem() instanceof BlockItem blockItem ) {
            return this.stateForRender = blockItem.getBlock().defaultBlockState();
        }

        return Blocks.STONE.defaultBlockState();
    }

    protected void dropItem() {
        ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), this.getItem());
        this.level().addFreshEntity(itemEntity);
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        return Items.TORCH;
    }
}
