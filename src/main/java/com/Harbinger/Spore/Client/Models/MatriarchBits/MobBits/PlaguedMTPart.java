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

public class PlaguedMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart TorsoTop;
	private final ModelPart Head;
	private final ModelPart Jaw;
	private final ModelPart topTeeth;
	private final ModelPart JuicyBrain;
	private final ModelPart Tumors;
	private final ModelPart HeadFungus;
	private final ModelPart Arms;
	private final ModelPart LeftTumors;

	public PlaguedMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.TorsoTop = this.segment.getChild("TorsoTop");
		this.Head = this.TorsoTop.getChild("Head");
		this.Jaw = this.Head.getChild("Jaw");
		this.topTeeth = this.Head.getChild("topTeeth");
		this.JuicyBrain = this.Head.getChild("JuicyBrain");
		this.Tumors = this.Head.getChild("Tumors");
		this.HeadFungus = this.Head.getChild("HeadFungus");
		this.Arms = this.TorsoTop.getChild("Arms");
		this.LeftTumors = this.Arms.getChild("LeftTumors");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition TorsoTop = segment.addOrReplaceChild("TorsoTop", CubeListBuilder.create().texOffs(24, 30).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 9).addBox(-4.0F, -6.0F, -2.0F, 8.0F, 9.0F, 4.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, -3.0983F, -0.0057F, -1.091F));

		PartDefinition Head = TorsoTop.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(36, 54).addBox(-3.0F, -7.0F, -4.0F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(54, 45).addBox(-3.0F, -6.0F, 3.0F, 6.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 0).addBox(3.0F, -8.0F, -4.0F, 1.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 40).addBox(-4.0F, -7.0F, -4.0F, 1.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(44, 23).addBox(0.0F, -8.0F, -4.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(48, 0).addBox(-4.0F, -8.0F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(10, 40).addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.0F, -1.0F, -1.2654F, 0.0F, 0.0F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(10, 40).addBox(-3.99F, -0.5F, -4.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 1.5272F, 0.0F, 0.0F));

		PartDefinition Fang4_r1 = Jaw.addOrReplaceChild("Fang4_r1", CubeListBuilder.create().texOffs(24, 7).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.625F, -1.9435F, -4.3501F, -0.3054F, 0.0F, 0.0F));

		PartDefinition Fang3_r1 = Jaw.addOrReplaceChild("Fang3_r1", CubeListBuilder.create().texOffs(4, 25).addBox(-5.0F, -1.5F, 1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.875F, -0.175F, -4.7F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Teeth_r1 = Jaw.addOrReplaceChild("Teeth_r1", CubeListBuilder.create().texOffs(18, 29).addBox(0.0628F, -1.0528F, -0.4459F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7073F, -1.2831F, -3.315F, -0.102F, -0.1932F, 0.4899F));

		PartDefinition Teeth_r2 = Jaw.addOrReplaceChild("Teeth_r2", CubeListBuilder.create().texOffs(19, 28).addBox(0.25F, -0.5F, -1.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9666F, -0.7541F, -2.2927F, 0.0573F, -0.2106F, -0.2679F));

		PartDefinition Teeth_r3 = Jaw.addOrReplaceChild("Teeth_r3", CubeListBuilder.create().texOffs(18, 26).addBox(0.75F, -0.75F, -2.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0334F, -1.2541F, -2.5427F, -1.5879F, 1.2947F, -1.5886F));

		PartDefinition Teeth_r4 = Jaw.addOrReplaceChild("Teeth_r4", CubeListBuilder.create().texOffs(18, 27).addBox(-0.25F, -1.0F, -1.75F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -0.3F, -1.95F, 0.0411F, 0.3027F, 0.1372F));

		PartDefinition topTeeth = Head.addOrReplaceChild("topTeeth", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition BigAssToothie_r1 = topTeeth.addOrReplaceChild("BigAssToothie_r1", CubeListBuilder.create().texOffs(18, 32).addBox(-1.75F, -0.25F, 0.5F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -3.0F, -0.2618F, -0.1745F, 0.0F));

		PartDefinition Toothie_r1 = topTeeth.addOrReplaceChild("Toothie_r1", CubeListBuilder.create().texOffs(6, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 0.0978F, -4.6654F, 0.1309F, 0.0F, 0.0F));

		PartDefinition Toothie_r2 = topTeeth.addOrReplaceChild("Toothie_r2", CubeListBuilder.create().texOffs(0, 0).addBox(0.25F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.15F, -1.75F, -3.9F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Toothie_r3 = topTeeth.addOrReplaceChild("Toothie_r3", CubeListBuilder.create().texOffs(26, 7).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 0.3478F, -4.5154F, 0.3054F, 0.0F, 0.0F));

		PartDefinition Toothie_r4 = topTeeth.addOrReplaceChild("Toothie_r4", CubeListBuilder.create().texOffs(4, 23).addBox(0.25F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.25F, -1.5F, -3.75F, -0.3927F, 0.0F, 0.0F));

		PartDefinition JuicyBrain = Head.addOrReplaceChild("JuicyBrain", CubeListBuilder.create().texOffs(0, 29).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(-0.5F)), PartPose.offset(0.0F, -4.0F, 1.0F));

		PartDefinition Tumors = Head.addOrReplaceChild("Tumors", CubeListBuilder.create(), PartPose.offset(3.0F, -8.0F, 0.0F));

		PartDefinition Tumor_r1 = Tumors.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(56, 5).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.54F, 0.0099F, 0.7953F, 1.3418F, -0.2467F, -1.0482F));

		PartDefinition Tumor_r2 = Tumors.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(56, 5).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5F, 1.6434F, 0.2952F, 1.318F, 0.0071F, -0.5688F));

		PartDefinition Tumor_r3 = Tumors.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(56, 5).addBox(-1.5F, -1.5F, -0.75F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5F, 0.5F, 0.5208F, 0.3352F, -0.5208F));

		PartDefinition HeadFungus = Head.addOrReplaceChild("HeadFungus", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition fungus_r1 = HeadFungus.addOrReplaceChild("fungus_r1", CubeListBuilder.create().texOffs(17, 0).addBox(-3.5F, 1.25F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.784F, -4.089F, 3.4013F, -0.0692F, -0.3066F, -0.0425F));

		PartDefinition fungus_r2 = HeadFungus.addOrReplaceChild("fungus_r2", CubeListBuilder.create().texOffs(17, 9).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7018F, -4.4812F, -4.2523F, -0.3235F, 0.3066F, -0.0425F));

		PartDefinition fungus_r3 = HeadFungus.addOrReplaceChild("fungus_r3", CubeListBuilder.create().texOffs(17, 16).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0438F, -3.2531F, 1.2876F, 0.3765F, 0.3568F, 0.2294F));

		PartDefinition fungus_r4 = HeadFungus.addOrReplaceChild("fungus_r4", CubeListBuilder.create().texOffs(17, 16).addBox(-2.75F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -4.0F, -1.5F, -0.2934F, 0.4623F, -0.1339F));

		PartDefinition Arms = TorsoTop.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftTumors = Arms.addOrReplaceChild("LeftTumors", CubeListBuilder.create(), PartPose.offset(4.0F, -4.0F, 0.0F));

		PartDefinition Tumor_r4 = LeftTumors.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(56, 5).addBox(-1.5F, -1.75F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.6478F, 1.1829F, 0.4605F, 0.8238F, -0.625F, -1.2707F));

		PartDefinition Tumor_r5 = LeftTumors.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(56, 5).addBox(-2.75F, 0.0F, -0.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7078F, -0.2784F, -0.8331F, 0.1436F, -0.9803F, -0.3689F));

		PartDefinition Tumor_r6 = LeftTumors.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(56, 5).addBox(-2.0F, -1.5F, -2.25F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.5F, 0.5F, 0.7813F, -0.286F, -0.2729F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(Jaw,Mth.sin(ageInTicks/2)/3);
		animateTumor(Tumors,Mth.cos(ageInTicks/6)/5);
		animateTumor(LeftTumors,Mth.sin(ageInTicks/4)/8);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}