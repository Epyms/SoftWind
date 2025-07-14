package ua.zeros.softwind.mixin.minecraft.fishing_bite;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.SoftWind;

@SuppressWarnings("WrongEntityDataParameterClass")
@Mixin(FishingHook.class)
public class MixinFishingHook extends Projectile {

    public MixinFishingHook(EntityType<? extends FishingHook> entityType, Level level) { super(entityType, level); }

    @Shadow private final static EntityDataAccessor<Boolean> DATA_BITING = SynchedEntityData.defineId(FishingHook.class, EntityDataSerializers.BOOLEAN);
    @Shadow private int nibble;
    @Shadow private int timeUntilLured;
    @Shadow private int timeUntilHooked;

    @Inject(method = "catchingFish", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/FishingHook;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), cancellable = true)
    private void catchingFish(BlockPos pos, CallbackInfo ci) {
        Player player = this.getPlayerOwner();
        if (player != null) {
            if (softwind$checkFishingRodLure(player)) {
                this.playSound(SoundEvents.FISHING_BOBBER_SPLASH, 0.25F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
                double m = this.getY() + (double)0.5F;
                ((ServerLevel)this.level()).sendParticles(ParticleTypes.BUBBLE, this.getX(), m, this.getZ(), (int)(1.0F + this.getBbWidth() * 20.0F), this.getBbWidth(), 0.0F, this.getBbWidth(), 0.2F);
                ((ServerLevel)this.level()).sendParticles(ParticleTypes.FISHING, this.getX(), m, this.getZ(), (int)(1.0F + this.getBbWidth() * 20.0F), this.getBbWidth(), 0.0F, this.getBbWidth(), 0.2F);
                this.nibble = Mth.nextInt(this.random, 20, 40);
                this.getEntityData().set(DATA_BITING, true);
            } else {
                this.timeUntilLured = 0;
                this.timeUntilHooked = 0;
                player.displayClientMessage(Component.translatable("item." + SoftWind.MODID + ".fishing_rod.no_bite"), true);
            }
        }
        ci.cancel();
    }

    @Unique
    private boolean softwind$checkFishingRodLure(Player player) {
        ItemStack mainHand = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();
        boolean bl1 = mainHand.is(Items.FISHING_ROD);
        boolean bl2 = offHand.is(Items.FISHING_ROD);
        if (bl1) {
            return softwind$haveBite(mainHand);
        } else if (bl2) {
            return softwind$haveBite(offHand);
        }
        return false;
    }

    @Unique
    private boolean softwind$haveBite(ItemStack fishingRod) {
        CompoundTag nbt = fishingRod.getTag();
        if (nbt == null) return false;
        return nbt.getBoolean("bite");
    }

    @Shadow @Nullable
    public Player getPlayerOwner() { return null; }

    @Shadow
    protected void defineSynchedData() {}
}
