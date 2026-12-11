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

public class WorkerLevel3Exoskeleton<T extends Worker> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart lvl3_worker_exoskeleton;
	private final ModelPart front_body_exoskeleton;
	private final ModelPart middle_body_exoskeleton;
	private final ModelPart back_body_exoskeleton;

	public WorkerLevel3Exoskeleton() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.lvl3_worker_exoskeleton = root.getChild("lvl3_worker_exoskeleton");
		this.front_body_exoskeleton = this.lvl3_worker_exoskeleton.getChild("front_body_exoskeleton");
		this.middle_body_exoskeleton = this.lvl3_worker_exoskeleton.getChild("middle_body_exoskeleton");
		this.back_body_exoskeleton = this.lvl3_worker_exoskeleton.getChild("back_body_exoskeleton");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition lvl3_worker_exoskeleton = partdefinition.addOrReplaceChild("lvl3_worker_exoskeleton", CubeListBuilder.create(), PartPose.offset(-0.3895F, -8.8802F, 3.8057F));

		PartDefinition front_body_exoskeleton = lvl3_worker_exoskeleton.addOrReplaceChild("front_body_exoskeleton", CubeListBuilder.create(), PartPose.offset(0.0757F, -0.0454F, -0.155F));

		PartDefinition small_calcified_exoskeleton_r1 = front_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r1", CubeListBuilder.create().texOffs(0, 153).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 7.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(17.8138F, -6.5744F, -7.1507F, -0.1916F, 0.1783F, 0.0832F));

		PartDefinition small_calcified_exoskeleton_r2 = front_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r2", CubeListBuilder.create().texOffs(96, 151).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(10.8138F, -9.5744F, -13.1507F, -0.024F, -0.2224F, -0.2277F));

		PartDefinition small_calcified_exoskeleton_r3 = front_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r3", CubeListBuilder.create().texOffs(60, 151).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-10.1862F, -9.5744F, -9.1507F, -0.024F, -0.2224F, -0.2277F));

		PartDefinition small_calcified_exoskeleton_r4 = front_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r4", CubeListBuilder.create().texOffs(142, 137).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-11.1862F, -5.5744F, -17.1507F, -0.0533F, 0.2184F, -0.1167F));

		PartDefinition large_calcified_exoskeleton_r1 = front_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r1", CubeListBuilder.create().texOffs(0, 43).addBox(-11.0F, -10.5F, -14.5F, 20.0F, 17.0F, 23.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(10.3138F, 0.4256F, -5.1507F, -0.0437F, 0.0436F, 0.129F));

		PartDefinition large_calcified_exoskeleton_r2 = front_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -10.5F, -14.5F, 22.0F, 21.0F, 22.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.6862F, -3.5744F, -6.1507F, 0.0437F, 0.0436F, -0.0417F));

		PartDefinition large_calcified_exoskeleton_r3 = front_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r3", CubeListBuilder.create().texOffs(86, 43).addBox(-9.0F, -10.5F, -14.5F, 20.0F, 14.0F, 22.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-9.6862F, 3.4256F, -8.1507F, 0.0437F, -0.0436F, -0.1764F));

		PartDefinition middle_body_exoskeleton = lvl3_worker_exoskeleton.addOrReplaceChild("middle_body_exoskeleton", CubeListBuilder.create(), PartPose.offset(-0.0757F, 0.0454F, 0.155F));

		PartDefinition small_calcified_exoskeleton_r5 = middle_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r5", CubeListBuilder.create().texOffs(124, 28).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-12.4929F, 4.6621F, 15.0413F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition small_calcified_exoskeleton_r6 = middle_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r6", CubeListBuilder.create().texOffs(132, 155).addBox(-3.5F, -4.5F, -3.5F, 7.0F, 9.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(14.229F, -1.5872F, 5.2042F, -0.1375F, -0.0295F, 0.2886F));

		PartDefinition small_calcified_exoskeleton_r7 = middle_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r7", CubeListBuilder.create().texOffs(160, 155).addBox(-3.5F, -3.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(6.5071F, -6.5379F, 11.3413F, -0.0036F, 0.046F, 0.2018F));

		PartDefinition small_calcified_exoskeleton_r8 = middle_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r8", CubeListBuilder.create().texOffs(142, 119).addBox(-4.5F, -4.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(7.9652F, -7.6652F, 4.5393F, 0.1648F, -0.1731F, -0.0865F));

		PartDefinition large_calcified_exoskeleton_r4 = middle_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r4", CubeListBuilder.create().texOffs(72, 119).addBox(-8.5F, -7.0F, -9.0F, 17.0F, 11.0F, 18.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(6.4341F, 1.0987F, 7.1718F, -0.1204F, 0.0451F, 0.2635F));

		PartDefinition large_calcified_exoskeleton_r5 = middle_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r5", CubeListBuilder.create().texOffs(0, 87).addBox(-7.0F, -6.0F, -11.0F, 14.0F, 14.0F, 22.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-1.3674F, -5.2489F, 9.1796F, -0.0542F, 0.0082F, -0.5202F));

		PartDefinition large_calcified_exoskeleton_r6 = middle_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r6", CubeListBuilder.create().texOffs(86, 86).addBox(-10.0F, -7.0F, -9.5F, 20.0F, 10.0F, 19.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.0667F, 4.2503F, 7.6485F, -0.0481F, 0.0262F, -0.1715F));

		PartDefinition back_body_exoskeleton = lvl3_worker_exoskeleton.addOrReplaceChild("back_body_exoskeleton", CubeListBuilder.create(), PartPose.offset(-0.3063F, 0.5596F, 17.1284F));

		PartDefinition small_calcified_exoskeleton_r9 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r9", CubeListBuilder.create().texOffs(88, 28).addBox(-6.0F, -4.5F, -3.0F, 12.0F, 8.0F, 6.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0577F, 2.4837F, 15.4025F, -0.1745F, 0.0175F, -0.0524F));

		PartDefinition small_calcified_exoskeleton_r10 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r10", CubeListBuilder.create().texOffs(166, 0).addBox(-2.5F, -2.5F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-7.1097F, 0.2271F, 15.4652F, -0.5081F, -0.1821F, -0.6345F));

		PartDefinition small_calcified_exoskeleton_r11 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r11", CubeListBuilder.create().texOffs(0, 169).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-4.0292F, -5.9301F, 10.8948F, -0.1579F, -0.6593F, -0.4189F));

		PartDefinition small_calcified_exoskeleton_r12 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r12", CubeListBuilder.create().texOffs(164, 86).addBox(-2.5F, -2.5F, -4.0F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(4.9861F, -2.039F, 9.407F, -0.2213F, -0.0145F, 0.0758F));

		PartDefinition small_calcified_exoskeleton_r13 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r13", CubeListBuilder.create().texOffs(166, 11).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.0292F, -6.9301F, 4.8948F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition small_calcified_exoskeleton_r14 = back_body_exoskeleton.addOrReplaceChild("small_calcified_exoskeleton_r14", CubeListBuilder.create().texOffs(36, 153).addBox(-2.5F, -2.5F, -3.5F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-7.9729F, -0.3065F, 2.8679F, -0.2309F, -0.0288F, -0.3685F));

		PartDefinition large_calcified_exoskeleton_r7 = back_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r7", CubeListBuilder.create().texOffs(0, 123).addBox(-5.0F, -5.0F, -10.0F, 10.0F, 10.0F, 20.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.7585F, -3.1826F, 7.413F, -0.1316F, 0.0322F, -0.0407F));

		PartDefinition large_calcified_exoskeleton_r8 = back_body_exoskeleton.addOrReplaceChild("large_calcified_exoskeleton_r8", CubeListBuilder.create().texOffs(88, 0).addBox(-10.0F, -4.5F, -9.5F, 20.0F, 7.0F, 19.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.7585F, 3.1826F, 6.5869F, -0.0457F, 0.0303F, -0.0843F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		lvl3_worker_exoskeleton.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}