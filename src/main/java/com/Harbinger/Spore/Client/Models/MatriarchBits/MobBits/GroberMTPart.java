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


public class GroberMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	private final ModelPart segment;
	private final ModelPart RightArm;
	private final ModelPart UpperRightArm;
	private final ModelPart Muscle4;
	private final ModelPart UpperRightArmFoliage;
	private final ModelPart PetalCrown6;
	private final ModelPart LowerRightArm;
	private final ModelPart RightClaws;
	private final ModelPart Muscle5;
	private final ModelPart Muscle6;
	private final ModelPart LowerRightArmFoliage;
	private final ModelPart LeftLeg;
	private final ModelPart UpperLeftLeg;
	private final ModelPart LowerLeftLeg;
	private final ModelPart LeftFoot;

	public GroberMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.RightArm = this.segment.getChild("RightArm");
		this.UpperRightArm = this.RightArm.getChild("UpperRightArm");
		this.Muscle4 = this.UpperRightArm.getChild("Muscle4");
		this.UpperRightArmFoliage = this.UpperRightArm.getChild("UpperRightArmFoliage");
		this.PetalCrown6 = this.UpperRightArmFoliage.getChild("PetalCrown6");
		this.LowerRightArm = this.RightArm.getChild("LowerRightArm");
		this.RightClaws = this.LowerRightArm.getChild("RightClaws");
		this.Muscle5 = this.LowerRightArm.getChild("Muscle5");
		this.Muscle6 = this.LowerRightArm.getChild("Muscle6");
		this.LowerRightArmFoliage = this.LowerRightArm.getChild("LowerRightArmFoliage");
		this.LeftLeg = this.segment.getChild("LeftLeg");
		this.UpperLeftLeg = this.LeftLeg.getChild("UpperLeftLeg");
		this.LowerLeftLeg = this.LeftLeg.getChild("LowerLeftLeg");
		this.LeftFoot = this.LowerLeftLeg.getChild("LeftFoot");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition RightArm = segment.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6F, -2.5F, 0.1F, 0.0F, 0.0F, 1.1781F));

		PartDefinition UpperRightArm = RightArm.addOrReplaceChild("UpperRightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0305F, -0.0056F, 0.0F, 0.0F, 0.0F, 0.1309F));

		PartDefinition UpperRightArm_r1 = UpperRightArm.addOrReplaceChild("UpperRightArm_r1", CubeListBuilder.create().texOffs(0, 98).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 12.0F, 5.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(-1.9556F, 1.7178F, 0.0F, 0.0F, 0.0F, 0.2269F));

		PartDefinition RightShoulderMuscle_r1 = UpperRightArm.addOrReplaceChild("RightShoulderMuscle_r1", CubeListBuilder.create().texOffs(58, 124).addBox(-1.0F, -1.5F, -2.5F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(-4.9668F, 6.6266F, 0.0F, 0.0F, 0.0F, -0.0349F));

		PartDefinition RightShoulder_r1 = UpperRightArm.addOrReplaceChild("RightShoulder_r1", CubeListBuilder.create().texOffs(104, 9).addBox(-2.5F, -3.0F, -2.5F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.6F)), PartPose.offsetAndRotation(-2.6681F, 1.905F, 0.0F, 0.0F, 0.0F, 0.2269F));

		PartDefinition Muscle4 = UpperRightArm.addOrReplaceChild("Muscle4", CubeListBuilder.create(), PartPose.offset(-0.3338F, 5.3069F, 0.0F));

		PartDefinition Muscle_r1 = Muscle4.addOrReplaceChild("Muscle_r1", CubeListBuilder.create().texOffs(126, 88).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.6651F, -2.7513F, 0.0F, 0.0F, 0.0F, -0.1222F));

		PartDefinition Muscle_r2 = Muscle4.addOrReplaceChild("Muscle_r2", CubeListBuilder.create().texOffs(14, 127).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.6096F, 2.7693F, 0.0F, 0.0F, 0.0F, 0.576F));

		PartDefinition Muscle_r3 = Muscle4.addOrReplaceChild("Muscle_r3", CubeListBuilder.create().texOffs(100, 121).addBox(-0.5F, 0.5F, -1.5F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(-0.0218F, -3.0891F, -0.5F, 0.0F, 0.0F, 0.2269F));

		PartDefinition UpperRightArmFoliage = UpperRightArm.addOrReplaceChild("UpperRightArmFoliage", CubeListBuilder.create(), PartPose.offset(8.6305F, 25.5056F, 4.9F));

		PartDefinition Petal_r1 = UpperRightArmFoliage.addOrReplaceChild("Petal_r1", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2F, -17.5F, -8.0F, 0.5513F, 0.9747F, 0.2183F));

		PartDefinition Petal_r2 = UpperRightArmFoliage.addOrReplaceChild("Petal_r2", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2F, -24.2F, -1.8F, -0.66F, 0.7857F, -0.489F));

		PartDefinition PetalCrown6 = UpperRightArmFoliage.addOrReplaceChild("PetalCrown6", CubeListBuilder.create(), PartPose.offsetAndRotation(-15.2F, -24.1F, -4.55F, -0.0104F, -1.2115F, -1.3225F));

		PartDefinition Petal_r3 = PetalCrown6.addOrReplaceChild("Petal_r3", CubeListBuilder.create().texOffs(-8, 155).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2F, 0.1F, -0.05F, 0.0114F, -0.0529F, 0.4352F));

		PartDefinition Petal_r4 = PetalCrown6.addOrReplaceChild("Petal_r4", CubeListBuilder.create().texOffs(-8, 164).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2F, 0.1F, -0.05F, 0.045F, -0.0301F, -0.3331F));

		PartDefinition Petal_r5 = PetalCrown6.addOrReplaceChild("Petal_r5", CubeListBuilder.create().texOffs(-8, 165).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, -3.15F, -1.5405F, 1.1485F, -1.524F));

		PartDefinition Petal_r6 = PetalCrown6.addOrReplaceChild("Petal_r6", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1F, 3.25F, 1.5433F, 1.1027F, 1.5653F));

		PartDefinition LowerRightArm = RightArm.addOrReplaceChild("LowerRightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.5582F, 10.0066F, -0.1F, -0.0436F, 0.0F, -0.8814F));

		PartDefinition LowerRightHand_r1 = LowerRightArm.addOrReplaceChild("LowerRightHand_r1", CubeListBuilder.create().texOffs(70, 49).addBox(-3.5F, -0.5F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(-0.0498F, 9.2356F, 0.0F, 0.0F, 0.0F, 0.0087F));

		PartDefinition LowerRightArm_r1 = LowerRightArm.addOrReplaceChild("LowerRightArm_r1", CubeListBuilder.create().texOffs(0, 82).addBox(-3.5F, -3.5F, -3.5F, 6.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6582F, 2.2934F, 0.5F, 0.0F, 0.0F, 0.0524F));

		PartDefinition RightClaws = LowerRightArm.addOrReplaceChild("RightClaws", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.5088F, 13.8286F, 0.1F, 3.1416F, 0.0F, -2.9322F));

		PartDefinition Claw_r1 = RightClaws.addOrReplaceChild("Claw_r1", CubeListBuilder.create().texOffs(134, 28).addBox(-0.4739F, -1.5176F, 0.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(14, 134).addBox(-0.4739F, -1.5176F, 2.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(38, 134).addBox(-0.4739F, -1.5176F, 4.0F, 5.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8672F, -3.0844F, -2.0F, 0.0F, 0.0F, 0.0524F));

		PartDefinition Muscle5 = LowerRightArm.addOrReplaceChild("Muscle5", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0466F, 4.4825F, 0.8F, 0.0F, 0.0F, -0.2182F));

		PartDefinition Muscle_r4 = Muscle5.addOrReplaceChild("Muscle_r4", CubeListBuilder.create().texOffs(42, 116).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0016F, 2.1487F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition Muscle_r5 = Muscle5.addOrReplaceChild("Muscle_r5", CubeListBuilder.create().texOffs(0, 115).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0016F, -2.3513F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition Muscle_r6 = Muscle5.addOrReplaceChild("Muscle_r6", CubeListBuilder.create().texOffs(84, 121).addBox(-0.5F, 1.5F, -2.5F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0884F, -3.0891F, -0.5F, 0.0F, 0.0F, 0.2269F));

		PartDefinition Muscle6 = LowerRightArm.addOrReplaceChild("Muscle6", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3534F, 3.7825F, 0.8F, 3.1416F, 0.0F, -2.906F));

		PartDefinition Muscle_r7 = Muscle6.addOrReplaceChild("Muscle_r7", CubeListBuilder.create().texOffs(16, 118).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0016F, 2.1487F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition Muscle_r8 = Muscle6.addOrReplaceChild("Muscle_r8", CubeListBuilder.create().texOffs(120, 37).addBox(-1.5F, -2.0F, -2.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0016F, -2.3513F, 0.0F, 0.0F, 0.0F, -0.3491F));

		PartDefinition Muscle_r9 = Muscle6.addOrReplaceChild("Muscle_r9", CubeListBuilder.create().texOffs(122, 20).addBox(-0.5F, 1.5F, -1.5F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0884F, -3.0891F, -0.5F, 0.0F, 0.0F, 0.2269F));

		PartDefinition LowerRightArmFoliage = LowerRightArm.addOrReplaceChild("LowerRightArmFoliage", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Petal_r7 = LowerRightArmFoliage.addOrReplaceChild("Petal_r7", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0582F, 11.4934F, -2.8F, 2.6245F, -1.3275F, -2.5158F));

		PartDefinition Petal_r8 = LowerRightArmFoliage.addOrReplaceChild("Petal_r8", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5418F, 1.9934F, 1.7F, -0.2529F, -0.2585F, 0.0534F));

		PartDefinition Petal_r9 = LowerRightArmFoliage.addOrReplaceChild("Petal_r9", CubeListBuilder.create().texOffs(-8, 146).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7582F, 5.9934F, 0.5F, -0.0598F, -0.2518F, 0.3239F));

		PartDefinition LeftLeg = segment.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 1.3F, -0.2F, -0.2182F, -1.3526F, 0.0F));

		PartDefinition UpperLeftLeg = LeftLeg.addOrReplaceChild("UpperLeftLeg", CubeListBuilder.create(), PartPose.offset(1.0F, 0.0F, 0.0F));

		PartDefinition LeftThighClothing_r1 = UpperLeftLeg.addOrReplaceChild("LeftThighClothing_r1", CubeListBuilder.create().texOffs(230, 16).addBox(-3.0F, -5.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.2F))
		.texOffs(56, 64).addBox(-3.0F, -5.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 2.2F, -3.5F, -1.1421F, -0.2293F, -0.0851F));

		PartDefinition LowerLeftLeg = LeftLeg.addOrReplaceChild("LowerLeftLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, 5.0F, -6.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition LeftLeg_r1 = LowerLeftLeg.addOrReplaceChild("LeftLeg_r1", CubeListBuilder.create().texOffs(0, 51).addBox(-3.0F, -2.5F, -4.5F, 5.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2154F, 1.2602F, 3.7131F, -0.1563F, -0.1857F, -0.0636F));

		PartDefinition LeftFoot = LowerLeftLeg.addOrReplaceChild("LeftFoot", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 4.2F, 8.2F, 2.7925F, 0.0F, 0.0F));

		PartDefinition Claw_r2 = LeftFoot.addOrReplaceChild("Claw_r2", CubeListBuilder.create().texOffs(130, 60).addBox(0.0F, -1.5F, -5.5F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 2.1F, -5.1F, 0.0432F, -0.2177F, -0.0206F));

		PartDefinition Claw_r3 = LeftFoot.addOrReplaceChild("Claw_r3", CubeListBuilder.create().texOffs(84, 129).addBox(0.0F, -1.5F, -5.5F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3F, 2.1F, -5.4F, 0.0432F, -0.2177F, -0.0206F));

		PartDefinition Claw_r4 = LeftFoot.addOrReplaceChild("Claw_r4", CubeListBuilder.create().texOffs(96, 130).addBox(0.0F, -1.5F, -5.5F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 2.1F, -5.6F, 0.0432F, -0.2177F, -0.0206F));

		PartDefinition LeftFoot_r1 = LeftFoot.addOrReplaceChild("LeftFoot_r1", CubeListBuilder.create().texOffs(20, 109).addBox(-2.5F, -1.5F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5982F, 1.8163F, -2.4669F, 0.1556F, -0.2202F, 0.0073F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(RightArm,Mth.sin(ageInTicks/6)/6);
		animateTentacleX(LowerRightArm,Mth.sin(ageInTicks/5)/7);
		animateTentacleX(LeftLeg,Mth.cos(ageInTicks/5)/5);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}