package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;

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


public class BrotMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Head;
	private final ModelPart Jaw;
	private final ModelPart LeftFang1;
	private final ModelPart LeftFang2;
	private final ModelPart RightFang1;
	private final ModelPart RightFang2;
	private final ModelPart Flesh;
	private final ModelPart Tongue;
	private final ModelPart TongueSeg2;
	private final ModelPart TongueSeg3;
	private final ModelPart TongueSeg4;
	private final ModelPart TongueSeg5;
	private final ModelPart crown1;
	private final ModelPart crown2;
	private final ModelPart Lungs;
	private final ModelPart lung1;
	private final ModelPart lung2;
	private final ModelPart RightFrontJoint;
	private final ModelPart RightFront;
	private final ModelPart RightFrontSeg1;
	private final ModelPart RightFrontSeg2;
	private final ModelPart RightFrontSeg2Fungus;
	private final ModelPart LeftBackJoint;
	private final ModelPart LeftBack;
	private final ModelPart LeftBackFungus;
	private final ModelPart LeftBackForLegJoint;
	private final ModelPart LeftFrontSeg;
	private final ModelPart LeftBackSeg3;

	public BrotMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Head = this.segment.getChild("Head");
		this.Jaw = this.Head.getChild("Jaw");
		this.LeftFang1 = this.Jaw.getChild("LeftFang1");
		this.LeftFang2 = this.Jaw.getChild("LeftFang2");
		this.RightFang1 = this.Jaw.getChild("RightFang1");
		this.RightFang2 = this.Jaw.getChild("RightFang2");
		this.Flesh = this.Jaw.getChild("Flesh");
		this.Tongue = this.Head.getChild("Tongue");
		this.TongueSeg2 = this.Tongue.getChild("TongueSeg2");
		this.TongueSeg3 = this.TongueSeg2.getChild("TongueSeg3");
		this.TongueSeg4 = this.TongueSeg3.getChild("TongueSeg4");
		this.TongueSeg5 = this.TongueSeg4.getChild("TongueSeg5");
		this.crown1 = this.Head.getChild("crown1");
		this.crown2 = this.Head.getChild("crown2");
		this.Lungs = this.segment.getChild("Lungs");
		this.lung1 = this.Lungs.getChild("lung1");
		this.lung2 = this.Lungs.getChild("lung2");
		this.RightFrontJoint = this.segment.getChild("RightFrontJoint");
		this.RightFront = this.RightFrontJoint.getChild("RightFront");
		this.RightFrontSeg1 = this.RightFront.getChild("RightFrontSeg1");
		this.RightFrontSeg2 = this.RightFrontSeg1.getChild("RightFrontSeg2");
		this.RightFrontSeg2Fungus = this.RightFrontSeg2.getChild("RightFrontSeg2Fungus");
		this.LeftBackJoint = this.segment.getChild("LeftBackJoint");
		this.LeftBack = this.LeftBackJoint.getChild("LeftBack");
		this.LeftBackFungus = this.LeftBack.getChild("LeftBackFungus");
		this.LeftBackForLegJoint = this.LeftBack.getChild("LeftBackForLegJoint");
		this.LeftFrontSeg = this.LeftBackForLegJoint.getChild("LeftFrontSeg");
		this.LeftBackSeg3 = this.LeftFrontSeg.getChild("LeftBackSeg3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(34, 62).addBox(-4.8931F, -6.2445F, -8.1883F, 10.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4556F, 1.025F, 5.4845F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(116, 7).addBox(-4.2361F, -3.2038F, 1.7895F, 10.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.647F, 4.9594F, -1.9779F));

		PartDefinition LeftFang1 = Jaw.addOrReplaceChild("LeftFang1", CubeListBuilder.create().texOffs(41, 49).addBox(-0.6206F, -1.4659F, -4.2968F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(27, 25).addBox(0.3794F, 1.5341F, -4.2968F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4594F, -3.3837F, 1.9674F, 0.5976F, -0.4309F, -0.4254F));

		PartDefinition FangBlade_r1 = LeftFang1.addOrReplaceChild("FangBlade_r1", CubeListBuilder.create().texOffs(0, 4).addBox(0.0F, -1.5F, -3.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3794F, 0.0341F, -7.7968F, 0.0F, 0.0F, -3.1416F));

		PartDefinition LeftFang2 = Jaw.addOrReplaceChild("LeftFang2", CubeListBuilder.create().texOffs(41, 49).addBox(-1.0F, -1.1667F, -2.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 4).addBox(0.0F, -1.1667F, -9.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4397F, -4.6288F, -6.0168F, 0.7854F, -0.3491F, 0.0F));

		PartDefinition FangDetail_r1 = LeftFang2.addOrReplaceChild("FangDetail_r1", CubeListBuilder.create().texOffs(27, 24).addBox(0.0F, -1.0F, -2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.1667F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition RightFang1 = Jaw.addOrReplaceChild("RightFang1", CubeListBuilder.create().texOffs(41, 49).addBox(-2.7342F, -2.8943F, -1.3016F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-1.7342F, -2.8943F, -8.3016F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(27, 25).addBox(-1.7342F, 0.1057F, -1.3016F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6494F, -0.5533F, -0.1181F, 0.5976F, 0.4309F, 0.4254F));

		PartDefinition RightFang2 = Jaw.addOrReplaceChild("RightFang2", CubeListBuilder.create().texOffs(41, 49).addBox(-1.0F, -1.1667F, -2.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(27, 24).addBox(0.0F, -3.1667F, -2.5F, 0.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9319F, -3.6288F, -6.0168F, 0.7854F, 0.4363F, 0.0F));

		PartDefinition FangBlade_r2 = RightFang2.addOrReplaceChild("FangBlade_r2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -1.5F, -3.5F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.3333F, -6.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Flesh = Jaw.addOrReplaceChild("Flesh", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7639F, -0.3043F, 2.7524F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Tongue = Head.addOrReplaceChild("Tongue", CubeListBuilder.create().texOffs(14, 106).addBox(-2.5F, -0.5F, -7.0F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(0.353F, 2.3452F, 0.3044F, 0.6545F, 0.0F, 0.0F));

		PartDefinition TongueSeg2 = Tongue.addOrReplaceChild("TongueSeg2", CubeListBuilder.create().texOffs(120, 12).addBox(-2.0F, -0.5F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, -6.75F, 0.4363F, 0.0F, 0.0F));

		PartDefinition TongueSeg3 = TongueSeg2.addOrReplaceChild("TongueSeg3", CubeListBuilder.create().texOffs(117, 23).addBox(-2.0F, -0.5F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.5F, -0.6545F, 0.0F, 0.0F));

		PartDefinition TongueSeg4 = TongueSeg3.addOrReplaceChild("TongueSeg4", CubeListBuilder.create().texOffs(122, 0).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition TongueSeg5 = TongueSeg4.addOrReplaceChild("TongueSeg5", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.5F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition crown1 = Head.addOrReplaceChild("crown1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0992F, -5.9969F, -4.0465F, 0.2618F, -0.1309F, -0.5236F));

		PartDefinition Petal4_r1 = crown1.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(-7, 68).addBox(-5.0F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8861F, -0.5245F, 0.0399F, 0.1745F, 0.0F, -0.4363F));

		PartDefinition Petal3_r1 = crown1.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(-7, 54).addBox(-1.0F, -2.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6315F, 1.4073F, 0.0399F, 0.263F, 0.1603F, 0.1693F));

		PartDefinition Petal2_r1 = crown1.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(-7, 68).addBox(-3.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1139F, -0.5245F, -3.9601F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = crown1.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(-7, 61).addBox(-3.0F, 0.0F, -5.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1139F, -0.5245F, 4.0399F, 0.3838F, -0.2129F, 0.4821F));

		PartDefinition crown2 = Head.addOrReplaceChild("crown2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.8939F, -5.9969F, -6.0465F, 0.5094F, 0.0224F, 0.9023F));

		PartDefinition Petal4_r2 = crown2.addOrReplaceChild("Petal4_r2", CubeListBuilder.create().texOffs(-7, 61).addBox(-2.0F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8861F, -0.5245F, 0.0399F, 0.1745F, 0.0F, 0.4363F));

		PartDefinition Petal3_r2 = crown2.addOrReplaceChild("Petal3_r2", CubeListBuilder.create().texOffs(-7, 54).addBox(-6.0F, -2.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6315F, 1.4073F, 0.0399F, 0.263F, -0.1603F, -0.1693F));

		PartDefinition Petal2_r2 = crown2.addOrReplaceChild("Petal2_r2", CubeListBuilder.create().texOffs(-7, 68).addBox(-4.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, -3.9601F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r2 = crown2.addOrReplaceChild("Petal1_r2", CubeListBuilder.create().texOffs(-7, 54).addBox(-4.0F, 0.0F, -5.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, 4.0399F, 0.3838F, 0.2129F, -0.4821F));

		PartDefinition Lungs = segment.addOrReplaceChild("Lungs", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.25F, 1.0F, 1.4835F, 0.0F, 0.0F));

		PartDefinition lung1 = Lungs.addOrReplaceChild("lung1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -1.5F, -4.5F, 9.0F, 3.0F, 15.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(-3.5F, -4.0F, -4.0F, 8.0F, 3.0F, 14.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(3.7696F, -5.9179F, -3.7173F, 0.0553F, -0.0557F, 0.43F));

		PartDefinition lung2 = Lungs.addOrReplaceChild("lung2", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -0.5F, -8.0F, 9.0F, 3.0F, 15.0F, new CubeDeformation(0.0F))
		.texOffs(58, 0).addBox(-4.0F, -3.0F, -7.5F, 8.0F, 3.0F, 14.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-3.8039F, -5.5245F, -1.9637F, -0.0502F, -0.0603F, -0.5173F));

		PartDefinition RightFrontJoint = segment.addOrReplaceChild("RightFrontJoint", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.7605F, 1.6597F, 1.9073F, 0.7209F, 0.544F, 1.0385F));

		PartDefinition RightFront = RightFrontJoint.addOrReplaceChild("RightFront", CubeListBuilder.create().texOffs(33, 1).addBox(-2.0F, -2.0F, -12.5F, 4.0F, 4.0F, 17.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.9599F, 0.3491F));

		PartDefinition RightFrontSeg1 = RightFront.addOrReplaceChild("RightFrontSeg1", CubeListBuilder.create().texOffs(0, 113).addBox(-1.5F, -1.75F, -3.0F, 3.0F, 15.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, -12.5F));

		PartDefinition RightFrontSeg2 = RightFrontSeg1.addOrReplaceChild("RightFrontSeg2", CubeListBuilder.create().texOffs(38, 106).addBox(-1.5095F, -1.0F, -1.5F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 13.25F, -1.5F, 0.3927F, 0.0F, 0.0F));

		PartDefinition RightFrontSeg2Fungus = RightFrontSeg2.addOrReplaceChild("RightFrontSeg2Fungus", CubeListBuilder.create(), PartPose.offset(-2.2988F, 8.2511F, 0.7451F));

		PartDefinition Fungus_r1 = RightFrontSeg2Fungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 54).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5593F, -5.2108F, 0.8975F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = RightFrontSeg2Fungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r3 = RightFrontSeg2Fungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 68).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.678F, 0.6324F, 1.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = RightFrontSeg2Fungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 54).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition LeftBackJoint = segment.addOrReplaceChild("LeftBackJoint", CubeListBuilder.create(), PartPose.offsetAndRotation(5.0263F, 1.9199F, 0.9361F, -0.3442F, -0.0594F, -1.255F));

		PartDefinition LeftBack = LeftBackJoint.addOrReplaceChild("LeftBack", CubeListBuilder.create().texOffs(35, 3).addBox(-2.0F, -2.0F, -4.5F, 4.0F, 4.0F, 15.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.9419F, 0.8785F, 0.2164F));

		PartDefinition LeftBackFungus = LeftBack.addOrReplaceChild("LeftBackFungus", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0856F, 0.2409F, 3.7164F, -1.6144F, 0.0F, 0.0F));

		PartDefinition Fungus_r5 = LeftBackFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 54).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r6 = LeftBackFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 61).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r7 = LeftBackFungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(-7, 68).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r8 = LeftBackFungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(-7, 54).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition LeftBackForLegJoint = LeftBack.addOrReplaceChild("LeftBackForLegJoint", CubeListBuilder.create(), PartPose.offset(0.0F, 0.1359F, 9.5577F));

		PartDefinition LeftFrontSeg = LeftBackForLegJoint.addOrReplaceChild("LeftFrontSeg", CubeListBuilder.create().texOffs(0, 113).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 15.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.7925F, 0.0F, 0.0F));

		PartDefinition LeftBackSeg3 = LeftFrontSeg.addOrReplaceChild("LeftBackSeg3", CubeListBuilder.create().texOffs(38, 106).addBox(-1.4905F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 13.5F, -1.0F, -1.4399F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/5)/4;
		float val2 = Mth.cos(ageInTicks/4)/6;
		float val3 = Mth.sin(ageInTicks/5)/6;
		float val4 = Mth.cos(ageInTicks/6)/5;
		animateTentacleX(Tongue,val1);
		animateTentacleX(TongueSeg2,val1);
		animateTentacleX(TongueSeg3,val1);
		animateTentacleX(TongueSeg4,val1);
		animateTentacleX(TongueSeg5,val1);
		animateTentacleX(LeftFang1,val2);
		animateTentacleX(LeftFang2,val3);
		animateTentacleX(RightFang1,val4);
		animateTentacleX(RightFang2,val2);
		animateTentacleY(RightFrontJoint,val3);
		animateTentacleZ(LeftBackJoint,val2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}