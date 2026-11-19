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


public class SpecterMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart LowerTorsoTumor;
	private final ModelPart LowerTorsoTendrils;
	private final ModelPart Tendril1;
	private final ModelPart Seg2Tendril1;
	private final ModelPart Seg3Tendril1;
	private final ModelPart Tendril2;
	private final ModelPart Seg2Tendril2;
	private final ModelPart Seg3Tendril2;
	private final ModelPart Tendril3;
	private final ModelPart Seg2Tendril3;
	private final ModelPart Seg3Tendril3;
	private final ModelPart Tendril4;
	private final ModelPart Seg2Tendril4;
	private final ModelPart Seg3Tendril4;
	private final ModelPart MiddleTorsoTumor;
	private final ModelPart MiddleTorsoTendrils;
	private final ModelPart Tendril5;
	private final ModelPart Seg2Tendril5;
	private final ModelPart Seg3Tendril5;
	private final ModelPart Tendril6;
	private final ModelPart Seg2Tendril6;
	private final ModelPart Seg3Tendril6;
	private final ModelPart Tendril7;
	private final ModelPart Seg2Tendril7;
	private final ModelPart Seg3Tendril7;
	private final ModelPart Tendril8;
	private final ModelPart Seg2Tendril8;
	private final ModelPart Seg3Tendril8;

	public SpecterMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LowerTorsoTumor = this.segment.getChild("LowerTorsoTumor");
		this.LowerTorsoTendrils = this.segment.getChild("LowerTorsoTendrils");
		this.Tendril1 = this.LowerTorsoTendrils.getChild("Tendril1");
		this.Seg2Tendril1 = this.Tendril1.getChild("Seg2Tendril1");
		this.Seg3Tendril1 = this.Seg2Tendril1.getChild("Seg3Tendril1");
		this.Tendril2 = this.LowerTorsoTendrils.getChild("Tendril2");
		this.Seg2Tendril2 = this.Tendril2.getChild("Seg2Tendril2");
		this.Seg3Tendril2 = this.Seg2Tendril2.getChild("Seg3Tendril2");
		this.Tendril3 = this.LowerTorsoTendrils.getChild("Tendril3");
		this.Seg2Tendril3 = this.Tendril3.getChild("Seg2Tendril3");
		this.Seg3Tendril3 = this.Seg2Tendril3.getChild("Seg3Tendril3");
		this.Tendril4 = this.LowerTorsoTendrils.getChild("Tendril4");
		this.Seg2Tendril4 = this.Tendril4.getChild("Seg2Tendril4");
		this.Seg3Tendril4 = this.Seg2Tendril4.getChild("Seg3Tendril4");
		this.MiddleTorsoTumor = this.segment.getChild("MiddleTorsoTumor");
		this.MiddleTorsoTendrils = this.segment.getChild("MiddleTorsoTendrils");
		this.Tendril5 = this.MiddleTorsoTendrils.getChild("Tendril5");
		this.Seg2Tendril5 = this.Tendril5.getChild("Seg2Tendril5");
		this.Seg3Tendril5 = this.Seg2Tendril5.getChild("Seg3Tendril5");
		this.Tendril6 = this.MiddleTorsoTendrils.getChild("Tendril6");
		this.Seg2Tendril6 = this.Tendril6.getChild("Seg2Tendril6");
		this.Seg3Tendril6 = this.Seg2Tendril6.getChild("Seg3Tendril6");
		this.Tendril7 = this.MiddleTorsoTendrils.getChild("Tendril7");
		this.Seg2Tendril7 = this.Tendril7.getChild("Seg2Tendril7");
		this.Seg3Tendril7 = this.Seg2Tendril7.getChild("Seg3Tendril7");
		this.Tendril8 = this.MiddleTorsoTendrils.getChild("Tendril8");
		this.Seg2Tendril8 = this.Tendril8.getChild("Seg2Tendril8");
		this.Seg3Tendril8 = this.Seg2Tendril8.getChild("Seg3Tendril8");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LowerTorsoTumor = segment.addOrReplaceChild("LowerTorsoTumor", CubeListBuilder.create(), PartPose.offsetAndRotation(1.3535F, 2.1822F, -3.9822F, -0.9163F, 0.0F, 0.0F));

		PartDefinition Tumor_r1 = LowerTorsoTumor.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(3, 60).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2252F, -0.3659F, -1.2435F, 1.3008F, 0.2365F, 0.5037F));

		PartDefinition Tumor_r2 = LowerTorsoTumor.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(3, 60).addBox(-3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3535F, 2.3178F, -2.0178F, 0.5672F, 0.48F, 0.0F));

		PartDefinition Tumor_r3 = LowerTorsoTumor.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(3, 60).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6465F, 3.8178F, -1.0178F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r4 = LowerTorsoTumor.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(2, 59).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3965F, 5.8178F, -4.0178F, -0.4531F, 0.272F, 1.5514F));

		PartDefinition Tumor_r5 = LowerTorsoTumor.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(3, 60).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3535F, 2.8178F, -2.0178F, -0.3927F, -0.4363F, 0.0F));

		PartDefinition Tumor_r6 = LowerTorsoTumor.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(0, 57).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6465F, 3.8178F, -0.0178F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r7 = LowerTorsoTumor.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(3, 60).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3535F, 3.8178F, -2.0178F, -0.3927F, 0.4363F, 0.0F));

		PartDefinition Tumor_r8 = LowerTorsoTumor.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(0, 57).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1737F, 3.231F, 2.2087F, -0.6981F, 0.0F, -1.0472F));

		PartDefinition LowerTorsoTendrils = segment.addOrReplaceChild("LowerTorsoTendrils", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 6.75F, 0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Tendril1 = LowerTorsoTendrils.addOrReplaceChild("Tendril1", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8837F, -1.5557F, 6.2892F, -1.0225F, 0.6614F, 0.3272F));

		PartDefinition Seg2Tendril1 = Tendril1.addOrReplaceChild("Seg2Tendril1", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0137F, -8.9634F, -0.0145F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg3Tendril1 = Seg2Tendril1.addOrReplaceChild("Seg3Tendril1", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Tendril2 = LowerTorsoTendrils.addOrReplaceChild("Tendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8837F, -0.9443F, 6.2892F, 1.2613F, 1.0309F, 2.7799F));

		PartDefinition TendrilSegment_r1 = Tendril2.addOrReplaceChild("TendrilSegment_r1", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition Seg2Tendril2 = Tendril2.addOrReplaceChild("Seg2Tendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0137F, 5.9634F, -0.0145F, 0.0F, 0.0F, 0.829F));

		PartDefinition TendrilSegment_r2 = Seg2Tendril2.addOrReplaceChild("TendrilSegment_r2", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg3Tendril2 = Seg2Tendril2.addOrReplaceChild("Seg3Tendril2", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, 6.3197F, -0.0142F, 0.0F, 0.0F, -0.9163F));

		PartDefinition Tendril3 = LowerTorsoTendrils.addOrReplaceChild("Tendril3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8837F, -0.9443F, -2.2892F, -1.0234F, 0.2993F, 1.2151F));

		PartDefinition TendrilSegment_r3 = Tendril3.addOrReplaceChild("TendrilSegment_r3", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition Seg2Tendril3 = Tendril3.addOrReplaceChild("Seg2Tendril3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0137F, 3.9634F, 0.0145F, -0.5672F, 0.0F, 0.0F));

		PartDefinition TendrilSegment_r4 = Seg2Tendril3.addOrReplaceChild("TendrilSegment_r4", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg3Tendril3 = Seg2Tendril3.addOrReplaceChild("Seg3Tendril3", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, 4.3197F, 0.0142F, 0.0F, 0.0F, -0.7418F));

		PartDefinition Tendril4 = LowerTorsoTendrils.addOrReplaceChild("Tendril4", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8837F, -7.5557F, 3.7892F, -0.8323F, 0.5328F, -0.2034F));

		PartDefinition Seg2Tendril4 = Tendril4.addOrReplaceChild("Seg2Tendril4", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0137F, -8.9634F, -0.0145F, 0.0F, 0.0F, 0.6545F));

		PartDefinition Seg3Tendril4 = Seg2Tendril4.addOrReplaceChild("Seg3Tendril4", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, -8.3197F, -0.0142F, -0.0421F, -0.0113F, -0.9161F));

		PartDefinition MiddleTorsoTumor = segment.addOrReplaceChild("MiddleTorsoTumor", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.3535F, -2.1822F, 4.9822F, -1.0908F, 0.0F, 0.0F));

		PartDefinition Tumor_r9 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r9", CubeListBuilder.create().texOffs(3, 61).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2252F, 0.3659F, 1.2435F, 1.3008F, 0.2365F, 0.5037F));

		PartDefinition Tumor_r10 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r10", CubeListBuilder.create().texOffs(0, 63).addBox(0.0F, 0.0F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3535F, -2.3178F, 2.0178F, 0.5672F, 0.48F, 0.0F));

		PartDefinition Tumor_r11 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r11", CubeListBuilder.create().texOffs(3, 61).addBox(0.0F, 0.0F, -4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6465F, -6.8178F, 1.0178F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r12 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r12", CubeListBuilder.create().texOffs(3, 59).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0202F, 0.7146F, 0.1269F, -0.5797F, 0.6921F, 1.2857F));

		PartDefinition Tumor_r13 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r13", CubeListBuilder.create().texOffs(3, 61).addBox(0.0F, 0.0F, -4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3535F, -2.8178F, 2.0178F, -0.3927F, -0.4363F, 0.0F));

		PartDefinition Tumor_r14 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r14", CubeListBuilder.create().texOffs(0, 57).addBox(0.0F, 0.0F, -6.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6465F, -3.8178F, 0.0178F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r15 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r15", CubeListBuilder.create().texOffs(3, 61).addBox(0.0F, 0.0F, -4.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3535F, -0.8178F, 2.0178F, -0.3927F, 0.4363F, 0.0F));

		PartDefinition Tumor_r16 = MiddleTorsoTumor.addOrReplaceChild("Tumor_r16", CubeListBuilder.create().texOffs(0, 57).addBox(0.0F, 0.0F, -6.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6465F, -0.8178F, 2.0178F, -0.6981F, 0.0F, -1.0472F));

		PartDefinition MiddleTorsoTendrils = segment.addOrReplaceChild("MiddleTorsoTendrils", CubeListBuilder.create(), PartPose.offset(0.5F, -1.25F, 3.0F));

		PartDefinition Tendril5 = MiddleTorsoTendrils.addOrReplaceChild("Tendril5", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8837F, -1.5557F, 2.2892F, -0.7846F, 0.1154F, -0.9707F));

		PartDefinition Seg2Tendril5 = Tendril5.addOrReplaceChild("Seg2Tendril5", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0137F, -8.9634F, -0.0145F, 0.0F, 0.0F, -0.6545F));

		PartDefinition Seg3Tendril5 = Seg2Tendril5.addOrReplaceChild("Seg3Tendril5", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0816F, -8.3197F, -0.0142F, -0.0076F, 0.043F, 0.7416F));

		PartDefinition Tendril6 = MiddleTorsoTendrils.addOrReplaceChild("Tendril6", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8837F, -3.5557F, 2.2892F, -0.7579F, 0.2539F, 1.3449F));

		PartDefinition Seg2Tendril6 = Tendril6.addOrReplaceChild("Seg2Tendril6", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0137F, -8.9634F, -0.0145F, 0.0F, 0.0F, -0.3491F));

		PartDefinition Seg3Tendril6 = Seg2Tendril6.addOrReplaceChild("Seg3Tendril6", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, 0.7418F, 0.0F, 0.0F));

		PartDefinition Tendril7 = MiddleTorsoTendrils.addOrReplaceChild("Tendril7", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8837F, -1.9443F, 2.7892F, 1.0349F, -0.2284F, -0.9036F));

		PartDefinition Seg2Tendril7 = Tendril7.addOrReplaceChild("Seg2Tendril7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0137F, 3.9634F, -0.0145F, 0.5672F, 0.0F, 0.0F));

		PartDefinition TendrilSegment_r5 = Seg2Tendril7.addOrReplaceChild("TendrilSegment_r5", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition Seg3Tendril7 = Seg2Tendril7.addOrReplaceChild("Seg3Tendril7", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0816F, 4.3197F, -0.0142F, 0.0F, 0.0F, 0.7418F));

		PartDefinition Tendril8 = MiddleTorsoTendrils.addOrReplaceChild("Tendril8", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.3042F, -4.4491F, 2.8877F, 1.5145F, -0.2508F, 0.9302F));

		PartDefinition TendrilSegment_r6 = Tendril8.addOrReplaceChild("TendrilSegment_r6", CubeListBuilder.create().texOffs(56, 12).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg2Tendril8 = Tendril8.addOrReplaceChild("Seg2Tendril8", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0138F, 6.9634F, -0.0145F, 0.0F, 0.0F, 0.7854F));

		PartDefinition TendrilSegment_r7 = Seg2Tendril8.addOrReplaceChild("TendrilSegment_r7", CubeListBuilder.create().texOffs(64, 12).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg3Tendril8 = Seg2Tendril8.addOrReplaceChild("Seg3Tendril8", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0815F, 4.3197F, -0.0142F, 0.0F, 0.0F, -0.7418F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/7)/6;
		float val1 = Mth.cos(ageInTicks/4)/7;
		float val2 = Mth.sin(ageInTicks/5)/8;
		float val3 = Mth.cos(ageInTicks/7)/5;
		float val4 = Mth.sin(ageInTicks/6)/9;
		animateTumor(LowerTorsoTumor,Mth.sin(ageInTicks/6)/10);
		animateTumor(MiddleTorsoTumor,Mth.cos(ageInTicks/7)/10);
		animateTentacleZ(Tendril1,val2);
		animateTentacleZ(Seg2Tendril1,val2);
		animateTentacleZ(Seg3Tendril1,val2);
		animateTentacleX(Tendril2,val);
		animateTentacleX(Seg2Tendril2,val);
		animateTentacleX(Seg3Tendril2,val);
		animateTentacleZ(Tendril3,val4);
		animateTentacleZ(Seg2Tendril3,val4);
		animateTentacleZ(Seg3Tendril3,val4);
		animateTentacleX(Tendril4,val3);
		animateTentacleX(Seg2Tendril4,val3);
		animateTentacleX(Seg3Tendril4,val3);
		animateTentacleX(Tendril5,val1);
		animateTentacleX(Seg2Tendril5,val1);
		animateTentacleX(Seg3Tendril5,val1);
		animateTentacleZ(Tendril6,-val4);
		animateTentacleZ(Seg2Tendril6,-val4);
		animateTentacleZ(Seg3Tendril6,-val4);
		animateTentacleX(Tendril7,-val1);
		animateTentacleX(Seg2Tendril7,-val1);
		animateTentacleX(Seg3Tendril7,-val1);
		animateTentacleX(Tendril8,-val3);
		animateTentacleX(Seg2Tendril8,-val3);
		animateTentacleX(Seg3Tendril8,-val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}