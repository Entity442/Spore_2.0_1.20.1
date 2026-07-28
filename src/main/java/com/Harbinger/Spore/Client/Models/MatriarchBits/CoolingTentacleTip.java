package com.Harbinger.Spore.Client.Models.MatriarchBits;// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Spore;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class CoolingTentacleTip<T extends Matriarch> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Spore.MODID, "coolingtentacletip"), "main");
	private final ModelPart CoolingTentacleV2;

	public CoolingTentacleTip() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.CoolingTentacleV2 = root.getChild("CoolingTentacleV2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition CoolingTentacleV2 = partdefinition.addOrReplaceChild("CoolingTentacleV2", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -16.0F, -5.0F, 10.0F, 16.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(0, 22).addBox(0.0F, -17.0F, -15.0F, 0.0F, 18.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(38, 21).addBox(0.0F, -17.0F, 3.0F, 0.0F, 18.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(0, 37).addBox(0.0F, 0.0F, -10.0F, 0.0F, 7.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = CoolingTentacleV2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(11, 13).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition structure_r1 = CoolingTentacleV2.addOrReplaceChild("structure_r1", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -14.75F, -12.0F, -0.4399F, 0.0559F, 0.0608F));

		PartDefinition structure_r2 = CoolingTentacleV2.addOrReplaceChild("structure_r2", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -13.75F, -8.5F, -0.2654F, 0.0122F, 0.0608F));

		PartDefinition structure_r3 = CoolingTentacleV2.addOrReplaceChild("structure_r3", CubeListBuilder.create().texOffs(40, 5).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -13.0F, -5.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition structure_r4 = CoolingTentacleV2.addOrReplaceChild("structure_r4", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.0F, -12.0F, 0.0436F, -0.1309F, 0.0F));

		PartDefinition structure_r5 = CoolingTentacleV2.addOrReplaceChild("structure_r5", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, -8.0F, 0.5672F, -0.1309F, 0.0F));

		PartDefinition structure_r6 = CoolingTentacleV2.addOrReplaceChild("structure_r6", CubeListBuilder.create().texOffs(40, 5).addBox(-1.0F, -2.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.0F, -5.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition structure_r7 = CoolingTentacleV2.addOrReplaceChild("structure_r7", CubeListBuilder.create().texOffs(40, 5).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -13.5F, 12.5F, 0.1345F, -0.0995F, 0.0608F));

		PartDefinition structure_r8 = CoolingTentacleV2.addOrReplaceChild("structure_r8", CubeListBuilder.create().texOffs(40, 5).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -13.5F, 8.5F, -0.0401F, -0.0122F, 0.0608F));

		PartDefinition structure_r9 = CoolingTentacleV2.addOrReplaceChild("structure_r9", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -13.0F, 5.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition structure_r10 = CoolingTentacleV2.addOrReplaceChild("structure_r10", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.75F, 0.5F, 12.75F, -0.2182F, -0.1309F, 0.0436F));

		PartDefinition structure_r11 = CoolingTentacleV2.addOrReplaceChild("structure_r11", CubeListBuilder.create().texOffs(40, 10).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.75F, 9.25F, 0.1309F, 0.1309F, 0.0F));

		PartDefinition structure_r12 = CoolingTentacleV2.addOrReplaceChild("structure_r12", CubeListBuilder.create().texOffs(40, 5).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 5.0F, -0.2618F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		CoolingTentacleV2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}