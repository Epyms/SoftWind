package ua.zeros.softwind.mixin.minecraft.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.common.ForgeMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("DataFlowIssue")
@Mixin(value = ForgeGui.class)
public class MixinForgeGui {

    @Unique private static final ResourceLocation SW$GUI_ICONS_LOCATION = ResourceLocation.withDefaultNamespace("textures/gui/icons.png");
    @Shadow public int leftHeight;
    @Shadow public int rightHeight;

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/eventbus/api/IEventBus;post(Lnet/minecraftforge/eventbus/api/Event;)Z"))
    public void render(GuiGraphics guiGraphics, float partialTick, CallbackInfo ci) {
        // Зменшення висоти, бо немає шкали досвіду
        if (this.softwind$playerIsPassenger()) {
            leftHeight -= 6;
            rightHeight -= 6;
        }
    }

    @Inject(method = "renderAir", at = @At("HEAD"), cancellable = true, remap = false)
    protected void renderAir(int width, int height, GuiGraphics guiGraphics, CallbackInfo ci) {
        if (this.softwind$playerIsPassenger()) {
            Minecraft.getInstance().getProfiler().push("air");
            Player player = (Player) Minecraft.getInstance().getCameraEntity();
            RenderSystem.enableBlend();
            int left = width / 2 - 82;
            int top = height - leftHeight;

            int air = player.getAirSupply();
            if (player.isEyeInFluidType(ForgeMod.WATER_TYPE.get()) || air < 300) {
                int full = Mth.ceil((double) (air - 2) * 10.0D / 300.0D);
                int partial = Mth.ceil((double) air * 10.0D / 300.0D) - full;

                for (int i = 0; i < full + partial; ++i) {
                    guiGraphics.blit(SW$GUI_ICONS_LOCATION, left + i * 8 - 9, top, (i < full ? 16 : 25), 18, 9, 9);
                }
                leftHeight += 10;
            }

            RenderSystem.disableBlend();
            Minecraft.getInstance().getProfiler().pop();

            ci.cancel();
        }
    }

    @Inject(method = "renderArmor", at = @At("HEAD"), cancellable = true, remap = false)
    protected void renderArmor(GuiGraphics guiGraphics, int width, int height, CallbackInfo ci) {
        if (this.softwind$playerIsPassenger()) {
            Minecraft.getInstance().getProfiler().push("armor");

            RenderSystem.enableBlend();
            int left = width / 2 + 10;
            int top = height - rightHeight;
            rightHeight += 10;

            int level = Minecraft.getInstance().player.getArmorValue();

            for (int i = 1; level > 0 && i < 20; i += 2) {
                if (i < level) {
                    guiGraphics.blit(SW$GUI_ICONS_LOCATION, left, top, 34, 9, 9, 9);
                } else if (i == level) {
                    guiGraphics.blit(SW$GUI_ICONS_LOCATION, left, top, 25, 9, 9, 9);
                } else {
                    guiGraphics.blit(SW$GUI_ICONS_LOCATION, left, top, 16, 9, 9, 9);
                }
                left += 8;
            }

            RenderSystem.disableBlend();
            Minecraft.getInstance().getProfiler().pop();

            ci.cancel();
        }
    }

    @Inject(method = "renderExperience", at = @At("HEAD"), cancellable = true, remap = false)
    protected void renderExperience(int x, GuiGraphics guiGraphics, CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true, remap = false)
    public void renderFood(int width, int height, GuiGraphics guiGraphics, CallbackInfo ci) {
        ci.cancel();
    }

    @Unique
    private boolean softwind$playerIsPassenger() {
        return Minecraft.getInstance().player != null && !Minecraft.getInstance().player.isPassenger();
    }
}
