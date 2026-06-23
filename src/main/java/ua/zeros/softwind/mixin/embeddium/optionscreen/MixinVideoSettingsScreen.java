package ua.zeros.softwind.mixin.embeddium.optionscreen;

import com.google.common.collect.ImmutableList;
import me.jellysquid.mods.sodium.client.gui.SodiumGameOptionPages;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.OptionsSubScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.client.gui.options.StandardOptions;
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
public class MixinVideoSettingsScreen extends OptionsSubScreen {
    @SuppressWarnings("DataFlowIssue") protected MixinVideoSettingsScreen() {super(null, null, null);}

    @Unique
    private Screen softwind$prevScreen;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void VideoOptionsScreen(Screen parent, Options options, CallbackInfo ci) {
        this.softwind$prevScreen = parent;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_P && (modifiers & GLFW.GLFW_MOD_SHIFT) != 0) {
            this.sw$changeToEmbeddiumScreen();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @SuppressWarnings("deprecation")
    @Unique
    private void sw$changeToEmbeddiumScreen() {
        List<OptionPage> pages = new ArrayList<>();
        pages.add(SodiumGameOptionPages.general());

        // Видалення MIPMAPS з налаштувань
        ImmutableList<OptionGroup> qualityGroups = SodiumGameOptionPages.quality().getGroups()
                .stream()
                .filter((optionGroup)-> !optionGroup.getId().matches(StandardOptions.Group.MIPMAPS))
                .collect(ImmutableList.toImmutableList());
        pages.add(new OptionPage(Component.translatable("sodium.options.pages.quality"), ImmutableList.copyOf(qualityGroups)));
//            pages.add(SodiumGameOptionPages.quality());

        pages.add(SodiumGameOptionPages.performance());
        pages.add(SodiumGameOptionPages.advanced());

        Minecraft.getInstance().setScreen(new EmbeddiumVideoOptionsScreen(softwind$prevScreen, pages));
    }

    @Inject(method = "init", at = @At("TAIL"))
    protected void init(CallbackInfo ci) {
        this.addRenderableWidget(Button.builder(Component.translatable("softwind.gui.embeddium_video_setting"), (button) -> this.sw$changeToEmbeddiumScreen()).bounds(this.width / 2 + (this.width / 2 - 140), 5, 120, 20).build());
    }
}
