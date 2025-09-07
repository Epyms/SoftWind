package ua.zeros.softwind.mixin.embedium.optionscreen;

import me.jellysquid.mods.sodium.client.gui.SodiumGameOptionPages;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.gui.EmbeddiumVideoOptionsScreen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(VideoSettingsScreen.class)
public class MixinVideoSettingsScreen extends Screen {
    protected MixinVideoSettingsScreen(Component title) {super(title);}

    @Unique
    private Screen softwind$prevScreen;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void VideoOptionsScreen(Screen parent, Options options, CallbackInfo ci) {
        this.softwind$prevScreen = parent;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_P && (modifiers & GLFW.GLFW_MOD_SHIFT) != 0) {

            List<OptionPage> pages = new ArrayList<>();
            pages.add(SodiumGameOptionPages.general());
            pages.add(SodiumGameOptionPages.quality());
            pages.add(SodiumGameOptionPages.performance());
            pages.add(SodiumGameOptionPages.advanced());

            Minecraft.getInstance().setScreen(new EmbeddiumVideoOptionsScreen(softwind$prevScreen, pages));
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
