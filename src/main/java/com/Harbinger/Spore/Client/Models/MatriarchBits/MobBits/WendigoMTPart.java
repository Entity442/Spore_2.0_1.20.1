package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;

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


public class WendigoMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart ArmLeft;
	private final ModelPart ArmLeftSeg2;
	private final ModelPart LeftArmFungus;
	private final ModelPart ArmLeftSeg3;
	private final ModelPart LeftHand;
	private final ModelPart ArmRight;
	private final ModelPart ArmRightFungus;
	private final ModelPart ArmRightSeg2;
	private final ModelPart ArmRightSeg3;
	private final ModelPart Tumors;
	private final ModelPart RightHand;

	public WendigoMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.ArmLeft = this.segment.getChild("ArmLeft");
		this.ArmLeftSeg2 = this.ArmLeft.getChild("ArmLeftSeg2");
		this.LeftArmFungus = this.ArmLeftSeg2.getChild("LeftArmFungus");
		this.ArmLeftSeg3 = this.ArmLeftSeg2.getChild("ArmLeftSeg3");
		this.LeftHand = this.ArmLeftSeg3.getChild("LeftHand");
		this.ArmRight = this.segment.getChild("ArmRight");
		this.ArmRightFungus = this.ArmRight.getChild("ArmRightFungus");
		this.ArmRightSeg2 = this.ArmRight.getChild("ArmRightSeg2");
		this.ArmRightSeg3 = this.ArmRightSeg2.getChild("ArmRightSeg3");
		this.Tumors = this.ArmRightSeg3.getChild("Tumors");
		this.RightHand = this.ArmRightSeg3.getChild("RightHand");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition ArmLeft = segment.addOrReplaceChild("ArmLeft", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -5.05F, -3.45F, 1.9199F, -1.5272F, -3.1416F));

		PartDefinition ArmSeg1_r1 = ArmLeft.addOrReplaceChild("ArmSeg1_r1", CubeListBuilder.create().texOffs(0, 64).addBox(-2.5F, -5.0F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 4.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition ArmLeftSeg2 = ArmLeft.addOrReplaceChild("ArmLeftSeg2", CubeListBuilder.create().texOffs(18, 80).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 8.25F, 0.0F, 0.9163F, 0.0F, 0.0F));

		PartDefinition LeftArmFungus = ArmLeftSeg2.addOrReplaceChild("LeftArmFungus", CubeListBuilder.create(), PartPose.offset(17.0F, 10.0F, 0.9F));

		PartDefinition Fungus_r1 = LeftArmFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(25, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -7.25F, -0.9F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = LeftArmFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(39, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -7.25F, -0.9F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r3 = LeftArmFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(25, 0).addBox(-4.25F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.0F, -4.25F, -0.9F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = LeftArmFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(53, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -4.25F, -0.9F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition ArmLeftSeg3 = ArmLeftSeg2.addOrReplaceChild("ArmLeftSeg3", CubeListBuilder.create().texOffs(84, 3).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition LeftHand = ArmLeftSeg3.addOrReplaceChild("LeftHand", CubeListBuilder.create().texOffs(111, 10).addBox(0.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, -0.1F));

		PartDefinition cube_r1 = LeftHand.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(111, 10).addBox(1.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r2 = LeftHand.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(111, 10).addBox(-1.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition ArmRight = segment.addOrReplaceChild("ArmRight", CubeListBuilder.create().texOffs(0, 64).addBox(-5.0F, -1.0F, -2.5F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 2.95F, 2.45F, -0.4218F, -1.2923F, 2.2353F));

		PartDefinition ArmRightFungus = ArmRight.addOrReplaceChild("ArmRightFungus", CubeListBuilder.create(), PartPose.offset(-2.4663F, 2.0501F, 0.9325F));

		PartDefinition Tumor_r1 = ArmRightFungus.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(3, 44).addBox(0.25F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7837F, -3.5501F, 1.1675F, -2.2198F, -0.3183F, 0.7016F));

		PartDefinition Tumor_r2 = ArmRightFungus.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(1, 45).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.9752F, -2.6448F, 0.7136F, -1.7131F, 0.0729F, 1.1776F));

		PartDefinition Tumor_r3 = ArmRightFungus.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(3, 44).addBox(-3.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8578F, -1.6395F, -0.1184F, -2.4069F, -0.1222F, 1.0027F));

		PartDefinition Fungus_r5 = ArmRightFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(53, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 4.9499F, -0.8325F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition Fungus_r6 = ArmRightFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(25, 0).addBox(-4.25F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 4.9499F, -0.8325F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r7 = ArmRightFungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(53, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, 0.9499F, 0.0675F, 0.0602F, -0.5154F, 0.0523F));

		PartDefinition Fungus_r8 = ArmRightFungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(39, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0337F, -2.0501F, -1.8325F, -0.1797F, 0.4891F, -0.195F));

		PartDefinition Fungus_r9 = ArmRightFungus.addOrReplaceChild("Fungus_r9", CubeListBuilder.create().texOffs(39, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, -2.0501F, -1.8325F, -0.7227F, -0.2399F, 0.1871F));

		PartDefinition Fungus_r10 = ArmRightFungus.addOrReplaceChild("Fungus_r10", CubeListBuilder.create().texOffs(25, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0337F, 0.9499F, 0.0675F, 0.3979F, 0.4891F, 0.195F));

		PartDefinition ArmRightSeg2 = ArmRight.addOrReplaceChild("ArmRightSeg2", CubeListBuilder.create().texOffs(18, 80).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 8.25F, 0.0F, 0.9163F, 0.0F, 0.0F));

		PartDefinition ArmRightSeg3 = ArmRightSeg2.addOrReplaceChild("ArmRightSeg3", CubeListBuilder.create().texOffs(84, 3).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Tumors = ArmRightSeg3.addOrReplaceChild("Tumors", CubeListBuilder.create(), PartPose.offset(-0.5F, 5.5F, 0.5F));

		PartDefinition Tumor_r4 = Tumors.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(2, 46).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9499F, 0.0187F, -0.5893F, -0.9741F, 1.3332F, -0.5797F));

		PartDefinition Tumor_r5 = Tumors.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(3, 46).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4035F, 0.8105F, 0.5249F));

		PartDefinition RightHand = ArmRightSeg3.addOrReplaceChild("RightHand", CubeListBuilder.create().texOffs(111, 10).addBox(0.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition cube_r3 = RightHand.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(111, 10).addBox(1.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r4 = RightHand.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(111, 10).addBox(-1.0F, -1.0F, -4.0F, 0.0F, 11.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1309F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(ArmLeft,Mth.sin(ageInTicks/5)/6);
		animateTentacleX(ArmRight,Mth.cos(ageInTicks/7)/6);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}