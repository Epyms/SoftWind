package ua.zeros.softwind.mixin.minecraft.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.client.screen.CustomPauseScreen;
import ua.zeros.softwind.client.screen.inventory.CustomInventoryScreen;
import ua.zeros.softwind.integrations.AetherClient;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import javax.annotation.Nullable;

// Підміна екрана інвентарю для підтримки слотів з Aether
@Mixin(Minecraft.class)
public abstract class MixinMinecraft {
    @Shadow public LocalPlayer player;
    @Shadow @Nullable public Screen screen;
    @Shadow public abstract void setScreen(@org.jetbrains.annotations.Nullable Screen p_91153_);

    @Redirect(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V"))
    private void handleKeybinds(Minecraft instance, Screen screen) {
        if (screen instanceof InventoryScreen) {
////            screen = new InventoryScreen(this.player);

            if (!this.player.isCreative()) {
                if (SoftwindPlugin.IS_AETHER_LOADED && SoftwindPlugin.AETHER_INTEGRATION) {
                    AetherClient.openAdvancedInventory((Minecraft) (Object)this, this.player);
                } else {
                    instance.setScreen(new CustomInventoryScreen(this.player));
                }
                return;
            }
        }
        instance.setScreen(screen);
    }

    @Redirect(method = "pauseGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;setScreen(Lnet/minecraft/client/gui/screens/Screen;)V"))
    public void pauseGame(Minecraft instance, Screen screen) {
        instance.setScreen(new CustomPauseScreen(screen instanceof PauseScreenAccessor pauseScreenAccessor && pauseScreenAccessor.isSowPauseMenu()));
    }
}
