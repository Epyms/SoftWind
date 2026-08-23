package ua.zeros.softwind.entity;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.block.SwBlocks;
import ua.zeros.softwind.entity.block.*;
import ua.zeros.softwind.entity.renderer.*;

@SuppressWarnings("DataFlowIssue")
public class SwBlockEntityType {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPE = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SoftWind.MODID);

    public static final RegistryObject<BlockEntityType<ModSignBlockEntity>> SIGN = BLOCK_ENTITY_TYPE.register("sign", () -> BlockEntityType.Builder.of(ModSignBlockEntity::new, SwBlocks.JACARANDA_SIGN.get(), SwBlocks.JACARANDA_WALL_SIGN.get(), SwBlocks.WILLOW_SIGN.get(), SwBlocks.WILLOW_WALL_SIGN.get(), SwBlocks.MAPLE_SIGN.get(), SwBlocks.MAPLE_WALL_SIGN.get(), SwBlocks.FARLANDS_SIGN.get(), SwBlocks.FARLANDS_WALL_SIGN.get()).build(null));
    public static final RegistryObject<BlockEntityType<ModHangingSignBlockEntity>> HANGING_SIGN = BLOCK_ENTITY_TYPE.register("hanging_sign", () -> BlockEntityType.Builder.of(ModHangingSignBlockEntity::new, SwBlocks.JACARANDA_HANGING_SIGN.get(), SwBlocks.JACARANDA_WALL_HANGING_SIGN.get(), SwBlocks.WILLOW_HANGING_SIGN.get(), SwBlocks.WILLOW_WALL_HANGING_SIGN.get(), SwBlocks.MAPLE_HANGING_SIGN.get(), SwBlocks.MAPLE_WALL_HANGING_SIGN.get(), SwBlocks.FARLANDS_HANGING_SIGN.get(), SwBlocks.FARLANDS_WALL_HANGING_SIGN.get()).build(null));

    public static final RegistryObject<BlockEntityType<StoolBlockEntity>> STOOL = BLOCK_ENTITY_TYPE.register("stool", () -> BlockEntityType.Builder.of(StoolBlockEntity::new, SwBlocks.WHITE_STOOL.get()).build(null));
    public static final RegistryObject<BlockEntityType<CageBoxEntity>> CAGE_BOX = BLOCK_ENTITY_TYPE.register("cage_box", () -> BlockEntityType.Builder.of(CageBoxEntity::new, SwBlocks.CAGE_BOX.get()).build(null));

    public static final RegistryObject<BlockEntityType<FanBlockEntity>> FAN_BLOCK = BLOCK_ENTITY_TYPE.register("fan_block", () -> BlockEntityType.Builder.of(FanBlockEntity::new, SwBlocks.FAN_BLOCK.get()).build(null));
    public static final RegistryObject<BlockEntityType<PipeBlockEntity>> PIPE = BLOCK_ENTITY_TYPE.register("pipe", () -> BlockEntityType.Builder.of(PipeBlockEntity::new, SwBlocks.PIPE.get()).build(null));
    public static final RegistryObject<BlockEntityType<PedestalBlockEntity>> PEDESTAL = BLOCK_ENTITY_TYPE.register("pedestal", () -> BlockEntityType.Builder.of(PedestalBlockEntity::new, SwBlocks.PEDESTAL.get()).build(null));
    public static final RegistryObject<BlockEntityType<EndermanHeadEntity>> ENDERMAN_HEAD = BLOCK_ENTITY_TYPE.register("enderman_head", () -> BlockEntityType.Builder.of(EndermanHeadEntity::new, SwBlocks.ENDERMAN_HEAD.get(), SwBlocks.ENDERMAN_WALL_HEAD.get()).build(null));
    public static final RegistryObject<BlockEntityType<EnderEyeJarEntity>> ENDER_EYE_JAR = BLOCK_ENTITY_TYPE.register("ender_eye_jar", () -> BlockEntityType.Builder.of(EnderEyeJarEntity::new, SwBlocks.ENDER_EYE_JAR.get()).build(null));

    public static final RegistryObject<BlockEntityType<PotentSulfurBlockEntity>> POTENT_SULFUR = BLOCK_ENTITY_TYPE.register("potent_sulfur", () -> BlockEntityType.Builder.of(PotentSulfurBlockEntity::new, SwBlocks.POTENT_SULFUR.get()).build(null));


    // Реєстрація render для blockEntity
    public static void registerEntityRenderers() {
        BlockEntityRenderers.register(SIGN.get(), ModSignRenderer::new);
        BlockEntityRenderers.register(HANGING_SIGN.get(), ModHangingSignRenderer::new);
        BlockEntityRenderers.register(PEDESTAL.get(), PedestalRenderer::new);
        BlockEntityRenderers.register(ENDERMAN_HEAD.get(), EndermanHeadRenderer::new);
        BlockEntityRenderers.register(ENDER_EYE_JAR.get(), EnderEyeJarRenderer::new);
    }
}


