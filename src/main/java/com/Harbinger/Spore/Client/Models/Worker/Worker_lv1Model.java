package com.Harbinger.Spore.Client.Models.Worker;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class Worker_lv1Model<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart worker;
	private final ModelPart Tail;
	private final ModelPart CalcifiedGrowths;
	private final ModelPart TopTail;
	private final ModelPart HangingFlesh;
	private final ModelPart MiddleTail;
	private final ModelPart EndTail;
	private final ModelPart UpperBody;
	private final ModelPart BaseBody;
	private final ModelPart MainBody;
	private final ModelPart ExposedSpine;
	private final ModelPart UpperJaw;
	private final ModelPart Eye;
	private final ModelPart Eye2;
	private final ModelPart Eye3;
	private final ModelPart MalformedSkullHelmet;
	private final ModelPart CalcifiedPieces;
	private final ModelPart BodyFungus;
	private final ModelPart HangingVeins;
	private final ModelPart FleshGrowths;
	private final ModelPart ExpandedFlesh;
	private final ModelPart ExpandedFlesh2;
	private final ModelPart ExpandedFlesh3;
	private final ModelPart ExposedRibcage;
	private final ModelPart ExposedRibs;
	private final ModelPart ExposedRibs2;
	private final ModelPart LowerJaw;
	private final ModelPart Limbs;
	private final ModelPart LeftFrontFoot;
	private final ModelPart MiddleLimb;
	private final ModelPart Tip;
	private final ModelPart ExpandedFlesh4;
	private final ModelPart LeftBackFoot;
	private final ModelPart MiddleLimb2;
	private final ModelPart Tip2;
	private final ModelPart ExpandedFlesh5;
	private final ModelPart RightFrontFoot;
	private final ModelPart MiddleLimb3;
	private final ModelPart Tip3;
	private final ModelPart ExpandedFlesh6;
	private final ModelPart RightBackFoot;
	private final ModelPart MiddleLimb4;
	private final ModelPart Tip4;
	private final ModelPart ExpandedFlesh7;
	private final ModelPart RightArm;

	public Worker_lv1Model() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.worker = root.getChild("worker");
		this.Tail = this.worker.getChild("Tail");
		this.CalcifiedGrowths = this.Tail.getChild("CalcifiedGrowths");
		this.TopTail = this.Tail.getChild("TopTail");
		this.HangingFlesh = this.TopTail.getChild("HangingFlesh");
		this.MiddleTail = this.TopTail.getChild("MiddleTail");
		this.EndTail = this.MiddleTail.getChild("EndTail");
		this.UpperBody = this.worker.getChild("UpperBody");
		this.BaseBody = this.UpperBody.getChild("BaseBody");
		this.MainBody = this.BaseBody.getChild("MainBody");
		this.ExposedSpine = this.BaseBody.getChild("ExposedSpine");
		this.UpperJaw = this.BaseBody.getChild("UpperJaw");
		this.Eye = this.UpperJaw.getChild("Eye");
		this.Eye2 = this.UpperJaw.getChild("Eye2");
		this.Eye3 = this.UpperJaw.getChild("Eye3");
		this.MalformedSkullHelmet = this.UpperJaw.getChild("MalformedSkullHelmet");
		this.CalcifiedPieces = this.BaseBody.getChild("CalcifiedPieces");
		this.BodyFungus = this.BaseBody.getChild("BodyFungus");
		this.HangingVeins = this.BaseBody.getChild("HangingVeins");
		this.FleshGrowths = this.UpperBody.getChild("FleshGrowths");
		this.ExpandedFlesh = this.FleshGrowths.getChild("ExpandedFlesh");
		this.ExpandedFlesh2 = this.FleshGrowths.getChild("ExpandedFlesh2");
		this.ExpandedFlesh3 = this.FleshGrowths.getChild("ExpandedFlesh3");
		this.ExposedRibcage = this.UpperBody.getChild("ExposedRibcage");
		this.ExposedRibs = this.ExposedRibcage.getChild("ExposedRibs");
		this.ExposedRibs2 = this.ExposedRibcage.getChild("ExposedRibs2");
		this.LowerJaw = this.UpperBody.getChild("LowerJaw");
		this.Limbs = this.UpperBody.getChild("Limbs");
		this.LeftFrontFoot = this.Limbs.getChild("LeftFrontFoot");
		this.MiddleLimb = this.LeftFrontFoot.getChild("MiddleLimb");
		this.Tip = this.MiddleLimb.getChild("Tip");
		this.ExpandedFlesh4 = this.LeftFrontFoot.getChild("ExpandedFlesh4");
		this.LeftBackFoot = this.Limbs.getChild("LeftBackFoot");
		this.MiddleLimb2 = this.LeftBackFoot.getChild("MiddleLimb2");
		this.Tip2 = this.MiddleLimb2.getChild("Tip2");
		this.ExpandedFlesh5 = this.LeftBackFoot.getChild("ExpandedFlesh5");
		this.RightFrontFoot = this.Limbs.getChild("RightFrontFoot");
		this.MiddleLimb3 = this.RightFrontFoot.getChild("MiddleLimb3");
		this.Tip3 = this.MiddleLimb3.getChild("Tip3");
		this.ExpandedFlesh6 = this.RightFrontFoot.getChild("ExpandedFlesh6");
		this.RightBackFoot = this.Limbs.getChild("RightBackFoot");
		this.MiddleLimb4 = this.RightBackFoot.getChild("MiddleLimb4");
		this.Tip4 = this.MiddleLimb4.getChild("Tip4");
		this.ExpandedFlesh7 = this.RightBackFoot.getChild("ExpandedFlesh7");
		this.RightArm = this.Limbs.getChild("RightArm");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition worker = partdefinition.addOrReplaceChild("worker", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Tail = worker.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -8.7F, 7.8F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Fungus_r1 = Tail.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -0.8F, 2.4F, -0.0778F, -0.4693F, -0.0979F));

		PartDefinition Fungus_r2 = Tail.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4F, -0.1F, 3.0F, 2.9643F, 1.2988F, -2.9624F));

		PartDefinition FleshExtensions_r1 = Tail.addOrReplaceChild("FleshExtensions_r1", CubeListBuilder.create().texOffs(0, 68).addBox(-3.0F, -3.0F, -1.0F, 7.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition CalcifiedGrowths = Tail.addOrReplaceChild("CalcifiedGrowths", CubeListBuilder.create(), PartPose.offset(2.9F, 0.8F, 4.8F));

		PartDefinition CalcifiedFragments_r1 = CalcifiedGrowths.addOrReplaceChild("CalcifiedFragments_r1", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -1.3F, -2.2F, -0.2756F, -0.1466F, 0.5083F));

		PartDefinition CalcifiedFragments_r2 = CalcifiedGrowths.addOrReplaceChild("CalcifiedFragments_r2", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6732F, -0.1067F, 0.7538F));

		PartDefinition TopTail = Tail.addOrReplaceChild("TopTail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9F, -0.7F, 6.3F, 0.4363F, 0.0F, 0.0F));

		PartDefinition FleshExtensions_r2 = TopTail.addOrReplaceChild("FleshExtensions_r2", CubeListBuilder.create().texOffs(74, 0).addBox(-3.0F, -2.0F, 3.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2678F, -2.7189F, -0.6283F, 0.0F, 0.0F));

		PartDefinition HangingFlesh = TopTail.addOrReplaceChild("HangingFlesh", CubeListBuilder.create().texOffs(2, 23).addBox(-3.0F, -2.0F, 1.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.1F, 1.5322F, 0.8811F));

		PartDefinition MiddleTail = TopTail.addOrReplaceChild("MiddleTail", CubeListBuilder.create().texOffs(114, 32).addBox(0.9F, -1.6F, 2.6F, 6.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(24, 113).addBox(-7.1F, -1.1F, 2.6F, 6.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.1F, 5.2322F, 6.3811F));

		PartDefinition BoneSupport_r1 = MiddleTail.addOrReplaceChild("BoneSupport_r1", CubeListBuilder.create().texOffs(54, 83).addBox(-4.3F, -3.0F, -1.0F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, 2.9F, 6.6F, 0.0F, 0.4887F, 0.0F));

		PartDefinition BoneSupport_r2 = MiddleTail.addOrReplaceChild("BoneSupport_r2", CubeListBuilder.create().texOffs(112, 69).addBox(-0.4F, -3.0F, 1.2F, 5.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 2.9F, 4.4F, 0.0F, -0.384F, 0.0F));

		PartDefinition FleshExtensions_r3 = MiddleTail.addOrReplaceChild("FleshExtensions_r3", CubeListBuilder.create().texOffs(30, 78).addBox(-3.0F, -1.0F, 3.0F, 3.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -2.0F, -4.0F, -0.3142F, 0.0F, 0.0F));

		PartDefinition EndTail = MiddleTail.addOrReplaceChild("EndTail", CubeListBuilder.create(), PartPose.offset(-0.5F, 1.4F, 7.5F));

		PartDefinition cube_r1 = EndTail.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(69, 111).addBox(0.0F, -5.0F, -1.0F, 0.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 1.5F, 8.6F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r2 = EndTail.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(69, 111).addBox(0.0F, -5.0F, -1.0F, 0.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 1.5F, 8.6F, 0.0F, 0.1396F, 0.0F));

		PartDefinition FleshExtensions_r4 = EndTail.addOrReplaceChild("FleshExtensions_r4", CubeListBuilder.create().texOffs(0, 80).addBox(-2.0F, 0.0F, 3.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -0.9F, -4.1F, 0.0524F, 0.0F, 0.0F));

		PartDefinition FleshExtensions_r5 = EndTail.addOrReplaceChild("FleshExtensions_r5", CubeListBuilder.create().texOffs(76, 23).addBox(-3.0F, 0.0F, 3.0F, 2.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -4.0F, -0.0175F, 0.0F, 0.0F));

		PartDefinition UpperBody = worker.addOrReplaceChild("UpperBody", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition BaseBody = UpperBody.addOrReplaceChild("BaseBody", CubeListBuilder.create(), PartPose.offset(-7.0F, -6.1F, 0.0F));

		PartDefinition MainBody = BaseBody.addOrReplaceChild("MainBody", CubeListBuilder.create(), PartPose.offset(13.0F, 1.4F, 7.8F));

		PartDefinition mass_r1 = MainBody.addOrReplaceChild("mass_r1", CubeListBuilder.create().texOffs(64, 51).addBox(-3.7F, -1.4F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6F, -3.2F, -3.1F, 0.3079F, 0.1248F, 0.0396F));

		PartDefinition cube_r3 = MainBody.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -6.0F, -13.0F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, -1.4F, -7.8F, 0.0F, 0.0F, -0.3054F));

		PartDefinition cube_r4 = MainBody.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 20).addBox(-7.0F, -6.0F, -13.0F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, -1.4F, -7.8F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r5 = MainBody.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(32, 40).addBox(1.3324F, -6.2105F, -8.0F, 6.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2F, 0.0F, 0.0F, -0.1676F, 0.1199F, -0.3301F));

		PartDefinition cube_r6 = MainBody.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(44, 0).addBox(-7.0F, -6.0F, -8.0F, 6.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.165F, -0.1128F, 0.3727F));

		PartDefinition ExposedSpine = BaseBody.addOrReplaceChild("ExposedSpine", CubeListBuilder.create(), PartPose.offset(7.2F, -3.5F, 8.5F));

		PartDefinition cube_r7 = ExposedSpine.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(96, 54).addBox(0.0F, -3.0F, -6.0F, 2.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3F, -15.2F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r8 = ExposedSpine.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(114, 36).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, -2.4F, -20.3F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r9 = ExposedSpine.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(96, 115).addBox(-1.0F, -4.0F, 0.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -4.2F, -21.0F, -0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r10 = ExposedSpine.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(74, 86).addBox(-1.0F, -2.0F, -6.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3F, -15.9F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r11 = ExposedSpine.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(36, 99).addBox(-1.0F, -4.0F, -1.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -5.5F, -16.7F, -0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r12 = ExposedSpine.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(76, 34).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.3F, -16.1F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r13 = ExposedSpine.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(114, 84).addBox(-1.0F, -5.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -5.0F, -12.1F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r14 = ExposedSpine.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(12, 113).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.2F, -11.7F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r15 = ExposedSpine.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(64, 74).addBox(-1.0F, -2.0F, -8.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, -3.3F, -7.4F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r16 = ExposedSpine.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(86, 114).addBox(-1.0F, -4.0F, -1.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -4.8F, -8.0F, -0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r17 = ExposedSpine.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(112, 64).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.5F, -7.6F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r18 = ExposedSpine.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(32, 107).addBox(-1.0F, -4.0F, 0.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, -4.5F, -4.8F, -0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r19 = ExposedSpine.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(54, 78).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(1.0F, -1.8F, -4.1F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r20 = ExposedSpine.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(76, 11).addBox(-1.0F, -2.0F, -8.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4538F, 0.0F, 0.0F));

		PartDefinition UpperJaw = BaseBody.addOrReplaceChild("UpperJaw", CubeListBuilder.create(), PartPose.offset(7.8F, -6.2F, -14.3F));

		PartDefinition CalcifiedFragment_r1 = UpperJaw.addOrReplaceChild("CalcifiedFragment_r1", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, -1.0F, -0.4F, -0.807F, 0.9571F, 0.2473F));

		PartDefinition head_r1 = UpperJaw.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(44, 27).addBox(0.4119F, -7.0468F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 0.7F, 0.0F, -0.5682F, 0.3547F, 0.6965F));

		PartDefinition head_r2 = UpperJaw.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(0, 56).addBox(-3.7F, -5.3F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 0.7F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition CalcifiedFragment_r2 = UpperJaw.addOrReplaceChild("CalcifiedFragment_r2", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -0.2F, 1.8F, -0.1924F, -0.0685F, -0.3706F));

		PartDefinition cube_r21 = UpperJaw.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1F, -3.1F, 5.7F, 0.2478F, -0.7323F, 0.3824F));

		PartDefinition cube_r22 = UpperJaw.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(54, 86).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7F, 2.2F, 3.9F, 0.2509F, -0.2738F, -0.1681F));

		PartDefinition head_r3 = UpperJaw.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(44, 15).addBox(-9.2863F, -6.5438F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6354F, -0.1413F, -0.7293F));

		PartDefinition Eye = UpperJaw.addOrReplaceChild("Eye", CubeListBuilder.create().texOffs(106, 110).addBox(-1.5F, -1.75F, -1.75F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.3F, -3.45F, -1.25F));

		PartDefinition Eye2 = UpperJaw.addOrReplaceChild("Eye2", CubeListBuilder.create(), PartPose.offset(6.1F, 1.0F, -2.8F));

		PartDefinition cube_r23 = Eye2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 112).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1454F, 0.0687F, 0.2732F));

		PartDefinition Eye3 = UpperJaw.addOrReplaceChild("Eye3", CubeListBuilder.create(), PartPose.offset(-7.5F, 1.3F, -1.9F));

		PartDefinition cube_r24 = Eye3.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(108, 78).addBox(-1.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.192F, 0.0F, -0.2443F));

		PartDefinition MalformedSkullHelmet = UpperJaw.addOrReplaceChild("MalformedSkullHelmet", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2F, -4.8F, 0.9F, -0.2618F, -0.0873F, -0.0873F));

		PartDefinition OverdevelopedSkull_r1 = MalformedSkullHelmet.addOrReplaceChild("OverdevelopedSkull_r1", CubeListBuilder.create().texOffs(30, 118).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(2.3F, 2.4F, 1.2F, 0.053F, -0.1569F, 0.1488F));

		PartDefinition OverdevelopedSkull_r2 = MalformedSkullHelmet.addOrReplaceChild("OverdevelopedSkull_r2", CubeListBuilder.create().texOffs(30, 118).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-2.8F, 5.3F, 3.6F, -0.2094F, -0.2618F, -0.2443F));

		PartDefinition OverdevelopedSkull_r3 = MalformedSkullHelmet.addOrReplaceChild("OverdevelopedSkull_r3", CubeListBuilder.create().texOffs(30, 118).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-3.8F, 4.6F, 3.6F, 0.0698F, 0.1222F, -0.192F));

		PartDefinition OverdevelopedSkull_r4 = MalformedSkullHelmet.addOrReplaceChild("OverdevelopedSkull_r4", CubeListBuilder.create().texOffs(0, 118).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 0.9F, -1.3F, -0.3428F, 0.2096F, 0.222F));

		PartDefinition head_r4 = MalformedSkullHelmet.addOrReplaceChild("head_r4", CubeListBuilder.create().texOffs(0, 40).addBox(-4.0F, -4.3F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7227F, -0.0278F, -3.0146F));

		PartDefinition CalcifiedPieces = BaseBody.addOrReplaceChild("CalcifiedPieces", CubeListBuilder.create(), PartPose.offset(12.8F, -2.4F, 4.8F));

		PartDefinition CalcifiedFragment_r3 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r3", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -4.2F, -11.2F, 0.0F, 0.0698F, -0.1047F));

		PartDefinition CalcifiedFragment_r4 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r4", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -3.0F, -13.1F, -0.0605F, 0.1779F, 0.2974F));

		PartDefinition CalcifiedFragment_r5 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r5", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -1.8F, -2.5F, -0.1571F, -0.2443F, 0.0698F));

		PartDefinition CalcifiedFragment_r6 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r6", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -3.0F, -10.2F, 0.0878F, 0.1263F, -0.0415F));

		PartDefinition CalcifiedFragment_r7 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r7", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2F, -0.6F, -0.6F, -0.4744F, 0.094F, -1.7858F));

		PartDefinition CalcifiedFragment_r8 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r8", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 0.4F, -10.6F, 0.0F, 0.0F, 1.885F));

		PartDefinition CalcifiedFragment_r9 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r9", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -3.5F, -8.5F, -0.0349F, 0.1396F, -0.192F));

		PartDefinition CalcifiedFragment_r10 = CalcifiedPieces.addOrReplaceChild("CalcifiedFragment_r10", CubeListBuilder.create().texOffs(100, 119).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6312F, 0.214F, 1.504F));

		PartDefinition BodyFungus = BaseBody.addOrReplaceChild("BodyFungus", CubeListBuilder.create(), PartPose.offset(15.7F, -5.8F, -0.4F));

		PartDefinition Fungus_r3 = BodyFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2F, 0.1F, 2.2F, -0.0859F, -0.2214F, 0.0634F));

		PartDefinition Fungus_r4 = BodyFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3F, 1.2F, 0.0F, 0.0246F, -0.456F, -0.1749F));

		PartDefinition Fungus_r5 = BodyFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2F, 0.3F, -5.0F, 0.1748F, -1.2009F, -0.3501F));

		PartDefinition Fungus_r6 = BodyFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, 1.2F, -9.3F, 2.9074F, 0.5508F, -2.957F));

		PartDefinition Fungus_r7 = BodyFungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, 1.1F, 3.5F, -3.0362F, 1.2271F, -2.6349F));

		PartDefinition Fungus_r8 = BodyFungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(25, 26).addBox(-5.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.0185F, 0.9027F, -3.1393F));

		PartDefinition HangingVeins = BaseBody.addOrReplaceChild("HangingVeins", CubeListBuilder.create(), PartPose.offset(1.2F, -2.1F, -5.0F));

		PartDefinition cube_r25 = HangingVeins.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(2, 23).addBox(-3.0F, -2.0F, 1.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.3F, 0.1F, -0.7F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r26 = HangingVeins.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(2, 23).addBox(-3.0F, -2.0F, 1.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2182F, 0.0F));

		PartDefinition FleshGrowths = UpperBody.addOrReplaceChild("FleshGrowths", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition FleshGrowth_r1 = FleshGrowths.addOrReplaceChild("FleshGrowth_r1", CubeListBuilder.create().texOffs(96, 44).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4F, -5.0F, -6.0F, 0.1571F, -0.2967F, -0.2094F));

		PartDefinition ExpandedFlesh = FleshGrowths.addOrReplaceChild("ExpandedFlesh", CubeListBuilder.create(), PartPose.offset(5.7F, -9.3F, -2.0F));

		PartDefinition cube_r27 = ExpandedFlesh.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(94, 34).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 0.3F, 1.5F, -0.2297F, -0.2463F, 0.2539F));

		PartDefinition cube_r28 = ExpandedFlesh.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(88, 74).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, -0.5F, 0.6F, -0.0841F, 0.1073F, -0.1138F));

		PartDefinition cube_r29 = ExpandedFlesh.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(0, 92).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1984F, 0.0692F, 0.3524F));

		PartDefinition ExpandedFlesh2 = FleshGrowths.addOrReplaceChild("ExpandedFlesh2", CubeListBuilder.create(), PartPose.offset(-7.3F, -9.2F, -0.8F));

		PartDefinition cube_r30 = ExpandedFlesh2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(94, 94).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 1.0F, -2.5F, 0.0844F, -0.1861F, -0.0844F));

		PartDefinition cube_r31 = ExpandedFlesh2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(94, 84).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2419F, 0.3128F, -0.1319F));

		PartDefinition ExpandedFlesh3 = FleshGrowths.addOrReplaceChild("ExpandedFlesh3", CubeListBuilder.create(), PartPose.offset(-1.8F, -8.4F, 6.8F));

		PartDefinition cube_r32 = ExpandedFlesh3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(42, 96).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.2F, -1.1F, 0.052F, -0.0869F, -0.132F));

		PartDefinition cube_r33 = ExpandedFlesh3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(22, 89).addBox(-1.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0524F, -0.2793F, 0.1396F));

		PartDefinition ExposedRibcage = UpperBody.addOrReplaceChild("ExposedRibcage", CubeListBuilder.create(), PartPose.offset(0.1F, -10.1F, -7.0F));

		PartDefinition head_r5 = ExposedRibcage.addOrReplaceChild("head_r5", CubeListBuilder.create().texOffs(64, 63).addBox(-4.0F, 0.7F, -4.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 8.9F, -0.2618F, 0.0F, 0.0F));

		PartDefinition head_r6 = ExposedRibcage.addOrReplaceChild("head_r6", CubeListBuilder.create().texOffs(32, 67).addBox(-4.0F, 0.7F, -4.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2269F, 0.0F, 0.0F));

		PartDefinition ExposedRibs = ExposedRibcage.addOrReplaceChild("ExposedRibs", CubeListBuilder.create(), PartPose.offset(-5.0F, 4.3F, -2.5F));

		PartDefinition cube_r34 = ExposedRibs.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(78, 114).addBox(-0.9128F, -1.0038F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, -1.3F, 7.1F, 0.0F, 0.0F, -0.48F));

		PartDefinition cube_r35 = ExposedRibs.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(78, 114).addBox(-1.0523F, -1.0014F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, 10.5F, 0.0F, 0.0F, -0.7505F));

		PartDefinition cube_r36 = ExposedRibs.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(78, 114).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.2F, -3.4F, -0.8566F, 0.0735F, 0.4305F));

		PartDefinition cube_r37 = ExposedRibs.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(78, 114).addBox(-0.7403F, -0.8945F, 0.1571F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2F, 3.8F, -0.1532F, 0.127F, -0.1136F));

		PartDefinition cube_r38 = ExposedRibs.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(78, 114).addBox(-1.4384F, -0.9412F, 0.1713F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, -1.0F, -0.6024F, -0.0373F, -0.1166F));

		PartDefinition cube_r39 = ExposedRibs.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(78, 114).addBox(-1.4384F, -0.9412F, 0.1713F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, -0.1745F, 0.0F, -0.4538F));

		PartDefinition ExposedRibs2 = ExposedRibcage.addOrReplaceChild("ExposedRibs2", CubeListBuilder.create(), PartPose.offset(2.5F, 4.1F, 10.1F));

		PartDefinition cube_r40 = ExposedRibs2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(70, 114).addBox(-1.5048F, -0.6878F, -0.0115F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.1F, -13.6F, -0.6506F, -0.1043F, 0.1627F));

		PartDefinition cube_r41 = ExposedRibs2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(70, 114).addBox(-1.5048F, -0.6878F, -0.0115F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.1F, -11.6F, 0.011F, 0.2881F, 0.6923F));

		PartDefinition cube_r42 = ExposedRibs2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(70, 114).addBox(-0.9253F, -1.0403F, -0.0361F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.0F, -8.8F, 0.2406F, 0.2032F, 0.604F));

		PartDefinition cube_r43 = ExposedRibs2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(70, 114).addBox(-1.4226F, -1.0937F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 0.0F, -5.5F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r44 = ExposedRibs2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(70, 114).addBox(-0.7412F, -1.0341F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7F, -2.1F, 0.0F, 0.0F, 0.6981F));

		PartDefinition cube_r45 = ExposedRibs2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(70, 114).addBox(-1.0F, 0.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -16.0F, -0.8326F, -0.4404F, -0.37F));

		PartDefinition LowerJaw = UpperBody.addOrReplaceChild("LowerJaw", CubeListBuilder.create().texOffs(114, 54).addBox(3.6F, -6.5F, 0.7F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.2F, -7.9F, -14.3F));

		PartDefinition BiomassSaliva_r1 = LowerJaw.addOrReplaceChild("BiomassSaliva_r1", CubeListBuilder.create().texOffs(64, 114).addBox(-1.0F, -9.0F, -1.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1F, 4.4F, -0.6F, 0.0F, 0.3927F, 0.0F));

		PartDefinition BiomassSaliva_r2 = LowerJaw.addOrReplaceChild("BiomassSaliva_r2", CubeListBuilder.create().texOffs(22, 80).addBox(-1.0F, -9.0F, -1.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 2.5F, -0.6F, 0.0F, 0.3927F, 0.0F));

		PartDefinition BiomassSaliva_r3 = LowerJaw.addOrReplaceChild("BiomassSaliva_r3", CubeListBuilder.create().texOffs(58, 114).addBox(-1.0F, -9.0F, -1.0F, 3.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3F, 2.5F, -0.6F, 0.0F, -0.2618F, 0.0F));

		PartDefinition jaw_r1 = LowerJaw.addOrReplaceChild("jaw_r1", CubeListBuilder.create().texOffs(68, 42).addBox(-4.6563F, -0.12F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -3.0F, 6.0F, 0.8413F, -0.4366F, -0.4419F));

		PartDefinition jaw_r2 = LowerJaw.addOrReplaceChild("jaw_r2", CubeListBuilder.create().texOffs(32, 55).addBox(-0.2363F, -2.6304F, -8.0F, 5.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -3.0F, 9.0F, 0.6109F, 0.0F, 0.6981F));

		PartDefinition Limbs = UpperBody.addOrReplaceChild("Limbs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftFrontFoot = Limbs.addOrReplaceChild("LeftFrontFoot", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8F, -6.7F, -12.4F, 0.0F, 0.48F, 0.0F));

		PartDefinition cube_r46 = LeftFrontFoot.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(0, 102).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3526F));

		PartDefinition MiddleLimb = LeftFrontFoot.addOrReplaceChild("MiddleLimb", CubeListBuilder.create(), PartPose.offset(6.1F, -0.4F, 0.5F));

		PartDefinition cube_r47 = MiddleLimb.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(42, 89).addBox(-3.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4F, 6.1F, 0.5F, 0.1459F, -0.3953F, 0.0415F));

		PartDefinition cube_r48 = MiddleLimb.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(98, 104).addBox(-1.0F, -7.0F, 0.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 4.0F, -1.0F, 0.0F, 0.0F, -0.7941F));

		PartDefinition Tip = MiddleLimb.addOrReplaceChild("Tip", CubeListBuilder.create(), PartPose.offset(11.8F, 6.3F, -1.5F));

		PartDefinition cube_r49 = Tip.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(92, 114).addBox(-1.0F, -7.0F, 1.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3352F));

		PartDefinition ExpandedFlesh4 = LeftFrontFoot.addOrReplaceChild("ExpandedFlesh4", CubeListBuilder.create(), PartPose.offset(2.7F, 0.7F, 0.1F));

		PartDefinition cube_r50 = ExpandedFlesh4.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(78, 96).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.4F, -0.6F, -0.1412F, 0.1653F, 0.0471F));

		PartDefinition cube_r51 = ExpandedFlesh4.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(62, 96).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1723F, -0.2624F, -0.0007F));

		PartDefinition LeftBackFoot = Limbs.addOrReplaceChild("LeftBackFoot", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2F, -8.3F, 2.4F, 0.0F, -0.4189F, 0.0F));

		PartDefinition cube_r52 = LeftBackFoot.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(62, 104).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6F, 1.6F, 0.0F, 0.0F, 0.0F, -1.3526F));

		PartDefinition MiddleLimb2 = LeftBackFoot.addOrReplaceChild("MiddleLimb2", CubeListBuilder.create(), PartPose.offset(8.7F, 2.2F, 0.5F));

		PartDefinition cube_r53 = MiddleLimb2.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(106, 104).addBox(-3.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 3.7F, 0.5F, 0.1459F, -0.3953F, 0.0415F));

		PartDefinition cube_r54 = MiddleLimb2.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(36, 106).addBox(-1.0F, -7.0F, 0.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 3.0F, -1.0F, 0.0F, 0.0F, -0.7941F));

		PartDefinition Tip2 = MiddleLimb2.addOrReplaceChild("Tip2", CubeListBuilder.create(), PartPose.offset(10.8F, 5.3F, -1.5F));

		PartDefinition cube_r55 = Tip2.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(114, 92).addBox(-1.0F, -7.0F, 1.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3352F));

		PartDefinition ExpandedFlesh5 = LeftBackFoot.addOrReplaceChild("ExpandedFlesh5", CubeListBuilder.create(), PartPose.offset(6.6F, 2.3F, 0.1F));

		PartDefinition cube_r56 = ExpandedFlesh5.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(20, 99).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.4F, -0.6F, -0.1412F, 0.1653F, 0.0471F));

		PartDefinition cube_r57 = ExpandedFlesh5.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(96, 64).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1723F, -0.2624F, -0.0007F));

		PartDefinition RightFrontFoot = Limbs.addOrReplaceChild("RightFrontFoot", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.8F, -9.7F, -9.3F, 0.0F, 2.7489F, 0.0F));

		PartDefinition cube_r58 = RightFrontFoot.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(74, 104).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 3.0F, 0.0F, 0.0F, 0.0F, -1.3526F));

		PartDefinition MiddleLimb3 = RightFrontFoot.addOrReplaceChild("MiddleLimb3", CubeListBuilder.create(), PartPose.offsetAndRotation(7.1F, 3.6F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition cube_r59 = MiddleLimb3.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(108, 72).addBox(-3.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, 1.5F, 0.5F, 0.1459F, -0.3953F, 0.0415F));

		PartDefinition cube_r60 = MiddleLimb3.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(44, 106).addBox(-1.0F, -7.0F, 0.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 3.0F, -1.0F, 0.0F, 0.0F, -0.7941F));

		PartDefinition Tip3 = MiddleLimb3.addOrReplaceChild("Tip3", CubeListBuilder.create(), PartPose.offset(11.8F, 5.3F, -1.5F));

		PartDefinition cube_r61 = Tip3.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(58, 106).addBox(-1.0F, -7.0F, 1.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3352F));

		PartDefinition ExpandedFlesh6 = RightFrontFoot.addOrReplaceChild("ExpandedFlesh6", CubeListBuilder.create(), PartPose.offset(9.7F, 5.1F, 1.0F));

		PartDefinition cube_r62 = ExpandedFlesh6.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(100, 0).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4F, -1.4F, 0.4F, 0.1723F, -0.2624F, -0.0007F));

		PartDefinition cube_r63 = ExpandedFlesh6.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(100, 8).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, -1.0F, -1.5F, -0.1412F, 0.1653F, 0.0471F));

		PartDefinition RightBackFoot = Limbs.addOrReplaceChild("RightBackFoot", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, -9.4F, 1.5F, 0.0F, -2.2427F, 0.0F));

		PartDefinition cube_r64 = RightBackFoot.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(86, 104).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, 2.7F, 0.0F, 0.0F, 0.0F, -1.3526F));

		PartDefinition MiddleLimb4 = RightBackFoot.addOrReplaceChild("MiddleLimb4", CubeListBuilder.create(), PartPose.offset(4.7F, 2.3F, 0.5F));

		PartDefinition cube_r65 = MiddleLimb4.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(20, 107).addBox(-3.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4F, 4.7F, 0.5F, 0.1459F, -0.3953F, 0.0415F));

		PartDefinition cube_r66 = MiddleLimb4.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(12, 102).addBox(-1.0F, -7.0F, 0.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 4.0F, -1.0F, 0.0F, 0.0F, -0.7941F));

		PartDefinition Tip4 = MiddleLimb4.addOrReplaceChild("Tip4", CubeListBuilder.create(), PartPose.offset(12.8F, 6.3F, -1.5F));

		PartDefinition cube_r67 = Tip4.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(52, 115).addBox(-1.0F, -7.0F, 1.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.3352F));

		PartDefinition ExpandedFlesh7 = RightBackFoot.addOrReplaceChild("ExpandedFlesh7", CubeListBuilder.create(), PartPose.offset(4.3F, 3.8F, -0.5F));

		PartDefinition cube_r68 = ExpandedFlesh7.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(100, 24).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, -1.9F, 0.6F, 0.1723F, -0.2624F, -0.0007F));

		PartDefinition cube_r69 = ExpandedFlesh7.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(100, 16).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1412F, 0.1653F, 0.0471F));

		PartDefinition RightArm = Limbs.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(-9.0F, -13.0F, -4.0F));

		PartDefinition FleshExtensions_r6 = RightArm.addOrReplaceChild("FleshExtensions_r6", CubeListBuilder.create().texOffs(76, 0).addBox(-1.75F, -1.75F, 0.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.65F, 1.35F, 0.1F, -2.7489F, -1.309F, 3.1416F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float moveValue = Mth.cos(limbSwing * 0.5F) * 0.75F * limbSwingAmount;
		float val = Mth.sin(ageInTicks/7)/12;
		if (!(limbSwingAmount > -0.15F && limbSwingAmount < 0.15F)){
			animateTentacleY(LeftFrontFoot,-moveValue);
			animateTentacleY(LeftBackFoot,-moveValue);
			animateTentacleY(RightFrontFoot,moveValue);
			animateTentacleY(RightBackFoot,moveValue);
		}
		animateTentacleY(RightArm,Mth.sin(ageInTicks/6)/6);
		animateTentacleY(Tail,val);
		animateTentacleY(TopTail,val);
		animateTentacleY(MiddleTail,val);
		animateTentacleY(EndTail,val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		worker.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}