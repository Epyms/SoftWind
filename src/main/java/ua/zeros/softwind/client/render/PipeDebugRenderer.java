package ua.zeros.softwind.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.server.data.PipeManagerData;
import ua.zeros.softwind.server.pipe.PipeNetwork;

import java.util.Map;
import java.util.UUID;

public class PipeDebugRenderer {
    public static void render(PoseStack poseStack) {
        if (!Minecraft.getInstance().options.renderDebug && !Config.DEBUG_MODE.get() || PipeManagerData.DEBUG_OVERWORLD_INSTANCE == null) return;

        // Беремо буфер для малювання ліній поверх усього
        VertexConsumer builder = Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(RenderType.debugQuads());
        Vec3 cameraPos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();

        for (Map.Entry<UUID, PipeNetwork> entry : PipeManagerData.DEBUG_OVERWORLD_INSTANCE.networks.entrySet()) {
            PipeNetwork network = entry.getValue();

            for (long packedPos : network.pipes.keySet()) {
                byte mask = network.pipes.get(packedPos); // Отримуємо маску цієї труби
                int x = BlockPos.getX(packedPos);
                int y = BlockPos.getY(packedPos);
                int z = BlockPos.getZ(packedPos);

                poseStack.pushPose();
                poseStack.translate(x - cameraPos.x, y - cameraPos.y, z - cameraPos.z);
                poseStack.translate(Config.MINI_DOUBLE.get(), Config.MINI_DOUBLE.get(), Config.MINI_DOUBLE.get());
                Matrix4f matrix = poseStack.last().pose();
                drawSolidBox(matrix, builder, 0.375F , 0.625F, mask, 0.8F);
                poseStack.popPose();
            }
        }
    }

    /**
     * Власний метод для малювання 6 граней (Quads) куба.
     */
    private static void drawSolidBox(Matrix4f matrix, VertexConsumer builder, float from, float to, byte mask, float a) {
        float minX = from;
        float minY = from;
        float minZ = from;
        float maxX = to;
        float maxY = to;
        float maxZ = to;

        // --- Down (Нижня грань) ---
        boolean down = hasConnection(mask, Direction.DOWN);
        float rD = down ? 0.0F : 1.0F, gD = down ? 1.0F : 0.0F;
        builder.vertex(matrix, minX, minY, minZ).color(rD, gD, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, minY, minZ).color(rD, gD, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, minY, maxZ).color(rD, gD, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, minY, maxZ).color(rD, gD, 0.0F, a).endVertex();

        // --- Up (Верхня грань) ---
        boolean up = hasConnection(mask, Direction.UP);
        float rU = up ? 0.0F : 1.0F, gU = up ? 1.0F : 0.0F;
        builder.vertex(matrix, minX, maxY, maxZ).color(rU, gU, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, maxZ).color(rU, gU, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, minZ).color(rU, gU, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, maxY, minZ).color(rU, gU, 0.0F, a).endVertex();

        // --- North (Північна грань) ---
        boolean north = hasConnection(mask, Direction.NORTH);
        float rN = north ? 0.0F : 1.0F, gN = north ? 1.0F : 0.0F;
        builder.vertex(matrix, minX, minY, minZ).color(rN, gN, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, maxY, minZ).color(rN, gN, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, minZ).color(rN, gN, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, minY, minZ).color(rN, gN, 0.0F, a).endVertex();

        // --- South (Південна грань) ---
        boolean south = hasConnection(mask, Direction.SOUTH);
        float rS = south ? 0.0F : 1.0F, gS = south ? 1.0F : 0.0F;
        builder.vertex(matrix, maxX, minY, maxZ).color(rS, gS, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, maxZ).color(rS, gS, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, maxY, maxZ).color(rS, gS, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, minY, maxZ).color(rS, gS, 0.0F, a).endVertex();

        // --- West (Західна грань) ---
        boolean west = hasConnection(mask, Direction.WEST);
        float rW = west ? 0.0F : 1.0F, gW = west ? 1.0F : 0.0F;
        builder.vertex(matrix, minX, minY, maxZ).color(rW, gW, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, maxY, maxZ).color(rW, gW, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, maxY, minZ).color(rW, gW, 0.0F, a).endVertex();
        builder.vertex(matrix, minX, minY, minZ).color(rW, gW, 0.0F, a).endVertex();

        // --- East (Східна грань) ---
        boolean east = hasConnection(mask, Direction.EAST);
        float rE = east ? 0.0F : 1.0F, gE = east ? 1.0F : 0.0F;
        builder.vertex(matrix, maxX, minY, minZ).color(rE, gE, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, minZ).color(rE, gE, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, maxY, maxZ).color(rE, gE, 0.0F, a).endVertex();
        builder.vertex(matrix, maxX, minY, maxZ).color(rE, gE, 0.0F, a).endVertex();
    }

    /**
     * Перевіряє, чи активний біт з'єднання для заданого напрямку у масці.
     */
    private static boolean hasConnection(byte mask, Direction direction) {
        // Якщо у вас вже є метод для перевірки з'єднання у PipeConnectionMask, краще використати його:
        // return PipeManagerData.PipeConnectionMask.canConnect(mask, direction);

        // Стандартний бітовий зсув по індексу напрямку (0-5)
        return (mask & (1 << direction.get3DDataValue())) != 0;
    }
}
