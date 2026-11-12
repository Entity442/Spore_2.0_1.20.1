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

public class NaiadBMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Torso;
	private final ModelPart ActualTorso;
	private final ModelPart UpperChest;
	private final ModelPart LowerChest;
	private final ModelPart Head;
	private final ModelPart LowerJaw;
	private final ModelPart Fins;
	private final ModelPart HeadFoliage;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart RightArmTop;
	private final ModelPart Coral;
	private final ModelPart RightArmBottom;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmTop;
	private final ModelPart Shell;
	private final ModelPart LeftArmBottom;

	public NaiadBMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Torso = this.segment.getChild("Torso");
		this.ActualTorso = this.Torso.getChild("ActualTorso");
		this.UpperChest = this.ActualTorso.getChild("UpperChest");
		this.LowerChest = this.ActualTorso.getChild("LowerChest");
		this.Head = this.Torso.getChild("Head");
		this.LowerJaw = this.Head.getChild("LowerJaw");
		this.Fins = this.Head.getChild("Fins");
		this.HeadFoliage = this.Head.getChild("HeadFoliage");
		this.Arms = this.Torso.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightArmTop = this.RightArm.getChild("RightArmTop");
		this.Coral = this.RightArmTop.getChild("Coral");
		this.RightArmBottom = this.RightArm.getChild("RightArmBottom");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmTop = this.LeftArm.getChild("LeftArmTop");
		this.Shell = this.LeftArmTop.getChild("Shell");
		this.LeftArmBottom = this.LeftArm.getChild("LeftArmBottom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Torso = segment.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, -1.6573F, 0.0852F, -3.1227F));

		PartDefinition ActualTorso = Torso.addOrReplaceChild("ActualTorso", CubeListBuilder.create(), PartPose.offset(0.0F, 3.0F, -3.0F));

		PartDefinition UpperChest = ActualTorso.addOrReplaceChild("UpperChest", CubeListBuilder.create().texOffs(28, 28).addBox(-4.4944F, -6.399F, -3.1147F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offset(-0.0056F, -8.601F, 2.1147F));

		PartDefinition ActualBra_r1 = UpperChest.addOrReplaceChild("ActualBra_r1", CubeListBuilder.create().texOffs(29, 32).addBox(-4.0F, -1.0F, -0.8999F, 8.0F, 4.0F, 3.0F, new CubeDeformation(0.1F))
		.texOffs(3, 29).addBox(-4.0F, -1.0F, -0.8999F, 8.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.25F, -2.25F, -0.0873F, 0.0F, 0.0F));

		PartDefinition GillFoliage4_r1 = UpperChest.addOrReplaceChild("GillFoliage4_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4056F, 1.801F, -3.2146F, 1.9846F, -0.7941F, 1.5625F));

		PartDefinition GillFoliage1_r1 = UpperChest.addOrReplaceChild("GillFoliage1_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7944F, 1.901F, -3.4147F, 1.3738F, -0.7941F, 1.5625F));

		PartDefinition BackFin1_r1 = UpperChest.addOrReplaceChild("BackFin1_r1", CubeListBuilder.create().texOffs(0, 81).addBox(-1.0F, -4.0F, -2.0F, 0.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0056F, -3.099F, 3.8853F, 0.0699F, -0.0348F, -0.0024F));

		PartDefinition UpperChest_r1 = UpperChest.addOrReplaceChild("UpperChest_r1", CubeListBuilder.create().texOffs(0, 28).addBox(-4.0F, -2.0F, -1.0F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4944F, -4.399F, -2.1147F, 0.0873F, 0.0F, 0.0F));

		PartDefinition LowerChest = ActualTorso.addOrReplaceChild("LowerChest", CubeListBuilder.create(), PartPose.offset(0.0598F, -6.1195F, 1.7328F));

		PartDefinition GillFoliage6_r1 = LowerChest.addOrReplaceChild("GillFoliage6_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1402F, 2.5195F, -2.0328F, 1.7207F, -0.4896F, 1.7592F));

		PartDefinition GillFoliage5_r1 = LowerChest.addOrReplaceChild("GillFoliage5_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3402F, 1.1195F, -2.0328F, 1.241F, -0.5574F, 1.6274F));

		PartDefinition GillFoliage3_r1 = LowerChest.addOrReplaceChild("GillFoliage3_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1598F, 2.9195F, -1.4328F, 1.2516F, -0.7941F, 1.5625F));

		PartDefinition GillFoliage2_r1 = LowerChest.addOrReplaceChild("GillFoliage2_r1", CubeListBuilder.create().texOffs(44, 97).addBox(-1.0F, 0.0F, -2.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8598F, 1.2195F, -2.0328F, 1.5832F, -0.7941F, 1.5625F));

		PartDefinition BackFin2_r1 = LowerChest.addOrReplaceChild("BackFin2_r1", CubeListBuilder.create().texOffs(52, 81).addBox(-1.0F, -3.0F, -2.0F, 0.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9402F, -0.6806F, 4.2672F, 0.0699F, 0.0348F, 0.0024F));

		PartDefinition LowerChest_r1 = LowerChest.addOrReplaceChild("LowerChest_r1", CubeListBuilder.create().texOffs(34, 10).addBox(-4.0F, -2.0F, 0.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0598F, 0.0195F, -1.4328F, 0.2269F, 0.0F, 0.0F));

		PartDefinition Head = Torso.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.9F, -6.3F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(20, 48).addBox(-4.0F, -1.9F, -2.3F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.1F, -1.7F, -0.9599F, 0.0F, 0.0F));

		PartDefinition Ear2_r1 = Head.addOrReplaceChild("Ear2_r1", CubeListBuilder.create().texOffs(42, 73).addBox(0.0F, -4.5F, -2.0F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(42, 73).addBox(-8.2F, -4.5F, -2.0F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1F, -7.4F, 0.8F, -0.1047F, 0.0F, 0.0F));

		PartDefinition LowerJaw = Head.addOrReplaceChild("LowerJaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6278F, -2.1397F, -0.0873F, 0.0F, 0.0F));

		PartDefinition SideTeeth2_r1 = LowerJaw.addOrReplaceChild("SideTeeth2_r1", CubeListBuilder.create().texOffs(36, 55).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8F, -0.3396F, -2.2238F, 1.5708F, 1.501F, 1.5708F));

		PartDefinition SideTeeth1_r1 = LowerJaw.addOrReplaceChild("SideTeeth1_r1", CubeListBuilder.create().texOffs(36, 54).addBox(-2.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8F, -0.4001F, -2.1189F, 1.5708F, -1.501F, -1.5708F));

		PartDefinition FrontTeeth_r1 = LowerJaw.addOrReplaceChild("FrontTeeth_r1", CubeListBuilder.create().texOffs(92, 12).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8173F, -4.3375F, 0.2269F, 0.0F, 0.0F));

		PartDefinition LowerJawMain_r1 = LowerJaw.addOrReplaceChild("LowerJawMain_r1", CubeListBuilder.create().texOffs(0, 40).addBox(-4.0F, -0.0212F, -4.2864F, 8.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2711F, -0.0865F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Fins = Head.addOrReplaceChild("Fins", CubeListBuilder.create(), PartPose.offset(0.0F, 28.4F, 2.6F));

		PartDefinition HeadFin3_r1 = Fins.addOrReplaceChild("HeadFin3_r1", CubeListBuilder.create().texOffs(56, 28).addBox(-1.0F, -4.0F, -5.0F, 0.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -34.1F, -0.5F, -0.6102F, 0.03F, 0.0429F));

		PartDefinition HeadFin2_r1 = Fins.addOrReplaceChild("HeadFin2_r1", CubeListBuilder.create().texOffs(92, 82).addBox(-1.0F, -3.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -32.1F, 0.5F, 0.0F, -0.0524F, 0.0F));

		PartDefinition HeadFin1_r1 = Fins.addOrReplaceChild("HeadFin1_r1", CubeListBuilder.create().texOffs(70, 94).addBox(-1.0F, -4.0F, -2.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -36.0F, -4.4F, 0.0F, 0.0F, -0.0349F));

		PartDefinition HeadFoliage = Head.addOrReplaceChild("HeadFoliage", CubeListBuilder.create().texOffs(0, 46).addBox(-1.0F, -36.0F, -9.2F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 28.1F, 2.9F));

		PartDefinition SeaGrass2_r1 = HeadFoliage.addOrReplaceChild("SeaGrass2_r1", CubeListBuilder.create().texOffs(52, 91).addBox(0.0F, -1.5F, -2.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2654F, -37.2231F, -4.2182F, -3.1416F, 0.2356F, 3.1067F));

		PartDefinition SeaGrass1_r1 = HeadFoliage.addOrReplaceChild("SeaGrass1_r1", CubeListBuilder.create().texOffs(92, 48).addBox(-1.0F, -3.0F, -3.0F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9F, -35.7F, -7.2F, 0.0F, 0.7069F, -0.0349F));

		PartDefinition Arms = Torso.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, -2.0F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6F, 0.1F, 0.1F, -1.9199F, 0.2443F, -0.1896F));

		PartDefinition RightArmTop = RightArm.addOrReplaceChild("RightArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightArmTop_r1 = RightArmTop.addOrReplaceChild("RightArmTop_r1", CubeListBuilder.create().texOffs(80, 43).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 0.9F, -0.2F, 0.0F, 0.0F, 0.0873F));

		PartDefinition Coral = RightArmTop.addOrReplaceChild("Coral", CubeListBuilder.create(), PartPose.offset(4.6F, 26.9F, 4.1F));

		PartDefinition CoralFan4_r1 = Coral.addOrReplaceChild("CoralFan4_r1", CubeListBuilder.create().texOffs(98, 37).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2922F, -24.7264F, -5.3399F, -2.4607F, 0.2629F, 1.7669F));

		PartDefinition CoralFan3_r1 = Coral.addOrReplaceChild("CoralFan3_r1", CubeListBuilder.create().texOffs(98, 32).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4982F, -27.2F, -5.41F, -2.4551F, -0.2871F, 1.3313F));

		PartDefinition CoralFan2_r1 = Coral.addOrReplaceChild("CoralFan2_r1", CubeListBuilder.create().texOffs(66, 43).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0982F, -25.5F, -6.81F, 0.0F, -1.9897F, 0.0F));

		PartDefinition CoralFan1_r1 = Coral.addOrReplaceChild("CoralFan1_r1", CubeListBuilder.create().texOffs(98, 72).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7982F, -25.5F, -4.11F, 0.0F, 0.2793F, 0.0F));

		PartDefinition RightArmBottom = RightArm.addOrReplaceChild("RightArmBottom", CubeListBuilder.create(), PartPose.offset(-1.8F, 4.9F, 0.2F));

		PartDefinition RightArmFin_r1 = RightArmBottom.addOrReplaceChild("RightArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-1.6298F, -2.824F, -0.1099F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 2.6F, 1.1F, 0.32F, -1.2426F, -0.2154F));

		PartDefinition RightArmBottom_r1 = RightArmBottom.addOrReplaceChild("RightArmBottom_r1", CubeListBuilder.create().texOffs(76, 73).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.6F, 1.8F, -0.4F, 0.0F, 0.0F, -0.0436F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.6F, 0.1F, 0.1F, -2.1285F, -0.1169F, -0.8607F));

		PartDefinition LeftArmTop = LeftArm.addOrReplaceChild("LeftArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftArmTop_r1 = LeftArmTop.addOrReplaceChild("LeftArmTop_r1", CubeListBuilder.create().texOffs(80, 64).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 0.9F, -0.2F, 0.0F, 0.0F, -0.0873F));

		PartDefinition Shell = LeftArmTop.addOrReplaceChild("Shell", CubeListBuilder.create().texOffs(98, 119).addBox(-4.0297F, -0.7857F, -5.3104F, 9.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(36, 113).addBox(-4.0297F, -0.7857F, -5.3104F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.25F))
		.texOffs(35, 122).addBox(-1.5297F, -2.7857F, -2.8104F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(110, 63).addBox(-4.0297F, -0.7857F, 0.6896F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 122).addBox(-4.0297F, -0.7857F, 0.6896F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(3.5733F, 10.8069F, -0.7274F, -3.0839F, 0.3741F, -1.5781F));

		PartDefinition shell_segment_r1 = Shell.addOrReplaceChild("shell_segment_r1", CubeListBuilder.create().texOffs(116, 17).addBox(0.0F, -1.0F, 0.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9703F, 0.7143F, 0.6896F, 0.0F, -0.2618F, 0.0F));

		PartDefinition shell_middle_r1 = Shell.addOrReplaceChild("shell_middle_r1", CubeListBuilder.create().texOffs(12, 112).addBox(-4.0F, -0.5F, 0.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5297F, -1.7857F, -2.8104F, 0.0F, 0.3927F, 0.0F));

		PartDefinition shell_coral_r1 = Shell.addOrReplaceChild("shell_coral_r1", CubeListBuilder.create().texOffs(68, 121).addBox(-4.5F, -6.5F, 0.0F, 9.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5297F, 1.7143F, -3.0604F, 0.3203F, 0.1332F, -0.025F));

		PartDefinition LeftArmBottom = LeftArm.addOrReplaceChild("LeftArmBottom", CubeListBuilder.create(), PartPose.offset(1.8F, 4.9F, 0.2F));

		PartDefinition LeftArmFin_r1 = LeftArmBottom.addOrReplaceChild("LeftArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-0.2536F, -2.8222F, -0.153F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 2.6F, -0.5F, 0.0548F, 1.188F, -0.0382F));

		PartDefinition LeftArmBottom_r1 = LeftArmBottom.addOrReplaceChild("LeftArmBottom_r1", CubeListBuilder.create().texOffs(16, 80).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.3F, 1.8F, -0.4F, 0.0F, 0.0F, 0.0436F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		float ve = Mth.sin(ageInTicks/6)/5;
		animateTentacleZ(RightArm,val);
		animateTentacleY(Torso,Mth.cos(ageInTicks/4)/5);
		animateTentacleX(LowerJaw,ve +0.2f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}