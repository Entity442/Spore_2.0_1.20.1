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

public class WorkerLevel2BaseTail<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl2_worker_base_tail;
	private final ModelPart hanging_vein_8;
	private final ModelPart base_tail_2;
	private final ModelPart base_tail_3_bone_1;
	private final ModelPart base_tail_3_bone_2;
	private final ModelPart base_tail_3_bone_3;
	private final ModelPart base_tail_3_bone_4;
	private final ModelPart base_tail_3;
	private final ModelPart base_tail_end_split_1;
	private final ModelPart base_tail_end_split_2;

	public WorkerLevel2BaseTail() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_base_tail = root.getChild("lvl2_worker_base_tail");
		this.hanging_vein_8 = this.lvl2_worker_base_tail.getChild("hanging_vein_8");
		this.base_tail_2 = this.lvl2_worker_base_tail.getChild("base_tail_2");
		this.base_tail_3_bone_1 = this.base_tail_2.getChild("base_tail_3_bone_1");
		this.base_tail_3_bone_2 = this.base_tail_2.getChild("base_tail_3_bone_2");
		this.base_tail_3_bone_3 = this.base_tail_2.getChild("base_tail_3_bone_3");
		this.base_tail_3_bone_4 = this.base_tail_2.getChild("base_tail_3_bone_4");
		this.base_tail_3 = this.base_tail_2.getChild("base_tail_3");
		this.base_tail_end_split_1 = this.base_tail_3.getChild("base_tail_end_split_1");
		this.base_tail_end_split_2 = this.base_tail_3.getChild("base_tail_end_split_2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_base_tail = partdefinition.addOrReplaceChild("lvl2_worker_base_tail", CubeListBuilder.create().texOffs(0, 24).addBox(-3.5F, -3.0169F, -0.5382F, 7.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 3.2F, 8.5F, -0.5669F, 0.0149F, 0.041F));

		PartDefinition spine_r1 = lvl2_worker_base_tail.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(58, 40).addBox(-1.0F, -1.0F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -3.0169F, 3.9618F, -0.1747F, -0.043F, 0.0076F));

		PartDefinition hanging_vein_8 = lvl2_worker_base_tail.addOrReplaceChild("hanging_vein_8", CubeListBuilder.create().texOffs(46, 58).addBox(-2.5F, -0.5F, 0.0F, 5.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 3.1831F, 5.4618F, 0.5703F, 0.0088F, -0.0423F));

		PartDefinition base_tail_2 = lvl2_worker_base_tail.addOrReplaceChild("base_tail_2", CubeListBuilder.create().texOffs(36, 0).addBox(-2.5F, -2.5F, -0.9F, 5.0F, 5.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2169F, 8.7617F, -0.5239F, 0.0538F, -0.0814F));

		PartDefinition base_tail_3_bone_1 = base_tail_2.addOrReplaceChild("base_tail_3_bone_1", CubeListBuilder.create().texOffs(58, 49).addBox(-6.5F, -2.0F, 0.0F, 7.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 3.1F, 0.0F, 0.3491F, -0.1745F));

		PartDefinition base_tail_3_bone_2 = base_tail_2.addOrReplaceChild("base_tail_3_bone_2", CubeListBuilder.create().texOffs(36, 22).addBox(-1.0F, -0.5F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 58).addBox(-1.0F, -2.5F, 0.0F, 11.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.0F, 3.1F, -0.0275F, -0.3042F, 0.0915F));

		PartDefinition base_tail_3_bone_3 = base_tail_2.addOrReplaceChild("base_tail_3_bone_3", CubeListBuilder.create().texOffs(0, 56).addBox(-1.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 0.0F, 7.6F, -3.1031F, -0.2148F, 2.9629F));

		PartDefinition bone_r1 = base_tail_3_bone_3.addOrReplaceChild("bone_r1", CubeListBuilder.create().texOffs(36, 16).addBox(-6.0F, -3.0F, 0.0F, 14.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 3.1416F, 0.0F, 0.0F));

		PartDefinition base_tail_3_bone_4 = base_tail_2.addOrReplaceChild("base_tail_3_bone_4", CubeListBuilder.create().texOffs(58, 53).addBox(-0.5F, -2.0F, 0.0F, 7.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 8.1F, 0.0F, -0.3491F, 0.1745F));

		PartDefinition base_tail_3 = base_tail_2.addOrReplaceChild("base_tail_3", CubeListBuilder.create().texOffs(0, 40).addBox(-2.0F, -2.0F, -0.5F, 4.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4F, 9.0F, 0.6973F, -0.0949F, -0.0227F));

		PartDefinition base_tail_end_split_1 = base_tail_3.addOrReplaceChild("base_tail_end_split_1", CubeListBuilder.create().texOffs(34, 24).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(0.0F, -3.0F, -1.0F, 0.0F, 6.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 10.5F, 0.223F, 0.5064F, 0.0983F));

		PartDefinition base_tail_end_split_2 = base_tail_3.addOrReplaceChild("base_tail_end_split_2", CubeListBuilder.create(), PartPose.offset(-2.0F, -0.5F, 11.0F));

		PartDefinition tail_split_end_r1 = base_tail_end_split_2.addOrReplaceChild("tail_split_end_r1", CubeListBuilder.create().texOffs(32, 40).addBox(0.0F, -2.5F, -0.5F, 0.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1316F, -0.1289F, -0.0198F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/6)/6;
		float val1 = Mth.sin(ageInTicks/7)/6;
		float val2 = Mth.cos(ageInTicks/5)/8;
		animateTentacleY(lvl2_worker_base_tail,val);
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
		lvl2_worker_base_tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}