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

public class ChemistMMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Torso;
	private final ModelPart RightArm;
	private final ModelPart GasNozzle;
	private final ModelPart MainHandle;
	private final ModelPart Spout;
	private final ModelPart ActualTorso;
	private final ModelPart Tank;
	private final ModelPart BackTendril1;
	private final ModelPart r3seg2;
	private final ModelPart r3seg3;

	public ChemistMMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Torso = this.segment.getChild("Torso");
		this.RightArm = this.Torso.getChild("RightArm");
		this.GasNozzle = this.RightArm.getChild("GasNozzle");
		this.MainHandle = this.GasNozzle.getChild("MainHandle");
		this.Spout = this.GasNozzle.getChild("Spout");
		this.ActualTorso = this.Torso.getChild("ActualTorso");
		this.Tank = this.Torso.getChild("Tank");
		this.BackTendril1 = this.Torso.getChild("BackTendril1");
		this.r3seg2 = this.BackTendril1.getChild("r3seg2");
		this.r3seg3 = this.r3seg2.getChild("r3seg3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Torso = segment.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition RightArm = Torso.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -2.0F, -1.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(112, 17).addBox(-1.0F, -2.0F, -1.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.0F, -9.0F, 8.0F, 1.6144F, 0.0F, 0.0F));

		PartDefinition Foliage1_r1 = RightArm.addOrReplaceChild("Foliage1_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-6.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8F, 0.6F, 0.1F, -0.3142F, 0.0F, 0.3142F));

		PartDefinition GasNozzle = RightArm.addOrReplaceChild("GasNozzle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8F, 2.6F, 1.0F, 3.1067F, 0.0F, 0.0F));

		PartDefinition MainHandle = GasNozzle.addOrReplaceChild("MainHandle", CubeListBuilder.create().texOffs(120, 123).addBox(12.5F, -6.0F, 0.4F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(116, 118).addBox(12.5F, -3.0F, 0.4F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(122, 114).addBox(12.5F, -6.0F, 3.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(107, 122).addBox(12.5F, -8.0F, 0.4F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(99, 124).addBox(12.5F, -10.0F, 1.4F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-13.4F, 2.219F, -2.4158F));

		PartDefinition NozzleTop_r1 = MainHandle.addOrReplaceChild("NozzleTop_r1", CubeListBuilder.create().texOffs(101, 119).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(13.5F, -10.3F, 2.9F, -0.1222F, 0.0F, 0.0F));

		PartDefinition NozzleSlope2_r1 = MainHandle.addOrReplaceChild("NozzleSlope2_r1", CubeListBuilder.create().texOffs(99, 124).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(13.5F, -8.1F, 1.5F, -0.192F, 0.0F, 0.0F));

		PartDefinition NozzleSlope1_r1 = MainHandle.addOrReplaceChild("NozzleSlope1_r1", CubeListBuilder.create().texOffs(99, 124).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(13.5F, -8.1F, 3.3F, 0.192F, 0.0F, 0.0F));

		PartDefinition Spout = GasNozzle.addOrReplaceChild("Spout", CubeListBuilder.create(), PartPose.offset(-13.4F, 2.219F, -2.4158F));

		PartDefinition SpoutTip_r1 = Spout.addOrReplaceChild("SpoutTip_r1", CubeListBuilder.create().texOffs(110, 116).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(13.5F, -13.7F, 3.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition SpoutBase_r1 = Spout.addOrReplaceChild("SpoutBase_r1", CubeListBuilder.create().texOffs(110, 116).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(13.5F, -11.8F, 2.6F, -0.1571F, 0.0F, 0.0F));

		PartDefinition ActualTorso = Torso.addOrReplaceChild("ActualTorso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 8.0F, 4.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition TorsoApronBottom_r1 = ActualTorso.addOrReplaceChild("TorsoApronBottom_r1", CubeListBuilder.create().texOffs(37, 117).addBox(-4.0F, -0.5398F, -3.2598F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(30, 17).addBox(-4.0F, -0.5398F, -3.2598F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.9F, -0.1745F, 0.0F, 0.0F));

		PartDefinition HazmatSkeletonTorso_r1 = ActualTorso.addOrReplaceChild("HazmatSkeletonTorso_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, -16.5812F, 0.7592F, -0.2007F, 0.0F, 0.0F));

		PartDefinition TorsoTopInterior_r1 = ActualTorso.addOrReplaceChild("TorsoTopInterior_r1", CubeListBuilder.create().texOffs(100, 26).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(0, 117).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.1F))
		.texOffs(30, 28).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -17.2F, -1.2F, -0.3054F, 0.0F, 0.0F));

		PartDefinition Tank = Torso.addOrReplaceChild("Tank", CubeListBuilder.create().texOffs(34, 0).addBox(-2.5F, -8.0F, -1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -3.5F, -3.0F, -1.8907F, -1.4329F, 1.8936F));

		PartDefinition Foliage8_r1 = Tank.addOrReplaceChild("Foliage8_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, -6.3F, 0.0F, 0.192F, 0.0F, -0.192F));

		PartDefinition TankTop_r1 = Tank.addOrReplaceChild("TankTop_r1", CubeListBuilder.create().texOffs(66, 32).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, 1.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition BackTendril1 = Torso.addOrReplaceChild("BackTendril1", CubeListBuilder.create().texOffs(12, 67).addBox(-0.8471F, -5.1132F, -1.1224F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2831F, -4.3699F, -5.2462F, 1.5699F, -1.0383F, -0.1316F));

		PartDefinition r3seg2 = BackTendril1.addOrReplaceChild("r3seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1666F, -8.0766F, -0.1369F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg4_r1 = r3seg2.addOrReplaceChild("Seg4_r1", CubeListBuilder.create().texOffs(58, 28).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.9F, 0.8F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition r3seg3 = r3seg2.addOrReplaceChild("r3seg3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Seg5_r1 = r3seg3.addOrReplaceChild("Seg5_r1", CubeListBuilder.create().texOffs(46, 70).addBox(0.0F, -6.0F, 0.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7F, -3.15F, -1.1F, 0.4014F, 0.0F, 1.4835F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.sin(ageInTicks/4)/6);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}