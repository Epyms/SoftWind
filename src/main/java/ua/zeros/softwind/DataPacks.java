package ua.zeros.softwind;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import ua.zeros.softwind.interfaces.LockablePack;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

// Завантаження дата паку з id який буде застосовуватися поверх усіх інших, для перевизначення тегів і тому подібного
@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataPacks {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            if (Config.FORCE_APPLY_RESOURCE_PACKS.get()) {
                if (SoftwindPlugin.IS_AETHER_LOADED) enablePack("aether_b173_art");
                enablePack("softwind_global", true);
            }
        });
    }

    @SubscribeEvent
    public static void registerBuiltinPack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            addPack("data_packs", "softwind_global", PackType.SERVER_DATA, Component.translatable("softwind.pack.global_pack"), Pack.Position.BOTTOM, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            });
        } else if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            addPack("asset_packs", "softwind_global", PackType.CLIENT_RESOURCES, Component.translatable("softwind.pack.global_pack"), Pack.Position.TOP, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            }, false);
        }
    }

    private static void addPack(String root, String packId, PackType packType, Component packName, Pack.Position packPos, Consumer<Pack> consumer) {
        addPack(root, packId, packType, packName, packPos, consumer, true);
    }

    private static void addPack(String root, String packId, PackType packType, Component packName, Pack.Position packPos, Consumer<Pack> consumer, boolean apply) {
        // Отримуємо шлях до нашого моду (працює і в IDE, і в зібраному .jar)
        Path modFilePath = ModList.get().getModContainerById(SoftWind.MODID)
                .orElseThrow()
                .getModInfo()
                .getOwningFile()
                .getFile()
                .findResource("packs", root, packId);

        if (modFilePath != null) {

            // Створюємо постачальника ресурсів з папки
            PathPackResources packResources = new PathPackResources(
                    packId,
                    modFilePath,
                    false
            );

            // Створюємо сам пак
            Pack pack = Pack.readMetaAndCreate(
                    packId,
                    packName,
                    apply, // можливість вимикати пакет ресурсів, та він не застосовується автоматично, а знаходить у лівій колонці якщо значення false
                    (id) -> packResources,
                    packType,
                    packPos, // Ставимо в кінець списку (BOTTOM у термінах ванілі — це найвищий пріоритет накладання)
                    PackSource.BUILT_IN
            );

            if (pack != null) {
                consumer.accept(pack);
            }
        }
    }

    private static void enablePack(String packId) {
        enablePack(packId, false);
    }

    private static void enablePack(String packId, boolean locked) {
        Minecraft mc = Minecraft.getInstance();
        PackRepository repository = mc.getResourcePackRepository();
        repository.reload();

        String targetPackId = repository.getAvailableIds().stream()
                .filter(id -> id.contains(packId))
                .findFirst()
                .orElse(null);

        if (targetPackId != null) {
            List<String> activePacks = new ArrayList<>(repository.getSelectedIds());

            // 1. Додаємо пак Aether, якщо його ще немає
            if (!activePacks.contains(targetPackId)) {
                activePacks.add(targetPackId);
                if (locked) lockPack(repository, targetPackId, locked);
            }

            // Застосовуємо новий порядок
            repository.setSelected(activePacks);

            // Зберігаємо налаштування
            mc.options.resourcePacks = activePacks;
            mc.options.save();
        } else {
            System.err.println("[SoftWind] Не вдалося знайти існуючий ID паку серед доступних: " + repository.getAvailableIds());
        }
    }

    // Блокує пакет ресурсів від вимкнення користувачем
    public static void lockPack(PackRepository repository, String packId, boolean lock) {
        Pack pack = repository.getPack(packId);
        if (pack instanceof LockablePack lockablePack) {
            lockablePack.sw$lock(lock);
        }
    }
}
