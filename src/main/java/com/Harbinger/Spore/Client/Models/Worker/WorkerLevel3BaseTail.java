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


public class WorkerLevel3BaseTail<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_base_tail;
	private final ModelPart base_tail_spine;
	private final ModelPart hanging_vein_10;
	private final ModelPart base_tail_2;
	private final ModelPart base_tail_3;
	private final ModelPart base_tail_3_bone_1;
	private final ModelPart base_tail_3_bone_2;
	private final ModelPart base_tail_3_bone_3;
	private final ModelPart base_tail_3_bone_4;
	private final ModelPart base_tail_4;
	private final ModelPart base_tail_end_split_1;
	private final ModelPart base_tail_end_split_2;

	public WorkerLevel3BaseTail() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_base_tail = root.getChild("lvl3_worker_base_tail");
		this.base_tail_spine = this.lvl3_worker_base_tail.getChild("base_tail_spine");
		this.hanging_vein_10 = this.lvl3_worker_base_tail.getChild("hanging_vein_10");
		this.base_tail_2 = this.lvl3_worker_base_tail.getChild("base_tail_2");
		this.base_tail_3 = this.base_tail_2.getChild("base_tail_3");
		this.base_tail_3_bone_1 = this.base_tail_3.getChild("base_tail_3_bone_1");
		this.base_tail_3_bone_2 = this.base_tail_3.getChild("base_tail_3_bone_2");
		this.base_tail_3_bone_3 = this.base_tail_3.getChild("base_tail_3_bone_3");
		this.base_tail_3_bone_4 = this.base_tail_3.getChild("base_tail_3_bone_4");
		this.base_tail_4 = this.base_tail_3.getChild("base_tail_4");
		this.base_tail_end_split_1 = this.base_tail_4.getChild("base_tail_end_split_1");
		this.base_tail_end_split_2 = this.base_tail_4.getChild("base_tail_end_split_2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_base_tail = partdefinition.addOrReplaceChild("lvl3_worker_base_tail", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1487F, -7.3187F, 36.8254F, -0.3927F, 0.0F, 0.0F));

		PartDefinition biomass_tail_r1 = lvl3_worker_base_tail.addOrReplaceChild("biomass_tail_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.0F, -8.5F, 9.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2497F, 0.9898F, 5.9919F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_spine = lvl3_worker_base_tail.addOrReplaceChild("base_tail_spine", CubeListBuilder.create(), PartPose.offset(0.1231F, -4.3008F, 4.9729F));

		PartDefinition bone_spikes_r1 = base_tail_spine.addOrReplaceChild("bone_spikes_r1", CubeListBuilder.create().texOffs(90, 24).addBox(0.0F, -3.5F, -8.0F, 0.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0064F, -1.7525F, 1.3723F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition spine_ridge_r1 = base_tail_spine.addOrReplaceChild("spine_ridge_r1", CubeListBuilder.create().texOffs(32, 67).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.7548F, 2.5741F, -0.3219F, -0.0161F, 0.0098F));

		PartDefinition spine_ridge_r2 = base_tail_spine.addOrReplaceChild("spine_ridge_r2", CubeListBuilder.create().texOffs(62, 18).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.2548F, -0.4259F, -0.0609F, 0.0115F, -0.0454F));

		PartDefinition spine_ridge_r3 = base_tail_spine.addOrReplaceChild("spine_ridge_r3", CubeListBuilder.create().texOffs(52, 18).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, -0.3452F, -3.4259F, -0.3232F, 0.039F, -0.1007F));

		PartDefinition spine_r1 = base_tail_spine.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(96, 103).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0792F, 0.488F, -0.0947F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition hanging_vein_10 = lvl3_worker_base_tail.addOrReplaceChild("hanging_vein_10", CubeListBuilder.create().texOffs(0, 107).addBox(-3.5F, -0.5F, 0.0F, 7.0F, 11.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3513F, 5.8187F, 8.1746F, 0.3927F, 0.0F, 0.0F));

		PartDefinition base_tail_2 = lvl3_worker_base_tail.addOrReplaceChild("base_tail_2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0989F, 2.641F, 13.2163F, -0.6109F, 0.0F, 0.0F));

		PartDefinition biomass_tail_r2 = base_tail_2.addOrReplaceChild("biomass_tail_r2", CubeListBuilder.create().texOffs(0, 25).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3486F, 0.9184F, 5.3366F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_3 = base_tail_2.addOrReplaceChild("base_tail_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3486F, 1.1816F, 11.6634F, 0.3503F, -0.082F, -0.0299F));

		PartDefinition biomass_tail_r3 = base_tail_3.addOrReplaceChild("biomass_tail_r3", CubeListBuilder.create().texOffs(46, 25).addBox(-3.0F, -3.0F, -8.0F, 6.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2869F, 0.2804F, 7.0172F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_3_bone_1 = base_tail_3.addOrReplaceChild("base_tail_3_bone_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.4546F, 0.2506F, 2.6997F, 0.0F, -1.3963F, 0.0F));

		PartDefinition bone_r1 = base_tail_3_bone_1.addOrReplaceChild("bone_r1", CubeListBuilder.create().texOffs(32, 74).addBox(0.0F, -4.0F, -8.0F, 0.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r4 = base_tail_3_bone_1.addOrReplaceChild("biomass_tail_r4", CubeListBuilder.create().texOffs(96, 71).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_3_bone_2 = base_tail_3.addOrReplaceChild("base_tail_3_bone_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5454F, 0.2506F, 2.6997F, 0.0F, 1.3963F, 0.0F));

		PartDefinition bone_r2 = base_tail_3_bone_2.addOrReplaceChild("bone_r2", CubeListBuilder.create().texOffs(64, 74).addBox(0.0F, -4.0F, -8.0F, 0.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, 0.1316F, -0.0322F, 3.1009F));

		PartDefinition biomass_tail_r5 = base_tail_3_bone_2.addOrReplaceChild("biomass_tail_r5", CubeListBuilder.create().texOffs(96, 87).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_3_bone_3 = base_tail_3.addOrReplaceChild("base_tail_3_bone_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.4546F, 0.2506F, 9.6997F, 0.0F, -1.1781F, 0.0F));

		PartDefinition bone_r3 = base_tail_3_bone_3.addOrReplaceChild("bone_r3", CubeListBuilder.create().texOffs(84, 47).addBox(0.0F, -4.0F, -8.0F, 0.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r6 = base_tail_3_bone_3.addOrReplaceChild("biomass_tail_r6", CubeListBuilder.create().texOffs(32, 98).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_3_bone_4 = base_tail_3.addOrReplaceChild("base_tail_3_bone_4", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5454F, 0.2506F, 9.6997F, 0.0F, 1.1781F, 0.0F));

		PartDefinition bone_r4 = base_tail_3_bone_4.addOrReplaceChild("bone_r4", CubeListBuilder.create().texOffs(90, 0).addBox(0.0F, -4.0F, -8.0F, 0.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3491F, 1.3191F, 9.9634F, 0.1316F, -0.0322F, 3.1009F));

		PartDefinition biomass_tail_r7 = base_tail_3_bone_4.addOrReplaceChild("biomass_tail_r7", CubeListBuilder.create().texOffs(64, 98).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.8F, 6.0F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_4 = base_tail_3.addOrReplaceChild("base_tail_4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.287F, 2.5196F, 13.3828F, 0.9607F, 0.0004F, -0.0082F));

		PartDefinition biomass_tail_r8 = base_tail_4.addOrReplaceChild("biomass_tail_r8", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5F, -2.0F, -7.0F, 5.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 5.6F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_end_split_1 = base_tail_4.addOrReplaceChild("base_tail_end_split_1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.3821F, 1.3682F, 9.8819F, 0.1745F, 0.4363F, 0.0F));

		PartDefinition tail_split_end_r1 = base_tail_end_split_1.addOrReplaceChild("tail_split_end_r1", CubeListBuilder.create().texOffs(46, 47).addBox(0.0F, -4.0F, -8.5F, 0.0F, 8.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3032F, 1.3667F, 10.4953F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r9 = base_tail_end_split_1.addOrReplaceChild("biomass_tail_r9", CubeListBuilder.create().texOffs(0, 48).addBox(-1.0F, -1.0F, -8.5F, 2.0F, 2.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1914F, 0.9774F, 7.5227F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition base_tail_end_split_2 = base_tail_4.addOrReplaceChild("base_tail_end_split_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0178F, 1.3562F, 9.8975F, 0.0F, -0.2182F, 0.0F));

		PartDefinition tail_split_end_r2 = base_tail_end_split_2.addOrReplaceChild("tail_split_end_r2", CubeListBuilder.create().texOffs(0, 67).addBox(0.0F, -4.0F, -7.0F, 0.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2473F, 1.1721F, 9.009F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r10 = base_tail_end_split_2.addOrReplaceChild("biomass_tail_r10", CubeListBuilder.create().texOffs(0, 91).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1355F, 0.7828F, 6.0365F, -0.1316F, 0.0322F, -0.0407F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/6)/6;
		float val1 = Mth.sin(ageInTicks/7)/6;
		float val2 = Mth.cos(ageInTicks/5)/8;
		animateTentacleY(lvl3_worker_base_tail,val);
		animateTentacleY(base_tail_2,val);
		animateTentacleY(base_tail_3,val);
		animateTentacleY(base_tail_end_split_1,val);
		animateTentacleY(base_tail_end_split_2,-val);
		animateTentacleZ(base_tail_3_bone_1,val1);
		animateTentacleZ(base_tail_3_bone_2,-val2);
		animateTentacleZ(base_tail_3_bone_3,-val1);
		animateTentacleZ(base_tail_3_bone_4,val2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_base_tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}