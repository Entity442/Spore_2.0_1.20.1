package com.Harbinger.Spore.Client.Models.MatriarchBits.Others;

import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Cradle;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;


public class CradleModel<T extends Cradle> extends EntityModel<T> implements TentacledModel{
	private final ModelPart cradle;
	private final ModelPart middlebody;
	private final ModelPart calcifiedbodies;
	private final ModelPart body2;
	private final ModelPart body;
	private final ModelPart fungus;
	private final ModelPart acidsacks;
	private final ModelPart biomassgrowths;
	private final ModelPart biomassgrowth;
	private final ModelPart biomassgrowth3;
	private final ModelPart maw;
	private final ModelPart mawfungus;
	private final ModelPart mawbiomass;
	private final ModelPart mawcalcifiedbody;
	private final ModelPart mawacidsacks;
	private final ModelPart mawbrain;
	private final ModelPart mawbrain2;
	private final ModelPart petals;
	private final ModelPart petal;
	private final ModelPart Brain5;
	private final ModelPart petal2;
	private final ModelPart Brain6;
	private final ModelPart Brain4;
	private final ModelPart petal3;
	private final ModelPart Brain3;
	private final ModelPart petal4;
	private final ModelPart Brain8;
	private final ModelPart minorpetals;
	private final ModelPart base;

	public CradleModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.cradle = root.getChild("cradle");
		this.middlebody = this.cradle.getChild("middlebody");
		this.calcifiedbodies = this.middlebody.getChild("calcifiedbodies");
		this.body2 = this.calcifiedbodies.getChild("body2");
		this.body = this.calcifiedbodies.getChild("body");
		this.fungus = this.middlebody.getChild("fungus");
		this.acidsacks = this.middlebody.getChild("acidsacks");
		this.biomassgrowths = this.middlebody.getChild("biomassgrowths");
		this.biomassgrowth = this.biomassgrowths.getChild("biomassgrowth");
		this.biomassgrowth3 = this.biomassgrowths.getChild("biomassgrowth3");
		this.maw = this.middlebody.getChild("maw");
		this.mawfungus = this.maw.getChild("mawfungus");
		this.mawbiomass = this.maw.getChild("mawbiomass");
		this.mawcalcifiedbody = this.maw.getChild("mawcalcifiedbody");
		this.mawacidsacks = this.maw.getChild("mawacidsacks");
		this.mawbrain = this.maw.getChild("mawbrain");
		this.mawbrain2 = this.maw.getChild("mawbrain2");
		this.petals = this.maw.getChild("petals");
		this.petal = this.petals.getChild("petal");
		this.Brain5 = this.petal.getChild("Brain5");
		this.petal2 = this.petals.getChild("petal2");
		this.Brain6 = this.petal2.getChild("Brain6");
		this.Brain4 = this.petal2.getChild("Brain4");
		this.petal3 = this.petals.getChild("petal3");
		this.Brain3 = this.petal3.getChild("Brain3");
		this.petal4 = this.petals.getChild("petal4");
		this.Brain8 = this.petal4.getChild("Brain8");
		this.minorpetals = this.petals.getChild("minorpetals");
		this.base = this.cradle.getChild("base");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition cradle = partdefinition.addOrReplaceChild("cradle", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition middlebody = cradle.addOrReplaceChild("middlebody", CubeListBuilder.create(), PartPose.offset(0.0F, -9.8F, 0.0F));

		PartDefinition cube_r1 = middlebody.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 192).addBox(-2.0F, -14.0F, -2.0F, 6.0F, 19.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -1.6F, 5.7F, -0.0287F, -1.0207F, 0.2153F));

		PartDefinition cube_r2 = middlebody.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(180, 60).addBox(0.0F, -24.0F, -2.0F, 6.0F, 26.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 1.3F, -1.3F, 0.1142F, -1.3601F, -0.1195F));

		PartDefinition cube_r3 = middlebody.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(190, 0).addBox(-2.0F, -17.0F, -2.0F, 8.0F, 19.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 1.3F, -6.3F, -0.2888F, -1.1089F, 0.2143F));

		PartDefinition cube_r4 = middlebody.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(190, 24).addBox(-5.0F, -14.0F, -2.0F, 9.0F, 16.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3F, 1.3F, -9.9F, -0.0565F, 0.4252F, 0.1079F));

		PartDefinition cube_r5 = middlebody.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 182).addBox(-5.0F, -20.0F, -3.0F, 6.0F, 22.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 1.3F, -9.9F, -0.1047F, 0.6981F, 0.0F));

		PartDefinition cube_r6 = middlebody.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(50, 143).addBox(-1.0F, -24.0F, 1.0F, 11.0F, 24.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, 4.9F, 7.5F, 0.293F, 0.3659F, 0.093F));

		PartDefinition cube_r7 = middlebody.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -29.0F, -9.0F, 19.0F, 29.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0026F, 0.1003F, 0.0001F));

		PartDefinition calcifiedbodies = middlebody.addOrReplaceChild("calcifiedbodies", CubeListBuilder.create(), PartPose.offset(6.2F, -23.5F, 5.9F));

		PartDefinition body2 = calcifiedbodies.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offset(-1.7F, 10.0F, 2.0F));

		PartDefinition left_leg_r1 = body2.addOrReplaceChild("left_leg_r1", CubeListBuilder.create().texOffs(222, 235).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8F, 17.2F, -1.9F, -0.1571F, 0.1047F, -0.192F));

		PartDefinition head_r1 = body2.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(158, 194).addBox(-4.0F, -12.5F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.8F, -0.3585F, 0.3226F, -0.1614F));

		PartDefinition right_arm_r1 = body2.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(234, 202).addBox(-8.0F, -4.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.5F, -0.1922F, 0.0514F, 0.0947F));

		PartDefinition left_arm_r1 = body2.addOrReplaceChild("left_arm_r1", CubeListBuilder.create().texOffs(236, 124).addBox(4.0F, -4.5F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 0.0F, -0.8F, -0.2656F, 0.1134F, -0.0487F));

		PartDefinition body_r1 = body2.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(134, 195).addBox(-4.0F, -4.5F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2741F, 0.2162F, -0.2622F));

		PartDefinition body = calcifiedbodies.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(-4.4F, 29.5F, -16.9F));

		PartDefinition left_leg_r2 = body.addOrReplaceChild("left_leg_r2", CubeListBuilder.create().texOffs(206, 231).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, -0.9F, 0.7F, 0.1205F, -0.4092F, -0.1083F));

		PartDefinition right_leg_r1 = body.addOrReplaceChild("right_leg_r1", CubeListBuilder.create().texOffs(22, 233).addBox(-4.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6F, -0.5F, -1.3F, -0.1597F, -0.3728F, 0.0788F));

		PartDefinition left_arm_r2 = body.addOrReplaceChild("left_arm_r2", CubeListBuilder.create().texOffs(230, 219).addBox(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, 0.0F, 4.6F, 0.0688F, 0.0709F, -0.0126F));

		PartDefinition body_r2 = body.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(106, 209).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1F, 0.0F, -1.1F, -0.1396F, -0.2618F, 0.0F));

		PartDefinition right_arm_r2 = body.addOrReplaceChild("right_arm_r2", CubeListBuilder.create().texOffs(234, 186).addBox(-8.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0043F, 0.2467F, 0.2481F));

		PartDefinition fungus = middlebody.addOrReplaceChild("fungus", CubeListBuilder.create(), PartPose.offset(2.6F, -47.1F, 0.2F));

		PartDefinition cube_r8 = fungus.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.4F, 26.2F, 10.0F, -0.264F, 0.0077F, -0.1011F));

		PartDefinition cube_r9 = fungus.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.9F, 24.7F, -7.3F, 0.192F, 0.0698F, 0.0F));

		PartDefinition cube_r10 = fungus.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.4F, 22.0F, -7.3F, 0.1193F, -0.0683F, -0.2099F));

		PartDefinition cube_r11 = fungus.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.7F, 19.2F, -8.4F, 0.2621F, -0.0175F, -0.0175F));

		PartDefinition cube_r12 = fungus.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4F, 22.3F, -0.2F, 0.0687F, 0.1828F, 0.1842F));

		PartDefinition cube_r13 = fungus.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4F, 20.5F, 2.0F, -0.0683F, -0.1644F, 0.2007F));

		PartDefinition acidsacks = middlebody.addOrReplaceChild("acidsacks", CubeListBuilder.create(), PartPose.offset(9.1F, -19.0F, 6.6F));

		PartDefinition cube_r14 = acidsacks.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(111, 240).addBox(-6.0F, -7.0F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.2F, 9.2F, -10.3F, 0.2579F, 1.2148F, 0.0971F));

		PartDefinition cube_r15 = acidsacks.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(111, 240).addBox(-6.0F, -7.0F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, 14.9F, -17.4F, 0.149F, -0.0949F, -0.0142F));

		PartDefinition cube_r16 = acidsacks.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(111, 240).addBox(-6.0F, -7.0F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.5534F, -1.2746F, 2.7068F));

		PartDefinition biomassgrowths = middlebody.addOrReplaceChild("biomassgrowths", CubeListBuilder.create(), PartPose.offset(0.0F, 9.8F, 0.0F));

		PartDefinition biomassgrowth = biomassgrowths.addOrReplaceChild("biomassgrowth", CubeListBuilder.create(), PartPose.offset(-8.8F, -30.2F, -1.0F));

		PartDefinition cube_r17 = biomassgrowth.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(52, 216).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2F, 3.4F, -1.3F, 0.3835F, -0.1415F, -0.1873F));

		PartDefinition cube_r18 = biomassgrowth.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(216, 12).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3316F, 0.3316F, 0.1222F));

		PartDefinition biomassgrowth3 = biomassgrowths.addOrReplaceChild("biomassgrowth3", CubeListBuilder.create(), PartPose.offset(7.8F, -27.5F, -9.8F));

		PartDefinition cube_r19 = biomassgrowth3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(206, 219).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 1.4F, -0.1F, -0.4112F, -0.1738F, 0.2048F));

		PartDefinition cube_r20 = biomassgrowth3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(218, 24).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2383F, 0.2207F, 0.0012F));

		PartDefinition maw = middlebody.addOrReplaceChild("maw", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.35F, -25.45F, 2.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r21 = maw.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(24, 221).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.75F, -17.05F, 0.4F, 0.1217F, -0.3424F, -0.204F));

		PartDefinition cube_r22 = maw.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 72).addBox(-3.0F, -26.0F, -7.0F, 13.0F, 32.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 0.0F, 0.0F, -0.3107F, 0.266F, -0.1704F));

		PartDefinition mawfungus = maw.addOrReplaceChild("mawfungus", CubeListBuilder.create(), PartPose.offset(-8.55F, -11.05F, 5.2F));

		PartDefinition cube_r23 = mawfungus.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, 5.7F, 6.1F, -0.6735F, -0.122F, 0.0346F));

		PartDefinition cube_r24 = mawfungus.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0F, -4.7F, -8.15F, -0.0088F, 0.1727F, 0.0067F));

		PartDefinition cube_r25 = mawfungus.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5F, -10.6F, -7.0F, 0.1391F, 0.0719F, 0.0013F));

		PartDefinition cube_r26 = mawfungus.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -2.5F, -0.1236F, 0.1305F, -0.2593F));

		PartDefinition cube_r27 = mawfungus.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(208, 167).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1236F, 0.1305F, -0.2593F));

		PartDefinition mawbiomass = maw.addOrReplaceChild("mawbiomass", CubeListBuilder.create(), PartPose.offset(1.45F, -8.85F, -6.0F));

		PartDefinition cube_r28 = mawbiomass.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(212, 128).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8F, 4.1F, -1.4F, 0.0635F, -0.1172F, 0.1446F));

		PartDefinition cube_r29 = mawbiomass.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(216, 0).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7F, -0.1F, -0.7F, 0.0119F, -0.3398F, 0.1605F));

		PartDefinition cube_r30 = mawbiomass.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(212, 140).addBox(-5.0F, -6.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.9F, -1.2F, 0.0709F, -0.1469F, -0.1832F));

		PartDefinition mawcalcifiedbody = maw.addOrReplaceChild("mawcalcifiedbody", CubeListBuilder.create(), PartPose.offset(7.55F, 1.95F, 3.9F));

		PartDefinition left_leg_r3 = mawcalcifiedbody.addOrReplaceChild("left_leg_r3", CubeListBuilder.create().texOffs(236, 140).addBox(0.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.2F, -2.4F, 2.1F, -0.4208F, -0.1669F, 0.2268F));

		PartDefinition body_r3 = mawcalcifiedbody.addOrReplaceChild("body_r3", CubeListBuilder.create().texOffs(0, 210).addBox(-4.0F, -24.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.4F, -1.6F, 0.5F, -0.3721F, 0.1657F, 0.2588F));

		PartDefinition left_arm_r3 = mawcalcifiedbody.addOrReplaceChild("left_arm_r3", CubeListBuilder.create().texOffs(84, 235).addBox(4.0F, -24.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4631F, 0.3355F, -0.483F));

		PartDefinition mawacidsacks = maw.addOrReplaceChild("mawacidsacks", CubeListBuilder.create(), PartPose.offset(6.95F, -11.45F, -0.8F));

		PartDefinition cube_r31 = mawacidsacks.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(111, 240).addBox(-6.0F, -7.0F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.025F, 12.475F, 2.85F, -3.1111F, 0.991F, 2.8703F));

		PartDefinition cube_r32 = mawacidsacks.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(111, 240).addBox(-6.0F, -7.0F, -3.0F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0683F, -0.7148F, 0.3219F));

		PartDefinition mawbrain = maw.addOrReplaceChild("mawbrain", CubeListBuilder.create().texOffs(24, 208).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(230, 62).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(226, 36).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.9065F, -20.5021F, -2.5768F, -1.2006F, 0.3678F, -0.2699F));

		PartDefinition mawbrain2 = maw.addOrReplaceChild("mawbrain2", CubeListBuilder.create().texOffs(202, 72).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(224, 98).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(84, 222).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.0065F, -16.5021F, 10.0232F, 2.1069F, 0.6945F, -2.7499F));

		PartDefinition petals = maw.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.offset(6.25F, -4.75F, -7.4F));

		PartDefinition petal = petals.addOrReplaceChild("petal", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.4F, -20.0F, 6.4F, -0.3665F, 0.192F, -0.1745F));

		PartDefinition cube_r33 = petal.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(150, 119).addBox(-5.0F, -4.0F, -9.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -3.275F, -14.4F, -0.3967F, -0.745F, 0.2767F));

		PartDefinition cube_r34 = petal.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(72, 0).addBox(-9.0F, -4.0F, -14.0F, 18.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, -0.2793F, 0.0F, 0.0F));

		PartDefinition Brain5 = petal.addOrReplaceChild("Brain5", CubeListBuilder.create().texOffs(206, 152).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(106, 225).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(0, 226).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(1.0743F, 1.6213F, -2.7295F, -0.7685F, -0.392F, 0.2283F));

		PartDefinition petal2 = petals.addOrReplaceChild("petal2", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3F, -17.875F, 16.2F, -2.8159F, 1.1821F, -2.4871F));

		PartDefinition cube_r35 = petal2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(154, 45).addBox(-5.0F, -4.0F, -9.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -3.275F, -14.4F, -0.3967F, -0.745F, 0.2767F));

		PartDefinition cube_r36 = petal2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(72, 23).addBox(-9.0F, -4.0F, -14.0F, 18.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, -0.2793F, 0.0F, 0.0F));

		PartDefinition Brain6 = petal2.addOrReplaceChild("Brain6", CubeListBuilder.create().texOffs(202, 59).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(178, 223).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(156, 223).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(1.7575F, -0.2523F, -4.5085F, -0.5831F, -0.513F, 0.3938F));

		PartDefinition Brain4 = petal2.addOrReplaceChild("Brain4", CubeListBuilder.create().texOffs(206, 206).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(48, 228).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(224, 85).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.8549F, -1.0312F, -9.7171F, -0.3059F, 0.0156F, 0.008F));

		PartDefinition petal3 = petals.addOrReplaceChild("petal3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9F, -18.5F, 12.0F, -0.8785F, -1.2154F, 0.6798F));

		PartDefinition cube_r37 = petal3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(130, 143).addBox(-5.0F, -4.0F, -9.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -3.275F, -14.4F, -0.3967F, -0.745F, 0.2767F));

		PartDefinition cube_r38 = petal3.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(56, 72).addBox(-9.0F, -4.0F, -14.0F, 18.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, -0.2793F, 0.0F, 0.0F));

		PartDefinition Brain3 = petal3.addOrReplaceChild("Brain3", CubeListBuilder.create().texOffs(206, 193).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(226, 111).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(226, 173).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.3463F, 1.7873F, -2.5821F, -0.8409F, 0.0655F, 0.302F));

		PartDefinition petal4 = petals.addOrReplaceChild("petal4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.95F, -15.8F, 19.1F, 3.1097F, -0.3714F, 3.0613F));

		PartDefinition cube_r39 = petal4.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(86, 143).addBox(-5.0F, -4.0F, -9.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -3.275F, -14.4F, -0.3967F, -0.745F, 0.2767F));

		PartDefinition cube_r40 = petal4.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(80, 46).addBox(-9.0F, -4.0F, -14.0F, 18.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.3F, -0.2793F, 0.0F, 0.0F));

		PartDefinition Brain8 = petal4.addOrReplaceChild("Brain8", CubeListBuilder.create().texOffs(78, 209).addBox(-2.8333F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(230, 49).addBox(0.6667F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F))
		.texOffs(130, 224).addBox(-3.8333F, -2.5F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.3968F, -2.2025F, -11.3218F, -0.2805F, -0.4105F, 0.0441F));

		PartDefinition minorpetals = petals.addOrReplaceChild("minorpetals", CubeListBuilder.create(), PartPose.offset(-4.1F, -20.775F, 14.5F));

		PartDefinition cube_r41 = minorpetals.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(146, 15).addBox(-9.0023F, -4.7037F, -6.4662F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -1.0F, 5.6F, -2.8886F, 0.3524F, 0.3186F));

		PartDefinition cube_r42 = minorpetals.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(146, 30).addBox(-5.0F, -10.0F, 6.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.4F, -1.0F, -17.5F, -0.462F, 0.2291F, 0.5051F));

		PartDefinition cube_r43 = minorpetals.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(146, 0).addBox(-5.0F, -4.0F, -9.0F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2F, -1.0F, -10.4F, -1.3243F, -0.8994F, 0.8594F));

		PartDefinition cube_r44 = minorpetals.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 167).addBox(-9.0023F, -4.7037F, -6.4662F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9F, -1.3F, 1.7F, -1.566F, 1.4034F, 0.7855F));

		PartDefinition base = cradle.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 46).addBox(-9.0F, -7.7F, -1.7F, 22.0F, 8.0F, 18.0F, new CubeDeformation(0.0F))
		.texOffs(24, 192).addBox(-13.5F, -4.7F, -28.2F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.3F, -6.3F));

		PartDefinition cube_r45 = base.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7F, -8.0F, 20.7F, -0.874F, 1.2036F, -0.9275F));

		PartDefinition cube_r46 = base.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, -7.7F, -7.0F, 0.6256F, -1.2606F, -0.8335F));

		PartDefinition cube_r47 = base.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.3F, -6.4F, 0.1F, 0.1835F, 0.7533F, 0.513F));

		PartDefinition cube_r48 = base.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.4F, -8.8F, 21.1F, -0.1826F, -0.7021F, 0.0306F));

		PartDefinition cube_r49 = base.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6F, -7.7F, 16.5F, -0.1925F, -0.3736F, 0.3462F));

		PartDefinition cube_r50 = base.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4F, -8.2F, 21.1F, -2.7336F, 1.2015F, -3.0581F));

		PartDefinition cube_r51 = base.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.625F, -5.625F, 14.825F, -0.2745F, 0.6646F, -0.103F));

		PartDefinition cube_r52 = base.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.0F, -9.475F, 7.8F, 0.1993F, -0.0518F, -0.1398F));

		PartDefinition cube_r53 = base.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(63, -5).addBox(-1.0F, -9.0F, -8.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5F, -4.8F, -3.9F, 0.2974F, -0.348F, -0.658F));

		PartDefinition cube_r54 = base.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(196, 91).addBox(1.654F, -4.0F, -17.8069F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.3F, -1.4F, 11.825F, -2.8449F, 0.2967F, 3.1416F));

		PartDefinition cube_r55 = base.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(166, 158).addBox(-3.7043F, -6.0F, -10.7794F, 7.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.3F, 0.3F, 14.075F, -2.6354F, -0.8552F, 3.1416F));

		PartDefinition cube_r56 = base.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(130, 211).addBox(-11.7122F, -3.0F, -22.8496F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1F, -3.15F, 5.6F, -2.8318F, 1.4486F, 3.1416F));

		PartDefinition cube_r57 = base.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(198, 45).addBox(1.654F, -4.0F, -17.8069F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.5F, -1.4F, 13.125F, -2.8449F, 0.2967F, 3.1416F));

		PartDefinition cube_r58 = base.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(126, 158).addBox(-3.7043F, -6.0F, -10.7794F, 7.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3F, 0.3F, 13.4F, -3.0581F, 1.0128F, 3.1175F));

		PartDefinition cube_r59 = base.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(106, 195).addBox(1.654F, -4.0F, -17.8069F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9F, -1.425F, -6.1F, 0.2313F, 0.192F, 0.0F));

		PartDefinition cube_r60 = base.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(194, 177).addBox(-4.8F, -5.0F, -19.3F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4F, -1.425F, -8.8F, 0.2356F, -0.9599F, 0.0F));

		PartDefinition cube_r61 = base.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(86, 158).addBox(-3.7043F, -6.0F, -10.7794F, 7.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4F, 0.3F, -8.8F, 0.0F, -0.4712F, 0.0F));

		PartDefinition cube_r62 = base.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(158, 210).addBox(-4.0F, -3.0F, -9.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.7F, 0.3F, -21.2F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r63 = base.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(78, 195).addBox(-4.0F, -4.0F, -9.0F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.5F, 0.3F, -18.2F, 0.0F, 1.0472F, 0.0F));

		PartDefinition cube_r64 = base.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(156, 93).addBox(-6.0F, -6.0F, -12.0F, 7.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1F, 0.3F, -8.9F, 0.0F, 0.4887F, 0.0F));

		PartDefinition cube_r65 = base.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(120, 177).addBox(-1.0F, -8.0F, -10.0F, 9.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.3F, 0.7F, 3.5F, 0.1354F, 0.4665F, 0.1842F));

		PartDefinition cube_r66 = base.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(158, 177).addBox(-1.0F, -8.0F, -9.0F, 9.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6F, -0.675F, -6.4F, 0.2661F, -0.1188F, 0.0445F));

		PartDefinition cube_r67 = base.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(82, 177).addBox(-1.0F, -8.0F, -10.0F, 9.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7F, 0.7F, 1.4F, -0.0832F, 0.1421F, 0.0229F));

		PartDefinition cube_r68 = base.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(174, 134).addBox(-1.0F, -8.0F, -10.0F, 9.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.725F, 2.025F, 15.2F, -0.3449F, -0.6451F, 0.0876F));

		PartDefinition cube_r69 = base.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(44, 174).addBox(-1.0F, -8.0F, -10.0F, 9.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 1.8F, 24.75F, -0.1779F, 0.0531F, -0.081F));

		PartDefinition cube_r70 = base.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(100, 119).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -0.6F, 2.3F, 0.1233F, -0.236F, 0.0711F));

		PartDefinition cube_r71 = base.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(130, 69).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3F, 0.7F, 21.3F, -0.0832F, 0.1421F, 0.0229F));

		PartDefinition cube_r72 = base.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(50, 119).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.7F, 1.8F, 11.3F, -0.1366F, 0.2966F, -0.3033F));

		PartDefinition cube_r73 = base.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(0, 119).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0F, 1.9F, 18.3F, -0.2625F, -0.1513F, -0.0869F));

		PartDefinition cube_r74 = base.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(56, 95).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9F, -0.875F, 13.8F, 0.1652F, 0.111F, 0.2439F));

		PartDefinition cube_r75 = base.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(106, 95).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.925F, -1.475F, 5.2F, 0.2976F, 0.2513F, 0.0908F));

		PartDefinition cube_r76 = base.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(0, 143).addBox(-1.0F, -11.0F, -12.0F, 12.0F, 11.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0447F, 0.3601F, -0.0839F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}
	private void AnimateBrain(ModelPart part , float v){
		part.xScale = 1 + v;
		part.yScale = 1 - v;
		part.zScale = 1 + v;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/14)/5;
		float val1 = Mth.cos(ageInTicks/5)/6;
		float val2 = Mth.sin(ageInTicks/6)/6;
		float val3 = Mth.cos(ageInTicks/7)/7;
		float val4 = Mth.sin(ageInTicks/6)/8;
		animateTentacleY(middlebody,val);
		animateTentacleY(maw,val);
		animateTentacleX(petal,val1);
		animateTentacleX(petal4,val1);
		animateTentacleX(petal2,-val1);
		animateTentacleX(petal3,-val1);
		animateTumor(biomassgrowth,val2);
		animateTumor(biomassgrowth3,val3);
		animateTumor(mawbiomass,val4);
		AnimateBrain(Brain3,val2);
		AnimateBrain(Brain4,val3);
		AnimateBrain(Brain5,-val4);
		AnimateBrain(Brain6,val2);
		AnimateBrain(Brain8,-val3);
		AnimateBrain(mawbrain,val1);
		AnimateBrain(mawbrain2,-val1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		cradle.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}