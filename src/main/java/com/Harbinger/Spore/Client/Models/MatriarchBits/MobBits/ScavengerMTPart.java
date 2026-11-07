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

public class ScavengerMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart scavenger;
	private final ModelPart LowerTorso;
	private final ModelPart UpperTorso;
	private final ModelPart Arms;
	private final ModelPart Left;
	private final ModelPart LeftSeg1;
	private final ModelPart LeftArmFungus;
	private final ModelPart LeftSeg2;
	private final ModelPart LeftSeg3;
	private final ModelPart LeftTipFungus;
	private final ModelPart LeftWingTalons;
	private final ModelPart Right;
	private final ModelPart RightSeg1;
	private final ModelPart RightSeg2;
	private final ModelPart RightFungus;
	private final ModelPart RightSeg3;
	private final ModelPart RightTumors;
	private final ModelPart RightWingTalons;
	private final ModelPart Legs;
	private final ModelPart LeftLeg;
	private final ModelPart LeftLegSeg2;
	private final ModelPart LeftLegFoot;
	private final ModelPart RightLeg;
	private final ModelPart RightLegSeg2;
	private final ModelPart RightLegFoot;

	public ScavengerMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.scavenger = this.segment.getChild("scavenger");
		this.LowerTorso = this.scavenger.getChild("LowerTorso");
		this.UpperTorso = this.LowerTorso.getChild("UpperTorso");
		this.Arms = this.UpperTorso.getChild("Arms");
		this.Left = this.Arms.getChild("Left");
		this.LeftSeg1 = this.Left.getChild("LeftSeg1");
		this.LeftArmFungus = this.LeftSeg1.getChild("LeftArmFungus");
		this.LeftSeg2 = this.LeftSeg1.getChild("LeftSeg2");
		this.LeftSeg3 = this.LeftSeg2.getChild("LeftSeg3");
		this.LeftTipFungus = this.LeftSeg3.getChild("LeftTipFungus");
		this.LeftWingTalons = this.LeftSeg3.getChild("LeftWingTalons");
		this.Right = this.Arms.getChild("Right");
		this.RightSeg1 = this.Right.getChild("RightSeg1");
		this.RightSeg2 = this.RightSeg1.getChild("RightSeg2");
		this.RightFungus = this.RightSeg2.getChild("RightFungus");
		this.RightSeg3 = this.RightSeg2.getChild("RightSeg3");
		this.RightTumors = this.RightSeg3.getChild("RightTumors");
		this.RightWingTalons = this.RightSeg3.getChild("RightWingTalons");
		this.Legs = this.scavenger.getChild("Legs");
		this.LeftLeg = this.Legs.getChild("LeftLeg");
		this.LeftLegSeg2 = this.LeftLeg.getChild("LeftLegSeg2");
		this.LeftLegFoot = this.LeftLegSeg2.getChild("LeftLegFoot");
		this.RightLeg = this.Legs.getChild("RightLeg");
		this.RightLegSeg2 = this.RightLeg.getChild("RightLegSeg2");
		this.RightLegFoot = this.RightLegSeg2.getChild("RightLegFoot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition scavenger = segment.addOrReplaceChild("scavenger", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.0F, -15.0F, -1.6581F, 0.0F, 0.0F));

		PartDefinition LowerTorso = scavenger.addOrReplaceChild("LowerTorso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -11.3986F, 3.9074F, 1.2654F, 0.0F, 0.0F));

		PartDefinition UpperTorso = LowerTorso.addOrReplaceChild("UpperTorso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Arms = UpperTorso.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0F, 1.0F));

		PartDefinition Left = Arms.addOrReplaceChild("Left", CubeListBuilder.create().texOffs(0, 92).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition LeftSeg1 = Left.addOrReplaceChild("LeftSeg1", CubeListBuilder.create().texOffs(0, 64).addBox(-1.0F, -1.5F, -1.5F, 10.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(56, 42).addBox(-4.0F, 1.5F, 0.25F, 13.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, -0.1309F, 0.0F));

		PartDefinition LeftArmFungus = LeftSeg1.addOrReplaceChild("LeftArmFungus", CubeListBuilder.create(), PartPose.offsetAndRotation(1.9373F, -1.864F, 1.745F, 0.0F, 0.0F, 1.3526F));

		PartDefinition Fungus_r1 = LeftArmFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 44).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = LeftArmFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 37).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r3 = LeftArmFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 51).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = LeftArmFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 51).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition LeftSeg2 = LeftSeg1.addOrReplaceChild("LeftSeg2", CubeListBuilder.create().texOffs(96, 0).addBox(0.0F, -1.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(82, 9).mirror().addBox(-6.0F, -1.0F, 0.5F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(8.0839F, 0.0F, -0.1515F, 0.0F, 0.0F, -0.7854F));

		PartDefinition LeftSeg3 = LeftSeg2.addOrReplaceChild("LeftSeg3", CubeListBuilder.create().texOffs(20, 78).addBox(-0.75F, -0.25F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F))
		.texOffs(0, 58).mirror().addBox(-5.75F, 0.75F, 0.0F, 14.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition LeftTipFungus = LeftSeg3.addOrReplaceChild("LeftTipFungus", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Plane_r1 = LeftTipFungus.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(0, 30).addBox(0.0F, -3.5F, -3.5F, 0.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 0.5F, 0.5F, 0.7854F, 0.0F, -0.4363F));

		PartDefinition LeftWingTalons = LeftSeg3.addOrReplaceChild("LeftWingTalons", CubeListBuilder.create(), PartPose.offset(7.4161F, -2.0507F, 0.8552F));

		PartDefinition Plane_r2 = LeftWingTalons.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(99, 50).mirror().addBox(0.0F, -1.0F, -2.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0567F, 2.9968F, -1.2271F, -1.2075F, -0.0174F, -1.5814F));

		PartDefinition Plane_r3 = LeftWingTalons.addOrReplaceChild("Plane_r3", CubeListBuilder.create().texOffs(99, 50).mirror().addBox(0.0F, -1.0F, -2.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 3.3802F, -1.1384F, -2.8236F, -0.0829F, 2.0346F));

		PartDefinition Plane_r4 = LeftWingTalons.addOrReplaceChild("Plane_r4", CubeListBuilder.create().texOffs(99, 50).mirror().addBox(0.0F, -1.0F, -1.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2515F, 2.2044F, -0.3967F, -2.8235F, -0.5492F, 0.8264F));

		PartDefinition Right = Arms.addOrReplaceChild("Right", CubeListBuilder.create().texOffs(0, 92).mirror().addBox(-2.0F, -2.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition RightSeg1 = Right.addOrReplaceChild("RightSeg1", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-9.0F, -1.5F, -1.5F, 10.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(56, 42).mirror().addBox(-9.0F, 1.5F, 0.25F, 13.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition RightSeg2 = RightSeg1.addOrReplaceChild("RightSeg2", CubeListBuilder.create().texOffs(96, 0).mirror().addBox(-2.0F, -1.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(82, 9).addBox(-1.0F, -1.0F, 0.5F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0839F, 0.0F, -0.1515F, 0.0F, 0.0F, 0.7854F));

		PartDefinition RightFungus = RightSeg2.addOrReplaceChild("RightFungus", CubeListBuilder.create(), PartPose.offset(-2.9754F, 6.5594F, 1.8966F));

		PartDefinition Fungus_r5 = RightFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 51).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r6 = RightFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 37).addBox(-3.5F, -3.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition RightSeg3 = RightSeg2.addOrReplaceChild("RightSeg3", CubeListBuilder.create().texOffs(20, 78).mirror().addBox(-8.25F, -0.25F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
		.texOffs(0, 58).addBox(-8.25F, 0.75F, 0.0F, 14.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 9.0F, 0.0F, 0.0F, 0.0F, -0.6109F));

		PartDefinition RightTumors = RightSeg3.addOrReplaceChild("RightTumors", CubeListBuilder.create(), PartPose.offset(-1.0F, 2.0F, 0.0F));

		PartDefinition Tumor_r1 = RightTumors.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(0, 84).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8231F, -0.7281F, -0.4329F, 0.1805F, 0.6838F, 0.452F));

		PartDefinition Tumor_r2 = RightTumors.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(1, 86).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -1.0F, 0.0F, 0.0F, 0.2182F, -0.3491F));

		PartDefinition RightWingTalons = RightSeg3.addOrReplaceChild("RightWingTalons", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.579F, 0.8498F, 0.2383F, -2.7489F, 0.0F, 0.0F));

		PartDefinition Plane_r5 = RightWingTalons.addOrReplaceChild("Plane_r5", CubeListBuilder.create().texOffs(99, 50).addBox(0.0F, -1.0F, -2.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1063F, 0.1755F, 0.5051F, -0.553F, 0.0174F, 1.5814F));

		PartDefinition Plane_r6 = RightWingTalons.addOrReplaceChild("Plane_r6", CubeListBuilder.create().texOffs(99, 50).addBox(0.0F, -1.0F, -2.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3669F, 0.559F, 0.5938F, 3.0669F, 0.0829F, -2.0346F));

		PartDefinition Plane_r7 = RightWingTalons.addOrReplaceChild("Plane_r7", CubeListBuilder.create().texOffs(99, 50).addBox(0.0F, -1.0F, -1.5F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9114F, -0.6169F, 1.3356F, 2.9361F, 0.5492F, -0.8264F));

		PartDefinition Legs = scavenger.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftLeg = Legs.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(92, 74).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -11.0F, -3.0F, -0.9599F, 0.0F, 0.0F));

		PartDefinition LeftLegSeg2 = LeftLeg.addOrReplaceChild("LeftLegSeg2", CubeListBuilder.create().texOffs(82, 42).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition LeftLegFoot = LeftLegSeg2.addOrReplaceChild("LeftLegFoot", CubeListBuilder.create().texOffs(100, 31).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 1.0F, 5.0F));

		PartDefinition FrontTalon3_r1 = LeftLegFoot.addOrReplaceChild("FrontTalon3_r1", CubeListBuilder.create().texOffs(100, 24).addBox(0.4617F, -1.692F, -2.384F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 4.25F, -0.75F, 0.7968F, -0.268F, -0.4031F));

		PartDefinition FrontTalon2_r1 = LeftLegFoot.addOrReplaceChild("FrontTalon2_r1", CubeListBuilder.create().texOffs(100, 24).addBox(0.0F, -1.7164F, -2.2737F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.25F, -0.75F, 0.7418F, 0.0F, 0.0F));

		PartDefinition FrontTalon1_r1 = LeftLegFoot.addOrReplaceChild("FrontTalon1_r1", CubeListBuilder.create().texOffs(100, 24).addBox(-0.4617F, -1.692F, -2.384F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.25F, -0.75F, 0.7968F, 0.268F, 0.4031F));

		PartDefinition BackTalon_r1 = LeftLegFoot.addOrReplaceChild("BackTalon_r1", CubeListBuilder.create().texOffs(98, 49).addBox(0.0F, -4.9526F, -2.7891F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 2.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition FrontFoot_r1 = LeftLegFoot.addOrReplaceChild("FrontFoot_r1", CubeListBuilder.create().texOffs(96, 12).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.5F, 2.0F, 1.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition RightLeg = Legs.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(92, 74).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -11.0F, 0.0F, -0.9599F, 0.0F, 0.0F));

		PartDefinition RightLegSeg2 = RightLeg.addOrReplaceChild("RightLegSeg2", CubeListBuilder.create().texOffs(82, 42).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition RightLegFoot = RightLegSeg2.addOrReplaceChild("RightLegFoot", CubeListBuilder.create().texOffs(100, 31).addBox(-2.0F, -1.0F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 1.0F, 5.0F));

		PartDefinition FrontTalon3_r2 = RightLegFoot.addOrReplaceChild("FrontTalon3_r2", CubeListBuilder.create().texOffs(100, 24).addBox(-0.4617F, -1.692F, -2.384F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 4.25F, -0.75F, 0.7968F, 0.268F, 0.4031F));

		PartDefinition FrontTalon2_r2 = RightLegFoot.addOrReplaceChild("FrontTalon2_r2", CubeListBuilder.create().texOffs(100, 24).addBox(0.0F, -1.7164F, -2.2737F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.25F, -0.75F, 0.7418F, 0.0F, 0.0F));

		PartDefinition FrontTalon1_r2 = RightLegFoot.addOrReplaceChild("FrontTalon1_r2", CubeListBuilder.create().texOffs(100, 24).addBox(0.4617F, -1.692F, -2.384F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.25F, -0.75F, 0.7968F, -0.268F, -0.4031F));

		PartDefinition BackTalon_r2 = RightLegFoot.addOrReplaceChild("BackTalon_r2", CubeListBuilder.create().texOffs(98, 49).addBox(0.0F, -4.9526F, -2.7891F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0F, 2.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition FrontFoot_r2 = RightLegFoot.addOrReplaceChild("FrontFoot_r2", CubeListBuilder.create().texOffs(96, 12).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.5F, 2.0F, 1.0F, -0.6109F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/5);
		float val2 = Mth.cos(ageInTicks/5)/6;
		animateTentacleY(Right,val);
		animateTentacleY(Left,val);
		animateTentacleX(RightLeg,val2);
		animateTentacleX(LeftLeg,-val2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}