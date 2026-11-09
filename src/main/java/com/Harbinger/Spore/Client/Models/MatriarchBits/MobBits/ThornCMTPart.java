package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class ThornCMTPart<T extends LivingEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart LowerTorso;
	private final ModelPart LowerTorsoFungus;
	private final ModelPart LowerTorsoThorn;
	private final ModelPart Thorn11;
	private final ModelPart Thorn12;
	private final ModelPart Thorn13;
	private final ModelPart Thorn14;
	private final ModelPart Thorn15;
	private final ModelPart Thorn16;
	private final ModelPart Thorn19;
	private final ModelPart Thorn20;
	private final ModelPart UpperTorso;
	private final ModelPart Head;
	private final ModelPart Jaw;
	private final ModelPart HeadFlower;
	private final ModelPart ThornBloom;
	private final ModelPart centerpetal;
	private final ModelPart Arms;
	private final ModelPart LeftArmJoint;
	private final ModelPart LeftArm;
	private final ModelPart ArmFungus;
	private final ModelPart LeftArmSeg2;
	private final ModelPart LeftArmThorns;
	private final ModelPart Thorn22;
	private final ModelPart Thorn23;
	private final ModelPart Thorn24;
	private final ModelPart Thorn25;
	private final ModelPart Thorn26;
	private final ModelPart Thorn27;
	private final ModelPart Thorn28;
	private final ModelPart Thorn29;
	private final ModelPart RightArmJoint;
	private final ModelPart RightArm;
	private final ModelPart RightArmThornsSeg1;
	private final ModelPart Thorn31;
	private final ModelPart Thorn32;
	private final ModelPart Thorn33;
	private final ModelPart Thorn34;
	private final ModelPart RightArmSeg2;
	private final ModelPart RightArmThornsSeg2;
	private final ModelPart Thorn36;
	private final ModelPart Thorn38;
	private final ModelPart UpperTorsoThorn;
	private final ModelPart Thorn1;
	private final ModelPart Thorn3;
	private final ModelPart Thorn4;
	private final ModelPart Thorn6;
	private final ModelPart Thorn7;
	private final ModelPart Thorn8;
	private final ModelPart Thorn9;
	private final ModelPart Thorn10;

	public ThornCMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LowerTorso = this.segment.getChild("LowerTorso");
		this.LowerTorsoFungus = this.LowerTorso.getChild("LowerTorsoFungus");
		this.LowerTorsoThorn = this.LowerTorso.getChild("LowerTorsoThorn");
		this.Thorn11 = this.LowerTorsoThorn.getChild("Thorn11");
		this.Thorn12 = this.LowerTorsoThorn.getChild("Thorn12");
		this.Thorn13 = this.LowerTorsoThorn.getChild("Thorn13");
		this.Thorn14 = this.LowerTorsoThorn.getChild("Thorn14");
		this.Thorn15 = this.LowerTorsoThorn.getChild("Thorn15");
		this.Thorn16 = this.LowerTorsoThorn.getChild("Thorn16");
		this.Thorn19 = this.LowerTorsoThorn.getChild("Thorn19");
		this.Thorn20 = this.LowerTorsoThorn.getChild("Thorn20");
		this.UpperTorso = this.LowerTorso.getChild("UpperTorso");
		this.Head = this.UpperTorso.getChild("Head");
		this.Jaw = this.Head.getChild("Jaw");
		this.HeadFlower = this.Head.getChild("HeadFlower");
		this.ThornBloom = this.HeadFlower.getChild("ThornBloom");
		this.centerpetal = this.HeadFlower.getChild("centerpetal");
		this.Arms = this.UpperTorso.getChild("Arms");
		this.LeftArmJoint = this.Arms.getChild("LeftArmJoint");
		this.LeftArm = this.LeftArmJoint.getChild("LeftArm");
		this.ArmFungus = this.LeftArm.getChild("ArmFungus");
		this.LeftArmSeg2 = this.LeftArm.getChild("LeftArmSeg2");
		this.LeftArmThorns = this.LeftArmSeg2.getChild("LeftArmThorns");
		this.Thorn22 = this.LeftArmThorns.getChild("Thorn22");
		this.Thorn23 = this.LeftArmThorns.getChild("Thorn23");
		this.Thorn24 = this.LeftArmThorns.getChild("Thorn24");
		this.Thorn25 = this.LeftArmThorns.getChild("Thorn25");
		this.Thorn26 = this.LeftArmThorns.getChild("Thorn26");
		this.Thorn27 = this.LeftArmThorns.getChild("Thorn27");
		this.Thorn28 = this.LeftArmThorns.getChild("Thorn28");
		this.Thorn29 = this.LeftArmThorns.getChild("Thorn29");
		this.RightArmJoint = this.Arms.getChild("RightArmJoint");
		this.RightArm = this.RightArmJoint.getChild("RightArm");
		this.RightArmThornsSeg1 = this.RightArm.getChild("RightArmThornsSeg1");
		this.Thorn31 = this.RightArmThornsSeg1.getChild("Thorn31");
		this.Thorn32 = this.RightArmThornsSeg1.getChild("Thorn32");
		this.Thorn33 = this.RightArmThornsSeg1.getChild("Thorn33");
		this.Thorn34 = this.RightArmThornsSeg1.getChild("Thorn34");
		this.RightArmSeg2 = this.RightArm.getChild("RightArmSeg2");
		this.RightArmThornsSeg2 = this.RightArmSeg2.getChild("RightArmThornsSeg2");
		this.Thorn36 = this.RightArmThornsSeg2.getChild("Thorn36");
		this.Thorn38 = this.RightArmThornsSeg2.getChild("Thorn38");
		this.UpperTorsoThorn = this.UpperTorso.getChild("UpperTorsoThorn");
		this.Thorn1 = this.UpperTorsoThorn.getChild("Thorn1");
		this.Thorn3 = this.UpperTorsoThorn.getChild("Thorn3");
		this.Thorn4 = this.UpperTorsoThorn.getChild("Thorn4");
		this.Thorn6 = this.UpperTorsoThorn.getChild("Thorn6");
		this.Thorn7 = this.UpperTorsoThorn.getChild("Thorn7");
		this.Thorn8 = this.UpperTorsoThorn.getChild("Thorn8");
		this.Thorn9 = this.UpperTorsoThorn.getChild("Thorn9");
		this.Thorn10 = this.UpperTorsoThorn.getChild("Thorn10");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LowerTorso = segment.addOrReplaceChild("LowerTorso", CubeListBuilder.create().texOffs(24, 21).addBox(-4.5F, -6.0F, -3.0F, 9.0F, 7.0F, 6.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 6.0F, 5.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cactus_r1 = LowerTorso.addOrReplaceChild("cactus_r1", CubeListBuilder.create().texOffs(30, 122).addBox(-1.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cactus_r2 = LowerTorso.addOrReplaceChild("cactus_r2", CubeListBuilder.create().texOffs(17, 124).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -1.0F, -3.0F, -3.1416F, 0.4363F, -2.3998F));

		PartDefinition cactus_r3 = LowerTorso.addOrReplaceChild("cactus_r3", CubeListBuilder.create().texOffs(17, 124).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.7418F));

		PartDefinition cactus_r4 = LowerTorso.addOrReplaceChild("cactus_r4", CubeListBuilder.create().texOffs(4, 76).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -2.0F, 3.0F, 0.9584F, -0.4798F, 2.3566F));

		PartDefinition LowerTorsoFungus = LowerTorso.addOrReplaceChild("LowerTorsoFungus", CubeListBuilder.create(), PartPose.offset(-0.0593F, -2.8392F, -0.3475F));

		PartDefinition Fungus_r1 = LowerTorsoFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(0, 34).addBox(-1.5F, 2.0F, -0.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4407F, -1.2108F, -0.1025F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r2 = LowerTorsoFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(0, 34).addBox(-4.25F, -1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, 1.7892F, 1.8975F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition LowerTorsoThorn = LowerTorso.addOrReplaceChild("LowerTorsoThorn", CubeListBuilder.create(), PartPose.offset(-1.0F, -2.5F, 0.25F));

		PartDefinition Thorn11 = LowerTorsoThorn.addOrReplaceChild("Thorn11", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6071F, -0.8797F, 1.4668F, 1.0666F, -1.2305F, 0.1897F));

		PartDefinition Plane2_r1 = Thorn11.addOrReplaceChild("Plane2_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane1_r1 = Thorn11.addOrReplaceChild("Plane1_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn12 = LowerTorsoThorn.addOrReplaceChild("Thorn12", CubeListBuilder.create().texOffs(14, 80).addBox(1.8539F, -1.8513F, -1.5443F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3014F, 0.0312F, 3.9695F, 1.4354F, 0.3093F, 0.5109F));

		PartDefinition cactus_r5 = Thorn12.addOrReplaceChild("cactus_r5", CubeListBuilder.create().texOffs(0, 81).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3014F, 4.4688F, -1.2195F, -0.1585F, 0.0735F, 0.4305F));

		PartDefinition Plane_r1 = Thorn12.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8539F, 3.1487F, -0.5443F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r2 = Thorn12.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8539F, 3.1487F, -0.5443F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn13 = LowerTorsoThorn.addOrReplaceChild("Thorn13", CubeListBuilder.create().texOffs(0, 0).addBox(3.5211F, 0.8415F, -1.5991F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3412F, 1.4722F, -1.1213F, 2.2943F, -0.2944F, -0.6424F));

		PartDefinition Plane_r3 = Thorn13.addOrReplaceChild("Plane_r3", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5211F, 5.8415F, -0.5991F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r4 = Thorn13.addOrReplaceChild("Plane_r4", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5211F, 5.8415F, -0.5991F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn14 = LowerTorsoThorn.addOrReplaceChild("Thorn14", CubeListBuilder.create().texOffs(0, 0).addBox(-1.1317F, -1.2719F, -1.5148F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3458F, -0.0357F, 0.1999F, 1.2373F, 0.8328F, 0.0336F));

		PartDefinition Plane_r5 = Thorn14.addOrReplaceChild("Plane_r5", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1317F, 3.7281F, -0.5148F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r6 = Thorn14.addOrReplaceChild("Plane_r6", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1317F, 3.7281F, -0.5148F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn15 = LowerTorsoThorn.addOrReplaceChild("Thorn15", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -1.5F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6753F, -0.2839F, 0.4653F, 2.2655F, -0.4687F, 1.0727F));

		PartDefinition Plane_r7 = Thorn15.addOrReplaceChild("Plane_r7", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 5.0F, -0.5F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r8 = Thorn15.addOrReplaceChild("Plane_r8", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 5.0F, -0.5F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn16 = LowerTorsoThorn.addOrReplaceChild("Thorn16", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7393F, -1.2808F, -1.1729F, -1.2778F, -0.8709F, 0.1479F));

		PartDefinition Plane3_r1 = Thorn16.addOrReplaceChild("Plane3_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r2 = Thorn16.addOrReplaceChild("Plane2_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn19 = LowerTorsoThorn.addOrReplaceChild("Thorn19", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.672F, 0.1314F, -1.7477F, -1.4177F, 0.6664F, -0.106F));

		PartDefinition Plane6_r1 = Thorn19.addOrReplaceChild("Plane6_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane5_r1 = Thorn19.addOrReplaceChild("Plane5_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn20 = LowerTorsoThorn.addOrReplaceChild("Thorn20", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1109F, -2.5608F, -1.6989F, -2.4645F, 0.2022F, -1.0011F));

		PartDefinition Plane7_r1 = Thorn20.addOrReplaceChild("Plane7_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane6_r2 = Thorn20.addOrReplaceChild("Plane6_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition UpperTorso = LowerTorso.addOrReplaceChild("UpperTorso", CubeListBuilder.create().texOffs(0, 14).addBox(-4.5F, -6.0F, -3.0F, 9.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cactus_r6 = UpperTorso.addOrReplaceChild("cactus_r6", CubeListBuilder.create().texOffs(4, 76).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.0F, 2.0F, 0.9584F, -0.4798F, 2.3566F));

		PartDefinition cactus_r7 = UpperTorso.addOrReplaceChild("cactus_r7", CubeListBuilder.create().texOffs(4, 76).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.0F, 2.0F, 2.4871F, 0.0F, 0.0F));

		PartDefinition cactus_r8 = UpperTorso.addOrReplaceChild("cactus_r8", CubeListBuilder.create().texOffs(0, 81).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.0F, 3.0F, -0.0873F, 0.0F, -0.5236F));

		PartDefinition cactus_r9 = UpperTorso.addOrReplaceChild("cactus_r9", CubeListBuilder.create().texOffs(1, 18).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Head = UpperTorso.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(54, 29).addBox(-4.0F, -2.0F, 2.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(4, 76).addBox(1.0F, -5.0F, -5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, -12.0F, -0.583F, -0.8134F, -0.8338F));

		PartDefinition cactus_r10 = Head.addOrReplaceChild("cactus_r10", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6253F, -2.6213F, 3.9556F, 0.0F, 0.7418F, 1.3526F));

		PartDefinition cactus_r11 = Head.addOrReplaceChild("cactus_r11", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3747F, -2.6213F, 1.9556F, 0.0F, 0.0F, 1.3526F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(24, 0).addBox(-4.0F, -1.0F, -6.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(62, 13).addBox(-4.5F, -2.5F, -6.25F, 9.0F, 2.0F, 1.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cactus_r12 = Jaw.addOrReplaceChild("cactus_r12", CubeListBuilder.create().texOffs(4, 76).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 1.0F, -5.0F, 0.6109F, 0.0F, -0.6545F));

		PartDefinition Teeth_r1 = Jaw.addOrReplaceChild("Teeth_r1", CubeListBuilder.create().texOffs(63, 40).addBox(-0.75F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(3.75F, -1.5F, -3.25F, 0.0F, 0.1309F, 0.0F));

		PartDefinition Teeth_r2 = Jaw.addOrReplaceChild("Teeth_r2", CubeListBuilder.create().texOffs(63, 40).mirror().addBox(-0.5F, -1.0F, -3.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.5F)).mirror(false), PartPose.offsetAndRotation(-3.75F, -1.5F, -3.25F, 0.0F, 3.0107F, 0.0F));

		PartDefinition HeadFlower = Head.addOrReplaceChild("HeadFlower", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8724F, -7.4775F, -3.5681F, 0.7253F, 0.5149F, -0.4026F));

		PartDefinition Petal_r1 = HeadFlower.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(-7, 66).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0874F, -0.0517F, -1.1782F, -0.0306F, 0.1719F, -0.6135F));

		PartDefinition Petal_r2 = HeadFlower.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(-7, 66).addBox(-4.0F, 1.0F, -4.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6028F, -0.2198F, 0.3625F, -0.2186F, -0.1937F, 0.6378F));

		PartDefinition Petal_r3 = HeadFlower.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(-7, 66).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2423F, 0.6358F, -3.5922F, -0.6545F, 0.0F, 0.0F));

		PartDefinition Petal_r4 = HeadFlower.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(-7, 66).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2423F, -0.3642F, 3.4078F, 0.7152F, -0.2815F, -0.1201F));

		PartDefinition ThornBloom = HeadFlower.addOrReplaceChild("ThornBloom", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition centerpetal = HeadFlower.addOrReplaceChild("centerpetal", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.2423F, -0.3642F, -0.5922F, -0.3766F, -0.0829F, -0.3843F));

		PartDefinition petal_r5 = centerpetal.addOrReplaceChild("petal_r5", CubeListBuilder.create().texOffs(34, 67).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0546F, -0.4054F, 1.8973F));

		PartDefinition petal_r6 = centerpetal.addOrReplaceChild("petal_r6", CubeListBuilder.create().texOffs(34, 67).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.681F, -0.3566F, 1.7959F));

		PartDefinition Arms = UpperTorso.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(4.5F, -4.0F, 0.0F));

		PartDefinition LeftArmJoint = Arms.addOrReplaceChild("LeftArmJoint", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, 0.0F));

		PartDefinition LeftArm = LeftArmJoint.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(0, 55).addBox(0.0F, -1.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.0472F, 0.0F, -0.0873F));

		PartDefinition ArmFungus = LeftArm.addOrReplaceChild("ArmFungus", CubeListBuilder.create(), PartPose.offset(1.4407F, 2.6608F, -0.3475F));

		PartDefinition Fungus_r3 = ArmFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(0, 41).addBox(-3.5F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -2.2108F, 2.8975F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r4 = ArmFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(0, 41).addBox(-1.5F, 0.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, -2.2108F, -3.1025F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r5 = ArmFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(0, 34).addBox(-2.25F, -2.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, 1.7892F, 2.8975F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r6 = ArmFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(0, 27).addBox(-3.5F, -1.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 0.7892F, -3.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition LeftArmSeg2 = LeftArm.addOrReplaceChild("LeftArmSeg2", CubeListBuilder.create().texOffs(35, 48).addBox(-0.5F, -1.5F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, 0.0F));

		PartDefinition cactus_r13 = LeftArmSeg2.addOrReplaceChild("cactus_r13", CubeListBuilder.create().texOffs(0, 81).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.5F, 1.0F, 0.0872F, -0.0038F, 2.6615F));

		PartDefinition cactus_r14 = LeftArmSeg2.addOrReplaceChild("cactus_r14", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1253F, 4.8787F, -1.0444F, -0.1844F, 0.0593F, 1.9733F));

		PartDefinition cactus_r15 = LeftArmSeg2.addOrReplaceChild("cactus_r15", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8747F, 4.8787F, -2.0444F, -2.4871F, -1.2654F, -1.789F));

		PartDefinition cactus_r16 = LeftArmSeg2.addOrReplaceChild("cactus_r16", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8747F, 4.8787F, 1.9556F, -3.1416F, -1.2654F, -1.789F));

		PartDefinition LeftArmThorns = LeftArmSeg2.addOrReplaceChild("LeftArmThorns", CubeListBuilder.create(), PartPose.offset(1.0F, 2.0F, 0.25F));

		PartDefinition Thorn22 = LeftArmThorns.addOrReplaceChild("Thorn22", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7197F, 0.1008F, 0.2932F, 1.4354F, 0.3093F, 0.5109F));

		PartDefinition Plane3_r2 = Thorn22.addOrReplaceChild("Plane3_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r3 = Thorn22.addOrReplaceChild("Plane2_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn23 = LeftArmThorns.addOrReplaceChild("Thorn23", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0811F, -1.7945F, 1.0466F, 2.2943F, -0.2944F, -0.6424F));

		PartDefinition Plane4_r1 = Thorn23.addOrReplaceChild("Plane4_r1", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane3_r3 = Thorn23.addOrReplaceChild("Plane3_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn24 = LeftArmThorns.addOrReplaceChild("Thorn24", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.492F, 2.3772F, 0.383F, 1.2373F, 0.8328F, 0.0336F));

		PartDefinition Plane5_r2 = Thorn24.addOrReplaceChild("Plane5_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane4_r2 = Thorn24.addOrReplaceChild("Plane4_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn25 = LeftArmThorns.addOrReplaceChild("Thorn25", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6193F, -0.7673F, 1.3567F, 2.7891F, -0.4687F, 1.0727F));

		PartDefinition Plane6_r3 = Thorn25.addOrReplaceChild("Plane6_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane5_r3 = Thorn25.addOrReplaceChild("Plane5_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn26 = LeftArmThorns.addOrReplaceChild("Thorn26", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4807F, 1.9195F, -0.5216F, -1.1332F, -1.1162F, -0.0232F));

		PartDefinition Plane3_r4 = Thorn26.addOrReplaceChild("Plane3_r4", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r4 = Thorn26.addOrReplaceChild("Plane2_r4", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn27 = LeftArmThorns.addOrReplaceChild("Thorn27", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6908F, -0.7883F, -1.3589F, -1.7622F, -0.414F, -0.5551F));

		PartDefinition Plane4_r3 = Thorn27.addOrReplaceChild("Plane4_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane3_r5 = Thorn27.addOrReplaceChild("Plane3_r5", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn28 = LeftArmThorns.addOrReplaceChild("Thorn28", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0512F, -1.8476F, -1.1524F, -2.2278F, -0.678F, 0.6907F));

		PartDefinition Plane5_r4 = Thorn28.addOrReplaceChild("Plane5_r4", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane4_r4 = Thorn28.addOrReplaceChild("Plane4_r4", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn29 = LeftArmThorns.addOrReplaceChild("Thorn29", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2522F, 1.395F, -1.8088F, -1.4177F, 0.6664F, -0.106F));

		PartDefinition Plane6_r4 = Thorn29.addOrReplaceChild("Plane6_r4", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane5_r5 = Thorn29.addOrReplaceChild("Plane5_r5", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition RightArmJoint = Arms.addOrReplaceChild("RightArmJoint", CubeListBuilder.create(), PartPose.offset(-9.0F, -0.5F, 0.0F));

		PartDefinition RightArm = RightArmJoint.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 98).addBox(-4.0F, -1.5F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.9163F, 0.0F, 0.0873F));

		PartDefinition cactus_r17 = RightArm.addOrReplaceChild("cactus_r17", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1253F, 1.8787F, -2.0444F, -0.8467F, 0.1574F, -2.4192F));

		PartDefinition cactus_r18 = RightArm.addOrReplaceChild("cactus_r18", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1253F, 5.8787F, -3.0444F, -1.8067F, 0.1574F, -2.4192F));

		PartDefinition cactus_r19 = RightArm.addOrReplaceChild("cactus_r19", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1253F, 5.8787F, 1.9556F, -2.7666F, 0.1574F, -2.4192F));

		PartDefinition cactus_r20 = RightArm.addOrReplaceChild("cactus_r20", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1253F, 1.8787F, 0.9556F, 0.7241F, 0.1574F, -2.4192F));

		PartDefinition cactus_r21 = RightArm.addOrReplaceChild("cactus_r21", CubeListBuilder.create().texOffs(0, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1253F, 5.8787F, -1.0444F, 0.1132F, 0.1574F, -2.4192F));

		PartDefinition RightArmThornsSeg1 = RightArm.addOrReplaceChild("RightArmThornsSeg1", CubeListBuilder.create(), PartPose.offset(-3.0F, 0.0F, 0.25F));

		PartDefinition Thorn31 = RightArmThornsSeg1.addOrReplaceChild("Thorn31", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1207F, 2.3403F, 0.598F, 1.3705F, -0.3619F, -0.3029F));

		PartDefinition Plane2_r5 = Thorn31.addOrReplaceChild("Plane2_r5", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane1_r2 = Thorn31.addOrReplaceChild("Plane1_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn32 = RightArmThornsSeg1.addOrReplaceChild("Thorn32", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7197F, 0.1008F, -0.7932F, -1.4354F, -0.3093F, 0.5109F));

		PartDefinition Plane3_r6 = Thorn32.addOrReplaceChild("Plane3_r6", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Plane2_r6 = Thorn32.addOrReplaceChild("Plane2_r6", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Thorn33 = RightArmThornsSeg1.addOrReplaceChild("Thorn33", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0628F, 1.2614F, -0.3512F, -2.8119F, -0.7063F, -1.1651F));

		PartDefinition Plane4_r5 = Thorn33.addOrReplaceChild("Plane4_r5", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane3_r7 = Thorn33.addOrReplaceChild("Plane3_r7", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn34 = RightArmThornsSeg1.addOrReplaceChild("Thorn34", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1712F, -0.1349F, -0.003F, 2.864F, 1.1858F, -0.3065F));

		PartDefinition Plane5_r6 = Thorn34.addOrReplaceChild("Plane5_r6", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane4_r6 = Thorn34.addOrReplaceChild("Plane4_r6", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition RightArmSeg2 = RightArm.addOrReplaceChild("RightArmSeg2", CubeListBuilder.create().texOffs(0, 118).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 4.5F, 0.0F));

		PartDefinition RightArmThornsSeg2 = RightArmSeg2.addOrReplaceChild("RightArmThornsSeg2", CubeListBuilder.create(), PartPose.offset(1.0F, 1.5F, 0.0F));

		PartDefinition Thorn36 = RightArmThornsSeg2.addOrReplaceChild("Thorn36", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7197F, 0.1008F, -0.7932F, -1.4354F, 0.3093F, -0.5109F));

		PartDefinition Plane3_r8 = Thorn36.addOrReplaceChild("Plane3_r8", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r7 = Thorn36.addOrReplaceChild("Plane2_r7", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn38 = RightArmThornsSeg2.addOrReplaceChild("Thorn38", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6944F, 2.0381F, -0.0666F, 0.9441F, -1.1858F, 0.3065F));

		PartDefinition Plane5_r7 = Thorn38.addOrReplaceChild("Plane5_r7", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Plane4_r7 = Thorn38.addOrReplaceChild("Plane4_r7", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition UpperTorsoThorn = UpperTorso.addOrReplaceChild("UpperTorsoThorn", CubeListBuilder.create(), PartPose.offset(1.0F, -3.5F, 0.0F));

		PartDefinition Thorn1 = UpperTorsoThorn.addOrReplaceChild("Thorn1", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7393F, 1.2808F, -1.1729F, 1.3149F, -0.7448F, -0.1992F));

		PartDefinition Plane2_r8 = Thorn1.addOrReplaceChild("Plane2_r8", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane1_r3 = Thorn1.addOrReplaceChild("Plane1_r3", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn3 = UpperTorsoThorn.addOrReplaceChild("Thorn3", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6518F, 2.1942F, -1.7638F, 2.2943F, -0.2944F, -0.6424F));

		PartDefinition Plane4_r8 = Thorn3.addOrReplaceChild("Plane4_r8", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane3_r9 = Thorn3.addOrReplaceChild("Plane3_r9", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn4 = UpperTorsoThorn.addOrReplaceChild("Thorn4", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.001F, 0.0809F, -1.6795F, 1.2373F, 0.8328F, 0.0336F));

		PartDefinition Plane5_r8 = Thorn4.addOrReplaceChild("Plane5_r8", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane4_r9 = Thorn4.addOrReplaceChild("Plane4_r9", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn6 = UpperTorsoThorn.addOrReplaceChild("Thorn6", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7393F, 1.2808F, 1.1729F, -1.2778F, -0.8709F, 0.1479F));

		PartDefinition Plane3_r10 = Thorn6.addOrReplaceChild("Plane3_r10", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r9 = Thorn6.addOrReplaceChild("Plane2_r9", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn7 = UpperTorsoThorn.addOrReplaceChild("Thorn7", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1861F, 1.3099F, 2.0684F, 1.4858F, -0.0947F, 2.5939F));

		PartDefinition Plane_r9 = Thorn7.addOrReplaceChild("Plane_r9", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r10 = Thorn7.addOrReplaceChild("Plane_r10", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn8 = UpperTorsoThorn.addOrReplaceChild("Thorn8", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2471F, 1.9977F, 1.6394F, 1.4343F, -0.2868F, 0.4492F));

		PartDefinition Plane_r11 = Thorn8.addOrReplaceChild("Plane_r11", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r12 = Thorn8.addOrReplaceChild("Plane_r12", CubeListBuilder.create().texOffs(0, 12).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn9 = UpperTorsoThorn.addOrReplaceChild("Thorn9", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.672F, -0.1314F, 1.7477F, -1.4177F, 0.6664F, -0.106F));

		PartDefinition Plane6_r5 = Thorn9.addOrReplaceChild("Plane6_r5", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane5_r9 = Thorn9.addOrReplaceChild("Plane5_r9", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn10 = UpperTorsoThorn.addOrReplaceChild("Thorn10", CubeListBuilder.create().texOffs(0, 27).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1109F, 2.5608F, 1.6989F, -2.6074F, 0.4797F, -1.4189F));

		PartDefinition Plane7_r2 = Thorn10.addOrReplaceChild("Plane7_r2", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.0F, -0.7854F, -3.1416F));

		PartDefinition Plane6_r6 = Thorn10.addOrReplaceChild("Plane6_r6", CubeListBuilder.create().texOffs(0, 31).addBox(0.0F, -3.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	private void animateSpike(T entity,ModelPart part,float value){
		part.yScale =entity.hurtTime > 0 ? 2 : 1+value;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/8)/8;
		float val2 = Mth.cos(ageInTicks/7)/8;
		float val3 = -Mth.sin(ageInTicks/7)/7;
		animateSpike(entity,Thorn1,val2);
		animateSpike(entity,Thorn4,val3);
		animateSpike(entity,Thorn6,val1);
		animateSpike(entity,Thorn7,val2);
		animateSpike(entity,Thorn9,val3);
		animateSpike(entity,Thorn10,val1);
		animateSpike(entity,Thorn11,val2);
		animateSpike(entity,Thorn12,val3);
		animateSpike(entity,Thorn13,val1);
		animateSpike(entity,Thorn14,val2);
		animateSpike(entity,Thorn15,val3);
		animateSpike(entity,Thorn16,val1);
		animateSpike(entity,Thorn19,val2);
		animateSpike(entity,Thorn20,val3);
		animateSpike(entity,Thorn23,val1);
		animateSpike(entity,Thorn24,val2);
		animateSpike(entity,Thorn25,val3);
		animateSpike(entity,Thorn26,val1);
		animateSpike(entity,Thorn27,val2);
		animateSpike(entity,Thorn28,val3);
		animateSpike(entity,Thorn29,val1);
		animateSpike(entity,Thorn31,val2);
		animateSpike(entity,Thorn32,val3);
		animateSpike(entity,Thorn33,val1);
		animateSpike(entity,Thorn34,val2);
		animateSpike(entity,Thorn36,val3);
		animateSpike(entity,Thorn38,val1);
		animateSpike(entity,Thorn8,val1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}