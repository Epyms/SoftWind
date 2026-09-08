package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.minecraft.IronGolemShears;

/// Додає механіку зрізання гарбуза на голові
@SuppressWarnings("WrongEntityDataParameterClass")
@Mixin(IronGolem.class)
public class MixinIronGolem extends AbstractGolem implements IronGolemShears {
    @Unique
    private static final EntityDataAccessor<Boolean> SW$DATA_PUMPKIN = SynchedEntityData.defineId(IronGolem.class, EntityDataSerializers.BOOLEAN);

    protected MixinIronGolem(EntityType<? extends AbstractGolem> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("RETURN"))
    protected void defineSynchedData(CallbackInfo ci) {
        this.entityData.define(SW$DATA_PUMPKIN, true);
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    protected void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack handStack = player.getItemInHand(interactionHand);
        if (handStack.getItem() == Items.SHEARS && this.sw$readyForShearing()) {
            this.sw$shear(SoundSource.PLAYERS);
            this.gameEvent(GameEvent.SHEAR, player);
            if (!this.level().isClientSide) {
                handStack.hurtAndBreak(1, player, (player1) -> player1.broadcastBreakEvent(interactionHand));
            }

            cir.setReturnValue(InteractionResult.sidedSuccess(this.level().isClientSide));
        }
    }

    @Unique
    public boolean sw$readyForShearing() {
        return this.isAlive() && this.sw$havePumpkin();
    }

    @Unique
    public void sw$shear(SoundSource soundSource) {
        this.level().playSound(null, this, SoundEvents.SNOW_GOLEM_SHEAR, soundSource, 1.0F, 1.0F);
        if (!this.level().isClientSide()) {
            this.sw$setPumpkin(false);
            this.spawnAtLocation(new ItemStack(Items.CARVED_PUMPKIN), 1.7F);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void addAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        compoundTag.putBoolean("Pumpkin", this.sw$havePumpkin());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void readAdditionalSaveData(CompoundTag compoundTag, CallbackInfo ci) {
        if (compoundTag.contains("Pumpkin")) {
            this.sw$setPumpkin(compoundTag.getBoolean("Pumpkin"));
        }
    }

    @Unique
    public boolean sw$havePumpkin() {
        return this.entityData.get(SW$DATA_PUMPKIN);
    }

    @Unique
    public void sw$setPumpkin(boolean havePumpkin) {
        this.entityData.set(SW$DATA_PUMPKIN, havePumpkin);
    }
}
