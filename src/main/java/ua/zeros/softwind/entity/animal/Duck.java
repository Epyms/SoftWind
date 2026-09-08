package ua.zeros.softwind.entity.animal;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.zeros.softwind.client.SwSoundEvents;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.ai.DuckGoToWaterGoal;
import ua.zeros.softwind.entity.ai.DuckPanicGoal;
import ua.zeros.softwind.item.ModItems;

import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings({"deprecation", "unused"})
@ParametersAreNonnullByDefault
public class Duck extends Animal {
    private static final EntityDataAccessor<Boolean> HAVE_EGG = SynchedEntityData.defineId(Duck.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SITTING_STATE = SynchedEntityData.defineId(Duck.class, EntityDataSerializers.BOOLEAN);
    private static final Ingredient FOOD_ITEMS = Ingredient.of(Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD);
    public float flap;
    public float flapSpeed;
    public float oFlapSpeed;
    public float oFlap;
    public float flapping = 1.0F;
    private float nextFlap = 1.0F;
    public int eggTime = this.random.nextInt(6000) + 6000;
    public boolean isDuckJockey;

    public Duck(EntityType<? extends Duck> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new DuckMoveControl(this);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, new DuckPanicGoal(this, 1.4D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, FOOD_ITEMS, false));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(5, new DuckGoToWaterGoal(this, 1.5D));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.oFlap = this.flap;
        this.oFlapSpeed = this.flapSpeed;
        this.flapSpeed += (this.onGround() || this.isInWater() ? -1.0F : 4.0F) * 0.3F;
        this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
        if (!this.onGround() && this.flapping < 1.0F) {
            this.flapping = 1.0F;
        }

        this.flapping *= 0.9F;
        Vec3 vec3 = this.getDeltaMovement();
        if (!this.onGround() && vec3.y < 0.0D) {
            this.setDeltaMovement(vec3.multiply(1.0D, 0.6D, 1.0D));
        }

        this.flap += this.flapping * 2.0F;
        if (!this.level().isClientSide && this.isAlive() && !this.isBaby() && !this.isDuckJockey()) {
            if (this.eggTime == 0 && !this.getEntityData().get(HAVE_EGG)) {
                this.getEntityData().set(HAVE_EGG, true);
            } else if (this.eggTime > 0) {
                this.eggTime--;
            }
        }
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        if (!this.level().isClientSide && this.isAlive() && !this.isBaby() && !this.isDuckJockey && this.eggTime <= 0) {
            this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            this.spawnAtLocation(ModItems.DUCK_EGG.get());
            this.gameEvent(GameEvent.ENTITY_PLACE);
            this.eggTime = this.random.nextInt(6000) + 6000;
            this.getEntityData().set(HAVE_EGG, false);
        }
        return super.mobInteract(player, interactionHand);
    }

    @Override
    public void travel(Vec3 travelVector) {
        double waterHeight = this.getFluidHeight(FluidTags.WATER);
        if (this.isInWater() && waterHeight > (this.isBaby() ? 0.19F : 0.44F) ) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.02D, 0.0D)); // щоб качка автоматично випливала з води
        }
        super.travel(travelVector);
    }

    // Підміна навігації, щоб качка могла шукати шлях як на воді, так і на суші
    @Override
    protected @NotNull PathNavigation createNavigation(Level level) {
        return new DuckAmphibiousPathNavigation(this, level);
    }

    private void setSittingState(boolean sitting) {
        this.entityData.set(SITTING_STATE, sitting);
    }

    public boolean isSitting() {
        return this.entityData.get(SITTING_STATE);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SITTING_STATE, false);
        this.entityData.define(HAVE_EGG, false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 4.0D).add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    ///  Правила й перевірки спавну  ///////////////////////////////////////////////////////////////////////////////////
//    @Override
//    public boolean checkSpawnObstruction(LevelReader p_21433_) {
//        return super.checkSpawnObstruction(p_21433_);
//    }

//    @Override
//    public boolean checkSpawnRules(LevelAccessor p_21686_, MobSpawnType p_21687_) {
////        return this.getWalkTargetValue(this.blockPosition(), p_21686_) >= 0.0F;
//        return true;
//    }

    @Override
    public float getWalkTargetValue(BlockPos pos, net.minecraft.world.level.LevelReader level) {
        // Якщо в цій точці є вода (або блок рідкий), качка її обожнює
        if (level.getFluidState(pos).is(FluidTags.WATER)) {
            return 10.0F;
        }
        return 0.0F;
    }

    @Override
    public @NotNull SpawnGroupData finalizeSpawn(ServerLevelAccessor p_146746_, DifficultyInstance p_146747_, MobSpawnType p_146748_, @Nullable SpawnGroupData p_146749_, @Nullable CompoundTag p_146750_) {
//        System.out.println("Duck spawn: " + this.getBlockX() + " " + this.getBlockY() + " " + this.getBlockZ());
        return super.finalizeSpawn(p_146746_, p_146747_, p_146748_, p_146749_, p_146750_);
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    protected SoundEvent getAmbientSound() {
        return SwSoundEvents.DUCK_AMBIENT.get();
    }

    protected SoundEvent getHurtSound(DamageSource p_28262_) {
        return SwSoundEvents.DUCK_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        return SwSoundEvents.DUCK_DEATH.get();
    }

    protected void playStepSound(BlockPos p_28254_, BlockState p_28255_) {
        this.playSound(SwSoundEvents.DUCK_STEP.get(), 0.15F, 1.0F);
    }

    public Duck getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return ModEntityType.DUCK.get().create(serverLevel);
    }

    public boolean isFood(ItemStack itemStack) {
        return FOOD_ITEMS.test(itemStack);
    }

    public int getExperienceReward() {
        return this.isDuckJockey() ? 10 : super.getExperienceReward();
    }

    public void readAdditionalSaveData(CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.isDuckJockey = compoundTag.getBoolean("IsDuckJockey");
        if (compoundTag.contains("EggLayTime")) {
            this.eggTime = compoundTag.getInt("EggLayTime");
        }
    }

    public void addAdditionalSaveData(CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putBoolean("IsDuckJockey", this.isDuckJockey);
        compoundTag.putInt("EggLayTime", this.eggTime);
    }

    public boolean removeWhenFarAway(double p_28266_) {
        return this.isDuckJockey();
    }

    protected void positionRider(Entity entity, Entity.MoveFunction moveFunction) {
        super.positionRider(entity, moveFunction);
        float f = Mth.sin(this.yBodyRot * ((float)Math.PI / 180F));
        float f1 = Mth.cos(this.yBodyRot * ((float)Math.PI / 180F));
        moveFunction.accept(entity, this.getX() + (double)(0.1F * f), this.getY(0.5D) + entity.getMyRidingOffset() + 0.0D, this.getZ() - (double)(0.1F * f1));
        if (entity instanceof LivingEntity) {
            ((LivingEntity)entity).yBodyRot = this.yBodyRot;
        }
    }

    public boolean isDuckJockey() {
        return this.isDuckJockey;
    }
    public void setDuckJockey(boolean jockey) { this.isDuckJockey = jockey; }

    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Контроль руху качки, змінює тільки швидкість моба на воді
    // Також зміни у методі tick(), щоб качка могла нормально рухатися на воді задки з операцією STRAFE
    public static class DuckMoveControl extends MoveControl {
        protected double defaultSpeedModifier;
        private final Duck duck;

        DuckMoveControl(Duck duck) {
            super(duck);
            this.duck = duck;
        }

        public void tick() {
            if (this.duck.isInWater()) {
                this.speedModifier = this.defaultSpeedModifier * (this.duck.isBaby() ?  2.3F : 3.0F);
                if (!this.duck.isSitting()) this.duck.setSittingState(true);
            } else {
                this.speedModifier = this.defaultSpeedModifier;
                if (this.duck.isSitting()) this.duck.setSittingState(false);
            }

            // Повна копія метода tick батька, тільки для заміни isWalkable...
            if (this.operation == MoveControl.Operation.STRAFE) {
                float f = (float)this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
                float f1 = (float)this.speedModifier * f;
                float f2 = this.strafeForwards;
                float f3 = this.strafeRight;
                float f4 = Mth.sqrt(f2 * f2 + f3 * f3);
                if (f4 < 1.0F) {
                    f4 = 1.0F;
                }

                f4 = f1 / f4;
                f2 *= f4;
                f3 *= f4;
                float f5 = Mth.sin(this.mob.getYRot() * ((float)Math.PI / 180F));
                float f6 = Mth.cos(this.mob.getYRot() * ((float)Math.PI / 180F));
                float f7 = f2 * f6 - f3 * f5;
                float f8 = f3 * f6 + f2 * f5;
                if (!this.isWalkable(f7, f8)) {
                    this.strafeForwards = 1.0F;
                    this.strafeRight = 0.0F;
                }

                this.mob.setSpeed(f1);
                this.mob.setZza(this.strafeForwards);
                this.mob.setXxa(this.strafeRight);
                this.operation = MoveControl.Operation.WAIT;
            } else if (this.operation == MoveControl.Operation.MOVE_TO) {
                this.operation = MoveControl.Operation.WAIT;
                double d0 = this.wantedX - this.mob.getX();
                double d1 = this.wantedZ - this.mob.getZ();
                double d2 = this.wantedY - this.mob.getY();
                double d3 = d0 * d0 + d2 * d2 + d1 * d1;
                if (d3 < (double)2.5000003E-7F) {
                    this.mob.setZza(0.0F);
                    return;
                }

                float f9 = (float)(Mth.atan2(d1, d0) * (double)(180F / (float)Math.PI)) - 90.0F;
                this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f9, 90.0F));
                this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                BlockPos blockpos = this.mob.blockPosition();
                BlockState blockstate = this.mob.level().getBlockState(blockpos);
                VoxelShape voxelshape = blockstate.getCollisionShape(this.mob.level(), blockpos);
                if (d2 > (double)this.mob.getStepHeight() && d0 * d0 + d1 * d1 < (double)Math.max(1.0F, this.mob.getBbWidth()) || !voxelshape.isEmpty() && this.mob.getY() < voxelshape.max(Direction.Axis.Y) + (double)blockpos.getY() && !blockstate.is(BlockTags.DOORS) && !blockstate.is(BlockTags.FENCES)) {
                    this.mob.getJumpControl().jump();
                    this.operation = MoveControl.Operation.JUMPING;
                }
            } else if (this.operation == MoveControl.Operation.JUMPING) {
                this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                if (this.mob.onGround()) {
                    this.operation = MoveControl.Operation.WAIT;
                }
            } else {
                this.mob.setZza(0.0F);
            }
        }

        private boolean isWalkable(float p_24997_, float p_24998_) {
            PathNavigation pathnavigation = this.mob.getNavigation();
            NodeEvaluator nodeevaluator = pathnavigation.getNodeEvaluator();
            BlockPathTypes blockPathTypes = nodeevaluator.getBlockPathType(this.mob.level(), Mth.floor(this.mob.getX() + (double) p_24997_), this.mob.getBlockY(), Mth.floor(this.mob.getZ() + (double) p_24998_));
            return blockPathTypes == BlockPathTypes.WALKABLE || blockPathTypes == BlockPathTypes.WATER;
        }

        public void setWantedPosition(double wantedX, double wantedY, double wantedZ, double speedModifier) {
            super.setWantedPosition(wantedX, wantedY, wantedZ, speedModifier);
            this.defaultSpeedModifier = speedModifier;
        }

        @Override
        public void strafe(float forward, float strafe) {
            super.strafe(forward, strafe);
            this.defaultSpeedModifier = this.speedModifier;
        }
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @MethodsReturnNonnullByDefault
    // тільки для заміни AmphibiousNodeEvaluator на DuckAmphibiousNodeEvaluator
    public static class DuckAmphibiousPathNavigation extends AmphibiousPathNavigation {
        public DuckAmphibiousPathNavigation(Mob mob, Level level) {
            super(mob, level);
        }

        @Override
        protected PathFinder createPathFinder(int p_217792_) {
            this.nodeEvaluator = new DuckAmphibiousNodeEvaluator(true);
            this.nodeEvaluator.setCanPassDoors(true);
            return new PathFinder(this.nodeEvaluator, p_217792_);
        }
    }

    // для того, щоб шукати стартову позицію моба на поверхні води
    public static class DuckAmphibiousNodeEvaluator extends AmphibiousNodeEvaluator {
        public DuckAmphibiousNodeEvaluator(boolean prefersShallowSwimming) {
            super(prefersShallowSwimming);
        }

        @Override
        public @NotNull Node getStart() {
            return this.getStartNode(new BlockPos(Mth.floor(this.mob.getBoundingBox().minX), Mth.floor(this.mob.getBoundingBox().minY + 0.5D), Mth.floor(this.mob.getBoundingBox().minZ)));
        }
    }
}
