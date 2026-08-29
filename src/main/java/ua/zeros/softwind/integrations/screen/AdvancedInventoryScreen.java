package ua.zeros.softwind.integrations.screen;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.client.screen.ExperienceComponent;

import javax.annotation.Nullable;

/// Екран з AdvancedInventoryMenu де є додаткові слоти з Aether моду
@SuppressWarnings({"DataFlowIssue", "deprecation"})
public class AdvancedInventoryScreen extends EffectRenderingInventoryScreen<AdvancedInventoryMenu> {
    public static final ResourceLocation ADVANCED_INVENTORY_LOCATION = ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "textures/gui/container/advanced_inventory.png");

    private float xMouse;
    private float yMouse;
    private boolean buttonClicked;

    private final ExperienceComponent experienceComponent = new ExperienceComponent();

    public AdvancedInventoryScreen(AdvancedInventoryMenu menu, Player player) {
//        super(new InventoryMenu(player.getInventory(), player.inventoryMenu.active, player), player.getInventory(), Component.translatable("container.crafting"));
//        super(new AdvancedInventoryMenu(player.getInventory(), 0, true, player), player.getInventory(), Component.translatable("container.crafting"));
        super(menu, player.getInventory(), Component.translatable("container.crafting"));
        this.titleLabelX = 97;
        this.titleLabelY += 1;
    }

    public void containerTick() {
        if (this.minecraft.gameMode.hasInfiniteItems()) {
            this.minecraft.setScreen(new CreativeModeInventoryScreen(this.minecraft.player, this.minecraft.player.connection.enabledFeatures(), this.minecraft.options.operatorItemsTab().get()));
        }
    }

    protected void init() {
        if (this.minecraft.gameMode.hasInfiniteItems()) {
            this.minecraft.setScreen(new CreativeModeInventoryScreen(this.minecraft.player, this.minecraft.player.connection.enabledFeatures(), this.minecraft.options.operatorItemsTab().get()));
        } else {
            super.init();
            this.experienceComponent.init(this.leftPos + 169, this.topPos + 72, this.minecraft);
        }
    }

    protected void renderLabels(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, 4210752, false);
    }

    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float deltaTime) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, deltaTime);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        this.xMouse = (float) mouseX;
        this.yMouse = (float) mouseY;

        this.experienceComponent.render(guiGraphics, mouseX, mouseY, deltaTime);
    }

    protected void renderBg(GuiGraphics guiGraphics, float p_281299_, int p_283481_, int p_281831_) {
        int i = this.leftPos;
        int j = this.topPos;
        guiGraphics.blit(ADVANCED_INVENTORY_LOCATION, i, j, 0, 0, this.imageWidth, this.imageHeight);
        renderEntityInInventoryFollowsMouse(guiGraphics, i + 51, j + 75, 30, (float)(i + 51) - this.xMouse, (float)(j + 75 - 50) - this.yMouse, this.minecraft.player);
    }

    public static void renderEntityInInventoryFollowsMouse(GuiGraphics guiGraphics, int p_275688_, int p_275245_, int p_275535_, float p_275604_, float p_275546_, LivingEntity p_275689_) {
        float f = (float)Math.atan(p_275604_ / 40.0F);
        float f1 = (float)Math.atan(p_275546_ / 40.0F);
        // Forge: Allow passing in direct angle components instead of mouse position
        renderEntityInInventoryFollowsAngle(guiGraphics, p_275688_, p_275245_, p_275535_, f, f1, p_275689_);
    }

    public static void renderEntityInInventoryFollowsAngle(GuiGraphics guiGraphics, int p_275688_, int p_275245_, int p_275535_, float angleXComponent, float angleYComponent, LivingEntity p_275689_) {
        Quaternionf quaternionf = (new Quaternionf()).rotateZ((float)Math.PI);
        Quaternionf quaternionf1 = (new Quaternionf()).rotateX(angleYComponent * 20.0F * ((float)Math.PI / 180F));
        quaternionf.mul(quaternionf1);
        float f2 = p_275689_.yBodyRot;
        float f3 = p_275689_.getYRot();
        float f4 = p_275689_.getXRot();
        float f5 = p_275689_.yHeadRotO;
        float f6 = p_275689_.yHeadRot;
        p_275689_.yBodyRot = 180.0F + angleXComponent * 20.0F;
        p_275689_.setYRot(180.0F + angleXComponent * 40.0F);
        p_275689_.setXRot(-angleYComponent * 20.0F);
        p_275689_.yHeadRot = p_275689_.getYRot();
        p_275689_.yHeadRotO = p_275689_.getYRot();
        renderEntityInInventory(guiGraphics, p_275688_, p_275245_, p_275535_, quaternionf, quaternionf1, p_275689_);
        p_275689_.yBodyRot = f2;
        p_275689_.setYRot(f3);
        p_275689_.setXRot(f4);
        p_275689_.yHeadRotO = f5;
        p_275689_.yHeadRot = f6;
    }

    public static void renderEntityInInventory(GuiGraphics guiGraphics, int p_283622_, int p_283401_, int p_281360_, Quaternionf p_281880_, @Nullable Quaternionf p_282882_, LivingEntity p_282466_) {
        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(p_283622_, p_283401_, 50.0D);
        guiGraphics.pose().mulPoseMatrix((new Matrix4f()).scaling((float)p_281360_, (float)p_281360_, (float)(-p_281360_)));
        guiGraphics.pose().mulPose(p_281880_);
        Lighting.setupForEntityInInventory();
        EntityRenderDispatcher entityrenderdispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        if (p_282882_ != null) {
            p_282882_.conjugate();
            entityrenderdispatcher.overrideCameraOrientation(p_282882_);
        }

        entityrenderdispatcher.setRenderShadow(false);
        RenderSystem.runAsFancy(() -> entityrenderdispatcher.render(p_282466_, 0.0D, 0.0D, 0.0D, 0.0F, 1.0F, guiGraphics.pose(), guiGraphics.bufferSource(), 15728880));
        guiGraphics.flush();
        entityrenderdispatcher.setRenderShadow(true);
        guiGraphics.pose().popPose();
        Lighting.setupFor3DItems();
    }

    // TODO додати кнопку перемикання видимості у слоті CurioAPI? або не додавати, бо приховування відображення броні не типове для minecraft
//    private void updateRenderButtons() {
//        ScreenAccessor screenAccessor = (ScreenAccessor) this;
//        screenAccessor.aether$getNarratables().removeIf(widget -> widget instanceof RenderButton);
//        this.children().removeIf(widget -> widget instanceof RenderButton);
//        this.renderables.removeIf(widget -> widget instanceof RenderButton);
//        for (Slot inventorySlot : this.getMenu().slots) {
//            if (inventorySlot instanceof CurioSlot curioSlot && !(inventorySlot instanceof CosmeticCurioSlot)) {
//                this.addRenderableWidget(new RenderButton(curioSlot, this.getGuiLeft() + inventorySlot.x + 11, this.getGuiTop() + inventorySlot.y - 3, 8, 8, 75, 0, 8, CURIO_INVENTORY,
//                        (button) -> NetworkHandler.INSTANCE.send(PacketDistributor.SERVER.noArg(), new CPacketToggleRender(curioSlot.getIdentifier(), inventorySlot.getSlotIndex()))) {
//                    @Override
//                    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
//                        this.setX(AccessoriesScreen.this.getGuiLeft() + inventorySlot.x + 11);
//                        this.setY(AccessoriesScreen.this.getGuiTop() + inventorySlot.y - 3);
//                    }
//                });
//            }
//        }
//    }

    public boolean mouseReleased(double p_98893_, double p_98894_, int p_98895_) {
        if (this.buttonClicked) {
            this.buttonClicked = false;
            return true;
        } else {
            return super.mouseReleased(p_98893_, p_98894_, p_98895_);
        }
    }

    protected void slotClicked(@NotNull Slot slot, int x, int y, @NotNull ClickType clickType) {
        super.slotClicked(slot, x, y, clickType);
    }
}
