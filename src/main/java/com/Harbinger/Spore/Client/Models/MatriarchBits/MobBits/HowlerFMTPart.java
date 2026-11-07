package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;
public class HowlerFMTPart<T extends LivingEntity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Head;
	private final ModelPart topRightFangs;
	private final ModelPart topLegFangs;
	private final ModelPart flower3;
	private final ModelPart flower2;
	private final ModelPart flower;
	private final ModelPart flower4;
	private final ModelPart Eye;
	private final ModelPart pupil;

	public HowlerFMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Head = this.segment.getChild("Head");
		this.topRightFangs = this.Head.getChild("topRightFangs");
		this.topLegFangs = this.Head.getChild("topLegFangs");
		this.flower3 = this.Head.getChild("flower3");
		this.flower2 = this.Head.getChild("flower2");
		this.flower = this.Head.getChild("flower");
		this.flower4 = this.Head.getChild("flower4");
		this.Eye = this.Head.getChild("Eye");
		this.pupil = this.Eye.getChild("pupil");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Head = segment.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 66).addBox(-4.0F, -3.0F, -1.5F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, -4.0F));

		PartDefinition cube_r1 = Head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(33, 9).addBox(1.0F, -29.0F, -13.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2F, 19.1F, 4.0F, -0.2199F, -0.0971F, 0.3518F));

		PartDefinition cube_r2 = Head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 17).addBox(1.0F, -29.0F, -13.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4F, 22.1F, -0.7F, -0.2482F, 0.2749F, 0.1014F));

		PartDefinition cube_r3 = Head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(33, 0).addBox(1.0F, -29.0F, -13.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 23.9F, 3.2F, -0.2618F, 0.0F, -0.2618F));

		PartDefinition cube_r4 = Head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(29, 26).addBox(1.0F, -29.0F, -13.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 22.1F, 5.1F, -0.2618F, 0.0F, -0.2618F));

		PartDefinition cube_r5 = Head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(63, 55).addBox(-4.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7F, -0.1F, 4.2F, 0.0385F, 0.0455F, 0.191F));

		PartDefinition cube_r6 = Head.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(54, 44).addBox(-4.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, -0.2F, 3.2F, -0.1384F, -0.3891F, 0.0286F));

		PartDefinition cube_r7 = Head.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(62, 29).addBox(-4.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 1.0F, 1.7F, -0.0978F, 0.2935F, -0.0363F));

		PartDefinition cube_r8 = Head.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(62, 18).addBox(-4.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, 0.1F, -0.9F, 0.1571F, -0.6632F, 0.0F));

		PartDefinition cube_r9 = Head.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(21, 55).addBox(-4.0F, -5.0F, -4.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.8F, 0.9F, 0.0731F, -0.3595F, -0.2053F));

		PartDefinition cube_r10 = Head.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(66, 11).addBox(-1.0F, -4.0F, -6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.7F, -1.9F, -0.2618F, 0.0F, 0.0F));

		PartDefinition topRightFangs = Head.addOrReplaceChild("topRightFangs", CubeListBuilder.create(), PartPose.offset(-2.35F, -2.05F, -3.7F));

		PartDefinition cube_r11 = topRightFangs.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 39).addBox(1.0F, -2.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9541F, 2.55F, -0.577F, 0.0F, 0.3054F, 0.0F));

		PartDefinition cube_r12 = topRightFangs.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(10, 39).addBox(1.0F, -2.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.054F, -0.5F, -0.477F, 0.0F, -0.2094F, -0.0698F));

		PartDefinition cube_r13 = topRightFangs.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(10, 39).addBox(1.0F, -2.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.804F, 1.0F, -0.477F, 0.0F, 0.0524F, -0.0698F));

		PartDefinition topLegFangs = Head.addOrReplaceChild("topLegFangs", CubeListBuilder.create(), PartPose.offset(1.0F, -0.6F, -6.0F));

		PartDefinition cube_r14 = topLegFangs.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 39).addBox(1.0F, -2.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 1.6F, -0.8F, 0.1047F, -0.4014F, 0.0F));

		PartDefinition cube_r15 = topLegFangs.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(20, 39).addBox(1.0F, -2.0F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.0215F, -0.1732F, -0.124F));

		PartDefinition flower3 = Head.addOrReplaceChild("flower3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.75F, -10.25F, 3.5F, -0.9784F, -0.1588F, 0.667F));

		PartDefinition cube_r16 = flower3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(76, 113).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r17 = flower3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(59, 103).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r18 = flower3.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(85, 106).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r19 = flower3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(86, 99).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition flower2 = Head.addOrReplaceChild("flower2", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.25F, -8.05F, -2.7F, 0.8814F, 0.8237F, -0.533F));

		PartDefinition cube_r20 = flower2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(76, 113).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r21 = flower2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(59, 103).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r22 = flower2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(85, 106).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r23 = flower2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(86, 99).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition flower = Head.addOrReplaceChild("flower", CubeListBuilder.create(), PartPose.offsetAndRotation(1.75F, -11.25F, -2.7F, 0.6981F, 0.0F, 0.4363F));

		PartDefinition cube_r24 = flower.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(76, 113).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r25 = flower.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(59, 103).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r26 = flower.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(85, 106).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r27 = flower.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(86, 99).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition flower4 = Head.addOrReplaceChild("flower4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.85F, -11.25F, 0.2F, -0.1042F, 0.8419F, -0.4418F));

		PartDefinition cube_r28 = flower4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(76, 113).addBox(-4.0F, 0.0F, -6.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r29 = flower4.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(59, 103).addBox(-4.0F, 0.0F, 0.0F, 7.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r30 = flower4.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(85, 106).addBox(0.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r31 = flower4.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(86, 99).addBox(-6.0F, 0.0F, -3.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition Eye = Head.addOrReplaceChild("Eye", CubeListBuilder.create().texOffs(96, 17).addBox(-3.1924F, -6.0115F, -3.9335F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.5F)), PartPose.offsetAndRotation(-0.3727F, 2.3757F, -2.0938F, 0.3822F, 0.0927F, -0.2264F));

		PartDefinition pupil = Eye.addOrReplaceChild("pupil", CubeListBuilder.create().texOffs(112, 36).addBox(-2.4F, -1.5086F, -0.8695F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-1.0F)), PartPose.offset(0.7905F, -2.9971F, -3.436F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.topRightFangs.yRot = Mth.sin(ageInTicks/6)/7;
		this.topLegFangs.yRot = -topRightFangs.yRot;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}