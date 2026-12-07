package com.Harbinger.Spore.Client.Models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Hyper.Uber;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class UberdosisModel<T extends Uber> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "uberdosismodel"), "main");
	private final ModelPart uber;
	private final ModelPart Legs;
	private final ModelPart LeftLeg;
	private final ModelPart LeftLegBottom;
	private final ModelPart LegTumor3;
	private final ModelPart RightLeg;
	private final ModelPart RightLegBot;
	private final ModelPart LegTumor;
	private final ModelPart LegTumor2;
	private final ModelPart Torso;
	private final ModelPart TheArmOfDespair;
	private final ModelPart Roots;
	private final ModelPart Chest;
	private final ModelPart BackTeeth;
	private final ModelPart BackTeeth2;
	private final ModelPart BackTeeth3;
	private final ModelPart TheCard;
	private final ModelPart WhatsLeftOfALabCoat;
	private final ModelPart Head;
	private final ModelPart RippedMask;
	private final ModelPart Jawbone;
	private final ModelPart EyeFungus;
	private final ModelPart FungusHair;
	private final ModelPart TumorInHisHead;
	private final ModelPart Tumor1;
	private final ModelPart Tumor2;
	private final ModelPart Tumor3;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart ShoulderToothFront;
	private final ModelPart ShoulderToothBack;
	private final ModelPart Needle2;
	private final ModelPart tumor;
	private final ModelPart tumor4;
	private final ModelPart tumor5;
	private final ModelPart LeftArm;
	private final ModelPart Needle;
	private final ModelPart tumor6;
	private final ModelPart tumor7;
	private final ModelPart tumor8;

	public UberdosisModel(ModelPart root) {
		this.uber = root.getChild("uber");
		this.Legs = this.uber.getChild("Legs");
		this.LeftLeg = this.Legs.getChild("LeftLeg");
		this.LeftLegBottom = this.LeftLeg.getChild("LeftLegBottom");
		this.LegTumor3 = this.LeftLeg.getChild("LegTumor3");
		this.RightLeg = this.Legs.getChild("RightLeg");
		this.RightLegBot = this.RightLeg.getChild("RightLegBot");
		this.LegTumor = this.RightLegBot.getChild("LegTumor");
		this.LegTumor2 = this.RightLegBot.getChild("LegTumor2");
		this.Torso = this.uber.getChild("Torso");
		this.TheArmOfDespair = this.Torso.getChild("TheArmOfDespair");
		this.Roots = this.Torso.getChild("Roots");
		this.Chest = this.Torso.getChild("Chest");
		this.BackTeeth = this.Chest.getChild("BackTeeth");
		this.BackTeeth2 = this.Chest.getChild("BackTeeth2");
		this.BackTeeth3 = this.Chest.getChild("BackTeeth3");
		this.TheCard = this.Chest.getChild("TheCard");
		this.WhatsLeftOfALabCoat = this.Chest.getChild("WhatsLeftOfALabCoat");
		this.Head = this.uber.getChild("Head");
		this.RippedMask = this.Head.getChild("RippedMask");
		this.Jawbone = this.Head.getChild("Jawbone");
		this.EyeFungus = this.Head.getChild("EyeFungus");
		this.FungusHair = this.Head.getChild("FungusHair");
		this.TumorInHisHead = this.Head.getChild("TumorInHisHead");
		this.Tumor1 = this.TumorInHisHead.getChild("Tumor1");
		this.Tumor2 = this.TumorInHisHead.getChild("Tumor2");
		this.Tumor3 = this.TumorInHisHead.getChild("Tumor3");
		this.Arms = this.uber.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.ShoulderToothFront = this.RightArm.getChild("ShoulderToothFront");
		this.ShoulderToothBack = this.RightArm.getChild("ShoulderToothBack");
		this.Needle2 = this.RightArm.getChild("Needle2");
		this.tumor = this.Needle2.getChild("tumor");
		this.tumor4 = this.Needle2.getChild("tumor4");
		this.tumor5 = this.Needle2.getChild("tumor5");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.Needle = this.LeftArm.getChild("Needle");
		this.tumor6 = this.Needle.getChild("tumor6");
		this.tumor7 = this.Needle.getChild("tumor7");
		this.tumor8 = this.Needle.getChild("tumor8");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition uber = partdefinition.addOrReplaceChild("uber", CubeListBuilder.create(), PartPose.offset(0.2F, 24.0F, 0.0F));

		PartDefinition Legs = uber.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.5F, -19.25F, 0.0F));

		PartDefinition LeftLeg = Legs.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, -0.75F, 0.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition fungus_r1 = LeftLeg.addOrReplaceChild("fungus_r1", CubeListBuilder.create().texOffs(68, 0).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.784F, 4.311F, -1.6987F, -0.1244F, -0.411F, -0.0346F));

		PartDefinition LeftLegTop_r1 = LeftLeg.addOrReplaceChild("LeftLegTop_r1", CubeListBuilder.create().texOffs(0, 77).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition LeftLegBottom = LeftLeg.addOrReplaceChild("LeftLegBottom", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, 0.0F));

		PartDefinition fungus_r2 = LeftLegBottom.addOrReplaceChild("fungus_r2", CubeListBuilder.create().texOffs(68, 7).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.784F, 1.811F, 0.2013F, -2.7338F, -0.988F, 3.0867F));

		PartDefinition LeftLegBot_r1 = LeftLegBottom.addOrReplaceChild("LeftLegBot_r1", CubeListBuilder.create().texOffs(78, 73).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, -1.3F, 3.1416F, 0.0F, 0.0F));

		PartDefinition LegTumor3 = LeftLeg.addOrReplaceChild("LegTumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -3.0107F, 0.0F));

		PartDefinition Tumor3_r1 = LegTumor3.addOrReplaceChild("Tumor3_r1", CubeListBuilder.create().texOffs(106, 24).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.9F)), PartPose.offsetAndRotation(-0.5F, 5.5F, -0.5F, 0.0F, -0.3054F, -0.6545F));

		PartDefinition Tumor2_r1 = LegTumor3.addOrReplaceChild("Tumor2_r1", CubeListBuilder.create().texOffs(66, 105).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.9F)), PartPose.offsetAndRotation(0.2F, 6.3F, 0.0F, 0.639F, -0.8421F, 0.0883F));

		PartDefinition Tumor1_r1 = LegTumor3.addOrReplaceChild("Tumor1_r1", CubeListBuilder.create().texOffs(104, 56).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.9F)), PartPose.offsetAndRotation(-0.5F, 5.5F, 0.5F, 0.0F, -0.3491F, 0.4363F));

		PartDefinition RightLeg = Legs.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(16, 90).addBox(-2.0F, -1.0F, -1.25F, 4.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -0.75F, 0.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition fungus_r3 = RightLeg.addOrReplaceChild("fungus_r3", CubeListBuilder.create().texOffs(58, 31).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.316F, 2.811F, 1.1013F, -3.0851F, -0.6751F, -3.0303F));

		PartDefinition RightLegBot = RightLeg.addOrReplaceChild("RightLegBot", CubeListBuilder.create().texOffs(84, 65).addBox(-1.0F, 5.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(30, 100).addBox(-1.25F, 7.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition LegTumor = RightLegBot.addOrReplaceChild("LegTumor", CubeListBuilder.create(), PartPose.offset(0.0F, 5.5F, 0.0F));

		PartDefinition Tumor3_r2 = LegTumor.addOrReplaceChild("Tumor3_r2", CubeListBuilder.create().texOffs(54, 100).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.6F)), PartPose.offsetAndRotation(-0.5F, -0.5F, -0.5F, 0.0F, -0.3054F, -0.6545F));

		PartDefinition Tumor2_r2 = LegTumor.addOrReplaceChild("Tumor2_r2", CubeListBuilder.create().texOffs(104, 50).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.75F)), PartPose.offsetAndRotation(0.2F, 0.3F, 0.0F, 0.639F, -0.8421F, 0.0883F));

		PartDefinition Tumor1_r2 = LegTumor.addOrReplaceChild("Tumor1_r2", CubeListBuilder.create().texOffs(42, 100).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.4F)), PartPose.offsetAndRotation(-0.5F, -0.5F, 0.5F, 0.0F, -0.3491F, 0.4363F));

		PartDefinition LegTumor2 = RightLegBot.addOrReplaceChild("LegTumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -1.4399F, 0.0F));

		PartDefinition Tumor3_r3 = LegTumor2.addOrReplaceChild("Tumor3_r3", CubeListBuilder.create().texOffs(100, 101).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.6F)), PartPose.offsetAndRotation(-0.5F, -0.5F, -0.5F, 0.0F, -0.3054F, -0.6545F));

		PartDefinition Tumor2_r3 = LegTumor2.addOrReplaceChild("Tumor2_r3", CubeListBuilder.create().texOffs(12, 104).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.75F)), PartPose.offsetAndRotation(0.2F, 0.3F, 0.0F, 0.639F, -0.8421F, 0.0883F));

		PartDefinition Tumor1_r3 = LegTumor2.addOrReplaceChild("Tumor1_r3", CubeListBuilder.create().texOffs(88, 101).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.4F)), PartPose.offsetAndRotation(-0.5F, -0.5F, 0.5F, 0.0F, -0.3491F, 0.4363F));

		PartDefinition Torso = uber.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -20.25F, -0.6F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Hunch_r1 = Torso.addOrReplaceChild("Hunch_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.1F, 5.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Abdomen_r1 = Torso.addOrReplaceChild("Abdomen_r1", CubeListBuilder.create().texOffs(26, 45).addBox(-4.0F, -7.0F, -2.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1F, 1.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition fungus_r4 = Torso.addOrReplaceChild("fungus_r4", CubeListBuilder.create().texOffs(0, 56).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.716F, -6.239F, 7.2013F, -0.111F, -0.6336F, 0.1668F));

		PartDefinition fungus_r5 = Torso.addOrReplaceChild("fungus_r5", CubeListBuilder.create().texOffs(62, 14).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.216F, -11.239F, 8.9013F, -0.3322F, -0.0211F, -0.0821F));

		PartDefinition TheArmOfDespair = Torso.addOrReplaceChild("TheArmOfDespair", CubeListBuilder.create(), PartPose.offsetAndRotation(2.25F, -8.5F, 5.55F, -0.3328F, 0.7447F, 0.0048F));

		PartDefinition tooth_r1 = TheArmOfDespair.addOrReplaceChild("tooth_r1", CubeListBuilder.create().texOffs(12, 54).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, -7.75F, 11.3F, -1.612F, 0.2868F, 1.5151F));

		PartDefinition tooth_r2 = TheArmOfDespair.addOrReplaceChild("tooth_r2", CubeListBuilder.create().texOffs(6, 54).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -7.75F, 9.5F, 0.0F, 0.0F, 1.9635F));

		PartDefinition ForeArm_r1 = TheArmOfDespair.addOrReplaceChild("ForeArm_r1", CubeListBuilder.create().texOffs(90, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(-0.51F)), PartPose.offsetAndRotation(0.5F, -6.3F, 7.3F, -0.0873F, 0.0F, 0.0F));

		PartDefinition Bicep_r1 = TheArmOfDespair.addOrReplaceChild("Bicep_r1", CubeListBuilder.create().texOffs(30, 31).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 11.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.5F, -0.1F, 1.3F, 0.7854F, 0.0F, 0.0F));

		PartDefinition Roots = Torso.addOrReplaceChild("Roots", CubeListBuilder.create(), PartPose.offset(0.284F, -3.239F, 5.8013F));

		PartDefinition fungus_roots_r1 = Roots.addOrReplaceChild("fungus_roots_r1", CubeListBuilder.create().texOffs(26, 66).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.4F, -1.9384F, 0.0095F, 0.0137F));

		PartDefinition Chest = Torso.addOrReplaceChild("Chest", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -13.7F, -6.6F, 10.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.6F));

		PartDefinition Neck_r1 = Chest.addOrReplaceChild("Neck_r1", CubeListBuilder.create().texOffs(96, 85).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.7F, -13.5862F, -2.5063F, 0.48F, 0.0F, 0.0F));

		PartDefinition BackTeeth = Chest.addOrReplaceChild("BackTeeth", CubeListBuilder.create().texOffs(110, 19).addBox(-1.0F, -3.685F, -1.2998F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(3.8F, -13.565F, 3.3998F, -2.833F, -0.0816F, -2.9395F));

		PartDefinition OneBigToothTip_r1 = BackTeeth.addOrReplaceChild("OneBigToothTip_r1", CubeListBuilder.create().texOffs(108, 107).addBox(0.0F, -2.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.185F, -0.7998F, 0.2094F, 0.0F, 0.0F));

		PartDefinition OneBigToothBase_r1 = BackTeeth.addOrReplaceChild("OneBigToothBase_r1", CubeListBuilder.create().texOffs(12, 110).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.615F, 0.5002F, 0.3491F, 0.0F, 0.0F));

		PartDefinition BackTeeth2 = Chest.addOrReplaceChild("BackTeeth2", CubeListBuilder.create().texOffs(106, 97).addBox(-1.0F, -3.685F, -1.2998F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2F, -13.065F, 3.3998F, -2.7857F, 0.0079F, -3.0918F));

		PartDefinition OneBigToothTip_r2 = BackTeeth2.addOrReplaceChild("OneBigToothTip_r2", CubeListBuilder.create().texOffs(0, 109).addBox(0.0F, -2.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.185F, -0.7998F, 0.2094F, 0.0F, 0.0F));

		PartDefinition OneBigToothBase_r2 = BackTeeth2.addOrReplaceChild("OneBigToothBase_r2", CubeListBuilder.create().texOffs(104, 9).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.615F, 0.5002F, 0.3491F, 0.0F, 0.0F));

		PartDefinition BackTeeth3 = Chest.addOrReplaceChild("BackTeeth3", CubeListBuilder.create().texOffs(98, 24).addBox(-1.0F, -3.685F, -1.2998F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-4.2F, -13.2651F, 3.3998F, -2.5759F, 0.2657F, 2.8364F));

		PartDefinition OneBigToothTip_r3 = BackTeeth3.addOrReplaceChild("OneBigToothTip_r3", CubeListBuilder.create().texOffs(6, 109).addBox(0.0F, -2.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.185F, -0.7998F, 0.2094F, 0.0F, 0.0F));

		PartDefinition OneBigToothBase_r3 = BackTeeth3.addOrReplaceChild("OneBigToothBase_r3", CubeListBuilder.create().texOffs(96, 9).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.6151F, 0.5002F, 0.3491F, 0.0F, 0.0F));

		PartDefinition TheCard = Chest.addOrReplaceChild("TheCard", CubeListBuilder.create().texOffs(110, 14).addBox(-1.5F, 4.5F, -0.51F, 3.0F, 4.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.1F, -13.55F, -5.85F, -0.3927F, 0.0F, 0.0F));

		PartDefinition CordLeft_r1 = TheCard.addOrReplaceChild("CordLeft_r1", CubeListBuilder.create().texOffs(84, 111).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2182F));

		PartDefinition CordRight_r1 = TheCard.addOrReplaceChild("CordRight_r1", CubeListBuilder.create().texOffs(20, 110).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition WhatsLeftOfALabCoat = Chest.addOrReplaceChild("WhatsLeftOfALabCoat", CubeListBuilder.create(), PartPose.offset(0.0F, -12.1F, -4.4F));

		PartDefinition cube_r1 = WhatsLeftOfALabCoat.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 17).addBox(-5.0F, -9.0F, -2.5F, 10.0F, 18.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 7.0F, -2.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition Head = uber.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(30, 17).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(0, 50).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F))
				.texOffs(28, 73).addBox(-4.0F, -2.0F, -1.0F, 8.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -32.7F, -7.3F, 0.0436F, 0.0F, 0.0F));

		PartDefinition tooth_r3 = Head.addOrReplaceChild("tooth_r3", CubeListBuilder.create().texOffs(40, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -7.1F, -4.6F, -1.8684F, -0.64F, 0.8932F));

		PartDefinition tooth_r4 = Head.addOrReplaceChild("tooth_r4", CubeListBuilder.create().texOffs(40, 56).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3F, -6.0F, 2.6F, -1.4034F, 0.2375F, 2.2829F));

		PartDefinition RippedMask = Head.addOrReplaceChild("RippedMask", CubeListBuilder.create(), PartPose.offset(0.0F, -1.696F, 0.554F));

		PartDefinition rightearloop2_r1 = RippedMask.addOrReplaceChild("rightearloop2_r1", CubeListBuilder.create().texOffs(24, 107).addBox(0.0F, -0.5F, -1.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(98, 107).addBox(8.3F, -0.5F, -1.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.15F, 0.596F, -3.254F, 1.1345F, 0.0F, 0.0F));

		PartDefinition rightearloop1_r1 = RippedMask.addOrReplaceChild("rightearloop1_r1", CubeListBuilder.create().texOffs(88, 107).addBox(0.0F, -0.5F, -1.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(78, 105).addBox(8.3F, -0.5F, -1.0F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.15F, 0.596F, -1.354F, 1.2654F, 0.0F, 0.0F));

		PartDefinition cube_r2 = RippedMask.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(54, 73).addBox(-4.0F, -2.0F, -2.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 3.196F, -2.954F, 1.5708F, 0.0F, 0.0F));

		PartDefinition Jawbone = Head.addOrReplaceChild("Jawbone", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5553F, -0.9608F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Unterbite_r1 = Jawbone.addOrReplaceChild("Unterbite_r1", CubeListBuilder.create().texOffs(47, 68).addBox(-4.0F, -1.5F, -3.5F, 8.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0553F, 0.4608F, 0.2182F, 0.0F, 0.0F));

		PartDefinition EyeFungus = Head.addOrReplaceChild("EyeFungus", CubeListBuilder.create(), PartPose.offset(2.0F, 0.4F, 1.0F));

		PartDefinition EyeFungusShelf2_r1 = EyeFungus.addOrReplaceChild("EyeFungusShelf2_r1", CubeListBuilder.create().texOffs(58, 38).addBox(-6.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -2.8F, -5.5F, 0.2838F, 0.8215F, 0.0128F));

		PartDefinition EyeFungusShelf1_r1 = EyeFungus.addOrReplaceChild("EyeFungusShelf1_r1", CubeListBuilder.create().texOffs(40, 7).addBox(-6.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, -3.1F, -5.4F, 0.1715F, 0.7778F, 0.0506F));

		PartDefinition FungusHair = Head.addOrReplaceChild("FungusHair", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition FunghairL_r1 = FungusHair.addOrReplaceChild("FunghairL_r1", CubeListBuilder.create().texOffs(62, 21).addBox(-2.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, -6.5F, 0.1F, 0.0F, 0.0F, -1.2217F));

		PartDefinition FunghairC_r1 = FungusHair.addOrReplaceChild("FunghairC_r1", CubeListBuilder.create().texOffs(50, 45).addBox(-2.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, -0.9F, 0.0F, 0.0F, -1.5708F));

		PartDefinition FunghairR_r1 = FungusHair.addOrReplaceChild("FunghairR_r1", CubeListBuilder.create().texOffs(40, 0).addBox(-2.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -6.8F, 0.4F, 0.0F, 0.0F, -1.789F));

		PartDefinition TumorInHisHead = Head.addOrReplaceChild("TumorInHisHead", CubeListBuilder.create(), PartPose.offset(-2.8146F, -4.7182F, 3.1412F));

		PartDefinition Tumor1 = TumorInHisHead.addOrReplaceChild("Tumor1", CubeListBuilder.create(), PartPose.offset(-0.5317F, 0.1573F, 0.2967F));

		PartDefinition TumorB_r1 = Tumor1.addOrReplaceChild("TumorB_r1", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8538F, 1.2609F, -0.0379F, 0.2967F, 0.0F, 0.7854F));

		PartDefinition TumorA_r1 = Tumor1.addOrReplaceChild("TumorA_r1", CubeListBuilder.create().texOffs(42, 100).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2538F, 1.2609F, -1.2379F, -0.576F, 0.0F, 0.7854F));

		PartDefinition Tumor2 = TumorInHisHead.addOrReplaceChild("Tumor2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1683F, 2.8573F, -0.1033F, -0.3127F, 0.5338F, -0.5661F));

		PartDefinition TumorB_r2 = Tumor2.addOrReplaceChild("TumorB_r2", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8538F, 1.2609F, -0.0379F, 0.2967F, 0.0F, 0.7854F));

		PartDefinition TumorA_r2 = Tumor2.addOrReplaceChild("TumorA_r2", CubeListBuilder.create().texOffs(42, 100).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2538F, 1.2609F, -1.2379F, -0.576F, 0.0F, 0.7854F));

		PartDefinition Tumor3 = TumorInHisHead.addOrReplaceChild("Tumor3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3633F, -3.0146F, -0.1935F, 0.6104F, 0.025F, 1.535F));

		PartDefinition TumorB_r3 = Tumor3.addOrReplaceChild("TumorB_r3", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6303F, 0.9799F, 0.2683F, 0.184F, 0.2341F, -0.1092F));

		PartDefinition TumorA_r3 = Tumor3.addOrReplaceChild("TumorA_r3", CubeListBuilder.create().texOffs(42, 100).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3697F, 1.5799F, -1.8317F, -0.576F, 0.0F, 0.7854F));

		PartDefinition Arms = uber.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -31.9959F, -3.1684F, 0.1745F, 0.0F, 0.0F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, -0.7227F, 0.3626F, -0.3491F, 0.0F, 0.3054F));

		PartDefinition cube_r3 = RightArm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(94, 76).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.7F, 4.3F, 1.5F, 0.215F, -0.0376F, 0.1705F));

		PartDefinition Shoulder_r1 = RightArm.addOrReplaceChild("Shoulder_r1", CubeListBuilder.create().texOffs(48, 91).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 1.0F, 0.0F, 0.6471F, -0.1059F, 0.139F));

		PartDefinition ShoulderToothFront = RightArm.addOrReplaceChild("ShoulderToothFront", CubeListBuilder.create().texOffs(66, 101).addBox(-1.0F, -3.685F, -1.2998F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-3.2F, -0.815F, -0.5002F, 0.2694F, 0.2923F, 0.26F));

		PartDefinition OneBigToothTip_r4 = ShoulderToothFront.addOrReplaceChild("OneBigToothTip_r4", CubeListBuilder.create().texOffs(34, 107).addBox(0.0F, -2.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.185F, -0.7998F, 0.2094F, 0.0F, 0.0F));

		PartDefinition OneBigToothBase_r4 = ShoulderToothFront.addOrReplaceChild("OneBigToothBase_r4", CubeListBuilder.create().texOffs(108, 36).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.615F, 0.5002F, 0.3491F, 0.0F, 0.0F));

		PartDefinition ShoulderToothBack = RightArm.addOrReplaceChild("ShoulderToothBack", CubeListBuilder.create().texOffs(88, 97).addBox(-0.9755F, -2.3465F, -1.2052F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(-2.7F, -1.715F, 0.9998F, -2.5725F, 0.1293F, -2.9953F));

		PartDefinition AndItsChildTip_r1 = ShoulderToothBack.addOrReplaceChild("AndItsChildTip_r1", CubeListBuilder.create().texOffs(78, 55).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.2296F, -0.3207F, -0.4276F, 0.0F, 0.0F));

		PartDefinition AndItsChildBase_r1 = ShoulderToothBack.addOrReplaceChild("AndItsChildBase_r1", CubeListBuilder.create().texOffs(90, 24).addBox(-2.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(1.0245F, 0.5536F, -0.1052F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Needle2 = RightArm.addOrReplaceChild("Needle2", CubeListBuilder.create().texOffs(0, 92).addBox(-1.7F, -0.6F, -2.89F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-4.4F, 6.0F, 3.3F, -0.6545F, 0.0F, 0.0F));

		PartDefinition tooth_r5 = Needle2.addOrReplaceChild("tooth_r5", CubeListBuilder.create().texOffs(34, 56).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9F, 2.1F, 1.0F, 3.1378F, 0.5587F, 0.9954F));

		PartDefinition tooth_r6 = Needle2.addOrReplaceChild("tooth_r6", CubeListBuilder.create().texOffs(62, 28).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6F, 4.9F, -5.3F, -1.1489F, -1.0416F, 1.2635F));

		PartDefinition tooth_r7 = Needle2.addOrReplaceChild("tooth_r7", CubeListBuilder.create().texOffs(28, 56).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6F, 13.0F, -3.7F, -0.5873F, -1.3198F, 0.6644F));

		PartDefinition tooth_r8 = Needle2.addOrReplaceChild("tooth_r8", CubeListBuilder.create().texOffs(68, 28).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, 13.0F, 0.0F, 0.0F, 0.0F, 0.7418F));

		PartDefinition cube_r4 = Needle2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(22, 50).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 22.6F, -1.0F, -0.0349F, 0.0F, 0.0F));

		PartDefinition fungus_r6 = Needle2.addOrReplaceChild("fungus_r6", CubeListBuilder.create().texOffs(0, 70).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.816F, 5.111F, 2.6013F, -0.1244F, -0.411F, -0.0346F));

		PartDefinition fungus_r7 = Needle2.addOrReplaceChild("fungus_r7", CubeListBuilder.create().texOffs(50, 52).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.784F, 6.311F, -0.4987F, -0.0947F, -0.1141F, 0.1733F));

		PartDefinition fungus_r8 = Needle2.addOrReplaceChild("fungus_r8", CubeListBuilder.create().texOffs(28, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.716F, 5.811F, -3.1987F, 0.4227F, -0.028F, -0.0616F));

		PartDefinition cube_r5 = Needle2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 6.6F, -5.0F, 0.1165F, 0.2153F, 0.5013F));

		PartDefinition cube_r6 = Needle2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2F, 5.2F, -0.9F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r7 = Needle2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(43, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 5.0F, 1.4F, -1.3204F, 1.2114F, -1.3358F));

		PartDefinition cube_r8 = Needle2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, 5.8F, -3.5F, 0.0695F, -0.1791F, -0.3728F));

		PartDefinition cube_r9 = Needle2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(52, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2F, 5.2F, -0.9F, -0.0514F, 0.2031F, -0.2496F));

		PartDefinition cube_r10 = Needle2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(98, 50).addBox(0.0F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 19.7F, -0.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r11 = Needle2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(96, 91).addBox(0.0F, -7.0F, -2.0F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 17.4F, -0.1F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r12 = Needle2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(98, 42).addBox(-1.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 18.1F, -0.3F, -0.1571F, 0.0F, 0.0F));

		PartDefinition tumor = Needle2.addOrReplaceChild("tumor", CubeListBuilder.create(), PartPose.offset(-1.2F, 3.3F, -0.9F));

		PartDefinition cube_r13 = tumor.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(84, 55).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 2.7F, 3.5F, 0.1147F, 0.4038F, 0.2853F));

		PartDefinition cube_r14 = tumor.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(36, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 3.8F, 0.0F, -0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r15 = tumor.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.2267F, -0.4137F, -0.1302F));

		PartDefinition tumor4 = Needle2.addOrReplaceChild("tumor4", CubeListBuilder.create(), PartPose.offset(-0.9F, 8.0F, -0.6F));

		PartDefinition cube_r16 = tumor4.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 1.1F, -0.3F, 0.4014F, -0.6981F, 0.0F));

		PartDefinition cube_r17 = tumor4.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.0486F, -0.1677F, 0.2833F));

		PartDefinition cube_r18 = tumor4.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, -0.1896F, 0.3156F, -0.5539F));

		PartDefinition tumor5 = Needle2.addOrReplaceChild("tumor5", CubeListBuilder.create(), PartPose.offset(-1.4F, 12.5F, 0.1F));

		PartDefinition cube_r19 = tumor5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.4F, 1.7F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r20 = tumor5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(106, 91).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 2.5F, 0.9F, -0.2654F, -0.2604F, 0.304F));

		PartDefinition cube_r21 = tumor5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 1.7F, 0.9F, -0.4064F, 0.0268F, -0.0963F));

		PartDefinition cube_r22 = tumor5.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 1.7F, -0.4F, 0.0F, -0.2793F, 0.2094F));

		PartDefinition cube_r23 = tumor5.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 103).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.6F, 0.3655F, 0.0503F, 0.1127F));

		PartDefinition cube_r24 = tumor5.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(54, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.2269F, 0.2443F, 0.0F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 0.1773F, 0.2626F, -0.3491F, 0.0F, -0.5236F));

		PartDefinition cube_r25 = LeftArm.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(30, 91).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.6F)), PartPose.offsetAndRotation(5.8622F, 3.9475F, 0.0085F, -0.3086F, -0.0376F, 0.1705F));

		PartDefinition Shoulder_r2 = LeftArm.addOrReplaceChild("Shoulder_r2", CubeListBuilder.create().texOffs(79, 46).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(4.6622F, 1.8475F, 0.3085F, 0.6471F, -0.1059F, 0.139F));

		PartDefinition Needle = LeftArm.addOrReplaceChild("Needle", CubeListBuilder.create().texOffs(94, 65).addBox(-1.7F, -0.6F, -2.89F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.1622F, 6.8475F, 3.6085F, -0.6545F, 0.0F, 0.0F));

		PartDefinition tooth_r9 = Needle.addOrReplaceChild("tooth_r9", CubeListBuilder.create().texOffs(0, 54).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, 10.0F, 4.1F, 1.9567F, 1.4209F, 2.0087F));

		PartDefinition cube_r26 = Needle.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 26.6F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r27 = Needle.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 24.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r28 = Needle.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 22.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r29 = Needle.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 20.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition tooth_r10 = Needle.addOrReplaceChild("tooth_r10", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, 7.8F, -3.0F, 0.0668F, -0.6516F, -2.9024F));

		PartDefinition tooth_r11 = Needle.addOrReplaceChild("tooth_r11", CubeListBuilder.create().texOffs(46, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 11.7F, -4.0F, 2.2987F, -1.1712F, 1.2325F));

		PartDefinition cube_r30 = Needle.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(26, 40).addBox(0.0F, -2.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 22.6F, -1.0F, -3.1067F, -0.0436F, 3.1401F));

		PartDefinition fungus_r9 = Needle.addOrReplaceChild("fungus_r9", CubeListBuilder.create().texOffs(56, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.816F, 5.111F, 2.6013F, -0.1244F, -0.411F, -0.0346F));

		PartDefinition fungus_r10 = Needle.addOrReplaceChild("fungus_r10", CubeListBuilder.create().texOffs(56, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.784F, 6.311F, -0.4987F, -0.0947F, -0.1141F, 0.1733F));

		PartDefinition fungus_r11 = Needle.addOrReplaceChild("fungus_r11", CubeListBuilder.create().texOffs(0, 63).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.716F, 5.811F, -3.1987F, 0.4227F, -0.028F, -0.0616F));

		PartDefinition cube_r31 = Needle.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(49, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 7.6F, -4.3F, 1.2042F, 0.6732F, 1.1472F));

		PartDefinition cube_r32 = Needle.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2F, 5.2F, -0.9F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r33 = Needle.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(46, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 5.0F, 1.4F, -1.3204F, 1.2114F, -1.3358F));

		PartDefinition cube_r34 = Needle.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 5.8F, -3.5F, 0.0695F, -0.1791F, -0.3728F));

		PartDefinition cube_r35 = Needle.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(52, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2F, 5.2F, -0.9F, -0.0514F, 0.2031F, -0.2496F));

		PartDefinition cube_r36 = Needle.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(112, 9).addBox(0.0F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 19.7F, -0.9F, -3.1067F, -0.0436F, 3.1401F));

		PartDefinition cube_r37 = Needle.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(66, 91).addBox(0.0F, -7.0F, -2.0F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 17.4F, -0.1F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r38 = Needle.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(76, 97).addBox(-1.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 18.1F, -0.3F, -0.1571F, 0.0F, 0.0F));

		PartDefinition tumor6 = Needle.addOrReplaceChild("tumor6", CubeListBuilder.create(), PartPose.offset(-1.2F, 3.3F, -0.9F));

		PartDefinition cube_r39 = tumor6.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 2.7F, 3.5F, 0.1147F, 0.4038F, 0.2853F));

		PartDefinition cube_r40 = tumor6.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 3.8F, 0.0F, -0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r41 = tumor6.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(84, 55).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.2267F, -0.4137F, -0.1302F));

		PartDefinition tumor7 = Needle.addOrReplaceChild("tumor7", CubeListBuilder.create(), PartPose.offset(-0.9F, 8.0F, -0.6F));

		PartDefinition cube_r42 = tumor7.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(96, 0).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 1.1F, -0.3F, 0.4014F, -0.6981F, 0.0F));

		PartDefinition cube_r43 = tumor7.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.0486F, -0.1677F, 0.2833F));

		PartDefinition cube_r44 = tumor7.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, -0.1896F, 0.3156F, -0.5539F));

		PartDefinition tumor8 = Needle.addOrReplaceChild("tumor8", CubeListBuilder.create(), PartPose.offset(-1.4F, 12.5F, 0.1F));

		PartDefinition cube_r45 = tumor8.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.4F, 1.7F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r46 = tumor8.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 2.5F, 0.9F, -0.2654F, -0.2604F, 0.304F));

		PartDefinition cube_r47 = tumor8.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(42, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 1.7F, 0.9F, -0.4064F, 0.0268F, -0.0963F));

		PartDefinition cube_r48 = tumor8.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 1.7F, -0.4F, 0.0F, -0.2793F, 0.2094F));

		PartDefinition cube_r49 = tumor8.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(54, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.6F, 0.3655F, 0.0503F, 0.1127F));

		PartDefinition cube_r50 = tumor8.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.2269F, 0.2443F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float movementVal = Mth.cos(limbSwing * 0.8F) * 0.8F * limbSwingAmount;
		float val1 = Mth.cos(ageInTicks/7)/8;
		float val2 = Mth.sin(ageInTicks/5)/6;
		float val3 = Mth.cos(ageInTicks/7)/7;
		float val4 = Mth.sin(ageInTicks/4)/6;
		if (!(limbSwingAmount > -0.15F && limbSwingAmount < 0.15F)){
			this.TheCard.zRot = (Mth.sin(ageInTicks/7)/7);
		} else {
			float v = Mth.sin(ageInTicks/8)/10;
			this.TheCard.zRot = 0;
			this.LeftArm.xRot =-v;
		}
		animateTentacleX(LeftLeg,movementVal);
		animateTentacleX(RightLeg,-movementVal);
		animateTentacleX(LeftLegBottom,LeftLeg.xRot < 0 ? -LeftLeg.xRot * 1.2f : 0);
		animateTentacleX(RightLegBot,RightLeg.xRot < 0 ? -RightLeg.xRot * 1.2f : 0);
		this.Head.yRot = netHeadYaw / (180F / (float) Math.PI);
		animateTentacleX(Jawbone,val1);
		animateTumor(TumorInHisHead,val3);
		animateTumor(LegTumor3,val2);
		animateTumor(LegTumor,val2);
		animateTumor(LegTumor2,val2);
		animateTentacleX(TheArmOfDespair,val4);
		int healArm = entity.getHealAnimationTick();
		int attackArm = entity.getAttackAnimationTick();
		if (healArm > 0) {
			float swing = -2.0F + 1.5F * Mth.triangleWave((float)healArm, 10.0F);
			this.animateTentacleX(RightArm,swing * 0.5f);
			this.animateTentacleX(Needle2,swing * 0.25f);
		}else {
			this.animateTentacleX(RightArm,val3);
			this.animateTentacleX(Needle2,val3);
		}
		if (attackArm > 0) {
			float swing = -2.0F + 1.5F * Mth.triangleWave((float)attackArm, 10.0F);
			this.animateTentacleX(LeftArm,swing * 0.5f);
			this.animateTentacleX(Needle,swing * 0.25f);
		}else {
			this.animateTentacleX(LeftArm,val2);
			this.animateTentacleX(Needle,val2);
		}
		animateTumor(tumor,val1);
		animateTumor(tumor4,val2);
		animateTumor(tumor5,val3);
		animateTumor(tumor6,val1);
		animateTumor(tumor7,val2);
		animateTumor(tumor8,val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float r, float g, float b, float alpha) {
		uber.render(poseStack, vertexConsumer, packedLight, packedOverlay,r,g,b, alpha);
	}
}