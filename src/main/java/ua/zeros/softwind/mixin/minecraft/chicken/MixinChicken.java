package ua.zeros.softwind.mixin.minecraft.chicken;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.IChicken;

// Механіка діставання яєць з курки на ПКМ, додане поле для синхронізації чи є в курки яйце між сервером та клієнтом
@SuppressWarnings({"NullableProblems", "WrongEntityDataParameterClass"})
@Mixin(Chicken.class)
public abstract class MixinChicken extends Animal implements IChicken {

    @Unique
    private static final EntityDataAccessor<Boolean> SW$CHICKEN_HAVE_EGG = SynchedEntityData.defineId(Chicken.class, EntityDataSerializers.BOOLEAN);

    @Shadow public int eggTime = this.random.nextInt(6000) + 6000;
    @Shadow public boolean isChickenJockey;
    @Shadow public abstract boolean isChickenJockey();

    protected MixinChicken(EntityType<? extends Animal> entityType, Level level) { super(entityType, level); }

    @Inject(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Chicken;level()Lnet/minecraft/world/level/Level;"), cancellable = true)
    public void aiStep(CallbackInfo ci) {
        if (!this.level().isClientSide && this.isAlive() && !this.isBaby() && !this.isChickenJockey()) {
            if (this.eggTime == 0 && !this.getEntityData().get(SW$CHICKEN_HAVE_EGG)) {
                this.getEntityData().set(SW$CHICKEN_HAVE_EGG, true);
            } else if (this.eggTime > 0) {
                this.eggTime--;
            }
        }
        ci.cancel();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        System.out.println(this.eggTime + " haveEgg: " + this.getEntityData().get(SW$CHICKEN_HAVE_EGG));
        if (!this.level().isClientSide && this.isAlive() && !this.isBaby() && !this.isChickenJockey && this.eggTime == 0) {
            this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            this.spawnAtLocation(Items.EGG);
            this.gameEvent(GameEvent.ENTITY_PLACE);
            this.eggTime = this.random.nextInt(6000) + 6000;
            this.getEntityData().set(SW$CHICKEN_HAVE_EGG, false);
        }
        return InteractionResult.SUCCESS;
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SW$CHICKEN_HAVE_EGG, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putBoolean("have_egg", this.getEntityData().get(SW$CHICKEN_HAVE_EGG));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("HEAD"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("have_egg")) this.getEntityData().set(SW$CHICKEN_HAVE_EGG, compoundTag.getBoolean("have_egg"));
    }

    @Override
    public boolean softwind$haveEgg() {
        return this.getEntityData().get(SW$CHICKEN_HAVE_EGG);
    }
}
