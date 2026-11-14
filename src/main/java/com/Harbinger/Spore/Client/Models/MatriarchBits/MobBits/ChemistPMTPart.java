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

public class ChemistPMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Torso;
	private final ModelPart ActualTorso;
	private final ModelPart BackTendril1;
	private final ModelPart r3seg2;
	private final ModelPart r3seg3;
	private final ModelPart Tank;
	private final ModelPart Clockhand1;
	private final ModelPart ClockHand2;
	private final ModelPart LeftArm;

	public ChemistPMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Torso = this.segment.getChild("Torso");
		this.ActualTorso = this.Torso.getChild("ActualTorso");
		this.BackTendril1 = this.Torso.getChild("BackTendril1");
		this.r3seg2 = this.BackTendril1.getChild("r3seg2");
		this.r3seg3 = this.r3seg2.getChild("r3seg3");
		this.Tank = this.Torso.getChild("Tank");
		this.Clockhand1 = this.Tank.getChild("Clockhand1");
		this.ClockHand2 = this.Tank.getChild("ClockHand2");
		this.LeftArm = this.Torso.getChild("LeftArm");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Torso = segment.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition ActualTorso = Torso.addOrReplaceChild("ActualTorso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 8.0F, 4.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition TorsoApronBottom_r1 = ActualTorso.addOrReplaceChild("TorsoApronBottom_r1", CubeListBuilder.create().texOffs(37, 117).addBox(-4.0F, -0.5398F, -3.2598F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(30, 17).addBox(-4.0F, -0.5398F, -3.2598F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.9F, -0.1745F, 0.0F, 0.0F));

		PartDefinition HazmatSkeletonTorso_r1 = ActualTorso.addOrReplaceChild("HazmatSkeletonTorso_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, -16.5812F, 0.7592F, -0.2007F, 0.0F, 0.0F));

		PartDefinition TorsoTopInterior_r1 = ActualTorso.addOrReplaceChild("TorsoTopInterior_r1", CubeListBuilder.create().texOffs(100, 26).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(0, 117).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.1F))
		.texOffs(30, 28).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -17.2F, -1.2F, -0.3054F, 0.0F, 0.0F));

		PartDefinition BackTendril1 = Torso.addOrReplaceChild("BackTendril1", CubeListBuilder.create().texOffs(12, 67).addBox(-0.8472F, -5.1132F, -1.1224F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2831F, -4.3699F, -5.2462F, 1.5699F, -1.0383F, -0.1316F));

		PartDefinition r3seg2 = BackTendril1.addOrReplaceChild("r3seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1666F, -8.0766F, -0.1369F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg4_r1 = r3seg2.addOrReplaceChild("Seg4_r1", CubeListBuilder.create().texOffs(58, 28).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.9F, 0.8F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition r3seg3 = r3seg2.addOrReplaceChild("r3seg3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Seg5_r1 = r3seg3.addOrReplaceChild("Seg5_r1", CubeListBuilder.create().texOffs(46, 70).addBox(0.0F, -6.0F, 0.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7F, -3.15F, -1.1F, 0.4014F, 0.0F, 1.4835F));

		PartDefinition Tank = Torso.addOrReplaceChild("Tank", CubeListBuilder.create().texOffs(34, 0).addBox(-2.5F, -8.0F, -1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(124, 55).addBox(-2.5F, -6.0F, -2.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(120, 66).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -2.5F, -4.0F, -0.213F, -0.9052F, 0.1685F));

		PartDefinition Foliage8_r1 = Tank.addOrReplaceChild("Foliage8_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, -6.3F, 0.0F, 0.192F, 0.0F, -0.192F));

		PartDefinition TankTop_r1 = Tank.addOrReplaceChild("TankTop_r1", CubeListBuilder.create().texOffs(21, 87).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, 1.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition TimerGlass_r1 = Tank.addOrReplaceChild("TimerGlass_r1", CubeListBuilder.create().texOffs(121, 70).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, -1.5F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TimerPiece4_r1 = Tank.addOrReplaceChild("TimerPiece4_r1", CubeListBuilder.create().texOffs(120, 66).addBox(-1.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.5F, -1.5F, 0.0F, 0.0F, -3.1416F));

		PartDefinition TimerPiece2_r1 = Tank.addOrReplaceChild("TimerPiece2_r1", CubeListBuilder.create().texOffs(124, 55).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -3.0F, -1.5F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Clockhand1 = Tank.addOrReplaceChild("Clockhand1", CubeListBuilder.create().texOffs(124, 79).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, -2.7F, -1.0F));

		PartDefinition ClockHand2 = Tank.addOrReplaceChild("ClockHand2", CubeListBuilder.create(), PartPose.offset(0.0F, -2.7F, -1.0F));

		PartDefinition ClockHand2_r1 = ClockHand2.addOrReplaceChild("ClockHand2_r1", CubeListBuilder.create().texOffs(124, 79).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.495F, 0.195F, 0.0F, 0.0F, 0.0F, 2.3562F));

		PartDefinition LeftArm = Torso.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(54, 0).addBox(-3.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(96, 17).addBox(-3.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F))
		.texOffs(54, 9).addBox(-3.0F, 4.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(66, 28).addBox(-2.5F, 3.5F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 57).addBox(-3.0F, 7.4F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F))
		.texOffs(120, 84).addBox(-2.0F, 6.4F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F))
		.texOffs(120, 84).addBox(-2.0F, 6.4F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.03F))
		.texOffs(108, 100).addBox(-3.5F, 9.1F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-1.15F)), PartPose.offsetAndRotation(-4.0F, -10.5F, 1.65F, 1.3578F, -0.9052F, 0.1685F));

		PartDefinition Foliage3_r1 = LeftArm.addOrReplaceChild("Foliage3_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-6.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 4.1F, -2.3F, 0.1571F, 0.0698F, -0.2967F));

		PartDefinition FlameStem2_r1 = LeftArm.addOrReplaceChild("FlameStem2_r1", CubeListBuilder.create().texOffs(118, 119).addBox(-1.0F, -1.5F, -0.6539F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.41F)), PartPose.offsetAndRotation(-1.0F, 13.0433F, -4.2961F, 0.48F, 0.0F, 0.0F));

		PartDefinition FlameStem1_r1 = LeftArm.addOrReplaceChild("FlameStem1_r1", CubeListBuilder.create().texOffs(101, 115).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.0F, 6.5F, -2.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(LeftArm,Mth.sin(ageInTicks/4)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}