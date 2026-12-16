package com.Harbinger.Spore.Client.Models.Worker;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

import java.util.List;


public class WorkerLevel2BaseArms<T extends Worker> extends EntityModel<T> implements TentacledModel ,ArmPositioning{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl2_worker_base_arms;
	private final ModelPart right_lower_arm_1;
	private final ModelPart right_lower_arm_2;
	private final ModelPart left_lower_arm_2;

	public WorkerLevel2BaseArms() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_base_arms = root.getChild("lvl2_worker_base_arms");
		this.right_lower_arm_1 = this.lvl2_worker_base_arms.getChild("right_lower_arm_1");
		this.right_lower_arm_2 = this.right_lower_arm_1.getChild("right_lower_arm_2");
		this.left_lower_arm_2 = this.lvl2_worker_base_arms.getChild("left_lower_arm_2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_base_arms = partdefinition.addOrReplaceChild("lvl2_worker_base_arms", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.15F, -1.0F, -5.9F, -0.9163F, 0.0F, 0.0F));

		PartDefinition right_lower_arm_1 = lvl2_worker_base_arms.addOrReplaceChild("right_lower_arm_1", CubeListBuilder.create().texOffs(18, 0).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.15F, -1.0F, -0.05F, -0.2357F, -0.19F, 0.0162F));

		PartDefinition expanded_flesh_r1 = right_lower_arm_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(12, 33).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 6.6F, -2.5F, 0.5514F, -1.3155F, -0.4055F));

		PartDefinition expanded_flesh_r2 = right_lower_arm_1.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(32, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 10.5F, 0.2F, 0.48F, 0.3491F, -0.1745F));

		PartDefinition right_lower_arm_2 = right_lower_arm_1.addOrReplaceChild("right_lower_arm_2", CubeListBuilder.create().texOffs(0, 23).addBox(-1.2F, 1.0F, -2.9F, 2.0F, 9.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-0.2F, 2.0F, -4.9F, 0.0F, 14.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, -1.6F, 0.3927F, 0.0F, 0.0F));

		PartDefinition left_lower_arm_2 = lvl2_worker_base_arms.addOrReplaceChild("left_lower_arm_2", CubeListBuilder.create().texOffs(18, 16).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(30, 16).addBox(-1.5F, 7.0F, -0.5F, 5.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.15F, 1.0F, 0.05F, -0.0495F, 0.1906F, -0.0545F));

		PartDefinition expanded_flesh_r3 = left_lower_arm_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(30, 27).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 6.5F, -1.1F, 0.2399F, -0.4253F, 0.0739F));

		PartDefinition expanded_flesh_r4 = left_lower_arm_2.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(24, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 12.5F, -0.5F, -0.1952F, -0.2079F, -0.3124F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		int attackAnimationTick = entity.getAttackAnimTicks();
		if (attackAnimationTick > 0) {
			float swing = -1F + 0.75F * Mth.triangleWave((float)attackAnimationTick, 10.0F);
			this.animateTentacleX(right_lower_arm_1,swing);
			this.animateTentacleX(left_lower_arm_2,swing);
		}else {
			float val = Mth.sin(ageInTicks/7)/7;
			this.animateTentacleX(right_lower_arm_1,val);
			this.animateTentacleX(left_lower_arm_2,val);
		}
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl2_worker_base_arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public List<ModelPart> getRightArm() {
		return List.of(lvl2_worker_base_arms,right_lower_arm_1,right_lower_arm_2);
	}

	@Override
	public List<ModelPart> getLeftArm() {
		return List.of(lvl2_worker_base_arms,left_lower_arm_2);
	}
}