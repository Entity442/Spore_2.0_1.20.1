// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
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

import java.util.List;

public class ProtectorMMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel,ItemUsageMT{
	private final ModelPart segment;
	private final ModelPart LeftArm;
	private final ModelPart ShieldArm;
	private final ModelPart rightArm;
	private final ModelPart rightForArm;
	private final ModelPart shield;
	private final ModelPart ShieldFoliage3;
	private final ModelPart ShieldFoliage2;
	private final ModelPart ShieldFoliage;
	private final ModelPart tumors;
	private final ModelPart ShieldMossnThrons;
	private final ModelPart Head;
	private final ModelPart Jaw;

	public ProtectorMMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.ShieldArm = this.segment.getChild("ShieldArm");
		this.rightArm = this.ShieldArm.getChild("rightArm");
		this.rightForArm = this.rightArm.getChild("rightForArm");
		this.shield = this.rightForArm.getChild("shield");
		this.ShieldFoliage3 = this.shield.getChild("ShieldFoliage3");
		this.ShieldFoliage2 = this.shield.getChild("ShieldFoliage2");
		this.ShieldFoliage = this.shield.getChild("ShieldFoliage");
		this.tumors = this.shield.getChild("tumors");
		this.ShieldMossnThrons = this.shield.getChild("ShieldMossnThrons");
		this.Head = this.segment.getChild("Head");
		this.Jaw = this.Head.getChild("Jaw");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(84, 84).addBox(-0.4F, -0.6F, -1.6F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(102, 0).addBox(0.0F, 5.1F, -1.3F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, -1.4F, -0.4F, 0.8727F, 0.0F, -0.4363F));

		PartDefinition CalciumArmor_r1 = LeftArm.addOrReplaceChild("CalciumArmor_r1", CubeListBuilder.create().texOffs(95, 96).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.8F, -0.1F, 0.0F, -0.1571F, 0.6283F));

		PartDefinition CalciumArmor_r2 = LeftArm.addOrReplaceChild("CalciumArmor_r2", CubeListBuilder.create().texOffs(76, 96).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.9F, -1.0F, 0.1482F, 0.243F, 0.1079F));

		PartDefinition CalciumArmor_r3 = LeftArm.addOrReplaceChild("CalciumArmor_r3", CubeListBuilder.create().texOffs(38, 95).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.3F, -0.1F, -0.0043F, -0.1221F, 0.0352F));

		PartDefinition cube_r1 = LeftArm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(134, 24).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, 8.3F, -0.1F, -0.949F, 0.0385F, 1.478F));

		PartDefinition ShieldArm = segment.addOrReplaceChild("ShieldArm", CubeListBuilder.create(), PartPose.offset(-2.6F, -0.7F, 0.5F));

		PartDefinition rightArm = ShieldArm.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(85, 0).addBox(-2.5179F, -0.6818F, -2.5F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -3.5F, 0.0F, 0.0F, 0.0F, 0.48F));

		PartDefinition rightForArm = rightArm.addOrReplaceChild("rightForArm", CubeListBuilder.create().texOffs(0, 57).addBox(-1.7F, 0.0F, -2.9F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1179F, 6.0182F, 0.0F, -0.4821F, -0.2129F, -0.3838F));

		PartDefinition shield = rightForArm.addOrReplaceChild("shield", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 2.0F, 3.0F, 1.4775F, 1.1324F, 1.4679F));

		PartDefinition ShieldBase_r1 = shield.addOrReplaceChild("ShieldBase_r1", CubeListBuilder.create().texOffs(27, 40).addBox(-1.0F, -7.0F, -1.0F, 8.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, -2.4F, -1.1F, 0.0F, 0.4538F, 0.0F));

		PartDefinition ShieldBase_r2 = shield.addOrReplaceChild("ShieldBase_r2", CubeListBuilder.create().texOffs(0, 42).addBox(-1.0F, -7.0F, -1.0F, 8.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -1.9F, -1.9F, -0.0037F, -0.2094F, 0.0178F));

		PartDefinition ShieldBase_r3 = shield.addOrReplaceChild("ShieldBase_r3", CubeListBuilder.create().texOffs(52, 56).addBox(0.0F, -7.0F, -1.0F, 7.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6F, 6.5F, -2.2F, 0.1939F, 0.1732F, 0.0135F));

		PartDefinition ShieldBase_r4 = shield.addOrReplaceChild("ShieldBase_r4", CubeListBuilder.create().texOffs(65, 71).addBox(-1.0F, -7.0F, -1.0F, 6.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 5.8F, -2.2F, 0.0646F, -0.3134F, 0.0734F));

		PartDefinition ShieldBase_r5 = shield.addOrReplaceChild("ShieldBase_r5", CubeListBuilder.create().texOffs(33, 0).addBox(-1.0F, -8.0F, -1.0F, 8.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 11.3F, -1.2F, 0.1047F, 0.0036F, -0.0347F));

		PartDefinition CalciumArmor_r4 = shield.addOrReplaceChild("CalciumArmor_r4", CubeListBuilder.create().texOffs(0, 99).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7F, 4.9F, -3.2F, 1.4484F, -0.1195F, 0.1422F));

		PartDefinition CalciumArmor_r5 = shield.addOrReplaceChild("CalciumArmor_r5", CubeListBuilder.create().texOffs(98, 62).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -3.7F, -1.4F, 1.3049F, 0.6029F, -0.3666F));

		PartDefinition CalciumArmor_r6 = shield.addOrReplaceChild("CalciumArmor_r6", CubeListBuilder.create().texOffs(98, 54).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8F, -3.7F, -1.2F, 1.3865F, -0.0829F, 0.2202F));

		PartDefinition ShieldTumor_r1 = shield.addOrReplaceChild("ShieldTumor_r1", CubeListBuilder.create().texOffs(19, 99).addBox(-3.0F, -4.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, 3.7F, -1.3F, -0.1855F, -0.3435F, 0.0631F));

		PartDefinition ConnectiveBone_r1 = shield.addOrReplaceChild("ConnectiveBone_r1", CubeListBuilder.create().texOffs(60, 103).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8F, -5.4F, 0.1F, 0.0F, 0.4887F, 0.0F));

		PartDefinition ConnectiveBone_r2 = shield.addOrReplaceChild("ConnectiveBone_r2", CubeListBuilder.create().texOffs(82, 104).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -2.0F, -1.0F, -0.429F, 0.048F, -0.3615F));

		PartDefinition ConnectiveBone_r3 = shield.addOrReplaceChild("ConnectiveBone_r3", CubeListBuilder.create().texOffs(71, 104).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3F, -3.1F, 0.5F, 0.0F, 0.4887F, 0.0F));

		PartDefinition ShieldFoliage3 = shield.addOrReplaceChild("ShieldFoliage3", CubeListBuilder.create(), PartPose.offsetAndRotation(8.8034F, -2.9808F, -4.6487F, 1.6836F, -0.614F, -0.73F));

		PartDefinition Petal4_r1 = ShieldFoliage3.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(79, 40).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6016F, 1.4674F, -1.161F, 0.2443F, 0.0F, -0.4363F));

		PartDefinition Petal3_r1 = ShieldFoliage3.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(84, 70).addBox(-2.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.416F, 2.4992F, -1.161F, 0.263F, 0.1603F, 0.1693F));

		PartDefinition Petal2_r1 = ShieldFoliage3.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(79, 33).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, 1.6674F, -5.161F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = ShieldFoliage3.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(83, 23).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, 0.5674F, 2.839F, 0.4354F, 0.0295F, -0.0633F));

		PartDefinition ShieldFoliage2 = shield.addOrReplaceChild("ShieldFoliage2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4034F, 2.2192F, -6.7487F, 1.164F, 0.2572F, -0.4245F));

		PartDefinition Petal4_r2 = ShieldFoliage2.addOrReplaceChild("Petal4_r2", CubeListBuilder.create().texOffs(60, 16).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6016F, 1.4674F, -1.161F, 0.2443F, 0.0F, -0.4363F));

		PartDefinition Petal3_r2 = ShieldFoliage2.addOrReplaceChild("Petal3_r2", CubeListBuilder.create().texOffs(0, 84).addBox(-0.6617F, 11.9015F, -1.2754F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.216F, -8.9008F, -5.361F, 0.2861F, 0.1128F, 0.3388F));

		PartDefinition Petal2_r2 = ShieldFoliage2.addOrReplaceChild("Petal2_r2", CubeListBuilder.create().texOffs(54, 33).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, 1.6674F, -5.161F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r2 = ShieldFoliage2.addOrReplaceChild("Petal1_r2", CubeListBuilder.create().texOffs(84, 77).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, 0.5674F, 2.839F, 0.4354F, 0.0295F, -0.0633F));

		PartDefinition ShieldFoliage = shield.addOrReplaceChild("ShieldFoliage", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1034F, -9.5808F, -4.1487F, 1.1183F, -0.1441F, -0.6485F));

		PartDefinition Petal4_r3 = ShieldFoliage.addOrReplaceChild("Petal4_r3", CubeListBuilder.create().texOffs(73, 63).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6016F, -0.9326F, -1.161F, 0.2443F, 0.0F, -0.4363F));

		PartDefinition Petal3_r3 = ShieldFoliage.addOrReplaceChild("Petal3_r3", CubeListBuilder.create().texOffs(25, 84).addBox(-2.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.416F, 0.0992F, -1.161F, 0.263F, 0.1603F, 0.1693F));

		PartDefinition Petal2_r3 = ShieldFoliage.addOrReplaceChild("Petal2_r3", CubeListBuilder.create().texOffs(73, 56).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, -0.7326F, -5.161F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r3 = ShieldFoliage.addOrReplaceChild("Petal1_r3", CubeListBuilder.create().texOffs(79, 47).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, -0.7326F, 1.539F, 0.4354F, 0.0295F, -0.0633F));

		PartDefinition tumors = shield.addOrReplaceChild("tumors", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition ShieldTumor_r2 = tumors.addOrReplaceChild("ShieldTumor_r2", CubeListBuilder.create().texOffs(49, 103).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 7.3F, 2.5F, -0.1231F, 0.1213F, -0.015F));

		PartDefinition ShieldTumor_r3 = tumors.addOrReplaceChild("ShieldTumor_r3", CubeListBuilder.create().texOffs(36, 103).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1F, -2.7F, 2.0F, -0.3204F, 0.0282F, -0.1378F));

		PartDefinition ShieldMossnThrons = shield.addOrReplaceChild("ShieldMossnThrons", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3821F, 3.1818F, -2.8F, 0.0F, -1.3963F, 0.0F));

		PartDefinition cube_r2 = ShieldMossnThrons.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -2.8F, -9.6F, 0.2565F, -0.4349F, -0.3745F));

		PartDefinition cube_r3 = ShieldMossnThrons.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 5.1F, -10.1F, 0.2099F, -0.3621F, -0.1292F));

		PartDefinition cube_r4 = ShieldMossnThrons.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -8.5F, -9.6F, -0.0079F, -0.403F, -0.1185F));

		PartDefinition cube_r5 = ShieldMossnThrons.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, 3.9F, -1.3F, -0.3405F, 0.3158F, -0.1417F));

		PartDefinition cube_r6 = ShieldMossnThrons.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, -0.8F, -0.7F, 0.2298F, 0.328F, -0.1035F));

		PartDefinition cube_r7 = ShieldMossnThrons.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(118, 14).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 5.3F, -7.7F, 1.1307F, -0.1575F, -0.3732F));

		PartDefinition cube_r8 = ShieldMossnThrons.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(118, 14).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 4.9F, -1.6F, -1.202F, 0.2878F, 0.1206F));

		PartDefinition cube_r9 = ShieldMossnThrons.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2F, -2.1F, -6.7F, -0.0874F, -0.1323F, -0.1111F));

		PartDefinition cube_r10 = ShieldMossnThrons.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(118, 14).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 6.7F, -10.8F, -0.1591F, -1.3804F, -0.7174F));

		PartDefinition cube_r11 = ShieldMossnThrons.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(118, 14).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -5.8F, -10.8F, -1.2527F, -0.4042F, 0.1357F));

		PartDefinition cube_r12 = ShieldMossnThrons.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(117, 14).addBox(-1.0F, -3.0F, -5.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -4.1F, -10.8F, 1.6635F, -0.431F, -1.3779F));

		PartDefinition cube_r13 = ShieldMossnThrons.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(117, 14).addBox(-1.0F, -3.0F, -5.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 0.5F, 0.7F, 0.9239F, -0.0241F, -1.8295F));

		PartDefinition cube_r14 = ShieldMossnThrons.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(117, 14).addBox(-1.0F, -3.0F, -5.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 5.8F, -8.8F, 1.3435F, -0.6661F, -1.2126F));

		PartDefinition cube_r15 = ShieldMossnThrons.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(117, 14).addBox(-1.0F, -3.0F, -5.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7F, 5.8F, -8.8F, 2.1203F, -0.1365F, -3.0913F));

		PartDefinition cube_r16 = ShieldMossnThrons.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(113, 10).addBox(-1.0F, -3.0F, -9.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, -0.1F, -2.1F, 0.7059F, -0.0165F, -0.2287F));

		PartDefinition cube_r17 = ShieldMossnThrons.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(113, 10).addBox(-1.0F, -3.0F, -9.0F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -0.6F, -6.6F, -0.5567F, -0.3365F, 0.3108F));

		PartDefinition cube_r18 = ShieldMossnThrons.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(119, 28).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -4.8F, -10.1F, 0.2253F, -0.2614F, -0.0965F));

		PartDefinition cube_r19 = ShieldMossnThrons.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(114, 11).addBox(-1.0F, -3.0F, -9.0F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1821F, 0.2782F, -0.0908F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -6.5F, -5.6F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(101, 84).addBox(-4.0F, -0.7F, 0.4F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 3.8F, -3.0076F, 0.2163F, -3.1127F));

		PartDefinition Petal_r1 = Head.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(54, 25).addBox(-1.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6F, -6.4F, -1.0F, -0.1571F, -0.2094F, 0.0F));

		PartDefinition Petal_r2 = Head.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(56, 0).addBox(-1.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.2F, -0.9F, -0.1396F, 0.2443F, 0.0F));

		PartDefinition CalciumArmor_r7 = Head.addOrReplaceChild("CalciumArmor_r7", CubeListBuilder.create().texOffs(0, 91).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -4.6F, -5.5F, 0.3233F, -0.0516F, -0.1748F));

		PartDefinition CalciumArmor_r8 = Head.addOrReplaceChild("CalciumArmor_r8", CubeListBuilder.create().texOffs(19, 91).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, -6.0F, -3.1F, -0.0873F, -0.0698F, 1.3439F));

		PartDefinition cube_r20 = Head.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(134, 24).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -4.9F, 1.2F, -0.9127F, 0.6246F, -0.0729F));

		PartDefinition cube_r21 = Head.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(134, 24).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -5.0F, -0.2F, -0.0803F, -0.1102F, -0.0608F));

		PartDefinition CalciumArmor_r9 = Head.addOrReplaceChild("CalciumArmor_r9", CubeListBuilder.create().texOffs(21, 75).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -3.0F, -6.3F, 0.291F, -0.4577F, -0.1036F));

		PartDefinition CalciumArmor_r10 = Head.addOrReplaceChild("CalciumArmor_r10", CubeListBuilder.create().texOffs(57, 95).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, -1.4F, -6.3F, 0.0897F, -0.5546F, 0.1217F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(31, 16).addBox(-4.0F, -0.4128F, -5.0038F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 106).addBox(-4.0F, -1.4128F, -5.0038F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.25F, 0.4F, 0.1745F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(LeftArm,Mth.cos(ageInTicks/6)/7);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public List<ModelPart> getModelList() {
		return List.of(segment,LeftArm);
	}
}