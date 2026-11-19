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

import java.util.List;

public class VanguardMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel,ItemUsageMT{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart RightArmTop;
	private final ModelPart RightArmTopFoliage;
	private final ModelPart RightArmBottom;
	private final ModelPart RightArmBottomFoliage;
	private final ModelPart Head;
	private final ModelPart UpperHead;
	private final ModelPart EyeTendrils;
	private final ModelPart LT1;
	private final ModelPart LT1Seg2;
	private final ModelPart LT2;
	private final ModelPart LT2Seg2;
	private final ModelPart LT3;
	private final ModelPart LT3Seg2;
	private final ModelPart HeadFoliage;
	private final ModelPart HeadPetalCrowns;
	private final ModelPart HeadCrown1;
	private final ModelPart HeadCrown2;
	private final ModelPart HeadCrown3;
	private final ModelPart HeadSparseFoliage;
	private final ModelPart HeadTumors;
	private final ModelPart HeadTumorCluster1;
	private final ModelPart HeadTumorCluster2;
	private final ModelPart LowerJaw;
	private final ModelPart Tendril4Eye;
	private final ModelPart Seg2Tendril4;
	private final ModelPart Seg3Tendril4;
	private final ModelPart Eye;
	private final ModelPart EyeTumors;
	private final ModelPart VigilEye;
	private final ModelPart pupil;

	public VanguardMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightArmTop = this.RightArm.getChild("RightArmTop");
		this.RightArmTopFoliage = this.RightArmTop.getChild("RightArmTopFoliage");
		this.RightArmBottom = this.RightArm.getChild("RightArmBottom");
		this.RightArmBottomFoliage = this.RightArmBottom.getChild("RightArmBottomFoliage");
		this.Head = this.segment.getChild("Head");
		this.UpperHead = this.Head.getChild("UpperHead");
		this.EyeTendrils = this.UpperHead.getChild("EyeTendrils");
		this.LT1 = this.EyeTendrils.getChild("LT1");
		this.LT1Seg2 = this.LT1.getChild("LT1Seg2");
		this.LT2 = this.EyeTendrils.getChild("LT2");
		this.LT2Seg2 = this.LT2.getChild("LT2Seg2");
		this.LT3 = this.EyeTendrils.getChild("LT3");
		this.LT3Seg2 = this.LT3.getChild("LT3Seg2");
		this.HeadFoliage = this.UpperHead.getChild("HeadFoliage");
		this.HeadPetalCrowns = this.HeadFoliage.getChild("HeadPetalCrowns");
		this.HeadCrown1 = this.HeadPetalCrowns.getChild("HeadCrown1");
		this.HeadCrown2 = this.HeadPetalCrowns.getChild("HeadCrown2");
		this.HeadCrown3 = this.HeadPetalCrowns.getChild("HeadCrown3");
		this.HeadSparseFoliage = this.HeadFoliage.getChild("HeadSparseFoliage");
		this.HeadTumors = this.UpperHead.getChild("HeadTumors");
		this.HeadTumorCluster1 = this.HeadTumors.getChild("HeadTumorCluster1");
		this.HeadTumorCluster2 = this.HeadTumors.getChild("HeadTumorCluster2");
		this.LowerJaw = this.Head.getChild("LowerJaw");
		this.Tendril4Eye = this.segment.getChild("Tendril4Eye");
		this.Seg2Tendril4 = this.Tendril4Eye.getChild("Seg2Tendril4");
		this.Seg3Tendril4 = this.Seg2Tendril4.getChild("Seg3Tendril4");
		this.Eye = this.Seg3Tendril4.getChild("Eye");
		this.EyeTumors = this.Eye.getChild("EyeTumors");
		this.VigilEye = this.Eye.getChild("VigilEye");
		this.pupil = this.VigilEye.getChild("pupil");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -1.5F, 0.1F, 0.0F, 0.0F, 0.9599F));

		PartDefinition RightArmTop = RightArm.addOrReplaceChild("RightArmTop", CubeListBuilder.create().texOffs(8, 91).addBox(-3.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(13, 109).addBox(-3.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightArmTopFoliage = RightArmTop.addOrReplaceChild("RightArmTopFoliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightArmTopFoliage2_r1 = RightArmTopFoliage.addOrReplaceChild("RightArmTopFoliage2_r1", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 7.3F, -1.4F, 0.4129F, 0.3201F, -0.1346F));

		PartDefinition RightArmTopFoliage1_r1 = RightArmTopFoliage.addOrReplaceChild("RightArmTopFoliage1_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, 5.3F, 0.9F, -0.3491F, 0.0F, -0.1571F));

		PartDefinition RightArmBottom = RightArm.addOrReplaceChild("RightArmBottom", CubeListBuilder.create(), PartPose.offset(-1.0326F, 8.9497F, 0.0F));

		PartDefinition RightArmBottom_r1 = RightArmBottom.addOrReplaceChild("RightArmBottom_r1", CubeListBuilder.create().texOffs(92, 28).addBox(-2.0641F, 0.2006F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0675F, -0.1503F, 0.0F, 0.0F, 0.0F, -0.0349F));

		PartDefinition RightArmBottomFoliage = RightArmBottom.addOrReplaceChild("RightArmBottomFoliage", CubeListBuilder.create(), PartPose.offset(1.0326F, -8.9497F, 0.0F));

		PartDefinition RightArmBottomFoliage2_r1 = RightArmBottomFoliage.addOrReplaceChild("RightArmBottomFoliage2_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 13.7F, -1.9F, 0.323F, -0.9259F, -0.4185F));

		PartDefinition RightArmBottomFoliage1_r1 = RightArmBottomFoliage.addOrReplaceChild("RightArmBottomFoliage1_r1", CubeListBuilder.create().texOffs(107, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 11.3F, -0.1F, 0.6601F, 1.2544F, 0.4786F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(82, 14).addBox(-4.1693F, -0.8699F, -2.4694F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1693F, 0.2699F, 3.3694F, 0.0F, 2.9234F, 0.0F));

		PartDefinition UpperHead = Head.addOrReplaceChild("UpperHead", CubeListBuilder.create().texOffs(36, 36).addBox(-4.1693F, -8.8699F, -6.4694F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(106, 0).addBox(-1.1693F, -2.8699F, -8.4694F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(82, 70).addBox(-4.1693F, -0.8699F, -6.4694F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition EyeTendrils = UpperHead.addOrReplaceChild("EyeTendrils", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5841F, -3.2804F, -6.0171F, 1.6144F, 0.0F, 0.0F));

		PartDefinition LT1 = EyeTendrils.addOrReplaceChild("LT1", CubeListBuilder.create().texOffs(52, 103).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0816F, 1.2335F, -0.2848F, -0.1745F, -0.3054F, 0.0F));

		PartDefinition LT1Seg2 = LT1.addOrReplaceChild("LT1Seg2", CubeListBuilder.create().texOffs(60, 103).addBox(-1.0F, -4.2F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(-0.0522F, -2.9848F, 0.1656F, -0.5236F, -0.3054F, 0.0F));

		PartDefinition LT2 = EyeTendrils.addOrReplaceChild("LT2", CubeListBuilder.create().texOffs(52, 103).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(1.1997F, 1.2933F, -0.1967F, -2.8324F, -0.7976F, 3.0438F));

		PartDefinition LT2Seg2 = LT2.addOrReplaceChild("LT2Seg2", CubeListBuilder.create().texOffs(60, 103).addBox(-1.0F, -4.15F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(-0.0389F, -3.2663F, 0.0449F, -0.5236F, -0.2618F, 0.0873F));

		PartDefinition LT3 = EyeTendrils.addOrReplaceChild("LT3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2397F, 0.8012F, 0.9481F, -2.8979F, -1.0862F, -3.118F));

		PartDefinition LT3Seg1_r1 = LT3.addOrReplaceChild("LT3Seg1_r1", CubeListBuilder.create().texOffs(52, 103).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.1463F, -1.7324F, -0.075F, 0.0F, -0.3491F, 0.0F));

		PartDefinition LT3Seg2 = LT3.addOrReplaceChild("LT3Seg2", CubeListBuilder.create().texOffs(60, 103).addBox(-1.0F, -4.3F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(0.1899F, -2.636F, -0.1056F, 0.4363F, -0.6545F, 0.5236F));

		PartDefinition HeadFoliage = UpperHead.addOrReplaceChild("HeadFoliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition HeadPetalCrowns = HeadFoliage.addOrReplaceChild("HeadPetalCrowns", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition HeadCrown1 = HeadPetalCrowns.addOrReplaceChild("HeadCrown1", CubeListBuilder.create(), PartPose.offsetAndRotation(4.1557F, -7.6199F, -4.2444F, 0.2079F, -0.0916F, 0.4093F));

		PartDefinition HeadCrown3Petal4_r1 = HeadCrown1.addOrReplaceChild("HeadCrown3Petal4_r1", CubeListBuilder.create().texOffs(107, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, -0.55F, 2.475F, 1.5987F, -0.809F, -1.4656F));

		PartDefinition HeadCrown3Petal3_r1 = HeadCrown1.addOrReplaceChild("HeadCrown3Petal3_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.525F, -0.85F, -0.125F, 3.1206F, 0.0406F, -2.4075F));

		PartDefinition HeadCrown2Petal2_r1 = HeadCrown1.addOrReplaceChild("HeadCrown2Petal2_r1", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, 0.25F, -3.125F, -1.3678F, 1.0218F, -1.0041F));

		PartDefinition HeadCrown1Petal1_r1 = HeadCrown1.addOrReplaceChild("HeadCrown1Petal1_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.575F, 0.85F, 0.175F, 0.2223F, -0.2149F, -0.4082F));

		PartDefinition HeadCrown2 = HeadPetalCrowns.addOrReplaceChild("HeadCrown2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9443F, -8.5199F, -4.2444F, 0.0826F, 0.0903F, -0.4449F));

		PartDefinition HeadCrown2Petal4_r1 = HeadCrown2.addOrReplaceChild("HeadCrown2Petal4_r1", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, -0.55F, 2.475F, 1.5987F, -0.809F, -1.4656F));

		PartDefinition HeadCrown2Petal3_r1 = HeadCrown2.addOrReplaceChild("HeadCrown2Petal3_r1", CubeListBuilder.create().texOffs(107, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.525F, -0.85F, -0.125F, 3.1206F, 0.0406F, -2.4075F));

		PartDefinition HeadCrown2Petal2_r2 = HeadCrown2.addOrReplaceChild("HeadCrown2Petal2_r2", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, 0.25F, -3.125F, -1.3678F, 1.0218F, -1.0041F));

		PartDefinition HeadCrown2Petal1_r1 = HeadCrown2.addOrReplaceChild("HeadCrown2Petal1_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.575F, 0.85F, 0.175F, 0.2223F, -0.2149F, -0.4082F));

		PartDefinition HeadCrown3 = HeadPetalCrowns.addOrReplaceChild("HeadCrown3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.9557F, -5.5199F, 2.9556F, -1.7145F, 0.004F, -0.4323F));

		PartDefinition HeadCrown3Petal4_r2 = HeadCrown3.addOrReplaceChild("HeadCrown3Petal4_r2", CubeListBuilder.create().texOffs(107, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, -0.55F, 2.475F, 1.5987F, -0.809F, -1.4656F));

		PartDefinition HeadCrown3Petal3_r2 = HeadCrown3.addOrReplaceChild("HeadCrown3Petal3_r2", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.525F, -0.85F, -0.125F, 3.1206F, 0.0406F, -2.4075F));

		PartDefinition HeadCrown3Petal2_r1 = HeadCrown3.addOrReplaceChild("HeadCrown3Petal2_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.675F, 0.25F, -3.125F, -1.3678F, 1.0218F, -1.0041F));

		PartDefinition HeadCrown3Petal1_r1 = HeadCrown3.addOrReplaceChild("HeadCrown3Petal1_r1", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.575F, 0.85F, 0.175F, 0.2223F, -0.2149F, -0.4082F));

		PartDefinition HeadSparseFoliage = HeadFoliage.addOrReplaceChild("HeadSparseFoliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition HeadSparseFoliage3_r1 = HeadSparseFoliage.addOrReplaceChild("HeadSparseFoliage3_r1", CubeListBuilder.create().texOffs(107, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1693F, -4.0699F, -2.1694F, 0.346F, -0.6226F, -0.3787F));

		PartDefinition HeadSparseFoliage2_r1 = HeadSparseFoliage.addOrReplaceChild("HeadSparseFoliage2_r1", CubeListBuilder.create().texOffs(107, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3693F, -6.6699F, -5.6694F, 0.3054F, 0.4126F, -0.0457F));

		PartDefinition HeadSparseFoliage1_r1 = HeadSparseFoliage.addOrReplaceChild("HeadSparseFoliage1_r1", CubeListBuilder.create().texOffs(107, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4307F, -1.6699F, -6.7694F, 0.2315F, -0.1243F, -0.1383F));

		PartDefinition HeadTumors = UpperHead.addOrReplaceChild("HeadTumors", CubeListBuilder.create(), PartPose.offset(4.0F, -4.0F, -1.0F));

		PartDefinition HeadTumorCluster1 = HeadTumors.addOrReplaceChild("HeadTumorCluster1", CubeListBuilder.create(), PartPose.offset(-4.7693F, -0.3699F, 2.5306F));

		PartDefinition HeadTumor2_r1 = HeadTumorCluster1.addOrReplaceChild("HeadTumor2_r1", CubeListBuilder.create().texOffs(96, 59).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.4F, 0.9F, 0.0F, -2.7338F, -0.1147F, 0.4246F));

		PartDefinition HeadTumor1_r1 = HeadTumorCluster1.addOrReplaceChild("HeadTumor1_r1", CubeListBuilder.create().texOffs(96, 59).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-0.4F, -0.9F, 0.0F, -2.0432F, -0.6191F, 0.1636F));

		PartDefinition HeadTumorCluster2 = HeadTumors.addOrReplaceChild("HeadTumorCluster2", CubeListBuilder.create(), PartPose.offset(-0.0026F, -0.0699F, 0.264F));

		PartDefinition HeadTumor5_r1 = HeadTumorCluster2.addOrReplaceChild("HeadTumor5_r1", CubeListBuilder.create().texOffs(96, 59).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.9F)), PartPose.offsetAndRotation(0.1333F, 0.6F, -0.7333F, -1.8437F, -0.1147F, 0.4246F));

		PartDefinition HeadTumor4_r1 = HeadTumorCluster2.addOrReplaceChild("HeadTumor4_r1", CubeListBuilder.create().texOffs(96, 59).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.1333F, 0.6F, 1.1667F, -2.7338F, -0.1147F, 0.4246F));

		PartDefinition HeadTumor3_r1 = HeadTumorCluster2.addOrReplaceChild("HeadTumor3_r1", CubeListBuilder.create().texOffs(96, 59).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(-0.2667F, -1.2F, -0.4333F, -2.0432F, -0.6191F, 0.1636F));

		PartDefinition LowerJaw = Head.addOrReplaceChild("LowerJaw", CubeListBuilder.create(), PartPose.offset(-0.3392F, -0.4276F, -2.8397F));

		PartDefinition LowerTeeth4_r1 = LowerJaw.addOrReplaceChild("LowerTeeth4_r1", CubeListBuilder.create().texOffs(112, 69).addBox(-3.5F, -1.0F, 0.0F, 7.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6159F, 1.7698F, -1.9485F, 0.6442F, -0.0699F, -0.0016F));

		PartDefinition LowerTeeth3_r1 = LowerJaw.addOrReplaceChild("LowerTeeth3_r1", CubeListBuilder.create().texOffs(99, 69).addBox(-1.5F, -1.0F, 0.0F, 5.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5841F, 1.1698F, -1.9485F, 1.4322F, 0.4519F, 1.5158F));

		PartDefinition LowerTeeth2_r1 = LowerJaw.addOrReplaceChild("LowerTeeth2_r1", CubeListBuilder.create().texOffs(97, 69).addBox(-3.5F, -1.0F, 0.0F, 7.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2159F, 2.3698F, -2.3485F, 1.2675F, 0.3664F, 1.1071F));

		PartDefinition LowerTeeth1_r1 = LowerJaw.addOrReplaceChild("LowerTeeth1_r1", CubeListBuilder.create().texOffs(97, 69).addBox(-3.5F, -1.0F, 0.0F, 7.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3159F, 4.0698F, -3.1485F, 0.9163F, -0.0053F, -0.0069F));

		PartDefinition LowerJaw_r1 = LowerJaw.addOrReplaceChild("LowerJaw_r1", CubeListBuilder.create().texOffs(72, 21).addBox(-4.0F, -0.5F, -3.5F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3699F, 2.1577F, -0.9297F, 1.209F, -0.0858F, -0.1103F));

		PartDefinition Tendril4Eye = segment.addOrReplaceChild("Tendril4Eye", CubeListBuilder.create().texOffs(99, 117).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0837F, 1.1943F, 0.7892F, 1.8548F, -1.113F, -1.0441F));

		PartDefinition Seg2Tendril4 = Tendril4Eye.addOrReplaceChild("Seg2Tendril4", CubeListBuilder.create().texOffs(90, 116).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0137F, -8.9634F, -0.0145F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg3Tendril4 = Seg2Tendril4.addOrReplaceChild("Seg3Tendril4", CubeListBuilder.create().texOffs(85, 105).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, -0.076F, 0.9161F));

		PartDefinition Eye = Seg3Tendril4.addOrReplaceChild("Eye", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition EyeTumor7_r1 = Eye.addOrReplaceChild("EyeTumor7_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.021F, -0.3113F, -0.1605F, 2.5292F, -1.0105F, 1.7016F));

		PartDefinition EyeTumors = Eye.addOrReplaceChild("EyeTumors", CubeListBuilder.create(), PartPose.offset(0.7352F, -5.5113F, -0.5891F));

		PartDefinition EyeTumor6_r1 = EyeTumors.addOrReplaceChild("EyeTumor6_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.8143F, -1.0F, -0.6714F, -2.3544F, -0.9188F, 0.9408F));

		PartDefinition EyeTumor5_r1 = EyeTumors.addOrReplaceChild("EyeTumor5_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(1.3857F, -1.8F, -1.9714F, 0.5412F, -1.2325F, -3.1249F));

		PartDefinition EyeTumor4_r1 = EyeTumors.addOrReplaceChild("EyeTumor4_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.2143F, -2.9F, 0.5286F, 0.5448F, -0.6242F, 3.0387F));

		PartDefinition EyeTumor3_r1 = EyeTumors.addOrReplaceChild("EyeTumor3_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(2.3857F, 0.4F, 1.0286F, -2.334F, -0.6115F, 0.9459F));

		PartDefinition EyeTumor2_r1 = EyeTumors.addOrReplaceChild("EyeTumor2_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3857F, 0.6F, -0.6714F, -2.2726F, 0.8455F, -0.2931F));

		PartDefinition EyeTumor1_r1 = EyeTumors.addOrReplaceChild("EyeTumor1_r1", CubeListBuilder.create().texOffs(52, 95).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4143F, -0.5F, 1.3286F, -2.0863F, -0.5335F, 1.9163F));

		PartDefinition VigilEye = Eye.addOrReplaceChild("VigilEye", CubeListBuilder.create().texOffs(0, 37).addBox(-4.0768F, -4.159F, -6.2317F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.0F)), PartPose.offsetAndRotation(0.657F, -6.2404F, -0.1375F, 1.8112F, -1.4215F, -2.4297F));

		PartDefinition pupil = VigilEye.addOrReplaceChild("pupil", CubeListBuilder.create().texOffs(98, 83).addBox(-2.5F, -2.5F, -1.5F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-1.0F)), PartPose.offset(-0.094F, -0.1531F, -5.6037F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val3 = -Mth.cos(ageInTicks/6)/7;
		float val4 = -Mth.sin(ageInTicks/6)/7;
		animateTentacleZ(Tendril4Eye,val3);
		animateTentacleY(Seg2Tendril4,val4);
		animateTentacleX(Seg2Tendril4,-val4);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public List<ModelPart> getModelList() {
		return List.of(segment,RightArm);
	}
}