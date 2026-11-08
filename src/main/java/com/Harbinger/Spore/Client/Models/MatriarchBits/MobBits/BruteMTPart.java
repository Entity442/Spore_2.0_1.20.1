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

public class BruteMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Arms;
	private final ModelPart LeftArm;
	private final ModelPart LeftArmSeg2;
	private final ModelPart LeftArmFungus;
	private final ModelPart LeftFist;
	private final ModelPart Fist;
	private final ModelPart RightArm;
	private final ModelPart RightArmSeg3;
	private final ModelPart RightFist;
	private final ModelPart Fist2;
	private final ModelPart FistFungus;
	private final ModelPart MiddleChestFungus;
	private final ModelPart crown2;
	private final ModelPart crown3;

	public BruteMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Arms = this.segment.getChild("Arms");
		this.LeftArm = this.Arms.getChild("LeftArm");
		this.LeftArmSeg2 = this.LeftArm.getChild("LeftArmSeg2");
		this.LeftArmFungus = this.LeftArmSeg2.getChild("LeftArmFungus");
		this.LeftFist = this.LeftArmSeg2.getChild("LeftFist");
		this.Fist = this.LeftFist.getChild("Fist");
		this.RightArm = this.Arms.getChild("RightArm");
		this.RightArmSeg3 = this.RightArm.getChild("RightArmSeg3");
		this.RightFist = this.RightArmSeg3.getChild("RightFist");
		this.Fist2 = this.RightFist.getChild("Fist2");
		this.FistFungus = this.Fist2.getChild("FistFungus");
		this.MiddleChestFungus = this.RightArm.getChild("MiddleChestFungus");
		this.crown2 = this.Arms.getChild("crown2");
		this.crown3 = this.Arms.getChild("crown3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Arms = segment.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, -3.0F));

		PartDefinition RightShoulder_r1 = Arms.addOrReplaceChild("RightShoulder_r1", CubeListBuilder.create().texOffs(0, 112).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 112).addBox(5.0F, -2.0F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -1.9452F, 1.8213F, -0.3054F, 0.0F, 0.0F));

		PartDefinition LeftArm = Arms.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(48, 80).addBox(-2.0F, -3.5F, -2.5F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.625F, 1.6495F, 1.0F, 1.2138F, 0.1669F, 0.1235F));

		PartDefinition LeftArmSeg2 = LeftArm.addOrReplaceChild("LeftArmSeg2", CubeListBuilder.create().texOffs(92, 0).addBox(-2.0F, -1.5F, -2.0F, 6.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4253F, 0.0093F, 0.0F, 0.0F, 0.0F, -0.7418F));

		PartDefinition LeftArmFungus = LeftArmSeg2.addOrReplaceChild("LeftArmFungus", CubeListBuilder.create(), PartPose.offset(1.8904F, 0.502F, 0.6525F));

		PartDefinition Fungus_r1 = LeftArmFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, 1.0F, -7.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, 2.7892F, 3.1475F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r2 = LeftArmFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 7).addBox(-3.5F, 1.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5593F, -0.2108F, 0.8975F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition LeftFist = LeftArmSeg2.addOrReplaceChild("LeftFist", CubeListBuilder.create(), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition Fist = LeftFist.addOrReplaceChild("Fist", CubeListBuilder.create().texOffs(0, 84).addBox(-3.0F, -2.0F, -3.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4881F, -1.3918F, 0.5F, 0.0F, 0.0F, 0.2182F));

		PartDefinition RightArm = Arms.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(48, 80).mirror().addBox(-6.0F, -3.5F, -2.5F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.625F, 1.6495F, 1.0F, 1.4843F, -0.2924F, -0.0944F));

		PartDefinition RightArmSeg3 = RightArm.addOrReplaceChild("RightArmSeg3", CubeListBuilder.create().texOffs(92, 0).addBox(-4.0F, -1.5F, -2.0F, 6.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4253F, 0.0093F, 0.0F, 0.0F, 0.0F, 0.7418F));

		PartDefinition RightFist = RightArmSeg3.addOrReplaceChild("RightFist", CubeListBuilder.create(), PartPose.offset(0.0F, 9.0F, 0.0F));

		PartDefinition Fist2 = RightFist.addOrReplaceChild("Fist2", CubeListBuilder.create().texOffs(0, 84).addBox(-4.0F, -2.0F, -3.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4881F, -1.3918F, 0.5F, 0.0F, 0.0F, -0.2182F));

		PartDefinition FistFungus = Fist2.addOrReplaceChild("FistFungus", CubeListBuilder.create(), PartPose.offset(-1.0F, 10.0F, 0.0F));

		PartDefinition Fungus_r3 = FistFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 0).addBox(-1.5F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0384F, -10.817F, 2.05F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r4 = FistFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 7).addBox(-8.5F, 1.0F, -7.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0384F, -8.317F, 6.05F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition MiddleChestFungus = RightArm.addOrReplaceChild("MiddleChestFungus", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4343F, -1.4887F, 3.6525F, 0.0F, 0.0F, 1.6144F));

		PartDefinition Fungus_r5 = MiddleChestFungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.5F, 0.0F, -8.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3702F, 2.2607F, -2.0283F, 0.038F, 0.7157F, -0.187F));

		PartDefinition Fungus_r6 = MiddleChestFungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 7).addBox(-0.5F, 0.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4407F, 1.7892F, -3.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition crown2 = Arms.addOrReplaceChild("crown2", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.7521F, -3.1863F, 3.6527F, -0.2906F, -0.0993F, -0.2383F));

		PartDefinition Petal4_r1 = crown2.addOrReplaceChild("Petal4_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-5.0F, -1.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8861F, -0.5245F, 0.0399F, 0.1745F, 0.0F, -0.4363F));

		PartDefinition Petal3_r1 = crown2.addOrReplaceChild("Petal3_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-1.0F, -2.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6315F, 1.4073F, 0.0399F, 0.263F, 0.1603F, 0.1693F));

		PartDefinition Petal2_r1 = crown2.addOrReplaceChild("Petal2_r1", CubeListBuilder.create().texOffs(-7, 14).addBox(-3.0F, 0.0F, -4.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1139F, -0.5245F, -3.9601F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Petal1_r1 = crown2.addOrReplaceChild("Petal1_r1", CubeListBuilder.create().texOffs(-7, 7).addBox(-3.5F, 0.0F, -1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2969F, 0.3356F, 0.5792F, 0.4726F, -0.2047F, -0.0163F));

		PartDefinition crown3 = Arms.addOrReplaceChild("crown3", CubeListBuilder.create(), PartPose.offsetAndRotation(5.5201F, -3.6171F, 0.92F, 0.2589F, -0.2264F, 0.2434F));

		PartDefinition Petal5_r1 = crown3.addOrReplaceChild("Petal5_r1", CubeListBuilder.create().texOffs(-7, 0).addBox(-2.0F, -1.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8861F, -0.5245F, -0.0399F, -0.1745F, 0.0F, 0.4363F));

		PartDefinition Petal4_r2 = crown3.addOrReplaceChild("Petal4_r2", CubeListBuilder.create().texOffs(-7, 14).addBox(-6.0F, -2.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6315F, 1.4073F, -0.0399F, -0.263F, 0.1603F, -0.1693F));

		PartDefinition Petal3_r2 = crown3.addOrReplaceChild("Petal3_r2", CubeListBuilder.create().texOffs(-7, 7).addBox(-4.0F, 0.0F, -3.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1139F, -0.5245F, 3.9601F, 0.4363F, 0.0F, 0.0F));

		PartDefinition Petal2_r2 = crown3.addOrReplaceChild("Petal2_r2", CubeListBuilder.create().texOffs(-7, 0).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2969F, 0.3356F, -0.5792F, -0.4726F, -0.2047F, 0.1036F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleZ(RightArm,Mth.cos(ageInTicks/5)/6);
		animateTentacleZ(LeftArm,Mth.sin(ageInTicks/6)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}