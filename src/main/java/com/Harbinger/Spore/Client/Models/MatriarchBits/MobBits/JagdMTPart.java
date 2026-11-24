package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class JagdMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Neck;
	private final ModelPart NeckSeg2;
	private final ModelPart Head;
	private final ModelPart crown1;
	private final ModelPart Jaw;
	private final ModelPart LeftJawJoint;
	private final ModelPart LeftJaw;
	private final ModelPart RightJawJoint;
	private final ModelPart RightJaw;
	private final ModelPart TopJawJoint;
	private final ModelPart TopJaw;
	private final ModelPart Tongue;
	private final ModelPart BTongue2;
	private final ModelPart BTongue3;

	public JagdMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Neck = this.segment.getChild("Neck");
		this.NeckSeg2 = this.Neck.getChild("NeckSeg2");
		this.Head = this.NeckSeg2.getChild("Head");
		this.crown1 = this.Head.getChild("crown1");
		this.Jaw = this.Head.getChild("Jaw");
		this.LeftJawJoint = this.Jaw.getChild("LeftJawJoint");
		this.LeftJaw = this.LeftJawJoint.getChild("LeftJaw");
		this.RightJawJoint = this.Jaw.getChild("RightJawJoint");
		this.RightJaw = this.RightJawJoint.getChild("RightJaw");
		this.TopJawJoint = this.Jaw.getChild("TopJawJoint");
		this.TopJaw = this.TopJawJoint.getChild("TopJaw");
		this.Tongue = this.Jaw.getChild("Tongue");
		this.BTongue2 = this.Tongue.getChild("BTongue2");
		this.BTongue3 = this.BTongue2.getChild("BTongue3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Neck = segment.addOrReplaceChild("Neck", CubeListBuilder.create().texOffs(30, 52).addBox(-1.75F, -3.0F, -1.5F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.0706F, -0.1983F, 0.51F, 1.4771F, -0.0737F));

		PartDefinition SpineSeg_r1 = Neck.addOrReplaceChild("SpineSeg_r1", CubeListBuilder.create().texOffs(9, 66).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5F, 2.5F, 0.0203F, -0.1509F, -0.2666F));

		PartDefinition NeckSeg2 = Neck.addOrReplaceChild("NeckSeg2", CubeListBuilder.create().texOffs(30, 52).addBox(-1.75F, -4.0F, -1.5F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.12F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition SpineSeg_r2 = NeckSeg2.addOrReplaceChild("SpineSeg_r2", CubeListBuilder.create().texOffs(0, 39).addBox(-1.0F, -5.5F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 1.0F, 2.25F, 0.0433F, -0.0184F, 0.0395F));

		PartDefinition Head = NeckSeg2.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -1.5F, 8.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.915F, 1.1484F, 2.3126F, 0.0F, 3.1416F));

		PartDefinition crown1 = Head.addOrReplaceChild("crown1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3899F, -4.9881F, 3.3038F, 0.2182F, 0.0F, 0.3054F));

		PartDefinition Petal4_r1 = crown1.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(0, 13).addBox(-3.75F, -4.0F, 0.5F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8861F, 0.0399F, 0.5245F, 0.1745F, -0.4363F, 0.0F));

		PartDefinition Petal3_r1 = crown1.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(0, 27).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4625F, 0.3603F, 0.6159F, 0.3031F, 0.5483F, -0.0492F));

		PartDefinition Petal2_r1 = crown1.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, -4.0F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1139F, -3.9601F, 0.5245F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = crown1.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(0, 27).addBox(-4.25F, -2.75F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3192F, 2.7861F, -0.336F, 0.9596F, 0.0395F, 0.0184F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -5.5F));

		PartDefinition LeftJawJoint = Jaw.addOrReplaceChild("LeftJawJoint", CubeListBuilder.create(), PartPose.offset(2.3591F, -0.4226F, 2.6409F));

		PartDefinition LeftJaw = LeftJawJoint.addOrReplaceChild("LeftJaw", CubeListBuilder.create().texOffs(1, 53).addBox(-2.0F, -7.0F, -1.0F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.0036F, -0.7854F, 0.0F));

		PartDefinition Teeth_r1 = LeftJaw.addOrReplaceChild("Teeth_r1", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7022F, -3.5F, 0.5289F, 0.1543F, -0.8625F, -0.202F));

		PartDefinition Teeth_r2 = LeftJaw.addOrReplaceChild("Teeth_r2", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7022F, -3.5F, 0.5289F, -0.2041F, -0.8547F, 0.2677F));

		PartDefinition Teeth_r3 = LeftJaw.addOrReplaceChild("Teeth_r3", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4205F, -3.5F, 0.7789F, -0.2041F, 0.8547F, -0.2677F));

		PartDefinition Teeth_r4 = LeftJaw.addOrReplaceChild("Teeth_r4", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4205F, -3.5F, 0.7789F, 0.1543F, 0.8625F, 0.202F));

		PartDefinition Teeth_r5 = LeftJaw.addOrReplaceChild("Teeth_r5", CubeListBuilder.create().texOffs(41, 69).addBox(-2.5F, -0.75F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -6.3056F, 0.7923F, 0.6644F, -0.1932F, -0.102F));

		PartDefinition JawFront_r1 = LeftJaw.addOrReplaceChild("JawFront_r1", CubeListBuilder.create().texOffs(67, 18).addBox(-2.0F, -0.5F, 0.25F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -6.5F, -1.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition JawOuter_r1 = LeftJaw.addOrReplaceChild("JawOuter_r1", CubeListBuilder.create().texOffs(21, 64).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6215F, -3.5F, 0.0547F, 0.0F, 2.4435F, 0.0F));

		PartDefinition JawInner_r1 = LeftJaw.addOrReplaceChild("JawInner_r1", CubeListBuilder.create().texOffs(21, 64).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6428F, -3.5F, 0.266F, 0.0F, -2.3998F, 0.0F));

		PartDefinition RightJawJoint = Jaw.addOrReplaceChild("RightJawJoint", CubeListBuilder.create(), PartPose.offset(-2.3591F, -0.4226F, 2.6409F));

		PartDefinition RightJaw = RightJawJoint.addOrReplaceChild("RightJaw", CubeListBuilder.create().texOffs(1, 53).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.0036F, 0.7854F, 0.0F));

		PartDefinition Teeth_r6 = RightJaw.addOrReplaceChild("Teeth_r6", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7022F, -3.5F, 0.5289F, 0.1543F, 0.8625F, 0.202F));

		PartDefinition Teeth_r7 = RightJaw.addOrReplaceChild("Teeth_r7", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7022F, -3.5F, 0.5289F, -0.2041F, 0.8547F, -0.2677F));

		PartDefinition Teeth_r8 = RightJaw.addOrReplaceChild("Teeth_r8", CubeListBuilder.create().texOffs(44, 78).addBox(0.0F, -3.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4205F, -3.5F, 0.7789F, -0.2041F, -0.8547F, 0.2677F));

		PartDefinition Teeth_r9 = RightJaw.addOrReplaceChild("Teeth_r9", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.5F, 0.0F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4205F, -3.5F, 0.7789F, 0.1543F, -0.8625F, -0.202F));

		PartDefinition Teeth_r10 = RightJaw.addOrReplaceChild("Teeth_r10", CubeListBuilder.create().texOffs(41, 69).addBox(-2.5F, -0.75F, 0.25F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -6.3056F, 0.7923F, 0.6644F, 0.1932F, 0.102F));

		PartDefinition JawFront_r2 = RightJaw.addOrReplaceChild("JawFront_r2", CubeListBuilder.create().texOffs(67, 18).addBox(-3.0F, -0.5F, 0.25F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -6.5F, -1.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition JawOuter_r2 = RightJaw.addOrReplaceChild("JawOuter_r2", CubeListBuilder.create().texOffs(21, 64).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6215F, -3.5F, 0.0547F, 0.0F, -2.5307F, 0.0F));

		PartDefinition JawInner_r2 = RightJaw.addOrReplaceChild("JawInner_r2", CubeListBuilder.create().texOffs(21, 64).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6428F, -3.5F, 0.266F, 0.0F, 2.4871F, 0.0F));

		PartDefinition TopJawJoint = Jaw.addOrReplaceChild("TopJawJoint", CubeListBuilder.create(), PartPose.offset(-0.3591F, -4.2273F, 5.702F));

		PartDefinition TopJaw = TopJawJoint.addOrReplaceChild("TopJaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition Teeth_r11 = TopJaw.addOrReplaceChild("Teeth_r11", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6844F, -6.4743F, -0.8718F, -2.8589F, 1.2041F, -2.7924F));

		PartDefinition Teeth_r12 = TopJaw.addOrReplaceChild("Teeth_r12", CubeListBuilder.create().texOffs(44, 74).addBox(0.0F, -3.0F, -1.0F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3628F, -5.4234F, -1.6736F, 3.0795F, 1.0022F, 3.0612F));

		PartDefinition Teeth_r13 = TopJaw.addOrReplaceChild("Teeth_r13", CubeListBuilder.create().texOffs(44, 76).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4587F, -6.0923F, -1.1885F, 2.8996F, -0.9824F, -2.8262F));

		PartDefinition Teeth_r14 = TopJaw.addOrReplaceChild("Teeth_r14", CubeListBuilder.create().texOffs(44, 74).mirror().addBox(0.0F, -3.0F, -1.0F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.2413F, -6.1418F, -2.1211F, -2.9873F, -0.8625F, 2.9396F));

		PartDefinition Teeth_r15 = TopJaw.addOrReplaceChild("Teeth_r15", CubeListBuilder.create().texOffs(41, 69).addBox(-2.0F, -0.75F, -0.25F, 6.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.3056F, -0.7923F, -0.6596F, -0.1588F, 0.0748F));

		PartDefinition JawFront_r3 = TopJaw.addOrReplaceChild("JawFront_r3", CubeListBuilder.create().texOffs(59, 0).addBox(-3.0F, -0.5F, -2.25F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -8.5F, 1.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition JawRight_r1 = TopJaw.addOrReplaceChild("JawRight_r1", CubeListBuilder.create().texOffs(0, 65).addBox(-6.25F, -5.5F, 4.0F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7183F, -3.5F, 0.5F, 0.0F, -0.8727F, 0.0F));

		PartDefinition JawInner_r3 = TopJaw.addOrReplaceChild("JawInner_r3", CubeListBuilder.create().texOffs(0, 65).addBox(-0.25F, -5.5F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -3.5F, 0.5F, 0.0F, 0.8727F, 0.0F));

		PartDefinition JawBase_r1 = TopJaw.addOrReplaceChild("JawBase_r1", CubeListBuilder.create().texOffs(0, 53).addBox(-2.5F, -4.5F, -0.5F, 5.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Tongue = Jaw.addOrReplaceChild("Tongue", CubeListBuilder.create().texOffs(43, 22).addBox(-2.0F, -0.5F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.6499F, 4.9916F, -0.7691F, 0.0F, 0.0F));

		PartDefinition BTongue2 = Tongue.addOrReplaceChild("BTongue2", CubeListBuilder.create().texOffs(49, 14).addBox(-1.5F, -0.5F, -6.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition BTongue3 = BTongue2.addOrReplaceChild("BTongue3", CubeListBuilder.create().texOffs(55, 29).addBox(-1.0F, -0.5F, -6.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.6545F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animateTentacleX(Jaw,Mth.cos(ageInTicks/6)/5);
		animateTentacleZ(RightJaw,Mth.cos(ageInTicks/6)/6);
		animateTentacleZ(LeftJaw,-RightJaw.zRot);
		animateTentacleX(Tongue,Mth.cos(ageInTicks/6)/5);
		animateTentacleX(BTongue2,Tongue.xRot);
		animateTentacleX(BTongue3,Tongue.xRot);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}