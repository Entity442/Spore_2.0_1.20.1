package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class InfHazmatTMTPart<T extends LivingEntity> extends EntityModel<T> {
	private final ModelPart segment;
	private final ModelPart Larm;
	private final ModelPart LarmEnd;
	private final ModelPart Tank;
	private final ModelPart Rarm;
	private final ModelPart RarmEnd;

	public InfHazmatTMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Larm = this.segment.getChild("Larm");
		this.LarmEnd = this.Larm.getChild("LarmEnd");
		this.Tank = this.Larm.getChild("Tank");
		this.Rarm = this.segment.getChild("Rarm");
		this.RarmEnd = this.Rarm.getChild("RarmEnd");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Larm = segment.addOrReplaceChild("Larm", CubeListBuilder.create().texOffs(60, 29).addBox(-0.5F, -1.3312F, -2.3806F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 33).addBox(-1.0F, -1.8312F, -2.8806F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -2.9211F, -0.5163F, 0.0F, 0.0F, -1.5708F));

		PartDefinition LarmEnd = Larm.addOrReplaceChild("LarmEnd", CubeListBuilder.create().texOffs(26, 0).addBox(-1.49F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(62, 24).addBox(-1.5F, 2.75F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F))
		.texOffs(0, 53).addBox(-2.0F, 0.5F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 3.6688F, -0.8806F));

		PartDefinition Tank = Larm.addOrReplaceChild("Tank", CubeListBuilder.create().texOffs(108, 1).addBox(-2.5F, -7.0F, -1.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(116, 20).addBox(-1.5F, -8.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 7.9211F, 0.5163F, 0.3605F, -0.1304F, 1.4828F));

		PartDefinition Rarm = segment.addOrReplaceChild("Rarm", CubeListBuilder.create().texOffs(0, 60).addBox(-2.5F, -1.25F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 48).addBox(-3.0F, -1.75F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 4.0789F, 1.4837F, 0.0F, 0.0F, -1.5708F));

		PartDefinition RarmEnd = Rarm.addOrReplaceChild("RarmEnd", CubeListBuilder.create().texOffs(58, 16).addBox(-1.49F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 7).addBox(-2.0F, 0.5F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 3.75F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}