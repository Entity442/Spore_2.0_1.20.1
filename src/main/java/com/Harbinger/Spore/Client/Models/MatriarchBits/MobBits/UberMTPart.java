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


public class UberMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{

	private final ModelPart segment;
	private final ModelPart LeftArm;
	private final ModelPart Needle;
	private final ModelPart tumor6;
	private final ModelPart tumor7;
	private final ModelPart tumor8;
	private final ModelPart RightArm;
	private final ModelPart ShoulderToothFront;
	private final ModelPart ShoulderToothBack;
	private final ModelPart Needle2;
	private final ModelPart tumor;
	private final ModelPart tumor4;
	private final ModelPart tumor5;

	public UberMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.Needle = this.LeftArm.getChild("Needle");
		this.tumor6 = this.Needle.getChild("tumor6");
		this.tumor7 = this.Needle.getChild("tumor7");
		this.tumor8 = this.Needle.getChild("tumor8");
		this.RightArm = this.segment.getChild("RightArm");
		this.ShoulderToothFront = this.RightArm.getChild("ShoulderToothFront");
		this.ShoulderToothBack = this.RightArm.getChild("ShoulderToothBack");
		this.Needle2 = this.RightArm.getChild("Needle2");
		this.tumor = this.Needle2.getChild("tumor");
		this.tumor4 = this.Needle2.getChild("tumor4");
		this.tumor5 = this.Needle2.getChild("tumor5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(2.7F, 1.1815F, 1.0941F, 0.2532F, 0.689F, -1.049F));

		PartDefinition cube_r1 = LeftArm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(30, 91).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.6F)), PartPose.offsetAndRotation(5.8622F, 3.9475F, 0.0085F, -0.3086F, -0.0376F, 0.1705F));

		PartDefinition Shoulder_r1 = LeftArm.addOrReplaceChild("Shoulder_r1", CubeListBuilder.create().texOffs(79, 46).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(1.0F)), PartPose.offsetAndRotation(4.6622F, 1.8475F, 0.3085F, 0.6471F, -0.1059F, 0.139F));

		PartDefinition Needle = LeftArm.addOrReplaceChild("Needle", CubeListBuilder.create().texOffs(94, 65).addBox(-1.7F, -0.6F, -2.89F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.1622F, 6.8475F, 3.6085F, -0.6545F, 0.0F, 0.0F));

		PartDefinition tooth_r1 = Needle.addOrReplaceChild("tooth_r1", CubeListBuilder.create().texOffs(0, 54).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, 10.0F, 4.1F, 1.9567F, 1.4209F, 2.0087F));

		PartDefinition cube_r2 = Needle.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 26.6F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r3 = Needle.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 24.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r4 = Needle.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 22.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition cube_r5 = Needle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 20.8F, -1.1F, 0.2765F, -1.4671F, 2.8855F));

		PartDefinition tooth_r2 = Needle.addOrReplaceChild("tooth_r2", CubeListBuilder.create().texOffs(52, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, 7.8F, -3.0F, 0.0668F, -0.6516F, -2.9024F));

		PartDefinition tooth_r3 = Needle.addOrReplaceChild("tooth_r3", CubeListBuilder.create().texOffs(46, 14).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 11.7F, -4.0F, 2.2987F, -1.1712F, 1.2325F));

		PartDefinition cube_r6 = Needle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(26, 40).addBox(0.0F, -2.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 22.6F, -1.0F, -3.1067F, -0.0436F, 3.1401F));

		PartDefinition fungus_r1 = Needle.addOrReplaceChild("fungus_r1", CubeListBuilder.create().texOffs(56, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.816F, 5.111F, 2.6013F, -0.1244F, -0.411F, -0.0346F));

		PartDefinition fungus_r2 = Needle.addOrReplaceChild("fungus_r2", CubeListBuilder.create().texOffs(56, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.784F, 6.311F, -0.4987F, -0.0947F, -0.1141F, 0.1733F));

		PartDefinition fungus_r3 = Needle.addOrReplaceChild("fungus_r3", CubeListBuilder.create().texOffs(0, 63).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.716F, 5.811F, -3.1987F, 0.4227F, -0.028F, -0.0616F));

		PartDefinition cube_r7 = Needle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(49, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 7.6F, -4.3F, 1.2042F, 0.6732F, 1.1472F));

		PartDefinition cube_r8 = Needle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2F, 5.2F, -0.9F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r9 = Needle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(46, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 5.0F, 1.4F, -1.3204F, 1.2114F, -1.3358F));

		PartDefinition cube_r10 = Needle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 5.8F, -3.5F, 0.0695F, -0.1791F, -0.3728F));

		PartDefinition cube_r11 = Needle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(52, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2F, 5.2F, -0.9F, -0.0514F, 0.2031F, -0.2496F));

		PartDefinition cube_r12 = Needle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(112, 9).addBox(0.0F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 19.7F, -0.9F, -3.1067F, -0.0436F, 3.1401F));

		PartDefinition cube_r13 = Needle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(66, 91).addBox(0.0F, -7.0F, -2.0F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 17.4F, -0.1F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r14 = Needle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(76, 97).addBox(-1.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 18.1F, -0.3F, -0.1571F, 0.0F, 0.0F));

		PartDefinition tumor6 = Needle.addOrReplaceChild("tumor6", CubeListBuilder.create(), PartPose.offset(-1.2F, 3.3F, -0.9F));

		PartDefinition cube_r15 = tumor6.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 2.7F, 3.5F, 0.1147F, 0.4038F, 0.2853F));

		PartDefinition cube_r16 = tumor6.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 3.8F, 0.0F, -0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r17 = tumor6.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(84, 55).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.2267F, -0.4137F, -0.1302F));

		PartDefinition tumor7 = Needle.addOrReplaceChild("tumor7", CubeListBuilder.create(), PartPose.offset(-0.9F, 8.0F, -0.6F));

		PartDefinition cube_r18 = tumor7.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(96, 0).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 1.1F, -0.3F, 0.4014F, -0.6981F, 0.0F));

		PartDefinition cube_r19 = tumor7.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.0486F, -0.1677F, 0.2833F));

		PartDefinition cube_r20 = tumor7.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, -0.1896F, 0.3156F, -0.5539F));

		PartDefinition tumor8 = Needle.addOrReplaceChild("tumor8", CubeListBuilder.create(), PartPose.offset(-1.4F, 12.5F, 0.1F));

		PartDefinition cube_r21 = tumor8.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.4F, 1.7F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r22 = tumor8.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 2.5F, 0.9F, -0.2654F, -0.2604F, 0.304F));

		PartDefinition cube_r23 = tumor8.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(42, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 1.7F, 0.9F, -0.4064F, 0.0268F, -0.0963F));

		PartDefinition cube_r24 = tumor8.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 1.7F, -0.4F, 0.0F, -0.2793F, 0.2094F));

		PartDefinition cube_r25 = tumor8.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(54, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.6F, 0.3655F, 0.0503F, 0.1127F));

		PartDefinition cube_r26 = tumor8.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.2269F, 0.2443F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.3F, -1.7186F, -0.8059F, -0.1077F, 0.3272F, 0.1816F));

		PartDefinition cube_r27 = RightArm.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(94, 76).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.7F, 4.3F, 1.5F, 0.215F, -0.0376F, 0.1705F));

		PartDefinition Shoulder_r2 = RightArm.addOrReplaceChild("Shoulder_r2", CubeListBuilder.create().texOffs(48, 91).addBox(-4.0F, -2.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 1.0F, 0.0F, 0.6471F, -0.1059F, 0.139F));

		PartDefinition ShoulderToothFront = RightArm.addOrReplaceChild("ShoulderToothFront", CubeListBuilder.create().texOffs(66, 101).addBox(-1.0F, -3.685F, -1.2998F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-3.2F, -0.815F, -0.5002F, 0.2694F, 0.2923F, 0.26F));

		PartDefinition OneBigToothTip_r1 = ShoulderToothFront.addOrReplaceChild("OneBigToothTip_r1", CubeListBuilder.create().texOffs(34, 107).addBox(0.0F, -2.0F, -1.0F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.185F, -0.7998F, 0.2094F, 0.0F, 0.0F));

		PartDefinition OneBigToothBase_r1 = ShoulderToothFront.addOrReplaceChild("OneBigToothBase_r1", CubeListBuilder.create().texOffs(108, 36).addBox(-2.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.615F, 0.5002F, 0.3491F, 0.0F, 0.0F));

		PartDefinition ShoulderToothBack = RightArm.addOrReplaceChild("ShoulderToothBack", CubeListBuilder.create().texOffs(88, 97).addBox(-0.9755F, -2.3465F, -1.2052F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(-2.7F, -1.715F, 0.9998F, -2.5725F, 0.1293F, -2.9953F));

		PartDefinition AndItsChildTip_r1 = ShoulderToothBack.addOrReplaceChild("AndItsChildTip_r1", CubeListBuilder.create().texOffs(78, 55).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.2296F, -0.3207F, -0.4276F, 0.0F, 0.0F));

		PartDefinition AndItsChildBase_r1 = ShoulderToothBack.addOrReplaceChild("AndItsChildBase_r1", CubeListBuilder.create().texOffs(90, 24).addBox(-2.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(1.0245F, 0.5536F, -0.1052F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Needle2 = RightArm.addOrReplaceChild("Needle2", CubeListBuilder.create().texOffs(0, 92).addBox(-1.7F, -0.6F, -2.89F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-4.4F, 6.0F, 3.3F, -0.6545F, 0.0F, 0.0F));

		PartDefinition tooth_r4 = Needle2.addOrReplaceChild("tooth_r4", CubeListBuilder.create().texOffs(34, 56).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9F, 2.1F, 1.0F, 3.1378F, 0.5587F, 0.9954F));

		PartDefinition tooth_r5 = Needle2.addOrReplaceChild("tooth_r5", CubeListBuilder.create().texOffs(62, 28).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6F, 4.9F, -5.3F, -1.1489F, -1.0416F, 1.2635F));

		PartDefinition tooth_r6 = Needle2.addOrReplaceChild("tooth_r6", CubeListBuilder.create().texOffs(28, 56).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6F, 13.0F, -3.7F, -0.5873F, -1.3198F, 0.6644F));

		PartDefinition tooth_r7 = Needle2.addOrReplaceChild("tooth_r7", CubeListBuilder.create().texOffs(68, 28).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, 13.0F, 0.0F, 0.0F, 0.0F, 0.7418F));

		PartDefinition cube_r28 = Needle2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(22, 50).addBox(0.0F, -2.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 22.6F, -1.0F, -0.0349F, 0.0F, 0.0F));

		PartDefinition fungus_r4 = Needle2.addOrReplaceChild("fungus_r4", CubeListBuilder.create().texOffs(0, 70).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.816F, 5.111F, 2.6013F, -0.1244F, -0.411F, -0.0346F));

		PartDefinition fungus_r5 = Needle2.addOrReplaceChild("fungus_r5", CubeListBuilder.create().texOffs(50, 52).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.784F, 6.311F, -0.4987F, -0.0947F, -0.1141F, 0.1733F));

		PartDefinition fungus_r6 = Needle2.addOrReplaceChild("fungus_r6", CubeListBuilder.create().texOffs(28, 59).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.716F, 5.811F, -3.1987F, 0.4227F, -0.028F, -0.0616F));

		PartDefinition cube_r29 = Needle2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 6.6F, -5.0F, 0.1165F, 0.2153F, 0.5013F));

		PartDefinition cube_r30 = Needle2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2F, 5.2F, -0.9F, 0.0F, 0.0F, 0.3491F));

		PartDefinition cube_r31 = Needle2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(43, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 5.0F, 1.4F, -1.3204F, 1.2114F, -1.3358F));

		PartDefinition cube_r32 = Needle2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(40, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, 5.8F, -3.5F, 0.0695F, -0.1791F, -0.3728F));

		PartDefinition cube_r33 = Needle2.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(52, 112).addBox(-2.0F, -6.0F, 1.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2F, 5.2F, -0.9F, -0.0514F, 0.2031F, -0.2496F));

		PartDefinition cube_r34 = Needle2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(98, 50).addBox(0.0F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 19.7F, -0.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r35 = Needle2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(96, 91).addBox(0.0F, -7.0F, -2.0F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 17.4F, -0.1F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r36 = Needle2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(98, 42).addBox(-1.0F, -5.0F, -2.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 18.1F, -0.3F, -0.1571F, 0.0F, 0.0F));

		PartDefinition tumor = Needle2.addOrReplaceChild("tumor", CubeListBuilder.create(), PartPose.offset(-1.2F, 3.3F, -0.9F));

		PartDefinition cube_r37 = tumor.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(84, 55).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 2.7F, 3.5F, 0.1147F, 0.4038F, 0.2853F));

		PartDefinition cube_r38 = tumor.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(36, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 3.8F, 0.0F, -0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r39 = tumor.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.2267F, -0.4137F, -0.1302F));

		PartDefinition tumor4 = Needle2.addOrReplaceChild("tumor4", CubeListBuilder.create(), PartPose.offset(-0.9F, 8.0F, -0.6F));

		PartDefinition cube_r40 = tumor4.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 1.1F, -0.3F, 0.4014F, -0.6981F, 0.0F));

		PartDefinition cube_r41 = tumor4.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.0486F, -0.1677F, 0.2833F));

		PartDefinition cube_r42 = tumor4.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, -0.1896F, 0.3156F, -0.5539F));

		PartDefinition tumor5 = Needle2.addOrReplaceChild("tumor5", CubeListBuilder.create(), PartPose.offset(-1.4F, 12.5F, 0.1F));

		PartDefinition cube_r43 = tumor5.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(78, 45).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.4F, 1.7F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r44 = tumor5.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(106, 91).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 2.5F, 0.9F, -0.2654F, -0.2604F, 0.304F));

		PartDefinition cube_r45 = tumor5.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(54, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 1.7F, 0.9F, -0.4064F, 0.0268F, -0.0963F));

		PartDefinition cube_r46 = tumor5.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(42, 106).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 1.7F, -0.4F, 0.0F, -0.2793F, 0.2094F));

		PartDefinition cube_r47 = tumor5.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 103).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, -1.6F, 0.3655F, 0.0503F, 0.1127F));

		PartDefinition cube_r48 = tumor5.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(54, 100).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.2269F, 0.2443F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.cos(ageInTicks/7)/8;
		float val2 = Mth.sin(ageInTicks/5)/6;
		float val3 = Mth.cos(ageInTicks/7)/7;
		float val4 = Mth.sin(ageInTicks/4)/6;
		this.animateTentacleX(RightArm,val3);
		this.animateTentacleX(Needle2,val4);
		this.animateTentacleX(LeftArm,val2);
		this.animateTentacleX(Needle,val4);
		animateTumor(tumor,val1);
		animateTumor(tumor4,val2);
		animateTumor(tumor5,val3);
		animateTumor(tumor6,val1);
		animateTumor(tumor7,val2);
		animateTumor(tumor8,val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}