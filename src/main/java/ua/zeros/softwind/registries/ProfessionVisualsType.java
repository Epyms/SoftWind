package ua.zeros.softwind.registries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.mixin.SoftwindPlugin;

import java.util.*;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class ProfessionVisualsType {
    public static final DeferredRegister<ProfessionVisualsType> VISUAL_TYPES = DeferredRegister.create(ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "visual_types"), SoftWind.MODID);

    // 2. Створюємо сам реєстр через Builder
    public static final Supplier<IForgeRegistry<ProfessionVisualsType>> VISUAL_TYPE_REGISTRY = ProfessionVisualsType.VISUAL_TYPES.makeRegistry(RegistryBuilder::new);

    private static final Map<VillagerProfession, List<ProfessionVisualsType>> PROFESSION_SET_MAP = new HashMap<>();

    public static final RegistryObject<ProfessionVisualsType> EMPTY = register(VillagerProfession.NONE, "empty");

    public static final RegistryObject<ProfessionVisualsType> ARMORER_1 = register(VillagerProfession.ARMORER, "armorer_1", true);
    public static final RegistryObject<ProfessionVisualsType> ARMORER_2 = register(VillagerProfession.ARMORER, "armorer_2", true);
    public static final RegistryObject<ProfessionVisualsType> ARMORER_3 = register(VillagerProfession.ARMORER, "armorer_3", true);
    public static final RegistryObject<ProfessionVisualsType> ARMORER_4 = register(VillagerProfession.ARMORER, "armorer_4", true);

    public static final RegistryObject<ProfessionVisualsType> BUTCHER_1 = register(VillagerProfession.BUTCHER, "butcher_1");

    public static final RegistryObject<ProfessionVisualsType> CARTOGRAPHER_1 = register(VillagerProfession.CARTOGRAPHER, "cartographer_1", true);
    public static final RegistryObject<ProfessionVisualsType> CARTOGRAPHER_2 = register(VillagerProfession.CARTOGRAPHER, "cartographer_2", true);
    public static final RegistryObject<ProfessionVisualsType> CARTOGRAPHER_3 = register(VillagerProfession.CARTOGRAPHER, "cartographer_3", true);
    public static final RegistryObject<ProfessionVisualsType> CARTOGRAPHER_4 = register(VillagerProfession.CARTOGRAPHER, "cartographer_4", true);

    public static final RegistryObject<ProfessionVisualsType> CLERIC_1 = register(VillagerProfession.CLERIC, "cleric_1");
    public static final RegistryObject<ProfessionVisualsType> CLERIC_2 = register(VillagerProfession.CLERIC, "cleric_2");

    public static final RegistryObject<ProfessionVisualsType> FARMER_1 = register(VillagerProfession.FARMER, "farmer_1", true);
    public static final RegistryObject<ProfessionVisualsType> FARMER_2 = register(VillagerProfession.FARMER, "farmer_2", true);
    public static final RegistryObject<ProfessionVisualsType> FARMER_3 = register(VillagerProfession.FARMER, "farmer_3");
    public static final RegistryObject<ProfessionVisualsType> FARMER_4 = register(VillagerProfession.FARMER, "farmer_4");

    public static final RegistryObject<ProfessionVisualsType> FISHERMAN_1 = register(VillagerProfession.FISHERMAN, "fisherman_1");
    public static final RegistryObject<ProfessionVisualsType> FISHERMAN_2 = register(VillagerProfession.FISHERMAN, "fisherman_2");

    public static final RegistryObject<ProfessionVisualsType> FLETCHER_1 = register(VillagerProfession.FLETCHER, "fletcher_1");
    public static final RegistryObject<ProfessionVisualsType> FLETCHER_2 = register(VillagerProfession.FLETCHER, "fletcher_2");
    public static final RegistryObject<ProfessionVisualsType> FLETCHER_3 = register(VillagerProfession.FLETCHER, "fletcher_3");

    public static final RegistryObject<ProfessionVisualsType> LEATHERWORKER_1 = register(VillagerProfession.LEATHERWORKER, "leatherworker_1");
    public static final RegistryObject<ProfessionVisualsType> LEATHERWORKER_2 = register(VillagerProfession.LEATHERWORKER, "leatherworker_2");

    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_1 = register(VillagerProfession.LIBRARIAN, "librarian_1");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_2 = register(VillagerProfession.LIBRARIAN, "librarian_2");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_3 = register(VillagerProfession.LIBRARIAN, "librarian_3");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_4 = register(VillagerProfession.LIBRARIAN, "librarian_4");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_5 = register(VillagerProfession.LIBRARIAN, "librarian_5");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_6 = register(VillagerProfession.LIBRARIAN, "librarian_6");
    public static final RegistryObject<ProfessionVisualsType> LIBRARIAN_7 = register(VillagerProfession.LIBRARIAN, "librarian_7");

    public static final RegistryObject<ProfessionVisualsType> MEASON_1 = register(VillagerProfession.MASON, "mason_1");
    public static final RegistryObject<ProfessionVisualsType> MEASON_2 = register(VillagerProfession.MASON, "mason_2");
    public static final RegistryObject<ProfessionVisualsType> MEASON_3 = register(VillagerProfession.MASON, "mason_3");
    public static final RegistryObject<ProfessionVisualsType> MEASON_4 = register(VillagerProfession.MASON, "mason_4");

    public static final RegistryObject<ProfessionVisualsType> NITWIT_1 = register(VillagerProfession.NITWIT, "nitwit_1");
    public static final RegistryObject<ProfessionVisualsType> NITWIT_2 = register(VillagerProfession.NITWIT, "nitwit_2");

    public static final RegistryObject<ProfessionVisualsType> SHEPHERD_1 = register(VillagerProfession.SHEPHERD, "shepherd_1");
    public static final RegistryObject<ProfessionVisualsType> SHEPHERD_2 = register(VillagerProfession.SHEPHERD, "shepherd_2");
    public static final RegistryObject<ProfessionVisualsType> SHEPHERD_3 = register(VillagerProfession.SHEPHERD, "shepherd_3");
    public static final RegistryObject<ProfessionVisualsType> SHEPHERD_4 = register(VillagerProfession.SHEPHERD, "shepherd_4");
    public static final RegistryObject<ProfessionVisualsType> SHEPHERD_5 = register(VillagerProfession.SHEPHERD, "shepherd_5");

    public static final RegistryObject<ProfessionVisualsType> TOOLSMITH_1 = register(VillagerProfession.TOOLSMITH, "toolsmith_1");
    public static final RegistryObject<ProfessionVisualsType> TOOLSMITH_2 = register(VillagerProfession.TOOLSMITH, "toolsmith_2");

    public static final RegistryObject<ProfessionVisualsType> WEAPONSMITH_1 = register(VillagerProfession.WEAPONSMITH, "weaponsmith_1");
    public static final RegistryObject<ProfessionVisualsType> WEAPONSMITH_2 = register(VillagerProfession.WEAPONSMITH, "weaponsmith_2");
    public static final RegistryObject<ProfessionVisualsType> WEAPONSMITH_3 = register(VillagerProfession.WEAPONSMITH, "weaponsmith_3");
    public static final RegistryObject<ProfessionVisualsType> WEAPONSMITH_4 = register(VillagerProfession.WEAPONSMITH, "weaponsmith_4");
    public static final RegistryObject<ProfessionVisualsType> WEAPONSMITH_5 = register(VillagerProfession.WEAPONSMITH, "weaponsmith_5");


    public static RegistryObject<ProfessionVisualsType> register(VillagerProfession profession, String name) {
        return register(profession, name, false);
    }

    public static RegistryObject<ProfessionVisualsType> register(VillagerProfession profession, String name, boolean haveHat) {
        return register(profession, name, "minecraft", haveHat);
    }

    // для реєстрації типів з інших модифікацій
    public static RegistryObject<ProfessionVisualsType> register(VillagerProfession profession, String name, String modid, boolean haveHat) {
        ProfessionVisualsType visuals =  new ProfessionVisualsType(ResourceLocation.fromNamespaceAndPath(modid, "textures/entity/villager/profession/" + name + ".png"), haveHat);
        PROFESSION_SET_MAP.computeIfAbsent(profession, textures -> new ArrayList<>()).add(visuals);
        return VISUAL_TYPES.register(name, () -> visuals);
    }

    public static ProfessionVisualsType getRandomVisuals(VillagerProfession profession, RandomSource randomSource) {
        List<ProfessionVisualsType> visualsSet = PROFESSION_SET_MAP.get(profession);
        if (visualsSet == null || visualsSet.isEmpty()) return EMPTY.get();
        return visualsSet.get(randomSource.nextInt(visualsSet.size()));
    }

    public static void debug() {
//        IForgeRegistry<VillagerProfessionVisuals> registry = VillagerProfessionVisuals.VISUAL_TYPE_REGISTRY.get();
//        List<VillagerProfessionVisuals> allStyles = registry.getValues().stream().toList();
//        System.out.println("Registered VillagerVisuals: size: " + allStyles.size());
//        for (VillagerProfessionVisuals villagervisuals : allStyles) {
//            System.out.println(villagervisuals);
//        }

//        for (Map.Entry<VillagerProfession, List<ProfessionVisualsType>> entry : ProfessionVisualsType.PROFESSION_SET_MAP.entrySet()) {
//            System.out.println("profession: " + entry.getKey());
//            for (ProfessionVisualsType texture : entry.getValue()) {
//                System.out.println("    texture: " + texture.toString());
//            }
//        }

        // TODO видалити потім
        if (!SoftwindPlugin.LOADED_CORE_MIXINS.isEmpty()) {
            throw new RuntimeException("Unable to apply the mixin: the mod file was corrupted or the mixin class did not exist!");
        }
    }

    public final ResourceLocation texture;
    public final boolean haveHat;

    private ProfessionVisualsType(ResourceLocation texture, boolean haveHat) {
        this.texture = texture;
        this.haveHat = haveHat;
    }

    @Override
    public String toString() {
        return this.texture.toString();
    }
}
