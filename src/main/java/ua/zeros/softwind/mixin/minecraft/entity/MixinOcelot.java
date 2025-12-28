package ua.zeros.softwind.mixin.minecraft.entity;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Optional;

// Можливість приручити оцелота та отримати кота з випадковим варіантом кольору шерсті
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
@Mixin(Ocelot.class)
public abstract class MixinOcelot extends Animal {

    @Shadow protected abstract void spawnTrustingParticles(boolean p_29048_);

    protected MixinOcelot(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        if (this.isFood(itemstack)) {
            this.usePlayerItem(player, interactionHand, itemstack);

            if (!this.level().isClientSide) {
                if (this.random.nextInt(6) == 0 && !net.minecraftforge.event.ForgeEventFactory.onAnimalTame(this, player)) {
                    // TODO додати досягнення за приручення оцелота
                    this.softwind$spawnTameCat(player);
                    this.remove(RemovalReason.DISCARDED);
                } else {
                    this.spawnTrustingParticles(false);
                    this.level().broadcastEntityEvent(this, (byte)40);
                }
            }

            return InteractionResult.sidedSuccess(this.level().isClientSide);
        } else {
            return super.mobInteract(player, interactionHand);
        }
    }

    @Unique
    private void softwind$spawnTameCat(Player player) {
        Holder<CatVariant> allBlackVariant = BuiltInRegistries.CAT_VARIANT.getHolderOrThrow(CatVariant.ALL_BLACK);
        Cat cat = new Cat(EntityType.CAT, this.level());

        cat.setPos(this.position());
        cat.setXRot(this.getXRot());
        cat.setYRot(this.getYRot());
        cat.setYHeadRot(this.getYHeadRot());
        cat.setYBodyRot(this.yBodyRot);
        cat.setCustomName(this.getCustomName());

        // Отримуємо випадковий варіант кота, будь-який крім повністю чорного кота, цей кіт тільки в відьми має знаходитися або розмноженням котів
        for (int i = 0; i < 4; i++) {
            Optional<Holder.Reference<CatVariant>> optional = BuiltInRegistries.CAT_VARIANT.getRandom(this.level().random);
            if (optional.isPresent()) {
                if (!optional.get().equals(allBlackVariant)) {
                    cat.setVariant(optional.get().value());
                    break;
                }
            }
        }

        cat.tame(player);
        cat.setOrderedToSit(true);

        this.level().addFreshEntity(cat);
    }
}
