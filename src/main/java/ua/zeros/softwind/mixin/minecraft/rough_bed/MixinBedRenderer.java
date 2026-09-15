package ua.zeros.softwind.mixin.minecraft.rough_bed;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BedRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.zeros.softwind.entity.SwModelLayers;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.SoftWind;

@Mixin(BedRenderer.class)
public abstract class MixinBedRenderer {
    @Shadow
    protected abstract void renderPiece(PoseStack p_173542_, MultiBufferSource p_173543_, ModelPart p_173544_, Direction p_173545_, Material p_173546_, int p_173547_, int p_173548_, boolean p_173549_);

    @Unique private ModelPart sw$villagerModelHead;
    @Unique private ModelPart sw$villagerModelFoot;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void init(BlockEntityRendererProvider.Context context, CallbackInfo ci) {
        this.sw$villagerModelHead =  context.bakeLayer(SwModelLayers.VILLAGER_BED_HEAD);
        this.sw$villagerModelFoot =  context.bakeLayer(SwModelLayers.VILLAGER_BED_FOOT);
    }

    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/BedBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("HEAD"), cancellable = true)
    public void render(BedBlockEntity bedBlockEntity, float p_112206_, PoseStack p_112207_, MultiBufferSource p_112208_, int p_112209_, int p_112210_, CallbackInfo ci) {
        {
            Level level = bedBlockEntity.getLevel();
            if (level != null) {
                BlockState blockstate = bedBlockEntity.getBlockState();
                if (blockstate.hasProperty(ModBlockStateProperties.VILLAGER) && blockstate.getValue(ModBlockStateProperties.VILLAGER)) {

                    Material bedMaterial = new Material(Sheets.BED_SHEET, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "entity/bed/rough_bed"));
                    this.renderPiece(p_112207_, p_112208_,  blockstate.getValue(BedBlock.PART) == BedPart.HEAD ? this.sw$villagerModelHead : this.sw$villagerModelFoot, blockstate.getValue(BedBlock.FACING), bedMaterial, p_112209_, p_112210_, false);
                    ci.cancel();
                }
            }
        }
    }

    // Replace texture if its villager bed
//    @ModifyVariable(method = "render(Lnet/minecraft/world/level/block/entity/BedBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At(value = "STORE"))
//    private Material modifyBedSprite(Material material, BedBlockEntity bedBlockEntity) {
//        Level world = bedBlockEntity.getLevel();
//        if (world != null) {
//            BlockState blockState = bedBlockEntity.getBlockState();
//            boolean villager = blockState.getValue(ModBlockStateProperties.VILLAGER);
//            if (villager) {
//                return new Material(Sheets.BED_SHEET, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "entity/bed/rough_bed"));
//            }
//        }
//        return material;
//    }
}
