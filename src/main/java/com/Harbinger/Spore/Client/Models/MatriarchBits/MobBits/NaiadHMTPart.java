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

public class NaiadHMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Arms;
	private final ModelPart RightArm;
	private final ModelPart RightArmTop;
	private final ModelPart Coral;
	private final ModelPart FishingRod;
	private final ModelPart bone2;
	private final ModelPart bone;
	private final ModelPart RightArmBottom;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmTop;
	private final ModelPart Shell;
	private final ModelPart LeftArmBottom;
	private final ModelPart Bloom;

	public NaiadHMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Arms = this.segment.getChild("Arms");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightArmTop = this.RightArm.getChild("RightArmTop");
		this.Coral = this.RightArmTop.getChild("Coral");
		this.FishingRod = this.RightArmTop.getChild("FishingRod");
		this.bone2 = this.FishingRod.getChild("bone2");
		this.bone = this.FishingRod.getChild("bone");
		this.RightArmBottom = this.RightArm.getChild("RightArmBottom");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmTop = this.LeftArm.getChild("LeftArmTop");
		this.Shell = this.LeftArmTop.getChild("Shell");
		this.LeftArmBottom = this.LeftArm.getChild("LeftArmBottom");
		this.Bloom = this.segment.getChild("Bloom");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Arms = segment.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, -1.1781F, 0.0F, 0.0F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6F, 0.1F, 0.1F, -1.789F, 0.2443F, -0.1896F));

		PartDefinition RightArmTop = RightArm.addOrReplaceChild("RightArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition RightArmTop_r1 = RightArmTop.addOrReplaceChild("RightArmTop_r1", CubeListBuilder.create().texOffs(80, 43).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 0.9F, -0.2F, 0.0F, 0.0F, 0.0873F));

		PartDefinition Coral = RightArmTop.addOrReplaceChild("Coral", CubeListBuilder.create(), PartPose.offset(4.6F, 26.9F, 4.1F));

		PartDefinition CoralFan4_r1 = Coral.addOrReplaceChild("CoralFan4_r1", CubeListBuilder.create().texOffs(98, 37).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2922F, -24.7264F, -5.3399F, -2.4607F, 0.2629F, 1.7669F));

		PartDefinition CoralFan3_r1 = Coral.addOrReplaceChild("CoralFan3_r1", CubeListBuilder.create().texOffs(98, 32).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4982F, -27.2F, -5.41F, -2.4551F, -0.2871F, 1.3313F));

		PartDefinition CoralFan2_r1 = Coral.addOrReplaceChild("CoralFan2_r1", CubeListBuilder.create().texOffs(66, 43).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0982F, -25.5F, -6.81F, 0.0F, -1.9897F, 0.0F));

		PartDefinition CoralFan1_r1 = Coral.addOrReplaceChild("CoralFan1_r1", CubeListBuilder.create().texOffs(98, 72).addBox(-2.0F, -2.5F, 0.0F, 5.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7982F, -25.5F, -4.11F, 0.0F, 0.2793F, 0.0F));

		PartDefinition FishingRod = RightArmTop.addOrReplaceChild("FishingRod", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.2F, 6.1F, 0.0F, 1.2217F, 0.0F, 0.0F));

		PartDefinition bone2 = FishingRod.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-1.6768F, -0.0002F, 1.0515F));

		PartDefinition WaistTumor11_r1 = bone2.addOrReplaceChild("WaistTumor11_r1", CubeListBuilder.create().texOffs(50, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.9F, 0.0F, 0.2F, -2.1566F, 1.0712F, 0.8282F));

		PartDefinition WaistTumor11_r2 = bone2.addOrReplaceChild("WaistTumor11_r2", CubeListBuilder.create().texOffs(50, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.7886F, 1.1065F, -0.8371F));

		PartDefinition bone = FishingRod.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.1F, 0.3684F, -0.1879F, 0.0F, 0.1396F, 0.0F));

		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(2, 107).addBox(1.0F, -2.0F, -3.0F, 0.0F, 12.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, -5.6F, -10.9F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 113).addBox(-2.0F, -4.0F, -1.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 1.4F, -5.2F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 109).addBox(-1.0F, -3.0F, -15.0F, 2.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -1.1F, -0.4363F, 0.0F, 0.0F));

		PartDefinition RightArmBottom = RightArm.addOrReplaceChild("RightArmBottom", CubeListBuilder.create(), PartPose.offset(-1.8F, 4.9F, 0.2F));

		PartDefinition RightArmFin_r1 = RightArmBottom.addOrReplaceChild("RightArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-1.6298F, -2.824F, -0.1099F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -2.0F, 1.1F, 0.32F, -1.2426F, -0.2154F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.6F, 0.1F, 0.1F, -1.8762F, -0.2443F, -0.1745F));

		PartDefinition LeftArmTop = LeftArm.addOrReplaceChild("LeftArmTop", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftArmTop_r1 = LeftArmTop.addOrReplaceChild("LeftArmTop_r1", CubeListBuilder.create().texOffs(80, 64).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 0.9F, -0.2F, 0.0F, 0.0F, -0.0873F));

		PartDefinition Shell = LeftArmTop.addOrReplaceChild("Shell", CubeListBuilder.create().texOffs(44, 48).addBox(-3.2F, -3.0F, -5.0F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F))
		.texOffs(52, 73).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F))
		.texOffs(77, 9).addBox(-4.8F, -3.0F, -5.0F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.7F, -0.1F, -1.7F, 2.9979F, -0.0445F, -2.5475F));

		PartDefinition LeftArmBottom = LeftArm.addOrReplaceChild("LeftArmBottom", CubeListBuilder.create(), PartPose.offset(1.8F, 4.9F, 0.2F));

		PartDefinition LeftArmFin_r1 = LeftArmBottom.addOrReplaceChild("LeftArmFin_r1", CubeListBuilder.create().texOffs(92, 62).addBox(-0.2536F, -2.8222F, -0.153F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 2.6F, -0.5F, 0.0548F, 1.188F, -0.0382F));

		PartDefinition LeftArmBottom_r1 = LeftArmBottom.addOrReplaceChild("LeftArmBottom_r1", CubeListBuilder.create().texOffs(16, 80).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.3F, 1.8F, -0.4F, 0.0F, 0.0F, 0.0436F));

		PartDefinition Bloom = segment.addOrReplaceChild("Bloom", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.176F, 1.5001F, 5.5263F, -1.7671F, 0.0149F, -0.6795F));

		PartDefinition Wpetal_r1 = Bloom.addOrReplaceChild("Wpetal_r1", CubeListBuilder.create().texOffs(32, 112).addBox(1.1499F, -0.8001F, 0.3417F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2985F, 2.8538F, -10.0368F, 0.0F, 0.0F, -0.3927F));

		PartDefinition Npetal_r1 = Bloom.addOrReplaceChild("Npetal_r1", CubeListBuilder.create().texOffs(32, 112).addBox(-6.8501F, -0.8001F, -7.6583F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2985F, -0.3462F, -1.0368F, 3.1416F, 0.0F, -2.7053F));

		PartDefinition Npetal_r2 = Bloom.addOrReplaceChild("Npetal_r2", CubeListBuilder.create().texOffs(32, 112).addBox(-6.8501F, -0.8001F, -7.6583F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7015F, -0.3462F, 4.9632F, 1.5708F, -1.1781F, -1.5708F));

		PartDefinition Npetal_r3 = Bloom.addOrReplaceChild("Npetal_r3", CubeListBuilder.create().texOffs(32, 112).addBox(-6.8501F, -0.8001F, -7.6583F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2985F, -0.3462F, -9.0368F, -1.5708F, 1.2217F, -1.5708F));

		PartDefinition Plane1_r1 = Bloom.addOrReplaceChild("Plane1_r1", CubeListBuilder.create().texOffs(100, 64).addBox(-0.8501F, -13.8001F, 5.3417F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7515F, 2.6538F, -10.3368F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Plane2_r1 = Bloom.addOrReplaceChild("Plane2_r1", CubeListBuilder.create().texOffs(100, 64).addBox(-11.8501F, -13.8001F, -7.6583F, 0.0F, 12.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7515F, 2.6538F, -10.3368F, 0.0F, 0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		animateTentacleX(RightArm,val);
		animateTentacleX(LeftArm,-val);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}