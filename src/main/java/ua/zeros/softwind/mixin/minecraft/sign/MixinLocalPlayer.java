package ua.zeros.softwind.mixin.minecraft.sign;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.client.screen.sign.ModHangingSignEditScreen;
import ua.zeros.softwind.client.screen.sign.ModSignEditScreen;
import ua.zeros.softwind.entity.block.ModHangingSignBlockEntity;
import ua.zeros.softwind.entity.block.ModSignBlockEntity;

// Відкриває екран редагування тексту таблички з моду, потрібно для зміни namespace на модовий
@Mixin(LocalPlayer.class)
public class MixinLocalPlayer {
    @Shadow @Final protected Minecraft minecraft;

    @Inject(method = "openTextEdit", at = @At("HEAD"), cancellable = true)
    public void openTextEdit(SignBlockEntity signBlockEntity, boolean p_277980_, CallbackInfo ci) {
        if (signBlockEntity instanceof ModHangingSignBlockEntity modHangingSignBlockEntity) {
            this.minecraft.setScreen(new ModHangingSignEditScreen(modHangingSignBlockEntity, p_277980_, this.minecraft.isTextFilteringEnabled()));
            ci.cancel();
        }
        if (signBlockEntity instanceof ModSignBlockEntity) {
            this.minecraft.setScreen(new ModSignEditScreen(signBlockEntity, p_277980_, this.minecraft.isTextFilteringEnabled()));
            ci.cancel();
        }

    }
}
