// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Client.Models.TentacledModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.builders.*;

public class LaceratorMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart rightarm;
	private final ModelPart rightarmseg2;
	private final ModelPart saw;

	public LaceratorMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.rightarm = this.segment.getChild("rightarm");
		this.rightarmseg2 = this.rightarm.getChild("rightarmseg2");
		this.saw = this.rightarmseg2.getChild("saw");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition rightarm = segment.addOrReplaceChild("rightarm", CubeListBuilder.create().texOffs(16, 53).addBox(-4.0F, -1.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, 0.5F, -2.0F, 0.0401F, 1.2604F, 1.5227F));

		PartDefinition ShoulderPad_r1 = rightarm.addOrReplaceChild("ShoulderPad_r1", CubeListBuilder.create().texOffs(41, 46).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.5F, 0.0F, 0.0F, 0.1309F, 0.0F));

		PartDefinition rightarmseg2 = rightarm.addOrReplaceChild("rightarmseg2", CubeListBuilder.create().texOffs(57, 42).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 53).addBox(-2.5F, 4.0F, -2.0F, 2.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 5.0F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition SawAttachment_r1 = rightarmseg2.addOrReplaceChild("SawAttachment_r1", CubeListBuilder.create().texOffs(0, 56).mirror().addBox(-1.0F, -2.0F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition saw = rightarmseg2.addOrReplaceChild("saw", CubeListBuilder.create().texOffs(31, 27).addBox(-0.5F, -4.0F, -4.0F, 1.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(41, 20).addBox(-0.5F, -5.5F, -4.5F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.5F))
		.texOffs(0, 63).addBox(-0.5F, -4.5F, -5.5F, 1.0F, 9.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offset(-1.5F, 9.0F, 0.0F));

		PartDefinition BackTeeth_r1 = saw.addOrReplaceChild("BackTeeth_r1", CubeListBuilder.create().texOffs(0, 63).addBox(-0.5F, -4.5F, -1.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0F, 0.0F, 4.5F, 3.1416F, 0.0F, 0.0F));

		PartDefinition BottomTeeth_r1 = saw.addOrReplaceChild("BottomTeeth_r1", CubeListBuilder.create().texOffs(41, 20).addBox(-0.5F, -1.0F, -4.5F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 3.1416F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(rightarm,Mth.cos(ageInTicks/5)/6);
		this.saw.xRot =  ageInTicks/6;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}