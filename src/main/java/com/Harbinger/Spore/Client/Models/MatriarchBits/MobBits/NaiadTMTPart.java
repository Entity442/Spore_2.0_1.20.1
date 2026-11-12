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

public class NaiadTMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart RightArmTop;
	private final ModelPart Coral;
	private final ModelPart RightArmBottom;
	private final ModelPart Shell2;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmTop;
	private final ModelPart Shell;
	private final ModelPart LeftArmBottom;
	private final ModelPart Trident;
	private final ModelPart Tendons;
	private final ModelPart ArmTumors;

	public NaiadTMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Arms = this.segment.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightArmTop = this.RightArm.getChild("RightArmTop");
		this.Coral = this.RightArmTop.getChild("Coral");
		this.RightArmBottom = this.RightArm.getChild("RightArmBottom");
		this.Shell2 = this.RightArm.getChild("Shell2");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmTop = this.LeftArm.getChild("LeftArmTop");
		this.Shell = this.LeftArmTop.getChild("Shell");
		this.LeftArmBottom = this.LeftArm.getChild("LeftArmBottom");
		this.Trident = this.LeftArmBottom.getChild("Trident");
		this.Tendons = this.LeftArmBottom.getChild("Tendons");
		this.ArmTumors = this.LeftArmBottom.getChild("ArmTumors");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Arms = segment.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -0.5F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6F, 0.1F, 0.1F, -1.2632F, 0.5457F, 0.1634F));

		PartDefinition RightArmTop = RightArm.addOrReplaceChild("RightArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightArmTop_r1 = RightArmTop.addOrReplaceChild("RightArmTop_r1", CubeListBuilder.create().texOffs(80, 43).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 0.9F, -0.2F, 0.0F, 0.0F, 0.0873F));

		PartDefinition Coral = RightArmTop.addOrReplaceChild("Coral", CubeListBuilder.create(), PartPose.offset(4.6F, 26.9F, 4.1F));

		PartDefinition CoralFan4_r1 = Coral.addOrReplaceChild("CoralFan4_r1", CubeListBuilder.create().texOffs(98, 37).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2922F, -24.7264F, -5.3399F, -2.4607F, 0.2629F, 1.7669F));

		PartDefinition CoralFan3_r1 = Coral.addOrReplaceChild("CoralFan3_r1", CubeListBuilder.create().texOffs(98, 32).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4982F, -27.2F, -5.41F, -2.4551F, -0.2871F, 1.3313F));

		PartDefinition CoralFan2_r1 = Coral.addOrReplaceChild("CoralFan2_r1", CubeListBuilder.create().texOffs(66, 43).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0982F, -25.5F, -6.81F, 0.0F, -1.9897F, 0.0F));

		PartDefinition CoralFan1_r1 = Coral.addOrReplaceChild("CoralFan1_r1", CubeListBuilder.create().texOffs(98, 72).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7982F, -25.5F, -4.11F, 0.0F, 0.2793F, 0.0F));

		PartDefinition RightArmBottom = RightArm.addOrReplaceChild("RightArmBottom", CubeListBuilder.create(), PartPose.offset(-1.8F, 4.9F, 0.2F));

		PartDefinition RightArmFin_r1 = RightArmBottom.addOrReplaceChild("RightArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-1.0F, -3.0F, -2.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1F, 2.6F, 1.1F, 0.32F, -1.2426F, -0.2154F));

		PartDefinition RightArmBottom_r1 = RightArmBottom.addOrReplaceChild("RightArmBottom_r1", CubeListBuilder.create().texOffs(76, 73).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.6F, 1.8F, -0.4F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Shell2 = RightArm.addOrReplaceChild("Shell2", CubeListBuilder.create().texOffs(28, 80).addBox(-3.2F, -3.0F, -5.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(57, 99).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1F, -0.1F, 3.0F, 0.412F, -0.5864F, -0.6646F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.6F, 0.1F, 0.1F, -1.1925F, -0.6194F, -0.3577F));

		PartDefinition LeftArmTop = LeftArm.addOrReplaceChild("LeftArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftArmTop_r1 = LeftArmTop.addOrReplaceChild("LeftArmTop_r1", CubeListBuilder.create().texOffs(80, 64).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 0.9F, -0.2F, 0.0F, 0.0F, -0.0873F));

		PartDefinition Shell = LeftArmTop.addOrReplaceChild("Shell", CubeListBuilder.create().texOffs(44, 48).addBox(-3.2F, -3.0F, -5.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(52, 73).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F))
		.texOffs(77, 9).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.7F, -0.1F, -1.7F, 2.9979F, -0.0445F, -2.5475F));

		PartDefinition LeftArmBottom = LeftArm.addOrReplaceChild("LeftArmBottom", CubeListBuilder.create(), PartPose.offset(1.8F, 4.9F, 0.2F));

		PartDefinition Trident = LeftArmBottom.addOrReplaceChild("Trident", CubeListBuilder.create().texOffs(1, 104).addBox(-1.0229F, -10.3772F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(7, 109).addBox(-2.0229F, -6.3772F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(7, 109).addBox(-0.0229F, -6.3772F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(7, 103).addBox(0.9771F, -9.3772F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(7, 103).addBox(-3.0229F, -9.3772F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.1F, 0.1F, 3.1416F, 0.0F, -0.0873F));

		PartDefinition Tendons = LeftArmBottom.addOrReplaceChild("Tendons", CubeListBuilder.create(), PartPose.offset(-6.4F, 22.0F, 6.2F));

		PartDefinition Tendons4_r1 = Tendons.addOrReplaceChild("Tendons4_r1", CubeListBuilder.create().texOffs(16, 100).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -20.7F, -6.5F, 1.309F, -1.5359F, -1.6581F));

		PartDefinition Tendons3_r1 = Tendons.addOrReplaceChild("Tendons3_r1", CubeListBuilder.create().texOffs(16, 100).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4F, -20.7F, -6.5F, 1.8326F, -1.5359F, -1.6581F));

		PartDefinition Tendons2_r1 = Tendons.addOrReplaceChild("Tendons2_r1", CubeListBuilder.create().texOffs(15, 104).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -20.5F, -5.3F, -0.1745F, 0.0F, -0.0873F));

		PartDefinition Tendons1_r1 = Tendons.addOrReplaceChild("Tendons1_r1", CubeListBuilder.create().texOffs(15, 104).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -20.5F, -6.9F, 0.1745F, 0.0F, -0.0873F));

		PartDefinition ArmTumors = LeftArmBottom.addOrReplaceChild("ArmTumors", CubeListBuilder.create(), PartPose.offset(-0.1204F, 0.412F, -0.0061F));

		PartDefinition TridetTumor3_r1 = ArmTumors.addOrReplaceChild("TridetTumor3_r1", CubeListBuilder.create().texOffs(16, 72).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.1F)), PartPose.offsetAndRotation(0.0333F, 0.0F, 0.4667F, -1.252F, -1.0158F, 2.9276F));

		PartDefinition TridetTumor2_r1 = ArmTumors.addOrReplaceChild("TridetTumor2_r1", CubeListBuilder.create().texOffs(16, 72).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.0F)), PartPose.offsetAndRotation(0.3333F, 0.0F, -0.2333F, -2.4465F, -0.6582F, -2.476F));

		PartDefinition TridetTumor1_r1 = ArmTumors.addOrReplaceChild("TridetTumor1_r1", CubeListBuilder.create().texOffs(16, 72).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-1.2F)), PartPose.offsetAndRotation(-0.3667F, 0.0F, -0.2333F, 1.7878F, -0.5484F, -0.4378F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		animateTentacleX(RightArm,val);
		animateTentacleX(LeftArm,-val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}