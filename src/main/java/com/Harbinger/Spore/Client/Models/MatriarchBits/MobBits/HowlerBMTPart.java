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

public class HowlerBMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmSplit1;
	private final ModelPart LASplit1Claw;
	private final ModelPart LASplit1Joint;
	private final ModelPart LASplit1Plane;
	private final ModelPart LeftArmSplit2;
	private final ModelPart LASplit2Claw;
	private final ModelPart LASplit2Plane;
	private final ModelPart RightArm;
	private final ModelPart LeftArmSplit4;
	private final ModelPart LASplit1Claw2;
	private final ModelPart LASplit1Joint2;
	private final ModelPart LASplit1Plane2;
	private final ModelPart LeftArmSplit3;
	private final ModelPart LASplit2Claw2;
	private final ModelPart LASplit2Joint2;
	private final ModelPart LASplit2Plane2;

	public HowlerBMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.LeftArmSplit1 = this.LeftArm.getChild("LeftArmSplit1");
		this.LASplit1Claw = this.LeftArmSplit1.getChild("LASplit1Claw");
		this.LASplit1Joint = this.LASplit1Claw.getChild("LASplit1Joint");
		this.LASplit1Plane = this.LASplit1Joint.getChild("LASplit1Plane");
		this.LeftArmSplit2 = this.LeftArm.getChild("LeftArmSplit2");
		this.LASplit2Claw = this.LeftArmSplit2.getChild("LASplit2Claw");
		this.LASplit2Plane = this.LASplit2Claw.getChild("LASplit2Plane");
		this.RightArm = this.segment.getChild("RightArm");
		this.LeftArmSplit4 = this.RightArm.getChild("LeftArmSplit4");
		this.LASplit1Claw2 = this.LeftArmSplit4.getChild("LASplit1Claw2");
		this.LASplit1Joint2 = this.LASplit1Claw2.getChild("LASplit1Joint2");
		this.LASplit1Plane2 = this.LASplit1Joint2.getChild("LASplit1Plane2");
		this.LeftArmSplit3 = this.RightArm.getChild("LeftArmSplit3");
		this.LASplit2Claw2 = this.LeftArmSplit3.getChild("LASplit2Claw2");
		this.LASplit2Joint2 = this.LASplit2Claw2.getChild("LASplit2Joint2");
		this.LASplit2Plane2 = this.LASplit2Joint2.getChild("LASplit2Plane2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(110, 0).mirror().addBox(0.0F, -2.0F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(2.3883F, -1.6386F, -0.4783F, -1.4736F, -0.3896F, -0.0546F));

		PartDefinition cube_r1 = LeftArm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(29, 35).mirror().addBox(-4.3379F, -1.6826F, -5.7872F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.1117F, 2.0386F, 2.4783F, -0.0631F, 0.3435F, -0.1855F));

		PartDefinition LeftArmSplit1 = LeftArm.addOrReplaceChild("LeftArmSplit1", CubeListBuilder.create().texOffs(101, 22).mirror().addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.1993F, 3.0463F, 1.0F, 0.0F, -0.5236F, -0.6545F));

		PartDefinition LASplit1Claw = LeftArmSplit1.addOrReplaceChild("LASplit1Claw", CubeListBuilder.create().texOffs(101, 32).mirror().addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)).mirror(false)
		.texOffs(63, 93).mirror().addBox(-0.5F, -4.5F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0338F, 5.5856F, -0.1049F, 2.7067F, -0.9739F, -0.0364F));

		PartDefinition LASplit1Joint = LASplit1Claw.addOrReplaceChild("LASplit1Joint", CubeListBuilder.create().texOffs(100, 12).mirror().addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.1781F, 0.0F, 0.0F));

		PartDefinition LASplit1Plane = LASplit1Joint.addOrReplaceChild("LASplit1Plane", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.829F, 0.0F, 0.0F));

		PartDefinition Plane_r1 = LASplit1Plane.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(106, 6).mirror().addBox(0.0F, -6.5F, -1.5F, 0.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -2.5F, -0.5F, 0.0F, -3.1416F, 0.0F));

		PartDefinition LeftArmSplit2 = LeftArm.addOrReplaceChild("LeftArmSplit2", CubeListBuilder.create().texOffs(116, 40).mirror().addBox(-2.25F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(2.1993F, 3.0463F, -2.0083F, -0.3491F, 0.5236F, -0.3054F));

		PartDefinition LASplit2Claw = LeftArmSplit2.addOrReplaceChild("LASplit2Claw", CubeListBuilder.create().texOffs(109, 31).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)).mirror(false)
		.texOffs(71, 92).addBox(-1.0798F, -0.3483F, -1.6135F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.5953F, 7.3483F, 0.1218F, 2.189F, -1.5138F, -2.9258F));

		PartDefinition LASplit2Plane = LASplit2Claw.addOrReplaceChild("LASplit2Plane", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 7.1506F, -0.1404F, 0.48F, 0.0F, 0.0F));

		PartDefinition Plane_r2 = LASplit2Plane.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(118, 6).mirror().addBox(0.0F, -5.5F, -2.0F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.5F, 0.25F, 0.0F, -3.1416F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(110, 0).addBox(-4.0F, -2.0F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.01F))
		.texOffs(41, 93).addBox(-4.0F, -2.0F, -2.5F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(-3.3883F, -1.6386F, -0.4783F, -1.8401F, 0.3367F, -0.299F));

		PartDefinition cube_r2 = RightArm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(29, 35).addBox(-3.6621F, -1.6826F, -5.7872F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1117F, 1.0386F, 1.4783F, -0.1807F, -0.5381F, 0.1258F));

		PartDefinition cube_r3 = RightArm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(29, 35).addBox(-3.6621F, -1.6826F, -5.7872F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1117F, 2.0386F, 2.4783F, -0.0631F, 0.0492F, -0.1199F));

		PartDefinition LeftArmSplit4 = RightArm.addOrReplaceChild("LeftArmSplit4", CubeListBuilder.create().texOffs(101, 22).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(71, 92).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-2.1993F, 3.0463F, 1.0F, 0.1483F, 0.8531F, 0.6055F));

		PartDefinition LASplit1Claw2 = LeftArmSplit4.addOrReplaceChild("LASplit1Claw2", CubeListBuilder.create().texOffs(101, 32).addBox(-0.5F, -6.5F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0338F, 5.5856F, -0.1049F, 2.7067F, 0.9739F, 0.0364F));

		PartDefinition LASplit1Joint2 = LASplit1Claw2.addOrReplaceChild("LASplit1Joint2", CubeListBuilder.create().texOffs(100, 12).addBox(-0.5F, -7.0F, -1.0F, 1.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.5F, 0.0F, 1.0036F, 0.0F, 0.0F));

		PartDefinition LASplit1Plane2 = LASplit1Joint2.addOrReplaceChild("LASplit1Plane2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.829F, 0.0F, 0.0F));

		PartDefinition Plane_r3 = LASplit1Plane2.addOrReplaceChild("Plane_r3", CubeListBuilder.create().texOffs(106, 5).addBox(0.0F, -6.5F, -4.5F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, -1.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition LeftArmSplit3 = RightArm.addOrReplaceChild("LeftArmSplit3", CubeListBuilder.create().texOffs(116, 40).addBox(-0.75F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-2.1993F, 3.0463F, -2.0083F, -0.48F, -0.5236F, 0.5236F));

		PartDefinition LASplit2Claw2 = LeftArmSplit3.addOrReplaceChild("LASplit2Claw2", CubeListBuilder.create().texOffs(109, 31).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.1F))
		.texOffs(62, 93).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.5953F, 7.3483F, 0.1218F, 2.4945F, 1.5138F, 2.9258F));

		PartDefinition LASplit2Joint2 = LASplit2Claw2.addOrReplaceChild("LASplit2Joint2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.6981F, 0.0F, 0.0F));

		PartDefinition ClawBase_r1 = LASplit2Joint2.addOrReplaceChild("ClawBase_r1", CubeListBuilder.create().texOffs(119, 31).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition LASplit2Plane2 = LASplit2Joint2.addOrReplaceChild("LASplit2Plane2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.1506F, -0.3904F, 0.4363F, 0.0F, 0.0F));

		PartDefinition Plane_r4 = LASplit2Plane2.addOrReplaceChild("Plane_r4", CubeListBuilder.create().texOffs(118, 6).addBox(0.0F, -4.5F, -2.0F, 0.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float armMov = Mth.cos(ageInTicks/6)/7;
		float armMov2 = Mth.sin(ageInTicks/6)/7;
		float forArmMoV = Mth.cos(ageInTicks/7)/6;
		float forArmMoV2 = Mth.sin(ageInTicks/7)/6;
		float clawMov = Mth.sin(ageInTicks/6)/6;
		float clawMov2 = Mth.cos(ageInTicks/6)/6;
		animateTentacleZ(LeftArmSplit1,armMov);
		animateTentacleZ(LeftArmSplit2,armMov2);
		animateTentacleZ(LeftArmSplit4,-armMov2);
		animateTentacleZ(LeftArmSplit3,-armMov);
		animateTentacleX(LASplit1Claw,forArmMoV2);
		animateTentacleX(LASplit2Claw,forArmMoV);
		animateTentacleY(LASplit2Claw,-forArmMoV);
		animateTentacleX(LASplit1Joint,clawMov);
		animateTentacleX(LASplit1Claw2,-clawMov2);
		animateTentacleX(LASplit1Joint2,clawMov2);
		animateTentacleX(LASplit2Claw2,-clawMov);
		animateTentacleX(LASplit2Joint2,clawMov);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}