package ua.zeros.softwind.mixin.minecraft.enchanting;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantmentTableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.SwDamageSources;

// Механіка з пляшечками досвіду на столі зачарування
@Mixin(EnchantmentTableBlock.class)
public class MixinEnchantmentTableBlock {
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    public void use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack itemInHand = player.getItemInHand(interactionHand);
        if (itemInHand.getItem().equals(Items.GLASS_BOTTLE) && player.experienceLevel >= 1) {
            if (level.isClientSide) cir.setReturnValue(InteractionResult.SUCCESS);

            if (!player.getAbilities().instabuild) {
                player.giveExperiencePoints(-13); // 3 + random 5 + random 5
                player.hurt(SwDamageSources.getInstance(level).magicalDepletion(), 0.5F);
                itemInHand.shrink(1);
            }

            ItemStack extBottle = Items.EXPERIENCE_BOTTLE.getDefaultInstance();
            extBottle.setCount(1); // TODO додати текст до повідомлення про смерть по id death.attack.magical_depletion_death
            player.addItem(extBottle);
            level.playSound(null, blockPos, SoundEvents.BOTTLE_FILL_DRAGONBREATH, SoundSource.NEUTRAL, 1.0F, 1.5F);
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }
}
