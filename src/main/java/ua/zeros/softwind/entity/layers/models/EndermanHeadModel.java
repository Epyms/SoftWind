package ua.zeros.softwind.entity.layers.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class EndermanHeadModel extends SkullModelBase {

    private final ModelPart head;
    private final ModelPart jaw;
    public boolean creepy;

    public EndermanHeadModel(ModelPart modelPart) {
        this.head = modelPart.getChild("head");
        this.jaw = modelPart.getChild("jaw");
    }

    public static LayerDefinition createHeadLayer() {
        MeshDefinition meshDefinition = HumanoidModel.createMesh(CubeDeformation.NONE, -14.0F);
        PartDefinition partDefinition = meshDefinition.getRoot();
        partDefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F), PartPose.ZERO);
        partDefinition.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-0.5F)), PartPose.ZERO);
        return LayerDefinition.create(meshDefinition, 64, 32);
    }

    @Override
    public void setupAnim(float mouthAnimation, float yRot, float xRot) {
        this.head.yRot = yRot * ((float)Math.PI / 180F);
        this.head.xRot = xRot * ((float)Math.PI / 180F);
        this.jaw.yRot = yRot * ((float)Math.PI / 180F);
        this.jaw.xRot = xRot * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float p_103115_, float p_103116_, float p_103117_, float p_103118_) {
        poseStack.pushPose();
        {
            poseStack.pushPose();
            if (this.creepy) poseStack.translate(0.0F, -0.22F, 0.0F);
            this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, p_103115_, p_103116_, p_103117_, p_103118_);
            poseStack.popPose();
        }
        this.jaw.render(poseStack, vertexConsumer, packedLight, packedOverlay, p_103115_, p_103116_, p_103117_, p_103118_);
        poseStack.popPose();
    }
}
