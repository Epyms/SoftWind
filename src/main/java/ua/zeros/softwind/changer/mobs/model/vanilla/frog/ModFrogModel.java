package ua.zeros.softwind.changer.mobs.model.vanilla.frog;

import net.minecraft.client.animation.definitions.FrogAnimation;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.animal.frog.Frog;

@SuppressWarnings({"FieldCanBeLocal", "NullableProblems", "unused"})
public class ModFrogModel <T extends Frog> extends HierarchicalModel<T> {

    private static final float MAX_WALK_ANIMATION_SPEED = 1.5F;
    private static final float MAX_SWIM_ANIMATION_SPEED = 1.0F;
    private static final float WALK_ANIMATION_SCALE_FACTOR = 2.5F;
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart bone;
    private final ModelPart bone2;
    private final ModelPart eyes;
    private final ModelPart tongue;
    private final ModelPart body;
    private final ModelPart croaking_body;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart left_leg;
    private final ModelPart tongue2;
    private final ModelPart right_leg;


    public ModFrogModel(ModelPart modelPart) {
        this.root = modelPart.getChild("root");
        this.head = this.root.getChild("head");
        this.bone = this.head.getChild("bone");
        this.bone2 = this.bone.getChild("bone2");
        this.eyes = this.root.getChild("eyes");
        this.tongue = this.root.getChild("tongue");
        this.body = this.root.getChild("body");
        this.croaking_body = this.root.getChild("croaking_body");
        this.left_arm = this.root.getChild("left_arm");
        this.right_arm = this.root.getChild("right_arm");
        this.left_leg = this.root.getChild("left_leg");
        this.tongue2 = this.left_leg.getChild("tongue2");
        this.right_leg = this.root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 3.0F));
        PartDefinition bone = head.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.1745F, 0.0F, 0.0F));
        PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0869F, -0.0076F, -0.0869F));
        PartDefinition eyes = root.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(-0.5F, -4.0F, 5.0F));
        PartDefinition tongue = root.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(17, 17).addBox(-1.5F, 0.0F, -8.85F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.1F, 5.0F));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 1).mirror().addBox(-4.5F, -6.0F, -8.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -2.0F, 4.0F));
        PartDefinition croaking_body = root.addOrReplaceChild("croaking_body", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, -1.0F));
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(1, 33).addBox(-2.5F, 2.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(14, 40).addBox(-4.0F, 3.01F, -5.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -3.0F, -2.5F));
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(1, 39).addBox(-0.5F, 2.0F, -0.75F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(2, 40).addBox(-4.0F, 3.01F, -5.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -3.0F, -2.5F));
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 27).addBox(-2.0F, 2.0F, -3.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(2, 32).addBox(-2.0F, 3.01F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(3.5F, -3.0F, 4.0F));
        PartDefinition tongue2 = left_leg.addOrReplaceChild("tongue2", CubeListBuilder.create(), PartPose.offset(-3.5F, -0.1F, 1.0F));
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(2, 27).addBox(-1.0F, 2.0F, -3.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(18, 32).addBox(-6.0F, 3.01F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.5F, -3.0F, 4.0F));
        return LayerDefinition.create(meshdefinition, 48, 48);
    }

    public void setupAnim(T p_233372_, float p_233373_, float p_233374_, float p_233375_, float p_233376_, float p_233377_) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animate(p_233372_.jumpAnimationState, FrogAnimation.FROG_JUMP, p_233375_);
        this.animate(p_233372_.croakAnimationState, FrogAnimation.FROG_CROAK, p_233375_);
        this.animate(p_233372_.tongueAnimationState, FrogAnimation.FROG_TONGUE, p_233375_);
        if (p_233372_.isInWaterOrBubble()) {
            this.animateWalk(FrogAnimation.FROG_SWIM, p_233373_, p_233374_, 1.0F, 2.5F);
        } else {
            this.animateWalk(FrogAnimation.FROG_WALK, p_233373_, p_233374_, 1.5F, 2.5F);
        }

        this.animate(p_233372_.swimIdleAnimationState, FrogAnimation.FROG_IDLE_WATER, p_233375_);
        this.croaking_body.visible = p_233372_.croakAnimationState.isStarted();
    }

    public ModelPart root() {
        return this.root;
    }
}
