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


public class GastgaberMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart head;
	private final ModelPart upperhead;
	private final ModelPart upperflower1;
	private final ModelPart upperflower2;
	private final ModelPart mound5;
	private final ModelPart mound6;
	private final ModelPart mound7;
	private final ModelPart lowerHeadJoint;
	private final ModelPart lowerhead;
	private final ModelPart Tendrils;
	private final ModelPart LT1;
	private final ModelPart LT1Seg2;
	private final ModelPart LT2;
	private final ModelPart LT2Seg2;
	private final ModelPart LT3;
	private final ModelPart LT3Seg2;
	private final ModelPart lowerflower1;
	private final ModelPart tentacle3;
	private final ModelPart root_3;
	private final ModelPart r3seg2;
	private final ModelPart r3seg3;
	private final ModelPart tentacle1;
	private final ModelPart root_1;
	private final ModelPart r1seg2;
	private final ModelPart r1seg3;
	private final ModelPart tentacle2;
	private final ModelPart root_2;
	private final ModelPart r2seg3;
	private final ModelPart r2seg2;

	public GastgaberMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.head = this.segment.getChild("head");
		this.upperhead = this.head.getChild("upperhead");
		this.upperflower1 = this.upperhead.getChild("upperflower1");
		this.upperflower2 = this.upperhead.getChild("upperflower2");
		this.mound5 = this.head.getChild("mound5");
		this.mound6 = this.head.getChild("mound6");
		this.mound7 = this.head.getChild("mound7");
		this.lowerHeadJoint = this.head.getChild("lowerHeadJoint");
		this.lowerhead = this.lowerHeadJoint.getChild("lowerhead");
		this.Tendrils = this.lowerhead.getChild("Tendrils");
		this.LT1 = this.Tendrils.getChild("LT1");
		this.LT1Seg2 = this.LT1.getChild("LT1Seg2");
		this.LT2 = this.Tendrils.getChild("LT2");
		this.LT2Seg2 = this.LT2.getChild("LT2Seg2");
		this.LT3 = this.Tendrils.getChild("LT3");
		this.LT3Seg2 = this.LT3.getChild("LT3Seg2");
		this.lowerflower1 = this.lowerhead.getChild("lowerflower1");
		this.tentacle3 = this.segment.getChild("tentacle3");
		this.root_3 = this.tentacle3.getChild("root_3");
		this.r3seg2 = this.root_3.getChild("r3seg2");
		this.r3seg3 = this.r3seg2.getChild("r3seg3");
		this.tentacle1 = this.segment.getChild("tentacle1");
		this.root_1 = this.tentacle1.getChild("root_1");
		this.r1seg2 = this.root_1.getChild("r1seg2");
		this.r1seg3 = this.r1seg2.getChild("r1seg3");
		this.tentacle2 = this.segment.getChild("tentacle2");
		this.root_2 = this.tentacle2.getChild("root_2");
		this.r2seg3 = this.root_2.getChild("r2seg3");
		this.r2seg2 = this.r2seg3.getChild("r2seg2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition head = segment.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -0.2455F, -3.5108F, -0.6336F, -0.2614F, -1.6149F));

		PartDefinition upperhead = head.addOrReplaceChild("upperhead", CubeListBuilder.create().texOffs(24, 18).addBox(-4.0F, -3.0F, -8.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(28, 0).addBox(-4.0F, 3.0F, -8.0F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -0.5F));

		PartDefinition upperflower1 = upperhead.addOrReplaceChild("upperflower1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.23F, -0.892F, -4.2732F, 0.6655F, -0.2266F, 0.3196F));

		PartDefinition cube_r1 = upperflower1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-7, 56).addBox(-2.86F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r2 = upperflower1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(-7, 49).addBox(1.28F, 0.0F, -4.14F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.69F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition cube_r3 = upperflower1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(-7, 49).addBox(-2.86F, 0.0F, -8.28F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r4 = upperflower1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(-7, 63).addBox(-7.0F, 0.0F, -4.14F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.69F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition upperflower2 = upperhead.addOrReplaceChild("upperflower2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0827F, 0.9482F, -5.0427F, 1.0638F, 0.656F, -0.4065F));

		PartDefinition cube_r5 = upperflower2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(-7, 63).addBox(-3.14F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r6 = upperflower2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(-7, 49).addBox(-7.28F, 0.0F, -4.14F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.69F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r7 = upperflower2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(-7, 56).addBox(-3.14F, 0.0F, -8.28F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r8 = upperflower2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(-7, 63).addBox(1.0F, 0.0F, -4.14F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.69F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition mound5 = head.addOrReplaceChild("mound5", CubeListBuilder.create().texOffs(70, 21).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(62, 21).addBox(-1.5F, -7.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0367F, -0.824F, -1.85F, 2.3126F, 0.0F, 0.0F));

		PartDefinition LowerBase_r1 = mound5.addOrReplaceChild("LowerBase_r1", CubeListBuilder.create().texOffs(0, 79).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition mound6 = head.addOrReplaceChild("mound6", CubeListBuilder.create().texOffs(70, 21).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F))
		.texOffs(62, 21).addBox(-1.5F, -6.25F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(2.1857F, -0.7174F, -1.2555F, 0.8727F, 0.0F, 2.3562F));

		PartDefinition LowerBase_r2 = mound6.addOrReplaceChild("LowerBase_r2", CubeListBuilder.create().texOffs(0, 79).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition mound7 = head.addOrReplaceChild("mound7", CubeListBuilder.create().texOffs(70, 21).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.4F))
		.texOffs(62, 21).addBox(-1.5F, -6.25F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-2.1857F, -1.4103F, -0.9685F, 0.6981F, 0.0F, -2.7925F));

		PartDefinition LowerBase_r3 = mound7.addOrReplaceChild("LowerBase_r3", CubeListBuilder.create().texOffs(0, 79).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition lowerHeadJoint = head.addOrReplaceChild("lowerHeadJoint", CubeListBuilder.create(), PartPose.offset(0.0F, -0.7111F, 1.6677F));

		PartDefinition lowerhead = lowerHeadJoint.addOrReplaceChild("lowerhead", CubeListBuilder.create().texOffs(0, 12).addBox(-4.0F, -3.0F, -8.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Teeth_r1 = lowerhead.addOrReplaceChild("Teeth_r1", CubeListBuilder.create().texOffs(28, 0).addBox(-4.0F, -1.0F, -1.5F, 8.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, -6.5F, 0.0F, 0.0F, -3.1416F));

		PartDefinition Tendrils = lowerhead.addOrReplaceChild("Tendrils", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.6148F, -0.7538F, -7.8047F, 1.6144F, 0.0F, 0.0F));

		PartDefinition LT1 = Tendrils.addOrReplaceChild("LT1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0815F, 1.2335F, -0.2848F, 0.0F, -0.3054F, 0.0F));

		PartDefinition LT1_r1 = LT1.addOrReplaceChild("LT1_r1", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition LT1Seg2 = LT1.addOrReplaceChild("LT1Seg2", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -4.2F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(-0.0522F, -2.9848F, 0.1656F, -0.5236F, -0.3054F, 0.0F));

		PartDefinition LT2 = Tendrils.addOrReplaceChild("LT2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.1997F, 1.2933F, -0.1967F, 0.0F, 0.0F, 0.3054F));

		PartDefinition LT2Seg1_r1 = LT2.addOrReplaceChild("LT2Seg1_r1", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.0F, 0.0F, 0.0F));

		PartDefinition LT2Seg2 = LT2.addOrReplaceChild("LT2Seg2", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -4.15F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(-0.0389F, -3.2663F, 0.0449F, -0.5236F, -0.2618F, 0.0F));

		PartDefinition LT3 = Tendrils.addOrReplaceChild("LT3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2603F, 0.8012F, -0.052F, -0.6981F, 0.0F, 0.0F));

		PartDefinition LT3Seg1_r1 = LT3.addOrReplaceChild("LT3Seg1_r1", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -1.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(0.1463F, -1.7324F, -0.075F, 0.0F, 0.0F, 0.0F));

		PartDefinition LT3Seg2 = LT3.addOrReplaceChild("LT3Seg2", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -4.3F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.65F)), PartPose.offsetAndRotation(0.1899F, -2.636F, -0.1056F, 0.4363F, 0.0F, 0.5236F));

		PartDefinition lowerflower1 = lowerhead.addOrReplaceChild("lowerflower1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9212F, 0.8172F, -6.0314F, -0.3211F, -0.4898F, -0.18F));

		PartDefinition cube_r9 = lowerflower1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(-7, 63).addBox(-2.86F, 0.0F, -8.0F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r10 = lowerflower1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(-7, 56).addBox(1.28F, 0.0F, -3.86F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.69F, 0.0F, 2.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition cube_r11 = lowerflower1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(-7, 63).addBox(-2.86F, 0.0F, 0.28F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r12 = lowerflower1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(-7, 49).addBox(-7.0F, 0.0F, -3.86F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.69F, 0.0F, 2.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition tentacle3 = segment.addOrReplaceChild("tentacle3", CubeListBuilder.create(), PartPose.offset(4.3837F, 0.1943F, 1.7892F));

		PartDefinition root_3 = tentacle3.addOrReplaceChild("root_3", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3444F, -0.1925F, 1.2117F));

		PartDefinition r3seg2 = root_3.addOrReplaceChild("r3seg2", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0138F, -8.9634F, -0.0145F, 0.0F, 0.0F, 0.8727F));

		PartDefinition r3seg3 = r3seg2.addOrReplaceChild("r3seg3", CubeListBuilder.create().texOffs(0, 38).addBox(-0.5F, -9.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0815F, -8.3197F, -0.0142F, -0.0421F, 0.0113F, 0.9161F));

		PartDefinition tentacle1 = segment.addOrReplaceChild("tentacle1", CubeListBuilder.create(), PartPose.offset(4.0F, 5.0F, 2.0F));

		PartDefinition root_1 = tentacle1.addOrReplaceChild("root_1", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5308F, -0.1796F, -0.7489F));

		PartDefinition r1seg2 = root_1.addOrReplaceChild("r1seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.007F, 4.6864F, 0.0145F, 0.4363F, 0.0F, 0.5236F));

		PartDefinition Seg2_r1 = r1seg2.addOrReplaceChild("Seg2_r1", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		PartDefinition r1seg3 = r1seg2.addOrReplaceChild("r1seg3", CubeListBuilder.create().texOffs(0, 38).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0639F, 6.0281F, 0.0403F, 0.5236F, 0.0F, 0.0F));

		PartDefinition tentacle2 = segment.addOrReplaceChild("tentacle2", CubeListBuilder.create(), PartPose.offset(-4.0F, 0.0F, 2.0F));

		PartDefinition root_2 = tentacle2.addOrReplaceChild("root_2", CubeListBuilder.create().texOffs(90, 47).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3142F, 0.3513F, -0.5216F, -0.7854F, 0.0436F, -1.7017F));

		PartDefinition r2seg3 = root_2.addOrReplaceChild("r2seg3", CubeListBuilder.create().texOffs(60, 90).addBox(-1.0F, -6.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.143F, -5.1864F, -0.0145F, 0.0F, 0.0F, -0.6545F));

		PartDefinition r2seg2 = r2seg3.addOrReplaceChild("r2seg2", CubeListBuilder.create().texOffs(0, 38).addBox(-0.5F, -6.25F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0453F, -5.5083F, -0.0017F, 0.0F, 0.0F, -0.5236F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
	private void animateMound(ModelPart part,float value){
		part.xScale =1+ Mth.cos(value/9)/6;
		part.yScale =1- Mth.cos(value/9)/6;
		part.zScale =1+ Mth.cos(value/9)/6;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/5;
		float val1 = Mth.cos(ageInTicks/5)/6;
		float val2 = Mth.sin(ageInTicks/6)/7;
		float val3 = Mth.cos(ageInTicks/5)/8;
		float val4 = Mth.sin(ageInTicks/7)/5;
		animateMound(mound5,val1);
		animateMound(mound6,val2);
		animateMound(mound7,val3);
		animateTentacleX(upperhead,val);
		animateTentacleX(lowerHeadJoint,-val);
		animateTentacleZ(root_3,val4);
		animateTentacleZ(r3seg2,val4);
		animateTentacleZ(r3seg3,val4);
		animateTentacleX(root_1,val2);
		animateTentacleX(r1seg2,val3);
		animateTentacleX(r1seg3,val1);
		animateTentacleZ(root_2,val2);
		animateTentacleZ(r2seg2,val2);
		animateTentacleZ(r2seg3,val2);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}