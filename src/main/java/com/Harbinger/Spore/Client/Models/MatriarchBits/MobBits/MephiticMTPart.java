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

public class MephiticMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel, ItemUsageMT {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart RightShoulderBoneGrowth;
	private final ModelPart RightArmShoulderTumors;
	private final ModelPart RightForearm;
	private final ModelPart RightForearmBoneGrowth;
	private final ModelPart RightArmForearmTumors;
	private final ModelPart RightHand;
	private final ModelPart RightHandBoneGrowth;
	private final ModelPart RightFingers;
	private final ModelPart RightFinger1;
	private final ModelPart RightFinger2;
	private final ModelPart RightFinger3;
	private final ModelPart RightThumb;
	private final ModelPart LeftArm;
	private final ModelPart LeftShoulderTumor;
	private final ModelPart LeftForearm;
	private final ModelPart LeftHand;
	private final ModelPart LeftFingers;
	private final ModelPart LeftFinger1;
	private final ModelPart LeftFinger2;
	private final ModelPart LeftFinger3;
	private final ModelPart LeftThumb;

	public MephiticMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Arms = this.segment.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightShoulderBoneGrowth = this.RightArm.getChild("RightShoulderBoneGrowth");
		this.RightArmShoulderTumors = this.RightArm.getChild("RightArmShoulderTumors");
		this.RightForearm = this.RightArm.getChild("RightForearm");
		this.RightForearmBoneGrowth = this.RightForearm.getChild("RightForearmBoneGrowth");
		this.RightArmForearmTumors = this.RightForearm.getChild("RightArmForearmTumors");
		this.RightHand = this.RightForearm.getChild("RightHand");
		this.RightHandBoneGrowth = this.RightHand.getChild("RightHandBoneGrowth");
		this.RightFingers = this.RightHand.getChild("RightFingers");
		this.RightFinger1 = this.RightFingers.getChild("RightFinger1");
		this.RightFinger2 = this.RightFingers.getChild("RightFinger2");
		this.RightFinger3 = this.RightFingers.getChild("RightFinger3");
		this.RightThumb = this.RightFingers.getChild("RightThumb");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftShoulderTumor = this.LeftArm.getChild("LeftShoulderTumor");
		this.LeftForearm = this.LeftArm.getChild("LeftForearm");
		this.LeftHand = this.LeftForearm.getChild("LeftHand");
		this.LeftFingers = this.LeftHand.getChild("LeftFingers");
		this.LeftFinger1 = this.LeftFingers.getChild("LeftFinger1");
		this.LeftFinger2 = this.LeftFingers.getChild("LeftFinger2");
		this.LeftFinger3 = this.LeftFingers.getChild("LeftFinger3");
		this.LeftThumb = this.LeftFingers.getChild("LeftThumb");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Arms = segment.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(-0.15F, -1.75F, -0.8F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.2F, 0.0F, 0.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition Petal_r1 = RightArm.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(-8, 106).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.95F, 3.8085F, -2.0362F, 0.5293F, -0.3779F, -0.4054F));

		PartDefinition Shoulder_r1 = RightArm.addOrReplaceChild("Shoulder_r1", CubeListBuilder.create().texOffs(32, 57).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.95F, 1.25F, 0.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition RightShoulderBoneGrowth = RightArm.addOrReplaceChild("RightShoulderBoneGrowth", CubeListBuilder.create(), PartPose.offset(-5.0509F, 3.3985F, -0.55F));

		PartDefinition BoneGrowthSpine_r1 = RightShoulderBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r1", CubeListBuilder.create().texOffs(24, 47).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0062F, 0.5732F, -0.55F, -0.4836F, -0.0735F, 0.1229F));

		PartDefinition BoneGrowthStart_r1 = RightShoulderBoneGrowth.addOrReplaceChild("BoneGrowthStart_r1", CubeListBuilder.create().texOffs(84, 96).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0062F, -0.5732F, 0.55F, 0.0F, 0.0F, 0.2618F));

		PartDefinition RightArmShoulderTumors = RightArm.addOrReplaceChild("RightArmShoulderTumors", CubeListBuilder.create(), PartPose.offset(-2.2476F, 0.2696F, -0.1294F));

		PartDefinition SmallTumor_r1 = RightArmShoulderTumors.addOrReplaceChild("SmallTumor_r1", CubeListBuilder.create().texOffs(90, 36).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2514F, -1.2382F, 1.8423F, -2.4733F, -0.5237F, -1.6463F));

		PartDefinition SmallTumor_r2 = RightArmShoulderTumors.addOrReplaceChild("SmallTumor_r2", CubeListBuilder.create().texOffs(88, 90).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3486F, 3.4618F, 1.5423F, 1.9583F, 0.0272F, 3.0928F));

		PartDefinition SmallTumor_r3 = RightArmShoulderTumors.addOrReplaceChild("SmallTumor_r3", CubeListBuilder.create().texOffs(76, 90).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6514F, 2.1618F, -1.4577F, 2.5933F, 0.1141F, -2.2951F));

		PartDefinition SmallTumor_r4 = RightArmShoulderTumors.addOrReplaceChild("SmallTumor_r4", CubeListBuilder.create().texOffs(88, 30).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2514F, -0.6382F, -1.4577F, 2.5382F, -0.0008F, -1.8994F));

		PartDefinition SmallTumor_r5 = RightArmShoulderTumors.addOrReplaceChild("SmallTumor_r5", CubeListBuilder.create().texOffs(88, 24).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0486F, 0.7618F, -0.8577F, 1.5708F, 0.829F, -1.5708F));

		PartDefinition MediumTumor_r1 = RightArmShoulderTumors.addOrReplaceChild("MediumTumor_r1", CubeListBuilder.create().texOffs(72, 30).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2524F, -2.9696F, 0.7294F, 2.9687F, 0.6664F, 1.2732F));

		PartDefinition MediumTumor_r2 = RightArmShoulderTumors.addOrReplaceChild("MediumTumor_r2", CubeListBuilder.create().texOffs(72, 22).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7524F, 0.2304F, 1.3294F, 1.8505F, -0.5593F, -0.4878F));

		PartDefinition MediumTumor_r3 = RightArmShoulderTumors.addOrReplaceChild("MediumTumor_r3", CubeListBuilder.create().texOffs(0, 69).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7524F, -1.7696F, -1.6706F, 1.2039F, -0.343F, -1.0398F));

		PartDefinition RightForearm = RightArm.addOrReplaceChild("RightForearm", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9002F, 3.6891F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition Forearm_r1 = RightForearm.addOrReplaceChild("Forearm_r1", CubeListBuilder.create().texOffs(60, 11).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2498F, 3.7609F, 0.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition RightForearmBoneGrowth = RightForearm.addOrReplaceChild("RightForearmBoneGrowth", CubeListBuilder.create(), PartPose.offset(-2.4284F, 4.8227F, 0.323F));

		PartDefinition BoneGrowthSpine_r2 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r2", CubeListBuilder.create().texOffs(0, 101).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0073F, 2.7374F, 0.8646F, 0.5007F, 0.0672F, -0.2706F));

		PartDefinition BoneGrowthSpine_r3 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r3", CubeListBuilder.create().texOffs(76, 85).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0073F, 1.6374F, -1.0354F, -0.4059F, -0.0591F, -0.0411F));

		PartDefinition BoneGrowthSpine_r4 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r4", CubeListBuilder.create().texOffs(12, 85).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0073F, 0.0374F, 0.9646F, 1.0138F, -0.0833F, -0.1252F));

		PartDefinition BoneGrowthSpine_r5 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r5", CubeListBuilder.create().texOffs(76, 81).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0927F, -1.3626F, -1.4354F, -0.7745F, -0.1476F, -0.0372F));

		PartDefinition BoneGrowthSpine_r6 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r6", CubeListBuilder.create().texOffs(52, 23).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0927F, -2.4626F, 0.8646F, 0.7412F, 0.1305F, -0.1238F));

		PartDefinition BoneGrowthMid_r1 = RightForearmBoneGrowth.addOrReplaceChild("BoneGrowthMid_r1", CubeListBuilder.create().texOffs(0, 91).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.1633F, -0.5869F, -0.223F, 0.0349F, 0.0F, 0.0175F));

		PartDefinition RightArmForearmTumors = RightForearm.addOrReplaceChild("RightArmForearmTumors", CubeListBuilder.create(), PartPose.offset(-0.0959F, 6.2423F, -0.1871F));

		PartDefinition SmallTumor_r6 = RightArmForearmTumors.addOrReplaceChild("SmallTumor_r6", CubeListBuilder.create().texOffs(88, 18).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 0.4F, 1.4F, 2.8277F, -0.291F, -1.3833F));

		PartDefinition SmallTumor_r7 = RightArmForearmTumors.addOrReplaceChild("SmallTumor_r7", CubeListBuilder.create().texOffs(0, 85).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -0.4F, -1.4F, -3.1151F, 0.2856F, -1.8061F));

		PartDefinition RightHand = RightForearm.addOrReplaceChild("RightHand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0502F, 5.2391F, 0.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Hand_r1 = RightHand.addOrReplaceChild("Hand_r1", CubeListBuilder.create().texOffs(28, 84).addBox(-1.0F, -3.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.7995F, 4.5218F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition RightHandBoneGrowth = RightHand.addOrReplaceChild("RightHandBoneGrowth", CubeListBuilder.create(), PartPose.offset(-2.2216F, 4.8473F, 0.0512F));

		PartDefinition BoneGrowthSpine_r7 = RightHandBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r7", CubeListBuilder.create().texOffs(36, 100).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1361F, 1.0738F, 0.7364F, 0.3905F, 0.0754F, -0.1008F));

		PartDefinition BoneGrowthSpine_r8 = RightHandBoneGrowth.addOrReplaceChild("BoneGrowthSpine_r8", CubeListBuilder.create().texOffs(72, 98).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1361F, -0.5262F, -0.8636F, -0.7703F, -0.1719F, -0.2269F));

		PartDefinition BoneGrowthEnd_r1 = RightHandBoneGrowth.addOrReplaceChild("BoneGrowthEnd_r1", CubeListBuilder.create().texOffs(76, 96).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(0.0278F, -0.5475F, 0.1273F, -0.0521F, -0.0055F, -0.1395F));

		PartDefinition RightFingers = RightHand.addOrReplaceChild("RightFingers", CubeListBuilder.create(), PartPose.offset(-0.7082F, 8.0711F, -0.15F));

		PartDefinition RightFinger1 = RightFingers.addOrReplaceChild("RightFinger1", CubeListBuilder.create(), PartPose.offset(-0.6087F, 0.2F, -0.95F));

		PartDefinition Claw_r1 = RightFinger1.addOrReplaceChild("Claw_r1", CubeListBuilder.create().texOffs(92, 96).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r1 = RightFinger1.addOrReplaceChild("Finger_r1", CubeListBuilder.create().texOffs(100, 22).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition RightFinger2 = RightFingers.addOrReplaceChild("RightFinger2", CubeListBuilder.create(), PartPose.offset(-0.6087F, 0.0F, 0.15F));

		PartDefinition Claw_r2 = RightFinger2.addOrReplaceChild("Claw_r2", CubeListBuilder.create().texOffs(64, 98).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r2 = RightFinger2.addOrReplaceChild("Finger_r2", CubeListBuilder.create().texOffs(24, 100).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition RightFinger3 = RightFingers.addOrReplaceChild("RightFinger3", CubeListBuilder.create(), PartPose.offset(-0.6087F, 0.2F, 1.25F));

		PartDefinition Claw_r3 = RightFinger3.addOrReplaceChild("Claw_r3", CubeListBuilder.create().texOffs(98, 65).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r3 = RightFinger3.addOrReplaceChild("Finger_r3", CubeListBuilder.create().texOffs(100, 26).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition RightThumb = RightFingers.addOrReplaceChild("RightThumb", CubeListBuilder.create(), PartPose.offset(1.8259F, -0.4F, -0.45F));

		PartDefinition Claw_r4 = RightThumb.addOrReplaceChild("Claw_r4", CubeListBuilder.create().texOffs(98, 71).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition Finger_r4 = RightThumb.addOrReplaceChild("Finger_r4", CubeListBuilder.create().texOffs(30, 100).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.2F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition Robe_r1 = LeftArm.addOrReplaceChild("Robe_r1", CubeListBuilder.create().texOffs(66, 64).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.1F))
		.texOffs(62, 0).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.25F, 1.25F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition LeftShoulderTumor = LeftArm.addOrReplaceChild("LeftShoulderTumor", CubeListBuilder.create(), PartPose.offset(4.5F, 2.7F, 0.2F));

		PartDefinition SmallTumor_r8 = LeftShoulderTumor.addOrReplaceChild("SmallTumor_r8", CubeListBuilder.create().texOffs(92, 42).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2297F, 0.2246F, 0.1432F));

		PartDefinition LeftForearm = LeftArm.addOrReplaceChild("LeftForearm", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1998F, 3.7109F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition Petal_r2 = LeftForearm.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(-8, 106).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3502F, 3.4976F, -1.0362F, 0.5144F, -0.5042F, -0.0802F));

		PartDefinition Forearm_r2 = LeftForearm.addOrReplaceChild("Forearm_r2", CubeListBuilder.create().texOffs(66, 54).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0498F, 2.7391F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftHand = LeftForearm.addOrReplaceChild("LeftHand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0498F, 5.2609F, 0.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition Petal_r3 = LeftHand.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(-8, 106).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4005F, 1.8366F, 0.9638F, -0.341F, -0.5874F, 0.1397F));

		PartDefinition Hand_r2 = LeftHand.addOrReplaceChild("Hand_r2", CubeListBuilder.create().texOffs(40, 84).addBox(-1.0F, -3.0F, -2.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4995F, 2.4782F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition LeftFingers = LeftHand.addOrReplaceChild("LeftFingers", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1918F, 4.8275F, 0.15F, 0.0F, 3.1416F, 0.0F));

		PartDefinition LeftFinger1 = LeftFingers.addOrReplaceChild("LeftFinger1", CubeListBuilder.create(), PartPose.offset(-0.6086F, 0.2F, -0.85F));

		PartDefinition Claw_r5 = LeftFinger1.addOrReplaceChild("Claw_r5", CubeListBuilder.create().texOffs(40, 99).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r5 = LeftFinger1.addOrReplaceChild("Finger_r5", CubeListBuilder.create().texOffs(100, 30).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftFinger2 = LeftFingers.addOrReplaceChild("LeftFinger2", CubeListBuilder.create(), PartPose.offset(-0.6086F, 0.0F, 0.15F));

		PartDefinition Claw_r6 = LeftFinger2.addOrReplaceChild("Claw_r6", CubeListBuilder.create().texOffs(48, 99).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r6 = LeftFinger2.addOrReplaceChild("Finger_r6", CubeListBuilder.create().texOffs(100, 90).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftFinger3 = LeftFingers.addOrReplaceChild("LeftFinger3", CubeListBuilder.create(), PartPose.offset(-0.6086F, 0.2F, 1.15F));

		PartDefinition Claw_r7 = LeftFinger3.addOrReplaceChild("Claw_r7", CubeListBuilder.create().texOffs(56, 99).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Finger_r7 = LeftFinger3.addOrReplaceChild("Finger_r7", CubeListBuilder.create().texOffs(100, 94).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftThumb = LeftFingers.addOrReplaceChild("LeftThumb", CubeListBuilder.create(), PartPose.offset(1.3259F, -0.4F, 0.65F));

		PartDefinition Claw_r8 = LeftThumb.addOrReplaceChild("Claw_r8", CubeListBuilder.create().texOffs(8, 100).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2827F, 2.9507F, 0.5F, 0.0F, 0.0F, 0.0436F));

		PartDefinition Finger_r8 = LeftThumb.addOrReplaceChild("Finger_r8", CubeListBuilder.create().texOffs(100, 98).addBox(-1.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3827F, 0.9507F, 0.0F, 0.0F, 0.0F, 0.0436F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTumor(RightArmForearmTumors,Mth.sin(ageInTicks/8)/8);
		animateTumor(LeftShoulderTumor,-Mth.sin(-ageInTicks/7)/6);
		animateTumor(RightArmShoulderTumors,Mth.sin(ageInTicks/7)/8);
		animateTentacleX(RightArm,Mth.sin(ageInTicks/5)/6);
		animateTentacleX(LeftArm,Mth.cos(ageInTicks/4)/7);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public List<ModelPart> getModelList() {
		return List.of(segment,Arms,RightArm,RightForearm,RightHand,RightFingers);
	}
}