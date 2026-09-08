package ua.zeros.softwind.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.lwjgl.glfw.GLFW;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.client.particle.*;
import ua.zeros.softwind.client.particle.geyser.*;
import ua.zeros.softwind.client.render.DebugOverlayRenderer;
import ua.zeros.softwind.client.render.ModOverlayRenderer;
import ua.zeros.softwind.client.render.WorldRenderer;
import ua.zeros.softwind.client.screen.DevScreen;
import ua.zeros.softwind.client.screen.ModMenuScreens;
import ua.zeros.softwind.entity.SwBlockEntityType;
import ua.zeros.softwind.entity.ModEntityType;
import ua.zeros.softwind.entity.SwLayerDefinitions;
import ua.zeros.softwind.interfaces.ISpyglassZoomPlayer;
import ua.zeros.softwind.item.BackpackItem;
import ua.zeros.softwind.item.ModItems;
import ua.zeros.softwind.server.network.ModNetwork;

import java.awt.*;


@SuppressWarnings("unused")
@Mod.EventBusSubscriber(Dist.CLIENT)
public class ClientEvents {

    public static void init(FMLClientSetupEvent event) {
        ScreenshotToClipboard.init();
        ModMenuScreens.register();

        /// Встановлює назву для вікна
        Minecraft.getInstance().getWindow().setTitle("SoftWind " + SoftWind.MOD_VERSION);

        /// ItemProperties  ////////////////////////////////////////////////////////////////////////////////////////////
        ItemProperties.register(Items.FISHING_ROD, ResourceLocation.withDefaultNamespace("bite"), (stack, world, entity, seed) -> {
            CompoundTag nbt = stack.getTag();
            if (nbt != null) {
                if (nbt.getBoolean("bite")) {
                    return 1.0F;
                }
            }
            return 0.0F;
        });

        ItemProperties.register(Items.CROSSBOW, ResourceLocation.withDefaultNamespace("torch_ammo"), (stack, world, entity, seed) -> {
            CompoundTag nbt = stack.getTag();
            if (nbt != null) {
                if (nbt.getBoolean("torch_ammo")) {
                    return 1.0F;
                }
            }
            return 0.0F;
        });

        ItemProperties.register(ModItems.CAGE_BOX.get(), ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "packed"), (stack, world, entity, seed) -> {
            CompoundTag nbt = stack.getTag();
            return nbt != null && !nbt.getCompound("BlockEntityTag").getCompound("entityData").isEmpty() ? 1 : 0;
        });
    }

    @SubscribeEvent
    public static void onScreenshot(ScreenshotEvent event) {
        ScreenshotToClipboard.copyImage(event.getImage());
    }

    public static void onParticleProviderRegister(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(SwParticleType.NETHER_PORTAL.get(), NetherPortalParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.SLIME_JUMP.get(), SlimeJumpParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.FAN_WIND.get(), FanWindParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.DANDELION_SEED.get(), DandelionSeedParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.PALE_LEAVES.get(), LeavesParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.SOAP_BUBBLE.get(), SoapBubbleParticle.Provider::new);

        event.registerSpriteSet(SwParticleType.SULFUR_BUBBLES.get(), SulfurBubbleParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.NOXIOUS_GAS.get(), NoxiousGasParticle.Provider::new);
        event.registerSpecial(SwParticleType.NOXIOUS_GAS_CLOUD.get(), new NoxiousGasCloudParticle.Provider());
        event.registerSpecial(SwParticleType.GEYSER.get(), new GeyserEruptionParticle.Provider());
        event.registerSpriteSet(SwParticleType.GEYSER_BASE.get(), GeyserBaseParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.GEYSER_POOF.get(), GeyserBaseParticle.Provider::new);
        event.registerSpriteSet(SwParticleType.GEYSER_PLUME.get(), GeyserPlumeParticle.Provider::new);
    }

    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        SwLayerDefinitions.createRoots(event);
    }

    // Реєструє рендер для BlockEntity
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        SwBlockEntityType.registerEntityRenderers();
        ModEntityType.registerEntityRenderers();
    }

    // Реєструє фарбування текстури tint блока
    public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, world, pos, tintIndex) -> 14731036, SwBlocks.ATTACHED_TRUE_MELON_STEM.get());
        event.register((state, world, pos, tintIndex) ->{
            int i = state.getValue(StemBlock.AGE);
            int j = i * 32;
            int k = 255 - i * 8;
            int l = i * 4;
            return j << 16 | k << 8 | l;
        }, SwBlocks.TRUE_MELON_STEM.get());

        event.register((state, world, pos, tintIndex) ->{
            //noinspection CodeBlock2Expr
            return world != null && pos != null ? BiomeColors.getAverageFoliageColor(world, pos) : FoliageColor.getDefaultColor();
        }, SwBlocks.PALM_LEAVES.get(), SwBlocks.FLOWERING_OAK_LEAVES.get(), SwBlocks.WILLOW_LEAVES.get(), SwBlocks.WILLOW_VINE.get(), SwBlocks.LEAF_LITTER.get(), SwBlocks.FALLING_LEAVES.get(), SwBlocks.WATER_GRASS.get());
    }

    // Реєструє предмети які фарбуються
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((itemStack, i) -> i > 0 ? -1 : ((DyeableLeatherItem)itemStack.getItem()).getColor(itemStack), ModItems.WOOLF_ARMOR_LEATHER.get());
        event.register((itemStack, i) -> i > 0 ? -1 : ((DyeableLeatherItem)itemStack.getItem()).getColor(itemStack), ModItems.GRIZZLY_BACKPACK.get());
        event.register((itemStack, i) -> {
            BlockState blockstate = ((BlockItem)itemStack.getItem()).getBlock().defaultBlockState();
            return event.getBlockColors().getColor(blockstate, null, null, i);
        }, ModItems.PALM_LEAVES.get(), ModItems.FLOWERING_OAK_LEAVES.get(), ModItems.WILLOW_LEAVES.get(), ModItems.WILLOW_VINE.get(), ModItems.FALLING_LEAVES.get());

        event.register((itemStack, tintIndex) -> {
            if (tintIndex == 1) {
                CompoundTag compoundtag = itemStack.getTag();
                if (compoundtag != null && compoundtag.contains("torch_color")) {
                    return compoundtag.getInt("torch_color");
                }
            }
            return -1;
        }, Items.CROSSBOW);
    }

//    @SubscribeEvent
//    public static void onFogRender(ViewportEvent.RenderFog event) {
//        System.out.println("onFogRenderonFogRenderonFogRenderonFogRenderonFogRenderonFogRenderonFogRender");
//        int renderDistance = Minecraft.getInstance().options.renderDistance().get();
//        RenderSystem.setShaderFogStart(0 + Config.FOG_START.get().floatValue());
//        RenderSystem.setShaderFogEnd(16 * renderDistance + Config.FOG_END.get().floatValue());
//    }

    @SubscribeEvent
    public static void onRenderTooltipEvent(RenderTooltipEvent.Color event) {
        event.setBackground(-1073741824);
        event.setBorderStart(Color.DARK_GRAY.getRGB());
        event.setBorderEnd(-1073741824);
    }

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(SwKeyMapping.OPEN_BACKPACK);
        event.register(SwKeyMapping.RENDER_DISTANCE);
        event.register(SwKeyMapping.SHOW_ITEM_DESCRIPTION);
    }

//    @SubscribeEvent
//    public static void onScreenOpen(ScreenEvent.Opening event) {
//        System.out.println("SCREEN: " + event.getScreen().getClass().getSimpleName());
//    }

    @SubscribeEvent
    public static void onInputKScroll(InputEvent.MouseScrollingEvent event) {
        Player player = Minecraft.getInstance().player;
        if (player instanceof ISpyglassZoomPlayer spyglassZoomPlayer) {
            if (Minecraft.getInstance().options.getCameraType().isFirstPerson() && player.isScoping()) {
                spyglassZoomPlayer.sw$onMouseScrolled(event.getScrollDelta() / 40);
                event.setCanceled(true); // щоб не перемикалися слоти в хотбарі
            }
        }
    }

    @SubscribeEvent
    public static void onInputKey(InputEvent.Key event) {
        boolean notHaveOpenedScreen = Minecraft.getInstance().screen == null;
        if (SoftWind.DEV_BUILD && event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_J && notHaveOpenedScreen) {
            Minecraft.getInstance().setScreen(new DevScreen());
        }

//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_PAGE_DOWN && notHaveOpenedScreen) {
////            Config.LENS_MODE.set(!Config.LENS_MODE.get());
//            Level level = Minecraft.getInstance().level;
//            if (level != null && level.isClientSide && Minecraft.getInstance().screen == null) {
//                Minecraft.getInstance().setScreen(new EnderLensScreen(Minecraft.getInstance(), Minecraft.getInstance().player.getOnPos()));
//            }
//
//            Minecraft.getInstance().execute(() -> {
//                Minecraft client = Minecraft.getInstance();
//                if (client.level != null) {
//                    client.levelRenderer.allChanged();
//                }
//            });
//        }

        // спавн селянина фермера
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_1 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FARMER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_2 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FISHERMAN);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_3 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.SHEPHERD);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_4 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.FLETCHER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_5 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.LIBRARIAN);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_6 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.CARTOGRAPHER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_7 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.CLERIC);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_8 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.ARMORER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_9 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.WEAPONSMITH);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_0 && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.TOOLSMITH);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_MINUS && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.BUTCHER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_EQUAL && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.LEATHERWORKER);
//        }
//        if (event.getAction() == GLFW.GLFW_PRESS && event.getKey() == GLFW.GLFW_KEY_BACKSPACE && notHaveOpenedScreen) {
//            ModNetwork.sendSpawnVillagerPacket(VillagerProfession.MASON);
//        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        while (SwKeyMapping.OPEN_BACKPACK.consumeClick()) {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                ModNetwork.sendOpenBackpackPacket();
                BackpackItem.tryLockBackpackSlot(Minecraft.getInstance().player);
            }
        }

        while (SwKeyMapping.RENDER_DISTANCE.consumeClick()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null) return;
            int currentDistance = minecraft.options.renderDistance().get();
            int newDistance = 2;

            if (currentDistance < 32) {
                for (int i = 0; i < 10; i++) {
                    if (newDistance <= currentDistance) {
                        newDistance *= 2;
                    } else {
                        break;
                    }
                }
            }

            if (newDistance > 32) newDistance = 2;
            minecraft.options.renderDistance().set(newDistance);
            minecraft.options.save();

            minecraft.execute(() -> {
                if (minecraft.level != null) {
                    minecraft.levelRenderer.allChanged();
                }
            });
        }
    }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if ( ModOverlayRenderer.getInstance() != null) ModOverlayRenderer.getInstance().tick();
    }

    @SubscribeEvent
    public static void onLoadLevel(LevelEvent.Load event) {
        if (!event.getLevel().isClientSide()) return;
        new WorldRenderer(Minecraft.getInstance());
        new ModOverlayRenderer(Minecraft.getInstance());
    }

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        WorldRenderer.getInstance().render(event);
    }

    @SubscribeEvent
    public static void onRenderGameOverlay(RenderGuiEvent.Pre event) {
        ModOverlayRenderer.getInstance().render(event);
        DebugOverlayRenderer.render(event);
    }
}
