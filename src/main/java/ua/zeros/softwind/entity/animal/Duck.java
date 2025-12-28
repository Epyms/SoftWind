package ua.zeros.softwind.entity.animal;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.*;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import ua.zeros.softwind.client.ModSoundEvents;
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

//        Suspected Mod:
//        Soft Wind (softwind), Version: 0.0.10
//        at TRANSFORMER/softwind@0.0.10/ua.zeros.softwind.entity.animal.Duck.travel(Duck.java:98)
//        Stacktrace:
//        at it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Subset.<init>(LongAVLTreeSet.java:1080) ~[fastutil-8.5.9.jar%23152!/:?] {}
//        at it.unimi.dsi.fastutil.longs.LongAVLTreeSet.subSet(LongAVLTreeSet.java:1047) ~[fastutil-8.5.9.jar%23152!/:?] {}
//        at net.minecraft.world.level.entity.EntitySectionStorage.forEachAccessibleNonEmptySection(EntitySectionStorage.java:47) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading}
//        at net.minecraft.world.level.entity.EntitySectionStorage.getEntities(EntitySectionStorage.java:115) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading}
//        at net.minecraft.world.level.entity.LevelEntityGetterAdapter.get(LevelEntityGetterAdapter.java:37) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading}
//        at net.minecraft.world.level.Level.getEntities(Level.java:641) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B}
//        at net.minecraft.world.level.EntityGetter.getEntityCollisions(EntityGetter.java:58) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading,re:mixin}
//        at net.minecraft.world.level.CommonLevelAccessor.getEntityCollisions(CommonLevelAccessor.java:20) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading,re:mixin}
//        at net.minecraft.world.entity.Entity.collide(Entity.java:890) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:computing_frames,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B,pl:mixin:APP:softwind.mixins.json:minecraft.camera.MixinEntity,pl:mixin:APP:softwind.mixins.json:minecraft.farmland_trample.MixinEntity,pl:mixin:A}
//        at net.minecraft.world.entity.Entity.move(Entity.java:632) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:computing_frames,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B,pl:mixin:APP:softwind.mixins.json:minecraft.camera.MixinEntity,pl:mixin:APP:softwind.mixins.json:minecraft.farmland_trample.MixinEntity,pl:mixin:A}
//        at net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(LivingEntity.java:2195) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,re:computing_frames,re:classloading,pl:mixin:APP:softwind.mixins.json:minecraft.combat.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.devmenu.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.entityknock.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.food.MixinLivingEntity,pl:mixin:A}
//        at net.minecraft.world.entity.LivingEntity.travel(LivingEntity.java:2132) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,re:computing_frames,re:classloading,pl:mixin:APP:softwind.mixins.json:minecraft.combat.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.devmenu.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.entityknock.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.food.MixinLivingEntity,pl:mixin:A}
//        at ua.zeros.softwind.entity.animal.Duck.travel(Duck.java:98) ~[%23196!/:?] {re:classloading}
//        at net.minecraft.world.entity.LivingEntity.aiStep(LivingEntity.java:2605) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,re:computing_frames,re:classloading,pl:mixin:APP:softwind.mixins.json:minecraft.combat.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.devmenu.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.entityknock.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.food.MixinLivingEntity,pl:mixin:A}
//        at net.minecraft.world.entity.Mob.aiStep(Mob.java:536) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:computing_frames,pl:accesstransformer:B,re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B}
//        at net.minecraft.world.entity.AgeableMob.aiStep(AgeableMob.java:118) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,re:classloading}
//        at net.minecraft.world.entity.animal.Animal.aiStep(Animal.java:54) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading,re:mixin}
//        at ua.zeros.softwind.entity.animal.Duck.aiStep(Duck.java:110) ~[%23196!/:?] {re:classloading}
//        at net.minecraft.world.entity.LivingEntity.tick(LivingEntity.java:2298) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,re:computing_frames,re:classloading,pl:mixin:APP:softwind.mixins.json:minecraft.combat.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.devmenu.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.entityknock.MixinLivingEntity,pl:mixin:APP:softwind.mixins.json:minecraft.food.MixinLivingEntity,pl:mixin:A}
//        at net.minecraft.world.entity.Mob.tick(Mob.java:337) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:computing_frames,pl:accesstransformer:B,re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B}
//        at net.minecraft.server.level.ServerLevel.tickNonPassenger(ServerLevel.java:694) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B,pl:mixin:APP:softwind.mixins.json:minecraft.MixinServerLevel,pl:mixin:APP:softwind.mixins.json:minecraft.disable_entity_spawn.MixinServerLevel,pl:mixin:A}
//        at net.minecraft.world.level.Level.guardEntityTick(Level.java:479) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B}
//        at net.minecraft.server.level.ServerLevel.lambda$tick$6(ServerLevel.java:343) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B,pl:mixin:APP:softwind.mixins.json:minecraft.MixinServerLevel,pl:mixin:APP:softwind.mixins.json:minecraft.disable_entity_spawn.MixinServerLevel,pl:mixin:A}
//        at net.minecraft.world.level.entity.EntityTickList.forEach(EntityTickList.java:53) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:classloading}
//        at net.minecraft.server.level.ServerLevel.tick(ServerLevel.java:323) ~[forge-1.20.1-47.4.0_mapped_official_1.20.1-recomp.jar%23191!/:?] {re:mixin,pl:accesstransformer:B,re:classloading,pl:accesstransformer:B,pl:mixin:APP:softwind.mixins.json:minecraft.MixinServerLevel,pl:mixin:APP:softwind.mixins.json:minecraft.disable_entity_spawn.MixinServerLevel,pl:mixin:A}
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

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    protected SoundEvent getAmbientSound() {
        return ModSoundEvents.DUCK_AMBIENT.get();
    }

    protected SoundEvent getHurtSound(DamageSource p_28262_) {
        return ModSoundEvents.DUCK_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        return ModSoundEvents.DUCK_DEATH.get();
    }

    protected void playStepSound(BlockPos p_28254_, BlockState p_28255_) {
        this.playSound(ModSoundEvents.DUCK_STEP.get(), 0.15F, 1.0F);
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
    static class DuckMoveControl extends MoveControl {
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
            super.tick();
        }

        public void setWantedPosition(double wantedX, double wantedY, double wantedZ, double speedModifier) {
            super.setWantedPosition(wantedX, wantedY, wantedZ, speedModifier);
            this.defaultSpeedModifier = speedModifier;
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
