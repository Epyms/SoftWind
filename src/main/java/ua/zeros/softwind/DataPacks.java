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
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

// Завантаження дата паку з id який буде застосовуватися поверх усіх інших, для перевизначення тегів і тому подібного
@SuppressWarnings("CodeBlock2Expr")
@Mod.EventBusSubscriber(modid = SoftWind.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataPacks {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            List<PackData> packs = new ArrayList<>();
            packs.add(new PackData("alpha_wind", false, false));

            if (Config.FORCE_APPLY_RESOURCE_PACKS.get()) {
                if (SoftwindPlugin.IS_AETHER_LOADED && Config.AETHER_INTEGRATION.get()) {
                    packs.add(new PackData("builtin/aether_125_art", false, true));
                    packs.add(new PackData("builtin/aether_b173_art", false, true));
                }
                packs.add(new PackData("softwind_global", true, true));
            }

            addAndEnablePacks(packs);
        });
    }

    @SubscribeEvent
    public static void registerBuiltinPack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            addPack("data_packs", "softwind_global", PackType.SERVER_DATA, Component.translatable("softwind.pack.global_pack"), Pack.Position.BOTTOM, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            });
        } else if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            addPack("asset_packs", "alpha_wind", PackType.CLIENT_RESOURCES, Component.translatable("softwind.pack.alpha_wind"), Pack.Position.TOP, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            }, false);
            addPack("asset_packs", "softwind_global", PackType.CLIENT_RESOURCES, Component.translatable("softwind.pack.global_pack"), Pack.Position.TOP, (pack) -> {
                event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
            }, false);
        }
    }

    private static void addPack(String root, String packId, PackType packType, Component packName, Pack.Position packPos, Consumer<Pack> consumer) {
        addPack(root, packId, packType, packName, packPos, consumer, true);
    }

    private static void addPack(String root, String packId, PackType packType, Component packName, Pack.Position packPos, Consumer<Pack> consumer, boolean apply) {
        // Отримання шляху до цього моду
        Path modFilePath = ModList.get().getModContainerById(SoftWind.MODID)
                .orElseThrow()
                .getModInfo()
                .getOwningFile()
                .getFile()
                .findResource("packs", root, packId);

        if (modFilePath != null) {

            // Створення постачальника ресурсів з папки
            PathPackResources packResources = new PathPackResources(
                    packId,
                    modFilePath,
                    false
            );

            // Створення паку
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

    private static void addAndEnablePacks(List<PackData> packData) {
        Minecraft mc = Minecraft.getInstance();
        PackRepository repository = mc.getResourcePackRepository();
        repository.reload();

        Set<String> paksIds = packData.stream().filter(PackData::active).map(PackData::id).collect(Collectors.toSet());
        List<String> activePacks = new ArrayList<>(repository.getSelectedIds());
        List<String> newActivePacks = new ArrayList<>();
        boolean changed = false;

        // Очищення від моїх ресурсів паків
        for (String activeId : activePacks) {
            if (!paksIds.contains(activeId)) newActivePacks.add(activeId);
        }

        for (PackData packId : packData) {
            String targetPackId = repository.getAvailableIds().stream()
                    .filter(id -> id.contains(packId.id))
                    .findFirst()
                    .orElse(null);

            if (targetPackId != null && packId.active) {
                newActivePacks.add(targetPackId);
                if (packId.locked) lockPack(repository, targetPackId, true);

                changed = true;
            }
        }

        if (changed) {
            repository.setSelected(newActivePacks);
            mc.options.resourcePacks = newActivePacks;
            mc.options.save();
        }
    }

    // Блокує пакет ресурсів від вимкнення користувачем
    public static void lockPack(PackRepository repository, String packId, boolean lock) {
        Pack pack = repository.getPack(packId);
        if (pack instanceof LockablePack lockablePack) {
            lockablePack.sw$lock(lock);
        }
    }

    private record PackData(String id, boolean locked, boolean active) {}
}
