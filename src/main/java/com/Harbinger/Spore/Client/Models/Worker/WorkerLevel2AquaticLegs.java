package com.Harbinger.Spore.Client.Models.Worker;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WorkerLevel2AquaticLegs<T extends Worker> extends EntityModel<T> implements TentacledModel{
	private final ModelPart lvl2_worker_aquatic_legs;
	private final ModelPart right_legs;
	private final ModelPart right_front_leg_joint;
	private final ModelPart right_front_leg_1;
	private final ModelPart right_front_leg_2;
	private final ModelPart right_front_leg_3;
	private final ModelPart right_middle_leg_joint;
	private final ModelPart right_middle_leg_1;
	private final ModelPart right_middle_leg_2;
	private final ModelPart right_middle_leg_3;
	private final ModelPart left_legs;
	private final ModelPart left_front_leg_joint;
	private final ModelPart left_front_leg_1;
	private final ModelPart left_front_leg_2;
	private final ModelPart left_front_leg_3;
	private final ModelPart left_middle_leg_joint;
	private final ModelPart left_middle_leg_1;
	private final ModelPart left_middle_leg_2;
	private final ModelPart left_middle_leg_3;

	public WorkerLevel2AquaticLegs() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_aquatic_legs = root.getChild("lvl2_worker_aquatic_legs");
		this.right_legs = this.lvl2_worker_aquatic_legs.getChild("right_legs");
		this.right_front_leg_joint = this.right_legs.getChild("right_front_leg_joint");
		this.right_front_leg_1 = this.right_front_leg_joint.getChild("right_front_leg_1");
		this.right_front_leg_2 = this.right_front_leg_1.getChild("right_front_leg_2");
		this.right_front_leg_3 = this.right_front_leg_2.getChild("right_front_leg_3");
		this.right_middle_leg_joint = this.right_legs.getChild("right_middle_leg_joint");
		this.right_middle_leg_1 = this.right_middle_leg_joint.getChild("right_middle_leg_1");
		this.right_middle_leg_2 = this.right_middle_leg_1.getChild("right_middle_leg_2");
		this.right_middle_leg_3 = this.right_middle_leg_2.getChild("right_middle_leg_3");
		this.left_legs = this.lvl2_worker_aquatic_legs.getChild("left_legs");
		this.left_front_leg_joint = this.left_legs.getChild("left_front_leg_joint");
		this.left_front_leg_1 = this.left_front_leg_joint.getChild("left_front_leg_1");
		this.left_front_leg_2 = this.left_front_leg_1.getChild("left_front_leg_2");
		this.left_front_leg_3 = this.left_front_leg_2.getChild("left_front_leg_3");
		this.left_middle_leg_joint = this.left_legs.getChild("left_middle_leg_joint");
		this.left_middle_leg_1 = this.left_middle_leg_joint.getChild("left_middle_leg_1");
		this.left_middle_leg_2 = this.left_middle_leg_1.getChild("left_middle_leg_2");
		this.left_middle_leg_3 = this.left_middle_leg_2.getChild("left_middle_leg_3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_aquatic_legs = partdefinition.addOrReplaceChild("lvl2_worker_aquatic_legs", CubeListBuilder.create(), PartPose.offset(-0.675F, -4.775F, -1.15F));

		PartDefinition right_legs = lvl2_worker_aquatic_legs.addOrReplaceChild("right_legs", CubeListBuilder.create(), PartPose.offset(-12.825F, -0.725F, -0.85F));

		PartDefinition right_front_leg_joint = right_legs.addOrReplaceChild("right_front_leg_joint", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, -7.0F, -8.5F, 0.0F, 1.3963F, 0.0F));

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

		PartDefinition right_middle_leg_joint = right_legs.addOrReplaceChild("right_middle_leg_joint", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0F, 7.0F, 8.5F, 0.0F, 0.9599F, 0.0F));

		PartDefinition right_middle_leg_1 = right_middle_leg_joint.addOrReplaceChild("right_middle_leg_1", CubeListBuilder.create().texOffs(52, 22).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.6942F, -0.7882F, 3.0778F));

		PartDefinition fin_r4 = right_middle_leg_1.addOrReplaceChild("fin_r4", CubeListBuilder.create().texOffs(132, 0).addBox(-4.5F, -9.0F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r7 = right_middle_leg_1.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(116, 8).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 7.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition right_middle_leg_2 = right_middle_leg_1.addOrReplaceChild("right_middle_leg_2", CubeListBuilder.create().texOffs(0, 50).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.2689F));

		PartDefinition fin_r5 = right_middle_leg_2.addOrReplaceChild("fin_r5", CubeListBuilder.create().texOffs(150, 0).addBox(-12.5F, -4.5F, 0.0F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 8.5F, -0.1F, 0.0F, 3.1416F, 0.0F));

		PartDefinition expanded_flesh_r8 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(122, 88).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r9 = right_middle_leg_2.addOrReplaceChild("expanded_flesh_r9", CubeListBuilder.create().texOffs(52, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition right_middle_leg_3 = right_middle_leg_2.addOrReplaceChild("right_middle_leg_3", CubeListBuilder.create().texOffs(80, 25).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 0.9163F));

		PartDefinition expanded_flesh_r10 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r10", CubeListBuilder.create().texOffs(116, 16).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 9.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r11 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r11", CubeListBuilder.create().texOffs(108, 123).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 19.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r12 = right_middle_leg_3.addOrReplaceChild("expanded_flesh_r12", CubeListBuilder.create().texOffs(96, 123).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 4.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition biomass_clump_r1 = right_middle_leg_3.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(200, 0).addBox(-4.5F, -12.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 9.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition left_legs = lvl2_worker_aquatic_legs.addOrReplaceChild("left_legs", CubeListBuilder.create(), PartPose.offsetAndRotation(12.825F, 0.725F, 0.85F, 0.0F, 3.1416F, 0.0F));

		PartDefinition left_front_leg_joint = left_legs.addOrReplaceChild("left_front_leg_joint", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.65F, -6.55F, 6.8F, 0.0F, -1.3963F, 0.0F));

		PartDefinition left_front_leg_1 = left_front_leg_joint.addOrReplaceChild("left_front_leg_1", CubeListBuilder.create().texOffs(0, 60).addBox(-3.5229F, -0.4229F, -3.444F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(132, 0).addBox(3.4771F, -1.4229F, 0.056F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.5236F, 3.1416F));

		PartDefinition expanded_flesh_r13 = left_front_leg_1.addOrReplaceChild("expanded_flesh_r13", CubeListBuilder.create().texOffs(56, 113).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4771F, 7.5771F, 2.556F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_front_leg_2 = left_front_leg_1.addOrReplaceChild("left_front_leg_2", CubeListBuilder.create().texOffs(0, 10).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(150, 0).addBox(-20.5F, 4.0F, 0.1F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1771F, 13.7771F, 0.056F, 0.0F, 0.0F, -2.2689F));

		PartDefinition expanded_flesh_r14 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r14", CubeListBuilder.create().texOffs(0, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r15 = left_front_leg_2.addOrReplaceChild("expanded_flesh_r15", CubeListBuilder.create().texOffs(76, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_front_leg_3 = left_front_leg_2.addOrReplaceChild("left_front_leg_3", CubeListBuilder.create().texOffs(84, 50).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(200, 0).addBox(2.5F, -3.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.0472F));

		PartDefinition expanded_flesh_r16 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r16", CubeListBuilder.create().texOffs(16, 119).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 12.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r17 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r17", CubeListBuilder.create().texOffs(126, 108).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r18 = left_front_leg_3.addOrReplaceChild("expanded_flesh_r18", CubeListBuilder.create().texOffs(126, 102).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		PartDefinition left_middle_leg_joint = left_legs.addOrReplaceChild("left_middle_leg_joint", CubeListBuilder.create(), PartPose.offsetAndRotation(5.65F, 6.55F, -6.8F, 0.0F, -0.9599F, 0.0F));

		PartDefinition left_middle_leg_1 = left_middle_leg_joint.addOrReplaceChild("left_middle_leg_1", CubeListBuilder.create().texOffs(28, 66).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 15.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(132, 0).addBox(3.5F, -1.5F, 0.0F, 9.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.6942F, 0.7882F, 3.0778F));

		PartDefinition expanded_flesh_r19 = left_middle_leg_1.addOrReplaceChild("expanded_flesh_r19", CubeListBuilder.create().texOffs(32, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 11.5F, 2.5F, -0.1886F, -0.3864F, 0.1591F));

		PartDefinition left_middle_leg_2 = left_middle_leg_1.addOrReplaceChild("left_middle_leg_2", CubeListBuilder.create().texOffs(0, 20).addBox(-18.5F, -1.0F, -2.5F, 21.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(150, 0).addBox(-20.5F, 4.0F, 0.1F, 25.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 13.7F, 0.0F, 0.0F, 0.0F, -2.3998F));

		PartDefinition expanded_flesh_r20 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r20", CubeListBuilder.create().texOffs(48, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 0.0F, -1.5F, -1.783F, 0.8065F, -1.9343F));

		PartDefinition expanded_flesh_r21 = left_middle_leg_2.addOrReplaceChild("expanded_flesh_r21", CubeListBuilder.create().texOffs(84, 129).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 3.5F, 2.0F, -0.3191F, 0.2106F, -0.2679F));

		PartDefinition left_middle_leg_3 = left_middle_leg_2.addOrReplaceChild("left_middle_leg_3", CubeListBuilder.create().texOffs(84, 75).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 21.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(200, 0).addBox(2.5F, -3.5F, 0.0F, 9.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, 2.0F, 0.0F, 0.0F, 0.0F, 1.1781F));

		PartDefinition expanded_flesh_r22 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r22", CubeListBuilder.create().texOffs(64, 121).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 15.5F, 1.0F, -0.2563F, 0.1704F, -0.2214F));

		PartDefinition expanded_flesh_r23 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r23", CubeListBuilder.create().texOffs(72, 88).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 14.0F, -1.5F, 0.288F, -0.103F, 0.3341F));

		PartDefinition expanded_flesh_r24 = left_middle_leg_3.addOrReplaceChild("expanded_flesh_r24", CubeListBuilder.create().texOffs(0, 127).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 3.0F, 1.5F, -0.1516F, -0.6014F, -0.2217F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.cos(ageInTicks/8)/10;
		float val2 = Mth.cos(ageInTicks/8)/14;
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
		float xRot = headPitch /  ( 90F / (float) Math.PI);
		xRot = xRot * -0.5f;
		this.animateTentacleX(right_front_leg_joint,xRot);
		this.animateTentacleX(right_middle_leg_joint,xRot);
		this.animateTentacleX(left_front_leg_joint,-xRot);
		this.animateTentacleX(left_middle_leg_joint,-xRot);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl2_worker_aquatic_legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}