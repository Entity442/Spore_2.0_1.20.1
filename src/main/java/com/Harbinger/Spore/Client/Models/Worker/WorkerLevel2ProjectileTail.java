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


public class WorkerLevel2ProjectileTail<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl2_worker_projectile_tail;
	private final ModelPart projectile_tail_spine;
	private final ModelPart projectile_tail_2;
	private final ModelPart projectile_tail_3;
	private final ModelPart projectile_tail_4;

	public WorkerLevel2ProjectileTail() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl2_worker_projectile_tail = root.getChild("lvl2_worker_projectile_tail");
		this.projectile_tail_spine = this.lvl2_worker_projectile_tail.getChild("projectile_tail_spine");
		this.projectile_tail_2 = this.lvl2_worker_projectile_tail.getChild("projectile_tail_2");
		this.projectile_tail_3 = this.projectile_tail_2.getChild("projectile_tail_3");
		this.projectile_tail_4 = this.projectile_tail_3.getChild("projectile_tail_4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl2_worker_projectile_tail = partdefinition.addOrReplaceChild("lvl2_worker_projectile_tail", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1487F, 2.6813F, 12.8254F, 0.48F, 0.0F, 0.0F));

		PartDefinition biomass_tumor_r1 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r1", CubeListBuilder.create().texOffs(82, 12).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5449F, -0.7416F, 3.3572F, 0.1951F, 0.4097F, 2.1732F));

		PartDefinition biomass_tumor_r2 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r2", CubeListBuilder.create().texOffs(82, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5449F, -2.7416F, -1.6428F, -0.2215F, -0.1714F, 0.9933F));

		PartDefinition biomass_tumor_r3 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r3", CubeListBuilder.create().texOffs(0, 83).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4552F, -0.7416F, 3.3572F, 0.03F, -0.4934F, -1.6459F));

		PartDefinition biomass_tumor_r4 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r4", CubeListBuilder.create().texOffs(62, 81).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4552F, -2.7416F, -1.6428F, -0.4092F, -0.2317F, -1.6379F));

		PartDefinition biomass_tumor_r5 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r5", CubeListBuilder.create().texOffs(86, 69).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4552F, 3.2584F, 3.3572F, -0.0692F, 0.2387F, 0.535F));

		PartDefinition biomass_tumor_r6 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r6", CubeListBuilder.create().texOffs(0, 71).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4552F, 3.2584F, -1.6428F, 0.107F, 0.4224F, -0.2283F));

		PartDefinition biomass_tumor_r7 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r7", CubeListBuilder.create().texOffs(24, 83).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5449F, 3.2584F, 4.3572F, -0.592F, 0.2399F, 0.4333F));

		PartDefinition biomass_tumor_r8 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tumor_r8", CubeListBuilder.create().texOffs(62, 69).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5449F, 3.2584F, -1.6428F, -0.0094F, -0.2121F, 0.3151F));

		PartDefinition biomass_tail_r1 = lvl2_worker_projectile_tail.addOrReplaceChild("biomass_tail_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.0F, -8.5F, 9.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2497F, 0.9898F, 5.9919F, -0.1304F, 0.0368F, -0.0061F));

		PartDefinition projectile_tail_spine = lvl2_worker_projectile_tail.addOrReplaceChild("projectile_tail_spine", CubeListBuilder.create(), PartPose.offset(0.1231F, -4.3008F, 4.9729F));

		PartDefinition bone_spikes_r1 = projectile_tail_spine.addOrReplaceChild("bone_spikes_r1", CubeListBuilder.create().texOffs(0, 48).addBox(0.0F, -3.5F, -8.0F, 0.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0064F, -1.7525F, 1.3723F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition spine_ridge_r1 = projectile_tail_spine.addOrReplaceChild("spine_ridge_r1", CubeListBuilder.create().texOffs(32, 56).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.7548F, 2.5741F, -0.3219F, -0.0161F, 0.0098F));

		PartDefinition spine_ridge_r2 = projectile_tail_spine.addOrReplaceChild("spine_ridge_r2", CubeListBuilder.create().texOffs(32, 52).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, 0.2548F, -0.4259F, -0.0609F, 0.0115F, -0.0454F));

		PartDefinition spine_ridge_r3 = projectile_tail_spine.addOrReplaceChild("spine_ridge_r3", CubeListBuilder.create().texOffs(32, 48).addBox(-2.0F, -1.5F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0285F, -0.3452F, -3.4259F, -0.3232F, 0.039F, -0.1007F));

		PartDefinition spine_r1 = projectile_tail_spine.addOrReplaceChild("spine_r1", CubeListBuilder.create().texOffs(32, 69).addBox(-1.5F, -1.0F, -6.0F, 3.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0792F, 0.488F, -0.0947F, -0.192F, 0.0173F, -0.0436F));

		PartDefinition projectile_tail_2 = lvl2_worker_projectile_tail.addOrReplaceChild("projectile_tail_2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0989F, 0.941F, 13.1163F, 0.9163F, 0.0023F, -0.0084F));

		PartDefinition biomass_tumor_r9 = projectile_tail_2.addOrReplaceChild("biomass_tumor_r9", CubeListBuilder.create().texOffs(90, 34).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4811F, 3.1547F, 3.7237F, 0.091F, 0.4855F, 1.1251F));

		PartDefinition biomass_tumor_r10 = projectile_tail_2.addOrReplaceChild("biomass_tumor_r10", CubeListBuilder.create().texOffs(90, 24).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4811F, 3.1547F, 6.7237F, 0.9189F, -0.0939F, 1.6978F));

		PartDefinition biomass_tumor_r11 = projectile_tail_2.addOrReplaceChild("biomass_tumor_r11", CubeListBuilder.create().texOffs(86, 81).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4811F, 4.1547F, 6.3237F, -0.3262F, 0.4391F, 0.6146F));

		PartDefinition biomass_tumor_r12 = projectile_tail_2.addOrReplaceChild("biomass_tumor_r12", CubeListBuilder.create().texOffs(52, 15).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4811F, 2.1547F, 9.7237F, -0.3334F, 0.3128F, -0.5309F));

		PartDefinition biomass_tail_r2 = projectile_tail_2.addOrReplaceChild("biomass_tail_r2", CubeListBuilder.create().texOffs(0, 25).addBox(-3.5F, -3.5F, -8.0F, 7.0F, 7.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3486F, 0.9184F, 5.3366F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition projectile_tail_3 = projectile_tail_2.addOrReplaceChild("projectile_tail_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3486F, 2.4816F, 12.4633F, 0.6552F, -0.0268F, -0.0283F));

		PartDefinition biomass_tumor_r13 = projectile_tail_3.addOrReplaceChild("biomass_tumor_r13", CubeListBuilder.create().texOffs(86, 91).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9746F, 2.0416F, 8.4859F, -0.254F, 0.2648F, 1.7838F));

		PartDefinition biomass_tumor_r14 = projectile_tail_3.addOrReplaceChild("biomass_tumor_r14", CubeListBuilder.create().texOffs(90, 54).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0254F, 3.0416F, 9.4859F, -0.5227F, -0.0711F, -0.4151F));

		PartDefinition biomass_tumor_r15 = projectile_tail_3.addOrReplaceChild("biomass_tumor_r15", CubeListBuilder.create().texOffs(90, 44).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9746F, 3.0416F, 12.4859F, -0.4102F, 0.629F, 1.0996F));

		PartDefinition biomass_tumor_r16 = projectile_tail_3.addOrReplaceChild("biomass_tumor_r16", CubeListBuilder.create().texOffs(48, 93).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9746F, -1.9584F, 4.4859F, -0.5962F, -0.252F, 0.5046F));

		PartDefinition biomass_tail_r3 = projectile_tail_3.addOrReplaceChild("biomass_tail_r3", CubeListBuilder.create().texOffs(46, 25).addBox(-3.0F, -3.0F, -8.0F, 6.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2869F, 0.2804F, 7.0172F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition projectile_tail_4 = projectile_tail_3.addOrReplaceChild("projectile_tail_4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.187F, 1.3196F, 13.1828F, 1.0482F, -0.0171F, -0.0385F));

		PartDefinition protective_calcification_r1 = projectile_tail_4.addOrReplaceChild("protective_calcification_r1", CubeListBuilder.create().texOffs(52, 0).addBox(-4.0F, -4.0F, -3.5F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.1312F, 1.0746F, 8.8841F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition biomass_tail_r4 = projectile_tail_4.addOrReplaceChild("biomass_tail_r4", CubeListBuilder.create().texOffs(46, 47).addBox(-4.5F, -4.0F, -7.0F, 8.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.6F, 5.4F, -0.1316F, 0.0322F, -0.0407F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.cos(ageInTicks/7)/6;
		animateTentacleX(projectile_tail_2,val);
		animateTentacleX(projectile_tail_3,val);
		animateTentacleX(projectile_tail_4,val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl2_worker_projectile_tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}