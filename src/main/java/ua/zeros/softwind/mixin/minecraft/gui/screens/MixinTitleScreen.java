package ua.zeros.softwind.mixin.minecraft.gui.screens;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.*;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.SafetyScreen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.Config;

import javax.annotation.Nullable;

import static ua.zeros.softwind.client.screen.SoftwindTitleScreen.COPYRIGHT_TEXT;

@SuppressWarnings({"CodeBlock2Expr", "DataFlowIssue"})
@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen extends Screen {

    @Shadow @Final private boolean fading;
    @Shadow private long fadeInStart;
    @Shadow @Final private LogoRenderer logoRenderer;
    @Shadow @Nullable private SplashRenderer splash;
    @Shadow @Nullable protected abstract Component getMultiplayerDisabledReason();
    @Shadow protected abstract void createNormalMenuOptions(int p_96764_, int p_96765_);

    protected MixinTitleScreen(Component component) { super(component); }

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    protected void changeInit(CallbackInfo ci) {
        if (this.minecraft == null) return;

        if (this.splash == null) {
            this.splash = this.minecraft.getSplashManager().getSplash();
        }

        int i = this.font.width(COPYRIGHT_TEXT);
        int x = this.width - i - 2;
        int y = this.height / 4 + 48;

        this.createNormalMenuOptions(y, 24);

        int buttonY = 3;
        if (Config.DEBUG_MODE.get()) {
            this.addRenderableWidget(Button.builder(Component.translatable("fml.menu.mods"), (button ) -> {
                this.minecraft.setScreen(new net.minecraftforge.client.gui.ModListScreen(this));
            }).pos(this.width / 2 - 100, y + 24 * 3).size(200, 20).build());
            buttonY = 4;
        }

        this.addRenderableWidget(Button.builder(Component.translatable("menu.options"), (button) -> {
            this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options));
        }).bounds(this.width / 2 - 100, y + 24 * buttonY, 98, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("menu.quit"), (button) -> {
            this.minecraft.stop();
        }).bounds(this.width / 2 + 2, y + 24 * buttonY, 98, 20).build());

        this.addRenderableWidget(new PlainTextButton(x, this.height - 10, i, 10, COPYRIGHT_TEXT, (p_280834_) -> {
            this.minecraft.setScreen(new CreditsAndAttributionScreen(this));
        }, this.font));

        this.minecraft.setConnectedToRealms(false);
        ci.cancel();
    }

    @Unique
    private void sw$applyPacks(PackRepository p_275714_) {
        if (this.minecraft == null) return;
        this.minecraft.options.updateResourcePacks(p_275714_);
        this.minecraft.setScreen(this);
    }

    @Inject(method = "createNormalMenuOptions", at = @At("HEAD"), cancellable = true)
    private void changeMenuButtons(int y, int size, CallbackInfo ci) {
        if (this.minecraft == null) return;

        this.addRenderableWidget(Button.builder(Component.translatable("menu.singleplayer"), (button) -> {
            this.minecraft.setScreen(new SelectWorldScreen(this));
        }).bounds(this.width / 2 - 100, y, 200, 20).build());

        Component component = this.getMultiplayerDisabledReason();
        boolean flag = component == null;
        Tooltip tooltip = component != null ? Tooltip.create(component) : null;
        (this.addRenderableWidget(Button.builder(Component.translatable("menu.multiplayer"), (button) -> {
            Screen screen = this.minecraft.options.skipMultiplayerWarning ? new JoinMultiplayerScreen(this) : new SafetyScreen(this);
            this.minecraft.setScreen(screen);
        }).bounds(this.width / 2 - 100, y + size, 200, 20).tooltip(tooltip).build())).active = flag;

        this.addRenderableWidget(Button.builder(Component.translatable("options.resourcepack"), (button) -> {
            this.minecraft.setScreen(new PackSelectionScreen(this.minecraft.getResourcePackRepository(), this::sw$applyPacks, this.minecraft.getResourcePackDirectory(), Component.translatable("resourcePack.title")));
        }).bounds(this.width / 2 - 100, y + size * 2, 200, 20).build());

        ci.cancel();
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void render(GuiGraphics guiGraphics, int p_281753_, int p_283539_, float p_282628_, CallbackInfo ci) {
        if (this.minecraft == null) return;

        this.renderDirtBackground(guiGraphics);
        guiGraphics.drawString(this.minecraft.font, "SoftWind 2.0 Experimental", 2, 2, 4013373);

        if (this.fadeInStart == 0L && this.fading) {
            this.fadeInStart = Util.getMillis();
        }

        float f = this.fading ? (float)(Util.getMillis() - this.fadeInStart) / 1000.0F : 1.0F;
        RenderSystem.enableBlend();
        guiGraphics.setColor(1.0F, 1.0F, 1.0F, this.fading ? (float)Mth.ceil(Mth.clamp(f, 0.0F, 1.0F)) : 1.0F);
        guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        float f1 = this.fading ? Mth.clamp(f - 1.0F, 0.0F, 1.0F) : 1.0F;
        this.logoRenderer.renderLogo(guiGraphics, this.width, f1);
        int i = Mth.ceil(f1 * 255.0F) << 24;
        if ((i & -67108864) != 0) {

            if (this.splash != null) {
                this.splash.render(guiGraphics, this.width, this.font, i);
            }

            for(GuiEventListener guieventlistener : this.children()) {
                if (guieventlistener instanceof AbstractWidget) {
                    ((AbstractWidget)guieventlistener).setAlpha(f1);
                }
            }

            super.render(guiGraphics, p_281753_, p_283539_, p_282628_);
        }
        ci.cancel();
    }
}
