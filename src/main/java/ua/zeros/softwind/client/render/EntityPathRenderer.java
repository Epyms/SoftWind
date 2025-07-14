package ua.zeros.softwind.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.zeros.softwind.Config;
import ua.zeros.softwind.SoftWind;
import ua.zeros.softwind.server.network.packet.LivingEntityPathUpdatePacket.EntityPatch;

import java.util.ArrayList;
import java.util.List;

// Малює шляхи мобів
public class EntityPathRenderer {

    // Колір лінії шляху
    private static final int PREV_COLOR = FastColor.ARGB32.color(255, 255,   0,  0);
    private static final int NEXT_COLOR = FastColor.ARGB32.color(255, 0  , 255,  0);
    // Колір шляху
    private static final int PATH_COLOR      = FastColor.ARGB32.color(255, 255,   0, 255);
    private static final int CURR_NODE_COLOR = FastColor.ARGB32.color(255,   0, 255,   0);
    private static final int NEXT_NODE_COLOR = FastColor.ARGB32.color(255, 255, 200,  50);

    private static final List<EntityPatch> NODE_TO_RENDER = new ArrayList<>();
    
    public static void render(PoseStack poseStack) {
        if (!Minecraft.getInstance().options.renderDebug && !Config.DEBUG_MODE.get()) return;

        ClientLevel clientLevel = Minecraft.getInstance().level;
        if (clientLevel == null) return;
        Vec3 cameraPos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();

        NODE_TO_RENDER.forEach(entityPatch -> {
            MutableBlockPos prevBlockPos = new MutableBlockPos();
            Material material = new Material(InventoryMenu.BLOCK_ATLAS, ResourceLocation.fromNamespaceAndPath(SoftWind.MODID, "block/debug/node"));
            VertexConsumer vertexConsumer = material.buffer(Minecraft.getInstance().renderBuffers().bufferSource(), RenderType::entityCutout);
            VertexConsumer vertexconsumer2 = Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(RenderType.LINES);

            for (int i = 0; i < entityPatch.path.size(); i++) {
                BlockPos blockPos = entityPatch.path.get(i);
                // Зміщення відносно камери
                poseStack.pushPose();
                poseStack.translate(blockPos.getX() - cameraPos.x + 0.5, blockPos.getY() - cameraPos.y, blockPos.getZ() - cameraPos.z + 0.5);

                PoseStack.Pose pose = poseStack.last();
                Matrix4f matrix = poseStack.last().pose();

                int vertexColor = entityPatch.currentNode == i ? CURR_NODE_COLOR : entityPatch.currentNode + 1 == i ? NEXT_NODE_COLOR : PATH_COLOR;
                Vec3 normal = new Vec3(0, 1, 0);
                float x = 0.5F;
                float y = 0.01F;
                float z = 0.5F;

                //15728864 or 0xF000F0 (15728880)
                addVertex(vertexConsumer, matrix, pose, normal, -x, y,  z, 1, 0, vertexColor, 0xF000F0);
                addVertex(vertexConsumer, matrix, pose, normal,  x, y,  z, 0, 0, vertexColor, 0xF000F0);
                addVertex(vertexConsumer, matrix, pose, normal,  x, y, -z, 0, 1, vertexColor, 0xF000F0);
                addVertex(vertexConsumer, matrix, pose, normal, -x, y, -z, 1, 1, vertexColor, 0xF000F0);

                ///  Draw line  ////////////////////////////////////////////////////////////////////////////////////////
                if (!prevBlockPos.equals(BlockPos.ZERO)) {
                    float dx = prevBlockPos.getX() - blockPos.getX();
                    float dy = prevBlockPos.getY() - blockPos.getY() + 0.5F;
                    float dz = prevBlockPos.getZ() - blockPos.getZ();

                    int color = entityPatch.currentNode < i ? NEXT_COLOR : PREV_COLOR;

                    double deltaNormalX = cameraPos.x - (blockPos.getX());
                    double deltaNormalY = cameraPos.y - (blockPos.getY() + 0.5);
                    double deltaNormalZ = cameraPos.z - (blockPos.getZ());
                    Vec3 normal2 = new Vec3(deltaNormalX, deltaNormalY, deltaNormalZ).normalize();

                    double deltaNorma3lX = cameraPos.x - (prevBlockPos.getX());
                    double deltaNorma3lY = cameraPos.y - (prevBlockPos.getY() + 0.5);
                    double deltaNorma3lZ = cameraPos.z - (prevBlockPos.getZ());
                    Vec3 normal3 = new Vec3(deltaNorma3lX, deltaNorma3lY, deltaNorma3lZ).normalize();

                    vertexconsumer2.vertex(matrix, dx, dy, dz).color(color).normal(pose.normal(), (float) normal3.x, (float) normal3.y, (float) normal3.z).endVertex();
                    vertexconsumer2.vertex(matrix, 0, 0.5F, 0).color(color).normal(pose.normal(), (float) normal2.x, (float) normal2.y, (float) normal2.z).endVertex();
                }

                prevBlockPos.set(blockPos.asLong());
                poseStack.popPose();
            }
        });
    }


    @SuppressWarnings("SameParameterValue")
    private static void addVertex(VertexConsumer vertexConsumer, Matrix4f matrix, PoseStack.Pose pose, Vec3 normal, float x, float y, float z, float u, float v, int vertexColor, int light) {
        vertexConsumer.vertex(matrix, x, y, z)
                .color(vertexColor)
                .uv(u, v) // Текстурні координати
                .overlayCoords(OverlayTexture.NO_OVERLAY) // Немає додаткових ефектів
                .uv2(light) // Світло
                .normal(pose.normal(),(float)normal.x(), 0 , (float)normal.z())
                .endVertex();
    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static void setNodeToRender(List<EntityPatch> pathList) {
        NODE_TO_RENDER.addAll(pathList);
    }
    public static void clearNodeToRender() {
        NODE_TO_RENDER.clear();
    }
}
