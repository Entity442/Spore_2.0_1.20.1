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

public class ReaperMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Arms;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmMidSeg;
	private final ModelPart Tumor6;
	private final ModelPart LeftSickle;
	private final ModelPart LeftSickleEndSeg;
	private final ModelPart RightArm;
	private final ModelPart TumorClump3;
	private final ModelPart RightArmMidSeg;
	private final ModelPart RightSickle;
	private final ModelPart RightSickleEndSeg;
	private final ModelPart Head;
	private final ModelPart HeadTop;
	private final ModelPart PetalCrown;
	private final ModelPart Nose;
	private final ModelPart Jaw;
	private final ModelPart Tumor5;
	private final ModelPart headwear;

	public ReaperMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Arms = this.segment.getChild("Arms");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmMidSeg = this.LeftArm.getChild("LeftArmMidSeg");
		this.Tumor6 = this.LeftArmMidSeg.getChild("Tumor6");
		this.LeftSickle = this.LeftArmMidSeg.getChild("LeftSickle");
		this.LeftSickleEndSeg = this.LeftSickle.getChild("LeftSickleEndSeg");
		this.RightArm = this.Arms.getChild("RightArm");
		this.TumorClump3 = this.RightArm.getChild("TumorClump3");
		this.RightArmMidSeg = this.RightArm.getChild("RightArmMidSeg");
		this.RightSickle = this.RightArmMidSeg.getChild("RightSickle");
		this.RightSickleEndSeg = this.RightSickle.getChild("RightSickleEndSeg");
		this.Head = this.segment.getChild("Head");
		this.HeadTop = this.Head.getChild("HeadTop");
		this.PetalCrown = this.HeadTop.getChild("PetalCrown");
		this.Nose = this.Head.getChild("Nose");
		this.Jaw = this.Head.getChild("Jaw");
		this.Tumor5 = this.Head.getChild("Tumor5");
		this.headwear = this.Head.getChild("headwear");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Arms = segment.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -4.25F, 0.2F, 0.0F, -1.5708F, 0.0F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2F, 0.15F, 1.1F, -0.5672F, -0.192F, 0.0F));

		PartDefinition ElbowClaw_r1 = LeftArm.addOrReplaceChild("ElbowClaw_r1", CubeListBuilder.create().texOffs(32, 65).addBox(1.0F, 0.0F, -1.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0954F, 9.3F, -5.0542F, 1.3352F, 0.0F, 0.0F));

		PartDefinition Petal_r1 = LeftArm.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5954F, 5.7F, -1.9542F, 0.0F, 0.0F, 0.2967F));

		PartDefinition Petal_r2 = LeftArm.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4046F, 3.5F, -1.9542F, 0.1568F, 0.0408F, 0.112F));

		PartDefinition TornClothing_r1 = LeftArm.addOrReplaceChild("TornClothing_r1", CubeListBuilder.create().texOffs(104, 22).addBox(-2.0F, -4.5F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9673F, 3.5722F, -2.5809F, -2.7403F, 0.0102F, 3.1175F));

		PartDefinition ArmSeg_r1 = LeftArm.addOrReplaceChild("ArmSeg_r1", CubeListBuilder.create().texOffs(54, 48).addBox(-0.9F, 0.4F, -1.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5954F, -1.0F, -1.0542F, -0.4014F, 0.0F, 0.0F));

		PartDefinition LeftArmMidSeg = LeftArm.addOrReplaceChild("LeftArmMidSeg", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8954F, 11.8F, -5.2542F, 0.0F, 0.0873F, 0.0F));

		PartDefinition ArmSpikes_r1 = LeftArmMidSeg.addOrReplaceChild("ArmSpikes_r1", CubeListBuilder.create().texOffs(0, 83).addBox(-1.0F, -3.0F, -2.0F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -4.7F, -5.8F, -0.576F, 0.0F, 0.0F));

		PartDefinition TornClothing_r2 = LeftArmMidSeg.addOrReplaceChild("TornClothing_r2", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, -1.6F, -3.9F, 0.1052F, -0.2536F, -0.1737F));

		PartDefinition TornClothing_r3 = LeftArmMidSeg.addOrReplaceChild("TornClothing_r3", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1F, -3.5F, 0.0874F, -0.0363F, 0.0776F));

		PartDefinition ArmSeg_r2 = LeftArmMidSeg.addOrReplaceChild("ArmSeg_r2", CubeListBuilder.create().texOffs(32, 72).addBox(-0.9F, -1.6F, -1.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.3F, -1.3F, -1.0F, -2.1642F, 0.0F, 0.0F));

		PartDefinition ElbowClaw_r2 = LeftArmMidSeg.addOrReplaceChild("ElbowClaw_r2", CubeListBuilder.create().texOffs(6, 92).addBox(1.0F, -2.0F, -1.0F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 0.0F, 0.0F, 0.7418F, 0.0F, 0.0F));

		PartDefinition Tumor6 = LeftArmMidSeg.addOrReplaceChild("Tumor6", CubeListBuilder.create(), PartPose.offset(0.9162F, -1.9657F, -1.1123F));

		PartDefinition Tumor_r1 = Tumor6.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(0, 53).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.0F)), PartPose.offsetAndRotation(0.2839F, 2.6657F, -1.8877F, 0.0212F, 0.366F, 0.2295F));

		PartDefinition LeftSickle = LeftArmMidSeg.addOrReplaceChild("LeftSickle", CubeListBuilder.create(), PartPose.offset(0.2F, -5.4F, -7.8F));

		PartDefinition ArmSeg_r3 = LeftSickle.addOrReplaceChild("ArmSeg_r3", CubeListBuilder.create().texOffs(74, 70).addBox(0.1F, 3.4F, -1.0F, 2.0F, 11.0F, 3.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-0.9F, -4.5F, 0.4F, -0.2793F, 0.0F, 0.0F));

		PartDefinition LeftSickleEndSeg = LeftSickle.addOrReplaceChild("LeftSickleEndSeg", CubeListBuilder.create(), PartPose.offset(0.2F, 8.3779F, -2.9949F));

		PartDefinition Blade_r1 = LeftSickleEndSeg.addOrReplaceChild("Blade_r1", CubeListBuilder.create().texOffs(24, 41).addBox(0.0F, -2.0F, -3.0F, 0.0F, 17.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.9779F, 2.4949F, 0.3142F, 0.0F, 0.0F));

		PartDefinition SickleSeg_r1 = LeftSickleEndSeg.addOrReplaceChild("SickleSeg_r1", CubeListBuilder.create().texOffs(44, 84).addBox(0.1F, -2.4397F, -1.7942F, 2.0F, 6.0F, 3.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(-1.1F, 1.5221F, 0.8949F, 0.3665F, 0.0F, 0.0F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.2F, -0.15F, 1.3F, -0.5236F, 0.192F, 0.0F));

		PartDefinition ElbowClaw_r3 = RightArm.addOrReplaceChild("ElbowClaw_r3", CubeListBuilder.create().texOffs(32, 65).addBox(1.0F, 0.0F, -1.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2011F, 9.6F, -5.2194F, 1.3352F, 0.0F, 0.0F));

		PartDefinition Petal_r3 = RightArm.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1011F, 9.5F, -3.1194F, 0.0039F, 0.1915F, -0.1409F));

		PartDefinition TornClothing_r4 = RightArm.addOrReplaceChild("TornClothing_r4", CubeListBuilder.create().texOffs(104, 22).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2255F, 0.8F, -2.5506F, -0.4014F, 0.0068F, 0.0161F));

		PartDefinition ArmSeg_r4 = RightArm.addOrReplaceChild("ArmSeg_r4", CubeListBuilder.create().texOffs(54, 48).addBox(-0.9F, 0.4F, -1.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7011F, -0.7F, -1.2194F, -0.4014F, 0.0F, 0.0F));

		PartDefinition TumorClump3 = RightArm.addOrReplaceChild("TumorClump3", CubeListBuilder.create(), PartPose.offset(-1.3479F, 1.1071F, -2.2451F));

		PartDefinition cube_r1 = TumorClump3.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 53).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.3F)), PartPose.offsetAndRotation(2.5468F, 2.8929F, -1.8743F, -0.017F, -0.0683F, -0.2065F));

		PartDefinition cube_r2 = TumorClump3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 53).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-1.3F)), PartPose.offsetAndRotation(1.0468F, 1.7929F, -0.8743F, 0.2187F, 0.29F, -0.1285F));

		PartDefinition RightArmMidSeg = RightArm.addOrReplaceChild("RightArmMidSeg", CubeListBuilder.create(), PartPose.offset(-1.2011F, 11.8F, -5.9194F));

		PartDefinition ArmSpikes_r2 = RightArmMidSeg.addOrReplaceChild("ArmSpikes_r2", CubeListBuilder.create().texOffs(0, 83).addBox(-1.0F, -3.0F, -2.0F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -4.4F, -5.3F, -0.576F, 0.0F, 0.0F));

		PartDefinition TornClothing_r5 = RightArmMidSeg.addOrReplaceChild("TornClothing_r5", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8756F, -1.5F, -8.3312F, 0.0F, 0.0F, -0.1047F));

		PartDefinition TornClothing_r6 = RightArmMidSeg.addOrReplaceChild("TornClothing_r6", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3244F, -1.1F, -4.3312F, -0.0364F, -0.1348F, 0.2643F));

		PartDefinition TornClothing_r7 = RightArmMidSeg.addOrReplaceChild("TornClothing_r7", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0F, -2.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4244F, 0.2F, -1.7312F, 0.1021F, -0.0235F, 0.2257F));

		PartDefinition ArmSeg_r5 = RightArmMidSeg.addOrReplaceChild("ArmSeg_r5", CubeListBuilder.create().texOffs(32, 72).addBox(-0.9F, -1.6F, -1.0F, 3.0F, 10.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.5F, -1.0F, -0.5F, -2.1642F, 0.0F, 0.0F));

		PartDefinition ElbowClaw_r4 = RightArmMidSeg.addOrReplaceChild("ElbowClaw_r4", CubeListBuilder.create().texOffs(6, 92).addBox(1.0F, -2.0F, -1.0F, 0.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.3F, 0.5F, 0.7418F, 0.0F, 0.0F));

		PartDefinition RightSickle = RightArmMidSeg.addOrReplaceChild("RightSickle", CubeListBuilder.create(), PartPose.offset(0.1F, -4.4F, -6.9F));

		PartDefinition ArmSeg_r6 = RightSickle.addOrReplaceChild("ArmSeg_r6", CubeListBuilder.create().texOffs(74, 70).addBox(0.1F, 3.4F, -1.0F, 2.0F, 11.0F, 3.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-1.0F, -5.2F, 0.0F, -0.2793F, 0.0F, 0.0F));

		PartDefinition RightSickleEndSeg = RightSickle.addOrReplaceChild("RightSickleEndSeg", CubeListBuilder.create(), PartPose.offset(0.1F, 7.7779F, -3.3949F));

		PartDefinition Blade_r2 = RightSickleEndSeg.addOrReplaceChild("Blade_r2", CubeListBuilder.create().texOffs(24, 41).addBox(0.0F, -2.0F, -3.0F, 0.0F, 17.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0779F, 2.4949F, 0.3142F, 0.0F, 0.0F));

		PartDefinition SickleSeg_r2 = RightSickleEndSeg.addOrReplaceChild("SickleSeg_r2", CubeListBuilder.create().texOffs(44, 84).addBox(0.1F, -2.4397F, -1.7942F, 2.0F, 6.0F, 3.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(-1.1F, 1.4221F, 0.8949F, 0.3665F, 0.0F, 0.0F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.4F, 0.8F, -2.9F, -1.7181F, 0.4755F, -1.6386F));

		PartDefinition Petal_r4 = Head.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.302F, -6.7281F, 1.8986F, -0.0873F, 0.0174F, -0.0015F));

		PartDefinition Petal_r5 = Head.addOrReplaceChild("Petal_r5", CubeListBuilder.create().texOffs(48, 34).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8764F, -5.5547F, -7.272F, 2.6033F, -1.0056F, -2.87F));

		PartDefinition Petal_r6 = Head.addOrReplaceChild("Petal_r6", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.498F, -8.1281F, -5.3014F, 0.1222F, 0.0F, -0.1047F));

		PartDefinition HeadTop = Head.addOrReplaceChild("HeadTop", CubeListBuilder.create().texOffs(0, 0).addBox(-5.05F, 2.249F, -5.3986F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(24, 26).addBox(-5.05F, -4.751F, -5.3986F, 4.0F, 7.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(16, 65).addBox(-1.05F, -4.751F, -1.3986F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(104, 79).addBox(-1.05F, -4.751F, -5.3986F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(80, 26).addBox(-5.05F, 4.055F, 0.7928F, 8.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offset(1.052F, -4.5771F, -2.6028F));

		PartDefinition PetalCrown = HeadTop.addOrReplaceChild("PetalCrown", CubeListBuilder.create(), PartPose.offset(3.25F, -4.051F, 3.8014F));

		PartDefinition Petal_r7 = PetalCrown.addOrReplaceChild("Petal_r7", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, -0.8F, 2.8F, 0.1462F, 0.0839F, 0.1305F));

		PartDefinition Petal_r8 = PetalCrown.addOrReplaceChild("Petal_r8", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -1.7F, 0.8F, -0.0785F, 0.1719F, 0.4931F));

		PartDefinition Petal_r9 = PetalCrown.addOrReplaceChild("Petal_r9", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7F, -0.9F, -2.2F, -0.5034F, 0.1451F, 0.0967F));

		PartDefinition Petal_r10 = PetalCrown.addOrReplaceChild("Petal_r10", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, 0.0F, -5.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1324F, 0.0535F, -0.1125F));

		PartDefinition Nose = Head.addOrReplaceChild("Nose", CubeListBuilder.create().texOffs(60, 0).addBox(-1.4F, -0.5F, -1.9F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 7).addBox(-1.7F, 0.5F, -2.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.402F, -0.9281F, -7.4014F));

		PartDefinition NoseGrowth_r1 = Nose.addOrReplaceChild("NoseGrowth_r1", CubeListBuilder.create().texOffs(92, 86).addBox(-1.0F, 0.6F, -0.9F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 1.0F, -1.3F, 0.0138F, -0.1565F, -0.0883F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -0.5782F, -5.9578F, 8.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F))
		.texOffs(38, 41).addBox(-4.0F, -1.3782F, -5.9578F, 8.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.002F, -0.0781F, -1.1514F, 0.5411F, 0.0F, 0.0F));

		PartDefinition Tumor5 = Head.addOrReplaceChild("Tumor5", CubeListBuilder.create(), PartPose.offset(3.8005F, -1.6951F, 0.3153F));

		PartDefinition NeckTumour_r1 = Tumor5.addOrReplaceChild("NeckTumour_r1", CubeListBuilder.create().texOffs(0, 53).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.9F)), PartPose.offsetAndRotation(1.1015F, 2.5671F, -1.7167F, 0.1109F, 0.4158F, -0.0842F));

		PartDefinition headwear = Head.addOrReplaceChild("headwear", CubeListBuilder.create().texOffs(93, 116).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.51F)), PartPose.offsetAndRotation(0.4F, -5.8F, -4.35F, -0.1304F, -0.0114F, -0.0865F));

		PartDefinition headwear2_r1 = headwear.addOrReplaceChild("headwear2_r1", CubeListBuilder.create().texOffs(59, 111).addBox(-8.0F, -32.0F, -6.0F, 16.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.5F, -24.0F, -1.5708F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/4)/6;
		float val1 = Mth.sin(ageInTicks/6)/7;
		float val2 = Mth.cos(ageInTicks/5)/4;
		animateTentacleX(LeftArm,val2);
		animateTentacleX(LeftArmMidSeg,val1);
		animateTentacleX(LeftSickle,val);
		animateTentacleX(RightArm,val1);
		animateTentacleX(RightArmMidSeg,val);
		animateTentacleX(RightSickle,val2);
		animateTentacleX(Jaw,val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}