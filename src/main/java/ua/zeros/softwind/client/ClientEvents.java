package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;
import ua.zeros.softwind.client.render.DebugOverlayRenderer;
import ua.zeros.softwind.client.screen.DevScreen;

@SuppressWarnings("unused")
@Mod.EventBusSubscriber(Dist.CLIENT)
public class ClientEvents {

    public static void init(FMLClientSetupEvent event) {
        System.out.println("initinitinitinitinitinitinitinitinitinitinit");
        ItemProperties.register(Items.FISHING_ROD, ResourceLocation.withDefaultNamespace("bite"), (stack, world, entity, seed) -> {
            CompoundTag nbt = stack.getTag();
            if (nbt != null) {
                if (nbt.getBoolean("bite")) {
                    return 1.0F;
                }
            }
            return 0.0F;
        });

    }

    @SubscribeEvent
    public static void onInputKey(InputEvent.Key event) {
        boolean notHaveOpenedScreen = Minecraft.getInstance().screen == null;
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_J && notHaveOpenedScreen) {
            Minecraft.getInstance().setScreen(new DevScreen());
        }
    }

    @SubscribeEvent
    public static void onLoadLevel(LevelEvent.Load event) {
        if (!event.getLevel().isClientSide()) return;
        new WorldRenderer(Minecraft.getInstance());
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        WorldRenderer.getInstance().render(event);
    }

    @SubscribeEvent
    public static void onRenderGameOverlay(RenderGuiEvent.Post event) {
        DebugOverlayRenderer.render(event);
    }
}
