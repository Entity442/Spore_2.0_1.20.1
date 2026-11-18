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

public class ChargerMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart RightArmMain;
	private final ModelPart RightHand;
	private final ModelPart RightArmClaws;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmMain;
	private final ModelPart LeftHand;
	private final ModelPart LeftArmClaws;

	public ChargerMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightArmMain = this.RightArm.getChild("RightArmMain");
		this.RightHand = this.RightArm.getChild("RightHand");
		this.RightArmClaws = this.RightHand.getChild("RightArmClaws");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.LeftArmMain = this.LeftArm.getChild("LeftArmMain");
		this.LeftHand = this.LeftArm.getChild("LeftHand");
		this.LeftArmClaws = this.LeftHand.getChild("LeftArmClaws");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.2937F, -1.2066F, -0.724F, 0.3491F, 0.0F, 0.7854F));

		PartDefinition RightArmMain = RightArm.addOrReplaceChild("RightArmMain", CubeListBuilder.create(), PartPose.offset(-0.0063F, 0.0705F, -0.0465F));

		PartDefinition SparseRightArmPetal1_r1 = RightArmMain.addOrReplaceChild("SparseRightArmPetal1_r1", CubeListBuilder.create().texOffs(0, 76).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8F, 5.6F, -3.9F, 0.2715F, -0.0392F, -0.1498F));

		PartDefinition RightArmUpper_r1 = RightArmMain.addOrReplaceChild("RightArmUpper_r1", CubeListBuilder.create().texOffs(80, 27).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.9F, 3.6F, -1.3F, -0.0698F, -0.0024F, -0.0348F));

		PartDefinition RightShoulderArmor_r1 = RightArmMain.addOrReplaceChild("RightShoulderArmor_r1", CubeListBuilder.create().texOffs(32, 94).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.3F))
		.texOffs(68, 90).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.9F, 0.0F, -0.9F, -0.1396F, 0.0F, 0.0F));

		PartDefinition RightHand = RightArm.addOrReplaceChild("RightHand", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7202F, 8.3877F, -0.7349F, 0.0F, 0.0F, -0.0873F));

		PartDefinition SparseRightArmPetal2_r1 = RightHand.addOrReplaceChild("SparseRightArmPetal2_r1", CubeListBuilder.create().texOffs(0, 70).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3271F, 1.9346F, -2.2116F, -0.0703F, -0.0955F, -0.5128F));

		PartDefinition RightArmLower_r1 = RightHand.addOrReplaceChild("RightArmLower_r1", CubeListBuilder.create().texOffs(84, 17).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0729F, 1.7346F, -1.1116F, -0.0696F, -0.0049F, -0.0696F));

		PartDefinition RightArmClaws = RightHand.addOrReplaceChild("RightArmClaws", CubeListBuilder.create(), PartPose.offset(6.9729F, 19.0346F, 4.1884F));

		PartDefinition RightClaw4_r1 = RightArmClaws.addOrReplaceChild("RightClaw4_r1", CubeListBuilder.create().texOffs(106, 110).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1F, -11.6F, -5.1F, -0.0695F, -0.0067F, -0.0958F));

		PartDefinition RightClaw3_r1 = RightArmClaws.addOrReplaceChild("RightClaw3_r1", CubeListBuilder.create().texOffs(98, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -11.6F, -5.7F, -0.0692F, -0.0091F, -0.1306F));

		PartDefinition RightClaw2_r1 = RightArmClaws.addOrReplaceChild("RightClaw2_r1", CubeListBuilder.create().texOffs(98, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -11.6F, -4.7F, -0.0692F, -0.0091F, -0.1306F));

		PartDefinition RightClaw1_r1 = RightArmClaws.addOrReplaceChild("RightClaw1_r1", CubeListBuilder.create().texOffs(98, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -11.6F, -3.6F, -0.0692F, -0.0091F, -0.1306F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(5.1417F, -0.9754F, -0.5987F, 0.829F, 0.0F, -0.4363F));

		PartDefinition LeftArmMain = LeftArm.addOrReplaceChild("LeftArmMain", CubeListBuilder.create(), PartPose.offset(-0.0417F, 0.0623F, 0.222F));

		PartDefinition SparseLeftArmPetal2_r1 = LeftArmMain.addOrReplaceChild("SparseLeftArmPetal2_r1", CubeListBuilder.create().texOffs(0, 70).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 5.8002F, -3.893F, 0.2976F, -0.04F, -0.0772F));

		PartDefinition SparseLeftArmPetal1_r1 = LeftArmMain.addOrReplaceChild("SparseLeftArmPetal1_r1", CubeListBuilder.create().texOffs(0, 70).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7F, 3.4002F, -3.893F, 0.2336F, -0.1903F, 0.4649F));

		PartDefinition LeftArmUpper_r1 = LeftArmMain.addOrReplaceChild("LeftArmUpper_r1", CubeListBuilder.create().texOffs(80, 38).addBox(-3.0F, -2.0F, -1.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.0F, 3.3002F, -1.493F, -0.0698F, 0.0024F, 0.0348F));

		PartDefinition LeftShoulderArmor_r1 = LeftArmMain.addOrReplaceChild("LeftShoulderArmor_r1", CubeListBuilder.create().texOffs(48, 94).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.3F))
		.texOffs(0, 93).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(2.1F, -0.1606F, -0.1028F, -0.1396F, 0.0F, 0.0F));

		PartDefinition LeftHand = LeftArm.addOrReplaceChild("LeftHand", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8661F, 8.0285F, -0.7434F, 0.0F, 0.0F, 0.0873F));

		PartDefinition SparseLeftArmPetal3_r1 = LeftHand.addOrReplaceChild("SparseLeftArmPetal3_r1", CubeListBuilder.create().texOffs(0, 76).addBox(-1.0F, 0.0F, -1.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0482F, 2.1616F, -3.0276F, 0.3183F, -0.1002F, 0.1239F));

		PartDefinition LeftArmLower_r1 = LeftHand.addOrReplaceChild("LeftArmLower_r1", CubeListBuilder.create().texOffs(16, 87).addBox(-2.0F, -3.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1825F, 2.8935F, -0.0974F, -0.0698F, 0.0024F, 0.0348F));

		PartDefinition LeftArmClaws = LeftHand.addOrReplaceChild("LeftArmClaws", CubeListBuilder.create(), PartPose.offset(2.3018F, 7.5616F, -0.5026F));

		PartDefinition LeftClaw4_r1 = LeftArmClaws.addOrReplaceChild("LeftClaw4_r1", CubeListBuilder.create().texOffs(102, 110).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.15F, 0.0F, -0.325F, -0.0695F, 0.0067F, 0.0958F));

		PartDefinition LeftClaw3_r1 = LeftArmClaws.addOrReplaceChild("LeftClaw3_r1", CubeListBuilder.create().texOffs(102, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, 0.0F, -0.925F, -0.0692F, 0.0091F, 0.1306F));

		PartDefinition LeftClaw2_r1 = LeftArmClaws.addOrReplaceChild("LeftClaw2_r1", CubeListBuilder.create().texOffs(102, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, 0.0F, 0.075F, -0.0692F, 0.0091F, 0.1306F));

		PartDefinition LeftClaw1_r1 = LeftArmClaws.addOrReplaceChild("LeftClaw1_r1", CubeListBuilder.create().texOffs(102, 103).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, 0.0F, 1.175F, -0.0692F, 0.0091F, 0.1306F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.sin(ageInTicks/5)/6);
		animateTentacleX(LeftArm,Mth.cos(ageInTicks/6)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}