package com.Harbinger.Spore.Client.Models.MatriarchBits.Others;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class CradleTendrilEndModel<T extends LivingEntity> extends EntityModel<T> {
	private final ModelPart cradleendtendril;

	public CradleTendrilEndModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.cradleendtendril = root.getChild("cradleendtendril");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition cradleendtendril = partdefinition.addOrReplaceChild("cradleendtendril", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 14).addBox(0.0F, -5.5F, -2.0F, 0.0F, 4.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(20, 14).addBox(0.0F, -3.5F, -12.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r1 = cradleendtendril.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, -5.0F, -8.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 1.5F, -3.5F, 0.0F, 0.384F, 0.0F));

		PartDefinition cube_r2 = cradleendtendril.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, -5.0F, -8.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, 1.5F, -3.8F, 0.0F, -0.3665F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		cradleendtendril.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}