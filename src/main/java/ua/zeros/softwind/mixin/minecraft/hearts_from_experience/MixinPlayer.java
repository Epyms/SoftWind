package ua.zeros.softwind.mixin.minecraft.hearts_from_experience;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Змінює базовий рівень здоров'я на 10 (5 сердець)
@Mixin(Player.class)
public class MixinPlayer {
    @Inject(method = "createAttributes", at = @At("HEAD"), cancellable = true)
    private static void createAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.setReturnValue(
                AttributeSupplier.builder()
                        .add(Attributes.MAX_HEALTH, 10)
                        .add(Attributes.KNOCKBACK_RESISTANCE)
                        .add(Attributes.MOVEMENT_SPEED)
                        .add(Attributes.ARMOR)
                        .add(Attributes.ARMOR_TOUGHNESS)
                        .add(net.minecraftforge.common.ForgeMod.SWIM_SPEED.get())
                        .add(net.minecraftforge.common.ForgeMod.NAMETAG_DISTANCE.get())
                        .add(net.minecraftforge.common.ForgeMod.ENTITY_GRAVITY.get())
                        .add(net.minecraftforge.common.ForgeMod.STEP_HEIGHT_ADDITION.get())

                        .add(Attributes.ATTACK_DAMAGE, 1.0D)
                        .add(Attributes.MOVEMENT_SPEED, 0.1F)
                        .add(Attributes.ATTACK_SPEED)
                        .add(Attributes.LUCK)
                        .add(net.minecraftforge.common.ForgeMod.BLOCK_REACH.get())
                        .add(Attributes.ATTACK_KNOCKBACK)
                        .add(net.minecraftforge.common.ForgeMod.ENTITY_REACH.get())
        );
    }
}
