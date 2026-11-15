package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.ConductorBrain;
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

public class ConductorSMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel, ConductorBrain {
	private final ModelPart segment;
	private final ModelPart Head;
	private final ModelPart HeadDetailsTop;
	private final ModelPart HeadDetailsBack;
	private final ModelPart MouthDetails;
	private final ModelPart MouthTendrils;
	private final ModelPart Tendril1;
	private final ModelPart Seg2Tendril1;
	private final ModelPart Seg3Tendril1;
	private final ModelPart Tendril2;
	private final ModelPart Seg2Tendril2;
	private final ModelPart Seg3Tendril2;
	private final ModelPart Tendril3;
	private final ModelPart Seg2Tendril3;
	private final ModelPart Seg3Tendril3;
	private final ModelPart Teeth;
	private final ModelPart Foliage;
	private final ModelPart MainBrain;
	private final ModelPart CarBattery;
	private final ModelPart right_rod;
	private final ModelPart right_rod_heads;
	private final ModelPart right_tesla_coil2;

	public ConductorSMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Head = this.segment.getChild("Head");
		this.HeadDetailsTop = this.Head.getChild("HeadDetailsTop");
		this.HeadDetailsBack = this.Head.getChild("HeadDetailsBack");
		this.MouthDetails = this.Head.getChild("MouthDetails");
		this.MouthTendrils = this.MouthDetails.getChild("MouthTendrils");
		this.Tendril1 = this.MouthTendrils.getChild("Tendril1");
		this.Seg2Tendril1 = this.Tendril1.getChild("Seg2Tendril1");
		this.Seg3Tendril1 = this.Seg2Tendril1.getChild("Seg3Tendril1");
		this.Tendril2 = this.MouthTendrils.getChild("Tendril2");
		this.Seg2Tendril2 = this.Tendril2.getChild("Seg2Tendril2");
		this.Seg3Tendril2 = this.Seg2Tendril2.getChild("Seg3Tendril2");
		this.Tendril3 = this.MouthTendrils.getChild("Tendril3");
		this.Seg2Tendril3 = this.Tendril3.getChild("Seg2Tendril3");
		this.Seg3Tendril3 = this.Seg2Tendril3.getChild("Seg3Tendril3");
		this.Teeth = this.MouthDetails.getChild("Teeth");
		this.Foliage = this.Head.getChild("Foliage");
		this.MainBrain = this.segment.getChild("MainBrain");
		this.CarBattery = this.segment.getChild("CarBattery");
		this.right_rod = this.segment.getChild("right_rod");
		this.right_rod_heads = this.right_rod.getChild("right_rod_heads");
		this.right_tesla_coil2 = this.segment.getChild("right_tesla_coil2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -6.1F, -5.8F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(32, 22).addBox(-4.0F, -1.1F, -0.8F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 11).addBox(-3.0F, -7.1F, -4.8F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.5F))
		.texOffs(0, 122).addBox(-4.0F, -3.1F, -0.8F, 8.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -0.5F, 4.5F, -2.3998F, 0.0F, 0.0F));

		PartDefinition HeadDetailsTop = Head.addOrReplaceChild("HeadDetailsTop", CubeListBuilder.create().texOffs(80, 71).addBox(-4.0F, -35.6F, -2.3F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 81).addBox(1.8F, -35.4F, -2.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 82).addBox(-4.0F, -35.6F, -5.3F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(22, 46).addBox(-4.0F, -34.6F, -7.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(88, 79).addBox(-1.0F, -34.6F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 87).addBox(2.8F, -34.4F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 29).addBox(3.0F, -35.6F, -9.3F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(86, 47).addBox(3.0F, -34.6F, -5.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(48, 61).addBox(0.0F, -34.6F, -9.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(50, 46).addBox(2.0F, -35.6F, -9.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 81).addBox(-3.6F, -35.6F, -8.9F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(76, 7).addBox(-3.6F, -35.6F, -8.9F, 6.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 27.5F, 3.5F));

		PartDefinition HeadDetailsBack = Head.addOrReplaceChild("HeadDetailsBack", CubeListBuilder.create().texOffs(76, 0).addBox(-4.0F, -33.6F, -3.3F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(56, 35).addBox(-1.0F, -29.6F, -3.3F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(86, 50).addBox(3.0F, -32.6F, -3.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(86, 60).addBox(3.0F, -31.6F, -2.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 87).addBox(-1.0F, -31.6F, -2.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(86, 54).addBox(1.0F, -30.6F, -2.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 77).addBox(-1.4F, -35.6F, -1.7F, 5.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(80, 63).addBox(3.6F, -35.6F, -5.7F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 27.5F, 3.5F));

		PartDefinition MouthDetails = Head.addOrReplaceChild("MouthDetails", CubeListBuilder.create().texOffs(70, 57).addBox(-4.0F, -28.7F, -7.5F, 8.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 27.5F, 3.5F));

		PartDefinition MouthTendrils = MouthDetails.addOrReplaceChild("MouthTendrils", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5603F, -30.466F, -22.4541F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Tendril1 = MouthTendrils.addOrReplaceChild("Tendril1", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.016F, 1.9366F, -17.6428F, 0.6264F, -1.0971F, 2.5207F));

		PartDefinition Seg2Tendril1 = Tendril1.addOrReplaceChild("Seg2Tendril1", CubeListBuilder.create().texOffs(48, 81).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg3Tendril1 = Seg2Tendril1.addOrReplaceChild("Seg3Tendril1", CubeListBuilder.create().texOffs(50, 39).addBox(-0.476F, -5.4781F, -0.4211F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0816F, -4.8197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Tendril2 = MouthTendrils.addOrReplaceChild("Tendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.484F, 2.0633F, -17.7572F, -1.1898F, -0.0237F, 1.6577F));

		PartDefinition Seg2Tendril2 = Tendril2.addOrReplaceChild("Seg2Tendril2", CubeListBuilder.create().texOffs(76, 74).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6545F));

		PartDefinition Seg3Tendril2 = Seg2Tendril2.addOrReplaceChild("Seg3Tendril2", CubeListBuilder.create().texOffs(84, 74).addBox(-0.524F, -5.4781F, -0.6211F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, -4.8197F, -0.0142F, -0.0421F, -0.0113F, -0.9161F));

		PartDefinition Tendril3 = MouthTendrils.addOrReplaceChild("Tendril3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.384F, -0.2367F, -16.0572F, -1.5555F, 0.3254F, 1.6629F));

		PartDefinition Seg2Tendril3 = Tendril3.addOrReplaceChild("Seg2Tendril3", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6545F));

		PartDefinition Seg3Tendril3 = Seg2Tendril3.addOrReplaceChild("Seg3Tendril3", CubeListBuilder.create().texOffs(16, 54).addBox(-0.524F, -5.4781F, -0.6211F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, -4.8197F, -0.0142F, -0.0421F, -0.0113F, -0.9161F));

		PartDefinition Teeth = MouthDetails.addOrReplaceChild("Teeth", CubeListBuilder.create().texOffs(0, 40).addBox(-4.2F, -4.7279F, 8.0288F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.2F, -23.8721F, -17.3288F));

		PartDefinition Toothie_r1 = Teeth.addOrReplaceChild("Toothie_r1", CubeListBuilder.create().texOffs(32, 26).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2228F, -4.3897F, 10.435F, -0.4F, -1.503F, 0.2527F));

		PartDefinition Toothie_r2 = Teeth.addOrReplaceChild("Toothie_r2", CubeListBuilder.create().texOffs(86, 4).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7F, -4.1F, 9.0F, 0.1396F, 0.1745F, 0.0F));

		PartDefinition Foliage = Head.addOrReplaceChild("Foliage", CubeListBuilder.create(), PartPose.offset(-0.0993F, -0.6388F, 1.2012F));

		PartDefinition Petal_r1 = Foliage.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5007F, -5.4612F, -2.9012F, 0.1338F, -0.8214F, -0.3972F));

		PartDefinition Petal_r2 = Foliage.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9993F, -4.8612F, -1.4012F, -2.9194F, 0.7971F, -2.6243F));

		PartDefinition Petal_r3 = Foliage.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9993F, -1.8612F, -0.4012F, -0.1593F, 0.2738F, 0.0046F));

		PartDefinition Petal_r4 = Foliage.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5993F, -3.6612F, 0.4988F, -0.3443F, 0.1509F, -0.2852F));

		PartDefinition Petal_r5 = Foliage.addOrReplaceChild("Petal_r5", CubeListBuilder.create().texOffs(-7, 98).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8007F, -2.8612F, -6.2012F, 0.2666F, 0.1509F, -0.2852F));

		PartDefinition Petal_r6 = Foliage.addOrReplaceChild("Petal_r6", CubeListBuilder.create().texOffs(-7, 91).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1993F, -3.8612F, -6.2012F, 0.3054F, 0.0F, 0.2182F));

		PartDefinition MainBrain = segment.addOrReplaceChild("MainBrain", CubeListBuilder.create().texOffs(28, 39).addBox(-2.2355F, 5.3217F, -1.1114F, 5.0F, 4.0F, 6.0F, new CubeDeformation(-0.3F))
		.texOffs(32, 72).addBox(0.7645F, 5.3217F, -1.1114F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.1F))
		.texOffs(48, 74).addBox(1.2645F, 6.8217F, -0.6114F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F))
		.texOffs(16, 73).addBox(-2.1355F, 5.3217F, -1.1114F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.1F))
		.texOffs(62, 74).addBox(-2.7355F, 6.8217F, -0.6114F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.5F, 4.5F, 0.7393F, 0.0205F, -0.0203F));

		PartDefinition BrainMatter_r1 = MainBrain.addOrReplaceChild("BrainMatter_r1", CubeListBuilder.create().texOffs(122, 8).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.341F, 3.1049F, -1.0996F, -0.469F, -1.5273F, 0.3336F));

		PartDefinition BrainMatter_r2 = MainBrain.addOrReplaceChild("BrainMatter_r2", CubeListBuilder.create().texOffs(122, 8).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.959F, 5.5049F, 0.7004F, -1.4455F, 1.5606F, -1.345F));

		PartDefinition BrainMatter_r3 = MainBrain.addOrReplaceChild("BrainMatter_r3", CubeListBuilder.create().texOffs(121, 2).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.859F, 5.5049F, -2.4996F, 3.0541F, -0.0781F, -3.1374F));

		PartDefinition BrainMatter_r4 = MainBrain.addOrReplaceChild("BrainMatter_r4", CubeListBuilder.create().texOffs(121, 2).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.541F, 5.5049F, 6.0004F, -0.2185F, 0.0511F, -0.0113F));

		PartDefinition BrainClump_r1 = MainBrain.addOrReplaceChild("BrainClump_r1", CubeListBuilder.create().texOffs(31, 42).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9707F, 7.5312F, -1.1357F, 1.6102F, 0.1956F, 1.3914F));

		PartDefinition BrainClump_r2 = MainBrain.addOrReplaceChild("BrainClump_r2", CubeListBuilder.create().texOffs(31, 42).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(3.4645F, 7.6217F, 0.6886F, 1.5446F, 0.0F, 1.1781F));

		PartDefinition BrainClump_r3 = MainBrain.addOrReplaceChild("BrainClump_r3", CubeListBuilder.create().texOffs(31, 42).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-3.2355F, 6.0217F, -1.2114F, 2.2253F, 0.0F, 1.1781F));

		PartDefinition BrainClump_r4 = MainBrain.addOrReplaceChild("BrainClump_r4", CubeListBuilder.create().texOffs(32, 43).addBox(-2.5F, -1.5F, -1.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.6355F, 7.1217F, 4.6886F, 0.0172F, 0.0517F, 0.1489F));

		PartDefinition RightTopGrowth_r1 = MainBrain.addOrReplaceChild("RightTopGrowth_r1", CubeListBuilder.create().texOffs(32, 42).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.0355F, 9.0217F, 2.3886F, 0.0F, 1.2392F, -0.0873F));

		PartDefinition CarBattery = segment.addOrReplaceChild("CarBattery", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5333F, 9.4667F, 4.2333F, 2.5744F, 0.48F, 3.1416F));

		PartDefinition Petal_r7 = CarBattery.addOrReplaceChild("Petal_r7", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5667F, -14.4667F, 4.9667F, -0.5694F, 0.8928F, -0.6823F));

		PartDefinition Wire_r1 = CarBattery.addOrReplaceChild("Wire_r1", CubeListBuilder.create().texOffs(89, 108).addBox(-3.5F, -3.5F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F))
		.texOffs(97, 111).addBox(-3.5F, -3.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(97, 111).addBox(2.5F, -3.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(82, 90).addBox(-5.5F, -0.5F, -9.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F))
		.texOffs(101, 104).addBox(-4.5F, -2.5F, -2.0F, 9.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -15.5F, 3.5F, 0.2986F, -0.0651F, 0.2084F));

		PartDefinition right_rod = segment.addOrReplaceChild("right_rod", CubeListBuilder.create().texOffs(97, 45).mirror().addBox(-0.5F, -8.6667F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.25F, 0.4667F, -1.85F, 0.3076F, -0.5457F, -0.7743F));

		PartDefinition cube_r1 = right_rod.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(120, 74).mirror().addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition right_rod_heads = right_rod.addOrReplaceChild("right_rod_heads", CubeListBuilder.create().texOffs(120, 74).mirror().addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -9.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r2 = right_rod_heads.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, -1).mirror().addBox(0.0F, -3.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0465F, -3.0F, -0.0035F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r3 = right_rod_heads.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, -1).mirror().addBox(-0.5F, -4.5F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4F, -1.5F, 0.35F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = right_rod_heads.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r5 = right_rod_heads.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, -1).mirror().addBox(-0.5F, -4.0F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.5F, -1.5F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r6 = right_rod_heads.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.5F, -1.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r7 = right_rod_heads.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, -1).mirror().addBox(-0.5F, -4.0F, -1.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.5F, 1.5F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r8 = right_rod_heads.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.5F, 1.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r9 = right_rod_heads.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -4.0F, 0.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5F, -0.5F, -0.5F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r10 = right_rod_heads.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(0.0F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition cube_r11 = right_rod_heads.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -4.0F, 0.5F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5F, -0.5F, -0.5F, 0.0F, 0.0F, 0.6981F));

		PartDefinition cube_r12 = right_rod_heads.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(-1.0F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.6981F));

		PartDefinition right_tesla_coil2 = segment.addOrReplaceChild("right_tesla_coil2", CubeListBuilder.create().texOffs(112, 58).mirror().addBox(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(45, 104).mirror().addBox(-2.0F, -4.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(45, 104).mirror().addBox(-2.0F, -5.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(45, 104).mirror().addBox(-2.0F, -6.0F, -2.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(116, 38).mirror().addBox(-1.5F, -7.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.75F, 4.0F, 0.0F, 0.0F, 0.0F, -1.8762F));

		PartDefinition cube_r13 = right_tesla_coil2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(105, 41).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float v1 = Mth.sin(ageInTicks/4)/7;
		float v2 = Mth.sin(ageInTicks/8)/8;
		float v3 = Mth.cos(ageInTicks/6)/6;
		this.animateTentacleZ(Seg2Tendril1,v1);
		this.animateTentacleZ(Seg2Tendril2,v2);
		this.animateTentacleZ(Seg2Tendril3,v3);
		this.animateTentacleZ(Seg3Tendril1,v1);
		this.animateTentacleZ(Seg3Tendril2,v2);
		this.animateTentacleZ(Seg3Tendril3,v3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart getBrain() {
		return MainBrain;
	}
}