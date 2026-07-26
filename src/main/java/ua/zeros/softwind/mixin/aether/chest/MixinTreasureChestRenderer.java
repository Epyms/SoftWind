package ua.zeros.softwind.mixin.aether.chest;

import com.aetherteam.aether.blockentity.TreasureChestBlockEntity;
import com.aetherteam.aether.client.renderer.blockentity.TreasureChestRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import org.spongepowered.asm.mixin.Mixin;

@SuppressWarnings("NullableProblems")
@Mixin(value = TreasureChestRenderer.class, remap = false)
public class MixinTreasureChestRenderer extends ChestRenderer<TreasureChestBlockEntity> {
    public MixinTreasureChestRenderer(BlockEntityRendererProvider.Context p_173607_) {
        super(p_173607_);
    }

    @Override
    public void render(TreasureChestBlockEntity p_112363_, float p_112364_, PoseStack p_112365_, MultiBufferSource p_112366_, int p_112367_, int p_112368_) {}
}
