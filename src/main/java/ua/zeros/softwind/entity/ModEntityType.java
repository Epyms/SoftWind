package ua.zeros.softwind.entity;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.entity.entityType.GlassItemFrame;
import ua.zeros.softwind.entity.entityType.GlowGlassItemFrame;
import ua.zeros.softwind.entity.renderer.GlassItemFrameRenderer;

public class ModEntityType {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(Registries.ENTITY_TYPE, SoftWind.MODID);

    public static final RegistryObject<EntityType<? extends GlassItemFrame>> GLASS_ITEM_FRAME = ENTITY_TYPE.register("glass_item_frame", () -> EntityType.Builder.<GlassItemFrame>of(GlassItemFrame::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("glass_item_frame"));
    public static final RegistryObject<EntityType<? extends GlassItemFrame>> GLOW_GLASS_ITEM_FRAME = ENTITY_TYPE.register("glow_glass_item_frame", () -> EntityType.Builder.<GlowGlassItemFrame>of(GlowGlassItemFrame::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("glow_glass_item_frame"));

    // Реєстрація render для blockEntity
    public static void registerEntityRenderers() {
        EntityRenderers.register(GLASS_ITEM_FRAME.get(), GlassItemFrameRenderer::new);
        EntityRenderers.register(GLOW_GLASS_ITEM_FRAME.get(), GlassItemFrameRenderer::new);
    }
}
