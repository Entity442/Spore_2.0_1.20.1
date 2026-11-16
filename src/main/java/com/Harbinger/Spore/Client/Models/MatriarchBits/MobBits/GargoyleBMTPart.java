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

public class GargoyleBMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart TopArmBase2;
	private final ModelPart TumorCluster5;
	private final ModelPart BottomArmBase2;
	private final ModelPart LeftArm;
	private final ModelPart TopArmBase;
	private final ModelPart BottomArmBase;
	private final ModelPart TumorCluster6;
	private final ModelPart MadcapBottomTumors;

	public GargoyleBMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.TopArmBase2 = this.RightArm.getChild("TopArmBase2");
		this.TumorCluster5 = this.TopArmBase2.getChild("TumorCluster5");
		this.BottomArmBase2 = this.RightArm.getChild("BottomArmBase2");
		this.LeftArm = this.segment.getChild("LeftArm");
		this.TopArmBase = this.LeftArm.getChild("TopArmBase");
		this.BottomArmBase = this.LeftArm.getChild("BottomArmBase");
		this.TumorCluster6 = this.BottomArmBase.getChild("TumorCluster6");
		this.MadcapBottomTumors = this.segment.getChild("MadcapBottomTumors");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.5F, -2.75F, -0.5F, 0.5742F, -0.2213F, 0.458F));

		PartDefinition TopArmBase2 = RightArm.addOrReplaceChild("TopArmBase2", CubeListBuilder.create(), PartPose.offset(-8.6092F, 11.2197F, 4.0F));

		PartDefinition Foliage_r1 = TopArmBase2.addOrReplaceChild("Foliage_r1", CubeListBuilder.create().texOffs(-7, 101).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -1.0F, -3.0F, -0.1948F, 0.3292F, 0.3908F));

		PartDefinition Foliage_r2 = TopArmBase2.addOrReplaceChild("Foliage_r2", CubeListBuilder.create().texOffs(-7, 107).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -7.0F, -6.0F, 0.2427F, 0.0992F, -0.3806F));

		PartDefinition Armor_r1 = TopArmBase2.addOrReplaceChild("Armor_r1", CubeListBuilder.create().texOffs(73, 1).addBox(-1.0F, -3.75F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(34, 50).addBox(-1.0F, -3.75F, -3.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -9.0F, -3.0F, 0.0869F, -0.0076F, -0.0876F));

		PartDefinition TumorCluster5 = TopArmBase2.addOrReplaceChild("TumorCluster5", CubeListBuilder.create().texOffs(35, 68).addBox(-1.061F, -2.1221F, -1.3505F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(6.061F, -7.8779F, -3.1495F));

		PartDefinition Tumor_r1 = TumorCluster5.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(37, 70).addBox(-3.0F, -2.0F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.939F, 0.8779F, 2.1495F, 0.0F, -0.5236F, -0.6109F));

		PartDefinition BottomArmBase2 = RightArm.addOrReplaceChild("BottomArmBase2", CubeListBuilder.create(), PartPose.offset(-8.6092F, 11.2197F, 4.0F));

		PartDefinition claw3_r1 = BottomArmBase2.addOrReplaceChild("claw3_r1", CubeListBuilder.create().texOffs(22, 93).addBox(-1.7F, -4.0F, 1.5F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(22, 93).addBox(-1.7F, -4.0F, 3.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(22, 93).addBox(-1.7F, -4.0F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, 5.0F, -5.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition BottomArm_r1 = BottomArmBase2.addOrReplaceChild("BottomArm_r1", CubeListBuilder.create().texOffs(40, 0).addBox(-1.7F, -4.0F, -4.0F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -1.0F, -2.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition LeftArm = segment.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.5F, -2.75F, -0.5F, 0.582F, 0.1975F, -0.2898F));

		PartDefinition TopArmBase = LeftArm.addOrReplaceChild("TopArmBase", CubeListBuilder.create(), PartPose.offset(-5.0F, 11.0F, 4.0F));

		PartDefinition Foliage_r3 = TopArmBase.addOrReplaceChild("Foliage_r3", CubeListBuilder.create().texOffs(-6, 107).addBox(-5.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7211F, -9.9986F, -4.0F, 2.7477F, 0.7821F, 2.7358F));

		PartDefinition Foliage_r4 = TopArmBase.addOrReplaceChild("Foliage_r4", CubeListBuilder.create().texOffs(-6, 113).addBox(-5.0F, 0.0F, -2.0F, 6.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7211F, -7.9986F, 0.0F, 2.6259F, -1.1793F, -2.7677F));

		PartDefinition Armor_r2 = TopArmBase.addOrReplaceChild("Armor_r2", CubeListBuilder.create().texOffs(74, 9).addBox(-1.0F, -3.75F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F))
		.texOffs(18, 50).addBox(-1.0F, -3.75F, -3.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -9.0F, -3.0F, 0.0869F, -0.0076F, -0.0876F));

		PartDefinition BottomArmBase = LeftArm.addOrReplaceChild("BottomArmBase", CubeListBuilder.create(), PartPose.offset(-5.0F, 11.0F, 4.0F));

		PartDefinition Foliage_r5 = BottomArmBase.addOrReplaceChild("Foliage_r5", CubeListBuilder.create().texOffs(-7, 107).addBox(-5.0F, 0.0F, -3.0F, 6.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.7211F, -2.9986F, -3.0F, 0.8173F, -0.9118F, -0.9529F));

		PartDefinition Claw_r1 = BottomArmBase.addOrReplaceChild("Claw_r1", CubeListBuilder.create().texOffs(22, 93).addBox(-3.2834F, -3.091F, 1.5F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(22, 93).addBox(-3.2834F, -3.091F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 4.0F, -2.0F, 3.1416F, 0.0F, 3.0543F));

		PartDefinition Claw_r2 = BottomArmBase.addOrReplaceChild("Claw_r2", CubeListBuilder.create().texOffs(22, 93).addBox(-3.2834F, -3.091F, 0.0F, 5.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 4.0F, -5.0F, 3.1416F, 0.0F, 3.0543F));

		PartDefinition BottomArm_r2 = BottomArmBase.addOrReplaceChild("BottomArm_r2", CubeListBuilder.create().texOffs(32, 39).addBox(-1.7F, -4.0F, -4.0F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -1.0F, -2.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition TumorCluster6 = BottomArmBase.addOrReplaceChild("TumorCluster6", CubeListBuilder.create(), PartPose.offset(7.6744F, -1.5953F, -1.6459F));

		PartDefinition Tumor_r2 = TumorCluster6.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(37, 69).addBox(-1.0F, -3.0F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0466F, -0.4033F, 0.6459F, -0.5533F, 0.2768F, -1.0254F));

		PartDefinition Tumor_r3 = TumorCluster6.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(37, 69).addBox(-1.0F, -3.0F, -2.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0466F, 1.5967F, 2.6459F, 0.8603F, 0.09F, 2.5534F));

		PartDefinition Tumor_r4 = TumorCluster6.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(35, 68).addBox(-2.0F, -3.0F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9534F, -0.4033F, 0.6459F, 1.7455F, -0.043F, -1.5784F));

		PartDefinition MadcapBottomTumors = segment.addOrReplaceChild("MadcapBottomTumors", CubeListBuilder.create(), PartPose.offset(-0.5388F, -1.0271F, -5.246F));

		PartDefinition cube_r1 = MadcapBottomTumors.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(236, 2).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.146F, -2.3332F, 3.3768F, 2.9691F, 0.6202F, -1.8419F));

		PartDefinition cube_r2 = MadcapBottomTumors.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(238, 3).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7065F, -1.4215F, -3.4989F, 2.8832F, 0.098F, -1.2593F));

		PartDefinition cube_r3 = MadcapBottomTumors.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(236, 2).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.546F, 0.8668F, -1.7233F, -2.9042F, -0.1172F, -1.6749F));

		PartDefinition cube_r4 = MadcapBottomTumors.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(236, 2).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.746F, 1.9668F, 0.4767F, -3.1076F, 0.3546F, -2.4762F));

		PartDefinition cube_r5 = MadcapBottomTumors.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(236, 2).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.154F, 3.1668F, -0.1232F, -2.668F, -0.232F, -2.942F));

		PartDefinition cube_r6 = MadcapBottomTumors.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(232, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4388F, -1.1229F, 0.746F, -1.8482F, -1.3564F, 2.1034F));

		PartDefinition cube_r7 = MadcapBottomTumors.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(232, 0).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8612F, -1.1229F, 0.746F, -0.3938F, -1.1747F, 0.0861F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm, Mth.cos(ageInTicks/5)/6);
		animateTentacleX(LeftArm,Mth.sin(ageInTicks/7)/4);
		animateTumor(TumorCluster5,Mth.sin(ageInTicks/5)/10);
		animateTumor(TumorCluster6,Mth.cos(ageInTicks/6)/11);
		animateTumor(MadcapBottomTumors,Mth.sin(ageInTicks/5)/6);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}