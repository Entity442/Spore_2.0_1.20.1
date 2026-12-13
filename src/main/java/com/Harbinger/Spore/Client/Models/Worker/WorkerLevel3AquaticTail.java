package com.Harbinger.Spore.Client.Models.Worker;

import com.Harbinger.Spore.Client.Models.TentacledModel;
import com.Harbinger.Spore.Sentities.Fungoid.Worker;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;


public class WorkerLevel3AquaticTail<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_aquatic_tail;
	private final ModelPart aquatic_tail_spine;
	private final ModelPart aquatic_tail_2;
	private final ModelPart aquatic_tail_3;
	private final ModelPart aquatic_tail_3_fin_1;
	private final ModelPart aquatic_tail_3_fin_2;
	private final ModelPart aquatic_tail_3_fin_3;
	private final ModelPart aquatic_tail_3_fin_4;
	private final ModelPart aquatic_tail_4;

	public WorkerLevel3AquaticTail() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_aquatic_tail = root.getChild("lvl3_worker_aquatic_tail");
		this.aquatic_tail_spine = this.lvl3_worker_aquatic_tail.getChild("aquatic_tail_spine");
		this.aquatic_tail_2 = this.lvl3_worker_aquatic_tail.getChild("aquatic_tail_2");
		this.aquatic_tail_3 = this.aquatic_tail_2.getChild("aquatic_tail_3");
		this.aquatic_tail_3_fin_1 = this.aquatic_tail_3.getChild("aquatic_tail_3_fin_1");
		this.aquatic_tail_3_fin_2 = this.aquatic_tail_3.getChild("aquatic_tail_3_fin_2");
		this.aquatic_tail_3_fin_3 = this.aquatic_tail_3.getChild("aquatic_tail_3_fin_3");
		this.aquatic_tail_3_fin_4 = this.aquatic_tail_3.getChild("aquatic_tail_3_fin_4");
		this.aquatic_tail_4 = this.aquatic_tail_3.getChild("aquatic_tail_4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_aquatic_tail = partdefinition.addOrReplaceChild("lvl3_worker_aquatic_tail", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1487F, -7.3187F, 36.8254F, 0.131F, -0.0433F, -0.0057F));

		PartDefinition fin_r1 = lvl3_worker_aquatic_tail.addOrReplaceChild("fin_r1", CubeListBuilder.create().texOffs(116, 90).addBox(0.0F, -3.5F, -9.0F, 0.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2762F, 7.4966F, 5.6245F, -0.1304F, 0.0368F, -0.0061F));

		PartDefinition biomass_tail_r1 = lvl3_worker_aquatic_tail.addOrReplaceChild("biomass_tail_r1", CubeListBuilder.create().texOffs(76, 42).addBox(-4.5F, -4.0F, -8.5F, 9.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2497F, 0.9898F, 5.9919F, -0.1304F, 0.0368F, -0.0061F));

		PartDefinition aquatic_tail_spine = lvl3_worker_aquatic_tail.addOrReplaceChild("aquatic_tail_spine", CubeListBuilder.create(), PartPose.offset(0.1231F, -4.3008F, 4.9729F));

		PartDefinition bone_spikes_r1 = aquatic_tail_spine.addOrReplaceChild("bone_spikes_r1", CubeListBuilder.create().texOffs(116, 116).addBox(0.0F, -3.5F, -8.0F, 0.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0064F, -1.7525F, 1.3723F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition spine_ridge_r1 = aquatic_tail_spine.addOrReplaceChild("spine_ridge_r1", CubeListBuilder.create().texOffs(20, 71).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.7548F, 2.5741F, -0.3219F, -0.0161F, 0.0098F));

		PartDefinition spine_ridge_r2 = aquatic_tail_spine.addOrReplaceChild("spine_ridge_r2", CubeListBuilder.create().texOffs(10, 71).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.2548F, -0.4259F, -0.0609F, 0.0115F, -0.0454F));

		PartDefinition spine_ridge_r3 = aquatic_tail_spine.addOrReplaceChild("spine_ridge_r3", CubeListBuilder.create().texOffs(0, 71).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, -0.3452F, -3.4259F, -0.3232F, 0.039F, -0.1007F));

		PartDefinition spine_r1 = aquatic_tail_spine.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(124, 0).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0792F, 0.488F, -0.0947F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition aquatic_tail_2 = lvl3_worker_aquatic_tail.addOrReplaceChild("aquatic_tail_2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0989F, 0.941F, 13.1163F, 0.0001F, 0.0023F, 0.0352F));

		PartDefinition fin_r2 = aquatic_tail_2.addOrReplaceChild("fin_r2", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -11.5F, -10.0F, 0.0F, 23.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3493F, 0.8981F, 5.3205F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r2 = aquatic_tail_2.addOrReplaceChild("biomass_tail_r2", CubeListBuilder.create().texOffs(76, 67).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3486F, 0.9184F, 5.3366F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_3 = aquatic_tail_2.addOrReplaceChild("aquatic_tail_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3486F, 2.4816F, 12.4633F, -0.0005F, 0.0168F, 0.0153F));

		PartDefinition fin_r3 = aquatic_tail_3.addOrReplaceChild("fin_r3", CubeListBuilder.create().texOffs(40, 0).addBox(0.0F, -11.0F, -10.0F, 0.0F, 22.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(80, 0).addBox(-3.0F, -3.0F, -8.0F, 6.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2869F, 0.2804F, 7.0172F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_3_fin_1 = aquatic_tail_3.addOrReplaceChild("aquatic_tail_3_fin_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.4546F, 0.2506F, 2.6997F, 0.0F, -1.2217F, 0.0F));

		PartDefinition fin_r4 = aquatic_tail_3_fin_1.addOrReplaceChild("fin_r4", CubeListBuilder.create().texOffs(0, 43).addBox(0.0F, -5.0F, -9.0F, 0.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, 0.1316F, -0.0322F, 3.1009F));

		PartDefinition biomass_tail_r3 = aquatic_tail_3_fin_1.addOrReplaceChild("biomass_tail_r3", CubeListBuilder.create().texOffs(80, 22).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_3_fin_2 = aquatic_tail_3.addOrReplaceChild("aquatic_tail_3_fin_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5454F, 0.2506F, 2.6997F, 0.0F, 1.2217F, 0.0F));

		PartDefinition fin_r5 = aquatic_tail_3_fin_2.addOrReplaceChild("fin_r5", CubeListBuilder.create().texOffs(44, 90).addBox(0.0F, -5.0F, -9.0F, 0.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r4 = aquatic_tail_3_fin_2.addOrReplaceChild("biomass_tail_r4", CubeListBuilder.create().texOffs(112, 22).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_3_fin_3 = aquatic_tail_3.addOrReplaceChild("aquatic_tail_3_fin_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.4546F, 0.2506F, 9.6997F, 0.0F, -0.9599F, 0.0F));

		PartDefinition fin_r6 = aquatic_tail_3_fin_3.addOrReplaceChild("fin_r6", CubeListBuilder.create().texOffs(80, 90).addBox(0.0F, -5.0F, -9.0F, 0.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, 0.1316F, -0.0322F, 3.1009F));

		PartDefinition biomass_tail_r5 = aquatic_tail_3_fin_3.addOrReplaceChild("biomass_tail_r5", CubeListBuilder.create().texOffs(36, 118).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_3_fin_4 = aquatic_tail_3.addOrReplaceChild("aquatic_tail_3_fin_4", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5454F, 0.2506F, 9.6997F, 0.0F, 0.9599F, 0.0F));

		PartDefinition fin_r7 = aquatic_tail_3_fin_4.addOrReplaceChild("fin_r7", CubeListBuilder.create().texOffs(0, 106).addBox(0.0F, -5.0F, -9.0F, 0.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r6 = aquatic_tail_3_fin_4.addOrReplaceChild("biomass_tail_r6", CubeListBuilder.create().texOffs(68, 118).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition aquatic_tail_4 = aquatic_tail_3.addOrReplaceChild("aquatic_tail_4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.187F, 1.3196F, 13.1828F, 0.0003F, -0.0171F, 0.0052F));

		PartDefinition fin_r8 = aquatic_tail_4.addOrReplaceChild("fin_r8", CubeListBuilder.create().texOffs(0, 126).addBox(-0.5F, -12.0F, 9.0F, 0.0F, 24.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(40, 42).addBox(-0.5F, -12.0F, -9.0F, 0.0F, 24.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.6F, 5.4F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r7 = aquatic_tail_4.addOrReplaceChild("biomass_tail_r7", CubeListBuilder.create().texOffs(-3, 80).addBox(-3.5F, -3.0F, -7.0F, 5.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.6F, 5.4F, -0.1316F, 0.0322F, -0.0407F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float moveValue;
		if (!(limbSwingAmount > -0.05F && limbSwingAmount < 0.15F)){
			moveValue = Mth.cos(limbSwing * 0.8F) * 0.8F * limbSwingAmount;
		}else {
			moveValue = Mth.cos(ageInTicks/8)/8;
		}
		animateTentacleY(lvl3_worker_aquatic_tail,moveValue);
		animateTentacleY(aquatic_tail_2,moveValue);
		animateTentacleY(aquatic_tail_3,moveValue);
		float moveS = moveValue * 2f;
		animateTentacleY(aquatic_tail_3_fin_1,moveS);
		animateTentacleY(aquatic_tail_3_fin_2,moveS);
		animateTentacleY(aquatic_tail_3_fin_3,moveS);
		animateTentacleY(aquatic_tail_3_fin_4,moveS);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_aquatic_tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}