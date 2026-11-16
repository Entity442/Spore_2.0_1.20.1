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

public class ProtectorSMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel,ItemUsageMT{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart RightArmLower;
	private final ModelPart BoneShield;
	private final ModelPart Thorn1;
	private final ModelPart Thorn2;
	private final ModelPart Thorn3;
	private final ModelPart Thorn4;
	private final ModelPart Thorn5;
	private final ModelPart Thorn6;
	private final ModelPart Thorn7;
	private final ModelPart Thorn8;
	private final ModelPart Thorn9;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmLower;
	private final ModelPart LeftArmTumor;
	private final ModelPart Head;
	private final ModelPart Jaw;
	private final ModelPart headWear;

	public ProtectorSMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightArmLower = this.RightArm.getChild("RightArmLower");
		this.BoneShield = this.RightArmLower.getChild("BoneShield");
		this.Thorn1 = this.BoneShield.getChild("Thorn1");
		this.Thorn2 = this.BoneShield.getChild("Thorn2");
		this.Thorn3 = this.BoneShield.getChild("Thorn3");
		this.Thorn4 = this.BoneShield.getChild("Thorn4");
		this.Thorn5 = this.BoneShield.getChild("Thorn5");
		this.Thorn6 = this.BoneShield.getChild("Thorn6");
		this.Thorn7 = this.BoneShield.getChild("Thorn7");
		this.Thorn8 = this.BoneShield.getChild("Thorn8");
		this.Thorn9 = this.BoneShield.getChild("Thorn9");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.LeftArmLower = this.LeftArm.getChild("LeftArmLower");
		this.LeftArmTumor = this.LeftArmLower.getChild("LeftArmTumor");
		this.Head = this.segment.getChild("Head");
		this.Jaw = this.Head.getChild("Jaw");
		this.headWear = this.Head.getChild("headWear");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.9F, -6.0F, -0.2F, 0.1309F, 0.0F, 0.0F));

		PartDefinition right_arm_r1 = RightArm.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(77, 43).addBox(-1.7F, -0.2F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4F, -0.8F, 0.5F, 1.0145F, 1.562F, 1.5134F));

		PartDefinition RightArmLower = RightArm.addOrReplaceChild("RightArmLower", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, -4.0F));

		PartDefinition right_arm_r2 = RightArmLower.addOrReplaceChild("right_arm_r2", CubeListBuilder.create().texOffs(51, 81).addBox(-1.7F, -0.7F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, 1.7F, 3.7F, -0.2344F, -0.2044F, -0.108F));

		PartDefinition BoneShield = RightArmLower.addOrReplaceChild("BoneShield", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0F, 17.6F, 4.1F, 0.0012F, -0.1222F, -0.035F));

		PartDefinition ShieldTeeth_r1 = BoneShield.addOrReplaceChild("ShieldTeeth_r1", CubeListBuilder.create().texOffs(73, 91).addBox(-1.0919F, -4.2326F, 1.7687F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8579F, -4.126F, 0.1519F, 1.8155F, 0.1109F, -2.0472F));

		PartDefinition ShieldTeeth_r2 = BoneShield.addOrReplaceChild("ShieldTeeth_r2", CubeListBuilder.create().texOffs(73, 91).addBox(-1.0919F, -4.2326F, 1.7687F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6579F, -7.426F, -0.9481F, 1.7108F, 0.1109F, -2.0472F));

		PartDefinition ShieldTeeth_r3 = BoneShield.addOrReplaceChild("ShieldTeeth_r3", CubeListBuilder.create().texOffs(73, 91).addBox(-1.0919F, -4.2326F, 1.7687F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9579F, -9.426F, 0.3519F, 1.7535F, 0.1118F, -1.977F));

		PartDefinition ShieldTeeth_r4 = BoneShield.addOrReplaceChild("ShieldTeeth_r4", CubeListBuilder.create().texOffs(73, 91).addBox(-1.0919F, -4.2326F, 1.7687F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7579F, -5.526F, -1.1481F, 0.5473F, -1.4219F, -0.7471F));

		PartDefinition ShieldTeeth_r5 = BoneShield.addOrReplaceChild("ShieldTeeth_r5", CubeListBuilder.create().texOffs(26, 91).addBox(-1.0808F, -4.2411F, 1.8876F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7421F, -11.226F, 2.4519F, -1.6739F, -0.0129F, -1.9334F));

		PartDefinition ShieldTeeth_r6 = BoneShield.addOrReplaceChild("ShieldTeeth_r6", CubeListBuilder.create().texOffs(26, 91).addBox(-1.0808F, -4.2411F, 1.8876F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9421F, -22.426F, 1.4519F, -1.7081F, -0.0688F, -1.0785F));

		PartDefinition ShieldTeeth_r7 = BoneShield.addOrReplaceChild("ShieldTeeth_r7", CubeListBuilder.create().texOffs(26, 91).addBox(-1.0808F, -4.2411F, 1.8876F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5421F, -18.026F, 0.5519F, -1.5414F, 0.5119F, -1.4122F));

		PartDefinition ShieldTeeth_r8 = BoneShield.addOrReplaceChild("ShieldTeeth_r8", CubeListBuilder.create().texOffs(26, 91).addBox(-1.0808F, -4.2411F, 1.8875F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7421F, -14.926F, 1.1519F, -0.1173F, 1.2536F, -0.1782F));

		PartDefinition ShieldTeeth_r9 = BoneShield.addOrReplaceChild("ShieldTeeth_r9", CubeListBuilder.create().texOffs(78, 93).addBox(-1.1848F, -4.2364F, 1.9259F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1421F, -10.726F, -5.4481F, 1.238F, -0.0392F, 1.2615F));

		PartDefinition ShieldTeeth_r10 = BoneShield.addOrReplaceChild("ShieldTeeth_r10", CubeListBuilder.create().texOffs(78, 93).addBox(-1.1848F, -4.2364F, 1.9259F, 0.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9421F, -18.426F, -5.4481F, 1.6991F, 1.4151F, 1.684F));

		PartDefinition Petal_r1 = BoneShield.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(25, 66).addBox(-4.9409F, -0.4964F, -4.9914F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -14.6F, 1.0F, -0.0221F, -0.1039F, -0.1228F));

		PartDefinition Petal_r2 = BoneShield.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(71, 62).addBox(-4.9082F, -0.4913F, -5.0123F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1F, -7.6F, -1.7F, 0.205F, -0.7638F, -0.292F));

		PartDefinition Petal_r3 = BoneShield.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(56, 22).addBox(-4.92F, -0.4933F, -5.0173F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, -10.1F, 4.4F, 0.1581F, 0.1034F, -0.1579F));

		PartDefinition Petal_r4 = BoneShield.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(77, 0).addBox(-4.8906F, -0.4876F, -5.0172F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3F, -17.8F, -3.7F, -0.1F, -0.17F, -0.2303F));

		PartDefinition Petal_r5 = BoneShield.addOrReplaceChild("Petal_r5", CubeListBuilder.create().texOffs(0, 59).addBox(-4.918F, -0.4929F, -5.0168F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, -19.8F, 3.0F, 0.0498F, -0.2749F, -0.1814F));

		PartDefinition Petal_r6 = BoneShield.addOrReplaceChild("Petal_r6", CubeListBuilder.create().texOffs(0, 66).addBox(-4.9349F, -0.4955F, -5.0169F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, -17.8F, 6.1F, -0.0304F, 0.2425F, -0.1259F));

		PartDefinition BoneShieldPiece_r1 = BoneShield.addOrReplaceChild("BoneShieldPiece_r1", CubeListBuilder.create().texOffs(52, 55).addBox(1.9018F, -6.4887F, -5.0392F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0789F, -0.173F, 0.1947F));

		PartDefinition BoneShieldPiece_r2 = BoneShield.addOrReplaceChild("BoneShieldPiece_r2", CubeListBuilder.create().texOffs(23, 34).addBox(1.1055F, -6.4885F, -6.9841F, 2.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, -3.6F, 1.0F, 0.1112F, -0.1932F, -0.2238F));

		PartDefinition BoneShieldPiece_r3 = BoneShield.addOrReplaceChild("BoneShieldPiece_r3", CubeListBuilder.create().texOffs(0, 23).addBox(-0.006F, -13.4964F, -7.0599F, 3.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -8.5F, -1.3F, -0.0873F, -0.3491F, 0.0F));

		PartDefinition BoneShieldPiece_r4 = BoneShield.addOrReplaceChild("BoneShieldPiece_r4", CubeListBuilder.create().texOffs(92, 53).addBox(-0.9895F, -14.4971F, -6.9476F, 4.0F, 14.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, -8.5F, 5.5F, 0.1378F, 0.1071F, -0.0174F));

		PartDefinition Thorn1 = BoneShield.addOrReplaceChild("Thorn1", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8803F, -18.4992F, -0.3568F, -0.0873F, 0.0F, 1.789F));

		PartDefinition Plane2_r1 = Thorn1.addOrReplaceChild("Plane2_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane1_r1 = Thorn1.addOrReplaceChild("Plane1_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn2 = BoneShield.addOrReplaceChild("Thorn2", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4803F, -16.4992F, 3.9432F, 0.2105F, -0.0085F, 1.6328F));

		PartDefinition Plane3_r1 = Thorn2.addOrReplaceChild("Plane3_r1", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane2_r2 = Thorn2.addOrReplaceChild("Plane2_r2", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn3 = BoneShield.addOrReplaceChild("Thorn3", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3803F, -12.9992F, 1.2432F, 0.0253F, 0.067F, 1.2739F));

		PartDefinition Plane4_r1 = Thorn3.addOrReplaceChild("Plane4_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane3_r2 = Thorn3.addOrReplaceChild("Plane3_r2", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn4 = BoneShield.addOrReplaceChild("Thorn4", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0803F, -9.9992F, 3.4432F, 0.3083F, 0.1158F, 1.1239F));

		PartDefinition Plane5_r1 = Thorn4.addOrReplaceChild("Plane5_r1", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane4_r2 = Thorn4.addOrReplaceChild("Plane4_r2", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn5 = BoneShield.addOrReplaceChild("Thorn5", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0197F, -15.5992F, -5.7568F, -0.3352F, 0.0862F, 1.0603F));

		PartDefinition Plane6_r1 = Thorn5.addOrReplaceChild("Plane6_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane5_r2 = Thorn5.addOrReplaceChild("Plane5_r2", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn6 = BoneShield.addOrReplaceChild("Thorn6", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7197F, -11.8992F, -4.0568F, 0.0578F, 0.0628F, 1.1806F));

		PartDefinition Plane7_r1 = Thorn6.addOrReplaceChild("Plane7_r1", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane6_r2 = Thorn6.addOrReplaceChild("Plane6_r2", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn7 = BoneShield.addOrReplaceChild("Thorn7", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0197F, -6.9992F, 0.8432F, -0.0786F, 0.2611F, 1.2528F));

		PartDefinition Plane8_r1 = Thorn7.addOrReplaceChild("Plane8_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane7_r2 = Thorn7.addOrReplaceChild("Plane7_r2", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn8 = BoneShield.addOrReplaceChild("Thorn8", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2197F, -5.4992F, -3.6568F, -0.1084F, -0.4758F, 1.5494F));

		PartDefinition Plane9_r1 = Thorn8.addOrReplaceChild("Plane9_r1", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane8_r2 = Thorn8.addOrReplaceChild("Plane8_r2", CubeListBuilder.create().texOffs(19, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn9 = BoneShield.addOrReplaceChild("Thorn9", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7197F, -3.5992F, -0.4568F, 0.0926F, -0.001F, 0.6303F));

		PartDefinition Plane10_r1 = Thorn9.addOrReplaceChild("Plane10_r1", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane9_r2 = Thorn9.addOrReplaceChild("Plane9_r2", CubeListBuilder.create().texOffs(15, 46).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(77, 7).addBox(-1.4F, -0.5F, -2.5F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4F, -3.0F, 0.5F, 0.0F, 0.0F, -0.6545F));

		PartDefinition CalciumArmor_r1 = LeftArm.addOrReplaceChild("CalciumArmor_r1", CubeListBuilder.create().texOffs(102, 31).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, 0.1F, 2.7F, 1.7741F, 0.1727F, 2.0729F));

		PartDefinition CalciumArmor_r2 = LeftArm.addOrReplaceChild("CalciumArmor_r2", CubeListBuilder.create().texOffs(102, 31).addBox(-3.0F, -3.0F, -1.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 1.3F, -0.4F, 1.6329F, 0.2588F, 1.435F));

		PartDefinition CalciumArmor_r3 = LeftArm.addOrReplaceChild("CalciumArmor_r3", CubeListBuilder.create().texOffs(101, 23).addBox(-4.0F, -3.0F, -1.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, 1.3F, -1.4F, -0.0841F, -0.0395F, 1.2082F));

		PartDefinition Petal_r7 = LeftArm.addOrReplaceChild("Petal_r7", CubeListBuilder.create().texOffs(0, 73).addBox(-5.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7F, 1.6F, -1.6F, -2.695F, 0.6061F, -2.6967F));

		PartDefinition LeftArmLower = LeftArm.addOrReplaceChild("LeftArmLower", CubeListBuilder.create().texOffs(0, 91).addBox(4.0F, -24.5F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 30.0F, 0.0F));

		PartDefinition LeftArmTumor = LeftArmLower.addOrReplaceChild("LeftArmTumor", CubeListBuilder.create(), PartPose.offset(5.0F, -22.0F, -0.2F));

		PartDefinition LeftArmTumor_r1 = LeftArmTumor.addOrReplaceChild("LeftArmTumor_r1", CubeListBuilder.create().texOffs(60, 91).addBox(-1.0F, -3.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -0.8231F, 0.8745F, -0.5379F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -7.5F, -7.0F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(29, 55).addBox(-4.0F, -3.5F, -7.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9F, 4.6F, 0.0F, 3.0543F, 0.0F));

		PartDefinition head_r1 = Head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(29, 55).addBox(-4.0F, -1.0F, -4.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, -3.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition ConnectiveTissue_r1 = Head.addOrReplaceChild("ConnectiveTissue_r1", CubeListBuilder.create().texOffs(0, 45).addBox(1.0F, -2.0F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, -4.8F, -6.9F, -0.0597F, -0.219F, 0.2684F));

		PartDefinition ConnectiveTissue_r2 = Head.addOrReplaceChild("ConnectiveTissue_r2", CubeListBuilder.create().texOffs(3, 45).addBox(1.0F, -2.0F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, -4.8F, -6.7F, -0.8336F, -1.0144F, 0.8912F));

		PartDefinition ConnectiveTissue_r3 = Head.addOrReplaceChild("ConnectiveTissue_r3", CubeListBuilder.create().texOffs(25, 59).addBox(1.0F, -3.0F, 0.0F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8F, -4.8F, -6.9F, -0.4067F, -0.6017F, 0.8029F));

		PartDefinition Petal4_r1 = Head.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(48, 47).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5468F, -8.7493F, -6.8017F, 0.1745F, 0.0F, -0.4363F));

		PartDefinition Petal1_r1 = Head.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(25, 15).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1468F, -9.2493F, -2.8017F, 0.5405F, -0.0221F, 0.0475F));

		PartDefinition Petal_r8 = Head.addOrReplaceChild("Petal_r8", CubeListBuilder.create().texOffs(71, 55).addBox(-5.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -8.6F, -5.0F, 0.1326F, 0.2743F, 0.379F));

		PartDefinition Petal3_r1 = Head.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(0, 51).addBox(-3.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8292F, -8.4175F, -8.5017F, -0.2083F, 0.1603F, 0.1693F));

		PartDefinition Petal_r9 = Head.addOrReplaceChild("Petal_r9", CubeListBuilder.create().texOffs(71, 69).addBox(-5.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7F, -3.4F, 1.2F, -0.0167F, 0.2081F, -0.1597F));

		PartDefinition Petal_r10 = Head.addOrReplaceChild("Petal_r10", CubeListBuilder.create().texOffs(75, 29).addBox(-5.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, -7.6F, 0.7F, -0.5653F, 1.1523F, -0.5305F));

		PartDefinition HeadBrainTumor_r1 = Head.addOrReplaceChild("HeadBrainTumor_r1", CubeListBuilder.create().texOffs(54, 11).addBox(0.0F, -4.0F, -5.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, -5.2F, 1.2F, 0.0652F, 0.1979F, -0.2809F));

		PartDefinition HeadBrainTumor_r2 = Head.addOrReplaceChild("HeadBrainTumor_r2", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, -5.0F, -6.0F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2F, -2.5F, 0.7F, 0.0541F, -0.1475F, -0.3531F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -0.6F));

		PartDefinition head_r2 = Jaw.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(28, 101).addBox(-7.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.1F, -7.4F, 1.5708F, 1.4835F, 1.5708F));

		PartDefinition head_r3 = Jaw.addOrReplaceChild("head_r3", CubeListBuilder.create().texOffs(0, 101).addBox(-7.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.7F, -7.4F, 1.5708F, 1.4835F, 1.5708F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(LeftArm,Mth.cos(ageInTicks/5)/6);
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