package ua.zeros.softwind.mixin.minecraft.gui.screens;

import com.google.common.collect.Lists;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EnchantmentNames;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.zeros.softwind.client.screen.ExperienceComponent;

import java.util.List;

// Змінює розмір кнопок вибору зачарування, щоб було місце для відображення рівня досвіду, робить їх дещо компактнішими
@SuppressWarnings({"DataFlowIssue", "ParameterCanBeLocal"})
@Mixin(EnchantmentScreen.class)
public abstract class MixinEnchantmentScreen extends AbstractContainerScreen<EnchantmentMenu> {

    @Shadow @Final private static ResourceLocation ENCHANTING_TABLE_LOCATION;
    @Shadow protected abstract void renderBook(GuiGraphics p_289697_, int p_289667_, int p_289669_, float p_289670_);

    @Unique private final ExperienceComponent sw$experienceComponent = new ExperienceComponent();

    public MixinEnchantmentScreen(EnchantmentMenu p_97741_, Inventory p_97742_, Component p_97743_) {
        super(p_97741_, p_97742_, p_97743_);
    }

    @Inject(method = "init", at = @At("TAIL"))
    protected void init(CallbackInfo ci) {
        this.sw$experienceComponent.init(this.leftPos + 169, this.topPos + 72, this.minecraft);
    }

    // зміни в розмірі кнопки, для правильного визначення натиснення по них
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    public void mouseClicked(double mouseX, double mouseY, int p_98760_, CallbackInfoReturnable<Boolean> cir) {
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;

        int buttonSize = 16; // Config.INT_1.get(); // 16
        int offsetFromTop = 2; // Config.INT_2.get(); // 2

        for(int k = 0; k < 3; ++k) {
            double d0 = mouseX - (double)(i + 60);
            double d1 = mouseY - (double)(j + 14 + offsetFromTop + buttonSize * k);
            if (d0 >= 0.0D && d1 >= 0.0D && d0 < 108.0D && d1 < buttonSize && this.menu.clickMenuButton(this.minecraft.player, k)) {
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, k);
                cir.setReturnValue(true);
            }
        }

        cir.setReturnValue(super.mouseClicked(mouseX, mouseY, p_98760_));
    }

    // змінені зміщення та розміри групи кнопок для вибору зачарування, щоб можна було помістити компонент з відображенням рівня досвіду гравця
    @Inject(method = "renderBg", at = @At("HEAD"), cancellable = true)
    protected void renderBg(GuiGraphics guiGraphics, float deltaTime, int mouseX, int mouseY, CallbackInfo ci) {
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i, j, 0, 0, this.imageWidth, this.imageHeight);
        this.renderBook(guiGraphics, i, j, deltaTime);
        EnchantmentNames.getInstance().initSeed(this.menu.getEnchantmentSeed());
        int k = this.menu.getGoldCount();

        int buttonSize = 16; // Config.INT_1.get(); // 16
        int offsetFromTop = 2; // Config.INT_2.get(); // 2

        for(int l = 0; l < 3; ++l) {
            int i1 = i + 60;
            int j1 = i1 + 20;
            int k1 = (this.menu).costs[l];
            if (k1 == 0) {
                guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1, j + 14 + offsetFromTop + buttonSize * l, 0, 185, 108, buttonSize);
            } else {
                String s = "" + k1;
                int l1 = 86 - this.font.width(s);
                FormattedText formattedtext = EnchantmentNames.getInstance().getRandomName(this.font, l1);
                int i2 = 6839882;
                if (((k < l + 1 || this.minecraft.player.experienceLevel < k1) && !this.minecraft.player.getAbilities().instabuild) || this.menu.enchantClue[l] == -1) { // Forge: render buttons as disabled when enchantable but enchantability not met on lower levels
                    guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1, j + 14 + offsetFromTop + buttonSize * l, 0, 185, 108, buttonSize);
                    guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1 + 1, j + 15 + offsetFromTop + buttonSize * l, 16 * l, 239, 16, 16);
                    guiGraphics.drawWordWrap(this.font, formattedtext, j1, j + 16 + offsetFromTop + buttonSize * l, l1, (i2 & 16711422) >> 1);
                    i2 = 4226832;
                } else {
                    int j2 = mouseX - (i + 60);
                    int k2 = mouseY - (j + 14 + offsetFromTop + buttonSize * l);
                    if (j2 >= 0 && k2 >= 0 && j2 < 108 && k2 < buttonSize) {
                        guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1, j + 14 + offsetFromTop + buttonSize * l, 0, 204, 108, buttonSize);
                        i2 = 16777088;
                    } else {
                        guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1, j + 14 + offsetFromTop + buttonSize * l, 0, 166, 108, buttonSize);
                    }

                    guiGraphics.blit(ENCHANTING_TABLE_LOCATION, i1 + 1, j + 15 + offsetFromTop + buttonSize * l, 16 * l, 223, 16, 16);
                    guiGraphics.drawWordWrap(this.font, formattedtext, j1, j + 16 + offsetFromTop + buttonSize * l, l1, i2);
                    i2 = 8453920;
                }

                guiGraphics.drawString(this.font, s, j1 + 86 - this.font.width(s), j + 16 + offsetFromTop + buttonSize * l + 2, i2);
            }
        }
        ci.cancel();
    }

    // зміни в розмірі кнопки, для правильного знаходження isHovering() кнопок
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float deltaTime, CallbackInfo ci) {
        deltaTime = this.minecraft.getFrameTime();
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, deltaTime);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        boolean flag = this.minecraft.player.getAbilities().instabuild;
        int i = this.menu.getGoldCount();

        int buttonSize = 16; // Config.INT_1.get(); // 16
        int offsetFromTop = 2; // Config.INT_2.get(); // 2

        for(int j = 0; j < 3; ++j) {
            int k = (this.menu).costs[j];
            Enchantment enchantment = Enchantment.byId((this.menu).enchantClue[j]);
            int l = (this.menu).levelClue[j];
            int i1 = j + 1;
            if (this.isHovering(60, 14 + offsetFromTop + buttonSize * j, 107, buttonSize - 1, mouseX, mouseY) && k > 0) {
                List<Component> list = Lists.newArrayList();
                list.add((Component.translatable("container.enchant.clue", enchantment == null ? "" : enchantment.getFullname(l))).withStyle(ChatFormatting.WHITE));
                if (enchantment == null) {
                    list.add(Component.literal(""));
                    list.add(Component.translatable("forge.container.enchant.limitedEnchantability").withStyle(ChatFormatting.RED));
                } else if (!flag) {
                    list.add(CommonComponents.EMPTY);
                    if (this.minecraft.player.experienceLevel < k) {
                        list.add(Component.translatable("container.enchant.level.requirement", (this.menu).costs[j]).withStyle(ChatFormatting.RED));
                    } else {
                        MutableComponent mutablecomponent;
                        if (i1 == 1) {
                            mutablecomponent = Component.translatable("container.enchant.lapis.one");
                        } else {
                            mutablecomponent = Component.translatable("container.enchant.lapis.many", i1);
                        }

                        list.add(mutablecomponent.withStyle(i >= i1 ? ChatFormatting.GRAY : ChatFormatting.RED));
                        MutableComponent mutablecomponent1;
                        if (i1 == 1) {
                            mutablecomponent1 = Component.translatable("container.enchant.level.one");
                        } else {
                            mutablecomponent1 = Component.translatable("container.enchant.level.many", i1);
                        }

                        list.add(mutablecomponent1.withStyle(ChatFormatting.GRAY));
                    }
                }

                guiGraphics.renderComponentTooltip(this.font, list, mouseX, mouseY);
                break;
            }
        }

        this.sw$experienceComponent.render(guiGraphics, mouseX, mouseY, deltaTime);
        ci.cancel();
    }

}
