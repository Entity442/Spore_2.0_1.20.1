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

public class WorkerLevel3ScytheArms<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor

	private final ModelPart lvl3_worker_scythe_arms;
	private final ModelPart right_lower_sickle_1;
	private final ModelPart right_lower_sickle_2;
	private final ModelPart right_lower_sickle_3;
	private final ModelPart right_lower_sickle_4;
	private final ModelPart left_lower_sickle_1;
	private final ModelPart left_lower_sickle_2;
	private final ModelPart left_lower_sickle_3;
	private final ModelPart left_lower_sickle_4;

	public WorkerLevel3ScytheArms() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_scythe_arms = root.getChild("lvl3_worker_scythe_arms");
		this.right_lower_sickle_1 = this.lvl3_worker_scythe_arms.getChild("right_lower_sickle_1");
		this.right_lower_sickle_2 = this.right_lower_sickle_1.getChild("right_lower_sickle_2");
		this.right_lower_sickle_3 = this.right_lower_sickle_2.getChild("right_lower_sickle_3");
		this.right_lower_sickle_4 = this.right_lower_sickle_3.getChild("right_lower_sickle_4");
		this.left_lower_sickle_1 = this.lvl3_worker_scythe_arms.getChild("left_lower_sickle_1");
		this.left_lower_sickle_2 = this.left_lower_sickle_1.getChild("left_lower_sickle_2");
		this.left_lower_sickle_3 = this.left_lower_sickle_2.getChild("left_lower_sickle_3");
		this.left_lower_sickle_4 = this.left_lower_sickle_3.getChild("left_lower_sickle_4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_scythe_arms = partdefinition.addOrReplaceChild("lvl3_worker_scythe_arms", CubeListBuilder.create(), PartPose.offset(-0.3F, -2.0F, -23.95F));

		PartDefinition right_lower_sickle_1 = lvl3_worker_scythe_arms.addOrReplaceChild("right_lower_sickle_1", CubeListBuilder.create().texOffs(50, 18).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, -1.0297F, -0.1484F, 0.0175F));

		PartDefinition expanded_flesh_r1 = right_lower_sickle_1.addOrReplaceChild("expanded_flesh_r1", CubeListBuilder.create().texOffs(76, 43).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 12.5F, 0.5F, -0.0826F, -0.1168F, -0.3407F));

		PartDefinition expanded_flesh_r2 = right_lower_sickle_1.addOrReplaceChild("expanded_flesh_r2", CubeListBuilder.create().texOffs(50, 39).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 5.5F, -2.5F, 0.1331F, -0.3909F, 0.3009F));

		PartDefinition right_lower_sickle_2 = right_lower_sickle_1.addOrReplaceChild("right_lower_sickle_2", CubeListBuilder.create().texOffs(42, 46).addBox(-1.5F, -1.5F, -12.5F, 3.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, 14.5F, -1.5F, -0.6981F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r3 = right_lower_sickle_2.addOrReplaceChild("expanded_flesh_r3", CubeListBuilder.create().texOffs(76, 49).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -10.0F, -0.3054F, -0.48F, -0.0873F));

		PartDefinition right_lower_sickle_3 = right_lower_sickle_2.addOrReplaceChild("right_lower_sickle_3", CubeListBuilder.create().texOffs(66, 30).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.2F, 1.0F, -12.0F));

		PartDefinition expanded_flesh_r4 = right_lower_sickle_3.addOrReplaceChild("expanded_flesh_r4", CubeListBuilder.create().texOffs(58, 76).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 3.5F, -1.5F, -0.2888F, 0.1639F, 0.354F));

		PartDefinition right_lower_sickle_4 = right_lower_sickle_3.addOrReplaceChild("right_lower_sickle_4", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition sickle_r1 = right_lower_sickle_4.addOrReplaceChild("sickle_r1", CubeListBuilder.create().texOffs(0, 46).addBox(0.0F, -9.3F, -5.0F, 0.0F, 21.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1F, -4.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition biomass_clump_r1 = right_lower_sickle_4.addOrReplaceChild("biomass_clump_r1", CubeListBuilder.create().texOffs(58, 64).addBox(-1.5F, -1.5F, -4.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, -2.7F, -0.1309F, 0.0F, 0.0F));

		PartDefinition left_lower_sickle_1 = lvl3_worker_scythe_arms.addOrReplaceChild("left_lower_sickle_1", CubeListBuilder.create().texOffs(42, 64).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, -1.1606F, 0.1484F, -0.0175F));

		PartDefinition expanded_flesh_r5 = left_lower_sickle_1.addOrReplaceChild("expanded_flesh_r5", CubeListBuilder.create().texOffs(66, 76).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 3.0F, -3.0F, 0.7231F, -0.5221F, -0.8073F));

		PartDefinition expanded_flesh_r6 = left_lower_sickle_1.addOrReplaceChild("expanded_flesh_r6", CubeListBuilder.create().texOffs(76, 55).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 8.5F, 0.5F, -0.6007F, -1.2641F, 0.9746F));

		PartDefinition left_lower_sickle_2 = left_lower_sickle_1.addOrReplaceChild("left_lower_sickle_2", CubeListBuilder.create().texOffs(50, 0).addBox(-1.5F, -1.5F, -12.5F, 3.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 14.5F, -1.5F, -0.6981F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r7 = left_lower_sickle_2.addOrReplaceChild("expanded_flesh_r7", CubeListBuilder.create().texOffs(74, 76).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -1.5F, -10.5F, -0.829F, 0.0F, 0.48F));

		PartDefinition left_lower_sickle_3 = left_lower_sickle_2.addOrReplaceChild("left_lower_sickle_3", CubeListBuilder.create().texOffs(76, 30).addBox(-1.0F, -1.5F, -1.5F, 2.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.2F, 1.0F, -12.0F));

		PartDefinition left_lower_sickle_4 = left_lower_sickle_3.addOrReplaceChild("left_lower_sickle_4", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition sickle_r2 = left_lower_sickle_4.addOrReplaceChild("sickle_r2", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -9.3F, -9.0F, 0.0F, 21.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1F, -4.0F, -0.1309F, 0.0F, 0.0F));

		PartDefinition expanded_flesh_r8 = left_lower_sickle_4.addOrReplaceChild("expanded_flesh_r8", CubeListBuilder.create().texOffs(58, 80).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 1.3389F, -3.2353F, -0.1809F, 0.5525F, 0.5725F));

		PartDefinition biomass_clump_r2 = left_lower_sickle_4.addOrReplaceChild("biomass_clump_r2", CubeListBuilder.create().texOffs(66, 18).addBox(-1.5F, -1.5F, -4.5F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, -2.7F, -0.1309F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		int rangedAttackAnimationTick = entity.getAttackAnimTicks();
		float r1 = Mth.sin(ageInTicks/6)/8;
		float r2 = Mth.cos(ageInTicks/7)/6;
		float r3 = Mth.sin(ageInTicks/8)/5;
		float r4 = Mth.cos(ageInTicks/9)/4;
		if (rangedAttackAnimationTick > 0){
			float swing = -2.0F + 1.5F * Mth.triangleWave(rangedAttackAnimationTick, 20.0F);
			animateTentacleX(right_lower_sickle_2,-swing);
			animateTentacleX(left_lower_sickle_2,-swing);
			animateTentacleX(right_lower_sickle_3,swing);
			animateTentacleX(left_lower_sickle_3,swing);
		}else {
			animateTentacleX(right_lower_sickle_1,r1);
			animateTentacleX(left_lower_sickle_1,r2);
			animateTentacleX(right_lower_sickle_2,-r2);
			animateTentacleX(left_lower_sickle_2,r3);
			animateTentacleX(right_lower_sickle_3,-r1);
			animateTentacleX(left_lower_sickle_3,r4);
		}
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_scythe_arms.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}