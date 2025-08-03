package ua.zeros.softwind.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.client.render.DebugOverlayRenderer;
import ua.zeros.softwind.client.render.ModOverlayRenderer;
import ua.zeros.softwind.client.render.WorldRenderer;
import ua.zeros.softwind.client.screen.DevScreen;
import ua.zeros.softwind.entity.ModBlockEntityType;
import ua.zeros.softwind.entity.ModLayerDefinitions;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.network.ModNetwork;

@SuppressWarnings("unused")
@Mod.EventBusSubscriber(Dist.CLIENT)
public class ClientEvents {

    public static void init(FMLClientSetupEvent event) {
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

    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        ModLayerDefinitions.createRoots(event);
    }

    // Реєструє рендер для BlockEntity
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ModBlockEntityType.registerEntityRenderers();
    }

    // Реєструє фарбування текстури tint блока
    public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, world, pos, tintIndex) -> 14731036, ModBlocks.ATTACHED_TRUE_MELON_STEM.get());
        event.register((state, world, pos, tintIndex) ->{
            int i = state.getValue(StemBlock.AGE);
            int j = i * 32;
            int k = 255 - i * 8;
            int l = i * 4;
            return j << 16 | k << 8 | l;
        }, ModBlocks.TRUE_MELON_STEM.get());

        event.register((state, world, pos, tintIndex) ->{
            //noinspection CodeBlock2Expr
            return world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor();
        }, ModBlocks.WILLOW_LEAVES.get(), ModBlocks.WILLOW_VINE.get());
    }

    // Реєструє предмети які фарбуються
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((itemStack, i) -> i > 0 ? -1 : ((DyeableLeatherItem)itemStack.getItem()).getColor(itemStack), ModItems.WOOLF_ARMOR_LEATHER.get());
        event.register((itemStack, i) -> {
            BlockState blockstate = ((BlockItem)itemStack.getItem()).getBlock().defaultBlockState();
            return event.getBlockColors().getColor(blockstate, null, null, i);
        }, ModItems.WILLOW_LEAVES.get(), ModItems.WILLOW_VINE.get());
    }

    @SubscribeEvent
    public static void onFogRender(ViewportEvent.RenderFog event) {
        // Керування густиною туману з DevMenu
        RenderSystem.setShaderFogStart(Config.FOG_START.get().floatValue());
        RenderSystem.setShaderFogEnd(Config.FOG_END.get().floatValue());
    }

    @SubscribeEvent
    public static void onInputKey(InputEvent.Key event) {
        boolean notHaveOpenedScreen = Minecraft.getInstance().screen == null;
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_J && notHaveOpenedScreen) {
            Minecraft.getInstance().setScreen(new DevScreen());
        }

        // спавн селянина фермера
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_1 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FARMER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_2 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FISHERMAN);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_3 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.SHEPHERD);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_4 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FLETCHER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_5 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.LIBRARIAN);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_6 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.CARTOGRAPHER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_7 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.CLERIC);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_8 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.ARMORER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_9 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.WEAPONSMITH);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_0 && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.TOOLSMITH);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_MINUS && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.BUTCHER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_EQUAL && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.LEATHERWORKER);
        }
        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_BACKSPACE && notHaveOpenedScreen) {
            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.MASON);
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
        ModOverlayRenderer.render(event);
        DebugOverlayRenderer.render(event);
    }
}
