package ua.zeros.softwind.changer.mobs.model.vanilla.villager;

import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import net.minecraft.Util;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VillagerHeadModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.resources.metadata.animation.VillagerMetaDataSection;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.entity.npc.VillagerDataHolder;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.ItemStack;
import ua.zeros.softwind.enums.VillagerProfessionVariant;
import ua.zeros.softwind.interfaces.VillagerVariant;

import java.io.IOException;
import java.util.Optional;

// Клас потрібний тільки для того, щоб вимикати рендер капелюха якщо одягнений шолом
@SuppressWarnings({"NullableProblems", "deprecation", "unused", "DuplicateBranchesInSwitch"})
public class ModVillagerProfessionLayer<T extends LivingEntity & VillagerDataHolder, M extends EntityModel<T> & VillagerHeadModel> extends RenderLayer<T, M> {
    private static final Int2ObjectMap<ResourceLocation> LEVEL_LOCATIONS = Util.make(new Int2ObjectOpenHashMap<>(), (hashMap) -> {
        hashMap.put(1, ResourceLocation.withDefaultNamespace("stone"));
        hashMap.put(2, ResourceLocation.withDefaultNamespace("iron"));
        hashMap.put(3, ResourceLocation.withDefaultNamespace("gold"));
        hashMap.put(4, ResourceLocation.withDefaultNamespace("emerald"));
        hashMap.put(5, ResourceLocation.withDefaultNamespace("diamond"));
    });
    private final ResourceManager resourceManager;
    private final String path;

    public ModVillagerProfessionLayer(RenderLayerParent<T, M> renderLayerParent, ResourceManager resourceManager, String p_174552_) {
        super(renderLayerParent);
        this.resourceManager = resourceManager;
        this.path = p_174552_;
    }

    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int p_117648_, T entity, float p_117650_, float p_117651_, float p_117652_, float p_117653_, float p_117654_, float p_117655_) {
        if (!entity.isInvisible()) {
            M m = this.getParentModel();
            m.hatVisible(entity.getItemBySlot(EquipmentSlot.HEAD).equals(ItemStack.EMPTY));

            VillagerData villagerdata = entity.getVillagerData();
            VillagerType villagertype = villagerdata.getType();
            VillagerProfession villagerprofession = villagerdata.getProfession();

            ResourceLocation resourcelocation = this.getResourceLocation("type", BuiltInRegistries.VILLAGER_TYPE.getKey(villagertype));
            renderColoredCutoutModel(m, resourcelocation, poseStack, multiBufferSource, p_117648_, entity, 1.0F, 1.0F, 1.0F);
            if (villagerprofession != VillagerProfession.NONE && !entity.isBaby()) {
//                ResourceLocation resourcelocation1 = this.getResourceLocation("profession", BuiltInRegistries.VILLAGER_PROFESSION.getKey(villagerprofession));
                ResourceLocation resourcelocation1 = this.getResourceLocation(entity, BuiltInRegistries.VILLAGER_PROFESSION.getKey(villagerprofession));
                renderColoredCutoutModel(m, resourcelocation1, poseStack, multiBufferSource, p_117648_, entity, 1.0F, 1.0F, 1.0F);
                if (villagerprofession != VillagerProfession.NITWIT) {
                    ResourceLocation resourcelocation2 = this.getResourceLocation("profession_level", LEVEL_LOCATIONS.get(Mth.clamp(villagerdata.getLevel(), 1, LEVEL_LOCATIONS.size())));
                    renderColoredCutoutModel(m, resourcelocation2, poseStack, multiBufferSource, p_117648_, entity, 1.0F, 1.0F, 1.0F);
                }
            }

        }
    }

    private ResourceLocation getResourceLocation(T entity, ResourceLocation resourceLocation) {
        return resourceLocation.withPath((name) -> "textures/entity/" + this.path + "/profession/" + getProfessionVariant(entity, name) + ".png");
    }

    private ResourceLocation getResourceLocation(String p_117669_, ResourceLocation p_117670_) {
        return p_117670_.withPath((p_247944_) -> "textures/entity/" + this.path + "/" + p_117669_ + "/" + p_247944_ + ".png");
    }

    public <K> VillagerMetaDataSection.Hat getHatData(Object2ObjectMap<K, VillagerMetaDataSection.Hat> p_117659_, String p_117660_, DefaultedRegistry<K> p_117661_, K p_117662_) {
        return p_117659_.computeIfAbsent(p_117662_, (p_258159_) -> this.resourceManager.getResource(this.getResourceLocation(p_117660_, p_117661_.getKey(p_117662_))).flatMap((p_234875_) -> {
            try {
                return p_234875_.metadata().getSection(VillagerMetaDataSection.SERIALIZER).map(VillagerMetaDataSection::getHat);
            } catch (IOException ioexception) {
                return Optional.empty();
            }
        }).orElse(VillagerMetaDataSection.Hat.NONE));
    }


    /// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private String getProfessionVariant(T entity, String profession) {
        if (profession.equals("none")) return profession;

        if (entity instanceof VillagerVariant villagerVariant) {
            VillagerProfessionVariant pv = villagerVariant.softwind$getVillagerProfessionVariant();

            switch (profession) {
                case "armorer" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        default -> profession;
                    };
                }
                case "butcher" -> {
                    return profession;
                }
                case "cartographer" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        default -> profession;
                    };
                }
                case "cleric" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        default -> profession;
                    };
                }
                case "farmer" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        default -> profession;
                    };
                }
                case "fisherman" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        default -> profession;
                    };
                }
                case "fletcher" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        default -> profession;
                    };
                }
                case "leatherworker" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        default -> profession;
                    };
                }
                case "librarian" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        case VARIANT_5 -> profession + "5";
                        case VARIANT_6 -> profession + "6";
                        case VARIANT_7 -> profession + "7";
                    };
                }
                case "mason" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        default -> profession;
                    };
                }
                case "nitwit" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        default -> profession;
                    };
                }
                case "shepherd" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        case VARIANT_5 -> profession + "5";
                        default -> profession;
                    };
                }
                case "toolsmith" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        default -> profession;
                    };
                }
                case "weaponsmith" -> {
                    return switch (pv) {
                        case VARIANT_1 -> profession;
                        case VARIANT_2 -> profession + "2";
                        case VARIANT_3 -> profession + "3";
                        case VARIANT_4 -> profession + "4";
                        case VARIANT_5 -> profession + "5";
                        default -> profession;
                    };
                }
            }

        }
        return profession;
    }
}
