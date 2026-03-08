package ua.zeros.softwind.client;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import ua.zeros.softwind.client.render.ModOverlayRenderer;

@SuppressWarnings({"unused"})
public class Client {

    private ModOverlayRenderer modOverlayRenderer;


    public static boolean EMBEDDIUM_LOADED = ModList.get().isLoaded("embeddium");
    //public static boolean COSY_CRITTERS_LOADED = ModList.get().isLoaded("cosycritters"); // Мод на 2D пташок та павучків https://www.curseforge.com/minecraft/mc-mods/cosy-critters-creepy-crawlies
    //public static boolean FOG_MOD_LOADED = ModList.get().isLoaded("fog"); // Мод на туман https://modrinth.com/mod/fog

    public static void onCreateClient(IEventBus modEventBus, IEventBus forgeEventBus) {
        modEventBus.addListener(ClientEvents::init);
        modEventBus.addListener(ClientEvents::onBlockColors);
        modEventBus.addListener(ClientEvents::onRegisterItemColors);
        modEventBus.addListener(ClientEvents::onRegisterRenderers);
        modEventBus.addListener(ClientEvents::onRegisterLayers);
        modEventBus.addListener(ClientEvents::onParticleProviderRegister);
        modEventBus.addListener(ClientEvents::onRegisterKeys);
        //ModResourceManager.Initialize();
    }
}
