package ua.zeros.softwind.entity;

import net.minecraft.client.renderer.entity.ChickenRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.LeashKnotRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.animal.Duck;
import ua.zeros.softwind.entity.animal.GrizzlyBear;
import ua.zeros.softwind.entity.animal.PandaBear;
import ua.zeros.softwind.entity.decoration.HorseLeashFenceKnotEntity;
import ua.zeros.softwind.entity.entityType.GlassItemFrame;
import ua.zeros.softwind.entity.entityType.GlowGlassItemFrame;
import ua.zeros.softwind.entity.monster.NightmareChicken;
import ua.zeros.softwind.entity.monster.NightmareDuck;
import ua.zeros.softwind.entity.projectile.ThrownBlockProjectile;
import ua.zeros.softwind.entity.projectile.ThrownDuckEgg;
import ua.zeros.softwind.entity.projectile.ThrownDynamite;
import ua.zeros.softwind.entity.projectile.ThrownRemoteDynamite;
import ua.zeros.softwind.entity.renderer.GlassItemFrameRenderer;
import ua.zeros.softwind.entity.renderer.animal.DuckRenderer;
import ua.zeros.softwind.entity.renderer.animal.GrizzlyBearRenderer;
import ua.zeros.softwind.entity.renderer.animal.PandaBearRenderer;
import ua.zeros.softwind.entity.renderer.thrown_item.ThrownBlockRenderer;
import ua.zeros.softwind.entity.renderer.thrown_item.ThrownDynamiteRenderer;

public class ModEntityType {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(Registries.ENTITY_TYPE, SoftWind.MODID);

    public static final RegistryObject<EntityType<? extends GlassItemFrame>> GLASS_ITEM_FRAME = ENTITY_TYPE.register("glass_item_frame", () -> EntityType.Builder.<GlassItemFrame>of(GlassItemFrame::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("glass_item_frame"));
    public static final RegistryObject<EntityType<? extends GlassItemFrame>> GLOW_GLASS_ITEM_FRAME = ENTITY_TYPE.register("glow_glass_item_frame", () -> EntityType.Builder.<GlowGlassItemFrame>of(GlowGlassItemFrame::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("glow_glass_item_frame"));

    public static final RegistryObject<EntityType<GrizzlyBear>> GRIZZLY_BEAR = register("grizzly_bear", EntityType.Builder.of(GrizzlyBear::new, MobCategory.CREATURE).sized(1.4F, 1.4F).clientTrackingRange(10));
    public static final RegistryObject<EntityType<PandaBear>> PANDA_BEAR = register("panda_bear", EntityType.Builder.of(PandaBear::new, MobCategory.CREATURE).sized(1.4F, 1.4F).clientTrackingRange(10));
    public static final RegistryObject<EntityType<Duck>> DUCK = register("duck", EntityType.Builder.of(Duck::new, MobCategory.CREATURE).sized(0.4F, 0.7F).clientTrackingRange(10));
    public static final RegistryObject<EntityType<NightmareDuck>> NIGHTMARE_DUCK = register("nightmare_duck", EntityType.Builder.of(NightmareDuck::new, MobCategory.MONSTER).sized(0.4F, 0.7F).clientTrackingRange(10));
    public static final RegistryObject<EntityType<NightmareChicken>> NIGHTMARE_CHICKEN = register("nightmare_chicken", EntityType.Builder.of(NightmareChicken::new, MobCategory.MONSTER).sized(0.4F, 0.7F).clientTrackingRange(10));

    public static final RegistryObject<EntityType<ThrownDuckEgg>> DUCK_EGG = register("duck_egg", EntityType.Builder.<ThrownDuckEgg>of(ThrownDuckEgg::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10));
    public static final RegistryObject<EntityType<ThrownDynamite>> DYNAMITE = register("dynamite", EntityType.Builder.<ThrownDynamite>of(ThrownDynamite::new, MobCategory.MISC).sized(0.25F, 0.50F).clientTrackingRange(4).updateInterval(10));
    public static final RegistryObject<EntityType<ThrownRemoteDynamite>> REMOTE_DYNAMITE = register("remote_dynamite", EntityType.Builder.<ThrownRemoteDynamite>of(ThrownRemoteDynamite::new, MobCategory.MISC).sized(0.25F, 0.50F).clientTrackingRange(4).updateInterval(10));

    public static final RegistryObject<EntityType<ThrownBlockProjectile>> THROWN_BLOCK = register("thrown_block", EntityType.Builder.<ThrownBlockProjectile>of(ThrownBlockProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20));

    public static final RegistryObject<EntityType<HorseLeashFenceKnotEntity>> HORSE_LEASH_FENCE_KNOT = register("horse_leash_knot", EntityType.Builder.<HorseLeashFenceKnotEntity>of(HorseLeashFenceKnotEntity::new, MobCategory.MISC).sized(0.375F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE));

    // Реєстрація render для blockEntity
    public static void registerEntityRenderers() {
        EntityRenderers.register(GLASS_ITEM_FRAME.get(), GlassItemFrameRenderer::new);
        EntityRenderers.register(GLOW_GLASS_ITEM_FRAME.get(), GlassItemFrameRenderer::new);

        EntityRenderers.register(GRIZZLY_BEAR.get(), GrizzlyBearRenderer::new);
        EntityRenderers.register(PANDA_BEAR.get(), PandaBearRenderer::new);
        EntityRenderers.register(DUCK.get(), DuckRenderer::new);
        EntityRenderers.register(NIGHTMARE_DUCK.get(), DuckRenderer::new);
        EntityRenderers.register(NIGHTMARE_CHICKEN.get(), ChickenRenderer::new);

        EntityRenderers.register(DUCK_EGG.get(), ThrownItemRenderer::new);
        EntityRenderers.register(DYNAMITE.get(), ThrownDynamiteRenderer::new);
        EntityRenderers.register(REMOTE_DYNAMITE.get(), ThrownDynamiteRenderer::new);

        EntityRenderers.register(THROWN_BLOCK.get(), ThrownBlockRenderer::new);

        EntityRenderers.register(HORSE_LEASH_FENCE_KNOT.get(), LeashKnotRenderer::new);
    }

    // Реєструє атрибути мобів (LivingEntity) за замовчуванням
    public static void createDefaultAttribute(EntityAttributeCreationEvent event) {
        event.put(ModEntityType.GRIZZLY_BEAR.get(), GrizzlyBear.createAttributes().build());
        event.put(ModEntityType.PANDA_BEAR.get(), PandaBear.createAttributes().build());
        event.put(ModEntityType.DUCK.get(), Duck.createAttributes().build());
        event.put(ModEntityType.NIGHTMARE_DUCK.get(), NightmareDuck.createAttributes().build());
        event.put(ModEntityType.NIGHTMARE_CHICKEN.get(), Chicken.createAttributes().build());
    }

    public static void modifyAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.WANDERING_TRADER, Attributes.MAX_HEALTH, 666.13F);
        event.add(EntityType.WANDERING_TRADER, Attributes.ATTACK_DAMAGE, 10.0F);
//        event.add(EntityType.WANDERING_TRADER, Attributes.MOVEMENT_SPEED, 20.0F);
    }

    private static <T extends Entity> RegistryObject<EntityType<T>> register(String id, EntityType.Builder<T> builder) {
        return ENTITY_TYPE.register(id, () -> builder.build(id));
    }
}
