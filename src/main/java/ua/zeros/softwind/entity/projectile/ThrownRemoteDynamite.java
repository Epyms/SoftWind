package ua.zeros.softwind.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Rotations;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.item.ModItems;

import java.util.UUID;

public class ThrownRemoteDynamite extends CollisionThrowableItemProjectile {
    private static final EntityDataAccessor<Integer> DATA_ATTACHED_ENTITY_ID = SynchedEntityData.defineId(ThrownRemoteDynamite.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ATTACHED_TO_BLOCK = SynchedEntityData.defineId(ThrownRemoteDynamite.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Rotations> DATA_ROTATIONS = SynchedEntityData.defineId(ThrownRemoteDynamite.class, EntityDataSerializers.ROTATIONS);

    private UUID attachedEntityUUID = null;
    private Entity attachedEntity = null;
    private BlockPos attachedBlockPos = null;

    public ThrownRemoteDynamite(Level level, LivingEntity livingEntity) {
        super(ModEntityType.REMOTE_DYNAMITE.get(), livingEntity, level);
    }

    public ThrownRemoteDynamite(EntityType<ThrownRemoteDynamite> thrownDynamiteEntityType, Level level) {
        super(thrownDynamiteEntityType, level);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == 3) {
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D, ((double)this.random.nextFloat() - 0.5D) * 0.08D);
            }
        }
    }

    @Override
    public void tick() {

        if (this.level().isClientSide) {
            if (this.random.nextInt(20) == 0) {
                this.level().addParticle(DustParticleOptions.REDSTONE, this.getX(), this.getY() + 0.5D, this.getZ(), 0.0D, 0.0D, 0.0D);
            }
        }

        // відновлення моба у кеш
        if (!this.level().isClientSide() && this.getAttachedEntityId() == -1 && this.attachedEntityUUID != null) {
            if (this.level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                Entity foundEntity = serverLevel.getEntity(this.attachedEntityUUID);
                if (foundEntity != null && foundEntity.isAlive()) {
                    this.attachedEntity = foundEntity;
                    this.setAttachedEntityId(foundEntity.getId()); // Синхронізуємо ID з клієнтом
                } else {
                    this.attachedEntityUUID = null;
                }
            }
        }

        if (this.getAttachedEntityId() != -1) {
            this.setDeltaMovement(Vec3.ZERO);
            this.baseTick();

            if (this.attachedEntity == null || !this.attachedEntity.isAlive()) {
                this.attachedEntity = this.level().getEntity(this.getAttachedEntityId());
            }

            if (this.attachedEntity != null && this.attachedEntity.isAlive()) {
                Vec3 targetPos = this.attachedEntity.position();
                this.setPos(targetPos.x, targetPos.y + this.attachedEntity.getBbHeight(), targetPos.z);
            } else {
                this.setAttachedEntityId(-1);
            }
            return;
        }

        if (this.isAttachedToBlock()) {
            if (!this.level().isClientSide() && this.attachedBlockPos != null) {
                BlockState state = this.level().getBlockState(this.attachedBlockPos);
                if (!state.isSolid() || state.isAir()) {
                    this.setAttachedToBlock(false);
                    this.attachedBlockPos = null;
                }
            }

            this.setDeltaMovement(Vec3.ZERO);
            this.baseTick();
            return;
        }

        super.tick();
    }

    @Override
    public boolean hurt(@NotNull DamageSource damageSource, float amount) {
        if (this.level().isClientSide() || this.isRemoved()) return false;

        if (damageSource.getEntity() != this && (damageSource.is(DamageTypeTags.IS_EXPLOSION) || damageSource.is(DamageTypeTags.IS_FIRE))) {
            this.explode();
            return true;
        }

        if (damageSource.getEntity() instanceof Player) {
            ItemEntity itemEntity = new ItemEntity(
                    this.level(),
                    this.getX(), this.getY(), this.getZ(),
                    new ItemStack(ModItems.REMOTE_DYNAMITE.get())
            );
            this.level().addFreshEntity(itemEntity);

            // ефект частинок руйнування
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
            return true;
        }

        return super.hurt(damageSource, amount);
    }

    @Override // щоб по хітбоксу можна було ударити й він був доступний для прицілу гравця.
    public boolean isPickable() {
        return true;
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult entityHitResult) {
        if (this.isAttachedToBlock() || this.getAttachedEntityId() != -1) return;
        Entity hitTarget = entityHitResult.getEntity();
        if (hitTarget == this.getOwner() || hitTarget instanceof ThrownRemoteDynamite) return;
        this.setAttachedEntityId(hitTarget.getId());
        this.attachedEntity = hitTarget;
        this.attachedEntityUUID = hitTarget.getUUID();
        this.setDeltaMovement(Vec3.ZERO);
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (this.isAttachedToBlock()) return;

        this.setAttachedToBlock(true);
        this.attachedBlockPos = blockHitResult.getBlockPos();
        Vec3 hitLocation = blockHitResult.getLocation();

        Direction direction = blockHitResult.getDirection();

        // Робимо мікро-відступ (0.02 блока) у напрямку від блока,
        // щоб моделька динаміту не занурювалася всередину куба і не мерехтіла в текстурах
        double offsetX = direction.getStepX() * 0.02D;
        double offsetY = direction.getStepY() * 0.02D;
        double offsetZ = direction.getStepZ() * 0.02D;

        if (!this.level().isClientSide()) {
            float xRot, yRot;
            yRot = switch (direction) {
                case UP, DOWN -> {
                    xRot = 90.0F;
                    yield this.getDirection().toYRot();
                }
                default -> {
                    xRot = 0.0F;
                    yield direction.toYRot();
                }
            };
            this.setRotations(xRot, yRot);
        }

        this.setPos(hitLocation.x + offsetX, hitLocation.y + offsetY, hitLocation.z + offsetZ);
        this.setDeltaMovement(Vec3.ZERO);
    }

    public Rotations getRotations() { return this.entityData.get(DATA_ROTATIONS); }
    public void setRotations(float x, float y) { this.entityData.set(DATA_ROTATIONS, new Rotations(x, y, 0)); }
    public void setRotations(ListTag listTag) { this.entityData.set(DATA_ROTATIONS, new Rotations(listTag)); }

    public int getAttachedEntityId() { return this.entityData.get(DATA_ATTACHED_ENTITY_ID); }
    public void setAttachedEntityId(int id) { this.entityData.set(DATA_ATTACHED_ENTITY_ID, id); }

    public boolean isAttachedToBlock() { return this.entityData.get(DATA_ATTACHED_TO_BLOCK); }
    public void setAttachedToBlock(boolean attached) { this.entityData.set(DATA_ATTACHED_TO_BLOCK, attached); }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_ATTACHED_ENTITY_ID, -1);
        this.entityData.define(DATA_ATTACHED_TO_BLOCK, false);
        this.entityData.define(DATA_ROTATIONS, new Rotations(0, 0, 0));
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.getAttachedEntityId() != -1 && this.attachedEntity != null) {
            tag.putUUID("AttachedEntityUUID", this.attachedEntity.getUUID());
        }
        tag.putBoolean("isStuckOnBlock", this.isAttachedToBlock());
        if (this.attachedBlockPos != null) tag.put("attachedBlockPos", NbtUtils.writeBlockPos(this.attachedBlockPos));
        tag.put("rotations", this.getRotations().save());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("AttachedEntityUUID")) this.attachedEntityUUID = tag.getUUID("AttachedEntityUUID");
        this.setAttachedToBlock(tag.getBoolean("isStuckOnBlock"));
        if (tag.contains("attachedBlockPos")) this.attachedBlockPos = NbtUtils.readBlockPos(tag.getCompound("attachedBlockPos"));
        this.setRotations(tag.getList("rotations", 5));
    }

    public void explode() {
        if (!this.level().isClientSide()) {
            this.discard();
            this.level().explode(null, this.getX(), this.getY(), this.getZ(), 4, Level.ExplosionInteraction.TNT);
        }
    }

    protected @NotNull Item getDefaultItem() {
        return ModItems.REMOTE_DYNAMITE.get();
    }
}
