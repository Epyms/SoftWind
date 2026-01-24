package ua.zeros.softwind.client.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

// Для малювання текстури освітлення без згладжування
public class GuiNearestTexture extends RenderStateShard {
    // Конструктор як і наслідування від RenderStateShard, потрібно, тому що, поля POSITION_TEX_SHADER є protected
    public GuiNearestTexture(String p_110161_, Runnable p_110162_, Runnable p_110163_) {super(p_110161_, p_110162_, p_110163_);}

    private static RenderType create(ResourceLocation texture) {
        return RenderType.create(
                "gui_nearest",
                DefaultVertexFormat.POSITION_TEX,
                VertexFormat.Mode.QUADS,
                256,
                false,
                false,
                RenderType.CompositeState.builder()
                        .setShaderState(RenderStateShard.POSITION_TEX_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                        .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                        .setCullState(RenderStateShard.NO_CULL)
                        .setLightmapState(RenderStateShard.NO_LIGHTMAP)
                        .setOverlayState(RenderStateShard.NO_OVERLAY)
                        .createCompositeState(false)
        );
    }

    public static void draw(GuiGraphics graphics, ResourceLocation lightTextureId, int x, int y, int width, int height) {
        VertexConsumer vc = graphics.bufferSource().getBuffer(GuiNearestTexture.create(lightTextureId));
        vc.vertex(x, y + height, 0).uv(0, 1).endVertex();
        vc.vertex(x + width, y + height, 0).uv(1, 1).endVertex();
        vc.vertex(x + width, y, 0).uv(1, 0).endVertex();
        vc.vertex(x, y, 0).uv(0, 0).endVertex();
    }
}
