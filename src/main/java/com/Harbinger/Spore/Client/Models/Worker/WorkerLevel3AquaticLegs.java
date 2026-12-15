package com.Harbinger.Spore.Client.Models.Worker;

import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;


public class WorkerLevel3AquaticLegs<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_aquatic_legs;
	private final ModelPart right_legs;
	private final ModelPart right_front_leg_joint;
	private final ModelPart right_front_leg_1;
	private final ModelPart right_front_leg_2;
	private final ModelPart right_front_leg_3;
	private final ModelPart right_front_leg_4;
	private final ModelPart right_front_leg_5;
	private final ModelPart right_front_claws;
	private final ModelPart claw3;
	private final ModelPart claw4;
	private final ModelPart right_middle_leg_joint;
	private final ModelPart right_middle_leg_1;
	private final ModelPart right_middle_leg_2;
	private final ModelPart right_middle_leg_3;
	private final ModelPart right_middle_leg_4;
	private final ModelPart right_middle_leg_5;
	private final ModelPart right_middle_claws;
	private final ModelPart claw5;
	private final ModelPart claw6;
	private final ModelPart right_back_leg_joint;
	private final ModelPart right_back_leg_1;
	private final ModelPart right_back_leg_2;
	private final ModelPart right_back_leg_3;
	private final ModelPart right_back_leg_4;
	private final ModelPart right_back_leg_5;
	private final ModelPart right_back_claws;
	private final ModelPart claw9;
	private final ModelPart claw10;
	private final ModelPart left_legs;
	private final ModelPart left_front_leg_joint;
	private final ModelPart left_front_leg_1;
	private final ModelPart left_front_leg_2;
	private final ModelPart left_front_leg_3;
	private final ModelPart left_front_leg_4;
	private final ModelPart left_front_leg_5;
	private final ModelPart left_front_claws;
	private final ModelPart claw;
	private final ModelPart claw2;
	private final ModelPart left_middle_leg_joint;
	private final ModelPart left_middle_leg_1;
	private final ModelPart left_middle_leg_2;
	private final ModelPart left_middle_leg_3;
	private final ModelPart left_middle_leg_4;
	private final ModelPart left_middle_leg_5;
	private final ModelPart left_middle_claws;
	private final ModelPart claw7;
	private final ModelPart claw8;
	private final ModelPart left_back_leg_joint;
	private final ModelPart left_back_leg_1;
	private final ModelPart left_back_leg_2;
	private final ModelPart left_back_leg_3;
	private final ModelPart left_back_leg_4;
	private final ModelPart left_back_leg_5;
	private final ModelPart left_back_claws;
	private final ModelPart claw11;
	private final ModelPart claw12;

	public WorkerLevel3AquaticLegs() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_aquatic_legs = root.getChild("lvl3_worker_aquatic_legs");
		this.right_legs = this.lvl3_worker_aquatic_legs.getChild("right_legs");
		this.right_front_leg_joint = this.right_legs.getChild("right_front_leg_joint");
		this.right_front_leg_1 = this.right_front_leg_joint.getChild("right_front_leg_1");
		this.right_front_leg_2 = this.right_front_leg_1.getChild("right_front_leg_2");
		this.right_front_leg_3 = this.right_front_leg_2.getChild("right_front_leg_3");
		this.right_front_leg_4 = this.right_front_leg_3.getChild("right_front_leg_4");
		this.right_front_leg_5 = this.right_front_leg_4.getChild("right_front_leg_5");
		this.right_front_claws = this.right_front_leg_5.getChild("right_front_claws");
		this.claw3 = this.right_front_claws.getChild("claw3");
		this.claw4 = this.right_front_claws.getChild("claw4");
		this.right_middle_leg_joint = this.right_legs.getChild("right_middle_leg_joint");
		this.right_middle_leg_1 = this.right_middle_leg_joint.getChild("right_middle_leg_1");
		this.right_middle_leg_2 = this.right_middle_leg_1.getChild("right_middle_leg_2");
		this.right_middle_leg_3 = this.right_middle_leg_2.getChild("right_middle_leg_3");
		this.right_middle_leg_4 = this.right_middle_leg_3.getChild("right_middle_leg_4");
		this.right_middle_leg_5 = this.right_middle_leg_4.getChild("right_middle_leg_5");
		this.right_middle_claws = this.right_middle_leg_5.getChild("right_middle_claws");
		this.claw5 = this.right_middle_claws.getChild("claw5");
		this.claw6 = this.right_middle_claws.getChild("claw6");
		this.right_back_leg_joint = this.right_legs.getChild("right_back_leg_joint");
		this.right_back_leg_1 = this.right_back_leg_joint.getChild("right_back_leg_1");
		this.right_back_leg_2 = this.right_back_leg_1.getChild("right_back_leg_2");
		this.right_back_leg_3 = this.right_back_leg_2.getChild("right_back_leg_3");
		this.right_back_leg_4 = this.right_back_leg_3.getChild("right_back_leg_4");
		this.right_back_leg_5 = this.right_back_leg_4.getChild("right_back_leg_5");
		this.right_back_claws = this.right_back_leg_5.getChild("right_back_claws");
		this.claw9 = this.right_back_claws.getChild("claw9");
		this.claw10 = this.right_back_claws.getChild("claw10");
		this.left_legs = this.lvl3_worker_aquatic_legs.getChild("left_legs");
		this.left_front_leg_joint = this.left_legs.getChild("left_front_leg_joint");
		this.left_front_leg_1 = this.left_front_leg_joint.getChild("left_front_leg_1");
		this.left_front_leg_2 = this.left_front_leg_1.getChild("left_front_leg_2");
		this.left_front_leg_3 = this.left_front_leg_2.getChild("left_front_leg_3");
		this.left_front_leg_4 = this.left_front_leg_3.getChild("left_front_leg_4");
		this.left_front_leg_5 = this.left_front_leg_4.getChild("left_front_leg_5");
		this.left_front_claws = this.left_front_leg_5.getChild("left_front_claws");
		this.claw = this.left_front_claws.getChild("claw");
		this.claw2 = this.left_front_claws.getChild("claw2");
		this.left_middle_leg_joint = this.left_legs.getChild("left_middle_leg_joint");
		this.left_middle_leg_1 = this.left_middle_leg_joint.getChild("left_middle_leg_1");
		this.left_middle_leg_2 = this.left_middle_leg_1.getChild("left_middle_leg_2");
		this.left_middle_leg_3 = this.left_middle_leg_2.getChild("left_middle_leg_3");
		this.left_middle_leg_4 = this.left_middle_leg_3.getChild("left_middle_leg_4");
		this.left_middle_leg_5 = this.left_middle_leg_4.getChild("left_middle_leg_5");
		this.left_middle_claws = this.left_middle_leg_5.getChild("left_middle_claws");
		this.claw7 = this.left_middle_claws.getChild("claw7");
		this.claw8 = this.left_middle_claws.getChild("claw8");
		this.left_back_leg_joint = this.left_legs.getChild("left_back_leg_joint");
		this.left_back_leg_1 = this.left_back_leg_joint.getChild("left_back_leg_1");
		this.left_back_leg_2 = this.left_back_leg_1.getChild("left_back_leg_2");
		this.left_back_leg_3 = this.left_back_leg_2.getChild("left_back_leg_3");
		this.left_back_leg_4 = this.left_back_leg_3.getChild("left_back_leg_4");
		this.left_back_leg_5 = this.left_back_leg_4.getChild("left_back_leg_5");
		this.left_back_claws = this.left_back_leg_5.getChild("left_back_claws");
		this.claw11 = this.left_back_claws.getChild("claw11");
		this.claw12 = this.left_back_claws.getChild("claw12");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_aquatic_legs = partdefinition.addOrReplaceChild("lvl3_worker_aquatic_legs", CubeListBuilder.create(), PartPose.offset(0.2167F, -5.5167F, 11.4F));

		PartDefinition right_legs = lvl3_worker_aquatic_legs.addOrReplaceChild("right_legs", CubeListBuilder.create(), PartPose.offset(-16.05F, 0.0167F, 0.4334F));

		PartDefinition right_front_leg_joint = right_legs.addOrReplaceChild("right_front_leg_joint", CubeListBuilder.create(), PartPose.offset(-4.6667F, 0.0F, -21.3333F));

		PartDefinition right_front_leg_1 = right_front_leg_joint.addOrReplaceChild("right_front_leg_1", CubeListBuilder.create().texOffs(52, 0).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, -0.5236F, -3.1416F));

		PartDefinition fin_r1 = right_front_leg_1.addOrReplaceChild("fin_r1", CubeListBuilder.create().texOffs(132, 0).addBox(-4.5F, -9.0F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r1 = right_front_leg_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(116, 0).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 4.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_front_leg_2 = right_front_leg_1.addOrReplaceChild("right_front_leg_2", CubeListBuilder.create().texOffs(0, 40).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.2689F));

		PartDefinition fin_r2 = right_front_leg_2.addOrReplaceChild("fin_r2", CubeListBuilder.create().texOffs(150, 0).addBox(-12.5F, -4.5F, 0.0F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 8.5F, -0.1F, 0.0F, 3.1416F, 0.0F));

		PartDefinition expanded_flesh_r2 = right_front_leg_2.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(104, 115).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r3 = right_front_leg_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(36, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_front_leg_3 = right_front_leg_2.addOrReplaceChild("right_front_leg_3", CubeListBuilder.create().texOffs(80, 0).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition fin_r3 = right_front_leg_3.addOrReplaceChild("fin_r3", CubeListBuilder.create().texOffs(200, 0).addBox(-4.5F, -12.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 9.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r4 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(88, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 15.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r5 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r5", CubeListBuilder.create().texOffs(72, 94).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r6 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r6", CubeListBuilder.create().texOffs(0, 107).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition right_front_leg_4 = right_front_leg_3.addOrReplaceChild("right_front_leg_4", CubeListBuilder.create().texOffs(50, 100).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition fin_r4 = right_front_leg_4.addOrReplaceChild("fin_r4", CubeListBuilder.create().texOffs(218, 0).addBox(-4.5F, -6.5F, 0.0F, 9.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 4.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition right_front_leg_5 = right_front_leg_4.addOrReplaceChild("right_front_leg_5", CubeListBuilder.create().texOffs(54, 88).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition expanded_flesh_r7 = right_front_leg_5.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(72, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 6.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r8 = right_front_leg_5.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(44, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition right_front_claws = right_front_leg_5.addOrReplaceChild("right_front_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw3 = right_front_claws.addOrReplaceChild("claw3", CubeListBuilder.create().texOffs(102, 67).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw4 = right_front_claws.addOrReplaceChild("claw4", CubeListBuilder.create().texOffs(102, 73).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition right_middle_leg_joint = right_legs.addOrReplaceChild("right_middle_leg_joint", CubeListBuilder.create(), PartPose.offset(-0.6667F, 0.0F, 1.6667F));

		PartDefinition right_middle_leg_1 = right_middle_leg_joint.addOrReplaceChild("right_middle_leg_1", CubeListBuilder.create().texOffs(52, 22).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.6942F, -0.7882F, 3.0778F));

		PartDefinition fin_r5 = right_middle_leg_1.addOrReplaceChild("fin_r5", CubeListBuilder.create().texOffs(132, 0).addBox(-4.5F, -9.0F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r9 = right_middle_leg_1.addOrReplaceChild("expanded_flesh_r9", CubeListBuilder.create().texOffs(116, 8).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 7.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_middle_leg_2 = right_middle_leg_1.addOrReplaceChild("right_middle_leg_2", CubeListBuilder.create().texOffs(0, 50).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.2689F));

		PartDefinition fin_r6 = right_middle_leg_2.addOrReplaceChild("fin_r6", CubeListBuilder.create().texOffs(150, 0).addBox(-12.5F, -4.5F, 0.0F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 8.5F, -0.1F, 0.0F, 3.1416F, 0.0F));

		PartDefinition expanded_flesh_r10 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r10", CubeListBuilder.create().texOffs(122, 88).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r11 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r11", CubeListBuilder.create().texOffs(52, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_middle_leg_3 = right_middle_leg_2.addOrReplaceChild("right_middle_leg_3", CubeListBuilder.create().texOffs(80, 25).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition expanded_flesh_r12 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r12", CubeListBuilder.create().texOffs(116, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 9.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r13 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r13", CubeListBuilder.create().texOffs(108, 123).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 19.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r14 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r14", CubeListBuilder.create().texOffs(96, 123).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 4.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition biomass_clump_r1 = right_middle_leg_3.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(200, 0).addBox(-4.5F, -12.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 9.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition right_middle_leg_4 = right_middle_leg_3.addOrReplaceChild("right_middle_leg_4", CubeListBuilder.create().texOffs(36, 100).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition fin_r7 = right_middle_leg_4.addOrReplaceChild("fin_r7", CubeListBuilder.create().texOffs(218, 0).addBox(-4.5F, -7.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 4.5F, -0.1F, 3.1416F, 0.0F, 0.0F));

		PartDefinition right_middle_leg_5 = right_middle_leg_4.addOrReplaceChild("right_middle_leg_5", CubeListBuilder.create().texOffs(36, 88).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition expanded_flesh_r15 = right_middle_leg_5.addOrReplaceChild("expanded_flesh_r15", CubeListBuilder.create().texOffs(40, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r16 = right_middle_leg_5.addOrReplaceChild("expanded_flesh_r16", CubeListBuilder.create().texOffs(60, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition right_middle_claws = right_middle_leg_5.addOrReplaceChild("right_middle_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw5 = right_middle_claws.addOrReplaceChild("claw5", CubeListBuilder.create().texOffs(102, 79).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw6 = right_middle_claws.addOrReplaceChild("claw6", CubeListBuilder.create().texOffs(102, 85).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition right_back_leg_joint = right_legs.addOrReplaceChild("right_back_leg_joint", CubeListBuilder.create(), PartPose.offset(5.3333F, 0.0F, 18.6667F));

		PartDefinition right_back_leg_1 = right_back_leg_joint.addOrReplaceChild("right_back_leg_1", CubeListBuilder.create().texOffs(52, 44).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.9199F, -1.3963F, 3.1416F));

		PartDefinition fin_r8 = right_back_leg_1.addOrReplaceChild("fin_r8", CubeListBuilder.create().texOffs(132, 0).addBox(-4.5F, -9.0F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r17 = right_back_leg_1.addOrReplaceChild("expanded_flesh_r17", CubeListBuilder.create().texOffs(116, 24).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 11.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_back_leg_2 = right_back_leg_1.addOrReplaceChild("right_back_leg_2", CubeListBuilder.create().texOffs(0, 0).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.0508F));

		PartDefinition fin_r9 = right_back_leg_2.addOrReplaceChild("fin_r9", CubeListBuilder.create().texOffs(150, 0).addBox(-12.5F, -4.5F, 0.0F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 8.5F, -0.1F, 0.0F, 3.1416F, 0.0F));

		PartDefinition expanded_flesh_r18 = right_back_leg_2.addOrReplaceChild("expanded_flesh_r18", CubeListBuilder.create().texOffs(116, 32).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r19 = right_back_leg_2.addOrReplaceChild("expanded_flesh_r19", CubeListBuilder.create().texOffs(18, 82).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_back_leg_3 = right_back_leg_2.addOrReplaceChild("right_back_leg_3", CubeListBuilder.create().texOffs(0, 82).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 0.829F));

		PartDefinition fin_r10 = right_back_leg_3.addOrReplaceChild("fin_r10", CubeListBuilder.create().texOffs(200, 0).addBox(-4.5F, -12.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 9.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r20 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r20", CubeListBuilder.create().texOffs(116, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 16.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r21 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r21", CubeListBuilder.create().texOffs(126, 96).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r22 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r22", CubeListBuilder.create().texOffs(120, 123).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition right_back_leg_4 = right_back_leg_3.addOrReplaceChild("right_back_leg_4", CubeListBuilder.create().texOffs(64, 100).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.5236F));

		PartDefinition fin_r11 = right_back_leg_4.addOrReplaceChild("fin_r11", CubeListBuilder.create().texOffs(218, 0).addBox(-4.5F, -7.0F, 0.0F, 9.0F, 14.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 4.5F, -0.1F, 3.1416F, 0.0F, 0.0F));

		PartDefinition right_back_leg_5 = right_back_leg_4.addOrReplaceChild("right_back_leg_5", CubeListBuilder.create().texOffs(98, 0).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition expanded_flesh_r23 = right_back_leg_5.addOrReplaceChild("expanded_flesh_r23", CubeListBuilder.create().texOffs(116, 48).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 2.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r24 = right_back_leg_5.addOrReplaceChild("expanded_flesh_r24", CubeListBuilder.create().texOffs(68, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition right_back_claws = right_back_leg_5.addOrReplaceChild("right_back_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw9 = right_back_claws.addOrReplaceChild("claw9", CubeListBuilder.create().texOffs(28, 60).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw10 = right_back_claws.addOrReplaceChild("claw10", CubeListBuilder.create().texOffs(102, 61).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition left_legs = lvl3_worker_aquatic_legs.addOrReplaceChild("left_legs", CubeListBuilder.create(), PartPose.offsetAndRotation(16.05F, -0.0167F, -0.4333F, 0.0F, 3.1416F, 0.0F));

		PartDefinition left_front_leg_joint = left_legs.addOrReplaceChild("left_front_leg_joint", CubeListBuilder.create(), PartPose.offset(-4.5333F, -0.0667F, 16.0667F));

		PartDefinition left_front_leg_1 = left_front_leg_joint.addOrReplaceChild("left_front_leg_1", CubeListBuilder.create().texOffs(0, 60).addBox(-3.5229F, -0.4229F, -3.444F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(132, 0).addBox(3.4771F, -1.4229F, 0.056F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.5236F, 3.1416F));

		PartDefinition expanded_flesh_r25 = left_front_leg_1.addOrReplaceChild("expanded_flesh_r25", CubeListBuilder.create().texOffs(56, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4771F, 7.5771F, 2.556F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_front_leg_2 = left_front_leg_1.addOrReplaceChild("left_front_leg_2", CubeListBuilder.create().texOffs(0, 10).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(150, 0).addBox(-20.5F, 4.0F, 0.1F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1771F, 13.7771F, 0.056F, 0.0F, 0.0F, -2.2689F));

		PartDefinition expanded_flesh_r26 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r26", CubeListBuilder.create().texOffs(0, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r27 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r27", CubeListBuilder.create().texOffs(76, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_front_leg_3 = left_front_leg_2.addOrReplaceChild("left_front_leg_3", CubeListBuilder.create().texOffs(84, 50).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(200, 0).addBox(2.5F, -3.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition expanded_flesh_r28 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r28", CubeListBuilder.create().texOffs(16, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 12.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r29 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r29", CubeListBuilder.create().texOffs(126, 108).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r30 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r30", CubeListBuilder.create().texOffs(126, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition left_front_leg_4 = left_front_leg_3.addOrReplaceChild("left_front_leg_4", CubeListBuilder.create().texOffs(78, 100).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(218, 0).addBox(2.0F, -2.5F, 0.1F, 9.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition left_front_leg_5 = left_front_leg_4.addOrReplaceChild("left_front_leg_5", CubeListBuilder.create().texOffs(98, 12).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition expanded_flesh_r31 = left_front_leg_5.addOrReplaceChild("expanded_flesh_r31", CubeListBuilder.create().texOffs(120, 115).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r32 = left_front_leg_5.addOrReplaceChild("expanded_flesh_r32", CubeListBuilder.create().texOffs(116, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition left_front_claws = left_front_leg_5.addOrReplaceChild("left_front_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw = left_front_claws.addOrReplaceChild("claw", CubeListBuilder.create().texOffs(102, 91).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw2 = left_front_claws.addOrReplaceChild("claw2", CubeListBuilder.create().texOffs(106, 97).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition left_middle_leg_joint = left_legs.addOrReplaceChild("left_middle_leg_joint", CubeListBuilder.create(), PartPose.offset(-0.2333F, 0.0333F, -2.5333F));

		PartDefinition left_middle_leg_1 = left_middle_leg_joint.addOrReplaceChild("left_middle_leg_1", CubeListBuilder.create().texOffs(28, 66).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(132, 0).addBox(3.5F, -1.5F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.6942F, 0.7882F, 3.0778F));

		PartDefinition expanded_flesh_r33 = left_middle_leg_1.addOrReplaceChild("expanded_flesh_r33", CubeListBuilder.create().texOffs(32, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 11.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_middle_leg_2 = left_middle_leg_1.addOrReplaceChild("left_middle_leg_2", CubeListBuilder.create().texOffs(0, 20).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(150, 0).addBox(-20.5F, 4.0F, 0.1F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.3998F));

		PartDefinition expanded_flesh_r34 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r34", CubeListBuilder.create().texOffs(48, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r35 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r35", CubeListBuilder.create().texOffs(84, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_middle_leg_3 = left_middle_leg_2.addOrReplaceChild("left_middle_leg_3", CubeListBuilder.create().texOffs(84, 75).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(200, 0).addBox(2.5F, -3.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.1781F));

		PartDefinition expanded_flesh_r36 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r36", CubeListBuilder.create().texOffs(64, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 15.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r37 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r37", CubeListBuilder.create().texOffs(72, 88).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r38 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r38", CubeListBuilder.create().texOffs(0, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 3.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition left_middle_leg_4 = left_middle_leg_3.addOrReplaceChild("left_middle_leg_4", CubeListBuilder.create().texOffs(92, 100).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(218, 0).addBox(2.0F, -2.5F, 0.1F, 9.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition left_middle_leg_5 = left_middle_leg_4.addOrReplaceChild("left_middle_leg_5", CubeListBuilder.create().texOffs(98, 24).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, -0.2182F));

		PartDefinition expanded_flesh_r39 = left_middle_leg_5.addOrReplaceChild("expanded_flesh_r39", CubeListBuilder.create().texOffs(80, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 4.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r40 = left_middle_leg_5.addOrReplaceChild("expanded_flesh_r40", CubeListBuilder.create().texOffs(92, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition left_middle_claws = left_middle_leg_5.addOrReplaceChild("left_middle_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw7 = left_middle_claws.addOrReplaceChild("claw7", CubeListBuilder.create().texOffs(106, 103).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw8 = left_middle_claws.addOrReplaceChild("claw8", CubeListBuilder.create().texOffs(106, 109).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition left_back_leg_joint = left_legs.addOrReplaceChild("left_back_leg_joint", CubeListBuilder.create(), PartPose.offset(5.7667F, 0.0333F, -17.5333F));

		PartDefinition left_back_leg_1 = left_back_leg_joint.addOrReplaceChild("left_back_leg_1", CubeListBuilder.create().texOffs(56, 66).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(132, 0).addBox(3.5F, -1.5F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.9199F, 1.3963F, 3.1416F));

		PartDefinition expanded_flesh_r41 = left_back_leg_1.addOrReplaceChild("expanded_flesh_r41", CubeListBuilder.create().texOffs(122, 56).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 10.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_back_leg_2 = left_back_leg_1.addOrReplaceChild("left_back_leg_2", CubeListBuilder.create().texOffs(0, 30).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(150, 0).addBox(-20.5F, 4.0F, 0.1F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.2689F));

		PartDefinition expanded_flesh_r42 = left_back_leg_2.addOrReplaceChild("expanded_flesh_r42", CubeListBuilder.create().texOffs(122, 72).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r43 = left_back_leg_2.addOrReplaceChild("expanded_flesh_r43", CubeListBuilder.create().texOffs(100, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_back_leg_3 = left_back_leg_2.addOrReplaceChild("left_back_leg_3", CubeListBuilder.create().texOffs(18, 88).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(200, 0).addBox(2.5F, -3.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition expanded_flesh_r44 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r44", CubeListBuilder.create().texOffs(122, 64).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 8.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r45 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r45", CubeListBuilder.create().texOffs(12, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r46 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r46", CubeListBuilder.create().texOffs(24, 129).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 13.0F, -1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition left_back_leg_4 = left_back_leg_3.addOrReplaceChild("left_back_leg_4", CubeListBuilder.create().texOffs(102, 48).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(218, 0).addBox(2.0F, -2.5F, 0.1F, 9.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition left_back_leg_5 = left_back_leg_4.addOrReplaceChild("left_back_leg_5", CubeListBuilder.create().texOffs(98, 36).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition expanded_flesh_r47 = left_back_leg_5.addOrReplaceChild("expanded_flesh_r47", CubeListBuilder.create().texOffs(122, 80).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r48 = left_back_leg_5.addOrReplaceChild("expanded_flesh_r48", CubeListBuilder.create().texOffs(108, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 6.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition left_back_claws = left_back_leg_5.addOrReplaceChild("left_back_claws", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 5.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition claw11 = left_back_claws.addOrReplaceChild("claw11", CubeListBuilder.create().texOffs(0, 113).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition claw12 = left_back_claws.addOrReplaceChild("claw12", CubeListBuilder.create().texOffs(20, 113).addBox(-9.0F, -3.0F, 0.0F, 10.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0F, -0.1745F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.cos(ageInTicks/8)/10;
		float val2 = Mth.cos(ageInTicks/8)/14;
		float val3 = Mth.cos(ageInTicks/8)/16;
		animateTentacleY(right_front_leg_1,val2);
		animateTentacleZ(right_front_leg_2,val2);
		animateTentacleZ(right_front_leg_3,val2);
		animateTentacleY(left_front_leg_1,-val2);
		animateTentacleZ(left_front_leg_2,val2);
		animateTentacleZ(left_front_leg_3,val2);
		animateTentacleZ(right_middle_leg_1,val1);
		animateTentacleZ(right_middle_leg_2,val1);
		animateTentacleZ(right_middle_leg_3,val1);
		animateTentacleZ(left_middle_leg_1,val1);
		animateTentacleZ(left_middle_leg_2,val1);
		animateTentacleZ(left_middle_leg_3,val1);
		animateTentacleZ(left_back_leg_1,val3);
		animateTentacleZ(left_back_leg_2,val3);
		animateTentacleZ(left_back_leg_3,val3);
		animateTentacleZ(right_back_leg_1,val3);
		animateTentacleZ(right_back_leg_2,val3);
		animateTentacleZ(right_back_leg_3,val3);
		float xRot = headPitch /  ( 90F / (float) Math.PI);
		xRot = xRot * -0.15f;
		this.animateTentacleZ(right_front_leg_joint,xRot);
		this.animateTentacleZ(right_middle_leg_joint,xRot);
		this.animateTentacleZ(left_front_leg_joint,xRot);
		this.animateTentacleZ(left_middle_leg_joint,xRot);
		this.animateTentacleZ(right_back_leg_joint,xRot);
		this.animateTentacleZ(left_back_leg_joint,xRot);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_aquatic_legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}