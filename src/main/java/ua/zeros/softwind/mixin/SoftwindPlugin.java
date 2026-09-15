package ua.zeros.softwind.mixin;

import com.electronwill.nightconfig.core.file.FileConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import ua.zeros.softwind.SoftWind;

import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class SoftwindPlugin implements IMixinConfigPlugin {
    public static int MODIFIED_SCREENS_TEXT_HEIGHT_OFFSET = 30;

    public static boolean IS_EMBEDDIUM_LOADED;
    public static boolean IS_AETHER_LOADED;

    // усі валідні хеші
    private final Set<String> validHashes = new HashSet<>();

    // усі валідні хеші для застосування, після застосування з нього видаляється цей mixin
    public static final Set<String> LOADED_CORE_MIXINS = new HashSet<>();

    @Override
    public void onLoad(String mixinPackage) {
        // Перевіряємо, чи є Embeddium у списку завантажених модів
        // ID моду embeddium зазвичай "embeddium"
        IS_EMBEDDIUM_LOADED = LoadingModList.get().getModFileById("embeddium") != null;
        IS_AETHER_LOADED = LoadingModList.get().getModFileById("aether") != null;

        // Завантажуємо всі обов'язкові хеші у наш список очікування
        for (MixinHashesTest.Mixins coreHash : MixinHashesTest.Mixins.values()) {
            this.validHashes.add(coreHash.getHex());
        }
        if (FMLEnvironment.dist == Dist.CLIENT) {
            for (MixinHashesTest.Client coreHash : MixinHashesTest.Client.values()) {
                this.validHashes.add(coreHash.getHex());
            }
        }
        LOADED_CORE_MIXINS.addAll(this.validHashes);
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        // перевірка, чи mixin знаходиться в пакеті embeddium
        if (mixinClassName.contains("embeddium")) return IS_EMBEDDIUM_LOADED;
        if (mixinClassName.contains("aether")) return IS_AETHER_LOADED && AETHER_INTEGRATION;
        if (mixinClassName.contains("minecraft.combat")) return CAN_BLOCK_WITH_SWORD;

        // перевірка ядра моду, якщо є зайві файли mixin які я забув видалити буде помилка при завантаженні моду
        if (mixinClassName.startsWith("ua.zeros.softwind.mixin.minecraft")) {
            String incomingHex = getHexFromName(mixinClassName);

            if (LOADED_CORE_MIXINS.contains(incomingHex)) {
                LOADED_CORE_MIXINS.remove(incomingHex);
            } else {
                // метод shouldApplyMixin може викликатися двічі, тому перевірити додатково у validHashes
                if (!this.validHashes.contains(incomingHex)) {
                    throw new RuntimeException("[SoftWind] An unknown mixin has been detected: " + mixinClassName);
                }
            }
        }

        return true;
    }

    private String getHexFromName(String className) {
        StringBuilder hexBuilder = new StringBuilder();
        for (byte b : className.getBytes(java.nio.charset.StandardCharsets.UTF_8)) {
            hexBuilder.append(String.format("%02x", b));
        }
        return hexBuilder.toString();
    }

    // Решту методів інтерфейсу залишаємо пустими або повертаємо значення за замовчуванням:
    @Override public String getRefMapperConfig() { return null; }
    @Override public List<String> getMixins() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    /// Config  /////////////
    private static boolean CAN_BLOCK_WITH_SWORD = true;
    public static boolean AETHER_INTEGRATION = true;

    static {
        loadConfig();
    }

    public static void loadConfig() {
        File configFile = new File("config/" + String.format(Locale.ROOT, "%s/%s.toml", SoftWind.MODID, SoftWind.MODID));
        if (!configFile.exists()) return;

        // Завантаження конфігу за допомогою Night Config який є у forge
        try (FileConfig config = FileConfig.of(configFile)) {
            config.load();
            CAN_BLOCK_WITH_SWORD = config.getOrElse("GAME.SERVER.can_block_with_sword", true);
            AETHER_INTEGRATION = config.getOrElse("GAME.SERVER.aether_integration", true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
