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

public class HollenMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart rightgrabarm;
	private final ModelPart rightgrabelbow;
	private final ModelPart rightgrabhand;
	private final ModelPart rightgrabber;
	private final ModelPart leftgrabarm;
	private final ModelPart leftgrabelbow;
	private final ModelPart leftgrabhand;
	private final ModelPart leftgrabber;
	private final ModelPart leftarm;
	private final ModelPart leftelbow;
	private final ModelPart lefthand;
	private final ModelPart leftfinger3;
	private final ModelPart leftfinger;
	private final ModelPart leftfinger2;
	private final ModelPart armfoliage;
	private final ModelPart leftelbowclaw;
	private final ModelPart rightarm;
	private final ModelPart rightelbow;
	private final ModelPart righthand;
	private final ModelPart rightfinger;
	private final ModelPart rightfinger2;
	private final ModelPart rightfinger3;
	private final ModelPart rightelbowclaw2;

	public HollenMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.rightgrabarm = this.segment.getChild("rightgrabarm");
		this.rightgrabelbow = this.rightgrabarm.getChild("rightgrabelbow");
		this.rightgrabhand = this.rightgrabelbow.getChild("rightgrabhand");
		this.rightgrabber = this.rightgrabhand.getChild("rightgrabber");
		this.leftgrabarm = this.segment.getChild("leftgrabarm");
		this.leftgrabelbow = this.leftgrabarm.getChild("leftgrabelbow");
		this.leftgrabhand = this.leftgrabelbow.getChild("leftgrabhand");
		this.leftgrabber = this.leftgrabhand.getChild("leftgrabber");
		this.leftarm = this.segment.getChild("leftarm");
		this.leftelbow = this.leftarm.getChild("leftelbow");
		this.lefthand = this.leftelbow.getChild("lefthand");
		this.leftfinger3 = this.lefthand.getChild("leftfinger3");
		this.leftfinger = this.lefthand.getChild("leftfinger");
		this.leftfinger2 = this.lefthand.getChild("leftfinger2");
		this.armfoliage = this.leftelbow.getChild("armfoliage");
		this.leftelbowclaw = this.leftarm.getChild("leftelbowclaw");
		this.rightarm = this.segment.getChild("rightarm");
		this.rightelbow = this.rightarm.getChild("rightelbow");
		this.righthand = this.rightelbow.getChild("righthand");
		this.rightfinger = this.righthand.getChild("rightfinger");
		this.rightfinger2 = this.righthand.getChild("rightfinger2");
		this.rightfinger3 = this.righthand.getChild("rightfinger3");
		this.rightelbowclaw2 = this.rightarm.getChild("rightelbowclaw2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition rightgrabarm = segment.addOrReplaceChild("rightgrabarm", CubeListBuilder.create().texOffs(66, 16).addBox(-10.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 2.0F, -1.0F, -2.9589F, 0.4131F, -2.8651F));

		PartDefinition rightgrabelbow = rightgrabarm.addOrReplaceChild("rightgrabelbow", CubeListBuilder.create().texOffs(64, 38).addBox(-12.0F, -1.0F, -1.0F, 12.0F, 2.0F, 2.0F, new CubeDeformation(-0.025F)), PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, -0.9599F, 0.0F));

		PartDefinition rightgrabhand = rightgrabelbow.addOrReplaceChild("rightgrabhand", CubeListBuilder.create().texOffs(36, 31).addBox(-13.0F, -1.0F, -0.5F, 13.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.1345F));

		PartDefinition rightgrabber = rightgrabhand.addOrReplaceChild("rightgrabber", CubeListBuilder.create().texOffs(28, 68).addBox(-4.0F, 0.0F, 0.0F, 6.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, 1.0F, 0.0F, 0.0F, 0.0F, -1.0036F));

		PartDefinition leftgrabarm = segment.addOrReplaceChild("leftgrabarm", CubeListBuilder.create().texOffs(66, 20).addBox(0.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -4.0F, 0.0F, -2.9724F, -0.1553F, 2.9127F));

		PartDefinition leftgrabelbow = leftgrabarm.addOrReplaceChild("leftgrabelbow", CubeListBuilder.create().texOffs(64, 42).addBox(0.0F, -1.0F, -1.0F, 12.0F, 2.0F, 2.0F, new CubeDeformation(-0.025F)), PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.9599F, 0.0F));

		PartDefinition leftgrabhand = leftgrabelbow.addOrReplaceChild("leftgrabhand", CubeListBuilder.create().texOffs(28, 65).addBox(0.0F, -1.0F, -0.5F, 13.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.1345F));

		PartDefinition leftgrabber = leftgrabhand.addOrReplaceChild("leftgrabber", CubeListBuilder.create().texOffs(40, 68).addBox(-2.0F, 0.0F, 0.0F, 6.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0036F));

		PartDefinition leftarm = segment.addOrReplaceChild("leftarm", CubeListBuilder.create().texOffs(40, 10).addBox(0.0F, -1.5F, -1.5F, 14.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 2.0F, -2.0F, -0.5468F, 0.3796F, -1.024F));

		PartDefinition leftelbow = leftarm.addOrReplaceChild("leftelbow", CubeListBuilder.create().texOffs(32, 47).addBox(0.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0071F));

		PartDefinition lefthand = leftelbow.addOrReplaceChild("lefthand", CubeListBuilder.create(), PartPose.offset(16.0F, 0.0F, 0.0F));

		PartDefinition leftfinger3 = lefthand.addOrReplaceChild("leftfinger3", CubeListBuilder.create().texOffs(94, 63).addBox(-1.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0944F, 0.0F, 0.0F));

		PartDefinition leftfinger = lefthand.addOrReplaceChild("leftfinger", CubeListBuilder.create().texOffs(94, 67).addBox(-1.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition leftfinger2 = lefthand.addOrReplaceChild("leftfinger2", CubeListBuilder.create().texOffs(58, 95).addBox(-1.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.0944F, 0.0F, 0.0F));

		PartDefinition armfoliage = leftelbow.addOrReplaceChild("armfoliage", CubeListBuilder.create(), PartPose.offsetAndRotation(11.9407F, -1.8392F, 1.6525F, 0.0F, 0.0F, 1.5708F));

		PartDefinition Fungus_r1 = armfoliage.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(64, 31).addBox(-1.5F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = armfoliage.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(64, 31).addBox(-3.5F, 6.0F, -8.75F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, 2.7892F, 3.8975F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r3 = armfoliage.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(64, 31).addBox(-1.5F, -1.0F, -6.25F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 4.7892F, 2.8975F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = armfoliage.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(64, 31).addBox(-3.5F, 1.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -0.2108F, -3.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition leftelbowclaw = leftarm.addOrReplaceChild("leftelbowclaw", CubeListBuilder.create().texOffs(98, 94).addBox(-1.0F, -7.0F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0036F));

		PartDefinition rightarm = segment.addOrReplaceChild("rightarm", CubeListBuilder.create().texOffs(40, 0).addBox(-14.0F, -1.5F, -1.5F, 14.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 2.0F, -3.0F, -0.5468F, -0.336F, 1.024F));

		PartDefinition rightelbow = rightarm.addOrReplaceChild("rightelbow", CubeListBuilder.create().texOffs(40, 6).addBox(-16.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.0071F));

		PartDefinition righthand = rightelbow.addOrReplaceChild("righthand", CubeListBuilder.create(), PartPose.offset(-16.0F, 0.0F, 0.0F));

		PartDefinition rightfinger = righthand.addOrReplaceChild("rightfinger", CubeListBuilder.create().texOffs(90, 20).addBox(-7.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition rightfinger2 = righthand.addOrReplaceChild("rightfinger2", CubeListBuilder.create().texOffs(92, 45).addBox(-7.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.0944F, 0.0F, 0.0F));

		PartDefinition rightfinger3 = righthand.addOrReplaceChild("rightfinger3", CubeListBuilder.create().texOffs(94, 0).addBox(-7.0F, -4.0F, 0.0F, 8.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0944F, 0.0F, 0.0F));

		PartDefinition rightelbowclaw2 = rightarm.addOrReplaceChild("rightelbowclaw2", CubeListBuilder.create().texOffs(14, 99).addBox(-4.0F, -7.0F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0036F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleZ(rightgrabarm,Mth.cos(ageInTicks/6)/5);
		animateTentacleZ(leftgrabarm,Mth.sin(ageInTicks/6)/7);
		animateTentacleZ(leftarm,Mth.cos(ageInTicks/6)/7);
		animateTentacleZ(rightarm,Mth.sin(ageInTicks/4)/6);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}