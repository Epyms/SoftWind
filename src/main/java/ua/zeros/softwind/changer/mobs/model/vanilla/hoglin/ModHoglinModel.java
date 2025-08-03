package ua.zeros.softwind.changer.mobs.model.vanilla.hoglin;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.hoglin.HoglinBase;

@SuppressWarnings({"NullableProblems", "unused"})
public class ModHoglinModel <T extends Mob & HoglinBase> extends AgeableListModel<T> {
    private static final float DEFAULT_HEAD_X_ROT = 0.87266463F;
    private static final float ATTACK_HEAD_X_ROT_END = -0.34906584F;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart mane;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightHindLeg;
    private final ModelPart rightEar;
    private final ModelPart leftEar;

    public ModHoglinModel(ModelPart root) {
        super(true, 8.0F, 6.0F, 1.9F, 2.0F, 24.0F);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.mane = this.body.getChild("mane");
        this.leftFrontLeg = root.getChild("front_left_leg");
        this.rightFrontLeg = root.getChild("front_right_leg");
        this.leftHindLeg = root.getChild("back_left_leg");
        this.rightHindLeg = root.getChild("back_right_leg");
        this.rightEar = root.getChild("right_ear");
        this.leftEar = root.getChild("left_ear");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(6, 8).addBox(-6.0F, -6.0F, -12.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(32, 33).addBox(-4.0F, 0.0F, -14.0F, 8.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(60, 0).addBox(6.0F, -11.0F, -10.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(59, 0).addBox(-8.0F, -11.0F, -10.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, -7.5F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(44, 10).addBox(-8.0F, -7.0F, -13.0F, 16.0F, 14.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 8.0F, 3.5F));
        PartDefinition mane = body.addOrReplaceChild("mane", CubeListBuilder.create().texOffs(90, 33).addBox(0.0F, 0.0F, -9.0F, 0.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -14.0F, -7.0F));
        PartDefinition front_left_leg = partdefinition.addOrReplaceChild("front_left_leg", CubeListBuilder.create().texOffs(2, 32).addBox(-2.25F, 0.0F, -2.75F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 10.0F, -4.75F));
        PartDefinition front_right_leg = partdefinition.addOrReplaceChild("front_right_leg", CubeListBuilder.create().texOffs(2, 32).addBox(-3.75F, 0.0F, -3.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 10.0F, -4.5F));
        PartDefinition back_left_leg = partdefinition.addOrReplaceChild("back_left_leg", CubeListBuilder.create().texOffs(2, 35).addBox(-3.5F, 0.0F, -2.5F, 6.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.5F, 13.0F, 14.0F));
        PartDefinition back_right_leg = partdefinition.addOrReplaceChild("back_right_leg", CubeListBuilder.create().texOffs(2, 35).addBox(-2.5F, 0.0F, -2.5F, 6.0F, 11.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.5F, 13.0F, 14.0F));
        PartDefinition right_ear = partdefinition.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(57, 2).addBox(-6.0F, -1.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.5F, 1.25F, -11.5F));
        PartDefinition left_ear = partdefinition.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(54, 1).addBox(0.0F, -1.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(6.5F, 1.25F, -11.5F));

        return LayerDefinition.create(meshdefinition, 128, 64);
    }

    protected Iterable<ModelPart> headParts() {
        return ImmutableList.of(this.head);
    }

    protected Iterable<ModelPart> bodyParts() {
        return ImmutableList.of(this.body, this.rightFrontLeg, this.leftFrontLeg, this.rightHindLeg, this.leftHindLeg);
    }

    public void setupAnim(T p_102744_, float p_102745_, float p_102746_, float p_102747_, float p_102748_, float p_102749_) {
        this.rightEar.zRot = -0.6981317F - p_102746_ * Mth.sin(p_102745_);
        this.leftEar.zRot = 0.6981317F + p_102746_ * Mth.sin(p_102745_);
        this.head.yRot = p_102748_ * ((float)Math.PI / 180F);
        int i = p_102744_.getAttackAnimationRemainingTicks();
        float f = 1.0F - (float) Mth.abs(10 - 2 * i) / 10.0F;
        this.head.xRot = Mth.lerp(f, 0, -0.34906584F);
        if (p_102744_.isBaby()) {
            this.head.y = Mth.lerp(f, 5.0F, 10.0F);
            this.mane.z = -3.0F;
        } else {
            this.head.y = 5.0F;
            this.mane.z = -7.0F;
        }

        this.rightFrontLeg.xRot = Mth.cos(p_102745_) * 1.2F * p_102746_;
        this.leftFrontLeg.xRot = Mth.cos(p_102745_ + (float)Math.PI) * 1.2F * p_102746_;
        this.rightHindLeg.xRot = this.leftFrontLeg.xRot;
        this.leftHindLeg.xRot = this.rightFrontLeg.xRot;
    }
}
