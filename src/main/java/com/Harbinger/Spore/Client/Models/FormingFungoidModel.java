package com.Harbinger.Spore.Client.Models;// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
import com.Harbinger.Spore.Sentities.Fungoid.FungoidBlob;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FormingFungoidModel<T extends FungoidBlob> extends EntityModel<T> implements TentacledModel {
	private final ModelPart fungoidcocoon;
	private final ModelPart mainbody;
	private final ModelPart calcifiedgrowths;
	private final ModelPart eyes;
	private final ModelPart outermembrane;
	private final ModelPart tailgrowth;
	private final ModelPart tailSeg1;
	private final ModelPart tailSeg2;
	private final ModelPart tailSeg3;

	public FormingFungoidModel() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.fungoidcocoon = root.getChild("fungoidcocoon");
		this.mainbody = this.fungoidcocoon.getChild("mainbody");
		this.calcifiedgrowths = this.mainbody.getChild("calcifiedgrowths");
		this.eyes = this.mainbody.getChild("eyes");
		this.outermembrane = this.mainbody.getChild("outermembrane");
		this.tailgrowth = this.fungoidcocoon.getChild("tailgrowth");
		this.tailSeg1 = this.tailgrowth.getChild("tailSeg1");
		this.tailSeg2 = this.tailSeg1.getChild("tailSeg2");
		this.tailSeg3 = this.tailSeg2.getChild("tailSeg3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fungoidcocoon = partdefinition.addOrReplaceChild("fungoidcocoon", CubeListBuilder.create(), PartPose.offset(-1.5F, 24.0F, 0.0F));

		PartDefinition mainbody = fungoidcocoon.addOrReplaceChild("mainbody", CubeListBuilder.create(), PartPose.offset(2.9F, -5.0F, 9.4F));

		PartDefinition cube_r1 = mainbody.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(46, 65).addBox(1.0F, -7.0F, -9.0F, 8.0F, 7.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9F, 5.0F, -8.1F, 0.0F, 0.2269F, 0.0F));

		PartDefinition cube_r2 = mainbody.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 45).addBox(-3.0F, -10.0F, -10.0F, 12.0F, 10.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6F, 5.6F, -1.9F, -0.1571F, -0.1047F, 0.0F));

		PartDefinition cube_r3 = mainbody.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(50, 0).addBox(-1.0F, -9.0F, -10.0F, 10.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9F, 5.0F, -9.4F, 0.0723F, -0.1045F, -0.1399F));

		PartDefinition cube_r4 = mainbody.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 66).addBox(0.0F, -8.0F, -10.0F, 9.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, -5.0F, 0.0F, 0.0873F, 0.0F));

		PartDefinition calcifiedgrowths = mainbody.addOrReplaceChild("calcifiedgrowths", CubeListBuilder.create(), PartPose.offset(-1.6F, -1.225F, -17.1F));

		PartDefinition cube_r5 = calcifiedgrowths.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4F, 0.025F, 13.9F, -1.666F, 1.2731F, -0.07F));

		PartDefinition cube_r6 = calcifiedgrowths.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.0F, 3.025F, 3.0F, -0.1882F, -0.0402F, -1.5659F));

		PartDefinition cube_r7 = calcifiedgrowths.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(-4.3F, 1.1F, 14.7F, -1.6993F, -0.5028F, -1.5727F));

		PartDefinition cube_r8 = calcifiedgrowths.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.1F, -2.0F, 12.2F, -0.1802F, -0.2272F, 0.1383F));

		PartDefinition cube_r9 = calcifiedgrowths.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6F, -1.7F, 10.4F, -0.1423F, 0.061F, -0.0487F));

		PartDefinition cube_r10 = calcifiedgrowths.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, -0.625F, 1.4F, 0.003F, -0.0172F, 0.0698F));

		PartDefinition cube_r11 = calcifiedgrowths.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(92, 11).addBox(-1.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0154F, -0.1481F, -0.2245F));

		PartDefinition eyes = mainbody.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(-6.4F, -0.65F, -15.8F));

		PartDefinition cube_r12 = eyes.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(90, 58).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.3F, 3.45F, -1.2F, 0.1704F, -0.2359F, -0.0974F));

		PartDefinition cube_r13 = eyes.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(28, 91).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, 1.65F, -1.45F, 0.0451F, 0.2896F, -0.2652F));

		PartDefinition cube_r14 = eyes.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(28, 85).addBox(-2.0F, -3.0F, -2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5512F, 0.1898F, 0.0579F));

		PartDefinition outermembrane = mainbody.addOrReplaceChild("outermembrane", CubeListBuilder.create(), PartPose.offset(-0.65F, 2.45F, -9.125F));

		PartDefinition cube_r15 = outermembrane.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(46, 44).addBox(0.0F, -8.0F, -10.0F, 9.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.65F, 2.7F, 1.025F, 0.0F, 0.2269F, 0.0F));

		PartDefinition cube_r16 = outermembrane.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -10.0F, -11.0F, 11.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.65F, 2.55F, -0.275F, 0.0723F, -0.1045F, -0.1399F));

		PartDefinition cube_r17 = outermembrane.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -11.0F, -11.0F, 13.0F, 11.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.35F, 3.325F, 7.675F, -0.1571F, -0.1047F, 0.0F));

		PartDefinition cube_r18 = outermembrane.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(46, 23).addBox(-1.0F, -9.0F, -11.0F, 10.0F, 9.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, 2.7F, 4.125F, 0.0F, 0.0873F, 0.0F));

		PartDefinition tailgrowth = fungoidcocoon.addOrReplaceChild("tailgrowth", CubeListBuilder.create(), PartPose.offset(2.15F, -4.7F, 11.425F));

		PartDefinition cube_r19 = tailgrowth.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(40, 84).addBox(-1.0F, -5.0F, -4.0F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, 4.15F, 0.05F, -0.2269F, 0.4887F, 0.0F));

		PartDefinition cube_r20 = tailgrowth.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(92, 0).addBox(0.0F, -5.0F, -2.0F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 2.15F, -1.75F, -0.6209F, -0.1433F, 0.1372F));

		PartDefinition cube_r21 = tailgrowth.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(0, 85).addBox(-1.0F, -4.0F, -4.0F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.15F, 3.8F, -0.425F, -0.2269F, 0.4887F, 0.0F));

		PartDefinition cube_r22 = tailgrowth.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(70, 98).addBox(0.0F, -4.0F, -2.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 1.8F, -2.225F, -0.6209F, -0.1433F, 0.1372F));

		PartDefinition tailSeg1 = tailgrowth.addOrReplaceChild("tailSeg1", CubeListBuilder.create().texOffs(90, 46).addBox(-0.3715F, -1.3F, 0.5913F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(90, 20).addBox(-0.7715F, -1.95F, 1.0663F, 4.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, 4.0F));

		PartDefinition tailSeg2 = tailSeg1.addOrReplaceChild("tailSeg2", CubeListBuilder.create().texOffs(90, 33).addBox(-0.9392F, -0.7549F, 0.1077F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(86, 65).addBox(-1.4142F, -1.1549F, 0.9827F, 3.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.5F, 9.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition tailSeg3 = tailSeg2.addOrReplaceChild("tailSeg3", CubeListBuilder.create().texOffs(98, 79).addBox(-0.6099F, -0.3923F, -0.7706F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(74, 88).addBox(-0.8099F, -0.7923F, 0.0794F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, 11.0F, -0.1745F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	void animateMove(float val){
		mainbody.xScale = 1 + val;
		mainbody.zScale = 1 - val;
	}
	void animateIdle(float val){
		mainbody.xScale = 1 + val;
		mainbody.yScale = 1 + val;
		mainbody.zScale = 1 + val;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float moveValue = Mth.cos(limbSwing * 0.5F) * 0.5F * limbSwingAmount;
		if (!(limbSwingAmount > -0.15F && limbSwingAmount < 0.15F)){
			animateMove(moveValue);
		}else {
			animateIdle(Mth.sin(ageInTicks/10)/16);
		}
		if (entity.unWound()){
			animateTentacleY(tailSeg1,moveValue);
			animateTentacleY(tailSeg2,moveValue);
			animateTentacleY(tailSeg3,moveValue);
		}else {
			float val = 0.1f * entity.getWound();
			animateTentacleY(tailSeg1,val);
			animateTentacleY(tailSeg2,val);
			animateTentacleY(tailSeg3,val);
		}
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		fungoidcocoon.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}