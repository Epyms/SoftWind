package ua.zeros.softwind.mixin.minecraft.gui.screens;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.zeros.softwind.mixin.SoftwindPlugin;

/// Змінює позицію тексту для екранів
@Mixin(targets = {
        "net.minecraft.client.gui.screens.ProgressScreen",
        "net.minecraft.client.gui.screens.ReceivingLevelScreen",
        "net.minecraft.client.gui.screens.GenericDirtMessageScreen",
        "net.minecraft.client.gui.screens.ConnectScreen"
})
public class MixinChangeScreenTextPosition extends Screen {
    protected MixinChangeScreenTextPosition(Component component) { super(component); }

    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"))
    public void render(GuiGraphics instance, Font font, Component text, int x, int y, int color) {
        instance.drawCenteredString(font, text, this.width / 2, this.height / 2 - SoftwindPlugin.MODIFIED_SCREENS_TEXT_HEIGHT_OFFSET, color);
    }
}