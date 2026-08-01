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
                if (SoftwindPlugin.IS_AETHER_LOADED) enableExistingAetherPack();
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
            if (!Config.FORCE_APPLY_RESOURCE_PACKS.get()) return;
            addPack("asset_packs", "softwind_global", PackType.CLIENT_RESOURCES, Component.translatable("softwind.pack.global_pack"), Pack.Position.TOP, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            });
        }
    }

    private static void addPack(String root, String packId, PackType packType, Component packName, Pack.Position packPos, Consumer<Pack> consumer) {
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
                    packId, // ID нашого паку (буде останнім по алфавіту!)
                    modFilePath,
                    false
            );

            // Створюємо сам пак
            Pack pack = Pack.readMetaAndCreate(
                    packId,
                    packName,
                    true,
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

    private static void enableExistingAetherPack() {
        Minecraft mc = Minecraft.getInstance();
        PackRepository repository = mc.getResourcePackRepository();

        // Оновлюємо список паків, щоб переконатися, що Aether вже зареєстрував свій
        repository.reload();

        // ID, під яким Aether зазвичай реєструє свій класичний пак у системі:
        // Це може бути "aether:classic_b173", "builtin/aether_classic_b173" або "classic_b173"
        String targetPackId = repository.getAvailableIds().stream()
                .filter(id -> id.contains("aether_b173_art"))
                .findFirst()
                .orElse(null);

        if (targetPackId != null) {
            List<String> selectedPacks = new ArrayList<>(repository.getSelectedIds());

            // 1. Додаємо пак Aether, якщо його ще немає
            if (!selectedPacks.contains(targetPackId)) {
                selectedPacks.add(targetPackId);
            }

            // 2. Шукаємо ID твого глобального паку (Softwind Global)
            String myGlobalPackId = selectedPacks.stream()
                    .filter(id -> id.contains("softwind_global"))
                    .findFirst()
                    .orElse(null);

            // 3. Якщо твій пак активний — переміщуємо його в КІНЕЦЬ списку (найвищий пріоритет)
            if (myGlobalPackId != null) {
                selectedPacks.remove(myGlobalPackId); // Видаляємо з поточної позиції
                selectedPacks.add(myGlobalPackId);    // Додаємо в самий кінець!
            }

            // Застосовуємо новий порядок
            repository.setSelected(selectedPacks);

            // Зберігаємо налаштування
            mc.options.resourcePacks = selectedPacks;
            mc.options.save();

            System.out.println("[SoftWind] Пріоритети виставлено: Aether знизу, Softwind Global зверху!");
        } else {
            System.err.println("[SoftWind] Не вдалося знайти існуючий ID паку Aether серед доступних: " + repository.getAvailableIds());
        }
    }
}
