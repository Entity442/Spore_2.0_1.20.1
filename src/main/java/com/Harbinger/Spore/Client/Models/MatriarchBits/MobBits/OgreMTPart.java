package com.Harbinger.Spore.Client.Models.MatriarchBits.MobBits;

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


public class OgreMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart Tail;
	private final ModelPart TailSeg2;
	private final ModelPart Tail2Fungus;
	private final ModelPart TailSeg3;
	private final ModelPart Tail3Fungus;
	private final ModelPart TailSeg4;
	private final ModelPart TumorTip;
	private final ModelPart Tumors;
	private final ModelPart Thorns;
	private final ModelPart Thorn1;
	private final ModelPart Thorn2;
	private final ModelPart Thorn3;
	private final ModelPart Thorn4;
	private final ModelPart Thorn5;
	private final ModelPart Thorn6;
	private final ModelPart Thorn7;
	private final ModelPart Tail1Fungus;

	public OgreMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Tail = this.segment.getChild("Tail");
		this.TailSeg2 = this.Tail.getChild("TailSeg2");
		this.Tail2Fungus = this.TailSeg2.getChild("Tail2Fungus");
		this.TailSeg3 = this.TailSeg2.getChild("TailSeg3");
		this.Tail3Fungus = this.TailSeg3.getChild("Tail3Fungus");
		this.TailSeg4 = this.TailSeg3.getChild("TailSeg4");
		this.TumorTip = this.TailSeg4.getChild("TumorTip");
		this.Tumors = this.TumorTip.getChild("Tumors");
		this.Thorns = this.TumorTip.getChild("Thorns");
		this.Thorn1 = this.Thorns.getChild("Thorn1");
		this.Thorn2 = this.Thorns.getChild("Thorn2");
		this.Thorn3 = this.Thorns.getChild("Thorn3");
		this.Thorn4 = this.Thorns.getChild("Thorn4");
		this.Thorn5 = this.Thorns.getChild("Thorn5");
		this.Thorn6 = this.Thorns.getChild("Thorn6");
		this.Thorn7 = this.Thorns.getChild("Thorn7");
		this.Tail1Fungus = this.Tail.getChild("Tail1Fungus");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Tail = segment.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(184, 180).addBox(-3.5F, -3.4769F, -0.6504F, 7.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -0.5F, -2.0962F, 1.4617F, -2.0425F));

		PartDefinition TailSeg2 = Tail.addOrReplaceChild("TailSeg2", CubeListBuilder.create().texOffs(144, 157).addBox(-3.5F, -3.5F, -2.0F, 7.0F, 7.0F, 16.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 9.25F, 0.3054F, 0.0F, 0.0F));

		PartDefinition Tail2Fungus = TailSeg2.addOrReplaceChild("Tail2Fungus", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0593F, -0.3601F, 2.948F, 1.3963F, 0.0F, 0.0F));

		PartDefinition Fungus_r1 = Tail2Fungus.addOrReplaceChild("Fungus_r1", CubeListBuilder.create().texOffs(-7, 129).addBox(-1.5F, 10.0F, -5.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5593F, -2.2108F, -2.1025F, 0.3325F, 0.5154F, 0.0523F));

		PartDefinition Fungus_r2 = Tail2Fungus.addOrReplaceChild("Fungus_r2", CubeListBuilder.create().texOffs(-7, 122).addBox(-3.5F, 2.0F, -4.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4407F, 2.7892F, 3.8975F, -0.1797F, -0.4891F, 0.195F));

		PartDefinition Fungus_r3 = Tail2Fungus.addOrReplaceChild("Fungus_r3", CubeListBuilder.create().texOffs(-7, 129).addBox(-2.25F, -4.0F, -4.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, 4.7892F, 2.8975F, 0.0333F, 0.6219F, 0.3593F));

		PartDefinition Fungus_r4 = Tail2Fungus.addOrReplaceChild("Fungus_r4", CubeListBuilder.create().texOffs(-7, 122).addBox(-4.5F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5593F, -0.2108F, -3.1025F, 0.1783F, -0.2977F, -0.0909F));

		PartDefinition TailSeg3 = TailSeg2.addOrReplaceChild("TailSeg3", CubeListBuilder.create().texOffs(168, 90).addBox(-3.0F, -2.9619F, -0.8087F, 6.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 12.75F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Tail3Fungus = TailSeg3.addOrReplaceChild("Tail3Fungus", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0593F, -0.3505F, 9.8527F, -1.3963F, 0.0F, 0.0F));

		PartDefinition Fungus_r5 = Tail3Fungus.addOrReplaceChild("Fungus_r5", CubeListBuilder.create().texOffs(-7, 129).addBox(-5.5F, 10.0F, -1.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5593F, -2.2108F, 2.1025F, -0.3325F, 0.5154F, -0.0523F));

		PartDefinition Fungus_r6 = Tail3Fungus.addOrReplaceChild("Fungus_r6", CubeListBuilder.create().texOffs(-7, 122).addBox(-3.5F, 2.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4407F, 2.7892F, -3.8975F, 0.1797F, -0.4891F, -0.195F));

		PartDefinition Fungus_r7 = Tail3Fungus.addOrReplaceChild("Fungus_r7", CubeListBuilder.create().texOffs(-7, 129).addBox(-4.75F, -4.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5593F, 4.7892F, -2.8975F, -0.0333F, 0.6219F, -0.3593F));

		PartDefinition Fungus_r8 = Tail3Fungus.addOrReplaceChild("Fungus_r8", CubeListBuilder.create().texOffs(-7, 122).addBox(-2.5F, 1.0F, -3.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5593F, -0.2108F, 3.1025F, -0.1783F, -0.2977F, 0.0909F));

		PartDefinition TailSeg4 = TailSeg3.addOrReplaceChild("TailSeg4", CubeListBuilder.create().texOffs(186, 56).addBox(-2.5F, -2.4995F, -1.0218F, 5.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 14.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition TumorTip = TailSeg4.addOrReplaceChild("TumorTip", CubeListBuilder.create(), PartPose.offset(0.0046F, -1.302F, 10.8573F));

		PartDefinition Tumors = TumorTip.addOrReplaceChild("Tumors", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Tumor_r1 = Tumors.addOrReplaceChild("Tumor_r1", CubeListBuilder.create().texOffs(190, 27).addBox(-12.5F, -4.5F, -0.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0505F, -3.6208F, -2.2754F, 0.2392F, -0.0133F, -0.3783F));

		PartDefinition Tumor_r2 = Tumors.addOrReplaceChild("Tumor_r2", CubeListBuilder.create().texOffs(190, 27).addBox(-8.0F, -8.0F, -4.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9334F, -3.2841F, 5.6127F, 1.361F, 0.0565F, -1.1111F));

		PartDefinition Tumor_r3 = Tumors.addOrReplaceChild("Tumor_r3", CubeListBuilder.create().texOffs(190, 27).addBox(-2.0F, 2.0F, 1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5248F, -1.8629F, -7.4953F, 0.4094F, 0.4032F, -0.6728F));

		PartDefinition Tumor_r4 = Tumors.addOrReplaceChild("Tumor_r4", CubeListBuilder.create().texOffs(193, 30).addBox(-1.0F, -3.0F, 13.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4412F, -7.3435F, -9.375F, -0.5151F, 0.3039F, 0.5625F));

		PartDefinition Tumor_r5 = Tumors.addOrReplaceChild("Tumor_r5", CubeListBuilder.create().texOffs(188, 25).addBox(3.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.937F, -2.7617F, -7.9204F, -0.329F, -1.0983F, 1.1961F));

		PartDefinition Thorns = TumorTip.addOrReplaceChild("Thorns", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Thorn1 = Thorns.addOrReplaceChild("Thorn1", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2981F, -1.3398F, 0.4115F, 1.3865F, -1.0916F, 2.7498F));

		PartDefinition Plane_r1 = Thorn1.addOrReplaceChild("Plane_r1", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r2 = Thorn1.addOrReplaceChild("Plane_r2", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn2 = Thorns.addOrReplaceChild("Thorn2", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9744F, -0.8246F, 3.0539F, 1.629F, -0.2731F, 3.1152F));

		PartDefinition Plane_r3 = Thorn2.addOrReplaceChild("Plane_r3", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r4 = Thorn2.addOrReplaceChild("Plane_r4", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn3 = Thorns.addOrReplaceChild("Thorn3", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6094F, 0.7797F, 1.796F, 0.8865F, 0.5052F, 2.559F));

		PartDefinition Plane_r5 = Thorn3.addOrReplaceChild("Plane_r5", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r6 = Thorn3.addOrReplaceChild("Plane_r6", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn4 = Thorns.addOrReplaceChild("Thorn4", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -0.8333F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9294F, -3.5137F, -0.6748F, 0.0766F, 0.8535F, 2.5889F));

		PartDefinition Plane_r7 = Thorn4.addOrReplaceChild("Plane_r7", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Plane_r8 = Thorn4.addOrReplaceChild("Plane_r8", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, 0.0F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1667F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Thorn5 = Thorns.addOrReplaceChild("Thorn5", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -4.1667F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6898F, 2.6578F, 1.2416F, -0.1748F, 0.8426F, -2.7199F));

		PartDefinition Plane_r9 = Thorn5.addOrReplaceChild("Plane_r9", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, 0.0F, 0.7854F, 3.1416F));

		PartDefinition Plane_r10 = Thorn5.addOrReplaceChild("Plane_r10", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition Thorn6 = Thorns.addOrReplaceChild("Thorn6", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -4.1667F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9078F, 2.0814F, -2.4799F, 1.5705F, 0.8426F, -2.7199F));

		PartDefinition Plane_r11 = Thorn6.addOrReplaceChild("Plane_r11", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, -3.1416F, -0.7854F, 0.0F));

		PartDefinition Plane_r12 = Thorn6.addOrReplaceChild("Plane_r12", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, -3.1416F, 0.7854F, 0.0F));

		PartDefinition Thorn7 = Thorns.addOrReplaceChild("Thorn7", CubeListBuilder.create().texOffs(48, 142).addBox(-1.0F, -4.1667F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7308F, -1.2011F, -3.5711F, 2.1814F, -0.8426F, 2.7199F));

		PartDefinition Plane_r13 = Thorn7.addOrReplaceChild("Plane_r13", CubeListBuilder.create().texOffs(0, -2).mirror().addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, -3.1416F, 0.7854F, 0.0F));

		PartDefinition Plane_r14 = Thorn7.addOrReplaceChild("Plane_r14", CubeListBuilder.create().texOffs(0, -2).mirror().addBox(0.0F, -2.5F, -1.0F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -6.6667F, 0.0F, -3.1416F, -0.7854F, 0.0F));

		PartDefinition Tail1Fungus = Tail.addOrReplaceChild("Tail1Fungus", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9213F, -1.0139F, 4.4424F, -1.5708F, 0.0F, 0.0F));

		PartDefinition Fungus_r9 = Tail1Fungus.addOrReplaceChild("Fungus_r9", CubeListBuilder.create().texOffs(-7, 122).addBox(-3.5F, 2.0F, -2.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5787F, -3.5475F, -3.4873F, 0.1797F, -0.4891F, -0.195F));

		PartDefinition Fungus_r10 = Tail1Fungus.addOrReplaceChild("Fungus_r10", CubeListBuilder.create().texOffs(-7, 129).addBox(-3.5F, 12.0F, -4.5F, 7.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5787F, -8.5475F, 2.5127F, -0.3325F, 0.5154F, -0.0523F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}
	void animateSpike(ModelPart part,float val){
		part.y = 1 + val;
	}
	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float val = Mth.sin(ageInTicks/6)/6;
		float val2 = Mth.cos(ageInTicks/6)/5;
		float val3 = Mth.sin(ageInTicks/7)/5;
		float val4 = Mth.cos(ageInTicks/5)/7;
		animateTentacleY(TailSeg2,val);
		animateTentacleY(TailSeg3,val);
		animateTentacleY(TailSeg4,val);
		animateTumor(Tumors,Mth.cos(ageInTicks/8)/8);
		animateSpike(Thorn1,val);
		animateSpike(Thorn2,val2);
		animateSpike(Thorn3,val3);
		animateSpike(Thorn4,val4);
		animateSpike(Thorn5,val2);
		animateSpike(Thorn6,val4);
		animateSpike(Thorn7,val3);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}