package com.Harbinger.Spore.Client.Models.MatriarchBits.Others;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Sinker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SinkerModel<T extends Sinker> extends EntityModel<T> implements TentacledModel {
	private final ModelPart body;
	private final ModelPart bulbBase;
	private final ModelPart bulb;
	private final ModelPart chunks;
	private final ModelPart arms;
	private final ModelPart Joint1;
	private final ModelPart arm1;
	private final ModelPart arm1Seg1;
	private final ModelPart arm1Seg2;
	private final ModelPart Joint2;
	private final ModelPart arm2;
	private final ModelPart arm2Seg1;
	private final ModelPart arm2Seg2;
	private final ModelPart Joint3;
	private final ModelPart arm3;
	private final ModelPart arm3Seg1;
	private final ModelPart arm3Seg2;
	private final ModelPart Joint4;
	private final ModelPart arm4;
	private final ModelPart arm4Seg1;
	private final ModelPart arm4Seg2;
	private final ModelPart Joint5;
	private final ModelPart arm5;
	private final ModelPart arm5Seg1;
	private final ModelPart arm5Seg2;
	private final ModelPart Joint6;
	private final ModelPart arm6;
	private final ModelPart arm6Seg1;
	private final ModelPart arm6Seg2;
	private final ModelPart tumors;
	private final ModelPart tumors2;

	public SinkerModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.body = root.getChild("body");
		this.bulbBase = this.body.getChild("bulbBase");
		this.bulb = this.bulbBase.getChild("bulb");
		this.chunks = this.bulbBase.getChild("chunks");
		this.arms = this.bulbBase.getChild("arms");
		this.Joint1 = this.arms.getChild("Joint1");
		this.arm1 = this.Joint1.getChild("arm1");
		this.arm1Seg1 = this.arm1.getChild("arm1Seg1");
		this.arm1Seg2 = this.arm1Seg1.getChild("arm1Seg2");
		this.Joint2 = this.arms.getChild("Joint2");
		this.arm2 = this.Joint2.getChild("arm2");
		this.arm2Seg1 = this.arm2.getChild("arm2Seg1");
		this.arm2Seg2 = this.arm2Seg1.getChild("arm2Seg2");
		this.Joint3 = this.arms.getChild("Joint3");
		this.arm3 = this.Joint3.getChild("arm3");
		this.arm3Seg1 = this.arm3.getChild("arm3Seg1");
		this.arm3Seg2 = this.arm3Seg1.getChild("arm3Seg2");
		this.Joint4 = this.arms.getChild("Joint4");
		this.arm4 = this.Joint4.getChild("arm4");
		this.arm4Seg1 = this.arm4.getChild("arm4Seg1");
		this.arm4Seg2 = this.arm4Seg1.getChild("arm4Seg2");
		this.Joint5 = this.arms.getChild("Joint5");
		this.arm5 = this.Joint5.getChild("arm5");
		this.arm5Seg1 = this.arm5.getChild("arm5Seg1");
		this.arm5Seg2 = this.arm5Seg1.getChild("arm5Seg2");
		this.Joint6 = this.arms.getChild("Joint6");
		this.arm6 = this.Joint6.getChild("arm6");
		this.arm6Seg1 = this.arm6.getChild("arm6Seg1");
		this.arm6Seg2 = this.arm6Seg1.getChild("arm6Seg2");
		this.tumors = this.body.getChild("tumors");
		this.tumors2 = this.body.getChild("tumors2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -16.0F, -9.0F, 18.0F, 16.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(0, 34).addBox(-8.0F, -32.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(48, 66).addBox(9.0F, -16.0F, 0.0F, 3.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(54, 66).addBox(8.0F, -32.0F, 0.0F, 3.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(45, 66).addBox(-12.0F, -16.0F, 0.0F, 3.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(51, 66).addBox(-11.0F, -32.0F, 0.0F, 3.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bulbBase = body.addOrReplaceChild("bulbBase", CubeListBuilder.create(), PartPose.offset(0.0F, -32.0F, 0.0F));

		PartDefinition bulb = bulbBase.addOrReplaceChild("bulb", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tumor_r1 = bulb.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(90, 58).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -18.0F, -3.0F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r2 = bulb.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, 8.0F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r3 = bulb.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(90, 58).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1798F, -10.5868F, -2.7735F, -0.6981F, 0.0F, -1.0472F));

		PartDefinition cube_r1 = bulb.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(64, 34).addBox(0.0F, -6.0F, -7.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -18.0F, 7.0F, -0.8264F, 0.1315F, -2.3799F));

		PartDefinition cube_r2 = bulb.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(64, 34).addBox(0.0F, -6.0F, -7.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -12.0F, -1.0F, -0.8264F, 0.1315F, -2.3799F));

		PartDefinition cube_r3 = bulb.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(64, 34).addBox(0.0F, -6.0F, -7.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, -21.0F, -1.0F, -0.8703F, 0.3052F, -2.5808F));

		PartDefinition cube_r4 = bulb.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(64, 34).addBox(-6.0F, -12.0F, -7.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -21.0F, -1.0F, -0.9226F, 0.8352F, -2.2092F));

		PartDefinition cube_r5 = bulb.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(64, 34).addBox(-6.0F, -12.0F, -7.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.0F, -1.0F, -0.8316F, 0.5715F, -1.6758F));

		PartDefinition cube_r6 = bulb.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(64, 34).addBox(-6.0F, -12.0F, -7.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.8064F, 0.5601F, 0.4151F));

		PartDefinition chunks = bulbBase.addOrReplaceChild("chunks", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chunks.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(48, 82).addBox(-1.0F, -6.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0F, 4.0F, 2.0F, 0.1472F, -0.4904F, -0.3096F));

		PartDefinition cube_r8 = chunks.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(48, 82).addBox(-1.0F, -6.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 3.0F, -3.0F, 0.2936F, -0.2247F, -0.5932F));

		PartDefinition cube_r9 = chunks.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(48, 82).addBox(-1.0F, -6.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 0.0F, -2.0F, 0.3064F, -0.028F, 0.3984F));

		PartDefinition cube_r10 = chunks.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(48, 82).addBox(-1.0F, -6.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.0F, -5.0F, 1.7109F, 0.9116F, 1.8571F));

		PartDefinition cube_r11 = chunks.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(48, 82).addBox(-1.0F, -6.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -5.0F, 0.695F, -0.327F, -0.1518F));

		PartDefinition cube_r12 = chunks.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(48, 82).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, 4.0F, -1.0F, -0.1472F, -0.4904F, 0.3096F));

		PartDefinition cube_r13 = chunks.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(48, 82).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 3.0F, 4.0F, -0.2936F, -0.2247F, 0.5932F));

		PartDefinition cube_r14 = chunks.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(48, 82).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 3.0F, -0.3064F, -0.028F, -0.3984F));

		PartDefinition cube_r15 = chunks.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(48, 82).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.0F, 6.0F, -1.7109F, 0.9116F, -1.8571F));

		PartDefinition cube_r16 = chunks.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(48, 82).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 6.0F, -0.695F, -0.327F, 0.1518F));

		PartDefinition arms = bulbBase.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Joint1 = arms.addOrReplaceChild("Joint1", CubeListBuilder.create(), PartPose.offset(9.0F, 0.0F, 0.0F));

		PartDefinition arm1 = Joint1.addOrReplaceChild("arm1", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm1Seg1 = arm1.addOrReplaceChild("arm1Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6981F));

		PartDefinition arm1Seg2 = arm1Seg1.addOrReplaceChild("arm1Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.48F));

		PartDefinition Joint2 = arms.addOrReplaceChild("Joint2", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0F, 2.0F, 3.0F, 0.0F, -3.0107F, 0.0F));

		PartDefinition arm2 = Joint2.addOrReplaceChild("arm2", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm2Seg1 = arm2.addOrReplaceChild("arm2Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition arm2Seg2 = arm2Seg1.addOrReplaceChild("arm2Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Joint3 = arms.addOrReplaceChild("Joint3", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0F, 2.0F, -6.0F, 0.0F, 1.9635F, 0.0F));

		PartDefinition arm3 = Joint3.addOrReplaceChild("arm3", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm3Seg1 = arm3.addOrReplaceChild("arm3Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition arm3Seg2 = arm3Seg1.addOrReplaceChild("arm3Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Joint4 = arms.addOrReplaceChild("Joint4", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 2.0F, -6.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition arm4 = Joint4.addOrReplaceChild("arm4", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm4Seg1 = arm4.addOrReplaceChild("arm4Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition arm4Seg2 = arm4Seg1.addOrReplaceChild("arm4Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Joint5 = arms.addOrReplaceChild("Joint5", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 2.0F, 7.0F, 0.0F, -0.8727F, 0.0F));

		PartDefinition arm5 = Joint5.addOrReplaceChild("arm5", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm5Seg1 = arm5.addOrReplaceChild("arm5Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition arm5Seg2 = arm5Seg1.addOrReplaceChild("arm5Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Joint6 = arms.addOrReplaceChild("Joint6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 2.0F, 7.0F, 0.0F, -1.9199F, 0.0F));

		PartDefinition arm6 = Joint6.addOrReplaceChild("arm6", CubeListBuilder.create().texOffs(102, 0).addBox(-1.0F, -17.0F, -2.0F, 3.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition arm6Seg1 = arm6.addOrReplaceChild("arm6Seg1", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -17.0F, -1.5F, 3.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition arm6Seg2 = arm6Seg1.addOrReplaceChild("arm6Seg2", CubeListBuilder.create().texOffs(72, 0).addBox(-1.0F, -17.0F, -1.0F, 3.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition tumors = body.addOrReplaceChild("tumors", CubeListBuilder.create(), PartPose.offsetAndRotation(1.3535F, -22.8178F, -7.9822F, -0.829F, 0.0F, 0.0F));

		PartDefinition Tumor_r4 = tumors.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(93, 61).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2252F, -0.3659F, -1.2435F, 1.3008F, 0.2365F, 0.5037F));

		PartDefinition Tumor_r5 = tumors.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(93, 61).addBox(-3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3535F, 2.3178F, -2.0178F, 0.5672F, 0.48F, 0.0F));

		PartDefinition Tumor_r6 = tumors.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6465F, 3.8178F, -1.0178F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r7 = tumors.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(92, 60).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3965F, 5.8178F, -4.0178F, -0.4531F, 0.272F, 1.5514F));

		PartDefinition Tumor_r8 = tumors.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3535F, 2.8178F, -2.0178F, -0.3927F, -0.4363F, 0.0F));

		PartDefinition Tumor_r9 = tumors.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(90, 58).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6465F, 3.8178F, -0.0178F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r10 = tumors.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3535F, 3.8178F, -2.0178F, -0.3927F, 0.4363F, 0.0F));

		PartDefinition Tumor_r11 = tumors.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(90, 58).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1737F, 3.231F, 2.2087F, -0.6981F, 0.0F, -1.0472F));

		PartDefinition tumors2 = body.addOrReplaceChild("tumors2", CubeListBuilder.create(), PartPose.offset(1.3535F, -15.8178F, 9.0178F));

		PartDefinition Tumor_r12 = tumors2.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(93, 61).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2252F, -0.3659F, -1.2435F, 1.3008F, 0.2365F, 0.5037F));

		PartDefinition Tumor_r13 = tumors2.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(93, 61).addBox(-3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3535F, 2.3178F, -2.0178F, 0.5672F, 0.48F, 0.0F));

		PartDefinition Tumor_r14 = tumors2.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6465F, 3.8178F, -1.0178F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r15 = tumors2.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(92, 60).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3965F, 5.8178F, -4.0178F, -0.4531F, 0.272F, 1.5514F));

		PartDefinition Tumor_r16 = tumors2.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3535F, 2.8178F, -2.0178F, -0.3927F, -0.4363F, 0.0F));

		PartDefinition Tumor_r17 = tumors2.addOrReplaceChild("Tumor_r17", CubeListBuilder.create().texOffs(90, 58).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6465F, 3.8178F, -0.0178F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r18 = tumors2.addOrReplaceChild("Tumor_r18", CubeListBuilder.create().texOffs(93, 61).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3535F, 3.8178F, -2.0178F, -0.3927F, 0.4363F, 0.0F));

		PartDefinition Tumor_r19 = tumors2.addOrReplaceChild("Tumor_r19", CubeListBuilder.create().texOffs(90, 58).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1737F, 3.231F, 2.2087F, -0.6981F, 0.0F, -1.0472F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/6)/7;
		float val2 = Mth.cos(ageInTicks/7)/5;
        animateTumor(tumors,val2);
		animateTumor(tumors2,val1);
		animateTentacleX(bulbBase,Mth.sin(ageInTicks/7)/10);
		animateTentacleZ(bulbBase,Mth.cos(ageInTicks/6)/11);
		animateTentacleY(bulbBase,Mth.sin(ageInTicks/8)/12);
		float arms = 0.03f * entity.getSinkData();
		animateTentacleZ(arm1,arms);
		animateTentacleZ(arm1Seg1,arms);
		animateTentacleZ(arm1Seg2,arms);
		animateTentacleZ(arm2,arms);
		animateTentacleZ(arm2Seg1,arms);
		animateTentacleZ(arm2Seg2,arms);
		animateTentacleZ(arm3,arms);
		animateTentacleZ(arm3Seg1,arms);
		animateTentacleZ(arm3Seg2,arms);
		animateTentacleZ(arm4,arms);
		animateTentacleZ(arm4Seg1,arms);
		animateTentacleZ(arm4Seg2,arms);
		animateTentacleZ(arm5,arms);
		animateTentacleZ(arm5Seg1,arms);
		animateTentacleZ(arm5Seg2,arms);
		animateTentacleZ(arm6,arms);
		animateTentacleZ(arm6Seg1,arms);
		animateTentacleZ(arm6Seg2,arms);
		animateTentacleZ(arm1Seg1,arms);
		animateTentacleZ(arm1Seg2,arms);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}