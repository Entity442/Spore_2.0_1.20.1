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

public class NucleaMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart BackLegs;
	private final ModelPart BackLeft;
	private final ModelPart LeftLegFungus;
	private final ModelPart BackLeft2;
	private final ModelPart BackRight;
	private final ModelPart BackRight2;
	private final ModelPart RightLegFungus2;
	private final ModelPart BRLegTumor;
	private final ModelPart FrontLegs;
	private final ModelPart FrontLeft;
	private final ModelPart FrontLeft2;
	private final ModelPart LeftLegFungus2;
	private final ModelPart FootTumor;
	private final ModelPart FrontRight;
	private final ModelPart FRLegTumor;
	private final ModelPart RightLegFungus;
	private final ModelPart FrontRight2;

	public NucleaMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.BackLegs = this.segment.getChild("BackLegs");
		this.BackLeft = this.BackLegs.getChild("BackLeft");
		this.LeftLegFungus = this.BackLeft.getChild("LeftLegFungus");
		this.BackLeft2 = this.BackLeft.getChild("BackLeft2");
		this.BackRight = this.BackLegs.getChild("BackRight");
		this.BackRight2 = this.BackRight.getChild("BackRight2");
		this.RightLegFungus2 = this.BackRight2.getChild("RightLegFungus2");
		this.BRLegTumor = this.BackRight.getChild("BRLegTumor");
		this.FrontLegs = this.segment.getChild("FrontLegs");
		this.FrontLeft = this.FrontLegs.getChild("FrontLeft");
		this.FrontLeft2 = this.FrontLeft.getChild("FrontLeft2");
		this.LeftLegFungus2 = this.FrontLeft2.getChild("LeftLegFungus2");
		this.FootTumor = this.FrontLeft2.getChild("FootTumor");
		this.FrontRight = this.FrontLegs.getChild("FrontRight");
		this.FRLegTumor = this.FrontRight.getChild("FRLegTumor");
		this.RightLegFungus = this.FrontRight.getChild("RightLegFungus");
		this.FrontRight2 = this.FrontRight.getChild("FrontRight2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition BackLegs = segment.addOrReplaceChild("BackLegs", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.411F, 3.6148F, 1.3963F, 0.0F, 0.0F));

		PartDefinition BackLeft = BackLegs.addOrReplaceChild("BackLeft", CubeListBuilder.create().texOffs(56, 93).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7483F, 1.3912F, 0.5442F, 0.1981F, -0.2046F, -0.2284F));

		PartDefinition LeftLegFungus = BackLeft.addOrReplaceChild("LeftLegFungus", CubeListBuilder.create(), PartPose.offset(-0.811F, 5.3462F, 0.1083F));

		PartDefinition Fungus_r1 = LeftLegFungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 90).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = LeftLegFungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 90).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, -0.2664F, -0.4504F, 0.3859F));

		PartDefinition Fungus_r3 = LeftLegFungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 76).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.322F, 0.6324F, 0.3074F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = LeftLegFungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 83).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition BackLeft2 = BackLeft.addOrReplaceChild("BackLeft2", CubeListBuilder.create().texOffs(0, 98).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(88, 108).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.2053F, 11.4352F, 0.1876F, -0.3403F, 0.0514F, 0.2382F));

		PartDefinition BackRight = BackLegs.addOrReplaceChild("BackRight", CubeListBuilder.create().texOffs(72, 93).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7483F, 1.3912F, 0.5442F, 0.1981F, 0.2046F, 0.2284F));

		PartDefinition BackRight2 = BackRight.addOrReplaceChild("BackRight2", CubeListBuilder.create().texOffs(24, 107).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1736F, 11.8927F, -0.145F, -0.3831F, -0.0603F, -0.2348F));

		PartDefinition RightLegFungus2 = BackRight2.addOrReplaceChild("RightLegFungus2", CubeListBuilder.create(), PartPose.offset(-2.4847F, 3.92F, -0.1104F));

		PartDefinition Fungus_r5 = RightLegFungus2.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 90).addBox(-2.5F, 0.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r6 = RightLegFungus2.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 83).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, 2.7892F, 3.8975F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r7 = RightLegFungus2.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(-7, 76).addBox(-1.25F, 0.0F, -5.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 4.7892F, 2.8975F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r8 = RightLegFungus2.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(-7, 90).addBox(-3.5F, 1.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -0.2108F, -3.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition BRLegTumor = BackRight.addOrReplaceChild("BRLegTumor", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tumor_r1 = BRLegTumor.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(6, 63).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.2038F, 1.0873F, -1.8612F, -0.1271F, 0.252F, 0.4888F));

		PartDefinition Tumor_r2 = BRLegTumor.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(1, 62).addBox(-3.25F, -2.5F, -1.75F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -0.5F, -2.5F, 0.0F, 0.48F, 0.0F));

		PartDefinition FrontLegs = segment.addOrReplaceChild("FrontLegs", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.25F, -3.0F, -0.8727F, 0.0F, 3.0107F));

		PartDefinition FrontLeft = FrontLegs.addOrReplaceChild("FrontLeft", CubeListBuilder.create().texOffs(88, 93).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9983F, 1.3912F, 0.5442F, -0.6221F, -0.2787F, -0.1438F));

		PartDefinition FrontLeft2 = FrontLeft.addOrReplaceChild("FrontLeft2", CubeListBuilder.create().texOffs(112, 89).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 13.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.4021F, -0.1846F, 0.6504F, -0.0795F, 0.1041F));

		PartDefinition LeftLegFungus2 = FrontLeft2.addOrReplaceChild("LeftLegFungus2", CubeListBuilder.create(), PartPose.offset(-0.3077F, 0.5196F, 0.1083F));

		PartDefinition Fungus_r9 = LeftLegFungus2.addOrReplaceChild("Fungus_r9", CubeListBuilder.create().texOffs(-7, 83).addBox(-3.5F, 2.0F, -7.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, 2.7892F, 3.1475F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r10 = LeftLegFungus2.addOrReplaceChild("Fungus_r10", CubeListBuilder.create().texOffs(-7, 76).addBox(-3.5F, 1.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5593F, -0.2108F, -2.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition FootTumor = FrontLeft2.addOrReplaceChild("FootTumor", CubeListBuilder.create(), PartPose.offset(0.258F, 10.3999F, -0.2157F));

		PartDefinition Tumor_r3 = FootTumor.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(8, 64).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.2144F, -0.3734F, -0.866F, 1.2146F, -1.2592F, -0.8102F));

		PartDefinition Tumor_r4 = FootTumor.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(6, 65).addBox(-2.0F, -1.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1186F, -0.2582F, 0.0876F, 0.2546F, -1.2592F, -0.8102F));

		PartDefinition Tumor_r5 = FootTumor.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(5, 63).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.258F, 0.1001F, 1.2157F, -0.4919F, -0.7052F, 0.1935F));

		PartDefinition FrontRight = FrontLegs.addOrReplaceChild("FrontRight", CubeListBuilder.create().texOffs(56, 93).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9983F, 1.3912F, 0.5442F, -0.6221F, 0.2787F, 0.1438F));

		PartDefinition FRLegTumor = FrontRight.addOrReplaceChild("FRLegTumor", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition Tumor_r6 = FRLegTumor.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(15, 68).addBox(-1.0F, -1.5F, -0.25F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.3662F, 1.7191F, -1.6176F, 0.1442F, -0.0629F, -0.1848F));

		PartDefinition Tumor_r7 = FRLegTumor.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(6, 63).addBox(-3.0F, -2.0F, -3.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0928F, 0.3477F, 0.4244F));

		PartDefinition RightLegFungus = FrontRight.addOrReplaceChild("RightLegFungus", CubeListBuilder.create(), PartPose.offset(-2.061F, 5.7696F, 1.1083F));

		PartDefinition Fungus_r11 = RightLegFungus.addOrReplaceChild("Fungus_r11", CubeListBuilder.create().texOffs(-7, 83).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -4.2108F, -1.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r12 = RightLegFungus.addOrReplaceChild("Fungus_r12", CubeListBuilder.create().texOffs(-7, 76).addBox(-3.5F, -3.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 2.7892F, -2.1025F, 0.0037F, -0.2977F, -0.0909F));

		PartDefinition FrontRight2 = FrontRight.addOrReplaceChild("FrontRight2", CubeListBuilder.create().texOffs(112, 89).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 13.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(124, 89).addBox(-1.5F, 4.0F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 9.4021F, -0.1846F, 0.6504F, 0.0795F, -0.1041F));

		return LayerDefinition.create(meshdefinition, 256, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		float val1 = Mth.cos(ageInTicks/5)/5;
		animateTentacleX(BackLeft,val);
		animateTentacleX(BackLeft2,val);
		animateTentacleX(BackRight,val1);
		animateTentacleX(BackRight2,val1);
		animateTentacleX(FrontLeft,-val);
		animateTentacleX(FrontLeft2,-val);
		animateTentacleX(FrontRight,-val1);
		animateTentacleX(FrontRight2,-val1);
		animateTumor(BRLegTumor,val1);
		animateTumor(FRLegTumor,val);
		animateTumor(FootTumor,-val1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}