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

public class InquisitorMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart ShoulderPad;
	private final ModelPart RightArmSeg2;
	private final ModelPart RightArmClaw;
	private final ModelPart Claw1;
	private final ModelPart Claw2;
	private final ModelPart Claw3;
	private final ModelPart Claw4;

	public InquisitorMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.ShoulderPad = this.RightArm.getChild("ShoulderPad");
		this.RightArmSeg2 = this.RightArm.getChild("RightArmSeg2");
		this.RightArmClaw = this.RightArmSeg2.getChild("RightArmClaw");
		this.Claw1 = this.RightArmClaw.getChild("Claw1");
		this.Claw2 = this.RightArmClaw.getChild("Claw2");
		this.Claw3 = this.RightArmClaw.getChild("Claw3");
		this.Claw4 = this.RightArmClaw.getChild("Claw4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 75).addBox(-4.75F, -2.0F, -2.5F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -3.0F, 0.0F, 0.0F, 0.0F, 0.7418F));

		PartDefinition ShoulderPad = RightArm.addOrReplaceChild("ShoulderPad", CubeListBuilder.create().texOffs(50, 53).addBox(-2.0F, 1.75F, -3.51F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.75F, -2.0F, 0.5F));

		PartDefinition Fungus_r1 = ShoulderPad.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 49).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.183F, 4.5485F, -1.3507F, -0.3563F, -0.3651F, 0.2993F));

		PartDefinition PadBack_r1 = ShoulderPad.addOrReplaceChild("PadBack_r1", CubeListBuilder.create().texOffs(53, 48).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 3.75F, 1.76F, -0.0873F, 0.0F, 0.0F));

		PartDefinition PadFront_r1 = ShoulderPad.addOrReplaceChild("PadFront_r1", CubeListBuilder.create().texOffs(52, 51).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 3.75F, -2.76F, -0.0436F, 0.0F, 0.0F));

		PartDefinition PadCenter_r1 = ShoulderPad.addOrReplaceChild("PadCenter_r1", CubeListBuilder.create().texOffs(47, 48).addBox(-2.25F, -1.0F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.75F, -0.5F, 0.0F, 0.0F, -0.6545F));

		PartDefinition RightArmSeg2 = RightArm.addOrReplaceChild("RightArmSeg2", CubeListBuilder.create().texOffs(82, 87).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(84, 46).addBox(-2.5F, -0.01F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-2.25F, 5.0F, 0.0F, 0.0F, 0.0F, -0.6545F));

		PartDefinition RightArmClaw = RightArmSeg2.addOrReplaceChild("RightArmClaw", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition Claw1 = RightArmClaw.addOrReplaceChild("Claw1", CubeListBuilder.create().texOffs(44, 93).addBox(-4.75F, -3.0F, 0.0F, 6.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 1.0F));

		PartDefinition Claw2 = RightArmClaw.addOrReplaceChild("Claw2", CubeListBuilder.create().texOffs(44, 93).addBox(-5.25F, -2.5F, 0.0F, 6.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -1.0F));

		PartDefinition Claw3 = RightArmClaw.addOrReplaceChild("Claw3", CubeListBuilder.create(), PartPose.offset(-1.0F, -2.0F, -1.0F));

		PartDefinition Claw3_r1 = Claw3.addOrReplaceChild("Claw3_r1", CubeListBuilder.create().texOffs(44, 87).mirror().addBox(1.5F, -2.0F, -2.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, 0.0F, -1.25F, -2.8362F, 0.0F, 3.1416F));

		PartDefinition Claw4 = RightArmClaw.addOrReplaceChild("Claw4", CubeListBuilder.create(), PartPose.offset(1.0F, -2.0F, 0.0F));

		PartDefinition Claw4_r1 = Claw4.addOrReplaceChild("Claw4_r1", CubeListBuilder.create().texOffs(44, 87).addBox(0.0F, -2.0F, -4.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.25F, 0.3927F, 0.0F, 0.0873F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.sin(ageInTicks/5)/6);
		animateTentacleX(RightArmSeg2,Mth.sin(ageInTicks/5)/4);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}