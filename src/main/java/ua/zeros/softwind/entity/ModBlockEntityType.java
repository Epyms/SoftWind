package ua.zeros.softwind.entity;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.ModBlocks;
import ua.zeros.softwind.entity.block.*;
import ua.zeros.softwind.entity.renderer.ModHangingSignRenderer;
import ua.zeros.softwind.entity.renderer.ModSignRenderer;

@SuppressWarnings("DataFlowIssue")
public class ModBlockEntityType {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPE = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SoftWind.MODID);

    public static final RegistryObject<BlockEntityType<ModSignBlockEntity>> SIGN = BLOCK_ENTITY_TYPE.register("sign", () -> BlockEntityType.Builder.of(ModSignBlockEntity::new, ModBlocks.JACARANDA_SIGN.get(), ModBlocks.JACARANDA_WALL_SIGN.get(), ModBlocks.WILLOW_SIGN.get(), ModBlocks.WILLOW_WALL_SIGN.get(), ModBlocks.MAPLE_SIGN.get(), ModBlocks.MAPLE_WALL_SIGN.get(), ModBlocks.FARLANDS_SIGN.get(), ModBlocks.FARLANDS_WALL_SIGN.get()).build(null));
    public static final RegistryObject<BlockEntityType<ModHangingSignBlockEntity>> HANGING_SIGN = BLOCK_ENTITY_TYPE.register("hanging_sign", () -> BlockEntityType.Builder.of(ModHangingSignBlockEntity::new, ModBlocks.JACARANDA_HANGING_SIGN.get(), ModBlocks.JACARANDA_WALL_HANGING_SIGN.get(), ModBlocks.WILLOW_HANGING_SIGN.get(), ModBlocks.WILLOW_WALL_HANGING_SIGN.get(), ModBlocks.MAPLE_HANGING_SIGN.get(), ModBlocks.MAPLE_WALL_HANGING_SIGN.get(), ModBlocks.FARLANDS_HANGING_SIGN.get(), ModBlocks.FARLANDS_WALL_HANGING_SIGN.get()).build(null));

    public static final RegistryObject<BlockEntityType<StoolBlockEntity>> STOOL = BLOCK_ENTITY_TYPE.register("stool", () -> BlockEntityType.Builder.of(StoolBlockEntity::new, ModBlocks.WHITE_STOOL.get()).build(null));
    public static final RegistryObject<BlockEntityType<CageBoxEntity>> CAGE_BOX = BLOCK_ENTITY_TYPE.register("cage_box", () -> BlockEntityType.Builder.of(CageBoxEntity::new, ModBlocks.CAGE_BOX.get()).build(null));

    public static final RegistryObject<BlockEntityType<FanBlockEntity>> FAN_BLOCK = BLOCK_ENTITY_TYPE.register("fan_block", () -> BlockEntityType.Builder.of(FanBlockEntity::new, ModBlocks.FAN_BLOCK.get()).build(null));
    public static final RegistryObject<BlockEntityType<PipeBlockEntity>> PIPE = BLOCK_ENTITY_TYPE.register("pipe", () -> BlockEntityType.Builder.of(PipeBlockEntity::new, ModBlocks.PIPE.get()).build(null));

    public static final RegistryObject<BlockEntityType<PotentSulfurBlockEntity>> POTENT_SULFUR = BLOCK_ENTITY_TYPE.register("potent_sulfur", () -> BlockEntityType.Builder.of(PotentSulfurBlockEntity::new, ModBlocks.POTENT_SULFUR.get()).build(null));


    // Реєстрація render для blockEntity
    public static void registerEntityRenderers() {
        BlockEntityRenderers.register(SIGN.get(), ModSignRenderer::new);
        BlockEntityRenderers.register(HANGING_SIGN.get(), ModHangingSignRenderer::new);
    }
}


