package ua.zeros.softwind.mixin.minecraft.entity.goaldebugger;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.network.ModNetwork;

import java.time.Instant;

// Додає надсилання на клієнт даних про імена активних goal при потребі
@Mixin(Mob.class)
public abstract class MixinMob extends Entity {
    @Shadow @Final public GoalSelector goalSelector;
    @Unique private boolean softwind$goalDebugEnabled;
    @Unique private long softwind$goalDebugEnableTimeStamp;
    @Unique private ServerPlayer softwind$serverPlayer;

    public MixinMob(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {
        if (!this.level().isClientSide() && this.softwind$goalDebugEnabled && softwind$serverPlayer != null) {
            ModNetwork.sendMobActiveGoalsDebugPacket(this.softwind$serverPlayer, this.goalSelector);
        }
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    protected void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        if (!player.level().isClientSide() && player.hasPermissions(2) && player.getMainHandItem().is(ModItems.MAGIC_STICK.get())) {
            if ((this.softwind$goalDebugEnableTimeStamp + 1) < Instant.now().getEpochSecond()) {
                this.softwind$goalDebugEnableTimeStamp = Instant.now().getEpochSecond();
                this.softwind$goalDebugEnabled = !this.softwind$goalDebugEnabled;
                this.softwind$serverPlayer = (ServerPlayer) player;
                cir.setReturnValue(InteractionResult.SUCCESS);
            }
        }
    }
}
