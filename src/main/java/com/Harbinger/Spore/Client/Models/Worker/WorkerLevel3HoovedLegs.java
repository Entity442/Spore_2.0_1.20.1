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


public class WorkerLevel3HoovedLegs<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_hooved_legs;
	private final ModelPart right_legs;
	private final ModelPart right_front_leg_joint;
	private final ModelPart right_front_leg_1;
	private final ModelPart right_front_leg_2;
	private final ModelPart right_front_leg_3;
	private final ModelPart right_front_leg_4;
	private final ModelPart right_front_leg_5;
	private final ModelPart right_middle_leg_joint;
	private final ModelPart right_middle_leg_1;
	private final ModelPart right_middle_leg_2;
	private final ModelPart right_middle_leg_3;
	private final ModelPart right_middle_leg_4;
	private final ModelPart right_middle_leg_5;
	private final ModelPart right_back_leg_joint;
	private final ModelPart right_back_leg_1;
	private final ModelPart right_back_leg_2;
	private final ModelPart right_back_leg_3;
	private final ModelPart right_back_leg_4;
	private final ModelPart right_back_leg_5;
	private final ModelPart left_legs;
	private final ModelPart left_front_leg_joint;
	private final ModelPart left_front_leg_1;
	private final ModelPart left_front_leg_2;
	private final ModelPart left_front_leg_3;
	private final ModelPart left_front_leg_4;
	private final ModelPart left_front_leg_5;
	private final ModelPart left_middle_leg_joint;
	private final ModelPart left_middle_leg_1;
	private final ModelPart left_middle_leg_2;
	private final ModelPart left_middle_leg_3;
	private final ModelPart left_middle_leg_4;
	private final ModelPart left_middle_leg_5;
	private final ModelPart left_back_leg_joint;
	private final ModelPart left_back_leg_1;
	private final ModelPart left_back_leg_2;
	private final ModelPart left_back_leg_3;
	private final ModelPart left_back_leg_4;
	private final ModelPart left_back_leg_5;

	public WorkerLevel3HoovedLegs() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_hooved_legs = root.getChild("lvl3_worker_hooved_legs");
		this.right_legs = this.lvl3_worker_hooved_legs.getChild("right_legs");
		this.right_front_leg_joint = this.right_legs.getChild("right_front_leg_joint");
		this.right_front_leg_1 = this.right_front_leg_joint.getChild("right_front_leg_1");
		this.right_front_leg_2 = this.right_front_leg_1.getChild("right_front_leg_2");
		this.right_front_leg_3 = this.right_front_leg_2.getChild("right_front_leg_3");
		this.right_front_leg_4 = this.right_front_leg_3.getChild("right_front_leg_4");
		this.right_front_leg_5 = this.right_front_leg_4.getChild("right_front_leg_5");
		this.right_middle_leg_joint = this.right_legs.getChild("right_middle_leg_joint");
		this.right_middle_leg_1 = this.right_middle_leg_joint.getChild("right_middle_leg_1");
		this.right_middle_leg_2 = this.right_middle_leg_1.getChild("right_middle_leg_2");
		this.right_middle_leg_3 = this.right_middle_leg_2.getChild("right_middle_leg_3");
		this.right_middle_leg_4 = this.right_middle_leg_3.getChild("right_middle_leg_4");
		this.right_middle_leg_5 = this.right_middle_leg_4.getChild("right_middle_leg_5");
		this.right_back_leg_joint = this.right_legs.getChild("right_back_leg_joint");
		this.right_back_leg_1 = this.right_back_leg_joint.getChild("right_back_leg_1");
		this.right_back_leg_2 = this.right_back_leg_1.getChild("right_back_leg_2");
		this.right_back_leg_3 = this.right_back_leg_2.getChild("right_back_leg_3");
		this.right_back_leg_4 = this.right_back_leg_3.getChild("right_back_leg_4");
		this.right_back_leg_5 = this.right_back_leg_4.getChild("right_back_leg_5");
		this.left_legs = this.lvl3_worker_hooved_legs.getChild("left_legs");
		this.left_front_leg_joint = this.left_legs.getChild("left_front_leg_joint");
		this.left_front_leg_1 = this.left_front_leg_joint.getChild("left_front_leg_1");
		this.left_front_leg_2 = this.left_front_leg_1.getChild("left_front_leg_2");
		this.left_front_leg_3 = this.left_front_leg_2.getChild("left_front_leg_3");
		this.left_front_leg_4 = this.left_front_leg_3.getChild("left_front_leg_4");
		this.left_front_leg_5 = this.left_front_leg_4.getChild("left_front_leg_5");
		this.left_middle_leg_joint = this.left_legs.getChild("left_middle_leg_joint");
		this.left_middle_leg_1 = this.left_middle_leg_joint.getChild("left_middle_leg_1");
		this.left_middle_leg_2 = this.left_middle_leg_1.getChild("left_middle_leg_2");
		this.left_middle_leg_3 = this.left_middle_leg_2.getChild("left_middle_leg_3");
		this.left_middle_leg_4 = this.left_middle_leg_3.getChild("left_middle_leg_4");
		this.left_middle_leg_5 = this.left_middle_leg_4.getChild("left_middle_leg_5");
		this.left_back_leg_joint = this.left_legs.getChild("left_back_leg_joint");
		this.left_back_leg_1 = this.left_back_leg_joint.getChild("left_back_leg_1");
		this.left_back_leg_2 = this.left_back_leg_1.getChild("left_back_leg_2");
		this.left_back_leg_3 = this.left_back_leg_2.getChild("left_back_leg_3");
		this.left_back_leg_4 = this.left_back_leg_3.getChild("left_back_leg_4");
		this.left_back_leg_5 = this.left_back_leg_4.getChild("left_back_leg_5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_hooved_legs = partdefinition.addOrReplaceChild("lvl3_worker_hooved_legs", CubeListBuilder.create(), PartPose.offset(0.2167F, -5.5167F, 11.4F));

		PartDefinition right_legs = lvl3_worker_hooved_legs.addOrReplaceChild("right_legs", CubeListBuilder.create(), PartPose.offset(-16.05F, 0.0167F, 0.4334F));

		PartDefinition right_front_leg_joint = right_legs.addOrReplaceChild("right_front_leg_joint", CubeListBuilder.create(), PartPose.offset(-4.6667F, 0.0F, -21.3333F));

		PartDefinition right_front_leg_1 = right_front_leg_joint.addOrReplaceChild("right_front_leg_1", CubeListBuilder.create().texOffs(52, 0).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 1.309F, -1.5708F));

		PartDefinition expanded_flesh_r1 = right_front_leg_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(116, 8).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 4.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_front_leg_2 = right_front_leg_1.addOrReplaceChild("right_front_leg_2", CubeListBuilder.create().texOffs(0, 40).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r2 = right_front_leg_2.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(116, 0).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r3 = right_front_leg_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(98, 111).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_front_leg_3 = right_front_leg_2.addOrReplaceChild("right_front_leg_3", CubeListBuilder.create().texOffs(80, 0).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.2217F));

		PartDefinition expanded_flesh_r4 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(14, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 15.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r5 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r5", CubeListBuilder.create().texOffs(40, 60).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r6 = right_front_leg_3.addOrReplaceChild("expanded_flesh_r6", CubeListBuilder.create().texOffs(72, 88).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r1 = right_front_leg_3.addOrReplaceChild("claw_r1", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition right_front_leg_4 = right_front_leg_3.addOrReplaceChild("right_front_leg_4", CubeListBuilder.create().texOffs(102, 83).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r2 = right_front_leg_4.addOrReplaceChild("claw_r2", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, 0.0F, 0.0F, 0.0F, -1.9199F));

		PartDefinition right_front_leg_5 = right_front_leg_4.addOrReplaceChild("right_front_leg_5", CubeListBuilder.create().texOffs(54, 88).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(102, 48).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition right_middle_leg_joint = right_legs.addOrReplaceChild("right_middle_leg_joint", CubeListBuilder.create(), PartPose.offset(-0.6667F, 0.0F, 1.6667F));

		PartDefinition right_middle_leg_1 = right_middle_leg_joint.addOrReplaceChild("right_middle_leg_1", CubeListBuilder.create().texOffs(52, 22).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 1.309F, -1.5708F));

		PartDefinition expanded_flesh_r7 = right_middle_leg_1.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(116, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 7.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_middle_leg_2 = right_middle_leg_1.addOrReplaceChild("right_middle_leg_2", CubeListBuilder.create().texOffs(0, 50).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r8 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(122, 110).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r9 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r9", CubeListBuilder.create().texOffs(80, 127).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_middle_leg_3 = right_middle_leg_2.addOrReplaceChild("right_middle_leg_3", CubeListBuilder.create().texOffs(80, 25).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.2217F));

		PartDefinition expanded_flesh_r10 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r10", CubeListBuilder.create().texOffs(116, 24).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 9.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r11 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r11", CubeListBuilder.create().texOffs(120, 64).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 19.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r12 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r12", CubeListBuilder.create().texOffs(72, 94).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 4.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r3 = right_middle_leg_3.addOrReplaceChild("claw_r3", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition right_middle_leg_4 = right_middle_leg_3.addOrReplaceChild("right_middle_leg_4", CubeListBuilder.create().texOffs(102, 70).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r4 = right_middle_leg_4.addOrReplaceChild("claw_r4", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, -0.1F, 0.0F, 0.0F, -1.9199F));

		PartDefinition right_middle_leg_5 = right_middle_leg_4.addOrReplaceChild("right_middle_leg_5", CubeListBuilder.create().texOffs(36, 88).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(36, 100).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition expanded_flesh_r13 = right_middle_leg_5.addOrReplaceChild("expanded_flesh_r13", CubeListBuilder.create().texOffs(50, 111).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition expanded_flesh_r14 = right_middle_leg_5.addOrReplaceChild("expanded_flesh_r14", CubeListBuilder.create().texOffs(88, 127).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition right_back_leg_joint = right_legs.addOrReplaceChild("right_back_leg_joint", CubeListBuilder.create(), PartPose.offset(5.3333F, 0.0F, 18.6667F));

		PartDefinition right_back_leg_1 = right_back_leg_joint.addOrReplaceChild("right_back_leg_1", CubeListBuilder.create().texOffs(52, 44).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 1.309F, -1.5708F));

		PartDefinition expanded_flesh_r15 = right_back_leg_1.addOrReplaceChild("expanded_flesh_r15", CubeListBuilder.create().texOffs(116, 32).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 11.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_back_leg_2 = right_back_leg_1.addOrReplaceChild("right_back_leg_2", CubeListBuilder.create().texOffs(0, 0).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r16 = right_back_leg_2.addOrReplaceChild("expanded_flesh_r16", CubeListBuilder.create().texOffs(116, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r17 = right_back_leg_2.addOrReplaceChild("expanded_flesh_r17", CubeListBuilder.create().texOffs(18, 82).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_back_leg_3 = right_back_leg_2.addOrReplaceChild("right_back_leg_3", CubeListBuilder.create().texOffs(0, 82).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.2217F));

		PartDefinition expanded_flesh_r18 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r18", CubeListBuilder.create().texOffs(116, 70).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 16.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r19 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r19", CubeListBuilder.create().texOffs(32, 124).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r20 = right_back_leg_3.addOrReplaceChild("expanded_flesh_r20", CubeListBuilder.create().texOffs(114, 122).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r5 = right_back_leg_3.addOrReplaceChild("claw_r5", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition right_back_leg_4 = right_back_leg_3.addOrReplaceChild("right_back_leg_4", CubeListBuilder.create().texOffs(0, 107).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r6 = right_back_leg_4.addOrReplaceChild("claw_r6", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, -0.1F, 0.0F, 0.0F, -1.9199F));

		PartDefinition right_back_leg_5 = right_back_leg_4.addOrReplaceChild("right_back_leg_5", CubeListBuilder.create().texOffs(98, 0).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(102, 59).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition left_legs = lvl3_worker_hooved_legs.addOrReplaceChild("left_legs", CubeListBuilder.create(), PartPose.offsetAndRotation(16.05F, -0.0167F, -0.4333F, 0.0F, 3.1416F, 0.0F));

		PartDefinition left_front_leg_joint = left_legs.addOrReplaceChild("left_front_leg_joint", CubeListBuilder.create(), PartPose.offset(-4.5333F, -0.0667F, 16.0667F));

		PartDefinition left_front_leg_1 = left_front_leg_joint.addOrReplaceChild("left_front_leg_1", CubeListBuilder.create().texOffs(0, 60).addBox(-3.5229F, -0.4229F, -3.444F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, -1.309F, -1.5708F));

		PartDefinition expanded_flesh_r21 = left_front_leg_1.addOrReplaceChild("expanded_flesh_r21", CubeListBuilder.create().texOffs(66, 111).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4771F, 7.5771F, 2.556F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_front_leg_2 = left_front_leg_1.addOrReplaceChild("left_front_leg_2", CubeListBuilder.create().texOffs(0, 10).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1771F, 13.7771F, 0.056F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r22 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r22", CubeListBuilder.create().texOffs(116, 86).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r23 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r23", CubeListBuilder.create().texOffs(0, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_front_leg_3 = left_front_leg_2.addOrReplaceChild("left_front_leg_3", CubeListBuilder.create().texOffs(84, 50).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.2217F));

		PartDefinition expanded_flesh_r24 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r24", CubeListBuilder.create().texOffs(50, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 12.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r25 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r25", CubeListBuilder.create().texOffs(126, 124).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r26 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r26", CubeListBuilder.create().texOffs(126, 118).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r7 = left_front_leg_3.addOrReplaceChild("claw_r7", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition left_front_leg_4 = left_front_leg_3.addOrReplaceChild("left_front_leg_4", CubeListBuilder.create().texOffs(108, 96).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r8 = left_front_leg_4.addOrReplaceChild("claw_r8", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, 0.0F, 0.0F, 0.0F, -1.9199F));

		PartDefinition left_front_leg_5 = left_front_leg_4.addOrReplaceChild("left_front_leg_5", CubeListBuilder.create().texOffs(98, 12).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(54, 100).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition expanded_flesh_r27 = left_front_leg_5.addOrReplaceChild("expanded_flesh_r27", CubeListBuilder.create().texOffs(66, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		PartDefinition left_middle_leg_joint = left_legs.addOrReplaceChild("left_middle_leg_joint", CubeListBuilder.create(), PartPose.offset(-0.2333F, 0.0333F, -2.5333F));

		PartDefinition left_middle_leg_1 = left_middle_leg_joint.addOrReplaceChild("left_middle_leg_1", CubeListBuilder.create().texOffs(28, 66).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, -1.309F, -1.5708F));

		PartDefinition expanded_flesh_r28 = left_middle_leg_1.addOrReplaceChild("expanded_flesh_r28", CubeListBuilder.create().texOffs(82, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 11.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_middle_leg_2 = left_middle_leg_1.addOrReplaceChild("left_middle_leg_2", CubeListBuilder.create().texOffs(0, 20).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r29 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r29", CubeListBuilder.create().texOffs(120, 48).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r30 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r30", CubeListBuilder.create().texOffs(8, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_middle_leg_3 = left_middle_leg_2.addOrReplaceChild("left_middle_leg_3", CubeListBuilder.create().texOffs(84, 75).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.2217F));

		PartDefinition expanded_flesh_r31 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r31", CubeListBuilder.create().texOffs(120, 56).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 15.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r32 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r32", CubeListBuilder.create().texOffs(28, 60).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r33 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r33", CubeListBuilder.create().texOffs(44, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 3.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r9 = left_middle_leg_3.addOrReplaceChild("claw_r9", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition left_middle_leg_4 = left_middle_leg_3.addOrReplaceChild("left_middle_leg_4", CubeListBuilder.create().texOffs(108, 109).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r10 = left_middle_leg_4.addOrReplaceChild("claw_r10", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, 0.0F, 0.0F, 0.0F, -1.9199F));

		PartDefinition left_middle_leg_5 = left_middle_leg_4.addOrReplaceChild("left_middle_leg_5", CubeListBuilder.create().texOffs(98, 24).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(72, 100).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.0472F));

		PartDefinition expanded_flesh_r34 = left_middle_leg_5.addOrReplaceChild("expanded_flesh_r34", CubeListBuilder.create().texOffs(16, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.0F, 1.5F, -0.2997F, 0.1439F, 0.042F));

		PartDefinition left_back_leg_joint = left_legs.addOrReplaceChild("left_back_leg_joint", CubeListBuilder.create(), PartPose.offset(5.7667F, 0.0333F, -17.5333F));

		PartDefinition left_back_leg_1 = left_back_leg_joint.addOrReplaceChild("left_back_leg_1", CubeListBuilder.create().texOffs(56, 66).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, -1.309F, -1.5708F));

		PartDefinition expanded_flesh_r35 = left_back_leg_1.addOrReplaceChild("expanded_flesh_r35", CubeListBuilder.create().texOffs(16, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 10.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_back_leg_2 = left_back_leg_1.addOrReplaceChild("left_back_leg_2", CubeListBuilder.create().texOffs(0, 30).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, 1.309F));

		PartDefinition expanded_flesh_r36 = left_back_leg_2.addOrReplaceChild("expanded_flesh_r36", CubeListBuilder.create().texOffs(98, 122).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r37 = left_back_leg_2.addOrReplaceChild("expanded_flesh_r37", CubeListBuilder.create().texOffs(24, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_back_leg_3 = left_back_leg_2.addOrReplaceChild("left_back_leg_3", CubeListBuilder.create().texOffs(18, 88).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, -1.1345F));

		PartDefinition expanded_flesh_r38 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r38", CubeListBuilder.create().texOffs(122, 94).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 8.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r39 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r39", CubeListBuilder.create().texOffs(56, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, 1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r40 = left_back_leg_3.addOrReplaceChild("expanded_flesh_r40", CubeListBuilder.create().texOffs(68, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 13.0F, -1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition claw_r11 = left_back_leg_3.addOrReplaceChild("claw_r11", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -1.5F, 0.0F, 0.0F, 0.0F, 0.3491F));

		PartDefinition left_back_leg_4 = left_back_leg_3.addOrReplaceChild("left_back_leg_4", CubeListBuilder.create().texOffs(36, 111).addBox(-2.0F, -0.5F, -1.5F, 4.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 18.8F, 0.0F, 0.0F, 0.0F, 1.2217F));

		PartDefinition claw_r12 = left_back_leg_4.addOrReplaceChild("claw_r12", CubeListBuilder.create().texOffs(236, 0).addBox(-5.0F, -5.0F, 0.0F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 11.5F, -0.1F, 0.0F, 0.0F, -1.9199F));

		PartDefinition left_back_leg_5 = left_back_leg_4.addOrReplaceChild("left_back_leg_5", CubeListBuilder.create().texOffs(98, 36).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(90, 100).addBox(-2.5F, 0.5F, -2.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.0F, 7.0F, 0.0F, 0.0F, 0.0F, -1.1345F));

		PartDefinition expanded_flesh_r41 = left_back_leg_5.addOrReplaceChild("expanded_flesh_r41", CubeListBuilder.create().texOffs(122, 102).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -0.5F, -1.0F, 0.0F, 0.4363F, 0.1309F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}
	public void moveY(ModelPart part, float val){
		if (val < -0.2){
			return;
		}
		part.y = part.getInitialPose().y+val;
	}
	public void moveZ(ModelPart part,float val){
		part.z = part.getInitialPose().z+val;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float moveVal = Mth.cos(ageInTicks/6)/6;
		float val = moveVal* 10f;
		float val1 = moveVal* 12f;
		moveY(right_front_leg_joint,val);
		moveY(right_back_leg_joint,val);
		moveY(left_middle_leg_joint,val);
		moveZ(right_front_leg_joint,val1);
		moveZ(right_back_leg_joint,val1);
		moveZ(left_middle_leg_joint,val1);

		float revVal = -val;
		float revVal1 = -val1;
		moveY(left_front_leg_joint,revVal);
		moveY(left_back_leg_joint,revVal);
		moveY(right_middle_leg_joint,revVal);
		moveZ(left_front_leg_joint,revVal1);
		moveZ(left_back_leg_joint,revVal1);
		moveZ(right_middle_leg_joint,revVal1);

		animateTentacleX(left_front_leg_joint,moveVal);
		animateTentacleX(left_middle_leg_joint,-moveVal);
		animateTentacleX(left_back_leg_joint,moveVal);

		animateTentacleX(right_front_leg_joint,-moveVal);
		animateTentacleX(right_middle_leg_joint,moveVal);
		animateTentacleX(right_back_leg_joint,-moveVal);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_hooved_legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}