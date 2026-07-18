package ua.zeros.softwind.mixin.minecraft.rough_bed;


import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BedRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ua.zeros.softwind.server.ModBlockStateProperties;
import ua.zeros.softwind.SoftWind;

@Mixin(BedRenderer.class)
public class MixinBedRenderer {

    // Replace texture if its villager bed
    @ModifyVariable(method = "render(Lnet/minecraft/world/level/block/entity/BedBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At(value = "STORE"))
    private Material modifyBedSprite(Material material, BedBlockEntity bedBlockEntity) {
        Level world = bedBlockEntity.getLevel();
        if (world != null) {
            BlockState blockState = bedBlockEntity.getBlockState();
            boolean villager = blockState.getValue(ModBlockStateProperties.VILLAGER);
            if (villager) {
                return new Material(Sheets.BED_SHEET, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "entity/bed/rough_bed"));
            }
        }
        return material;
    }
}
