package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundSetEntityLinkPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.decoration.HorseLeashFenceKnotEntity;

import javax.annotation.Nullable;

// прибирає випадання повідця якщо це нескінченний повідець коня
@Mixin(Mob.class)
public abstract class MixinHorseLeashKnot extends LivingEntity {
    @Shadow @Nullable private Entity leashHolder;
    @Shadow @Nullable private CompoundTag leashInfoTag;

    protected MixinHorseLeashKnot(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "dropLeash", at = @At("HEAD"), cancellable = true)
    public void dropLeash(boolean broadcast, boolean drop, CallbackInfo ci) {
        if (this.leashHolder instanceof HorseLeashFenceKnotEntity) {
            this.leashHolder = null;
            this.leashInfoTag = null;

            if (!this.level().isClientSide && broadcast && this.level() instanceof ServerLevel) {
                ((ServerLevel)this.level()).getChunkSource().broadcast(this, new ClientboundSetEntityLinkPacket(this, null));
            }
            ci.cancel();
        }
    }
}
