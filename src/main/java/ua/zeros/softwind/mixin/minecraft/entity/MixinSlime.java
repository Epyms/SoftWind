package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.ModParticleType;
import ua.zeros.softwind.item.ModItems;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Optional;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
// Зміна частинки від стрибка на свою, тому що використовувалася частинка з текстури предмета слизової кульки, її потрібно залишити зеленою
// Додана імплементація інтерфейсу Bucketable, щоб слимака модна було брати до відра
@Mixin(Slime.class)
public abstract class MixinSlime extends Mob implements Bucketable {
    @Shadow public abstract int getSize();

    protected MixinSlime(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "getParticleType", at = @At("HEAD"), cancellable = true)
    protected void getParticleType(CallbackInfoReturnable<ParticleOptions> cir) {
        cir.setReturnValue(ModParticleType.SLIME_JUMP.get());
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        return this.getSize() == 1 ? softwind$bucketMobPickup(player, interactionHand, this).orElse(super.mobInteract(player, interactionHand)) : InteractionResult.CONSUME;
    }

    // Копія методу з Bucketable.bucketMobPickup, для заміни відра з водою на пусте відро
    @Unique
    private <T extends LivingEntity & Bucketable> Optional<InteractionResult> softwind$bucketMobPickup(Player player, InteractionHand interactionHand, T entity) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        if (itemstack.getItem() == Items.BUCKET && entity.isAlive()) {
            entity.playSound(entity.getPickupSound(), 1.0F, 1.0F);
            ItemStack itemstack1 = entity.getBucketItemStack();
            entity.saveToBucketTag(itemstack1);
            ItemStack itemstack2 = ItemUtils.createFilledResult(itemstack, player, itemstack1, false);
            player.setItemInHand(interactionHand, itemstack2);
            Level level = entity.level();
            if (!level.isClientSide) {
                CriteriaTriggers.FILLED_BUCKET.trigger((ServerPlayer)player, itemstack1);
            }

            entity.discard();
            return Optional.of(InteractionResult.sidedSuccess(level.isClientSide));
        } else {
            return Optional.empty();
        }
    }

    ///  Методи з інтерфейсу Bucketable  ///////////////////////////////////////////////////////////////////////////////
    @Override public boolean fromBucket() { return false; }
    @Override public void setFromBucket( boolean fromBucket) {}

    @Override
    public void saveToBucketTag(ItemStack itemStack) {
        if (this.hasCustomName()) itemStack.setHoverName(this.getCustomName());
        CompoundTag compoundTag = itemStack.getOrCreateTag();
        compoundTag.putFloat("Health", this.getHealth());
    }

    @Override
    public void loadFromBucketTag(CompoundTag compoundTag) {
        if (compoundTag.contains("Health")) {
            this.setHealth(compoundTag.getFloat("Health"));
        }
    }

    @Override
    public ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.SLIME_BUCKET.get());
    }

    @Override
    public SoundEvent getPickupSound() {
        return SoundEvents.SLIME_SQUISH;
    }
}
