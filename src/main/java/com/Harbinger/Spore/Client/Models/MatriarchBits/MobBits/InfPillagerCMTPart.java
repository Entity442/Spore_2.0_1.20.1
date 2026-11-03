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

import java.util.List;

public class InfPillagerCMTPart<T extends LivingEntity> extends EntityModel<T>  implements ItemUsageMT {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart RightForArm;
	private final ModelPart head;
	private final ModelPart nose;
	private final ModelPart Banner;

	public InfPillagerCMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.RightForArm = this.RightArm.getChild("RightForArm");
		this.head = this.segment.getChild("head");
		this.nose = this.head.getChild("nose");
		this.Banner = this.segment.getChild("Banner");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(40, 52).addBox(-2.0F, -2.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.4399F));

		PartDefinition RightForArm = RightArm.addOrReplaceChild("RightForArm", CubeListBuilder.create().texOffs(28, 52).addBox(-2.0F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = segment.addOrReplaceChild("head", CubeListBuilder.create().texOffs(20, 16).addBox(-4.0F, -10.0F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, -2.0F, -0.1806F, -0.2577F, 0.7883F));

		PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(22, 32).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -1.0F));

		PartDefinition Banner = segment.addOrReplaceChild("Banner", CubeListBuilder.create().texOffs(120, 84).addBox(-1.0F, -35.0F, -1.0F, 2.0F, 35.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-2.0F, 7.7F, -3.5F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Fabric_r1 = Banner.addOrReplaceChild("Fabric_r1", CubeListBuilder.create().texOffs(0, 64).addBox(-20.0F, -10.0F, -0.5F, 40.0F, 20.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, -16.4F, -0.8F, 0.0F, 0.0F, 1.5708F));

		PartDefinition PoleTop_r1 = Banner.addOrReplaceChild("PoleTop_r1", CubeListBuilder.create().texOffs(0, 106).addBox(-1.0F, -20.0F, -1.0F, 2.0F, 20.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-10.0F, -35.4F, 0.0F, 0.0F, 0.0F, 1.5708F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		RightArm.xRot = Mth.cos(ageInTicks/6/6);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public List<ModelPart> getModelList() {
		return List.of(segment,RightArm,RightForArm);
	}
}