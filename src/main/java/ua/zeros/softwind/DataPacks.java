package ua.zeros.softwind;

import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

import java.nio.file.Path;
import java.util.function.Consumer;

// Завантаження дата паку з id який буде застосовуватися поверх усіх інших, для перевизначення тегів і тому подібного
@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataPacks {
    @SubscribeEvent
    public static void registerBuiltinPack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {

//            // Отримуємо шлях до нашого моду (працює і в IDE, і в зібраному .jar)
//            Path modFilePath = ModList.get().getModContainerById(SoftWind.MODID)
//                    .orElseThrow()
//                    .getModInfo()
//                    .getOwningFile()
//                    .getFile()
//                    .findResource("packs", "zzzz_softwind_global");
//
//            if (modFilePath != null) {
//
//                // Створюємо постачальника ресурсів з папки
//                PathPackResources packResources = new PathPackResources(
//                        "zzzz_softwind_global", // ID нашого паку (буде останнім по алфавіту!)
//                        modFilePath,
//                        false
//                );
//
//                // Створюємо сам пак
//                Pack pack = Pack.readMetaAndCreate(
//                        "zzzz_softwind_global",
//                        Component.literal("Softwind Late Overrides Pack"),
//                        true,
//                        (id) -> packResources,
//                        PackType.SERVER_DATA,
//                        Pack.Position.BOTTOM, // Ставимо в кінець списку (BOTTOM у термінах ванілі — це найвищий пріоритет накладання)
//                        PackSource.BUILT_IN
//                );
//
//                if (pack != null) {
//                    event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
//                }
//            }

            addPack("data_packs", "softwind_global", PackType.SERVER_DATA, "Softwind Global DataPack", Pack.Position.BOTTOM, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            });
        } else if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            addPack("asset_packs", "softwind_global", PackType.CLIENT_RESOURCES, "Softwind Global Pack", Pack.Position.TOP, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            });
        }
    }

    private static void addPack(String root, String packId, PackType packType, String description, Pack.Position packPos, Consumer<Pack> consumer) {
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
                    Component.literal(description),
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
}
