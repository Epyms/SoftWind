package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.*;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.ClientUtils;
import ua.zeros.softwind.server.ServerUtils;

@Mixin(Gui.class)
public abstract class MixinGui {
    @Shadow @Final protected Minecraft minecraft;
    @Shadow protected abstract void renderHeart(GuiGraphics p_283024_, Gui.HeartType p_281393_, int p_283636_, int p_283279_, int p_283188_, boolean p_283440_, boolean p_282496_);
    @Shadow @Final protected RandomSource random;

    // приціл буде відображатися у всіх режимах камери крім вигляду з переду
    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    public boolean renderCrosshair(CameraType instance) {
        return instance != CameraType.THIRD_PERSON_FRONT;
    }

    // Вимикає рендер індикатора атаки під прицілом
    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;"))
    public Object renderCrosshair(OptionInstance<?> instance) {
        if (instance == this.minecraft.options.attackIndicator()) return AttackIndicatorStatus.OFF;
        return instance.get();
    }

    @Inject(method = "renderHearts", at = @At("HEAD"), cancellable = true)
    protected void renderHearts(GuiGraphics guiGraphics, Player player, int p_168691_, int p_168692_, int p_168693_, int p_168694_, float maxHealth, int health, int displayHealth, int p_168698_, boolean blink, CallbackInfo ci) {
        Gui.HeartType heartType = sw$forPlayer(player);
        int textureY = 9 * (player.level().getLevelData().isHardcore() ? 5 : 0);
        int hearts = Mth.ceil((double)maxHealth / 2.0D);
        int k = Mth.ceil((double)p_168698_ / 2.0D);
        int l = hearts * 2;

        ItemStack mainHandStack = player.getMainHandItem();
        ItemStack offHandStack  = player.getOffhandItem();
        float foodHeartRecover = health;
        if (mainHandStack.isEdible() || offHandStack.isEdible()) {
            float recoverValue = ServerUtils.getHealthRecoveryValueByFood(player, mainHandStack.isEdible() ? mainHandStack : offHandStack);
            foodHeartRecover = Mth.clamp(foodHeartRecover + recoverValue, 0.0F, maxHealth);
        }

        for(int i1 = hearts + k - 1; i1 >= 0; --i1) {
            int j1 = i1 / 10;
            int k1 = i1 % 10;
            int x = p_168691_ + k1 * 8;
            int y = p_168692_ - j1 * p_168693_;
            if (health + p_168698_ <= 4) {
                y += this.random.nextInt(2);
            }

            if (i1 < hearts && i1 == p_168694_) {
                y -= 2;
            }

            this.renderHeart(guiGraphics, Gui.HeartType.CONTAINER, x, y, textureY, blink, false);
            int itHealth = i1 * 2;
            boolean flag = i1 >= hearts;
            if (flag) {
                int k2 = itHealth - l;
                if (k2 < p_168698_) {
                    boolean isHalf = k2 + 1 == p_168698_;
                    this.renderHeart(guiGraphics, heartType == Gui.HeartType.WITHERED ? heartType : Gui.HeartType.ABSORBING, x, y, textureY, false, isHalf);
                }
            }

            // рендер білих сердець після отримання шкоди
            if (blink && itHealth < displayHealth) {
                boolean isHalf = itHealth + 1 == displayHealth;
                this.renderHeart(guiGraphics, heartType, x, y, textureY, true, isHalf);
            }


            if (foodHeartRecover > itHealth && foodHeartRecover > health) {
                boolean isHalf = foodHeartRecover % 2 != 0.0F;
                ClientUtils.renderHeart(guiGraphics, x, y, isHalf);
                foodHeartRecover -= isHalf ? 1.0F : 2.0F;
            }


            // рендер звичайних сердець
            if (itHealth < health) {
                boolean isHalf = itHealth + 1 == health;
                this.renderHeart(guiGraphics, heartType, x, y, textureY, false, isHalf);
            }

        }
        ci.cancel();
    }

    @Unique
    private static Gui.HeartType sw$forPlayer(Player player) {
        Gui.HeartType heartType;
        if (player.hasEffect(MobEffects.POISON)) {
            heartType = Gui.HeartType.POISIONED;
        } else if (player.hasEffect(MobEffects.WITHER)) {
            heartType = Gui.HeartType.WITHERED;
        } else if (player.isFullyFrozen()) {
            heartType = Gui.HeartType.FROZEN;
        } else {
            heartType = Gui.HeartType.NORMAL;
        }

        return heartType;
    }
}
