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

public class GorgonMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart head;
	private final ModelPart mouth;
	private final ModelPart facetumor;
	private final ModelPart facetumor2;
	private final ModelPart facetumor3;
	private final ModelPart facetumor4;
	private final ModelPart facetumor5;
	private final ModelPart facetumor6;
	private final ModelPart facetumor7;
	private final ModelPart facetumor8;
	private final ModelPart facetumor9;
	private final ModelPart facetentacles;
	private final ModelPart tentacle;
	private final ModelPart tentaclemiddle;
	private final ModelPart tentacle2;
	private final ModelPart tentaclemiddle2;
	private final ModelPart tentacle3;
	private final ModelPart tentaclemiddle3;
	private final ModelPart tentacle4;
	private final ModelPart tentaclemiddle4;
	private final ModelPart tentacle5;
	private final ModelPart tentaclemiddle5;
	private final ModelPart tentacle6;
	private final ModelPart tentaclemiddle6;

	public GorgonMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.head = this.segment.getChild("head");
		this.mouth = this.head.getChild("mouth");
		this.facetumor = this.mouth.getChild("facetumor");
		this.facetumor2 = this.mouth.getChild("facetumor2");
		this.facetumor3 = this.mouth.getChild("facetumor3");
		this.facetumor4 = this.mouth.getChild("facetumor4");
		this.facetumor5 = this.mouth.getChild("facetumor5");
		this.facetumor6 = this.mouth.getChild("facetumor6");
		this.facetumor7 = this.mouth.getChild("facetumor7");
		this.facetumor8 = this.mouth.getChild("facetumor8");
		this.facetumor9 = this.mouth.getChild("facetumor9");
		this.facetentacles = this.head.getChild("facetentacles");
		this.tentacle = this.facetentacles.getChild("tentacle");
		this.tentaclemiddle = this.tentacle.getChild("tentaclemiddle");
		this.tentacle2 = this.facetentacles.getChild("tentacle2");
		this.tentaclemiddle2 = this.tentacle2.getChild("tentaclemiddle2");
		this.tentacle3 = this.facetentacles.getChild("tentacle3");
		this.tentaclemiddle3 = this.tentacle3.getChild("tentaclemiddle3");
		this.tentacle4 = this.facetentacles.getChild("tentacle4");
		this.tentaclemiddle4 = this.tentacle4.getChild("tentaclemiddle4");
		this.tentacle5 = this.facetentacles.getChild("tentacle5");
		this.tentaclemiddle5 = this.tentacle5.getChild("tentaclemiddle5");
		this.tentacle6 = this.facetentacles.getChild("tentacle6");
		this.tentaclemiddle6 = this.tentacle6.getChild("tentaclemiddle6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition head = segment.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -9.0F, -7.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.25F, 2.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition foliage_r1 = head.addOrReplaceChild("foliage_r1", CubeListBuilder.create().texOffs(76, 121).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -4.25F, -0.5F, 0.2041F, 0.1509F, 0.6033F));

		PartDefinition foliage_r2 = head.addOrReplaceChild("foliage_r2", CubeListBuilder.create().texOffs(76, 121).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -7.25F, -3.5F, -1.516F, -0.2717F, 0.6733F));

		PartDefinition foliage_r3 = head.addOrReplaceChild("foliage_r3", CubeListBuilder.create().texOffs(76, 121).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -4.25F, -1.5F, -0.2523F, -0.4171F, -0.3321F));

		PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -5.0F));

		PartDefinition facetumor = mouth.addOrReplaceChild("facetumor", CubeListBuilder.create().texOffs(66, 34).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(58, 49).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -2.2F, -1.5F, 0.0F, -0.829F, 0.0F));

		PartDefinition facetumor2 = mouth.addOrReplaceChild("facetumor2", CubeListBuilder.create().texOffs(78, 34).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(62, 49).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.0F, -1.5F, -0.3202F, -0.7466F, -0.0406F));

		PartDefinition facetumor3 = mouth.addOrReplaceChild("facetumor3", CubeListBuilder.create().texOffs(84, 0).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(66, 49).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 3.5F, -1.5F, 0.4912F, -1.0819F, -0.1196F));

		PartDefinition facetumor4 = mouth.addOrReplaceChild("facetumor4", CubeListBuilder.create().texOffs(38, 84).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(70, 49).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 4.5F, -1.5F, -0.3002F, -1.4154F, 1.5461F));

		PartDefinition facetumor5 = mouth.addOrReplaceChild("facetumor5", CubeListBuilder.create().texOffs(84, 40).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(44, 73).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 4.0F, -1.5F, 3.098F, -1.5272F, -0.6109F));

		PartDefinition facetumor6 = mouth.addOrReplaceChild("facetumor6", CubeListBuilder.create().texOffs(10, 85).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 73).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -3.5F, -1.5F, -2.8981F, -1.2318F, -2.8981F));

		PartDefinition facetumor7 = mouth.addOrReplaceChild("facetumor7", CubeListBuilder.create().texOffs(50, 85).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(74, 62).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, -4.5F, -1.5F, -0.3909F, -1.0481F, -0.7405F));

		PartDefinition facetumor8 = mouth.addOrReplaceChild("facetumor8", CubeListBuilder.create().texOffs(62, 85).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(78, 62).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -0.5F, -1.5F, 2.9671F, -1.2654F, 3.1416F));

		PartDefinition facetumor9 = mouth.addOrReplaceChild("facetumor9", CubeListBuilder.create().texOffs(74, 85).addBox(-2.0F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(82, 19).addBox(-4.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 2.5F, -1.5F, -2.8845F, -1.185F, 3.0636F));

		PartDefinition facetentacles = head.addOrReplaceChild("facetentacles", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -5.0F));

		PartDefinition tentacle = facetentacles.addOrReplaceChild("tentacle", CubeListBuilder.create().texOffs(87, 86).addBox(-0.4524F, -0.5262F, -3.0015F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.3F, 0.1F, -3.8F, -0.0287F, 0.6938F, -0.3356F));

		PartDefinition tentaclemiddle = tentacle.addOrReplaceChild("tentaclemiddle", CubeListBuilder.create().texOffs(90, 19).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0476F, -0.0262F, -2.7515F, 0.0F, -0.6545F, 0.0F));

		PartDefinition tentacle2 = facetentacles.addOrReplaceChild("tentacle2", CubeListBuilder.create().texOffs(91, 25).addBox(-0.4556F, -0.6294F, -3.0094F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.8F, 1.6F, -3.6F, -0.101F, -0.5179F, 0.1347F));

		PartDefinition tentaclemiddle2 = tentacle2.addOrReplaceChild("tentaclemiddle2", CubeListBuilder.create().texOffs(90, 29).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2056F, -0.1294F, -2.5094F, -0.049F, 0.4003F, -0.0533F));

		PartDefinition tentacle3 = facetentacles.addOrReplaceChild("tentacle3", CubeListBuilder.create().texOffs(91, 35).addBox(-0.6307F, -0.6308F, -3.0173F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.2F, -3.0F, -3.7F, -0.2062F, 0.9466F, -0.234F));

		PartDefinition tentaclemiddle3 = tentacle3.addOrReplaceChild("tentaclemiddle3", CubeListBuilder.create().texOffs(38, 90).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1307F, -0.1308F, -2.7673F, 0.2706F, -0.7945F, 0.0692F));

		PartDefinition tentacle4 = facetentacles.addOrReplaceChild("tentacle4", CubeListBuilder.create().texOffs(91, 47).addBox(-0.4072F, -0.3421F, -3.0169F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.7F, -2.3F, -3.5F, 0.5618F, -1.2695F, -1.0242F));

		PartDefinition tentaclemiddle4 = tentacle4.addOrReplaceChild("tentaclemiddle4", CubeListBuilder.create().texOffs(90, 51).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1572F, 0.1579F, -2.7669F, 0.0F, 1.309F, 0.0F));

		PartDefinition tentacle5 = facetentacles.addOrReplaceChild("tentacle5", CubeListBuilder.create().texOffs(87, 91).addBox(-0.4233F, -0.4406F, -3.0047F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(4.0F, 4.0F, -3.5F, 0.0798F, -0.7299F, -0.3974F));

		PartDefinition tentaclemiddle5 = tentacle5.addOrReplaceChild("tentaclemiddle5", CubeListBuilder.create().texOffs(10, 91).addBox(-0.4F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1733F, 0.0594F, -2.5047F, 0.8997F, 1.1767F, 0.8605F));

		PartDefinition tentacle6 = facetentacles.addOrReplaceChild("tentacle6", CubeListBuilder.create().texOffs(21, 92).addBox(-0.4574F, -0.2836F, -3.0246F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.2F, 2.5F, -3.6F, 0.2506F, 0.51F, 0.1243F));

		PartDefinition tentaclemiddle6 = tentacle6.addOrReplaceChild("tentaclemiddle6", CubeListBuilder.create().texOffs(48, 91).addBox(-0.5F, -0.5F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0426F, 0.2164F, -2.7746F, 0.3824F, -0.8244F, -0.1705F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/6)/7;
		float val2 = Mth.cos(ageInTicks/8)/7;
		float val3 = Mth.sin(ageInTicks/5)/5;
		float val4 = Mth.cos(ageInTicks/7)/4;
		animateTentacleY(tentacle,val1);
		animateTentacleY(tentacle2,val2);
		animateTentacleY(tentacle3,val3);
		animateTentacleY(tentacle4,val4);
		animateTentacleY(tentacle5,val2);
		animateTentacleY(tentacle6,val1);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}