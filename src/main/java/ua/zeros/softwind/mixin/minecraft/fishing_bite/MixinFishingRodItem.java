package ua.zeros.softwind.mixin.minecraft.fishing_bite;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.server.ModTags;

@Mixin(FishingRodItem.class)
public class MixinFishingRodItem extends Item {

    @Unique private static final boolean SW$USE_BITE_ON_GROUND = true;
    @Unique private static final boolean SW$USE_LURE_ON_ENTITY = false;
    @Unique private static final boolean SW$ONLY_LEFT_HAND = false;

    public MixinFishingRodItem(Properties properties) {
        super(properties);
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    public void use(Level world, Player user, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {

        boolean creative_mode = user.getAbilities().instabuild;
        ItemStack itemStack = user.getItemInHand(hand);
        CompoundTag nbt = itemStack.getTag();
        assert nbt != null;

        boolean l = nbt.getBoolean("bite");
        if (!l) {
            boolean successfully = creative_mode;

            if (!successfully) {
                ItemStack bite = softwind$getLure(user);
                if (bite != null && !bite.isEmpty()) {
                    bite.grow(-1);
                    successfully = true;
                }
            }

            if (successfully) {
                softwind$setLure(itemStack, nbt, true);
                world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.FISHING_BOBBER_RETRIEVE, SoundSource.NEUTRAL, 1F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
                cir.setReturnValue(InteractionResultHolder.consume(itemStack));
                return;
            }
        }

        int i = 0;
        if (user.fishing != null) {
            if (!world.isClientSide()) {
                i = user.fishing.retrieve(itemStack);
                itemStack.hurtAndBreak(i, user, (p) -> p.broadcastBreakEvent(hand));
            }

            // reset bite
            if (l) {
                if ( (i == 1) || (i == 2 && SW$USE_BITE_ON_GROUND) || ((i == 3 || i == 5) && SW$USE_LURE_ON_ENTITY) ) {
                    softwind$setLure(itemStack, nbt, false);
                }
            }


            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.FISHING_BOBBER_RETRIEVE, SoundSource.NEUTRAL, 1.0F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
            user.gameEvent(GameEvent.ITEM_INTERACT_FINISH);
        } else {
            world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.FISHING_BOBBER_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
            if (!world.isClientSide()) {
                i = EnchantmentHelper.getFishingSpeedBonus(itemStack);
                int j = EnchantmentHelper.getFishingLuckBonus(itemStack);
                world.addFreshEntity(new FishingHook(user, world, j, i));
            }

            user.awardStat(Stats.ITEM_USED.get(this));
            user.gameEvent(GameEvent.ITEM_INTERACT_START);
        }
        cir.setReturnValue(InteractionResultHolder.sidedSuccess(itemStack, world.isClientSide()));
    }

//    @Unique
//    private ItemStack getLure(Player player) {
//        ItemStack offHandStack = player.getOffhandItem();
//        return offHandStack.is(ModTags.FISHING_BITE) ? offHandStack : ItemStack.EMPTY;
//    }

    @Unique
    private ItemStack softwind$getLure(Player user) {
        ItemStack offHandStack = user.getOffhandItem();

        if (!SW$ONLY_LEFT_HAND) {
            for (ItemStack stack : user.getInventory().items) {
                if (stack.is(ModTags.FISHING_BITE)) {
                    return stack;
                }
            }
        }

        if (offHandStack.is(ModTags.FISHING_BITE)) {
            return offHandStack;
        }

        return null;
    }

    @Unique
    private void softwind$setLure(ItemStack stack, CompoundTag nbt, boolean lureStatus) {
        nbt.putBoolean("bite", lureStatus);
        stack.setTag(nbt);
    }
}
