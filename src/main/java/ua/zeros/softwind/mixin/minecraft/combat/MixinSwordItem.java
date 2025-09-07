package ua.zeros.softwind.mixin.minecraft.combat;

import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.interfaces.ISwordShield;

// Логіка для блокування мечем
@Mixin(SwordItem.class)
public class MixinSwordItem extends Item implements ISwordShield {
    @Shadow @Final private float attackDamage;

    public MixinSwordItem(Properties properties) { super(properties); }

    @Unique private float softwind$blockPercent;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(Tier tier, int p_43270_, float p_43271_, Properties p_43272_, CallbackInfo ci) {
        this.softwind$blockPercent = Mth.clamp((this.attackDamage + 1) / 10, 0, 1); // величина блокування дорівнює шкоді меча + 1 шкоди від модифікатора Attributes.ATTACK_DAMAGE
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        player.startUsingItem(interactionHand);
        return InteractionResultHolder.consume(itemstack);
    }

    @Override
    public @NotNull UseAnim getUseAnimation(@NotNull ItemStack p_43105_) {
        return UseAnim.BLOCK;
    }

    @Override
    public int getUseDuration(@NotNull ItemStack itemStack) {
        return 72000;
    }

    // Повертає заблоковану шкоду
    @Override
    public float softwind$getBlockedDamage(float damage) {
        return damage * this.softwind$blockPercent;
    }

    /* ******************** FORGE START ******************** */

    // Для блокування шкоди як щитом
    @Override
    public boolean canPerformAction(ItemStack stack, net.minecraftforge.common.ToolAction toolAction) {
        return net.minecraftforge.common.ToolActions.DEFAULT_SHIELD_ACTIONS.contains(toolAction);
    }
}
