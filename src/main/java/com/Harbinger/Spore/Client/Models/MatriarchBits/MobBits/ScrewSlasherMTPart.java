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

public class ScrewSlasherMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart arms;
	private final ModelPart right_shoulder;
	private final ModelPart right_arm;
	private final ModelPart right_forearm;
	private final ModelPart right_MARM;
	private final ModelPart right_foreMARM;
	private final ModelPart right_cork;
	private final ModelPart spike4;
	private final ModelPart spike5;
	private final ModelPart spike7;
	private final ModelPart spike8;
	private final ModelPart left_shoulder;
	private final ModelPart left_arm;
	private final ModelPart left_forearm;
	private final ModelPart left_MARM;
	private final ModelPart left_foreMARM;
	private final ModelPart left_cork;
	private final ModelPart spike;
	private final ModelPart spike2;
	private final ModelPart spike3;
	private final ModelPart spike6;

	public ScrewSlasherMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.arms = this.segment.getChild("arms");
		this.right_shoulder = this.arms.getChild("right_shoulder");
		this.right_arm = this.right_shoulder.getChild("right_arm");
		this.right_forearm = this.right_arm.getChild("right_forearm");
		this.right_MARM = this.right_shoulder.getChild("right_MARM");
		this.right_foreMARM = this.right_MARM.getChild("right_foreMARM");
		this.right_cork = this.right_foreMARM.getChild("right_cork");
		this.spike4 = this.right_shoulder.getChild("spike4");
		this.spike5 = this.right_shoulder.getChild("spike5");
		this.spike7 = this.right_shoulder.getChild("spike7");
		this.spike8 = this.right_shoulder.getChild("spike8");
		this.left_shoulder = this.arms.getChild("left_shoulder");
		this.left_arm = this.left_shoulder.getChild("left_arm");
		this.left_forearm = this.left_arm.getChild("left_forearm");
		this.left_MARM = this.left_shoulder.getChild("left_MARM");
		this.left_foreMARM = this.left_MARM.getChild("left_foreMARM");
		this.left_cork = this.left_foreMARM.getChild("left_cork");
		this.spike = this.left_shoulder.getChild("spike");
		this.spike2 = this.left_shoulder.getChild("spike2");
		this.spike3 = this.left_shoulder.getChild("spike3");
		this.spike6 = this.left_shoulder.getChild("spike6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition arms = segment.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -1.5272F, 0.0F, 0.0F));

		PartDefinition right_shoulder = arms.addOrReplaceChild("right_shoulder", CubeListBuilder.create(), PartPose.offset(-2.5F, 21.0F, 0.0F));

		PartDefinition cube_r1 = right_shoulder.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 56).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -21.0F, -1.5F, 0.2182F, 0.1309F, 0.0F));

		PartDefinition cube_r2 = right_shoulder.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(58, 23).addBox(-5.0F, -3.5F, -2.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, -21.5F, 1.25F, -0.1787F, -0.2148F, 0.0385F));

		PartDefinition right_arm = right_shoulder.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(76, 82).addBox(-1.25F, -1.25F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.75F, -20.25F, 0.0F, 0.2617F, -0.0038F, 0.0435F));

		PartDefinition right_forearm = right_arm.addOrReplaceChild("right_forearm", CubeListBuilder.create().texOffs(50, 82).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.25F, 4.65F, 1.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition right_MARM = right_shoulder.addOrReplaceChild("right_MARM", CubeListBuilder.create().texOffs(76, 64).addBox(-2.0F, -1.6667F, -2.4167F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(22, 63).addBox(-1.5F, -17.6667F, -1.9167F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -24.3333F, -0.5833F, 0.6011F, 0.1001F, -0.1942F));

		PartDefinition right_foreMARM = right_MARM.addOrReplaceChild("right_foreMARM", CubeListBuilder.create().texOffs(44, 60).addBox(-1.0F, -18.0F, -1.75F, 2.0F, 19.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.6667F, -0.1667F, 2.0508F, 0.0F, 0.0F));

		PartDefinition right_cork = right_foreMARM.addOrReplaceChild("right_cork", CubeListBuilder.create().texOffs(76, 72).addBox(-1.5F, -4.5F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.5F, -0.25F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = right_cork.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(98, 97).addBox(0.0F, -8.0F, -14.0F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition spike4 = right_shoulder.addOrReplaceChild("spike4", CubeListBuilder.create().texOffs(88, 31).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 82).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -24.0F, -1.5F, -1.4622F, -1.0218F, 1.4214F));

		PartDefinition cube_r4 = spike4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(62, 82).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike5 = right_shoulder.addOrReplaceChild("spike5", CubeListBuilder.create().texOffs(88, 36).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(74, 88).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -23.0F, 0.5F, -2.4658F, -1.0218F, 1.4214F));

		PartDefinition cube_r5 = spike5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(74, 88).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike7 = right_shoulder.addOrReplaceChild("spike7", CubeListBuilder.create().texOffs(62, 88).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(88, 82).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -22.0F, 1.5F, -2.3842F, -0.7891F, 0.723F));

		PartDefinition cube_r6 = spike7.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(88, 82).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike8 = right_shoulder.addOrReplaceChild("spike8", CubeListBuilder.create().texOffs(66, 88).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(8, 90).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -21.0F, -2.5F, 2.0679F, -0.8125F, 2.0014F));

		PartDefinition cube_r7 = spike8.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(8, 90).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition left_shoulder = arms.addOrReplaceChild("left_shoulder", CubeListBuilder.create(), PartPose.offset(3.0F, 21.0F, 0.0F));

		PartDefinition cube_r8 = left_shoulder.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(32, 34).addBox(-2.0F, -4.5F, -4.0F, 6.0F, 9.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.75F, -21.25F, 1.0F, -0.2706F, 0.1615F, -0.0541F));

		PartDefinition cube_r9 = left_shoulder.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 16).addBox(-3.5F, -3.5F, -2.5F, 6.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -20.5F, -0.5F, 0.2575F, 0.1691F, -0.2865F));

		PartDefinition left_arm = left_shoulder.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(64, 79).addBox(-1.75F, -1.25F, -1.5F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.25F, -20.25F, 0.0F, 0.2616F, 0.0113F, -0.0421F));

		PartDefinition left_forearm = left_arm.addOrReplaceChild("left_forearm", CubeListBuilder.create().texOffs(82, 47).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.25F, 4.75F, 1.5F, -0.3491F, 0.0F, 0.0F));

		PartDefinition left_MARM = left_shoulder.addOrReplaceChild("left_MARM", CubeListBuilder.create().texOffs(76, 64).addBox(-2.0F, -1.6667F, -2.4167F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(22, 63).addBox(-1.5F, -17.6667F, -1.9167F, 3.0F, 16.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, -24.3333F, -0.5833F, 0.8193F, -0.1001F, 0.1942F));

		PartDefinition left_foreMARM = left_MARM.addOrReplaceChild("left_foreMARM", CubeListBuilder.create().texOffs(44, 60).addBox(-1.0F, -18.0F, -1.75F, 2.0F, 19.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.6667F, -0.1667F, 1.5272F, 0.0F, 0.0F));

		PartDefinition left_cork = left_foreMARM.addOrReplaceChild("left_cork", CubeListBuilder.create().texOffs(76, 72).addBox(-1.5F, -4.5F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.5F, -0.25F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r10 = left_cork.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(98, 97).addBox(0.0F, -8.0F, -14.5F, 0.0F, 16.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5F, 0.5F, -1.5708F, 0.0F, 0.0F));

		PartDefinition spike = left_shoulder.addOrReplaceChild("spike", CubeListBuilder.create().texOffs(20, 30).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 23).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -21.0F, 0.5F, -0.6545F, 0.0F, 1.5708F));

		PartDefinition cube_r11 = spike.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(56, 23).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike2 = left_shoulder.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(70, 88).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 30).addBox(-0.5F, -6.5F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -20.0F, -1.5F, 0.1186F, -0.1284F, 1.9559F));

		PartDefinition cube_r12 = spike2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(24, 30).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike3 = left_shoulder.addOrReplaceChild("spike3", CubeListBuilder.create().texOffs(84, 15).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 67).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -23.0F, 1.5F, -0.5307F, -0.1064F, 1.1073F));

		PartDefinition cube_r13 = spike3.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(42, 67).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition spike6 = left_shoulder.addOrReplaceChild("spike6", CubeListBuilder.create().texOffs(88, 15).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 71).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -25.0F, -1.5F, -1.2877F, -1.0218F, 1.4214F));

		PartDefinition cube_r14 = spike6.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(42, 71).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	private void animateSpike(T entity ,ModelPart part,float value,int val){
		part.yScale = entity.hurtTime > 0 ? 2 : 1 + Mth.sin(value/7)/val;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val1 = Mth.sin(ageInTicks/8)/10;
		float val2 = Mth.sin(ageInTicks/6)/8;
		animateTentacleX(left_cork,val2);
		animateTentacleX(left_foreMARM,-val1);
		animateTentacleX(left_MARM,-val2);
		this.left_arm.zRot = -val1;

		animateTentacleX(right_cork,-val2);
		animateTentacleX(right_foreMARM,val1);
		animateTentacleX(right_MARM,val2);
		this.right_arm.zRot = val1;
		animateSpike(entity,spike,ageInTicks,6);
		animateSpike(entity,spike2,-ageInTicks,7);
		animateSpike(entity,spike3,ageInTicks,8);
		animateSpike(entity,spike4,-ageInTicks,9);
		animateSpike(entity,spike5,ageInTicks,5);
		animateSpike(entity,spike6,-ageInTicks,6);
		animateSpike(entity,spike7,ageInTicks,7);
		animateSpike(entity,spike8,-ageInTicks,8);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}