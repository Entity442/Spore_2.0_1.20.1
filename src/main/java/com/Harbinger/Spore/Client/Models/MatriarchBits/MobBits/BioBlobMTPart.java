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


public class BioBlobMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart BileHead;
	private final ModelPart Jaw2;
	private final ModelPart BileGrowth;
	private final ModelPart AcidHead;
	private final ModelPart Jaw3;
	private final ModelPart AcidGrowth;
	private final ModelPart LargeFrontLeg;
	private final ModelPart LargeMiddleLeg;
	private final ModelPart ArmCalciumGrowths;

	public BioBlobMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.BileHead = this.segment.getChild("BileHead");
		this.Jaw2 = this.BileHead.getChild("Jaw2");
		this.BileGrowth = this.Jaw2.getChild("BileGrowth");
		this.AcidHead = this.segment.getChild("AcidHead");
		this.Jaw3 = this.AcidHead.getChild("Jaw3");
		this.AcidGrowth = this.Jaw3.getChild("AcidGrowth");
		this.LargeFrontLeg = this.segment.getChild("LargeFrontLeg");
		this.LargeMiddleLeg = this.segment.getChild("LargeMiddleLeg");
		this.ArmCalciumGrowths = this.segment.getChild("ArmCalciumGrowths");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition BileHead = segment.addOrReplaceChild("BileHead", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 1.8F, 2.6F, 1.7017F, 0.0F, 1.8326F));

		PartDefinition BileHead_r1 = BileHead.addOrReplaceChild("BileHead_r1", CubeListBuilder.create().texOffs(78, 91).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 26.2F, -3.9F, 0.0F, 0.0F, -0.0349F));

		PartDefinition Jaw2 = BileHead.addOrReplaceChild("Jaw2", CubeListBuilder.create(), PartPose.offset(-1.0F, 1.2F, 1.1F));

		PartDefinition BileJaw_r1 = Jaw2.addOrReplaceChild("BileJaw_r1", CubeListBuilder.create().texOffs(111, 88).addBox(-4.0F, 0.2F, -8.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.2F, -1.1F, 0.3127F, -0.0291F, 0.1096F));

		PartDefinition BileGrowth = Jaw2.addOrReplaceChild("BileGrowth", CubeListBuilder.create(), PartPose.offset(-1.3F, 4.2F, -6.4F));

		PartDefinition BileGrowth_r1 = BileGrowth.addOrReplaceChild("BileGrowth_r1", CubeListBuilder.create().texOffs(133, 72).addBox(-1.0F, -2.0F, -1.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2793F, 0.0F, 0.0F));

		PartDefinition AcidHead = segment.addOrReplaceChild("AcidHead", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6F, 3.3F, 3.9F, 1.3452F, 0.2555F, -1.1488F));

		PartDefinition Head_r1 = AcidHead.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(0, 97).addBox(-4.0F, -32.0F, -4.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 26.2F, -3.9F, -0.0244F, -0.6104F, 0.0426F));

		PartDefinition Jaw3 = AcidHead.addOrReplaceChild("Jaw3", CubeListBuilder.create().texOffs(100, 55).addBox(-4.0F, 0.2F, -8.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, -0.6109F, 0.0F));

		PartDefinition AcidGrowth = Jaw3.addOrReplaceChild("AcidGrowth", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1F, 2.65F, -5.6F, -0.2618F, 0.0F, 0.0F));

		PartDefinition BileGrowth_r2 = AcidGrowth.addOrReplaceChild("BileGrowth_r2", CubeListBuilder.create().texOffs(177, 69).addBox(-1.0F, -2.0F, -1.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 1.0F, -0.5F, 0.2793F, 0.0F, 0.0F));

		PartDefinition LargeFrontLeg = segment.addOrReplaceChild("LargeFrontLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(2.1F, -1.0F, -0.9F, -0.7225F, 0.7015F, -0.9083F));

		PartDefinition FleshLeg_r1 = LargeFrontLeg.addOrReplaceChild("FleshLeg_r1", CubeListBuilder.create().texOffs(162, 57).addBox(-1.0F, -8.0F, -1.0F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, 16.0F, -6.0F, -0.1692F, 0.3068F, -0.5149F));

		PartDefinition FleshLeg_r2 = LargeFrontLeg.addOrReplaceChild("FleshLeg_r2", CubeListBuilder.create().texOffs(145, 131).addBox(-1.0F, -13.0F, -1.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4F, 11.4F, -5.4F, -0.1859F, 0.6038F, -0.3198F));

		PartDefinition FleshLeg_r3 = LargeFrontLeg.addOrReplaceChild("FleshLeg_r3", CubeListBuilder.create().texOffs(78, 106).addBox(-1.0F, -5.0F, -1.0F, 11.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.6F, -1.9F, 0.0692F, 0.2527F, 0.2706F));

		PartDefinition LargeMiddleLeg = segment.addOrReplaceChild("LargeMiddleLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2F, 1.0F, -3.3F, -1.7367F, 1.1554F, 1.2158F));

		PartDefinition FleshLeg_r4 = LargeMiddleLeg.addOrReplaceChild("FleshLeg_r4", CubeListBuilder.create().texOffs(162, 131).addBox(-1.0F, -8.0F, -1.0F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 14.0F, 9.0F, 0.2819F, -0.0678F, -0.6825F));

		PartDefinition FleshLeg_r5 = LargeMiddleLeg.addOrReplaceChild("FleshLeg_r5", CubeListBuilder.create().texOffs(147, 0).addBox(-1.0F, -13.0F, -1.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9F, 10.2F, 5.9F, 0.1499F, -0.7561F, -0.2167F));

		PartDefinition FleshLeg_r6 = LargeMiddleLeg.addOrReplaceChild("FleshLeg_r6", CubeListBuilder.create().texOffs(100, 77).addBox(-1.0F, -5.0F, -1.0F, 11.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 1.2F, -1.6F, -0.1216F, -0.6536F, 0.1983F));

		PartDefinition ArmCalciumGrowths = segment.addOrReplaceChild("ArmCalciumGrowths", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9F, -1.4F, 6.1F, 0.0F, 2.0944F, 0.0F));

		PartDefinition CalciumGrowth_r1 = ArmCalciumGrowths.addOrReplaceChild("CalciumGrowth_r1", CubeListBuilder.create().texOffs(59, 156).addBox(-4.0F, -5.0F, -1.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.952F, 1.2475F, -0.9266F));

		PartDefinition CalciumGrowth_r2 = ArmCalciumGrowths.addOrReplaceChild("CalciumGrowth_r2", CubeListBuilder.create().texOffs(34, 165).addBox(-3.0F, -5.0F, -1.0F, 5.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 5.7F, -0.3F, -0.5272F, 1.3559F, -0.4871F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleZ(LargeFrontLeg,Mth.cos(ageInTicks/4)/6);
		animateTentacleZ(LargeMiddleLeg,Mth.sin(ageInTicks/7)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}