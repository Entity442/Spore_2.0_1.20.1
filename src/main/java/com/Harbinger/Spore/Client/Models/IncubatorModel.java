package com.Harbinger.Spore.Client.Models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.Harbinger.Spore.Client.Special.BlockEntityModel;
import com.Harbinger.Spore.SBlockEntities.IncubatorBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class IncubatorModel<T extends IncubatorBlockEntity> extends BlockEntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart evilwomb;
	private final ModelPart base;
	private final ModelPart powerboxnexhausts;
	private final ModelPart basestructure;
	private final ModelPart hinges;
	private final ModelPart fluidstuff;

	public IncubatorModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.evilwomb = root.getChild("evilwomb");
		this.base = this.evilwomb.getChild("base");
		this.powerboxnexhausts = this.base.getChild("powerboxnexhausts");
		this.basestructure = this.base.getChild("basestructure");
		this.hinges = this.base.getChild("hinges");
		this.fluidstuff = this.base.getChild("fluidstuff");
	}

	@Override
	public void setupAnim(T entity, float ageInTicks) {

	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition evilwomb = partdefinition.addOrReplaceChild("evilwomb", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition base = evilwomb.addOrReplaceChild("base", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition powerboxnexhausts = base.addOrReplaceChild("powerboxnexhausts", CubeListBuilder.create().texOffs(52, 18).addBox(-1.0F, -12.0F, -7.0F, 5.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(56, 55).addBox(-2.0F, -11.0F, -6.0F, 2.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -2.0F, 7.0F));

		PartDefinition cube_r1 = powerboxnexhausts.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(64, 4).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -11.0F, -5.1F, 0.0F, -0.8727F, 0.0F));

		PartDefinition cube_r2 = powerboxnexhausts.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(32, 59).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -11.0F, -1.925F, 0.0F, -0.8727F, 0.0F));

		PartDefinition basestructure = base.addOrReplaceChild("basestructure", CubeListBuilder.create().texOffs(0, 43).addBox(-6.6F, -11.6F, -1.6F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-9.0F, 0.0F, -1.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(64, 0).addBox(6.0F, 1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(64, 0).addBox(6.0F, 1.0F, 11.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(64, 0).addBox(-10.0F, 1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(64, 0).addBox(-10.0F, 1.0F, 11.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(56, 38).addBox(-8.0F, -9.0F, -1.0F, 2.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -2.0F, -7.0F));

		PartDefinition hinges = base.addOrReplaceChild("hinges", CubeListBuilder.create().texOffs(44, 59).addBox(1.0F, -8.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(44, 63).addBox(1.0F, -8.0F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(16, 59).addBox(-1.0F, -8.0F, -5.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(24, 59).addBox(-1.0F, -8.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -6.0F, -2.0F));

		PartDefinition fluidstuff = base.addOrReplaceChild("fluidstuff", CubeListBuilder.create().texOffs(52, 38).addBox(-1.0F, -4.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(68, 8).addBox(-1.5F, -5.8F, -0.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(68, 11).addBox(-1.5F, -0.8F, -0.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(16, 69).addBox(-8.5F, -5.8F, -0.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(52, 67).addBox(-8.0F, -4.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 69).addBox(-8.5F, -0.8F, -0.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 59).addBox(-6.5F, -11.0F, -1.5F, 5.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(6.3F, -2.0F, 6.0F));

		PartDefinition cube_r3 = fluidstuff.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 67).addBox(-1.0F, -7.0F, 0.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(64, 8).addBox(6.0F, -7.0F, 0.0F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -4.0F, 0.0F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r4 = fluidstuff.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(32, 68).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(68, 14).addBox(6.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -9.5F, 0.6F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r5 = fluidstuff.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(36, 71).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 71).addBox(6.0F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -10.4F, 0.5F, 1.2566F, 0.0F, 0.0F));

		PartDefinition cube_r6 = fluidstuff.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(40, 67).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(32, 64).addBox(6.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -11.6F, -0.6F, 2.1118F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}


	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		evilwomb.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}