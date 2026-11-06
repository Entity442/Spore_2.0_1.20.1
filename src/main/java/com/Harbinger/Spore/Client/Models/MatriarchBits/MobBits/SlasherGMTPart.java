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

public class SlasherGMTPart<T extends LivingEntity> extends EntityModel<T> implements TentacledModel{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart segment;
	private final ModelPart Marm;
	private final ModelPart MarmJoint;
	private final ModelPart MArm2;
	private final ModelPart MarmJoint2;
	private final ModelPart midclaw;
	private final ModelPart leftclaw;
	private final ModelPart rightclaw;
	private final ModelPart thumbclaw;

	public SlasherGMTPart() {
		ModelPart root = createBodyLayer().bakeRoot();
		this.segment = root.getChild("segment");
		this.Marm = this.segment.getChild("Marm");
		this.MarmJoint = this.Marm.getChild("MarmJoint");
		this.MArm2 = this.MarmJoint.getChild("MArm2");
		this.MarmJoint2 = this.MArm2.getChild("MarmJoint2");
		this.midclaw = this.MarmJoint2.getChild("midclaw");
		this.leftclaw = this.MarmJoint2.getChild("leftclaw");
		this.rightclaw = this.MarmJoint2.getChild("rightclaw");
		this.thumbclaw = this.MarmJoint2.getChild("thumbclaw");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition segment = partdefinition.addOrReplaceChild("segment", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition Marm = segment.addOrReplaceChild("Marm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 0.0F, 1.0F, -0.2255F, -1.538F, -1.6483F));

		PartDefinition MarmJoint = Marm.addOrReplaceChild("MarmJoint", CubeListBuilder.create().texOffs(58, 8).addBox(-2.0F, -3.0F, -1.75F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(52, 47).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.7854F, 0.0F, 0.0F));

		PartDefinition MArm2 = MarmJoint.addOrReplaceChild("MArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -14.0F, 1.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition MarmJoint2 = MArm2.addOrReplaceChild("MarmJoint2", CubeListBuilder.create().texOffs(19, 19).addBox(-1.0F, -1.0F, -13.0F, 2.0F, 2.0F, 13.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0436F, 0.0F, 0.0F));

		PartDefinition midclaw = MarmJoint2.addOrReplaceChild("midclaw", CubeListBuilder.create().texOffs(0, 0).addBox(0.1F, -9.0F, -16.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -13.0F));

		PartDefinition leftclaw = MarmJoint2.addOrReplaceChild("leftclaw", CubeListBuilder.create().texOffs(0, 0).addBox(0.1F, -9.0F, -16.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, -0.3491F, 0.0F));

		PartDefinition rightclaw = MarmJoint2.addOrReplaceChild("rightclaw", CubeListBuilder.create().texOffs(0, 0).addBox(0.1F, -9.0F, -16.0F, 0.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.3491F, 0.0F));

		PartDefinition thumbclaw = MarmJoint2.addOrReplaceChild("thumbclaw", CubeListBuilder.create().texOffs(14, 58).addBox(0.1F, 1.0F, -16.0F, 0.0F, 6.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -13.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		animateTentacleX(Marm,Mth.sin(ageInTicks/6)/8);
		animateTentacleX(MArm2,-Mth.sin(ageInTicks/8)/10);
		animateTentacleX(MarmJoint2,-this.Marm.xRot);
		this.midclaw.xRot = Mth.cos(ageInTicks/6)/6;
		this.leftclaw.xRot = this.midclaw.xRot;
		this.rightclaw.xRot = this.midclaw.xRot;
		this.thumbclaw.xRot = -this.midclaw.xRot;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		segment.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}