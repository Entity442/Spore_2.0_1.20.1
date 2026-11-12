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

public class BloaterMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart TorsoDetails;
	private final ModelPart LowerTorsoTumor;
	private final ModelPart TumorClump1;
	private final ModelPart TumorClump2;
	private final ModelPart TorsoFins;
	private final ModelPart TorsoTendrils;
	private final ModelPart Tendril1;
	private final ModelPart Seg2Tendril1;
	private final ModelPart Tendril2;
	private final ModelPart Seg2Tendril2;
	private final ModelPart Tendril3;
	private final ModelPart Seg2Tendril3;
	private final ModelPart BottomSeaPickles;
	private final ModelPart SeaPickle4;
	private final ModelPart SeaPickle5;
	private final ModelPart SeaPickle6;
	private final ModelPart Shell2;

	public BloaterMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.TorsoDetails = this.segment.getChild("TorsoDetails");
		this.LowerTorsoTumor = this.TorsoDetails.getChild("LowerTorsoTumor");
		this.TumorClump1 = this.LowerTorsoTumor.getChild("TumorClump1");
		this.TumorClump2 = this.LowerTorsoTumor.getChild("TumorClump2");
		this.TorsoFins = this.TorsoDetails.getChild("TorsoFins");
		this.TorsoTendrils = this.TorsoDetails.getChild("TorsoTendrils");
		this.Tendril1 = this.TorsoTendrils.getChild("Tendril1");
		this.Seg2Tendril1 = this.Tendril1.getChild("Seg2Tendril1");
		this.Tendril2 = this.TorsoTendrils.getChild("Tendril2");
		this.Seg2Tendril2 = this.Tendril2.getChild("Seg2Tendril2");
		this.Tendril3 = this.TorsoTendrils.getChild("Tendril3");
		this.Seg2Tendril3 = this.Tendril3.getChild("Seg2Tendril3");
		this.BottomSeaPickles = this.TorsoDetails.getChild("BottomSeaPickles");
		this.SeaPickle4 = this.BottomSeaPickles.getChild("SeaPickle4");
		this.SeaPickle5 = this.BottomSeaPickles.getChild("SeaPickle5");
		this.SeaPickle6 = this.BottomSeaPickles.getChild("SeaPickle6");
		this.Shell2 = this.TorsoDetails.getChild("Shell2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition TorsoDetails = segment.addOrReplaceChild("TorsoDetails", CubeListBuilder.create(), PartPose.offset(0.0F, 3.25F, -1.0F));

		PartDefinition LowerTorsoTumor = TorsoDetails.addOrReplaceChild("LowerTorsoTumor", CubeListBuilder.create(), PartPose.offsetAndRotation(1.3534F, -5.0678F, 7.0178F, -1.0908F, 0.0F, 0.0F));

		PartDefinition TumorClump1 = LowerTorsoTumor.addOrReplaceChild("TumorClump1", CubeListBuilder.create(), PartPose.offset(2.202F, 2.3386F, -0.1108F));

		PartDefinition Tumor_r1 = TumorClump1.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(43, 16).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1946F, 3.4792F, -4.907F, -0.4531F, 0.272F, 1.5514F));

		PartDefinition Tumor_r2 = TumorClump1.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(40, 14).addBox(-4.0F, -4.0F, -3.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3757F, 0.8924F, 2.3195F, -0.6981F, 0.0F, -1.0472F));

		PartDefinition Tumor_r3 = TumorClump1.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(43, 2).addBox(-5.0F, -5.0F, 0.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4446F, 1.9792F, -1.907F, 0.0F, -0.4363F, 0.3927F));

		PartDefinition Tumor_r4 = TumorClump1.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(41, 2).addBox(-4.0F, -4.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.9768F, -1.9545F, 0.1173F, 1.3008F, 0.2365F, 0.5037F));

		PartDefinition TumorClump2 = LowerTorsoTumor.addOrReplaceChild("TumorClump2", CubeListBuilder.create(), PartPose.offset(-4.7147F, 1.9954F, -0.023F));

		PartDefinition Tumor_r5 = TumorClump2.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(56, 8).addBox(-3.0F, -3.0F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3612F, 0.3224F, -2.9948F, 0.5672F, 0.48F, 0.0F));

		PartDefinition Tumor_r6 = TumorClump2.addOrReplaceChild("Tumor_r6", CubeListBuilder.create().texOffs(44, 20).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3612F, 0.8224F, -2.9948F, -0.3927F, -0.4363F, 0.0F));

		PartDefinition Tumor_r7 = TumorClump2.addOrReplaceChild("Tumor_r7", CubeListBuilder.create().texOffs(43, 2).addBox(-6.0F, -6.0F, 0.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3612F, 1.8224F, 0.0052F, -0.6545F, -0.5236F, 0.0F));

		PartDefinition Tumor_r8 = TumorClump2.addOrReplaceChild("Tumor_r8", CubeListBuilder.create().texOffs(44, 6).addBox(-4.0F, -4.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6388F, 1.8224F, -1.9948F, -0.3927F, 0.4363F, 0.0F));

		PartDefinition TorsoFins = TorsoDetails.addOrReplaceChild("TorsoFins", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -5.0F, 5.5F, 0.0F, 0.0F, 0.0F));

		PartDefinition LowerTorsoFin_r1 = TorsoFins.addOrReplaceChild("LowerTorsoFin_r1", CubeListBuilder.create().texOffs(0, 68).addBox(1.0F, -5.5F, 0.0F, 0.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 0.0F, -0.5F, 0.2744F, -0.1553F, -0.2989F));

		PartDefinition LowerTorsoFin_r2 = TorsoFins.addOrReplaceChild("LowerTorsoFin_r2", CubeListBuilder.create().texOffs(0, 48).addBox(0.0F, -5.5F, 0.0F, 0.0F, 11.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -0.5F, 0.2391F, 0.5194F, 0.4565F));

		PartDefinition TorsoTendrils = TorsoDetails.addOrReplaceChild("TorsoTendrils", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tendril1 = TorsoTendrils.addOrReplaceChild("Tendril1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1468F, -1.5432F, -2.4424F, -1.5062F, -0.049F, 1.192F));

		PartDefinition TendrilSegment_r1 = Tendril1.addOrReplaceChild("TendrilSegment_r1", CubeListBuilder.create().texOffs(66, 113).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg2Tendril1 = Tendril1.addOrReplaceChild("Seg2Tendril1", CubeListBuilder.create().texOffs(118, 69).mirror().addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0815F, 4.3197F, 0.0142F, 0.0F, 0.0F, -0.7418F));

		PartDefinition Tendril2 = TorsoTendrils.addOrReplaceChild("Tendril2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8951F, -1.6125F, -2.4457F, -1.6023F, 0.5412F, 2.1026F));

		PartDefinition TendrilSegment_r2 = Tendril2.addOrReplaceChild("TendrilSegment_r2", CubeListBuilder.create().texOffs(66, 113).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg2Tendril2 = Tendril2.addOrReplaceChild("Seg2Tendril2", CubeListBuilder.create().texOffs(118, 69).mirror().addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0815F, 5.3197F, 0.0142F, 0.0F, 0.0F, 0.6981F));

		PartDefinition Tendril3 = TorsoTendrils.addOrReplaceChild("Tendril3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7383F, -6.0607F, -3.3893F, -1.5219F, -0.1606F, 2.4966F));

		PartDefinition TendrilSegment_r3 = Tendril3.addOrReplaceChild("TendrilSegment_r3", CubeListBuilder.create().texOffs(66, 113).mirror().addBox(-1.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Seg2Tendril3 = Tendril3.addOrReplaceChild("Seg2Tendril3", CubeListBuilder.create().texOffs(118, 69).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0815F, 2.3197F, 0.0142F, 0.0F, 0.0F, 0.6981F));

		PartDefinition BottomSeaPickles = TorsoDetails.addOrReplaceChild("BottomSeaPickles", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7624F, -3.3531F, 4.7467F, -0.3571F, 0.0831F, -1.0026F));

		PartDefinition SeaPickle4 = BottomSeaPickles.addOrReplaceChild("SeaPickle4", CubeListBuilder.create().texOffs(30, 101).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(1.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(-2.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9919F, -1.6573F, -1.1373F, -0.7052F, 0.2649F, 0.559F));

		PartDefinition Tip2_r1 = SeaPickle4.addOrReplaceChild("Tip2_r1", CubeListBuilder.create().texOffs(0, 5).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Tip1_r1 = SeaPickle4.addOrReplaceChild("Tip1_r1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition SeaPickle5 = BottomSeaPickles.addOrReplaceChild("SeaPickle5", CubeListBuilder.create().texOffs(30, 101).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(1.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(-2.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5764F, 1.4314F, -1.1149F, -1.0685F, -0.1027F, 1.0883F));

		PartDefinition Tip3_r1 = SeaPickle5.addOrReplaceChild("Tip3_r1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Tip2_r2 = SeaPickle5.addOrReplaceChild("Tip2_r2", CubeListBuilder.create().texOffs(0, 5).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition SeaPickle6 = BottomSeaPickles.addOrReplaceChild("SeaPickle6", CubeListBuilder.create().texOffs(30, 101).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(1.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 115).addBox(-2.0F, -5.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 120).addBox(-1.0F, -5.0F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9855F, -0.4708F, -1.317F, -2.3919F, -0.4331F, 2.0603F));

		PartDefinition Tip4_r1 = SeaPickle6.addOrReplaceChild("Tip4_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Tip3_r2 = SeaPickle6.addOrReplaceChild("Tip3_r2", CubeListBuilder.create().texOffs(0, 5).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Shell2 = TorsoDetails.addOrReplaceChild("Shell2", CubeListBuilder.create(), PartPose.offsetAndRotation(5.6112F, -5.2779F, 2.6779F, 1.1208F, 0.6587F, 0.2267F));

		PartDefinition Shell_r1 = Shell2.addOrReplaceChild("Shell_r1", CubeListBuilder.create().texOffs(108, 0).mirror().addBox(-1.5F, -1.0F, -2.5F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4216F, -1.2033F, 0.8287F, 2.5166F, -0.6966F, 0.9118F));

		PartDefinition Shell_r2 = Shell2.addOrReplaceChild("Shell_r2", CubeListBuilder.create().texOffs(88, 40).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4216F, 1.2033F, -0.8287F, 2.5166F, -0.6966F, 0.9118F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTumor(TumorClump1,Mth.cos(ageInTicks/7)/8);
		animateTumor(TumorClump2,Mth.sin(ageInTicks/8)/7);
		this.animateTentacleY(Tendril1,Mth.cos(ageInTicks/6)/5);
		this.animateTentacleZ(Seg2Tendril1,Mth.cos(ageInTicks/6)/4);
		this.animateTentacleY(Tendril2,Mth.cos(ageInTicks/6)/6);
		this.animateTentacleZ(Seg2Tendril2,Mth.cos(ageInTicks/6)/5);
		this.animateTentacleY(Tendril3,Mth.cos(ageInTicks/7)/5);
		this.animateTentacleZ(Seg2Tendril3,Mth.cos(ageInTicks/7)/4);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}