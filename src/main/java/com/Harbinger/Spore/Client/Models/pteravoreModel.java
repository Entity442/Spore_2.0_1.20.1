package com.Harbinger.Spore.Client.Models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Hyper.Ptero;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

public class pteravoreModel<T extends Ptero> extends HierarchicalModel<T> implements TentacledModel {
	private final Vector3f ANIMATION_VECTOR_CACHE = new Vector3f();
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "pteravoremodel"), "main");
	private final ModelPart pteravore;
	private final ModelPart torso;
	private final ModelPart frontTorso1;
	private final ModelPart belly;
	private final ModelPart bellyCentre;
	private final ModelPart ribs;
	private final ModelPart lowerTorsoFungus;
	private final ModelPart frontTorso2;
	private final ModelPart torsoFlower;
	private final ModelPart arms;
	private final ModelPart leftArm;
	private final ModelPart leftArm2;
	private final ModelPart leftHand;
	private final ModelPart leftBottomClaw;
	private final ModelPart leftTopClaw;
	private final ModelPart LeftArmFungus;
	private final ModelPart leftArm3;
	private final ModelPart LeftArmFungus2;
	private final ModelPart leftArm4;
	private final ModelPart leftWingTip;
	private final ModelPart rightArm;
	private final ModelPart rightArm2;
	private final ModelPart rightHand;
	private final ModelPart rightBottomClaw;
	private final ModelPart rightTopClaw;
	private final ModelPart rightArm3;
	private final ModelPart rightArm4;
	private final ModelPart rightWingTip;
	private final ModelPart RightArmFungus;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart Head;
	private final ModelPart headLeft;
	private final ModelPart RLowerFang;
	private final ModelPart upperFamg;
	private final ModelPart headTumors;
	private final ModelPart headCrown;
	private final ModelPart headFungus;
	private final ModelPart headRight;
	private final ModelPart upperFang;
	private final ModelPart lowerFang;
	private final ModelPart tailHead;
	private final ModelPart leftThighFang;
	private final ModelPart rightThighFang;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tailFlower;
	private final ModelPart tail3Split1;
	private final ModelPart tail4Split;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail3Split2;
	private final ModelPart legs;
	private final ModelPart leftLeg1;
	private final ModelPart leftLeg2;
	private final ModelPart leftFoot;
	private final ModelPart rightLeg1;
	private final ModelPart rightLeg2;
	private final ModelPart rightLegFungus;
	private final ModelPart rightFoot;

	public pteravoreModel(ModelPart root) {
		this.pteravore = root.getChild("pteravore");
		this.torso = this.pteravore.getChild("torso");
		this.frontTorso1 = this.torso.getChild("frontTorso1");
		this.belly = this.frontTorso1.getChild("belly");
		this.bellyCentre = this.belly.getChild("bellyCentre");
		this.ribs = this.belly.getChild("ribs");
		this.lowerTorsoFungus = this.frontTorso1.getChild("lowerTorsoFungus");
		this.frontTorso2 = this.frontTorso1.getChild("frontTorso2");
		this.torsoFlower = this.frontTorso2.getChild("torsoFlower");
		this.arms = this.frontTorso2.getChild("arms");
		this.leftArm = this.arms.getChild("leftArm");
		this.leftArm2 = this.leftArm.getChild("leftArm2");
		this.leftHand = this.leftArm2.getChild("leftHand");
		this.leftBottomClaw = this.leftHand.getChild("leftBottomClaw");
		this.leftTopClaw = this.leftHand.getChild("leftTopClaw");
		this.LeftArmFungus = this.leftArm2.getChild("LeftArmFungus");
		this.leftArm3 = this.leftArm2.getChild("leftArm3");
		this.LeftArmFungus2 = this.leftArm3.getChild("LeftArmFungus2");
		this.leftArm4 = this.leftArm3.getChild("leftArm4");
		this.leftWingTip = this.leftArm4.getChild("leftWingTip");
		this.rightArm = this.arms.getChild("rightArm");
		this.rightArm2 = this.rightArm.getChild("rightArm2");
		this.rightHand = this.rightArm2.getChild("rightHand");
		this.rightBottomClaw = this.rightHand.getChild("rightBottomClaw");
		this.rightTopClaw = this.rightHand.getChild("rightTopClaw");
		this.rightArm3 = this.rightArm2.getChild("rightArm3");
		this.rightArm4 = this.rightArm3.getChild("rightArm4");
		this.rightWingTip = this.rightArm4.getChild("rightWingTip");
		this.RightArmFungus = this.rightArm3.getChild("RightArmFungus");
		this.neck1 = this.frontTorso2.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.Head = this.neck3.getChild("Head");
		this.headLeft = this.Head.getChild("headLeft");
		this.RLowerFang = this.headLeft.getChild("RLowerFang");
		this.upperFamg = this.headLeft.getChild("upperFamg");
		this.headTumors = this.headLeft.getChild("headTumors");
		this.headCrown = this.headLeft.getChild("headCrown");
		this.headFungus = this.headLeft.getChild("headFungus");
		this.headRight = this.Head.getChild("headRight");
		this.upperFang = this.headRight.getChild("upperFang");
		this.lowerFang = this.headRight.getChild("lowerFang");
		this.tailHead = this.torso.getChild("tailHead");
		this.leftThighFang = this.tailHead.getChild("leftThighFang");
		this.rightThighFang = this.tailHead.getChild("rightThighFang");
		this.tail1 = this.torso.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.tailFlower = this.tail2.getChild("tailFlower");
		this.tail3Split1 = this.tail2.getChild("tail3Split1");
		this.tail4Split = this.tail3Split1.getChild("tail4Split");
		this.tail4 = this.tail3Split1.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail3Split2 = this.tail2.getChild("tail3Split2");
		this.legs = this.pteravore.getChild("legs");
		this.leftLeg1 = this.legs.getChild("leftLeg1");
		this.leftLeg2 = this.leftLeg1.getChild("leftLeg2");
		this.leftFoot = this.leftLeg2.getChild("leftFoot");
		this.rightLeg1 = this.legs.getChild("rightLeg1");
		this.rightLeg2 = this.rightLeg1.getChild("rightLeg2");
		this.rightLegFungus = this.rightLeg2.getChild("rightLegFungus");
		this.rightFoot = this.rightLeg2.getChild("rightFoot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition pteravore = partdefinition.addOrReplaceChild("pteravore", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, 11.0F));

		PartDefinition torso = pteravore.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(162, 10).addBox(-6.75F, -7.0F, -5.0F, 12.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, 0.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition frontTorso1 = torso.addOrReplaceChild("frontTorso1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -9.0F, 0.0F, -1.0908F, 0.0F, 0.0F));

		PartDefinition spine_r1 = frontTorso1.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(226, 49).addBox(0.0F, 0.0F, -6.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3158F, -4.9704F, -10.6675F, 0.3935F, -0.0794F, -0.0448F));

		PartDefinition spine_r2 = frontTorso1.addOrReplaceChild("spine_r2", CubeListBuilder.create().texOffs(40, 160).addBox(-3.0F, -1.0F, -7.5F, 4.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -3.0F, -3.5F, -0.1309F, 0.0436F, 0.0F));

		PartDefinition base_r1 = frontTorso1.addOrReplaceChild("base_r1", CubeListBuilder.create().texOffs(80, 34).addBox(-8.0F, -2.0F, -14.0F, 15.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition belly = frontTorso1.addOrReplaceChild("belly", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 6.0F, -2.5F, -0.1745F, 0.0F, 0.0F));

		PartDefinition bellyCentre = belly.addOrReplaceChild("bellyCentre", CubeListBuilder.create().texOffs(112, 137).addBox(-6.5F, -2.0F, -7.5F, 13.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition ribs = belly.addOrReplaceChild("ribs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right2end_r1 = ribs.addOrReplaceChild("right2end_r1", CubeListBuilder.create().texOffs(230, 242).addBox(-3.4994F, 2.4433F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-6.5299F, -0.0024F, -2.0F, -0.229F, -0.2676F, -0.345F));

		PartDefinition right2_r1 = ribs.addOrReplaceChild("right2_r1", CubeListBuilder.create().texOffs(242, 97).addBox(-1.2889F, -3.9312F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5299F, -0.0024F, -2.0F, -0.3423F, -0.0766F, 0.2918F));

		PartDefinition right1end_r1 = ribs.addOrReplaceChild("right1end_r1", CubeListBuilder.create().texOffs(238, 242).addBox(-4.5286F, 4.0718F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-6.369F, -2.922F, 3.0F, -0.1551F, -0.0803F, -0.3428F));

		PartDefinition right_r1 = ribs.addOrReplaceChild("right_r1", CubeListBuilder.create().texOffs(132, 242).addBox(-0.5879F, -1.9385F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.369F, -2.922F, 3.0F, -0.1687F, 0.045F, 0.3889F));

		PartDefinition left3end_r1 = ribs.addOrReplaceChild("left3end_r1", CubeListBuilder.create().texOffs(242, 218).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(7.0739F, 7.0743F, -5.8952F, -0.0456F, 0.1685F, 1.3051F));

		PartDefinition left3_r1 = ribs.addOrReplaceChild("left3_r1", CubeListBuilder.create().texOffs(72, 242).addBox(-0.8848F, -2.9464F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5299F, 1.9976F, -5.0F, -0.1666F, 0.0522F, 0.3011F));

		PartDefinition left3Start_r1 = ribs.addOrReplaceChild("left3Start_r1", CubeListBuilder.create().texOffs(124, 243).addBox(-2.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.4795F, -0.4395F, -4.5703F, -0.1666F, -0.0522F, -0.3011F));

		PartDefinition left2end_r1 = ribs.addOrReplaceChild("left2end_r1", CubeListBuilder.create().texOffs(242, 210).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(9.5058F, 2.7808F, -2.0F, 0.0F, 0.0F, 0.48F));

		PartDefinition left2_r1 = ribs.addOrReplaceChild("left2_r1", CubeListBuilder.create().texOffs(64, 242).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, -2.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition plane2left1claw_r1 = ribs.addOrReplaceChild("plane2left1claw_r1", CubeListBuilder.create().texOffs(16, 237).addBox(-3.5319F, -2.8034F, -1.2611F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.821F, 8.7147F, 2.7682F, 0.035F, -0.1355F, -2.184F));

		PartDefinition plane1left1claw_r1 = ribs.addOrReplaceChild("plane1left1claw_r1", CubeListBuilder.create().texOffs(240, 32).addBox(-3.5063F, -4.7968F, -0.1193F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.821F, 8.7147F, 2.7682F, 0.0F, 0.0F, -2.1817F));

		PartDefinition baseleft1claw_r1 = ribs.addOrReplaceChild("baseleft1claw_r1", CubeListBuilder.create().texOffs(24, 242).addBox(-2.0933F, 0.256F, -2.1193F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.821F, 8.7147F, 2.7682F, 0.0F, 0.0F, -2.4435F));

		PartDefinition left1end_r1 = ribs.addOrReplaceChild("left1end_r1", CubeListBuilder.create().texOffs(242, 155).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(10.5058F, 2.7808F, 2.0F, 0.0F, 0.0F, 0.48F));

		PartDefinition left1_r1 = ribs.addOrReplaceChild("left1_r1", CubeListBuilder.create().texOffs(56, 242).addBox(-2.0F, -8.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5058F, 2.7808F, 2.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition lowerTorsoFungus = frontTorso1.addOrReplaceChild("lowerTorsoFungus", CubeListBuilder.create(), PartPose.offset(-4.0593F, -5.8392F, 2.6525F));

		PartDefinition Fungus_r1 = lowerTorsoFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, -3.75F, -11.25F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8685F, -4.5866F, -1.9219F, 1.297F, -0.279F, 0.5497F));

		PartDefinition Fungus_r2 = lowerTorsoFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, -11.75F, -6.25F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8685F, -4.5866F, -1.9219F, 1.9544F, -0.7331F, 0.3689F));

		PartDefinition Fungus_r3 = lowerTorsoFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 0).addBox(-11.5F, -7.0F, -7.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, 1.31F, -0.4217F, -0.4174F));

		PartDefinition Fungus_r4 = lowerTorsoFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 7).addBox(-1.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5575F, 2.8681F, -0.7511F, 1.2256F, 0.3977F, 0.4877F));

		PartDefinition Fungus_r5 = lowerTorsoFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 0).addBox(-9.5F, -1.0F, -1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.8866F, 0.377F, -0.3785F));

		PartDefinition frontTorso2 = frontTorso1.addOrReplaceChild("frontTorso2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6262F, 2.25F, -12.4262F, 0.7418F, 0.0F, 0.0F));

		PartDefinition spine_r3 = frontTorso2.addOrReplaceChild("spine_r3", CubeListBuilder.create().texOffs(80, 208).addBox(-4.0F, 0.0F, -9.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8358F, -6.1047F, 0.9171F, 0.2572F, -0.096F, -0.0043F));

		PartDefinition base_r2 = frontTorso2.addOrReplaceChild("base_r2", CubeListBuilder.create().texOffs(104, 10).addBox(-9.0F, -1.0F, -8.0F, 16.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6262F, -2.75F, -2.5738F, 0.0F, 0.1309F, 0.0F));

		PartDefinition torsoFlower = frontTorso2.addOrReplaceChild("torsoFlower", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2993F, 3.9932F, -9.0082F, -0.4502F, 0.2909F, -0.0945F));

		PartDefinition cube_r1 = torsoFlower.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-7, 14).addBox(-7.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r2 = torsoFlower.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(-7, 0).addBox(0.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r3 = torsoFlower.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r4 = torsoFlower.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(-7, 0).addBox(-4.0F, 0.0F, -7.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition arms = frontTorso2.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -11.0F));

		PartDefinition leftArm = arms.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(190, 62).addBox(-3.5F, -4.5F, -4.0F, 7.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -1.5F, 1.0F, 1.0632F, 0.2073F, 1.0266F));

		PartDefinition leftArm2 = leftArm.addOrReplaceChild("leftArm2", CubeListBuilder.create().texOffs(0, 92).addBox(-4.0F, -2.5F, -2.5F, 32.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-7.0F, 0.0F, 2.5F, 35.0F, 0.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, -0.1632F, -0.1318F, -0.2225F));

		PartDefinition leftHand = leftArm2.addOrReplaceChild("leftHand", CubeListBuilder.create().texOffs(228, 109).addBox(-3.0F, -3.0F, -3.0F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.4077F, -0.6527F, -0.1215F, -0.1745F, -0.3054F, 0.0F));

		PartDefinition leftBottomClaw = leftHand.addOrReplaceChild("leftBottomClaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4605F, 1.4564F, -0.4596F, -0.3843F, -0.0829F, -0.202F));

		PartDefinition claw_r1 = leftBottomClaw.addOrReplaceChild("claw_r1", CubeListBuilder.create().texOffs(200, 228).addBox(-2.0F, -3.0F, -4.0F, 0.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7633F, 1.0675F, 0.1676F, 1.0036F, 0.0F, 0.4363F));

		PartDefinition claw_r2 = leftBottomClaw.addOrReplaceChild("claw_r2", CubeListBuilder.create().texOffs(234, 210).addBox(0.0F, -3.0F, -3.0F, 0.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7633F, 1.0675F, 0.1676F, 0.9163F, 0.0F, 0.0F));

		PartDefinition leftTopClaw = leftHand.addOrReplaceChild("leftTopClaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7559F, -2.4757F, -1.7571F, 0.3843F, -0.0829F, 0.202F));

		PartDefinition claw_r3 = leftTopClaw.addOrReplaceChild("claw_r3", CubeListBuilder.create().texOffs(120, 226).addBox(0.0F, -9.0F, -2.75F, 0.0F, 11.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 239).addBox(-1.0F, -3.0F, -1.25F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2526F, 1.3298F, -1.2639F, -0.1309F, 0.0F, -0.7418F));

		PartDefinition claw_r4 = leftTopClaw.addOrReplaceChild("claw_r4", CubeListBuilder.create().texOffs(158, 230).addBox(-2.0F, -7.5F, -3.0F, 0.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(46, 242).addBox(-3.0F, -2.5F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7633F, -1.0675F, 0.1676F, -0.1309F, 0.0F, -0.3054F));

		PartDefinition claw_r5 = leftTopClaw.addOrReplaceChild("claw_r5", CubeListBuilder.create().texOffs(16, 232).addBox(0.0F, -7.75F, -2.0F, 0.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(116, 243).addBox(-1.0F, -1.75F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7633F, -1.0675F, 0.1676F, -0.1745F, 0.0F, 0.0F));

		PartDefinition LeftArmFungus = leftArm2.addOrReplaceChild("LeftArmFungus", CubeListBuilder.create(), PartPose.offsetAndRotation(3.9971F, -2.8814F, 2.0786F, 0.0F, 0.0F, 1.3526F));

		PartDefinition Fungus_r6 = LeftArmFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 0).addBox(-0.5F, -12.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(-7, 14).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r7 = LeftArmFungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r8 = LeftArmFungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(-7, 7).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r9 = LeftArmFungus.addOrReplaceChild("Fungus_r9", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition leftArm3 = leftArm2.addOrReplaceChild("leftArm3", CubeListBuilder.create().texOffs(0, 102).addBox(-2.2118F, -2.0F, -1.9732F, 4.0F, 4.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(80, 62).addBox(-13.2118F, 0.25F, -1.9732F, 11.0F, 0.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(28.0F, 0.0F, -0.5F, -0.7676F, -0.6468F, -0.8916F));

		PartDefinition LeftArmFungus2 = leftArm3.addOrReplaceChild("LeftArmFungus2", CubeListBuilder.create(), PartPose.offset(-2.0029F, 4.1186F, 14.5786F));

		PartDefinition Fungus_r10 = LeftArmFungus2.addOrReplaceChild("Fungus_r10", CubeListBuilder.create().texOffs(-7, 14).addBox(-0.5F, -3.0F, -6.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r11 = LeftArmFungus2.addOrReplaceChild("Fungus_r11", CubeListBuilder.create().texOffs(-7, 7).addBox(0.5F, -5.0F, 1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r12 = LeftArmFungus2.addOrReplaceChild("Fungus_r12", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, -4.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r13 = LeftArmFungus2.addOrReplaceChild("Fungus_r13", CubeListBuilder.create().texOffs(-7, 7).addBox(-3.5F, -6.0F, -10.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create().texOffs(112, 110).addBox(-2.2118F, -1.0F, -1.9732F, 3.0F, 3.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(-29, 34).addBox(-13.2118F, 0.5F, -6.9732F, 11.0F, 0.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5F, 22.0F, 0.0F, 0.829F, 0.0F));

		PartDefinition leftWingTip = leftArm4.addOrReplaceChild("leftWingTip", CubeListBuilder.create().texOffs(230, 228).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.146F, 0.7206F, 21.5931F, 0.5303F, 0.151F, 0.0879F));

		PartDefinition plane2_r1 = leftWingTip.addOrReplaceChild("plane2_r1", CubeListBuilder.create().texOffs(202, 0).addBox(1.0F, -4.0F, -2.0F, 0.0F, 7.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2595F, -0.035F, 0.1355F));

		PartDefinition plane1_r1 = leftWingTip.addOrReplaceChild("plane1_r1", CubeListBuilder.create().texOffs(28, 227).addBox(-1.0F, -4.0F, -2.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition rightArm = arms.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(0, 194).addBox(-3.5F, -4.5F, -4.0F, 6.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2475F, -1.5F, 1.0F, 1.5818F, -0.2043F, -0.9679F));

		PartDefinition rightArm2 = rightArm.addOrReplaceChild("rightArm2", CubeListBuilder.create().texOffs(104, 0).addBox(-28.0F, -2.5F, -2.5F, 32.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(36, 62).addBox(-27.0F, -2.001F, -2.0F, 30.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 17).addBox(-28.0F, 0.0F, 1.5F, 35.0F, 0.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, -0.1632F, 0.1318F, 0.2225F));

		PartDefinition rightHand = rightArm2.addOrReplaceChild("rightHand", CubeListBuilder.create().texOffs(228, 109).addBox(-2.0F, -3.0F, -3.0F, 5.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.4077F, -0.6527F, -0.1215F, -0.1745F, 0.3054F, 0.0F));

		PartDefinition rightBottomClaw = rightHand.addOrReplaceChild("rightBottomClaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4605F, 1.4564F, -0.4596F, -0.3843F, 0.0829F, 0.202F));

		PartDefinition claw_r6 = rightBottomClaw.addOrReplaceChild("claw_r6", CubeListBuilder.create().texOffs(200, 228).addBox(2.0F, -3.0F, -4.0F, 0.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7633F, 1.0675F, 0.1676F, 1.0036F, 0.0F, -0.4363F));

		PartDefinition claw_r7 = rightBottomClaw.addOrReplaceChild("claw_r7", CubeListBuilder.create().texOffs(234, 210).addBox(0.0F, -3.0F, -3.0F, 0.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7633F, 1.0675F, 0.1676F, 0.9163F, 0.0F, 0.0F));

		PartDefinition rightTopClaw = rightHand.addOrReplaceChild("rightTopClaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7559F, -2.4757F, -1.7571F, 0.3843F, 0.0829F, -0.202F));

		PartDefinition claw_r8 = rightTopClaw.addOrReplaceChild("claw_r8", CubeListBuilder.create().texOffs(120, 226).addBox(0.0F, -9.0F, -2.75F, 0.0F, 11.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 239).addBox(-1.0F, -3.0F, -1.25F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2526F, 1.3298F, -1.2639F, -0.1309F, 0.0F, 0.7418F));

		PartDefinition claw_r9 = rightTopClaw.addOrReplaceChild("claw_r9", CubeListBuilder.create().texOffs(158, 230).addBox(2.0F, -7.5F, -3.0F, 0.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(46, 242).addBox(1.0F, -2.5F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7633F, -1.0675F, 0.1676F, -0.1309F, 0.0F, 0.3054F));

		PartDefinition claw_r10 = rightTopClaw.addOrReplaceChild("claw_r10", CubeListBuilder.create().texOffs(16, 232).addBox(0.0F, -7.75F, -2.0F, 0.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(116, 243).addBox(-1.0F, -1.75F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7633F, -1.0675F, 0.1676F, -0.1745F, 0.0F, 0.0F));

		PartDefinition rightArm3 = rightArm2.addOrReplaceChild("rightArm3", CubeListBuilder.create().texOffs(56, 110).addBox(-1.7882F, -2.0F, -1.9732F, 4.0F, 4.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(80, 86).addBox(2.2118F, 0.25F, -1.9732F, 11.0F, 0.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.0F, 0.0F, -0.5F, -1.1457F, 0.8769F, 0.5813F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create().texOffs(0, 130).addBox(-0.7882F, -1.0F, -1.9732F, 3.0F, 3.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(-29, 63).addBox(2.2118F, 0.5F, -6.9732F, 11.0F, 0.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.5F, 22.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition rightWingTip = rightArm4.addOrReplaceChild("rightWingTip", CubeListBuilder.create().texOffs(0, 232).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.146F, 0.7206F, 21.5931F, 0.5303F, -0.151F, -0.0879F));

		PartDefinition plane3_r1 = rightWingTip.addOrReplaceChild("plane3_r1", CubeListBuilder.create().texOffs(202, 0).addBox(-1.0F, -4.0F, -2.0F, 0.0F, 7.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2595F, 0.035F, -0.1355F));

		PartDefinition plane2_r2 = rightWingTip.addOrReplaceChild("plane2_r2", CubeListBuilder.create().texOffs(28, 227).addBox(1.0F, -4.0F, -2.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition RightArmFungus = rightArm3.addOrReplaceChild("RightArmFungus", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2124F, 1.6419F, 10.5786F, -1.5708F, 0.0F, 0.0F));

		PartDefinition Fungus_r14 = RightArmFungus.addOrReplaceChild("Fungus_r14", CubeListBuilder.create().texOffs(-7, 7).addBox(-5.5F, -4.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r15 = RightArmFungus.addOrReplaceChild("Fungus_r15", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r16 = RightArmFungus.addOrReplaceChild("Fungus_r16", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, 5.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition neck1 = frontTorso2.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(62, 190).addBox(-5.0F, -1.25F, -7.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6262F, -1.25F, -6.5738F, -0.7418F, 0.0F, 0.0F));

		PartDefinition spine_r4 = neck1.addOrReplaceChild("spine_r4", CubeListBuilder.create().texOffs(232, 16).addBox(-1.0F, -0.5F, -5.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8309F, -1.2067F, -2.4548F, -0.0919F, -0.096F, -0.0043F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(186, 28).addBox(-3.2392F, -13.3259F, -3.7057F, 7.0F, 16.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(74, 92).addBox(-0.8202F, -13.4971F, 1.7669F, 2.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2608F, 2.7904F, -6.9717F, 0.6109F, 0.0F, -0.0436F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9885F, -10.8046F, -2.4557F, 0.1309F, 0.0F, 0.0436F));

		PartDefinition spine_r5 = neck3.addOrReplaceChild("spine_r5", CubeListBuilder.create().texOffs(94, 190).addBox(-1.0F, -6.0F, -12.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.8279F, 5.6056F, 0.0873F, 0.0F, 0.0F));

		PartDefinition base_r3 = neck3.addOrReplaceChild("base_r3", CubeListBuilder.create().texOffs(54, 138).addBox(-0.5F, -7.0F, -15.0F, 6.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7467F, 0.1527F, 5.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition Head = neck3.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -2.0F, -9.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition headLeft = Head.addOrReplaceChild("headLeft", CubeListBuilder.create().texOffs(146, 31).addBox(-8.0F, -7.0F, -12.0F, 8.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(150, 55).addBox(-8.0F, -7.0F, -12.0F, 8.0F, 12.0F, 12.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition RLowerFang = headLeft.addOrReplaceChild("RLowerFang", CubeListBuilder.create().texOffs(168, 237).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4655F, 3.7925F, -12.4752F, 0.3331F, 0.0225F, -0.5232F));

		PartDefinition plane2_r3 = RLowerFang.addOrReplaceChild("plane2_r3", CubeListBuilder.create().texOffs(118, 178).addBox(-3.0F, 1.0F, -10.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3141F, 0.2595F, 0.1355F));

		PartDefinition upperFamg = headLeft.addOrReplaceChild("upperFamg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4655F, -3.7641F, -11.4752F, -0.3331F, 0.0225F, 0.5232F));

		PartDefinition plane4_r1 = upperFamg.addOrReplaceChild("plane4_r1", CubeListBuilder.create().texOffs(226, 8).addBox(-2.0F, -1.0F, -6.0F, 5.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.2476F, -0.2724F, -0.5027F));

		PartDefinition plane3_r2 = upperFamg.addOrReplaceChild("plane3_r2", CubeListBuilder.create().texOffs(226, 0).addBox(-2.0F, -1.0F, -6.0F, 5.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.3141F, 0.2595F, -0.1355F));

		PartDefinition headTumors = headLeft.addOrReplaceChild("headTumors", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4486F, 3.504F, -1.115F, -0.3054F, -0.6981F, 0.0F));

		PartDefinition Tumor_r1 = headTumors.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(56, 102).addBox(1.5F, -1.5F, -2.75F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.5569F, 3.0453F, 1.0957F, 0.3312F, 0.6681F, -0.7794F));

		PartDefinition Tumor_r2 = headTumors.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(156, 178).addBox(-2.75F, -2.5F, -2.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3875F, -3.383F, -2.3347F, 0.6625F, 0.0949F, 0.6994F));

		PartDefinition Tumor_r3 = headTumors.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(208, 169).addBox(-2.0F, -3.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8667F, -1.3456F, 0.831F, 0.9163F, 0.5236F, 0.0F));

		PartDefinition headCrown = headLeft.addOrReplaceChild("headCrown", CubeListBuilder.create(), PartPose.offset(-5.6291F, -7.2748F, -3.1346F));

		PartDefinition Petal4_r1 = headCrown.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-2.0F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8861F, -0.5245F, 0.0399F, 0.1745F, 0.0F, 0.4363F));

		PartDefinition Petal3_r1 = headCrown.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-6.0F, -2.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6315F, 1.4073F, 0.0399F, 0.263F, -0.1603F, -0.1693F));

		PartDefinition Petal2_r1 = headCrown.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-4.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, -3.9601F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = headCrown.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.0F, 0.0F, -5.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, 4.0399F, 0.3838F, 0.2129F, -0.4821F));

		PartDefinition headFungus = headLeft.addOrReplaceChild("headFungus", CubeListBuilder.create(), PartPose.offset(-9.2871F, 1.175F, -7.9201F));

		PartDefinition Fungus_r17 = headFungus.addOrReplaceChild("Fungus_r17", CubeListBuilder.create().texOffs(-7, 0).addBox(-2.5F, 7.25F, -11.25F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8685F, -4.5866F, -1.9219F, 0.7634F, 0.1482F, 0.7943F));

		PartDefinition Fungus_r18 = headFungus.addOrReplaceChild("Fungus_r18", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r19 = headFungus.addOrReplaceChild("Fungus_r19", CubeListBuilder.create().texOffs(-7, 0).addBox(-5.5F, 0.0F, -10.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5575F, 2.8681F, -0.7511F, -0.3667F, 0.5152F, -0.3599F));

		PartDefinition Fungus_r20 = headFungus.addOrReplaceChild("Fungus_r20", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.5F, -1.0F, -1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, -0.3719F, -0.2779F, -0.4546F));

		PartDefinition headRight = Head.addOrReplaceChild("headRight", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r5 = headRight.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(28, 200).addBox(-2.0F, 0.0F, -6.5F, 2.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, -4.5F, 0.0F, 0.0F, 0.0873F));

		PartDefinition cube_r6 = headRight.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(122, 205).addBox(-2.0F, -5.0F, -5.4926F, 2.0F, 5.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -2.0F, -3.5F, 0.0F, 0.0F, -0.2182F));

		PartDefinition upperFang = headRight.addOrReplaceChild("upperFang", CubeListBuilder.create().texOffs(232, 118).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6875F, -3.1014F, -10.1472F, -0.3568F, -0.2048F, 0.0757F));

		PartDefinition plane2_r4 = upperFang.addOrReplaceChild("plane2_r4", CubeListBuilder.create().texOffs(80, 178).addBox(-4.0F, 1.0F, -10.0F, 7.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.035F, -0.2595F, -0.1355F));

		PartDefinition plane1_r2 = upperFang.addOrReplaceChild("plane1_r2", CubeListBuilder.create().texOffs(202, 19).addBox(-4.0F, -1.0F, -7.0F, 6.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition lowerFang = headRight.addOrReplaceChild("lowerFang", CubeListBuilder.create().texOffs(168, 230).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2546F, 4.1443F, -10.7065F, -0.0666F, -0.273F, -0.8292F));

		PartDefinition plane2_r5 = lowerFang.addOrReplaceChild("plane2_r5", CubeListBuilder.create().texOffs(34, 179).mirror().addBox(0.0F, -4.0F, -12.0F, 0.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.035F, -0.2595F, -0.1355F));

		PartDefinition plane1_r3 = lowerFang.addOrReplaceChild("plane1_r3", CubeListBuilder.create().texOffs(204, 102).mirror().addBox(-1.0F, -2.0F, -10.0F, 0.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0285F, 0.1278F, -0.22F));

		PartDefinition tailHead = torso.addOrReplaceChild("tailHead", CubeListBuilder.create(), PartPose.offset(1.2838F, 0.1842F, 4.1976F));

		PartDefinition topHead_r1 = tailHead.addOrReplaceChild("topHead_r1", CubeListBuilder.create().texOffs(54, 205).addBox(-6.2838F, -4.1842F, -3.1976F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition jaw_r1 = tailHead.addOrReplaceChild("jaw_r1", CubeListBuilder.create().texOffs(84, 220).addBox(2.0766F, -4.0293F, -2.3949F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.159F, 0.3562F, -0.6237F));

		PartDefinition leftThighFang = tailHead.addOrReplaceChild("leftThighFang", CubeListBuilder.create().texOffs(232, 202).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9439F, -1.2136F, 3.2013F, -1.3242F, 0.3864F, 0.0409F));

		PartDefinition plane2_r6 = leftThighFang.addOrReplaceChild("plane2_r6", CubeListBuilder.create().texOffs(119, 231).mirror().addBox(-4.0F, -10.0F, -1.0F, 7.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.035F, -0.1355F, 0.2595F));

		PartDefinition plane1_r4 = leftThighFang.addOrReplaceChild("plane1_r4", CubeListBuilder.create().texOffs(152, 235).addBox(-4.0F, -7.0F, 1.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition rightThighFang = tailHead.addOrReplaceChild("rightThighFang", CubeListBuilder.create().texOffs(232, 166).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5115F, -1.2136F, 4.2013F, -1.0908F, 0.0F, 0.0F));

		PartDefinition plane3_r3 = rightThighFang.addOrReplaceChild("plane3_r3", CubeListBuilder.create().texOffs(46, 230).mirror().addBox(-3.0F, -10.0F, -1.0F, 7.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.035F, 0.1355F, -0.2595F));

		PartDefinition plane2_r7 = rightThighFang.addOrReplaceChild("plane2_r7", CubeListBuilder.create().texOffs(240, 32).addBox(-2.0F, -7.0F, 1.0F, 6.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.3054F, -0.2618F));

		PartDefinition tail1 = torso.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 177).addBox(-1.0F, -2.0F, -1.0F, 5.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2497F, -1.1051F, 4.8157F, -1.1456F, 0.466F, -0.1523F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(96, 158).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9994F, 0.5F, 11.0F, -0.304F, -0.5083F, -0.0088F));

		PartDefinition tailFlower = tail2.addOrReplaceChild("tailFlower", CubeListBuilder.create(), PartPose.offsetAndRotation(0.794F, 0.3147F, 2.7437F, 0.2533F, -0.067F, 0.2533F));

		PartDefinition cube_r7 = tailFlower.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 7).addBox(-7.0F, -3.0F, 0.5F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 0.0F));

		PartDefinition cube_r8 = tailFlower.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 7).addBox(0.0F, -4.0F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));

		PartDefinition cube_r9 = tailFlower.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r10 = tailFlower.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition tail3Split1 = tail2.addOrReplaceChild("tail3Split1", CubeListBuilder.create().texOffs(164, 137).addBox(-1.5F, -1.5F, -2.0F, 3.0F, 3.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.25F, 14.0F, -0.2618F, -0.4363F, 0.0F));

		PartDefinition tail4Split = tail3Split1.addOrReplaceChild("tail4Split", CubeListBuilder.create().texOffs(178, 0).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5F, 13.0F, 0.061F, -0.3678F, 0.1407F));

		PartDefinition splane_r1 = tail4Split.addOrReplaceChild("splane_r1", CubeListBuilder.create().texOffs(176, 204).addBox(-1.5F, -0.5F, -4.5F, 3.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 0.5F, 3.5F, 0.0F, 0.0F, -0.5236F));

		PartDefinition splane_r2 = tail4Split.addOrReplaceChild("splane_r2", CubeListBuilder.create().texOffs(206, 204).addBox(-1.5F, -0.5F, -4.5F, 3.0F, 0.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 3.5F, 0.0F, 0.0F, 0.3054F));

		PartDefinition tail4 = tail3Split1.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(166, 96).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 13.0F, 0.6545F, 0.48F, 0.0F));

		PartDefinition tail4Plane_r1 = tail4.addOrReplaceChild("tail4Plane_r1", CubeListBuilder.create().texOffs(176, 169).addBox(-2.0F, -2.0F, -3.0F, 0.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -0.75F, 1.75F, 0.1745F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(192, 189).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 15.0F, -0.3054F, 0.7418F, 0.0F));

		PartDefinition tail8_r1 = tail5.addOrReplaceChild("tail8_r1", CubeListBuilder.create().texOffs(150, 79).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 0.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1735F, -0.1228F, 6.0F, 0.0F, 0.0F, -1.9635F));

		PartDefinition tail7_r1 = tail5.addOrReplaceChild("tail7_r1", CubeListBuilder.create().texOffs(176, 155).addBox(-3.0F, 0.0F, -7.0F, 5.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1735F, -0.3728F, 6.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition tail6_r1 = tail5.addOrReplaceChild("tail6_r1", CubeListBuilder.create().texOffs(166, 114).addBox(-1.5F, 0.5F, -7.0F, 4.0F, 0.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 6.0F, 0.0F, 0.0F, 0.3054F));

		PartDefinition tail3Split2 = tail2.addOrReplaceChild("tail3Split2", CubeListBuilder.create().texOffs(122, 190).addBox(-1.5F, -0.5F, -2.0F, 2.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.75F, 0.25F, 14.0F, -0.4096F, 0.2771F, 0.0764F));

		PartDefinition plane2_r8 = tail3Split2.addOrReplaceChild("plane2_r8", CubeListBuilder.create().texOffs(190, 50).addBox(-3.0F, 0.0F, -1.5F, 6.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5F, 4.5F, 0.0F, 0.0F, 1.3526F));

		PartDefinition plane1_r5 = tail3Split2.addOrReplaceChild("plane1_r5", CubeListBuilder.create().texOffs(190, 50).addBox(-3.0F, 0.0F, -1.5F, 6.0F, 0.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5F, 4.5F, 0.0F, 0.0F, -0.48F));

		PartDefinition legs = pteravore.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition leftLeg1 = legs.addOrReplaceChild("leftLeg1", CubeListBuilder.create().texOffs(200, 129).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5811F, -10.8152F, 0.8712F, -0.7208F, -0.1096F, -0.6496F));

		PartDefinition leftLeg2 = leftLeg1.addOrReplaceChild("leftLeg2", CubeListBuilder.create().texOffs(0, 157).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(88, 117).addBox(-1.5F, 0.5F, -0.5F, 3.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.5F, 0.0F, -0.4916F, -0.3458F, 0.397F));

		PartDefinition leftFoot = leftLeg2.addOrReplaceChild("leftFoot", CubeListBuilder.create().texOffs(150, 96).addBox(-3.0F, -2.0F, -1.0F, 5.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(93, 173).addBox(0.0F, 4.0F, -4.0F, 0.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4798F, 1.9185F, 14.3861F, -0.3645F, -0.089F, 0.1163F));

		PartDefinition plane_r1 = leftFoot.addOrReplaceChild("plane_r1", CubeListBuilder.create().texOffs(96, 138).addBox(-1.0F, 5.5F, -6.0F, 0.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, -0.0791F, 0.0368F, 0.2167F));

		PartDefinition plane_r2 = leftFoot.addOrReplaceChild("plane_r2", CubeListBuilder.create().texOffs(46, 227).addBox(0.0F, -7.5F, -5.0F, 0.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition rightLeg1 = legs.addOrReplaceChild("rightLeg1", CubeListBuilder.create().texOffs(202, 79).addBox(-2.5F, -1.5F, -2.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5811F, -10.8152F, 0.8712F, -0.7208F, 0.1096F, 0.6496F));

		PartDefinition rightLeg2 = rightLeg1.addOrReplaceChild("rightLeg2", CubeListBuilder.create().texOffs(136, 158).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.5F, 0.0F, -0.4916F, 0.3458F, -0.397F));

		PartDefinition rightLegFungus = rightLeg2.addOrReplaceChild("rightLegFungus", CubeListBuilder.create(), PartPose.offset(-3.4782F, 2.476F, 3.7813F));

		PartDefinition Fungus_r21 = rightLegFungus.addOrReplaceChild("Fungus_r21", CubeListBuilder.create().texOffs(0, 14).addBox(-3.5F, -3.5F, 0.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -1.1025F, 4.2108F, 0.3325F, 0.0523F, -0.5154F));

		PartDefinition Fungus_r22 = rightLegFungus.addOrReplaceChild("Fungus_r22", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.5F, 3.0F, 7.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -2.1025F, -2.7892F, 0.0037F, -0.0909F, 0.2977F));

		PartDefinition rightFoot = rightLeg2.addOrReplaceChild("rightFoot", CubeListBuilder.create().texOffs(62, 179).addBox(-2.0F, -2.0F, -1.0F, 5.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(212, 13).addBox(0.0F, 4.0F, -4.0F, 0.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4798F, 1.9185F, 14.3861F, -0.3645F, 0.089F, -0.1163F));

		PartDefinition plane_r3 = rightFoot.addOrReplaceChild("plane_r3", CubeListBuilder.create().texOffs(96, 138).addBox(1.0F, 5.5F, -6.0F, 0.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, -0.0791F, -0.0368F, -0.2167F));

		PartDefinition plane_r4 = rightFoot.addOrReplaceChild("plane_r4", CubeListBuilder.create().texOffs(46, 227).addBox(0.0F, -7.5F, -5.0F, 0.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, 0.2182F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}
	private void animateState(AnimationDefinition definition, float value,float multiplies) {
		long movement = (long) ( (value * 30 * multiplies));
		KeyframeAnimations.animate(this, definition, movement, 1f, ANIMATION_VECTOR_CACHE);
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float movementValue = Mth.cos(limbSwing * 0.6F) * 1.2F * limbSwingAmount;
		float idleMovementValue = Mth.cos(ageInTicks/6)/2;
		float headSpin = (netHeadYaw / (180F / (float) Math.PI)) * 0.3f;
		float val1 = Mth.cos(ageInTicks/7)/6;
		float val2 = Mth.sin(ageInTicks/5)/7;
		float val3 = Mth.cos(ageInTicks/5)/6;
		float val4 = Mth.sin(ageInTicks/6)/6;
		if (!entity.onGround() && !entity.isInFluidType()){
			this.animateState(FLIGHT, ageInTicks,2f);
			animateTentacleX(leftLeg1,idleMovementValue);
			animateTentacleX(rightLeg1,-idleMovementValue);
		}else{
			animateTentacleZ(leftArm2, movementValue);
			animateTentacleZ(rightArm2, movementValue);
			animateTentacleX(leftArm3,leftArm2.xRot < 0 ? -leftArm2.xRot : 0);
			animateTentacleX(rightArm3,rightArm2.xRot < 0 ? -rightArm2.xRot : 0);
			animateTentacleY(neck1,headSpin);
			animateTentacleY(neck2,headSpin);
			animateTentacleY(neck3,headSpin);
		}
		animateTentacleX(leftLeg2,leftLeg1.xRot < 0 ? -leftLeg1.xRot : 0);
		animateTentacleX(rightLeg2,rightLeg1.xRot < 0 ? -rightLeg1.xRot : 0);
		animateTentacleY(headLeft,val1);
		animateTentacleY(headRight,-val1);
		animateTumor(headTumors,val4);
		animateTentacleY(upperFamg,val3);
		animateTentacleY(RLowerFang,val2);
		animateTentacleY(upperFang,-val2);
		animateTentacleX(lowerFang,-val4);
		animateTentacleZ(tail2,val3);
		animateTentacleY(tail2,val2);
		animateTentacleY(tail3Split1,val2);
		animateTentacleY(tail4,val2);
		animateTentacleY(tail5,val2);
		animateTentacleX(tail4Split,val3);
		animateTentacleX(tail3Split2,val1);
		animateTentacleZ(leftThighFang,val3);
		animateTentacleZ(rightThighFang,-val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float r, float g, float b, float alpha) {
		pteravore.render(poseStack, vertexConsumer, packedLight, packedOverlay,r,g,b, alpha);
	}

	@Override
	public ModelPart root() {
		return pteravore;
	}


	public static final AnimationDefinition FLIGHT = AnimationDefinition.Builder.withLength(1.0F).looping()
			.addAnimation("pteravore", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.625F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.5F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("pteravore", new AnimationChannel(AnimationChannel.Targets.POSITION,
					new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 3.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2917F, KeyframeAnimations.posVec(0.0F, 0.8F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.625F, KeyframeAnimations.posVec(0.0F, 5.8F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 3.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(-12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("neck3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.25F, KeyframeAnimations.degreeVec(-7.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7083F, KeyframeAnimations.degreeVec(2.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("leftArm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-82.5F, 0.0F, -65.0F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2917F, KeyframeAnimations.degreeVec(-67.4205F, -6.8269F, -81.3026F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-92.5662F, 10.6621F, -25.2546F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(-82.5F, 0.0F, -65.0F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("leftArm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(44.2419F, 115.4167F, 32.7077F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2917F, KeyframeAnimations.degreeVec(64.2419F, 115.4167F, 32.7077F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.7083F, KeyframeAnimations.degreeVec(-8.8463F, 115.4167F, 32.7077F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(44.2419F, 115.4167F, 32.7077F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("rightArm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(-114.4721F, 2.3872F, 52.7932F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.2917F, KeyframeAnimations.degreeVec(-103.5571F, 9.7299F, 68.7674F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-128.6633F, -8.435F, 21.8071F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(-114.4721F, 2.3872F, 52.7932F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.addAnimation("rightArm3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
					new Keyframe(0.0F, KeyframeAnimations.degreeVec(171.2354F, -125.4959F, -116.8063F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.3333F, KeyframeAnimations.degreeVec(198.7354F, -125.4959F, -116.8063F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(0.75F, KeyframeAnimations.degreeVec(109.9854F, -125.4959F, -116.8063F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(1.0F, KeyframeAnimations.degreeVec(171.2354F, -125.4959F, -116.8063F), AnimationChannel.Interpolations.CATMULLROM)
			))
			.build();
}