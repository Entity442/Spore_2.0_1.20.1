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


public class HevokerMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart LeftArmSplit1;
	private final ModelPart LASplit1Claw;
	private final ModelPart LASplit1Joint;
	private final ModelPart LASplit1Plane;
	private final ModelPart LAClaw2;
	private final ModelPart LAJoint2;
	private final ModelPart LAPlane2;
	private final ModelPart LeftArmSplit2;
	private final ModelPart LASplit2Claw;
	private final ModelPart LASplit2Joint;
	private final ModelPart LASplit2Plane;
	private final ModelPart RAClaw2;
	private final ModelPart RAJoint2;
	private final ModelPart RAPlane2;
	private final ModelPart RightArmSplit1;
	private final ModelPart RASplit1Claw;
	private final ModelPart RASplit1Joint;
	private final ModelPart RASplit1Plane;
	private final ModelPart RASplit1Claw2;
	private final ModelPart RASplit1Joint2;
	private final ModelPart RASplit1Plane2;
	private final ModelPart RightArmSplit2;
	private final ModelPart RightArmSplit2Seg1;
	private final ModelPart RASplit2Claw1;
	private final ModelPart RASplit2Joint1;
	private final ModelPart RASplit2Plane1;
	private final ModelPart RASplit2Claw2;
	private final ModelPart RASplit2Joint2;
	private final ModelPart RASplit2Plane2;

	public HevokerMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LeftArmSplit1 = this.segment.getChild("LeftArmSplit1");
		this.LASplit1Claw = this.LeftArmSplit1.getChild("LASplit1Claw");
		this.LASplit1Joint = this.LASplit1Claw.getChild("LASplit1Joint");
		this.LASplit1Plane = this.LASplit1Joint.getChild("LASplit1Plane");
		this.LAClaw2 = this.segment.getChild("LAClaw2");
		this.LAJoint2 = this.LAClaw2.getChild("LAJoint2");
		this.LAPlane2 = this.LAJoint2.getChild("LAPlane2");
		this.LeftArmSplit2 = this.segment.getChild("LeftArmSplit2");
		this.LASplit2Claw = this.LeftArmSplit2.getChild("LASplit2Claw");
		this.LASplit2Joint = this.LASplit2Claw.getChild("LASplit2Joint");
		this.LASplit2Plane = this.LASplit2Joint.getChild("LASplit2Plane");
		this.RAClaw2 = this.segment.getChild("RAClaw2");
		this.RAJoint2 = this.RAClaw2.getChild("RAJoint2");
		this.RAPlane2 = this.RAJoint2.getChild("RAPlane2");
		this.RightArmSplit1 = this.segment.getChild("RightArmSplit1");
		this.RASplit1Claw = this.RightArmSplit1.getChild("RASplit1Claw");
		this.RASplit1Joint = this.RASplit1Claw.getChild("RASplit1Joint");
		this.RASplit1Plane = this.RASplit1Joint.getChild("RASplit1Plane");
		this.RASplit1Claw2 = this.RightArmSplit1.getChild("RASplit1Claw2");
		this.RASplit1Joint2 = this.RASplit1Claw2.getChild("RASplit1Joint2");
		this.RASplit1Plane2 = this.RASplit1Joint2.getChild("RASplit1Plane2");
		this.RightArmSplit2 = this.segment.getChild("RightArmSplit2");
		this.RightArmSplit2Seg1 = this.RightArmSplit2.getChild("RightArmSplit2Seg1");
		this.RASplit2Claw1 = this.RightArmSplit2Seg1.getChild("RASplit2Claw1");
		this.RASplit2Joint1 = this.RASplit2Claw1.getChild("RASplit2Joint1");
		this.RASplit2Plane1 = this.RASplit2Joint1.getChild("RASplit2Plane1");
		this.RASplit2Claw2 = this.RightArmSplit2Seg1.getChild("RASplit2Claw2");
		this.RASplit2Joint2 = this.RASplit2Claw2.getChild("RASplit2Joint2");
		this.RASplit2Plane2 = this.RASplit2Joint2.getChild("RASplit2Plane2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LeftArmSplit1 = segment.addOrReplaceChild("LeftArmSplit1", CubeListBuilder.create().texOffs(116, 22).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5876F, 4.4077F, 1.5217F, 0.4295F, 0.3093F, 1.2897F));

		PartDefinition LASplit1Claw = LeftArmSplit1.addOrReplaceChild("LASplit1Claw", CubeListBuilder.create().texOffs(50, 129).addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0338F, 5.5856F, -0.1049F, 2.7067F, 0.9739F, 0.0364F));

		PartDefinition LASplit1Joint = LASplit1Claw.addOrReplaceChild("LASplit1Joint", CubeListBuilder.create().texOffs(44, 129).addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.0036F, 0.0F, 0.0F));

		PartDefinition LASplit1Plane = LASplit1Joint.addOrReplaceChild("LASplit1Plane", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.829F, 0.0F, 0.0F));

		PartDefinition Plane_r1 = LASplit1Plane.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(38, 7).addBox(0.0F, -3.5F, -1.5F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition LAClaw2 = segment.addOrReplaceChild("LAClaw2", CubeListBuilder.create().texOffs(118, 31).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.8153F, -0.9775F, 0.3116F, -2.5404F, 1.0923F, -0.55F));

		PartDefinition LAJoint2 = LAClaw2.addOrReplaceChild("LAJoint2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition ClawBase_r1 = LAJoint2.addOrReplaceChild("ClawBase_r1", CubeListBuilder.create().texOffs(114, 119).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition LAPlane2 = LAJoint2.addOrReplaceChild("LAPlane2", CubeListBuilder.create().texOffs(60, -4).addBox(0.0F, -0.5F, -2.0F, 0.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.1506F, 0.3904F, -0.4363F, 0.0F, 0.0F));

		PartDefinition LeftArmSplit2 = segment.addOrReplaceChild("LeftArmSplit2", CubeListBuilder.create().texOffs(108, 45).addBox(-0.75F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-4.5876F, 1.4077F, -1.4866F, -0.6194F, 0.0319F, 1.2916F));

		PartDefinition LASplit2Claw = LeftArmSplit2.addOrReplaceChild("LASplit2Claw", CubeListBuilder.create().texOffs(118, 31).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.5953F, 7.3483F, 0.1218F, 2.4945F, 1.5138F, 2.9258F));

		PartDefinition LASplit2Joint = LASplit2Claw.addOrReplaceChild("LASplit2Joint", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition ClawBase_r2 = LASplit2Joint.addOrReplaceChild("ClawBase_r2", CubeListBuilder.create().texOffs(114, 117).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition LASplit2Plane = LASplit2Joint.addOrReplaceChild("LASplit2Plane", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.1506F, -0.3904F, 0.4363F, 0.0F, 0.0F));

		PartDefinition Plane_r2 = LASplit2Plane.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(61, -4).addBox(0.0F, -3.5F, -2.0F, 0.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition RAClaw2 = segment.addOrReplaceChild("RAClaw2", CubeListBuilder.create().texOffs(118, 31).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.3962F, -4.2206F, -1.9137F, 1.9088F, -0.8533F, 0.2862F));

		PartDefinition RAJoint2 = RAClaw2.addOrReplaceChild("RAJoint2", CubeListBuilder.create().texOffs(114, 117).addBox(-1.0F, -8.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, 0.0F, 0.6545F, 0.0F, 0.0F));

		PartDefinition RAPlane2 = RAJoint2.addOrReplaceChild("RAPlane2", CubeListBuilder.create().texOffs(49, -5).addBox(0.0F, -8.5F, -2.0F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.2642F, 0.0365F, 0.48F, 0.0F, 0.0F));

		PartDefinition RightArmSplit1 = segment.addOrReplaceChild("RightArmSplit1", CubeListBuilder.create().texOffs(56, 117).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.828F, 4.6033F, -0.6279F, 2.295F, -0.9802F, 2.5157F));

		PartDefinition RASplit1Claw = RightArmSplit1.addOrReplaceChild("RASplit1Claw", CubeListBuilder.create().texOffs(50, 129).addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.3312F, 6.8287F, -0.5515F, 3.1128F, 1.0357F, 0.7329F));

		PartDefinition RASplit1Joint = RASplit1Claw.addOrReplaceChild("RASplit1Joint", CubeListBuilder.create().texOffs(44, 129).addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.0036F, 0.0F, 0.0F));

		PartDefinition RASplit1Plane = RASplit1Joint.addOrReplaceChild("RASplit1Plane", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.829F, 0.0F, 0.0F));

		PartDefinition Plane_r3 = RASplit1Plane.addOrReplaceChild("Plane_r3", CubeListBuilder.create().texOffs(38, 7).addBox(0.0F, -3.5F, -1.5F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition RASplit1Claw2 = RightArmSplit1.addOrReplaceChild("RASplit1Claw2", CubeListBuilder.create().texOffs(50, 129).addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0952F, 4.0477F, -0.092F, -0.9259F, 0.9971F, 1.0769F));

		PartDefinition RASplit1Joint2 = RASplit1Claw2.addOrReplaceChild("RASplit1Joint2", CubeListBuilder.create().texOffs(44, 129).addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition RASplit1Plane2 = RASplit1Joint2.addOrReplaceChild("RASplit1Plane2", CubeListBuilder.create().texOffs(38, 7).addBox(0.0F, -6.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.829F, 0.0F, 0.0F));

		PartDefinition RightArmSplit2 = segment.addOrReplaceChild("RightArmSplit2", CubeListBuilder.create().texOffs(114, 99).addBox(-2.0F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8735F, -0.9457F, 0.6402F, 2.3197F, 0.3753F, 0.5716F));

		PartDefinition RightArmSplit2Seg1 = RightArmSplit2.addOrReplaceChild("RightArmSplit2Seg1", CubeListBuilder.create().texOffs(104, 117).addBox(-1.0F, -0.25F, -1.5F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1471F, 6.3773F, 0.171F, 0.0F, 0.3491F, 0.3927F));

		PartDefinition RASplit2Claw1 = RightArmSplit2Seg1.addOrReplaceChild("RASplit2Claw1", CubeListBuilder.create().texOffs(118, 31).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.177F, 1.5284F, 0.003F, -2.415F, -1.0724F, 1.5044F));

		PartDefinition RASplit2Joint1 = RASplit2Claw1.addOrReplaceChild("RASplit2Joint1", CubeListBuilder.create().texOffs(114, 117).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition RASplit2Plane1 = RASplit2Joint1.addOrReplaceChild("RASplit2Plane1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.1506F, -0.3904F, 0.4363F, 0.0F, 0.0F));

		PartDefinition Plane_r4 = RASplit2Plane1.addOrReplaceChild("Plane_r4", CubeListBuilder.create().texOffs(60, -4).mirror().addBox(0.0F, -3.5F, -2.0F, 0.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.0F, -0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition RASplit2Claw2 = RightArmSplit2Seg1.addOrReplaceChild("RASplit2Claw2", CubeListBuilder.create().texOffs(50, 129).addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.2485F, 5.0629F, -0.1709F, -1.9428F, 1.0657F, 0.1813F));

		PartDefinition RASplit2Joint2 = RASplit2Claw2.addOrReplaceChild("RASplit2Joint2", CubeListBuilder.create().texOffs(44, 129).addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition RASplit2Plane2 = RASplit2Joint2.addOrReplaceChild("RASplit2Plane2", CubeListBuilder.create().texOffs(38, 7).addBox(0.0F, -6.0F, -2.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.829F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/6)/5;
		float val2 = Mth.cos(ageInTicks/4)/6;
		float val3 = Mth.sin(ageInTicks/5)/7;
		float val4 = Mth.cos(ageInTicks/7)/8;
		animateTentacleZ(LeftArmSplit1,val3);
		animateTentacleX(LAClaw2,val1);
		animateTentacleZ(LeftArmSplit2,val4);
		animateTentacleX(RAClaw2,val2);
		animateTentacleZ(RightArmSplit1,val3);
		animateTentacleZ(RightArmSplit2,val1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}