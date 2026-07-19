package ua.zeros.softwind.mixin.minecraft.melonhead;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;

@SuppressWarnings("DataFlowIssue")
@Mixin(value = ForgeGui.class, remap = false)
public abstract class MixinForgeGui extends Gui {
    @Unique
    private static final ResourceLocation MELON_BLUR_LOCATION = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/misc/melonblur.png");

    public MixinForgeGui(Minecraft minecraft, ItemRenderer itemRenderer) { super(minecraft, itemRenderer); }

    @Inject(method = "renderHelmet", at = @At("HEAD"), cancellable = true)
    void renderHelmet(float partialTick, GuiGraphics guiGraphics, CallbackInfo ci) {
        ItemStack headItemStack = this.minecraft.player.getInventory().getArmor(3);
        boolean isMelon = headItemStack.getItem() == ModBlocks.CARVED_MELON.get().asItem() || headItemStack.getItem() == ModBlocks.CARVED_TRUE_MELON.get().asItem();
        if (this.minecraft.options.getCameraType().isFirstPerson() && isMelon) {
            renderTextureOverlay(guiGraphics, MELON_BLUR_LOCATION, 1.0F);
            ci.cancel();
        }
    }
}