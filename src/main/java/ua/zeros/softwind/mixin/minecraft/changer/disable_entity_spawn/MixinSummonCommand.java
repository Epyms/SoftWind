package ua.zeros.softwind.mixin.minecraft.changer.disable_entity_spawn;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.commands.SummonCommand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.changer.DisabledEntity;

@SuppressWarnings("DataFlowIssue")
@Mixin(SummonCommand.class)
public abstract class MixinSummonCommand {
    @Shadow public static Entity createEntity(CommandSourceStack p_270582_, Holder.Reference<EntityType<?>> p_270277_, Vec3 p_270366_, CompoundTag p_270197_, boolean p_270947_) {return null;}

    @Inject(method = "spawnEntity", at = @At("HEAD"), cancellable = true)
    private static void spawnEntity(CommandSourceStack sourceStack, Holder.Reference<EntityType<?>> entityTypeReference, Vec3 p_251429_, CompoundTag p_250568_, boolean p_250229_, CallbackInfoReturnable<Integer> cir) {
        Entity entity = createEntity(sourceStack, entityTypeReference, p_251429_, p_250568_, p_250229_);
        if (DisabledEntity.isDisabled(entity)) {
            sourceStack.sendFailure(Component.translatable("command.softwind.summon.is_disabled", entity.getClass().getSimpleName()));
        } else {
            sourceStack.sendSuccess(() -> Component.translatable("commands.summon.success", entity.getDisplayName()), true);
        }
        cir.setReturnValue(1);
    }
}
