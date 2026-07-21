package ua.zeros.softwind.mixin.minecraft.spyglass;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.interfaces.ISpyglassZoomPlayer;
import ua.zeros.softwind.server.network.ModNetwork;

/// Можливість змінювати зум підзорної труби
@SuppressWarnings("UnstableApiUsage")
@Mixin(AbstractClientPlayer.class)
public abstract class MixinAbstractClientPlayer extends Player implements ISpyglassZoomPlayer {
    @Unique private float sw$spyglassZoom = 0.1F;
    @Unique private int sw$spyglassZoomSoundCooldown = 0;

    public MixinAbstractClientPlayer(Level level, BlockPos blockPos, float p_251702_, GameProfile gameProfile) {
        super(level, blockPos, p_251702_, gameProfile);
    }

    @Inject(method = "getFieldOfViewModifier", at = @At("HEAD"), cancellable = true)
    public void getFieldOfViewModifier(CallbackInfoReturnable<Float> cir) {
        float f = 1.0F;
        if (this.getAbilities().flying) {
            f *= 1.1F;
        }

        f *= ((float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) / this.getAbilities().getWalkingSpeed() + 1.0F) / 2.0F;
        if (this.getAbilities().getWalkingSpeed() == 0.0F || Float.isNaN(f) || Float.isInfinite(f)) {
            f = 1.0F;
        }

        ItemStack itemstack = this.getUseItem();
        if (this.isUsingItem()) {
            if (itemstack.is(Items.BOW)) {
                int i = this.getTicksUsingItem();
                float f1 = (float)i / 20.0F;
                if (f1 > 1.0F) {
                    f1 = 1.0F;
                } else {
                    f1 *= f1;
                }

                f *= 1.0F - f1 * 0.15F;
            } else if (Minecraft.getInstance().options.getCameraType().isFirstPerson() && this.isScoping()) {
                cir.setReturnValue(this.sw$spyglassZoom);
                return;
            }
        }

        cir.setReturnValue(net.minecraftforge.client.ForgeHooksClient.getFieldOfViewModifier(this, f));
    }

    @Override
    public void sw$onMouseScrolled(double scrollAmount) {
        float newZoom = (float) Mth.clamp(this.sw$spyglassZoom - scrollAmount, 0.1F, 0.5F);
        if (this.sw$spyglassZoom != newZoom) {
            if (this.tickCount >= this.sw$spyglassZoomSoundCooldown) {
                this.playSound(SoundEvents.SPYGLASS_USE, 0.6F, 1.0F);
                ModNetwork.sendPlayerChangeSpyglassZoomPacket(); // надсилання пакету, щоб інші гравці поруч теж чули звуки скролу
                this.sw$spyglassZoomSoundCooldown = this.tickCount + 2;
            }

            ItemStack itemstack = this.getUseItem();
            if (itemstack.is(Items.SPYGLASS)) {
                CompoundTag tag = useItem.getOrCreateTag();
                tag.putFloat("spyglass_zoom", newZoom);
                itemstack.setTag(tag);
            }
        }

        this.sw$spyglassZoom = newZoom;
    }

    @Override
    public void sw$setZoom(float zoom) {
        this.sw$spyglassZoom = zoom;
    }
}
