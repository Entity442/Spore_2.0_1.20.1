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

public class ChemistMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Torso;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart LeftArm;
	private final ModelPart Tendrils;
	private final ModelPart Tendril1;
	private final ModelPart Tendril2;
	private final ModelPart Tendril3;
	private final ModelPart ActualTorso;
	private final ModelPart LeakingGuts;
	private final ModelPart Tank;
	private final ModelPart BackTendril1;
	private final ModelPart r3seg2;
	private final ModelPart r3seg3;
	private final ModelPart BackTendril2;
	private final ModelPart r3seg4;
	private final ModelPart r3seg5;

	public ChemistMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Torso = this.segment.getChild("Torso");
		this.Arms = this.Torso.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.Tendrils = this.LeftArm.getChild("Tendrils");
		this.Tendril1 = this.Tendrils.getChild("Tendril1");
		this.Tendril2 = this.Tendrils.getChild("Tendril2");
		this.Tendril3 = this.Tendrils.getChild("Tendril3");
		this.ActualTorso = this.Torso.getChild("ActualTorso");
		this.LeakingGuts = this.ActualTorso.getChild("LeakingGuts");
		this.Tank = this.ActualTorso.getChild("Tank");
		this.BackTendril1 = this.Torso.getChild("BackTendril1");
		this.r3seg2 = this.BackTendril1.getChild("r3seg2");
		this.r3seg3 = this.r3seg2.getChild("r3seg3");
		this.BackTendril2 = this.Torso.getChild("BackTendril2");
		this.r3seg4 = this.BackTendril2.getChild("r3seg4");
		this.r3seg5 = this.r3seg4.getChild("r3seg5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Torso = segment.addOrReplaceChild("Torso", CubeListBuilder.create(), PartPose.offset(0.0F, 15.0F, 6.0F));

		PartDefinition Arms = Torso.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -21.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -2.0F, -2.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(112, 17).addBox(-1.0F, -2.0F, -2.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F))
		.texOffs(52, 49).addBox(-1.0F, 4.0F, -2.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(66, 24).addBox(-0.5F, 3.0F, -1.6F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 2.0F, 1.0F, 1.5708F, 0.7854F, 0.0F));

		PartDefinition Foliage1_r1 = RightArm.addOrReplaceChild("Foliage1_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-6.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8F, 0.6F, -0.9F, -0.3142F, 0.0F, 0.3142F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(54, 0).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(96, 17).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F))
		.texOffs(54, 9).addBox(-2.0F, 4.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(66, 28).addBox(-1.5F, 3.5F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 57).addBox(-2.0F, 7.4F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-6.0F, 1.5F, 0.9F, 1.4701F, -0.5214F, 0.0503F));

		PartDefinition Foliage3_r1 = LeftArm.addOrReplaceChild("Foliage3_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-6.0F, 0.0F, -1.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 4.1F, -2.3F, 0.1571F, 0.0698F, -0.2967F));

		PartDefinition Tendrils = LeftArm.addOrReplaceChild("Tendrils", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition Tendril1 = Tendrils.addOrReplaceChild("Tendril1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 1.0F));

		PartDefinition HandTendrilEnd_r1 = Tendril1.addOrReplaceChild("HandTendrilEnd_r1", CubeListBuilder.create().texOffs(40, 78).addBox(0.0F, -4.5F, -1.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 8.5F, 0.5F, -0.2337F, 0.0278F, 0.1369F));

		PartDefinition HandTendrilBase_r1 = Tendril1.addOrReplaceChild("HandTendrilBase_r1", CubeListBuilder.create().texOffs(68, 47).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.2F, 0.6F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Tendril2 = Tendrils.addOrReplaceChild("Tendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6317F, -0.1556F, 0.1157F, 0.0F, -1.0821F, 0.0F));

		PartDefinition HandTendrilEnd_r2 = Tendril2.addOrReplaceChild("HandTendrilEnd_r2", CubeListBuilder.create().texOffs(40, 78).addBox(0.0F, -4.5F, -1.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2378F, 8.2556F, -0.1328F, -0.4432F, 0.0278F, 0.1369F));

		PartDefinition HandTendrilBase_r2 = Tendril2.addOrReplaceChild("HandTendrilBase_r2", CubeListBuilder.create().texOffs(68, 47).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6378F, 2.3556F, 0.7672F, 0.1671F, -0.0508F, 0.2925F));

		PartDefinition Tendril3 = Tendrils.addOrReplaceChild("Tendril3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.1683F, -0.1556F, -1.6843F, 3.1235F, -0.0674F, -2.8792F));

		PartDefinition HandTendrilEnd_r3 = Tendril3.addOrReplaceChild("HandTendrilEnd_r3", CubeListBuilder.create().texOffs(40, 78).addBox(0.0F, -4.5F, -1.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4989F, 8.3434F, -0.7459F, -0.3444F, -0.3557F, 0.299F));

		PartDefinition HandTendrilBase_r3 = Tendril3.addOrReplaceChild("HandTendrilBase_r3", CubeListBuilder.create().texOffs(68, 47).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.4989F, 2.4434F, -0.0459F, 0.1671F, -0.0508F, 0.2925F));

		PartDefinition ActualTorso = Torso.addOrReplaceChild("ActualTorso", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -3.1416F, 0.0F, 3.1416F));

		PartDefinition TorsoBottom_r1 = ActualTorso.addOrReplaceChild("TorsoBottom_r1", CubeListBuilder.create().texOffs(30, 17).addBox(-4.0F, -0.5398F, -3.2598F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, -16.0F, 0.9F, -0.1745F, 0.0F, 0.0F));

		PartDefinition HazmatSkeletonTorso_r1 = ActualTorso.addOrReplaceChild("HazmatSkeletonTorso_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, -16.5812F, 0.7592F, -0.2007F, 0.0F, 0.0F));

		PartDefinition TorsoTopInterior_r1 = ActualTorso.addOrReplaceChild("TorsoTopInterior_r1", CubeListBuilder.create().texOffs(100, 26).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(30, 28).addBox(-7.0F, -5.0F, -1.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -17.2F, -1.2F, -0.3054F, 0.0F, 0.0F));

		PartDefinition LeakingGuts = ActualTorso.addOrReplaceChild("LeakingGuts", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tank = ActualTorso.addOrReplaceChild("Tank", CubeListBuilder.create().texOffs(34, 0).addBox(-2.5F, -8.0F, -1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.5F, -6.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Foliage8_r1 = Tank.addOrReplaceChild("Foliage8_r1", CubeListBuilder.create().texOffs(-7, 99).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3F, -6.3F, 0.0F, 0.192F, 0.0F, -0.192F));

		PartDefinition TankTop_r1 = Tank.addOrReplaceChild("TankTop_r1", CubeListBuilder.create().texOffs(66, 32).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5F, 1.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition BackTendril1 = Torso.addOrReplaceChild("BackTendril1", CubeListBuilder.create().texOffs(12, 67).addBox(-1.0069F, -0.0183F, -0.9927F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2831F, -17.3699F, 6.7538F, -1.5703F, -0.2271F, 3.0092F));

		PartDefinition r3seg2 = BackTendril1.addOrReplaceChild("r3seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0069F, -2.9817F, -0.0072F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg4_r1 = r3seg2.addOrReplaceChild("Seg4_r1", CubeListBuilder.create().texOffs(58, 28).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.9F, 0.8F, 0.0F, 0.0F, 0.0F, 0.5236F));

		PartDefinition r3seg3 = r3seg2.addOrReplaceChild("r3seg3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Seg5_r1 = r3seg3.addOrReplaceChild("Seg5_r1", CubeListBuilder.create().texOffs(46, 70).addBox(0.0F, -6.0F, 0.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7F, -3.15F, -1.1F, 0.4014F, 0.0F, 1.4835F));

		PartDefinition BackTendril2 = Torso.addOrReplaceChild("BackTendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.9169F, -17.9699F, 7.3538F, -1.3898F, 0.1378F, 0.7964F));

		PartDefinition Seg4_r2 = BackTendril2.addOrReplaceChild("Seg4_r2", CubeListBuilder.create().texOffs(62, 64).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2931F, 4.1817F, -0.4928F, 0.0693F, 0.0529F, -0.482F));

		PartDefinition r3seg4 = BackTendril2.addOrReplaceChild("r3seg4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0069F, -2.9817F, -0.0073F, 0.0F, 0.0F, 0.8727F));

		PartDefinition Seg5_r2 = r3seg4.addOrReplaceChild("Seg5_r2", CubeListBuilder.create().texOffs(58, 16).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.8F, 1.4F, 0.3F, -0.4887F, 0.0F, 0.5236F));

		PartDefinition r3seg5 = r3seg4.addOrReplaceChild("r3seg5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0816F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition Seg6_r1 = r3seg5.addOrReplaceChild("Seg6_r1", CubeListBuilder.create().texOffs(78, 36).addBox(0.0F, -4.0F, 0.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5F, -2.95F, 3.5F, 0.0F, 0.6109F, 1.4835F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float v1 = Mth.sin(ageInTicks/4)/7;
		float v2 = Mth.sin(ageInTicks/8)/10;
		float v3 = Mth.sin(ageInTicks/6)/6;
		animateTentacleX(RightArm,v2);
		animateTentacleX(LeftArm,v1);
		this.animateTentacleY(Tendrils,v3);
		this.animateTentacleY(Tendril1,v3 * 1.5f);
		this.animateTentacleZ(Tendril1,-v3);
		this.animateTentacleX(Tendril1,v3 * 1.25f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}